package p025f1;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f5339l;

    public g(int i4, c cVar) {
        this.f5338k = i4;
        this.f5339l = cVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f5338k, ((g) obj).f5338k);
    }
}
