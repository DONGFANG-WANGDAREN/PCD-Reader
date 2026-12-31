package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0163b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f3798b;

    public C0163b(int i4, Method method) {
        this.f3797a = i4;
        this.f3798b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0163b)) {
            return false;
        }
        C0163b c0163b = (C0163b) obj;
        return this.f3797a == c0163b.f3797a && this.f3798b.getName().equals(c0163b.f3798b.getName());
    }

    public final int hashCode() {
        return this.f3798b.getName().hashCode() + (this.f3797a * 31);
    }
}
