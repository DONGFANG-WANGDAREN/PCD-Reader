package Q3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    public static final c n = new c(1, 0, 1);

    @Override // Q3.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return this.f1410k == cVar.f1410k && this.f1411l == cVar.f1411l;
    }

    @Override // Q3.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f1410k * 31) + this.f1411l;
    }

    @Override // Q3.a
    public final boolean isEmpty() {
        return this.f1410k > this.f1411l;
    }

    @Override // Q3.a
    public final String toString() {
        return this.f1410k + ".." + this.f1411l;
    }
}
