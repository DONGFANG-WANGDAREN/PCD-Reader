package T0;

import p015d0.C0195e;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1852c;

    public C0195e a() {
        if (this.f1850a || !(this.f1851b || this.f1852c)) {
            return new C0195e(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
