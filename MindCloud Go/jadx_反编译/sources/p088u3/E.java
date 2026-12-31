package p088u3;

import E.InterfaceC0014o;
import E.h0;
import K3.i;
import M.j;
import X.InterfaceC0132g;
import android.util.Log;
import android.view.View;
import android.webkit.WebViewClient;
import h3.b;
import h3.c;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p066q.a;
import p092v3.d;
import p095w1.g;
import p100x3.f;
import p104z0.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements c, b, InterfaceC0014o, InterfaceC0132g, p092v3.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8683k;

    @Override // h3.c
    public void V(Object obj) {
        switch (this.f8683k) {
            case 0:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading'.", "");
                    int i4 = N.f8713c;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        int i5 = N.f8713c;
                    } else {
                        Object obj2 = list.get(0);
                        i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj2, (String) obj3, (String) list.get(2)));
                        int i6 = N.f8713c;
                    }
                }
                break;
            case 1:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible'.", "");
                    int i7 = N.f8713c;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i8 = N.f8713c;
                    } else {
                        Object obj4 = list2.get(0);
                        i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i9 = N.f8713c;
                    }
                }
                break;
            case 2:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError'.", "");
                    int i10 = N.f8713c;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        int i11 = N.f8713c;
                    } else {
                        Object obj6 = list3.get(0);
                        i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj6, (String) obj7, (String) list3.get(2)));
                        int i12 = N.f8713c;
                    }
                }
                break;
            case 3:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished'.", "");
                    int i13 = N.f8713c;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        int i14 = N.f8713c;
                    } else {
                        Object obj8 = list4.get(0);
                        i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i15 = N.f8713c;
                    }
                }
                break;
            case 4:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest'.", "");
                    int i16 = N.f8713c;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        int i17 = N.f8713c;
                    } else {
                        Object obj10 = list5.get(0);
                        i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj10, (String) obj11, (String) list5.get(2)));
                        int i18 = N.f8713c;
                    }
                }
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission'.", "");
                    int i19 = N.f8713c;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        int i20 = N.f8713c;
                    } else {
                        Object obj12 = list6.get(0);
                        i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj12, (String) obj13, (String) list6.get(2)));
                        int i21 = N.f8713c;
                    }
                }
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError'.", "");
                    int i22 = N.f8713c;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        int i23 = N.f8713c;
                    } else {
                        Object obj14 = list7.get(0);
                        i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj14, (String) obj15, (String) list7.get(2)));
                        int i24 = N.f8713c;
                    }
                }
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged'.", "");
                    int i25 = N.f8713c;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        int i26 = N.f8713c;
                    } else {
                        Object obj16 = list8.get(0);
                        i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        i.c(obj17, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj16, (String) obj17, (String) list8.get(2)));
                        int i27 = N.f8713c;
                    }
                }
                break;
            default:
                if (!(obj instanceof List)) {
                    a.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory'.", "");
                    int i28 = N.f8713c;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        int i29 = N.f8713c;
                    } else {
                        Object obj18 = list9.get(0);
                        i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                        g.e(new C0342a((String) obj18, (String) obj19, (String) list9.get(2)));
                        int i30 = N.f8713c;
                    }
                }
                break;
        }
    }

    @Override // p092v3.c
    public boolean a(View view) {
        return view.hasFocus();
    }

    @Override // X.InterfaceC0132g
    public void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // E.InterfaceC0014o
    public h0 b(h0 h0Var) {
        return h0Var;
    }

    @Override // h3.b
    public void c(Object obj, p017d2.j jVar) {
        List listQ;
        List listQ2;
        switch (this.f8683k) {
            case 9:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                i.c(obj2, "null cannot be cast to non-null type android.webkit.WebViewClient");
                WebViewClient webViewClient = (WebViewClient) obj2;
                Object obj3 = list.get(1);
                i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                try {
                    if (!(webViewClient instanceof N)) {
                        throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
                    }
                    ((N) webViewClient).f8715b = zBooleanValue;
                    listQ = d.h(null);
                    jVar.V(listQ);
                    return;
                } catch (Throwable th) {
                    if (th instanceof C0342a) {
                        C0342a c0342a = th;
                        listQ = f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                    } else {
                        listQ = f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                    }
                }
                break;
            default:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj4 = ((List) obj).get(0);
                i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    listQ2 = d.h(Boolean.valueOf(V.i.u((String) obj4)));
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
        }
    }

    public Constructor d() {
        switch (this.f8683k) {
            case 14:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(o.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(o.class).getConstructor(null);
        }
    }

    public /* synthetic */ E(int i4, Object obj) {
        this.f8683k = i4;
    }
}
