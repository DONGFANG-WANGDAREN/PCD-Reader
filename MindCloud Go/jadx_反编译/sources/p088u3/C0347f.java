package p088u3;

import M.j;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import kotlin.jvm.functions.Function1;
import p097w3.d;
import p097w3.e;
import p097w3.h;

/* JADX INFO: renamed from: u3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0347f implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8748l;

    public /* synthetic */ C0347f(int i4, Object obj) {
        this.f8747k = i4;
        this.f8748l = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e eVar = (e) obj;
        switch (this.f8747k) {
            case 0:
                Object obj2 = eVar.f9083k;
                if (obj2 instanceof d) {
                    C0348g.l("WebResourceRequest", this.f8748l, e.a(obj2));
                }
                break;
            case 1:
                Object obj3 = eVar.f9083k;
                if (obj3 instanceof d) {
                    C0348g.l("HttpAuthHandler", this.f8748l, e.a(obj3));
                }
                break;
            case 2:
                Object obj4 = eVar.f9083k;
                if (obj4 instanceof d) {
                    C0348g.l("AndroidMessage", this.f8748l, e.a(obj4));
                }
                break;
            case 3:
                Object obj5 = eVar.f9083k;
                if (obj5 instanceof d) {
                    C0348g.l("ClientCertRequest", this.f8748l, e.a(obj5));
                }
                break;
            case 4:
                Object obj6 = eVar.f9083k;
                if (obj6 instanceof d) {
                    C0348g.l("PrivateKey", this.f8748l, e.a(obj6));
                }
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                Object obj7 = eVar.f9083k;
                if (obj7 instanceof d) {
                    C0348g.l("X509Certificate", this.f8748l, e.a(obj7));
                }
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                Object obj8 = eVar.f9083k;
                if (obj8 instanceof d) {
                    C0348g.l("SslErrorHandler", this.f8748l, e.a(obj8));
                }
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                Object obj9 = eVar.f9083k;
                if (obj9 instanceof d) {
                    C0348g.l("SslError", this.f8748l, e.a(obj9));
                }
                break;
            case 8:
                Object obj10 = eVar.f9083k;
                if (obj10 instanceof d) {
                    C0348g.l("SslCertificateDName", this.f8748l, e.a(obj10));
                }
                break;
            case 9:
                Object obj11 = eVar.f9083k;
                if (obj11 instanceof d) {
                    C0348g.l("SslCertificate", this.f8748l, e.a(obj11));
                }
                break;
            case 10:
                Object obj12 = eVar.f9083k;
                if (obj12 instanceof d) {
                    C0348g.l("Certificate", this.f8748l, e.a(obj12));
                }
                break;
            case 11:
                Object obj13 = eVar.f9083k;
                if (obj13 instanceof d) {
                    C0348g.l("WebViewClient", this.f8748l, e.a(obj13));
                }
                break;
            case 12:
                Object obj14 = eVar.f9083k;
                if (obj14 instanceof d) {
                    C0348g.l("WebResourceError", this.f8748l, e.a(obj14));
                }
                break;
            case 13:
                Object obj15 = eVar.f9083k;
                if (obj15 instanceof d) {
                    C0348g.l("WebViewPoint", this.f8748l, e.a(obj15));
                }
                break;
            case 14:
                Object obj16 = eVar.f9083k;
                if (obj16 instanceof d) {
                    C0348g.l("ConsoleMessage", this.f8748l, e.a(obj16));
                }
                break;
            case SentryLockReason.ANY /* 15 */:
                Object obj17 = eVar.f9083k;
                if (obj17 instanceof d) {
                    C0348g.l("CookieManager", this.f8748l, e.a(obj17));
                }
                break;
            case 16:
                Object obj18 = eVar.f9083k;
                if (obj18 instanceof d) {
                    C0348g.l("WebView", this.f8748l, e.a(obj18));
                }
                break;
            case 17:
                Object obj19 = eVar.f9083k;
                if (obj19 instanceof d) {
                    C0348g.l("WebSettings", this.f8748l, e.a(obj19));
                }
                break;
            case 18:
                Object obj20 = eVar.f9083k;
                if (obj20 instanceof d) {
                    C0348g.l("FlutterAssetManager", this.f8748l, e.a(obj20));
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Object obj21 = eVar.f9083k;
                if (obj21 instanceof d) {
                    C0348g.l("WebStorage", this.f8748l, e.a(obj21));
                }
                break;
            case 20:
                Object obj22 = eVar.f9083k;
                if (obj22 instanceof d) {
                    C0348g.l("FileChooserParams", this.f8748l, e.a(obj22));
                }
                break;
            case 21:
                Object obj23 = eVar.f9083k;
                if (obj23 instanceof d) {
                    C0348g.l("PermissionRequest", this.f8748l, e.a(obj23));
                }
                break;
            case 22:
                Object obj24 = eVar.f9083k;
                if (obj24 instanceof d) {
                    C0348g.l("CustomViewCallback", this.f8748l, e.a(obj24));
                }
                break;
            case 23:
                Object obj25 = eVar.f9083k;
                if (obj25 instanceof d) {
                    C0348g.l("View", this.f8748l, e.a(obj25));
                }
                break;
            case 24:
                Object obj26 = eVar.f9083k;
                if (obj26 instanceof d) {
                    C0348g.l("GeolocationPermissionsCallback", this.f8748l, e.a(obj26));
                }
                break;
            default:
                Object obj27 = eVar.f9083k;
                if (obj27 instanceof d) {
                    C0348g.l("WebResourceResponse", this.f8748l, e.a(obj27));
                }
                break;
        }
        return h.f9088a;
    }
}
