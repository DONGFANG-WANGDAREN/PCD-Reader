package io.sentry.android.ndk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ NdkScopeObserver f6637l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f6638m;
    public final /* synthetic */ String n;

    public /* synthetic */ b(NdkScopeObserver ndkScopeObserver, String str, String str2, int i4) {
        this.f6636k = i4;
        this.f6637l = ndkScopeObserver;
        this.f6638m = str;
        this.n = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6636k) {
            case 0:
                this.f6637l.lambda$setExtra$4(this.f6638m, this.n);
                break;
            default:
                this.f6637l.lambda$setTag$2(this.f6638m, this.n);
                break;
        }
    }
}
