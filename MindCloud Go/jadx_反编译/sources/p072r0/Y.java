package p072r0;

import K3.i;
import M.j;
import U.U;
import X.InterfaceC0132g;
import android.net.http.SslError;
import android.os.Message;
import android.util.Log;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import h3.b;
import h3.c;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import p054n1.k;
import p066q.a;
import p087u2.d;
import p088u3.C0342a;
import p088u3.G;
import p088u3.K;
import p088u3.N;
import p088u3.S;
import p095w1.g;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements InterfaceC0132g, d, b, c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8175k;

    public /* synthetic */ Y(int i4) {
        this.f8175k = i4;
    }

    @Override // h3.c
    public void V(Object obj) {
        switch (this.f8175k) {
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart'.", "");
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj2, (String) obj3, (String) list.get(2)));
                    }
                }
                break;
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 22:
            case 23:
            default:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest'.", "");
                    int i4 = N.f8713c;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i5 = N.f8713c;
                    } else {
                        Object obj4 = list2.get(0);
                        i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i6 = N.f8713c;
                    }
                }
                break;
            case 9:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage'.", "");
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj6, (String) obj7, (String) list3.get(2)));
                    }
                }
                break;
            case SentryLockReason.ANY /* 15 */:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView'.", "");
                    int i7 = K.f8702h;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        int i8 = K.f8702h;
                    } else {
                        Object obj8 = list4.get(0);
                        i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i9 = K.f8702h;
                    }
                }
                break;
            case 16:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged'.", "");
                    int i10 = K.f8702h;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        int i11 = K.f8702h;
                    } else {
                        Object obj10 = list5.get(0);
                        i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj10, (String) obj11, (String) list5.get(2)));
                        int i12 = K.f8702h;
                    }
                }
                break;
            case 17:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest'.", "");
                    int i13 = K.f8702h;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        int i14 = K.f8702h;
                    } else {
                        Object obj12 = list6.get(0);
                        i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj12, (String) obj13, (String) list6.get(2)));
                        int i15 = K.f8702h;
                    }
                }
                break;
            case 18:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView'.", "");
                    int i16 = K.f8702h;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        int i17 = K.f8702h;
                    } else {
                        Object obj14 = list7.get(0);
                        i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj14, (String) obj15, (String) list7.get(2)));
                        int i18 = K.f8702h;
                    }
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage'.", "");
                    int i19 = K.f8702h;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        int i20 = K.f8702h;
                    } else {
                        Object obj16 = list8.get(0);
                        i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        i.c(obj17, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj16, (String) obj17, (String) list8.get(2)));
                        int i21 = K.f8702h;
                    }
                }
                break;
            case 20:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt'.", "");
                    int i22 = K.f8702h;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        int i23 = K.f8702h;
                    } else {
                        Object obj18 = list9.get(0);
                        i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj18, (String) obj19, (String) list9.get(2)));
                        int i24 = K.f8702h;
                    }
                }
                break;
            case 21:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt'.", "");
                    int i25 = K.f8702h;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() <= 1) {
                        int i26 = K.f8702h;
                    } else {
                        Object obj20 = list10.get(0);
                        i.c(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list10.get(1);
                        i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj20, (String) obj21, (String) list10.get(2)));
                        int i27 = K.f8702h;
                    }
                }
                break;
            case 24:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged'.", "");
                    int i28 = S.n;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() <= 1) {
                        int i29 = S.n;
                    } else {
                        Object obj22 = list11.get(0);
                        i.c(obj22, "null cannot be cast to non-null type kotlin.String");
                        Object obj23 = list11.get(1);
                        i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj22, (String) obj23, (String) list11.get(2)));
                        int i30 = S.n;
                    }
                }
                break;
            case 25:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError'.", "");
                    int i31 = N.f8713c;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() <= 1) {
                        int i32 = N.f8713c;
                    } else {
                        Object obj24 = list12.get(0);
                        i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list12.get(1);
                        i.c(obj25, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj24, (String) obj25, (String) list12.get(2)));
                        int i33 = N.f8713c;
                    }
                }
                break;
            case 26:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource'.", "");
                    int i34 = N.f8713c;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() <= 1) {
                        int i35 = N.f8713c;
                    } else {
                        Object obj26 = list13.get(0);
                        i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list13.get(1);
                        i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj26, (String) obj27, (String) list13.get(2)));
                        int i36 = N.f8713c;
                    }
                }
                break;
            case 27:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest'.", "");
                    int i37 = N.f8713c;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        int i38 = N.f8713c;
                    } else {
                        Object obj28 = list14.get(0);
                        i.c(obj28, "null cannot be cast to non-null type kotlin.String");
                        Object obj29 = list14.get(1);
                        i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj28, (String) obj29, (String) list14.get(2)));
                        int i39 = N.f8713c;
                    }
                }
                break;
            case 28:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted'.", "");
                    int i40 = N.f8713c;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        int i41 = N.f8713c;
                    } else {
                        Object obj30 = list15.get(0);
                        i.c(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list15.get(1);
                        i.c(obj31, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj30, (String) obj31, (String) list15.get(2)));
                        int i42 = N.f8713c;
                    }
                }
                break;
        }
    }

    @Override // X.InterfaceC0132g
    public void accept(Object obj) {
        ((Z) obj).f8177b.getClass();
    }

    @Override // p087u2.d
    public Object apply(Object obj) {
        switch (this.f8175k) {
            case 1:
                return Integer.valueOf(((U) obj).f2119c);
            case 2:
                return Long.valueOf(((W0.a) obj).f2563b);
            default:
                return Long.valueOf(((W0.a) obj).f2564c);
        }
    }

    @Override // h3.b
    public void c(Object obj, p017d2.j jVar) {
        List listQ;
        List listQ2;
        List listQ3;
        List listQ4;
        List listQ5;
        List listQ6;
        List listQ7;
        G g;
        List listQ8;
        List listQ9;
        List listQ10;
        List listQ11;
        switch (this.f8175k) {
            case 4:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                i.c(obj2, "null cannot be cast to non-null type android.os.Message");
                try {
                    ((Message) obj2).sendToTarget();
                    listQ = p092v3.d.h(null);
                    break;
                } catch (Throwable th) {
                    if (th instanceof C0342a) {
                        C0342a c0342a = th;
                        listQ = f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                    } else {
                        listQ = f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                    }
                }
                jVar.V(listQ);
                return;
            case j.STRING_FIELD_NUMBER /* 5 */:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj3 = ((List) obj).get(0);
                i.c(obj3, "null cannot be cast to non-null type java.security.cert.Certificate");
                try {
                    try {
                        listQ2 = p092v3.d.h(((Certificate) obj3).getEncoded());
                    } catch (CertificateEncodingException e5) {
                        throw new RuntimeException(e5);
                    }
                } catch (Throwable th2) {
                    if (th2 instanceof C0342a) {
                        C0342a c0342a2 = th2;
                        listQ2 = f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                    } else {
                        listQ2 = f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                    }
                }
                jVar.V(listQ2);
                return;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj4 = ((List) obj).get(0);
                i.c(obj4, "null cannot be cast to non-null type android.webkit.WebChromeClient.CustomViewCallback");
                try {
                    ((WebChromeClient.CustomViewCallback) obj4).onCustomViewHidden();
                    listQ3 = p092v3.d.h(null);
                    break;
                } catch (Throwable th3) {
                    if (th3 instanceof C0342a) {
                        C0342a c0342a3 = th3;
                        listQ3 = f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                    } else {
                        listQ3 = f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                    }
                }
                jVar.V(listQ3);
                return;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 9:
            case SentryLockReason.ANY /* 15 */:
            case 16:
            case 17:
            case 18:
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 20:
            case 21:
            default:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj5 = ((List) obj).get(0);
                i.c(obj5, "null cannot be cast to non-null type android.webkit.WebStorage");
                try {
                    ((WebStorage) obj5).deleteAllData();
                    listQ11 = p092v3.d.h(null);
                    break;
                } catch (Throwable th4) {
                    if (th4 instanceof C0342a) {
                        C0342a c0342a4 = th4;
                        listQ11 = f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                    } else {
                        listQ11 = f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                    }
                }
                jVar.V(listQ11);
                return;
            case 8:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj6 = list.get(0);
                i.c(obj6, "null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback");
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj6;
                Object obj7 = list.get(1);
                i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj7;
                Object obj8 = list.get(2);
                i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj8).booleanValue();
                Object obj9 = list.get(3);
                i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    callback.invoke(str, zBooleanValue, ((Boolean) obj9).booleanValue());
                    listQ4 = p092v3.d.h(null);
                    break;
                } catch (Throwable th5) {
                    if (th5 instanceof C0342a) {
                        C0342a c0342a5 = th5;
                        listQ4 = f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                    } else {
                        listQ4 = f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                    }
                }
                jVar.V(listQ4);
                return;
            case 10:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj10 = list2.get(0);
                i.c(obj10, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                PermissionRequest permissionRequest = (PermissionRequest) obj10;
                Object obj11 = list2.get(1);
                i.c(obj11, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                try {
                    permissionRequest.grant((String[]) ((List) obj11).toArray(new String[0]));
                    listQ5 = p092v3.d.h(null);
                    break;
                } catch (Throwable th6) {
                    if (th6 instanceof C0342a) {
                        C0342a c0342a6 = th6;
                        listQ5 = f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                    } else {
                        listQ5 = f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                    }
                }
                jVar.V(listQ5);
                return;
            case 11:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj12 = ((List) obj).get(0);
                i.c(obj12, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                try {
                    ((PermissionRequest) obj12).deny();
                    listQ6 = p092v3.d.h(null);
                    break;
                } catch (Throwable th7) {
                    if (th7 instanceof C0342a) {
                        C0342a c0342a7 = th7;
                        listQ6 = f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                    } else {
                        listQ6 = f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                    }
                }
                jVar.V(listQ6);
                return;
            case 12:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj13 = ((List) obj).get(0);
                i.c(obj13, "null cannot be cast to non-null type android.net.http.SslError");
                try {
                    int primaryError = ((SslError) obj13).getPrimaryError();
                    if (primaryError == 0) {
                        g = G.NOT_YET_VALID;
                    } else if (primaryError == 1) {
                        g = G.EXPIRED;
                    } else if (primaryError == 2) {
                        g = G.ID_MISMATCH;
                    } else if (primaryError == 3) {
                        g = G.UNTRUSTED;
                    } else if (primaryError != 4) {
                        g = primaryError != 5 ? G.UNKNOWN : G.INVALID;
                    } else {
                        g = G.DATE_INVALID;
                    }
                    listQ7 = p092v3.d.h(g);
                    break;
                } catch (Throwable th8) {
                    if (th8 instanceof C0342a) {
                        C0342a c0342a8 = th8;
                        listQ7 = f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                    } else {
                        listQ7 = f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                    }
                }
                jVar.V(listQ7);
                return;
            case 13:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj14 = ((List) obj).get(0);
                i.c(obj14, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj14).cancel();
                    listQ8 = p092v3.d.h(null);
                    break;
                } catch (Throwable th9) {
                    if (th9 instanceof C0342a) {
                        C0342a c0342a9 = th9;
                        listQ8 = f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                    } else {
                        listQ8 = f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                    }
                }
                jVar.V(listQ8);
                return;
            case 14:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj15 = ((List) obj).get(0);
                i.c(obj15, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj15).proceed();
                    listQ9 = p092v3.d.h(null);
                    break;
                } catch (Throwable th10) {
                    if (th10 instanceof C0342a) {
                        C0342a c0342a10 = th10;
                        listQ9 = f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                    } else {
                        listQ9 = f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                    }
                }
                jVar.V(listQ9);
                return;
            case 22:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj16 = list3.get(0);
                i.c(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                WebSettings webSettings = (WebSettings) obj16;
                Object obj17 = list3.get(1);
                i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    k.i(webSettings, ((Boolean) obj17).booleanValue());
                    listQ10 = p092v3.d.h(null);
                    break;
                } catch (Throwable th11) {
                    if (th11 instanceof C0342a) {
                        C0342a c0342a11 = th11;
                        listQ10 = f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                    } else {
                        listQ10 = f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                    }
                }
                jVar.V(listQ10);
                return;
        }
    }

    public /* synthetic */ Y(int i4, Object obj) {
        this.f8175k = i4;
    }
}
