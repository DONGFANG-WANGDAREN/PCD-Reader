package P0;

import U.F;
import X.E;
import X.r;
import X.s;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p008b2.g;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f1373b = new s();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f1374c = new r();
    public E d;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // d4.a
    public final F k(I0.a aVar, ByteBuffer byteBuffer) {
        U.E dVar;
        long j4;
        long j5;
        s sVar = this.f1373b;
        r rVar = this.f1374c;
        E e5 = this.d;
        if (e5 != null) {
            long j6 = aVar.f560t;
            synchronized (e5) {
                j5 = e5.f2728b;
            }
            if (j6 != j5) {
                E e6 = new E(aVar.f3328q);
                this.d = e6;
                e6.a(aVar.f3328q - aVar.f560t);
            }
        } else {
            E e7 = new E(aVar.f3328q);
            this.d = e7;
            e7.a(aVar.f3328q - aVar.f560t);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        sVar.K(bArrArray, iLimit);
        rVar.p(bArrArray, iLimit);
        rVar.t(39);
        long jI = (((long) rVar.i(1)) << 32) | ((long) rVar.i(32));
        rVar.t(20);
        int i4 = rVar.i(12);
        int i5 = rVar.i(8);
        sVar.N(14);
        if (i5 == 0) {
            dVar = new d();
        } else if (i5 == 255) {
            long jB = sVar.B();
            int i6 = i4 - 4;
            sVar.k(new byte[i6], 0, i6);
            dVar = new a(0, jB, jI);
        } else if (i5 == 4) {
            int iZ = sVar.z();
            ArrayList arrayList = new ArrayList(iZ);
            for (int i7 = 0; i7 < iZ; i7++) {
                sVar.B();
                boolean z4 = (sVar.z() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z4) {
                    int iZ2 = sVar.z();
                    boolean z5 = (iZ2 & 64) != 0;
                    boolean z6 = (iZ2 & 32) != 0;
                    if (z5) {
                        sVar.B();
                    }
                    if (!z5) {
                        int iZ3 = sVar.z();
                        ArrayList arrayList3 = new ArrayList(iZ3);
                        for (int i8 = 0; i8 < iZ3; i8++) {
                            sVar.z();
                            sVar.B();
                            arrayList3.add(new g(10));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z6) {
                        sVar.z();
                        sVar.B();
                    }
                    sVar.G();
                    sVar.z();
                    sVar.z();
                }
                L1.g gVar = new L1.g();
                Collections.unmodifiableList(arrayList2);
                arrayList.add(gVar);
            }
            dVar = new d();
            Collections.unmodifiableList(arrayList);
        } else if (i5 == 5) {
            E e8 = this.d;
            sVar.B();
            boolean z7 = (sVar.z() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z7) {
                j4 = -9223372036854775807L;
            } else {
                int iZ4 = sVar.z();
                boolean z8 = (iZ4 & 64) != 0;
                boolean z9 = (iZ4 & 32) != 0;
                boolean z10 = (iZ4 & 16) != 0;
                long jD = (!z8 || z10) ? -9223372036854775807L : a.d(jI, sVar);
                if (!z8) {
                    int iZ5 = sVar.z();
                    ArrayList arrayList4 = new ArrayList(iZ5);
                    for (int i9 = 0; i9 < iZ5; i9++) {
                        sVar.z();
                        e8.b(!z10 ? a.d(jI, sVar) : -9223372036854775807L);
                        arrayList4.add(new L1.g());
                    }
                    list = arrayList4;
                }
                if (z9) {
                    sVar.z();
                    sVar.B();
                }
                sVar.G();
                sVar.z();
                sVar.z();
                j4 = jD;
            }
            dVar = new a(j4, e8.b(j4), list);
        } else if (i5 != 6) {
            dVar = null;
        } else {
            E e9 = this.d;
            long jD2 = a.d(jI, sVar);
            dVar = new a(2, jD2, e9.b(jD2));
        }
        return dVar == null ? new F(new U.E[0]) : new F(dVar);
    }
}
