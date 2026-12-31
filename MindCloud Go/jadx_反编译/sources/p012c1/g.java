package p012c1;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4507c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4508e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4514l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f4516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f4517p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f4519r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f4521t;
    public String u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4509f = -1;
    public int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4510h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4511i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4512j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4515m = -1;
    public int n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4518q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4520s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i4;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f4507c && gVar.f4507c) {
                this.f4506b = gVar.f4506b;
                this.f4507c = true;
            }
            if (this.f4510h == -1) {
                this.f4510h = gVar.f4510h;
            }
            if (this.f4511i == -1) {
                this.f4511i = gVar.f4511i;
            }
            if (this.f4505a == null && (str = gVar.f4505a) != null) {
                this.f4505a = str;
            }
            if (this.f4509f == -1) {
                this.f4509f = gVar.f4509f;
            }
            if (this.g == -1) {
                this.g = gVar.g;
            }
            if (this.n == -1) {
                this.n = gVar.n;
            }
            if (this.f4516o == null && (alignment2 = gVar.f4516o) != null) {
                this.f4516o = alignment2;
            }
            if (this.f4517p == null && (alignment = gVar.f4517p) != null) {
                this.f4517p = alignment;
            }
            if (this.f4518q == -1) {
                this.f4518q = gVar.f4518q;
            }
            if (this.f4512j == -1) {
                this.f4512j = gVar.f4512j;
                this.f4513k = gVar.f4513k;
            }
            if (this.f4519r == null) {
                this.f4519r = gVar.f4519r;
            }
            if (this.f4520s == Float.MAX_VALUE) {
                this.f4520s = gVar.f4520s;
            }
            if (this.f4521t == null) {
                this.f4521t = gVar.f4521t;
            }
            if (this.u == null) {
                this.u = gVar.u;
            }
            if (!this.f4508e && gVar.f4508e) {
                this.d = gVar.d;
                this.f4508e = true;
            }
            if (this.f4515m != -1 || (i4 = gVar.f4515m) == -1) {
                return;
            }
            this.f4515m = i4;
        }
    }
}
