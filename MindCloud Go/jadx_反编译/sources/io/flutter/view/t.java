package io.flutter.view;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6538b;

    public t(View view, int i4) {
        this.f6537a = view;
        this.f6538b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f6538b == tVar.f6538b && this.f6537a.equals(tVar.f6537a);
    }

    public final int hashCode() {
        return ((this.f6537a.hashCode() + 31) * 31) + this.f6538b;
    }
}
