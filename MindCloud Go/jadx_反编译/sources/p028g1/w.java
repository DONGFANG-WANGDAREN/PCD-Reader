package p028g1;

import X.E;
import X.G;
import X.s;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f5635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5636c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5638f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5640i;

    public w(int i4) {
        this.f5634a = i4;
        switch (i4) {
            case 1:
                this.f5635b = new E(0L);
                this.g = -9223372036854775807L;
                this.f5639h = -9223372036854775807L;
                this.f5640i = -9223372036854775807L;
                this.f5636c = new s();
                break;
            default:
                this.f5635b = new E(0L);
                this.g = -9223372036854775807L;
                this.f5639h = -9223372036854775807L;
                this.f5640i = -9223372036854775807L;
                this.f5636c = new s();
                break;
        }
    }

    public static int b(byte[] bArr, int i4) {
        return (bArr[i4 + 3] & 255) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8);
    }

    public static long c(s sVar) {
        int i4 = sVar.f2799b;
        if (sVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        sVar.k(bArr, 0, 9);
        sVar.M(i4);
        byte b5 = bArr[0];
        if ((b5 & 196) == 68) {
            byte b6 = bArr[2];
            if ((b6 & 4) == 4) {
                byte b7 = bArr[4];
                if ((b7 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j4 = b5;
                    long j5 = b6;
                    return ((j5 & 3) << 13) | ((j4 & 3) << 28) | (((56 & j4) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j5 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b7) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(p pVar) {
        switch (this.f5634a) {
            case 0:
                byte[] bArr = G.f2731b;
                s sVar = this.f5636c;
                sVar.getClass();
                sVar.K(bArr, bArr.length);
                this.d = true;
                pVar.p();
                break;
            default:
                byte[] bArr2 = G.f2731b;
                s sVar2 = this.f5636c;
                sVar2.getClass();
                sVar2.K(bArr2, bArr2.length);
                this.d = true;
                pVar.p();
                break;
        }
    }
}
