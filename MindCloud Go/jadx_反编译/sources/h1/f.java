package h1;

import A2.j;
import U.H;
import X.AbstractC0126a;
import X.s;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f5959a = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5960b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(p pVar) {
        s sVar = new s(8);
        int i4 = e.b(pVar, sVar).f5957a;
        if (i4 != 1380533830 && i4 != 1380333108) {
            return false;
        }
        pVar.D(sVar.f2798a, 0, 4);
        sVar.M(0);
        int iM = sVar.m();
        if (iM == 1463899717) {
            return true;
        }
        AbstractC0126a.e("WavHeaderReader", "Unsupported form type: " + iM);
        return false;
    }

    public static e b(int i4, p pVar, s sVar) throws H {
        e eVarB = e.b(pVar, sVar);
        while (true) {
            int i5 = eVarB.f5957a;
            if (i5 == i4) {
                return eVarB;
            }
            j.s("Ignoring unknown WAV chunk: ", i5, "WavHeaderReader");
            long j4 = eVarB.f5958b;
            long j5 = 8 + j4;
            if (j4 % 2 != 0) {
                j5 = 9 + j4;
            }
            if (j5 > 2147483647L) {
                throw H.c("Chunk is too large (~2GB+) to skip; id: " + i5);
            }
            pVar.q((int) j5);
            eVarB = e.b(pVar, sVar);
        }
    }
}
