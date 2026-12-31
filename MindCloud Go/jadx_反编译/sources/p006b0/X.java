package p006b0;

import android.util.Pair;
import p011c0.f;
import p058o0.g;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a0 f4126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Pair f4127m;
    public final /* synthetic */ g n;

    public /* synthetic */ X(a0 a0Var, Pair pair, g gVar, int i4) {
        this.f4125k = i4;
        this.f4126l = a0Var;
        this.f4127m = pair;
        this.n = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4125k) {
            case 0:
                f fVar = this.f4126l.f4152b.f4181h;
                Pair pair = this.f4127m;
                int iIntValue = ((Integer) pair.first).intValue();
                B b5 = (B) pair.second;
                b5.getClass();
                fVar.h(iIntValue, b5, this.n);
                break;
            default:
                f fVar2 = this.f4126l.f4152b.f4181h;
                Pair pair2 = this.f4127m;
                fVar2.C(((Integer) pair2.first).intValue(), (B) pair2.second, this.n);
                break;
        }
    }
}
