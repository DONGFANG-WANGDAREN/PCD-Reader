package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class N implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0137a f3672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f3673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0151o f3674c;

    public N(d0 d0Var, C0151o c0151o, AbstractC0137a abstractC0137a) {
        this.f3673b = d0Var;
        c0151o.getClass();
        this.f3674c = c0151o;
        this.f3672a = abstractC0137a;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void a(Object obj, Object obj2) {
        W.k(this.f3673b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void b(Object obj, E e5) {
        this.f3674c.getClass();
        A2.j.r(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final int c(AbstractC0157v abstractC0157v) {
        this.f3673b.getClass();
        return abstractC0157v.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void d(Object obj) {
        this.f3673b.getClass();
        c0 c0Var = ((AbstractC0157v) obj).unknownFields;
        if (c0Var.f3708e) {
            c0Var.f3708e = false;
        }
        this.f3674c.getClass();
        A2.j.r(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final boolean e(Object obj) {
        this.f3674c.getClass();
        A2.j.r(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final boolean f(AbstractC0157v abstractC0157v, AbstractC0157v abstractC0157v2) {
        this.f3673b.getClass();
        return abstractC0157v.unknownFields.equals(abstractC0157v2.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void g(Object obj, C0147k c0147k, C0150n c0150n) {
        this.f3673b.getClass();
        d0.a(obj);
        this.f3674c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final int h(AbstractC0157v abstractC0157v) {
        this.f3673b.getClass();
        c0 c0Var = abstractC0157v.unknownFields;
        int i4 = c0Var.d;
        if (i4 != -1) {
            return i4;
        }
        int iH0 = 0;
        for (int i5 = 0; i5 < c0Var.f3705a; i5++) {
            int i6 = c0Var.f3706b[i5] >>> 3;
            iH0 += C0148l.h0(3, (C0143g) c0Var.f3707c[i5]) + C0148l.k0(i6) + C0148l.j0(2) + (C0148l.j0(1) * 2);
        }
        c0Var.d = iH0;
        return iH0;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final AbstractC0157v i() {
        AbstractC0137a abstractC0137a = this.f3672a;
        return abstractC0137a instanceof AbstractC0157v ? ((AbstractC0157v) abstractC0137a).i() : ((AbstractC0155t) ((AbstractC0157v) abstractC0137a).c(5)).b();
    }
}
