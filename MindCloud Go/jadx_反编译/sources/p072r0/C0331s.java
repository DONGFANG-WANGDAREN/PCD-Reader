package p072r0;

import X.s;
import Z.h;
import Z.k;
import Z.z;
import android.net.Uri;
import java.util.Map;
import p000a.a;
import p104z0.F;

/* JADX INFO: renamed from: r0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0331s implements h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f8282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Q f8284m;
    public final byte[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8285o;

    public C0331s(h hVar, int i4, Q q4) {
        a.i(i4 > 0);
        this.f8282k = hVar;
        this.f8283l = i4;
        this.f8284m = q4;
        this.n = new byte[1];
        this.f8285o = i4;
    }

    @Override // Z.h
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // Z.h
    public final long g(k kVar) {
        throw new UnsupportedOperationException();
    }

    @Override // Z.h
    public final Map l() {
        return this.f8282k.l();
    }

    @Override // Z.h
    public final void r(z zVar) {
        zVar.getClass();
        this.f8282k.r(zVar);
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) {
        int i6 = this.f8285o;
        h hVar = this.f8282k;
        if (i6 == 0) {
            byte[] bArr2 = this.n;
            int i7 = 0;
            if (hVar.read(bArr2, 0, 1) != -1) {
                int i8 = (bArr2[0] & 255) << 4;
                if (i8 != 0) {
                    byte[] bArr3 = new byte[i8];
                    int i9 = i8;
                    while (i9 > 0) {
                        int i10 = hVar.read(bArr3, i7, i9);
                        if (i10 != -1) {
                            i7 += i10;
                            i9 -= i10;
                        }
                    }
                    while (i8 > 0 && bArr3[i8 - 1] == 0) {
                        i8--;
                    }
                    if (i8 > 0) {
                        s sVar = new s(bArr3, i8);
                        Q q4 = this.f8284m;
                        long jMax = !q4.f8111v ? q4.f8109s : Math.max(q4.f8112w.y(true), q4.f8109s);
                        int iA = sVar.a();
                        F f3 = q4.u;
                        f3.getClass();
                        f3.e(iA, sVar);
                        f3.g(jMax, 1, iA, 0, null);
                        q4.f8111v = true;
                    }
                }
                this.f8285o = this.f8283l;
            }
            return -1;
        }
        int i11 = hVar.read(bArr, i4, Math.min(this.f8285o, i5));
        if (i11 != -1) {
            this.f8285o -= i11;
        }
        return i11;
    }

    @Override // Z.h
    public final Uri x() {
        return this.f8282k.x();
    }
}
