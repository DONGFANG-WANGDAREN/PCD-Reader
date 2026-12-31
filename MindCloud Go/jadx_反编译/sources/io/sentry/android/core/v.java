package io.sentry.android.core;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f6618l;

    public /* synthetic */ v(KeyEvent.Callback callback, int i4) {
        this.f6617k = i4;
        this.f6618l = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6617k) {
            case 0:
                ((SentryUserFeedbackButton) this.f6618l).lambda$setOnClickListener$0(view);
                break;
            default:
                ((SentryUserFeedbackDialog) this.f6618l).lambda$onCreate$1(view);
                break;
        }
    }
}
