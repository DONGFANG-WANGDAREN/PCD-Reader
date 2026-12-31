package Z;

import X.G;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ContentResolver f3213o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Uri f3214p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AssetFileDescriptor f3215q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FileInputStream f3216r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3217s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3218t;

    public e(Context context) {
        super(false);
        this.f3213o = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // Z.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        this.f3214p = null;
        try {
            FileInputStream fileInputStream = this.f3216r;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f3216r = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f3215q;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f3215q = null;
                    if (this.f3218t) {
                        this.f3218t = false;
                        b();
                    }
                } catch (IOException e5) {
                    throw new d(2000, e5);
                }
            } catch (Throwable th) {
                this.f3215q = null;
                if (this.f3218t) {
                    this.f3218t = false;
                    b();
                }
                throw th;
            }
        } catch (IOException e6) {
            throw new d(2000, e6);
        }
    }

    @Override // Z.h
    public final long g(k kVar) throws d {
        int i4;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uri = kVar.f3229a;
                long j4 = kVar.f3233f;
                long j5 = kVar.f3232e;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.f3214p = uriNormalizeScheme;
                e();
                boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), "content");
                ContentResolver contentResolver = this.f3213o;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f3215q = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i4 = 2000;
                    try {
                        throw new d(2000, new IOException("Could not open file descriptor for: " + uriNormalizeScheme));
                    } catch (IOException e5) {
                        e = e5;
                        if (e instanceof FileNotFoundException) {
                            i4 = 2005;
                        }
                        throw new d(i4, e);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f3216r = fileInputStream;
                if (length != -1 && j5 > length) {
                    throw new d(2008, null);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j5) - startOffset;
                if (jSkip != j5) {
                    throw new d(2008, null);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f3217s = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f3217s = jPosition;
                        if (jPosition < 0) {
                            throw new d(2008, null);
                        }
                    }
                } else {
                    long j6 = length - jSkip;
                    this.f3217s = j6;
                    if (j6 < 0) {
                        throw new d(2008, null);
                    }
                }
                if (j4 != -1) {
                    long j7 = this.f3217s;
                    this.f3217s = j7 == -1 ? j4 : Math.min(j7, j4);
                }
                this.f3218t = true;
                f(kVar);
                return j4 != -1 ? j4 : this.f3217s;
            } catch (IOException e6) {
                e = e6;
                i4 = 2000;
            }
        } catch (d e7) {
            throw e7;
        }
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws d {
        if (i5 == 0) {
            return 0;
        }
        long j4 = this.f3217s;
        if (j4 != 0) {
            if (j4 != -1) {
                try {
                    i5 = (int) Math.min(j4, i5);
                } catch (IOException e5) {
                    throw new d(2000, e5);
                }
            }
            FileInputStream fileInputStream = this.f3216r;
            String str = G.f2730a;
            int i6 = fileInputStream.read(bArr, i4, i5);
            if (i6 != -1) {
                long j5 = this.f3217s;
                if (j5 != -1) {
                    this.f3217s = j5 - ((long) i6);
                }
                a(i6);
                return i6;
            }
        }
        return -1;
    }

    @Override // Z.h
    public final Uri x() {
        return this.f3214p;
    }
}
