package U;

import android.util.SparseBooleanArray;
import android.view.KeyEvent;

/* JADX INFO: renamed from: U.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0088m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2205b = new SparseBooleanArray();

    public void a(int i4) {
        p000a.a.u(!this.f2204a);
        ((SparseBooleanArray) this.f2205b).append(i4, true);
    }

    public C0089n b() {
        p000a.a.u(!this.f2204a);
        this.f2204a = true;
        return new C0089n((SparseBooleanArray) this.f2205b);
    }

    public void c(boolean z4) {
        if (this.f2204a) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f2204a = true;
        F2.e eVar = (F2.e) this.f2205b;
        int i4 = eVar.f425c - 1;
        eVar.f425c = i4;
        boolean z5 = z4 | eVar.f424b;
        eVar.f424b = z5;
        if (i4 != 0 || z5) {
            return;
        }
        ((C1.i) eVar.f426e).S((KeyEvent) eVar.d);
    }
}
