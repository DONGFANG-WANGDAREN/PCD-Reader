package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0155t implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC0157v f3776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractC0157v f3777l;

    public AbstractC0155t(AbstractC0157v abstractC0157v) {
        this.f3776k = abstractC0157v;
        if (abstractC0157v.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f3777l = abstractC0157v.i();
    }

    public final AbstractC0157v a() {
        AbstractC0157v abstractC0157vB = b();
        abstractC0157vB.getClass();
        if (AbstractC0157v.f(abstractC0157vB, true)) {
            return abstractC0157vB;
        }
        throw new b0();
    }

    public final AbstractC0157v b() {
        if (!this.f3777l.g()) {
            return this.f3777l;
        }
        AbstractC0157v abstractC0157v = this.f3777l;
        abstractC0157v.getClass();
        S s4 = S.f3677c;
        s4.getClass();
        s4.a(abstractC0157v.getClass()).d(abstractC0157v);
        abstractC0157v.h();
        return this.f3777l;
    }

    public final void c() {
        if (this.f3777l.g()) {
            return;
        }
        AbstractC0157v abstractC0157vI = this.f3776k.i();
        AbstractC0157v abstractC0157v = this.f3777l;
        S s4 = S.f3677c;
        s4.getClass();
        s4.a(abstractC0157vI.getClass()).a(abstractC0157vI, abstractC0157v);
        this.f3777l = abstractC0157vI;
    }

    public final Object clone() {
        AbstractC0155t abstractC0155t = (AbstractC0155t) this.f3776k.c(5);
        abstractC0155t.f3777l = b();
        return abstractC0155t;
    }
}
