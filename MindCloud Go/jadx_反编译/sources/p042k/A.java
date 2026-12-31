package p042k;

import p030g3.n;

/* JADX INFO: loaded from: classes.dex */
public final class A extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B f6892m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B b5) {
        super(12, b5);
        this.f6892m = b5;
    }

    @Override // p030g3.n, p042k.InterfaceC0278z
    public final void b(int i4) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i4);
    }

    @Override // p030g3.n, p042k.InterfaceC0278z
    public final void m(int i4) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i4);
    }
}
