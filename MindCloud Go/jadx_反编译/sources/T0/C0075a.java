package T0;

import X.G;
import p104z0.C;

/* JADX INFO: renamed from: T0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0075a implements C {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1835k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1837m;
    public int n;

    public /* synthetic */ C0075a() {
    }

    public String toString() {
        switch (this.f1835k) {
            case 0:
                StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
                sb.append(G.X(this.f1836l));
                sb.append(", size=");
                sb.append(this.f1837m);
                sb.append(", minHeaderSize=");
                return p066q.a.e(sb, this.n, "}");
            default:
                return super.toString();
        }
    }

    public C0075a(long j4, int i4, int i5) {
        this.f1836l = i4;
        this.f1837m = j4;
        this.n = i5;
    }
}
