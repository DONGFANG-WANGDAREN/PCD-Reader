package p088u3;

import android.webkit.JavascriptInterface;
import io.sentry.android.ndk.a;

/* JADX INFO: renamed from: u3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0357p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0350i f8773b;

    public C0357p(String str, C0350i c0350i) {
        this.f8772a = str;
        this.f8773b = c0350i;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        this.f8773b.f8751a.f(new a(21, this, str));
    }
}
