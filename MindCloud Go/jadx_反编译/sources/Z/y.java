package Z;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y implements h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f3270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Uri f3272m;
    public Map n;

    public y(h hVar) {
        hVar.getClass();
        this.f3270k = hVar;
        this.f3272m = Uri.EMPTY;
        this.n = Collections.EMPTY_MAP;
    }

    @Override // Z.h
    public final void close() {
        this.f3270k.close();
    }

    @Override // Z.h
    public final long g(k kVar) {
        h hVar = this.f3270k;
        this.f3272m = kVar.f3229a;
        this.n = Collections.EMPTY_MAP;
        try {
            return hVar.g(kVar);
        } finally {
            Uri uriX = hVar.x();
            if (uriX != null) {
                this.f3272m = uriX;
            }
            this.n = hVar.l();
        }
    }

    @Override // Z.h
    public final Map l() {
        return this.f3270k.l();
    }

    @Override // Z.h
    public final void r(z zVar) {
        zVar.getClass();
        this.f3270k.r(zVar);
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) {
        int i6 = this.f3270k.read(bArr, i4, i5);
        if (i6 != -1) {
            this.f3271l += (long) i6;
        }
        return i6;
    }

    @Override // Z.h
    public final Uri x() {
        return this.f3270k.x();
    }
}
