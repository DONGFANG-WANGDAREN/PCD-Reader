package p072r0;

import C1.i;
import T0.d;
import X.G;
import X.s;
import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import p001a0.b;
import p001a0.f;
import p006b0.C0171f;
import p006b0.C0172g;
import p011c0.m;
import p104z0.E;
import v0.a;
import v0.e;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f8172c;
    public d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f8173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f8174f;
    public long g;

    public X(i iVar) {
        int i4;
        this.f8170a = iVar;
        synchronized (iVar) {
            i4 = ((C0172g) iVar.n).f4225c.f8842b;
        }
        this.f8171b = i4;
        this.f8172c = new s(32);
        d dVar = new d(0L, i4);
        this.d = dVar;
        this.f8173e = dVar;
        this.f8174f = dVar;
    }

    public static d c(d dVar, long j4, ByteBuffer byteBuffer, int i4) {
        while (j4 >= dVar.f1848l) {
            dVar = (d) dVar.n;
        }
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (dVar.f1848l - j4));
            a aVar = (a) dVar.f1849m;
            byteBuffer.put(aVar.f8833a, ((int) (j4 - dVar.f1847k)) + aVar.f8834b, iMin);
            i4 -= iMin;
            j4 += (long) iMin;
            if (j4 == dVar.f1848l) {
                dVar = (d) dVar.n;
            }
        }
        return dVar;
    }

    public static d d(d dVar, long j4, byte[] bArr, int i4) {
        while (j4 >= dVar.f1848l) {
            dVar = (d) dVar.n;
        }
        int i5 = i4;
        while (i5 > 0) {
            int iMin = Math.min(i5, (int) (dVar.f1848l - j4));
            a aVar = (a) dVar.f1849m;
            System.arraycopy(aVar.f8833a, ((int) (j4 - dVar.f1847k)) + aVar.f8834b, bArr, i4 - i5, iMin);
            i5 -= iMin;
            j4 += (long) iMin;
            if (j4 == dVar.f1848l) {
                dVar = (d) dVar.n;
            }
        }
        return dVar;
    }

    public static d e(d dVar, f fVar, p039j0.f fVar2, s sVar) {
        if (fVar.d(1073741824)) {
            long j4 = fVar2.f6869b;
            int iG = 1;
            sVar.J(1);
            d dVarD = d(dVar, j4, sVar.f2798a, 1);
            long j5 = j4 + 1;
            byte b5 = sVar.f2798a[0];
            boolean z4 = (b5 & 128) != 0;
            int i4 = b5 & 127;
            b bVar = fVar.n;
            byte[] bArr = bVar.f3317a;
            if (bArr == null) {
                bVar.f3317a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            dVar = d(dVarD, j5, bVar.f3317a, i4);
            long j6 = j5 + ((long) i4);
            if (z4) {
                sVar.J(2);
                dVar = d(dVar, j6, sVar.f2798a, 2);
                j6 += 2;
                iG = sVar.G();
            }
            int[] iArr = bVar.d;
            if (iArr == null || iArr.length < iG) {
                iArr = new int[iG];
            }
            int[] iArr2 = bVar.f3320e;
            if (iArr2 == null || iArr2.length < iG) {
                iArr2 = new int[iG];
            }
            if (z4) {
                int i5 = iG * 6;
                sVar.J(i5);
                dVar = d(dVar, j6, sVar.f2798a, i5);
                j6 += (long) i5;
                sVar.M(0);
                for (int i6 = 0; i6 < iG; i6++) {
                    iArr[i6] = sVar.G();
                    iArr2[i6] = sVar.D();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = fVar2.f6868a - ((int) (j6 - fVar2.f6869b));
            }
            E e5 = (E) fVar2.f6870c;
            String str = G.f2730a;
            byte[] bArr2 = e5.f9283b;
            byte[] bArr3 = bVar.f3317a;
            int i7 = e5.f9282a;
            int i8 = e5.f9284c;
            int i9 = e5.d;
            bVar.f3321f = iG;
            bVar.d = iArr;
            bVar.f3320e = iArr2;
            bVar.f3318b = bArr2;
            bVar.f3317a = bArr3;
            bVar.f3319c = i7;
            bVar.g = i8;
            bVar.f3322h = i9;
            MediaCodec.CryptoInfo cryptoInfo = bVar.f3323i;
            cryptoInfo.numSubSamples = iG;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i7;
            T2.d dVar2 = bVar.f3324j;
            dVar2.getClass();
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) dVar2.f2006m;
            pattern.set(i8, i9);
            ((MediaCodec.CryptoInfo) dVar2.f2005l).setPattern(pattern);
            long j7 = fVar2.f6869b;
            int i10 = (int) (j6 - j7);
            fVar2.f6869b = j7 + ((long) i10);
            fVar2.f6868a -= i10;
        }
        if (!fVar.d(268435456)) {
            fVar.h(fVar2.f6868a);
            return c(dVar, fVar2.f6869b, fVar.f3326o, fVar2.f6868a);
        }
        sVar.J(4);
        d dVarD2 = d(dVar, fVar2.f6869b, sVar.f2798a, 4);
        int iD = sVar.D();
        fVar2.f6869b += 4;
        fVar2.f6868a -= 4;
        fVar.h(iD);
        d dVarC = c(dVarD2, fVar2.f6869b, fVar.f3326o, iD);
        fVar2.f6869b += (long) iD;
        int i11 = fVar2.f6868a - iD;
        fVar2.f6868a = i11;
        ByteBuffer byteBuffer = fVar.f3329r;
        if (byteBuffer == null || byteBuffer.capacity() < i11) {
            fVar.f3329r = ByteBuffer.allocate(i11);
        } else {
            fVar.f3329r.clear();
        }
        return c(dVarC, fVar2.f6869b, fVar.f3329r, fVar2.f6868a);
    }

    public final void a(long j4) {
        d dVar;
        if (j4 == -1) {
            return;
        }
        while (true) {
            dVar = this.d;
            if (j4 < dVar.f1848l) {
                break;
            }
            i iVar = this.f8170a;
            a aVar = (a) dVar.f1849m;
            synchronized (iVar) {
                try {
                    e eVar = ((C0172g) iVar.n).f4225c;
                    synchronized (eVar) {
                        try {
                            a[] aVarArr = eVar.f8845f;
                            int i4 = eVar.f8844e;
                            eVar.f8844e = i4 + 1;
                            aVarArr[i4] = aVar;
                            eVar.d--;
                            eVar.notifyAll();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    iVar.X(aVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            d dVar2 = this.d;
            dVar2.f1849m = null;
            d dVar3 = (d) dVar2.n;
            dVar2.n = null;
            this.d = dVar3;
        }
        if (this.f8173e.f1847k < dVar.f1847k) {
            this.f8173e = dVar;
        }
    }

    public final int b(int i4) {
        a aVarA;
        d dVar = this.f8174f;
        if (((a) dVar.f1849m) == null) {
            i iVar = this.f8170a;
            synchronized (iVar) {
                aVarA = ((C0172g) iVar.n).f4225c.a();
                ((HashMap) iVar.f205l).put(aVarA, (m) iVar.f206m);
                C0171f c0171f = (C0171f) ((C0172g) iVar.n).f4235p.get((m) iVar.f206m);
                if (c0171f != null) {
                    synchronized (c0171f) {
                        c0171f.d++;
                    }
                }
            }
            d dVar2 = new d(this.f8174f.f1848l, this.f8171b);
            dVar.f1849m = aVarA;
            dVar.n = dVar2;
        }
        return Math.min(i4, (int) (this.f8174f.f1848l - this.g));
    }
}
