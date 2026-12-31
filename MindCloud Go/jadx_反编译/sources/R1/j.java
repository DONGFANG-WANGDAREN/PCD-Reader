package R1;

import android.graphics.RectF;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f1688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1690c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1692f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f1694i = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1695j;

    public j(h hVar) {
        this.f1688a = hVar;
        this.f1695j = (int) TypedValue.applyDimension(1, 20, hVar.getContext().getResources().getDisplayMetrics());
    }
}
