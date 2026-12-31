package S3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterable, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ T3.c f1825k;

    public e(T3.c cVar) {
        this.f1825k = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new T3.b(this.f1825k);
    }
}
