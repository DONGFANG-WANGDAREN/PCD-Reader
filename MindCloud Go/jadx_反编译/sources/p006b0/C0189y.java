package p006b0;

import U.L;
import X.k;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.Scopes;
import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;

/* JADX INFO: renamed from: b0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0189y implements k, ScopeCallback, HintUtils.SentryConsumer {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f4321l;

    public /* synthetic */ C0189y(int i4, boolean z4) {
        this.f4320k = i4;
        this.f4321l = z4;
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public void accept(Object obj) {
        switch (this.f4320k) {
            case 4:
                ((Retryable) obj).setRetry(this.f4321l);
                break;
            default:
                ((Retryable) obj).setRetry(this.f4321l);
                break;
        }
    }

    @Override // X.k
    public void invoke(Object obj) {
        ((L) obj).k(this.f4321l);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f4320k) {
            case 1:
                Scopes.lambda$close$3(this.f4321l, iScope);
                break;
            case 2:
                Scopes.lambda$close$4(this.f4321l, iScope);
                break;
            default:
                Scopes.lambda$close$5(this.f4321l, iScope);
                break;
        }
    }
}
