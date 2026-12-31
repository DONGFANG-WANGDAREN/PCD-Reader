package Y;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3023k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3024l;

    public /* synthetic */ f() {
    }

    public static String c(int i4) {
        return "" + ((char) ((i4 >> 24) & 255)) + ((char) ((i4 >> 16) & 255)) + ((char) ((i4 >> 8) & 255)) + ((char) (i4 & 255));
    }

    public void b(int i4) {
        this.f3024l = i4 | this.f3024l;
    }

    public boolean d(int i4) {
        return (this.f3024l & i4) == i4;
    }

    public String toString() {
        switch (this.f3023k) {
            case 0:
                return c(this.f3024l);
            default:
                return super.toString();
        }
    }

    public f(int i4) {
        this.f3024l = i4;
    }
}
