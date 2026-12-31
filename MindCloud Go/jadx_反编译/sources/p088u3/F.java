package p088u3;

import p097w3.d;
import p097w3.e;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f8686c;
    public final boolean d;

    public F(Object obj) {
        this.f8684a = obj;
        boolean z4 = obj instanceof d;
        this.f8685b = z4 ? null : obj;
        this.f8686c = e.a(obj);
        this.d = z4;
    }
}
