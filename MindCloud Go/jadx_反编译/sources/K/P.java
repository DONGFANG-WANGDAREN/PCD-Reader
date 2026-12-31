package K;

import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class P extends B3.c {
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FileInputStream f741o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f742p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Q f743q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f744r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Q q4, B3.c cVar) {
        super(cVar);
        this.f743q = q4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f742p = obj;
        this.f744r |= Integer.MIN_VALUE;
        return Q.a(this.f743q, this);
    }
}
