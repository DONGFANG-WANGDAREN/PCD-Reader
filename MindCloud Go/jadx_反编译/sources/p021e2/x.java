package p021e2;

import com.google.android.gms.common.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class x extends p {
    public final /* synthetic */ a g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a aVar, int i4) {
        super(aVar, i4, null);
        this.g = aVar;
    }

    @Override // p021e2.p
    public final void a(p008b2.a aVar) {
        this.g.f4601s.a(aVar);
        System.currentTimeMillis();
    }

    @Override // p021e2.p
    public final boolean b() {
        this.g.f4601s.a(p008b2.a.f4327o);
        return true;
    }
}
