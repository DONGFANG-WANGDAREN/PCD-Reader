package io.sentry.android.ndk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6639k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ NdkScopeObserver f6640l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f6641m;

    public /* synthetic */ c(NdkScopeObserver ndkScopeObserver, String str, int i4) {
        this.f6639k = i4;
        this.f6640l = ndkScopeObserver;
        this.f6641m = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6639k) {
            case 0:
                this.f6640l.lambda$removeTag$3(this.f6641m);
                break;
            case 1:
                this.f6640l.lambda$removeExtra$5(this.f6641m);
                break;
            default:
                this.f6640l.lambda$addAttachment$7(this.f6641m);
                break;
        }
    }
}
