package p013c2;

import p008b2.c;

/* JADX INFO: loaded from: classes.dex */
public final class k extends UnsupportedOperationException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f4532k;

    public k(c cVar) {
        this.f4532k = cVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f4532k));
    }
}
