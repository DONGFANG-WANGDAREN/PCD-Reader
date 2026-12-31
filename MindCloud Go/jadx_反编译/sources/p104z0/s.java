package p104z0;

import U.C0090o;
import U.C0091p;
import U.F;
import U.G;
import X.r;
import java.nio.ByteOrder;
import java.util.Collections;
import p053n0.n;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9368c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9370f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f9373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f9374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final F f9375l;

    public s(byte[] bArr, int i4) {
        r rVar = new r(bArr, bArr.length);
        rVar.q(i4 * 8);
        this.f9366a = rVar.i(16);
        this.f9367b = rVar.i(16);
        this.f9368c = rVar.i(24);
        this.d = rVar.i(24);
        int i5 = rVar.i(20);
        this.f9369e = i5;
        this.f9370f = d(i5);
        this.g = rVar.i(3) + 1;
        int i6 = rVar.i(5) + 1;
        this.f9371h = i6;
        this.f9372i = a(i6);
        this.f9373j = rVar.k(36);
        this.f9374k = null;
        this.f9375l = null;
    }

    public static int a(int i4) {
        if (i4 == 8) {
            return 1;
        }
        if (i4 == 12) {
            return 2;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 20) {
            return 5;
        }
        if (i4 != 24) {
            return i4 != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i4) {
        switch (i4) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j4 = this.f9373j;
        if (j4 == 0) {
            return -9223372036854775807L;
        }
        return (j4 * 1000000) / ((long) this.f9369e);
    }

    public final C0091p c(byte[] bArr, F f3) {
        bArr[4] = -128;
        int i4 = this.d;
        if (i4 <= 0) {
            i4 = -1;
        }
        F f5 = this.f9375l;
        if (f5 != null) {
            f3 = f5.b(f3);
        }
        C0090o c0090o = new C0090o();
        c0090o.f2230m = G.n("audio/flac");
        c0090o.n = i4;
        c0090o.f2211E = this.g;
        c0090o.f2212F = this.f9369e;
        String str = X.G.f2730a;
        c0090o.f2213G = X.G.B(this.f9371h, ByteOrder.LITTLE_ENDIAN);
        c0090o.f2232p = Collections.singletonList(bArr);
        c0090o.f2228k = f3;
        return new C0091p(c0090o);
    }

    public s(int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j4, n nVar, F f3) {
        this.f9366a = i4;
        this.f9367b = i5;
        this.f9368c = i6;
        this.d = i7;
        this.f9369e = i8;
        this.f9370f = d(i8);
        this.g = i9;
        this.f9371h = i10;
        this.f9372i = a(i10);
        this.f9373j = j4;
        this.f9374k = nVar;
        this.f9375l = f3;
    }
}
