package p006b0;

import android.util.Pair;
import p011c0.f;
import p058o0.g;
import p072r0.B;
import p072r0.C0332t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a0 f4129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Pair f4130m;
    public final /* synthetic */ C0332t n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f4131o;

    public /* synthetic */ Y(a0 a0Var, Pair pair, C0332t c0332t, g gVar, int i4) {
        this.f4128k = i4;
        this.f4129l = a0Var;
        this.f4130m = pair;
        this.n = c0332t;
        this.f4131o = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4128k) {
            case 0:
                f fVar = this.f4129l.f4152b.f4181h;
                Pair pair = this.f4130m;
                fVar.o(((Integer) pair.first).intValue(), (B) pair.second, this.n, this.f4131o);
                break;
            default:
                f fVar2 = this.f4129l.f4152b.f4181h;
                Pair pair2 = this.f4130m;
                fVar2.f(((Integer) pair2.first).intValue(), (B) pair2.second, this.n, this.f4131o);
                break;
        }
    }
}
