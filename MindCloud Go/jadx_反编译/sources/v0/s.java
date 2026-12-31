package v0;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final B.c g = new B.c(16);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final B.c f8890h = new B.c(17);
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8895f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r[] f8892b = new r[5];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8891a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8893c = -1;

    public final void a(float f3, int i4) {
        r rVar;
        int i5 = this.f8893c;
        ArrayList arrayList = this.f8891a;
        if (i5 != 1) {
            Collections.sort(arrayList, g);
            this.f8893c = 1;
        }
        int i6 = this.f8895f;
        r[] rVarArr = this.f8892b;
        if (i6 > 0) {
            int i7 = i6 - 1;
            this.f8895f = i7;
            rVar = rVarArr[i7];
        } else {
            rVar = new r();
        }
        int i8 = this.d;
        this.d = i8 + 1;
        rVar.f8887a = i8;
        rVar.f8888b = i4;
        rVar.f8889c = f3;
        arrayList.add(rVar);
        this.f8894e += i4;
        while (true) {
            int i9 = this.f8894e;
            if (i9 <= 2000) {
                return;
            }
            int i10 = i9 - 2000;
            r rVar2 = (r) arrayList.get(0);
            int i11 = rVar2.f8888b;
            if (i11 <= i10) {
                this.f8894e -= i11;
                arrayList.remove(0);
                int i12 = this.f8895f;
                if (i12 < 5) {
                    this.f8895f = i12 + 1;
                    rVarArr[i12] = rVar2;
                }
            } else {
                rVar2.f8888b = i11 - i10;
                this.f8894e -= i10;
            }
        }
    }

    public final float b() {
        int i4 = this.f8893c;
        ArrayList arrayList = this.f8891a;
        if (i4 != 0) {
            Collections.sort(arrayList, f8890h);
            this.f8893c = 0;
        }
        float f3 = 0.5f * this.f8894e;
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            r rVar = (r) arrayList.get(i6);
            i5 += rVar.f8888b;
            if (i5 >= f3) {
                return rVar.f8889c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((r) arrayList.get(arrayList.size() - 1)).f8889c;
    }
}
