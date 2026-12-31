package p088u3;

import K3.i;
import M.j;
import android.util.Log;
import android.view.View;
import android.webkit.WebStorage;
import h3.b;
import h3.c;
import java.util.List;
import p066q.a;
import p092v3.d;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements c, b, p092v3.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8678l;

    public /* synthetic */ B(int i4, Object obj) {
        this.f8677k = i4;
        this.f8678l = obj;
    }

    @Override // h3.c
    public void V(Object obj) {
        switch (this.f8677k) {
            case 0:
                Object obj2 = ((C0347f) this.f8678l).f8748l;
                if (!(obj instanceof List)) {
                    a.g(obj2, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance'.", "", "WebResourceResponse");
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj3 = list.get(0);
                        i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        Object obj4 = list.get(1);
                        i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        a.i(new C0342a((String) obj3, (String) obj4, (String) list.get(2)), "WebResourceResponse", obj2);
                    }
                }
                break;
            case 1:
                Object obj5 = ((C0347f) this.f8678l).f8748l;
                if (!(obj instanceof List)) {
                    a.g(obj5, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance'.", "", "WebSettings");
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj6 = list2.get(0);
                        i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list2.get(1);
                        i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        a.i(new C0342a((String) obj6, (String) obj7, (String) list2.get(2)), "WebSettings", obj5);
                    }
                }
                break;
            case 2:
                Object obj8 = ((C0347f) this.f8678l).f8748l;
                if (!(obj instanceof List)) {
                    a.g(obj8, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance'.", "", "WebStorage");
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj9 = list3.get(0);
                        i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list3.get(1);
                        i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        a.i(new C0342a((String) obj9, (String) obj10, (String) list3.get(2)), "WebStorage", obj8);
                    }
                }
                break;
            case 3:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                Object obj11 = ((C0347f) this.f8678l).f8748l;
                if (!(obj instanceof List)) {
                    a.g(obj11, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance'.", "", "X509Certificate");
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj12 = list4.get(0);
                        i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list4.get(1);
                        i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                        a.i(new C0342a((String) obj12, (String) obj13, (String) list4.get(2)), "X509Certificate", obj11);
                    }
                }
                break;
            case 4:
                Object obj14 = ((C0347f) this.f8678l).f8748l;
                if (!(obj instanceof List)) {
                    a.g(obj14, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance'.", "", "WebView");
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj15 = list5.get(0);
                        i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        Object obj16 = list5.get(1);
                        i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                        a.i(new C0342a((String) obj15, (String) obj16, (String) list5.get(2)), "WebView", obj14);
                    }
                }
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                Object obj17 = ((C0347f) this.f8678l).f8748l;
                if (!(obj instanceof List)) {
                    a.g(obj17, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance'.", "", "WebViewClient");
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj18 = list6.get(0);
                        i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list6.get(1);
                        i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                        a.i(new C0342a((String) obj18, (String) obj19, (String) list6.get(2)), "WebViewClient", obj17);
                    }
                }
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                Object obj20 = ((C0347f) this.f8678l).f8748l;
                if (!(obj instanceof List)) {
                    a.g(obj20, "channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance'.", "", "WebViewPoint");
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj21 = list7.get(0);
                        i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                        Object obj22 = list7.get(1);
                        i.c(obj22, "null cannot be cast to non-null type kotlin.String");
                        a.i(new C0342a((String) obj21, (String) obj22, (String) list7.get(2)), "WebViewPoint", obj20);
                    }
                }
                break;
        }
    }

    @Override // p092v3.c
    public boolean a(View view) {
        for (Class cls : (Class[]) this.f8678l) {
            if (cls.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    @Override // h3.b
    public void c(Object obj, p017d2.j jVar) {
        List listQ;
        List listQ2;
        switch (this.f8677k) {
            case 3:
                C0350i c0350i = (C0350i) this.f8678l;
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C0344c) c0350i.f8751a.f1403m).a(((Long) obj2).longValue(), WebStorage.getInstance());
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
                break;
            default:
                C0350i c0350i2 = (C0350i) this.f8678l;
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj3 = ((List) obj).get(0);
                i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj3).longValue(), new N(c0350i2));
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
                break;
        }
    }
}
