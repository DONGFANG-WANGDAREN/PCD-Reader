package p088u3;

import android.webkit.DownloadListener;
import io.sentry.android.replay.capture.a;

/* JADX INFO: renamed from: u3.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0354m implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0350i f8763a;

    public C0354m(C0350i c0350i) {
        this.f8763a = c0350i;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j4) {
        this.f8763a.f8751a.f(new a(this, str, str2, str3, str4, j4));
    }
}
