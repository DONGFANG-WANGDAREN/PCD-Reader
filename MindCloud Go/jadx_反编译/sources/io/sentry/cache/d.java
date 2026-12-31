package io.sentry.cache;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ PersistingScopeObserver f6660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Map f6661m;

    public /* synthetic */ d(PersistingScopeObserver persistingScopeObserver, Map map, int i4) {
        this.f6659k = i4;
        this.f6660l = persistingScopeObserver;
        this.f6661m = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6659k) {
            case 0:
                this.f6660l.lambda$setExtras$5(this.f6661m);
                break;
            default:
                this.f6660l.lambda$setTags$4(this.f6661m);
                break;
        }
    }
}
