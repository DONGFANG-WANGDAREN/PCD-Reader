package p028g1;

import X.r;
import android.util.SparseArray;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f5528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5530c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f5532f;
    public byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f5535j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5537l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f5540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f5541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5543s;
    public final SparseArray d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f5531e = new SparseArray();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f5538m = new n();
    public n n = new n();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5536k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5539o = false;

    public o(F f3, boolean z4, boolean z5) {
        this.f5528a = f3;
        this.f5529b = z4;
        this.f5530c = z5;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f5532f = new r(bArr, 0, 0);
        n nVar = this.n;
        nVar.f5516b = false;
        nVar.f5515a = false;
    }
}
