package io.flutter.plugins.urllauncher;

import S2.d;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k2.a;
import p070q3.g;
import p070q3.i;

/* JADX INFO: loaded from: classes.dex */
public class WebViewActivity extends Activity {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f6405o = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WebView f6408m;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f6406k = new d(3, this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f6407l = new g();
    public final IntentFilter n = new IntentFilter("close action");

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> map;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f6408m = webView;
        setContentView(webView);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        boolean booleanExtra = intent.getBooleanExtra("enableJavaScript", false);
        boolean booleanExtra2 = intent.getBooleanExtra("enableDomStorage", false);
        Bundle bundleExtra = intent.getBundleExtra("com.android.browser.headers");
        if (bundleExtra == null) {
            map = Collections.EMPTY_MAP;
        } else {
            HashMap map2 = new HashMap();
            for (String str : bundleExtra.keySet()) {
                map2.put(str, bundleExtra.getString(str));
            }
            map = map2;
        }
        this.f6408m.loadUrl(stringExtra, map);
        this.f6408m.getSettings().setJavaScriptEnabled(booleanExtra);
        this.f6408m.getSettings().setDomStorageEnabled(booleanExtra2);
        this.f6408m.setWebViewClient(this.f6407l);
        this.f6408m.getSettings().setSupportMultipleWindows(true);
        this.f6408m.setWebChromeClient(new i(this));
        a.C(this, this.f6406k, this.n);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f6406k);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        if (i4 != 4 || !this.f6408m.canGoBack()) {
            return super.onKeyDown(i4, keyEvent);
        }
        this.f6408m.goBack();
        return true;
    }
}
