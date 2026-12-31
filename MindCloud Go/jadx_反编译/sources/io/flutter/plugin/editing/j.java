package io.flutter.plugin.editing;

import E.C0013n;
import android.graphics.Rect;
import android.view.View;
import p030g3.o;
import p030g3.q;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f6296a;

    public /* synthetic */ j(k kVar) {
        this.f6296a = kVar;
    }

    public void a(int i4, o oVar) {
        k kVar = this.f6296a;
        kVar.d();
        kVar.f6301f = oVar;
        kVar.f6300e = new C0013n(2, i4, 6);
        kVar.f6302h.e(kVar);
        B2.b bVar = oVar.f5715j;
        kVar.f6302h = new f(bVar != null ? (q) bVar.n : null, kVar.f6297a);
        kVar.e(oVar);
        kVar.f6303i = true;
        if (kVar.f6300e.f308b == 3) {
            kVar.f6309p = false;
        }
        kVar.f6307m = null;
        kVar.f6302h.a(kVar);
    }

    public void b(double d, double d5, double[] dArr) {
        double[] dArr2 = new double[4];
        boolean z4 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d6 = dArr[12];
        double d7 = dArr[15];
        double d8 = d6 / d7;
        dArr2[1] = d8;
        dArr2[0] = d8;
        double d9 = dArr[13] / d7;
        dArr2[3] = d9;
        dArr2[2] = d9;
        p032h0.f fVar = new p032h0.f();
        fVar.f5785k = z4;
        fVar.f5786l = dArr;
        fVar.f5787m = dArr2;
        fVar.c(d, 0.0d);
        fVar.c(d, d5);
        fVar.c(0.0d, d5);
        k kVar = this.f6296a;
        double d10 = kVar.f6297a.getContext().getResources().getDisplayMetrics().density;
        kVar.f6307m = new Rect((int) (dArr2[0] * d10), (int) (dArr2[2] * d10), (int) Math.ceil(dArr2[1] * d10), (int) Math.ceil(dArr2[3] * d10));
    }

    public void c(q qVar) {
        q qVar2;
        int i4;
        int i5;
        k kVar = this.f6296a;
        View view = kVar.f6297a;
        if (!kVar.f6303i && (qVar2 = kVar.f6308o) != null && (i4 = qVar2.d) >= 0 && (i5 = qVar2.f5725e) > i4) {
            int i6 = i5 - i4;
            int i7 = qVar.f5725e;
            int i8 = qVar.d;
            boolean z4 = true;
            if (i6 == i7 - i8) {
                int i9 = 0;
                while (true) {
                    if (i9 >= i6) {
                        z4 = false;
                        break;
                    } else if (qVar2.f5722a.charAt(i9 + i4) != qVar.f5722a.charAt(i9 + i8)) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            kVar.f6303i = z4;
        }
        kVar.f6308o = qVar;
        kVar.f6302h.f(qVar);
        if (kVar.f6303i) {
            kVar.f6298b.restartInput(view);
            kVar.f6303i = false;
        }
    }
}
