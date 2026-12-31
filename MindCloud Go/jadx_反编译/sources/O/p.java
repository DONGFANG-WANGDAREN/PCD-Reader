package O;

import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1329a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f1330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f1331c;
    public s d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1333f;

    public p(s sVar) {
        this.f1330b = sVar;
        this.f1331c = sVar;
    }

    public final int a(int i4) {
        SparseArray sparseArray = this.f1331c.f1344a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(i4);
        int i5 = 1;
        int i6 = 2;
        if (this.f1329a == 2) {
            if (sVar != null) {
                this.f1331c = sVar;
                this.f1333f++;
            } else if (i4 == 65038) {
                b();
            } else if (i4 != 65039) {
                s sVar2 = this.f1331c;
                if (sVar2.f1345b != null) {
                    i6 = 3;
                    if (this.f1333f != 1) {
                        this.d = sVar2;
                        b();
                    } else if (c()) {
                        this.d = this.f1331c;
                        b();
                    } else {
                        b();
                    }
                } else {
                    b();
                }
            }
            i5 = i6;
        } else if (sVar == null) {
            b();
        } else {
            this.f1329a = 2;
            this.f1331c = sVar;
            this.f1333f = 1;
            i5 = i6;
        }
        this.f1332e = i4;
        return i5;
    }

    public final void b() {
        this.f1329a = 1;
        this.f1331c = this.f1330b;
        this.f1333f = 0;
    }

    public final boolean c() {
        P.a aVarB = this.f1331c.f1345b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.d).get(iA + aVarB.f322a) == 0) || this.f1332e == 65039;
    }
}
