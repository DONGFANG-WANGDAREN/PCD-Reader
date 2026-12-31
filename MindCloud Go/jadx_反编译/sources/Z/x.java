package Z;

import X.G;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Context f3264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public k f3265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AssetFileDescriptor f3266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FileInputStream f3267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3269t;

    public x(Context context) {
        super(false);
        this.f3264o = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i4) {
        return Uri.parse("rawresource:///" + i4);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // Z.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        this.f3265p = null;
        try {
            FileInputStream fileInputStream = this.f3267r;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f3267r = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f3266q;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f3266q = null;
                    if (this.f3269t) {
                        this.f3269t = false;
                        b();
                    }
                } catch (IOException e5) {
                    throw new w(null, e5, 2000);
                }
            } catch (Throwable th) {
                this.f3266q = null;
                if (this.f3269t) {
                    this.f3269t = false;
                    b();
                }
                throw th;
            }
        } catch (IOException e6) {
            throw new w(null, e6, 2000);
        }
    }

    @Override // Z.h
    public final long g(k kVar) throws w {
        Resources resourcesForApplication;
        int identifier;
        int i4;
        Resources resources;
        this.f3265p = kVar;
        e();
        Uri uri = kVar.f3229a;
        long j4 = kVar.f3233f;
        long j5 = kVar.f3232e;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        boolean zEquals = TextUtils.equals("rawresource", uriNormalizeScheme.getScheme());
        Context context = this.f3264o;
        if (zEquals) {
            resources = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new w("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i4 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new w("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new w("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e5) {
                    throw new w("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e5, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    identifier = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new w("Resource identifier must be an integer.", null, 1004);
                }
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + path, "raw", null);
                if (identifier == 0) {
                    throw new w("Resource not found.", null, 2005);
                }
            }
            i4 = identifier;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i4);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new w("Resource is compressed: " + uriNormalizeScheme, null, 2000);
            }
            this.f3266q = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f3266q.getFileDescriptor());
            this.f3267r = fileInputStream;
            try {
                if (length != -1 && j5 > length) {
                    throw new w(null, null, 2008);
                }
                long startOffset = this.f3266q.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j5) - startOffset;
                if (jSkip != j5) {
                    throw new w(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f3268s = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f3268s = size;
                        if (size < 0) {
                            throw new w(null, null, 2008);
                        }
                    }
                } else {
                    long j6 = length - jSkip;
                    this.f3268s = j6;
                    if (j6 < 0) {
                        throw new i(2008);
                    }
                }
                if (j4 != -1) {
                    long j7 = this.f3268s;
                    this.f3268s = j7 == -1 ? j4 : Math.min(j7, j4);
                }
                this.f3269t = true;
                f(kVar);
                return j4 != -1 ? j4 : this.f3268s;
            } catch (w e6) {
                throw e6;
            } catch (IOException e7) {
                throw new w(null, e7, 2000);
            }
        } catch (Resources.NotFoundException e8) {
            throw new w(null, e8, 2005);
        }
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws w {
        if (i5 == 0) {
            return 0;
        }
        long j4 = this.f3268s;
        if (j4 != 0) {
            if (j4 != -1) {
                try {
                    i5 = (int) Math.min(j4, i5);
                } catch (IOException e5) {
                    throw new w(null, e5, 2000);
                }
            }
            FileInputStream fileInputStream = this.f3267r;
            String str = G.f2730a;
            int i6 = fileInputStream.read(bArr, i4, i5);
            if (i6 != -1) {
                long j5 = this.f3268s;
                if (j5 != -1) {
                    this.f3268s = j5 - ((long) i6);
                }
                a(i6);
                return i6;
            }
            if (this.f3268s != -1) {
                throw new w("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }

    @Override // Z.h
    public final Uri x() {
        k kVar = this.f3265p;
        if (kVar != null) {
            return kVar.f3229a;
        }
        return null;
    }
}
