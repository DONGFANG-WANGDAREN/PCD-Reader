package K3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements R3.a, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient R3.a f885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Class f887m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f889p;

    public c(Object obj, Class cls, String str, String str2, boolean z4) {
        this.f886l = obj;
        this.f887m = cls;
        this.n = str;
        this.f888o = str2;
        this.f889p = z4;
    }

    public abstract R3.a b();

    public final d c() {
        boolean z4 = this.f889p;
        Class cls = this.f887m;
        if (!z4) {
            return s.a(cls);
        }
        s.f901a.getClass();
        return new l(cls);
    }
}
