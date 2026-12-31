package p065p3;

import B3.c;
import N.e;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u extends c {
    public Set n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map f7934o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Iterator f7935p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f7936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7937r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f7938s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ I f7939t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(I i4, c cVar) {
        super(cVar);
        this.f7939t = i4;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.f7938s = obj;
        this.u |= Integer.MIN_VALUE;
        return I.b(this.f7939t, null, this);
    }
}
