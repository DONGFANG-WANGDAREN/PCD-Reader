package h1;

import T0.h;
import U.C0093s;
import U.H;
import X.AbstractC0126a;
import X.G;
import X.s;
import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import p104z0.F;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f5952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f5953b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f5955e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5954c = 0;
    public long d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5956f = -1;
    public long g = -1;

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f5954c = j4 == 0 ? 0 : 4;
        b bVar = this.f5955e;
        if (bVar != null) {
            bVar.b(j5);
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        return f.a(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x021f  */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        byte[] bArr;
        int i4;
        this.f5953b.getClass();
        String str = G.f2730a;
        int i5 = this.f5954c;
        int iB = 4;
        if (i5 == 0) {
            p000a.a.u(pVar.getPosition() == 0);
            int i6 = this.f5956f;
            if (i6 != -1) {
                pVar.q(i6);
                this.f5954c = 4;
                return 0;
            }
            if (!f.a(pVar)) {
                throw H.a(null, "Unsupported or unrecognized wav file type.");
            }
            pVar.q((int) (pVar.B() - pVar.getPosition()));
            this.f5954c = 1;
            return 0;
        }
        long jP = -1;
        if (i5 == 1) {
            s sVar = new s(8);
            e eVarB = e.b(pVar, sVar);
            if (eVarB.f5957a != 1685272116) {
                pVar.p();
            } else {
                pVar.E(8);
                sVar.M(0);
                pVar.D(sVar.f2798a, 0, 8);
                jP = sVar.p();
                pVar.q(((int) eVarB.f5958b) + 8);
            }
            this.d = jP;
            this.f5954c = 2;
            return 0;
        }
        if (i5 != 2) {
            if (i5 != 3) {
                if (i5 != 4) {
                    throw new IllegalStateException();
                }
                p000a.a.u(this.g != -1);
                long position = this.g - pVar.getPosition();
                b bVar = this.f5955e;
                bVar.getClass();
                return bVar.c(pVar, position) ? -1 : 0;
            }
            pVar.p();
            e eVarB2 = f.b(1684108385, pVar, new s(8));
            pVar.q(8);
            Pair pairCreate = Pair.create(Long.valueOf(pVar.getPosition()), Long.valueOf(eVarB2.f5958b));
            this.f5956f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j4 = this.d;
            if (j4 != -1 && jLongValue == 4294967295L) {
                jLongValue = j4;
            }
            this.g = ((long) this.f5956f) + jLongValue;
            long length = pVar.getLength();
            if (length != -1 && this.g > length) {
                AbstractC0126a.s("WavExtractor", "Data exceeds input length: " + this.g + ", " + length);
                this.g = length;
            }
            b bVar2 = this.f5955e;
            bVar2.getClass();
            bVar2.a(this.g, this.f5956f);
            this.f5954c = 4;
            return 0;
        }
        s sVar2 = new s(16);
        long j5 = f.b(1718449184, pVar, sVar2).f5958b;
        p000a.a.u(j5 >= 16);
        pVar.D(sVar2.f2798a, 0, 16);
        sVar2.M(0);
        int iS = sVar2.s();
        int iS2 = sVar2.s();
        int iR = sVar2.r();
        sVar2.r();
        int iS3 = sVar2.s();
        int iS4 = sVar2.s();
        int i7 = ((int) j5) - 16;
        if (i7 > 0) {
            bArr = new byte[i7];
            pVar.D(bArr, 0, i7);
            if (iS == 65534 && i7 == 24) {
                s sVar3 = new s(bArr);
                sVar3.s();
                int iS5 = sVar3.s();
                if (iS5 != 0 && iS5 != iS4) {
                    throw H.c("validBits ( " + iS5 + ")  != bitsPerSample( " + iS4 + ") are not supported");
                }
                int iR2 = sVar3.r();
                if ((iR2 >> 18) != 0) {
                    throw H.c("invalid channel mask " + iR2);
                }
                if (iR2 != 0 && Integer.bitCount(iR2) != iS2) {
                    throw H.c("invalid number of channels (" + Integer.bitCount(iR2) + ") in channel mask " + iR2);
                }
                iS = sVar3.s();
                byte[] bArr2 = new byte[14];
                sVar3.k(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, f.f5959a) && !Arrays.equals(bArr2, f.f5960b)) {
                    throw H.c("invalid wav format extension guid");
                }
            }
        } else {
            bArr = G.f2731b;
        }
        pVar.q((int) (pVar.B() - pVar.getPosition()));
        h hVar = new h();
        hVar.f1856a = iS2;
        hVar.f1857b = iR;
        hVar.f1858c = iS3;
        hVar.d = iS4;
        hVar.f1859e = bArr;
        if (iS == 17) {
            this.f5955e = new a(this.f5952a, this.f5953b, hVar);
        } else if (iS == 6) {
            this.f5955e = new c(this.f5952a, this.f5953b, hVar, "audio/g711-alaw", -1);
        } else if (iS == 7) {
            this.f5955e = new c(this.f5952a, this.f5953b, hVar, "audio/g711-mlaw", -1);
        } else {
            if (iS == 1) {
                iB = G.B(iS4, ByteOrder.LITTLE_ENDIAN);
                i4 = iB;
            } else {
                if (iS != 3) {
                    if (iS == 65534) {
                        iB = G.B(iS4, ByteOrder.LITTLE_ENDIAN);
                        i4 = iB;
                    }
                } else if (iS4 == 32) {
                    i4 = iB;
                }
                i4 = 0;
            }
            if (i4 == 0) {
                throw H.c("Unsupported WAV format type: " + iS);
            }
            this.f5955e = new c(this.f5952a, this.f5953b, hVar, "audio/raw", i4);
        }
        this.f5954c = 3;
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f5952a = qVar;
        this.f5953b = qVar.u(0, 1);
        qVar.f();
    }

    @Override // p104z0.o
    public final void release() {
    }
}
