package Z;

import X.G;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: Z.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0136b extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AssetManager f3205o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Uri f3206p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InputStream f3207q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f3208r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3209s;

    public C0136b(Context context) {
        super(false);
        this.f3205o = context.getAssets();
    }

    @Override // Z.h
    public final void close() {
        this.f3206p = null;
        try {
            try {
                InputStream inputStream = this.f3207q;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f3207q = null;
                if (this.f3209s) {
                    this.f3209s = false;
                    b();
                }
            } catch (IOException e5) {
                throw new C0135a(2000, e5);
            }
        } catch (Throwable th) {
            this.f3207q = null;
            if (this.f3209s) {
                this.f3209s = false;
                b();
            }
            throw th;
        }
    }

    @Override // Z.h
    public final long g(k kVar) throws C0135a {
        try {
            Uri uri = kVar.f3229a;
            long j4 = kVar.f3232e;
            this.f3206p = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            e();
            InputStream inputStreamOpen = this.f3205o.open(path, 1);
            this.f3207q = inputStreamOpen;
            if (inputStreamOpen.skip(j4) < j4) {
                throw new C0135a(2008, null);
            }
            long j5 = kVar.f3233f;
            if (j5 != -1) {
                this.f3208r = j5;
            } else {
                long jAvailable = this.f3207q.available();
                this.f3208r = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f3208r = -1L;
                }
            }
            this.f3209s = true;
            f(kVar);
            return this.f3208r;
        } catch (C0135a e5) {
            throw e5;
        } catch (IOException e6) {
            throw new C0135a(e6 instanceof FileNotFoundException ? 2005 : 2000, e6);
        }
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws C0135a {
        if (i5 == 0) {
            return 0;
        }
        long j4 = this.f3208r;
        if (j4 != 0) {
            if (j4 != -1) {
                try {
                    i5 = (int) Math.min(j4, i5);
                } catch (IOException e5) {
                    throw new C0135a(2000, e5);
                }
            }
            InputStream inputStream = this.f3207q;
            String str = G.f2730a;
            int i6 = inputStream.read(bArr, i4, i5);
            if (i6 != -1) {
                long j5 = this.f3208r;
                if (j5 != -1) {
                    this.f3208r = j5 - ((long) i6);
                }
                a(i6);
                return i6;
            }
        }
        return -1;
    }

    @Override // Z.h
    public final Uri x() {
        return this.f3206p;
    }
}
