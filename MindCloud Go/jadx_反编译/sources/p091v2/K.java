package p091v2;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8915c;

    public K(Object obj, Object obj2, Object obj3) {
        this.f8913a = obj;
        this.f8914b = obj2;
        this.f8915c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f8913a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f8914b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f8915c);
        return new IllegalArgumentException(sb.toString());
    }
}
