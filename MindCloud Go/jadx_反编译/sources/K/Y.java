package K;

import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends B3.c {
    public FileOutputStream n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FileOutputStream f768o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f769p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z f770q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f771r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z z4, B3.c cVar) {
        super(cVar);
        this.f770q = z4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f769p = obj;
        this.f771r |= Integer.MIN_VALUE;
        return this.f770q.b(null, this);
    }
}
