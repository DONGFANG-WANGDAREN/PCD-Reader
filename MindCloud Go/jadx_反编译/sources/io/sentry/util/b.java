package io.sentry.util;

import K3.i;
import M.j;
import U.U;
import android.net.http.SslError;
import android.util.Log;
import io.sentry.IScope;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.List;
import p086u0.m;
import p088u3.C0342a;
import p088u3.C0344c;
import p088u3.C0347f;
import p088u3.C0349h;
import p088u3.C0350i;
import p088u3.C0354m;
import p088u3.C0357p;
import p088u3.G;
import p091v2.F;
import p091v2.I;
import p091v2.a0;
import p092v3.d;
import p095w1.g;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ScopeCallback, Scope.IWithPropagationContext, m, h3.c, h3.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6746l;

    public /* synthetic */ b(int i4, Object obj) {
        this.f6745k = i4;
        this.f6746l = obj;
    }

    @Override // h3.c
    public void V(Object obj) {
        switch (this.f6745k) {
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                long j4 = ((C0349h) this.f6746l).f8750k;
                if (!(obj instanceof List)) {
                    g.e(new C0342a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference'.", ""));
                    Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j4);
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj2, (String) obj3, (String) list.get(2)));
                        Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j4);
                    }
                }
                break;
            case 8:
                Object obj4 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj4, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance'.", "", "AndroidMessage");
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj5 = list2.get(0);
                        i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        Object obj6 = list2.get(1);
                        i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj5, (String) obj6, (String) list2.get(2)), "AndroidMessage", obj4);
                    }
                }
                break;
            case 9:
                Object obj7 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj7, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance'.", "", "Certificate");
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj8 = list3.get(0);
                        i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list3.get(1);
                        i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj8, (String) obj9, (String) list3.get(2)), "Certificate", obj7);
                    }
                }
                break;
            case 10:
                Object obj10 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj10, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance'.", "", "ClientCertRequest");
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj11 = list4.get(0);
                        i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        Object obj12 = list4.get(1);
                        i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj11, (String) obj12, (String) list4.get(2)), "ClientCertRequest", obj10);
                    }
                }
                break;
            case 11:
                Object obj13 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj13, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance'.", "", "ConsoleMessage");
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj14 = list5.get(0);
                        i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list5.get(1);
                        i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj14, (String) obj15, (String) list5.get(2)), "ConsoleMessage", obj13);
                    }
                }
                break;
            case 12:
                Object obj16 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj16, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance'.", "", "CookieManager");
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj17 = list6.get(0);
                        i.c(obj17, "null cannot be cast to non-null type kotlin.String");
                        Object obj18 = list6.get(1);
                        i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj17, (String) obj18, (String) list6.get(2)), "CookieManager", obj16);
                    }
                }
                break;
            case 13:
                Object obj19 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj19, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance'.", "", "CustomViewCallback");
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj20 = list7.get(0);
                        i.c(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list7.get(1);
                        i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj20, (String) obj21, (String) list7.get(2)), "CustomViewCallback", obj19);
                    }
                }
                break;
            case 14:
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 25:
            default:
                Object obj22 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj22, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance'.", "", "WebResourceRequest");
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj23 = list8.get(0);
                        i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                        Object obj24 = list8.get(1);
                        i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj23, (String) obj24, (String) list8.get(2)), "WebResourceRequest", obj22);
                    }
                }
                break;
            case SentryLockReason.ANY /* 15 */:
                Object obj25 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj25, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance'.", "", "FileChooserParams");
                } else {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        Object obj26 = list9.get(0);
                        i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list9.get(1);
                        i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj26, (String) obj27, (String) list9.get(2)), "FileChooserParams", obj25);
                    }
                }
                break;
            case 16:
                Object obj28 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj28, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance'.", "", "FlutterAssetManager");
                } else {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        Object obj29 = list10.get(0);
                        i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                        Object obj30 = list10.get(1);
                        i.c(obj30, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj29, (String) obj30, (String) list10.get(2)), "FlutterAssetManager", obj28);
                    }
                }
                break;
            case 17:
                Object obj31 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj31, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance'.", "", "GeolocationPermissionsCallback");
                } else {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        Object obj32 = list11.get(0);
                        i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list11.get(1);
                        i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj32, (String) obj33, (String) list11.get(2)), "GeolocationPermissionsCallback", obj31);
                    }
                }
                break;
            case 18:
                Object obj34 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj34, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance'.", "", "HttpAuthHandler");
                } else {
                    List list12 = (List) obj;
                    if (list12.size() > 1) {
                        Object obj35 = list12.get(0);
                        i.c(obj35, "null cannot be cast to non-null type kotlin.String");
                        Object obj36 = list12.get(1);
                        i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj35, (String) obj36, (String) list12.get(2)), "HttpAuthHandler", obj34);
                    }
                }
                break;
            case 20:
                Object obj37 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj37, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance'.", "", "PermissionRequest");
                } else {
                    List list13 = (List) obj;
                    if (list13.size() > 1) {
                        Object obj38 = list13.get(0);
                        i.c(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list13.get(1);
                        i.c(obj39, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj38, (String) obj39, (String) list13.get(2)), "PermissionRequest", obj37);
                    }
                }
                break;
            case 21:
                Object obj40 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj40, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance'.", "", "PrivateKey");
                } else {
                    List list14 = (List) obj;
                    if (list14.size() > 1) {
                        Object obj41 = list14.get(0);
                        i.c(obj41, "null cannot be cast to non-null type kotlin.String");
                        Object obj42 = list14.get(1);
                        i.c(obj42, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj41, (String) obj42, (String) list14.get(2)), "PrivateKey", obj40);
                    }
                }
                break;
            case 22:
                Object obj43 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj43, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance'.", "", "SslCertificate");
                } else {
                    List list15 = (List) obj;
                    if (list15.size() > 1) {
                        Object obj44 = list15.get(0);
                        i.c(obj44, "null cannot be cast to non-null type kotlin.String");
                        Object obj45 = list15.get(1);
                        i.c(obj45, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj44, (String) obj45, (String) list15.get(2)), "SslCertificate", obj43);
                    }
                }
                break;
            case 23:
                Object obj46 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj46, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance'.", "", "SslCertificateDName");
                } else {
                    List list16 = (List) obj;
                    if (list16.size() > 1) {
                        Object obj47 = list16.get(0);
                        i.c(obj47, "null cannot be cast to non-null type kotlin.String");
                        Object obj48 = list16.get(1);
                        i.c(obj48, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj47, (String) obj48, (String) list16.get(2)), "SslCertificateDName", obj46);
                    }
                }
                break;
            case 24:
                Object obj49 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj49, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance'.", "", "SslError");
                } else {
                    List list17 = (List) obj;
                    if (list17.size() > 1) {
                        Object obj50 = list17.get(0);
                        i.c(obj50, "null cannot be cast to non-null type kotlin.String");
                        Object obj51 = list17.get(1);
                        i.c(obj51, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj50, (String) obj51, (String) list17.get(2)), "SslError", obj49);
                    }
                }
                break;
            case 26:
                Object obj52 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj52, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance'.", "", "SslErrorHandler");
                } else {
                    List list18 = (List) obj;
                    if (list18.size() > 1) {
                        Object obj53 = list18.get(0);
                        i.c(obj53, "null cannot be cast to non-null type kotlin.String");
                        Object obj54 = list18.get(1);
                        i.c(obj54, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj53, (String) obj54, (String) list18.get(2)), "SslErrorHandler", obj52);
                    }
                }
                break;
            case 27:
                Object obj55 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj55, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance'.", "", "View");
                } else {
                    List list19 = (List) obj;
                    if (list19.size() > 1) {
                        Object obj56 = list19.get(0);
                        i.c(obj56, "null cannot be cast to non-null type kotlin.String");
                        Object obj57 = list19.get(1);
                        i.c(obj57, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj56, (String) obj57, (String) list19.get(2)), "View", obj55);
                    }
                }
                break;
            case 28:
                Object obj58 = ((C0347f) this.f6746l).f8748l;
                if (!(obj instanceof List)) {
                    p066q.a.g(obj58, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance'.", "", "WebResourceError");
                } else {
                    List list20 = (List) obj;
                    if (list20.size() > 1) {
                        Object obj59 = list20.get(0);
                        i.c(obj59, "null cannot be cast to non-null type kotlin.String");
                        Object obj60 = list20.get(1);
                        i.c(obj60, "null cannot be cast to non-null type kotlin.String");
                        p066q.a.i(new C0342a((String) obj59, (String) obj60, (String) list20.get(2)), "WebResourceError", obj58);
                    }
                }
                break;
        }
    }

    @Override // p086u0.m
    public a0 a(int i4, U u, int[] iArr) {
        p086u0.j jVar = (p086u0.j) this.f6746l;
        F fI = I.i();
        for (int i5 = 0; i5 < u.f2117a; i5++) {
            fI.b(new p086u0.g(i4, u, i5, jVar, iArr[i5]));
        }
        return fI.f();
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        TracingUtils.lambda$startNewTrace$0((IScope) this.f6746l, propagationContext);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // h3.b
    public void c(Object obj, p017d2.j jVar) {
        List listQ;
        List listQ2;
        List listQ3;
        switch (this.f6745k) {
            case 14:
                C0350i c0350i = (C0350i) this.f6746l;
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C0344c) c0350i.f8751a.f1403m).a(((Long) obj2).longValue(), new C0354m(c0350i));
                    listQ = d.h(null);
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
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C0350i c0350i2 = (C0350i) this.f6746l;
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) obj3).longValue();
                Object obj4 = list.get(1);
                i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    ((C0344c) c0350i2.f8751a.f1403m).a(jLongValue, new C0357p((String) obj4, c0350i2));
                    listQ2 = d.h(null);
                    break;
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
            default:
                C0350i c0350i3 = (C0350i) this.f6746l;
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                int i4 = 0;
                Object obj5 = list2.get(0);
                i.c(obj5, "null cannot be cast to non-null type android.net.http.SslError");
                SslError sslError = (SslError) obj5;
                Object obj6 = list2.get(1);
                i.c(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.SslErrorType");
                G g = (G) obj6;
                try {
                    switch (g.ordinal()) {
                        case 0:
                            i4 = 4;
                            listQ3 = d.h(Boolean.valueOf(sslError.hasError(i4)));
                            jVar.V(listQ3);
                            return;
                        case 1:
                            i4 = 1;
                            listQ3 = d.h(Boolean.valueOf(sslError.hasError(i4)));
                            jVar.V(listQ3);
                            return;
                        case 2:
                            i4 = 2;
                            listQ3 = d.h(Boolean.valueOf(sslError.hasError(i4)));
                            jVar.V(listQ3);
                            return;
                        case 3:
                            i4 = 5;
                            listQ3 = d.h(Boolean.valueOf(sslError.hasError(i4)));
                            jVar.V(listQ3);
                            return;
                        case 4:
                            listQ3 = d.h(Boolean.valueOf(sslError.hasError(i4)));
                            jVar.V(listQ3);
                            return;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            i4 = 3;
                            listQ3 = d.h(Boolean.valueOf(sslError.hasError(i4)));
                            jVar.V(listQ3);
                            return;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            c0350i3.f8751a.getClass();
                            throw new IllegalArgumentException(g + " doesn't represent a native value.");
                        default:
                            i4 = -1;
                            listQ3 = d.h(Boolean.valueOf(sslError.hasError(i4)));
                            jVar.V(listQ3);
                            return;
                    }
                } catch (Throwable th3) {
                    if (th3 instanceof C0342a) {
                        C0342a c0342a3 = th3;
                        listQ3 = f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                    } else {
                        listQ3 = f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                    }
                }
                break;
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        TracingUtils.lambda$setTrace$3((PropagationContext) this.f6746l, iScope);
    }
}
