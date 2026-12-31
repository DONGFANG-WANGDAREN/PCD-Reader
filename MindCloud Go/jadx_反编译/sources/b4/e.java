package b4;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h {
    public static final e n;

    static {
        int i4 = k.f4395c;
        int i5 = k.d;
        long j4 = k.f4396e;
        String str = k.f4393a;
        e eVar = new e();
        eVar.f4389m = new c(i4, i5, j4, str);
        n = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // U3.r
    public final String toString() {
        return "Dispatchers.Default";
    }
}
