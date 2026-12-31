package p021e2;

import android.os.Bundle;
import com.google.android.gms.common.internal.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f5206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f5208c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f5209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f5210f;

    public p(a aVar, int i4, Bundle bundle) {
        this.f5210f = aVar;
        Boolean bool = Boolean.TRUE;
        this.f5208c = aVar;
        this.f5206a = bool;
        this.f5207b = false;
        this.d = i4;
        this.f5209e = bundle;
    }

    public abstract void a(p008b2.a aVar);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.f5206a = null;
        }
        synchronized (this.f5208c.u) {
            this.f5208c.u.remove(this);
        }
    }
}
