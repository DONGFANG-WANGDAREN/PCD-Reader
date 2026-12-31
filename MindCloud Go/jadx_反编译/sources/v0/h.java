package v0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8867c;
    public final int d;

    public h(int i4, int i5, int i6, int i7) {
        this.f8865a = i4;
        this.f8866b = i5;
        this.f8867c = i6;
        this.d = i7;
    }

    public final boolean a(int i4) {
        if (i4 == 1) {
            if (this.f8865a - this.f8866b <= 1) {
                return false;
            }
        } else if (this.f8867c - this.d <= 1) {
            return false;
        }
        return true;
    }
}
