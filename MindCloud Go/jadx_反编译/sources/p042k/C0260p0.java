package p042k;

/* JADX INFO: renamed from: k.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0260p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7101c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7103f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7104h;

    public final void a(int i4, int i5) {
        this.f7101c = i4;
        this.d = i5;
        this.f7104h = true;
        if (this.g) {
            if (i5 != Integer.MIN_VALUE) {
                this.f7099a = i5;
            }
            if (i4 != Integer.MIN_VALUE) {
                this.f7100b = i4;
                return;
            }
            return;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f7099a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f7100b = i5;
        }
    }
}
