package Z;

import X.G;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RandomAccessFile f3256o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Uri f3257p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f3258q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3259r;

    @Override // Z.h
    public final void close() {
        this.f3257p = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f3256o;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f3256o = null;
                if (this.f3259r) {
                    this.f3259r = false;
                    b();
                }
            } catch (IOException e5) {
                throw new p(2000, e5);
            }
        } catch (Throwable th) {
            this.f3256o = null;
            if (this.f3259r) {
                this.f3259r = false;
                b();
            }
            throw th;
        }
    }

    @Override // Z.h
    public final long g(k kVar) throws p {
        Uri uri = kVar.f3229a;
        long j4 = kVar.f3232e;
        this.f3257p = uri;
        e();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f3256o = randomAccessFile;
            try {
                randomAccessFile.seek(j4);
                long length = kVar.f3233f;
                if (length == -1) {
                    length = this.f3256o.length() - j4;
                }
                this.f3258q = length;
                if (length < 0) {
                    throw new p(null, null, 2008);
                }
                this.f3259r = true;
                f(kVar);
                return this.f3258q;
            } catch (IOException e5) {
                throw new p(2000, e5);
            }
        } catch (FileNotFoundException e6) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new p(((e6.getCause() instanceof ErrnoException) && ((ErrnoException) e6.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005, e6);
            }
            throw new p("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=" + uri.getPath() + ",query=" + uri.getQuery() + ",fragment=" + uri.getFragment(), e6, 1004);
        } catch (SecurityException e7) {
            throw new p(2006, e7);
        } catch (RuntimeException e8) {
            throw new p(2000, e8);
        }
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws p {
        if (i5 == 0) {
            return 0;
        }
        long j4 = this.f3258q;
        if (j4 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f3256o;
            String str = G.f2730a;
            int i6 = randomAccessFile.read(bArr, i4, (int) Math.min(j4, i5));
            if (i6 > 0) {
                this.f3258q -= (long) i6;
                a(i6);
            }
            return i6;
        } catch (IOException e5) {
            throw new p(2000, e5);
        }
    }

    @Override // Z.h
    public final Uri x() {
        return this.f3257p;
    }
}
