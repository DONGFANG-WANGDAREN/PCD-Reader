package p043k0;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7250c;

    public t(String str, boolean z4, boolean z5) {
        this.f7248a = str;
        this.f7249b = z4;
        this.f7250c = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == t.class) {
            t tVar = (t) obj;
            if (TextUtils.equals(this.f7248a, tVar.f7248a) && this.f7249b == tVar.f7249b && this.f7250c == tVar.f7250c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f7248a.hashCode() + 31) * 31) + (this.f7249b ? 1231 : 1237)) * 31) + (this.f7250c ? 1231 : 1237);
    }
}
