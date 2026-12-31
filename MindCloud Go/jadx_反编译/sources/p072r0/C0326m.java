package p072r0;

import java.util.List;
import p006b0.P;
import p091v2.I;

/* JADX INFO: renamed from: r0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0326m implements e0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f8267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f8268l;

    public C0326m(e0 e0Var, List list) {
        this.f8267k = e0Var;
        this.f8268l = I.j(list);
    }

    @Override // p072r0.e0
    public final boolean c() {
        return this.f8267k.c();
    }

    @Override // p072r0.e0
    public final long i() {
        return this.f8267k.i();
    }

    @Override // p072r0.e0
    public final long q() {
        return this.f8267k.q();
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        return this.f8267k.s(p2);
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        this.f8267k.x(j4);
    }
}
