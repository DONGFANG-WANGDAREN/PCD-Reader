package p091v2;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class P extends p0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f8924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8925l;

    public P(Object obj) {
        this.f8924k = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f8925l;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f8925l) {
            throw new NoSuchElementException();
        }
        this.f8925l = true;
        return this.f8924k;
    }
}
