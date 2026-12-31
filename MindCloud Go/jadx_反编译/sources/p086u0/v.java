package p086u0;

import U.a0;
import java.util.Objects;
import p000a.a;
import p006b0.l0;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0[] f8642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r[] f8643c;
    public final a0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8644e;

    public v(l0[] l0VarArr, r[] rVarArr, a0 a0Var, Object obj) {
        a.i(l0VarArr.length == rVarArr.length);
        this.f8642b = l0VarArr;
        this.f8643c = (r[]) rVarArr.clone();
        this.d = a0Var;
        this.f8644e = obj;
        this.f8641a = l0VarArr.length;
    }

    public final boolean a(v vVar, int i4) {
        return vVar != null && Objects.equals(this.f8642b[i4], vVar.f8642b[i4]) && Objects.equals(this.f8643c[i4], vVar.f8643c[i4]);
    }

    public final boolean b(int i4) {
        return this.f8642b[i4] != null;
    }
}
