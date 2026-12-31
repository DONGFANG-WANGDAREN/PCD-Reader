package p098x0;

import X.AbstractC0126a;
import android.content.Context;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0390e f9214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f9216c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f9217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9218f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9223l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9224m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9225o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9226p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f9227q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f9228r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f9229s;

    public y(Context context) {
        this.f9215b = context;
        C0390e c0390e = new C0390e();
        c0390e.f9111a = new C0389d();
        c0390e.f9112b = new C0389d();
        c0390e.d = -9223372036854775807L;
        this.f9214a = c0390e;
        this.f9218f = -1.0f;
        this.f9220i = 1.0f;
        this.f9221j = 0;
    }

    public final void a() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f9217e) == null || this.f9221j == Integer.MIN_VALUE || this.f9219h == 0.0f || !surface.isValid()) {
            return;
        }
        this.f9219h = 0.0f;
        try {
            this.f9217e.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e5) {
            AbstractC0126a.f("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e5);
        }
    }

    public final void b() {
        this.f9224m = 0L;
        this.f9227q = -1L;
        this.n = -1L;
        this.f9222k = 0L;
        this.f9223l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    public final void c() {
        float f3;
        float f5;
        if (Build.VERSION.SDK_INT < 30 || this.f9217e == null) {
            return;
        }
        C0390e c0390e = this.f9214a;
        if (!c0390e.f9111a.a()) {
            f3 = this.f9218f;
        } else if (c0390e.f9111a.a()) {
            C0389d c0389d = c0390e.f9111a;
            long j4 = c0389d.f9108e;
            f3 = (float) (1.0E9d / (j4 != 0 ? c0389d.f9109f / j4 : 0L));
        } else {
            f3 = -1.0f;
        }
        float f6 = this.g;
        if (f3 == f6) {
            return;
        }
        if (f3 != -1.0f && f6 != -1.0f) {
            if (c0390e.f9111a.a()) {
                if ((c0390e.f9111a.a() ? c0390e.f9111a.f9109f : -9223372036854775807L) >= 5000000000L) {
                    f5 = 0.1f;
                } else {
                    f5 = 1.0f;
                }
            } else {
                f5 = 1.0f;
            }
            if (Math.abs(f3 - this.g) < f5) {
                return;
            }
        } else if (f3 == -1.0f && c0390e.f9114e < 30) {
            return;
        }
        this.g = f3;
        d(false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    public final void d(boolean z4) {
        Surface surface;
        float f3;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f9217e) == null || this.f9221j == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.d) {
            float f5 = this.g;
            if (f5 != -1.0f) {
                f3 = f5 * this.f9220i;
            } else {
                f3 = 0.0f;
            }
        } else {
            f3 = 0.0f;
        }
        if (z4 || this.f9219h != f3) {
            this.f9219h = f3;
            try {
                this.f9217e.setFrameRate(f3, f3 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e5) {
                AbstractC0126a.f("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e5);
            }
        }
    }
}
