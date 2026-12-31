package io.sentry.android.core.internal.util;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AndroidConnectionStatusProvider f6575l;

    public /* synthetic */ a(AndroidConnectionStatusProvider androidConnectionStatusProvider, int i4) {
        this.f6574k = i4;
        this.f6575l = androidConnectionStatusProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6574k) {
            case 0:
                this.f6575l.lambda$onBackground$3();
                break;
            case 1:
                this.f6575l.lambda$close$1();
                break;
            case 2:
                this.f6575l.lambda$onForeground$2();
                break;
            default:
                this.f6575l.lambda$new$0();
                break;
        }
    }
}
