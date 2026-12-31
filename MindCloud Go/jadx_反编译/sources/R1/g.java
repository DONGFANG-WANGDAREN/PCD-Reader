package R1;

import android.os.AsyncTask;
import com.shockwave.pdfium.PdfiumCore;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1.l f1636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1637b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U2.a f1638c;
    public U2.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public U2.a f1639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public U2.a f1640f;
    public T1.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f1644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1646m;
    public Y1.a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f1650r;

    public g(h hVar, C1.l lVar) {
        this.f1650r = hVar;
        T1.a aVar = new T1.a();
        aVar.f1992a = hVar;
        this.g = aVar;
        this.f1641h = 0;
        this.f1642i = false;
        this.f1643j = false;
        this.f1644k = null;
        this.f1645l = true;
        this.f1646m = false;
        this.n = Y1.a.f3122k;
        this.f1647o = false;
        this.f1648p = false;
        this.f1649q = false;
        this.f1636a = lVar;
    }

    public final void a() {
        h hVar = this.f1650r;
        if (!hVar.f1670U) {
            hVar.f1671V = this;
            return;
        }
        hVar.p();
        hVar.f1651A.getClass();
        Q2.b bVar = hVar.f1651A;
        bVar.f1401k = this.f1638c;
        bVar.getClass();
        Q2.b bVar2 = hVar.f1651A;
        bVar2.n = this.d;
        bVar2.f1403m = this.f1639e;
        bVar2.getClass();
        Q2.b bVar3 = hVar.f1651A;
        bVar3.f1402l = this.f1640f;
        bVar3.f1404o = this.g;
        hVar.setSwipeEnabled(this.f1637b);
        hVar.setNightMode(this.f1649q);
        hVar.f1658H = true;
        hVar.setDefaultPage(this.f1641h);
        hVar.setSwipeVertical(true ^ this.f1642i);
        hVar.f1662M = this.f1643j;
        hVar.setScrollHandle(null);
        hVar.f1664O = this.f1645l;
        hVar.setSpacing(0);
        hVar.setAutoSpacing(this.f1646m);
        hVar.setPageFitPolicy(this.n);
        hVar.setFitEachPage(false);
        hVar.setPageSnap(this.f1648p);
        hVar.setPageFling(this.f1647o);
        String str = this.f1644k;
        if (!hVar.f1682v) {
            throw new IllegalStateException("Don't call load on a PDF View without recycling it first.");
        }
        hVar.f1682v = false;
        PdfiumCore pdfiumCore = hVar.f1661K;
        e eVar = new e();
        eVar.f1628e = this.f1636a;
        eVar.f1625a = false;
        eVar.f1626b = new WeakReference(hVar);
        eVar.d = str;
        eVar.f1627c = pdfiumCore;
        hVar.f1683w = eVar;
        eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
