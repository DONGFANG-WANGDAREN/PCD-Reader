package p098x0;

import U.c0;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f9180a = new o();

    public final void a() {
        try {
            ((p) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(c0.class).newInstance(this.f9180a)).a();
        } catch (Exception e5) {
            throw new IllegalStateException(e5);
        }
    }
}
