package T0;

import p104z0.C;

/* JADX INFO: loaded from: classes.dex */
public final class p implements C {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f1919l = new p(true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p f1920m = new p(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1921k;

    public p(boolean z4) {
        this.f1921k = z4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IncorrectFragmentation{expected=");
        sb.append(!this.f1921k);
        sb.append("}");
        return sb.toString();
    }
}
