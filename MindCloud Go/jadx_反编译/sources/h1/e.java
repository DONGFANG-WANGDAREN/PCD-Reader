package h1;

import X.s;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5958b;

    public /* synthetic */ e(int i4, long j4, boolean z4) {
        this.f5957a = i4;
        this.f5958b = j4;
    }

    public static e b(p pVar, s sVar) {
        pVar.D(sVar.f2798a, 0, 8);
        sVar.M(0);
        return new e(sVar.m(), sVar.q(), false);
    }

    public boolean a() {
        int i4 = this.f5957a;
        return i4 == 0 || i4 == 1;
    }

    public e(long j4, int i4) {
        p000a.a.i(j4 >= 0);
        this.f5957a = i4;
        this.f5958b = j4;
    }
}
