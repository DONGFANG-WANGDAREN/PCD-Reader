package V;

import K3.i;
import L2.C0072x;
import X.AbstractC0126a;
import X.C0131f;
import X.G;
import X.InterfaceC0132g;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.webkit.HttpAuthHandler;
import io.flutter.plugins.GeneratedPluginRegistrant;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p017d2.j;
import p042k.T0;
import p042k.V0;
import p088u3.C0350i;
import p092v3.d;
import p100x3.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AudioManager f2437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f2438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f2439c;
    public static Method d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f2440e;

    public static void A(X2.c cVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", X2.c.class).invoke(null, cVar);
        } catch (Exception e5) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + cVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e5);
        }
    }

    public static p012c1.g B(p012c1.g gVar, String[] strArr, Map map) {
        int i4 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (p012c1.g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                p012c1.g gVar2 = new p012c1.g();
                int length = strArr.length;
                while (i4 < length) {
                    gVar2.a((p012c1.g) map.get(strArr[i4]));
                    i4++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((p012c1.g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i4 < length2) {
                    gVar.a((p012c1.g) map.get(strArr[i4]));
                    i4++;
                }
            }
        }
        return gVar;
    }

    public static void D(Window window, boolean z4) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            A.b.e(window, z4);
        } else {
            if (i4 >= 30) {
                A.b.d(window, z4);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z4 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static void F(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            T0.a(view, charSequence);
            return;
        }
        V0 v4 = V0.u;
        if (v4 != null && v4.f6992k == view) {
            V0.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new V0(view, charSequence);
            return;
        }
        V0 v5 = V0.f6991v;
        if (v5 != null && v5.f6992k == view) {
            v5.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static void G(h3.f fVar, final C0350i c0350i) {
        Q2.b bVar;
        K3.i.e(fVar, "binaryMessenger");
        h3.l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.useHttpAuthUsernamePassword", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.v
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = d.h(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0350i3.getClass();
                                httpAuthHandler2.cancel();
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
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0350i4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listQ3 = d.h(null);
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
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.cancel", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.v
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = d.h(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0350i3.getClass();
                                httpAuthHandler2.cancel();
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
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0350i4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listQ3 = d.h(null);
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
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.proceed", fVar2, (L1.g) null);
        if (c0350i == null) {
            bVar4.o(null);
        } else {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.v
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = d.h(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0350i3.getClass();
                                httpAuthHandler2.cancel();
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
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0350i4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listQ3 = d.h(null);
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
                            break;
                    }
                }
            });
        }
    }

    public static void H(h3.f fVar, final C0350i c0350i) {
        Q2.b bVar;
        K3.i.e(fVar, "binaryMessenger");
        h3.l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_defaultConstructor", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.A
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), new K(c0350i2));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k4 = (K) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0350i3.getClass();
                                k4.f8704c = zBooleanValue;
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
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k5 = (K) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0350i4.getClass();
                                k5.d = zBooleanValue2;
                                listQ3 = d.h(null);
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
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k6 = (K) obj7;
                            Object obj8 = list3.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                k6.f8705e = zBooleanValue3;
                                listQ4 = d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k7 = (K) obj9;
                            Object obj10 = list4.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                k7.f8706f = zBooleanValue4;
                                listQ5 = d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k8 = (K) obj11;
                            Object obj12 = list5.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                k8.g = zBooleanValue5;
                                listQ6 = d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnShowFileChooser", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.A
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), new K(c0350i2));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k4 = (K) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0350i3.getClass();
                                k4.f8704c = zBooleanValue;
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
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k5 = (K) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0350i4.getClass();
                                k5.d = zBooleanValue2;
                                listQ3 = d.h(null);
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
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k6 = (K) obj7;
                            Object obj8 = list3.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                k6.f8705e = zBooleanValue3;
                                listQ4 = d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k7 = (K) obj9;
                            Object obj10 = list4.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                k7.f8706f = zBooleanValue4;
                                listQ5 = d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k8 = (K) obj11;
                            Object obj12 = list5.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                k8.g = zBooleanValue5;
                                listQ6 = d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnConsoleMessage", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.A
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), new K(c0350i2));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k4 = (K) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0350i3.getClass();
                                k4.f8704c = zBooleanValue;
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
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k5 = (K) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0350i4.getClass();
                                k5.d = zBooleanValue2;
                                listQ3 = d.h(null);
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
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k6 = (K) obj7;
                            Object obj8 = list3.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                k6.f8705e = zBooleanValue3;
                                listQ4 = d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k7 = (K) obj9;
                            Object obj10 = list4.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                k7.f8706f = zBooleanValue4;
                                listQ5 = d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k8 = (K) obj11;
                            Object obj12 = list5.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                k8.g = zBooleanValue5;
                                listQ6 = d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsAlert", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i7 = 3;
            bVar5.o(new h3.b() { // from class: u3.A
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i7) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), new K(c0350i2));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k4 = (K) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0350i3.getClass();
                                k4.f8704c = zBooleanValue;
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
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k5 = (K) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0350i4.getClass();
                                k5.d = zBooleanValue2;
                                listQ3 = d.h(null);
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
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k6 = (K) obj7;
                            Object obj8 = list3.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                k6.f8705e = zBooleanValue3;
                                listQ4 = d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k7 = (K) obj9;
                            Object obj10 = list4.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                k7.f8706f = zBooleanValue4;
                                listQ5 = d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k8 = (K) obj11;
                            Object obj12 = list5.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                k8.g = zBooleanValue5;
                                listQ6 = d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        B2.b bVar6 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsConfirm", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i8 = 4;
            bVar6.o(new h3.b() { // from class: u3.A
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i8) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), new K(c0350i2));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k4 = (K) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0350i3.getClass();
                                k4.f8704c = zBooleanValue;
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
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k5 = (K) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0350i4.getClass();
                                k5.d = zBooleanValue2;
                                listQ3 = d.h(null);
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
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k6 = (K) obj7;
                            Object obj8 = list3.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                k6.f8705e = zBooleanValue3;
                                listQ4 = d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k7 = (K) obj9;
                            Object obj10 = list4.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                k7.f8706f = zBooleanValue4;
                                listQ5 = d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k8 = (K) obj11;
                            Object obj12 = list5.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                k8.g = zBooleanValue5;
                                listQ6 = d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        B2.b bVar7 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsPrompt", fVar2, (L1.g) null);
        if (c0350i == null) {
            bVar7.o(null);
        } else {
            final int i9 = 5;
            bVar7.o(new h3.b() { // from class: u3.A
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i9) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), new K(c0350i2));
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
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k4 = (K) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0350i3.getClass();
                                k4.f8704c = zBooleanValue;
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
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k5 = (K) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0350i4.getClass();
                                k5.d = zBooleanValue2;
                                listQ3 = d.h(null);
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
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k6 = (K) obj7;
                            Object obj8 = list3.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0350i5.getClass();
                                k6.f8705e = zBooleanValue3;
                                listQ4 = d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k7 = (K) obj9;
                            Object obj10 = list4.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i6.getClass();
                                k7.f8706f = zBooleanValue4;
                                listQ5 = d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            K k8 = (K) obj11;
                            Object obj12 = list5.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i7.getClass();
                                k8.g = zBooleanValue5;
                                listQ6 = d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        }
    }

    public static Integer I(HashSet hashSet) {
        if (hashSet.contains(4)) {
            return 4;
        }
        if (hashSet.contains(2)) {
            return 2;
        }
        if (hashSet.contains(0)) {
            return 0;
        }
        return hashSet.contains(3) ? 3 : 1;
    }

    public static final G3.b J(File file) {
        List list;
        String path = file.getPath();
        K3.i.b(path);
        int iO = o(path);
        String strSubstring = path.substring(0, iO);
        K3.i.d(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iO);
        K3.i.d(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            list = p100x3.o.f9257k;
        } else {
            List listG0 = T3.o.g0(strSubstring2, new char[]{File.separatorChar});
            ArrayList arrayList = new ArrayList(p100x3.i.p(listG0));
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new G3.b(new File(strSubstring), list);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public static void K(W0.d dVar, W0.k kVar, InterfaceC0132g interfaceC0132g) {
        int iA;
        boolean z4;
        long j4 = kVar.f2585a;
        if (j4 == -9223372036854775807L) {
            iA = 0;
        } else {
            iA = dVar.a(j4);
            if (iA == -1) {
                iA = dVar.x();
            }
            if (iA > 0 && dVar.g(iA - 1) == j4) {
                iA--;
            }
        }
        if (j4 == -9223372036854775807L || iA >= dVar.x()) {
            z4 = false;
        } else {
            List listR = dVar.r(j4);
            long jG = dVar.g(iA);
            if (listR.isEmpty()) {
                z4 = false;
            } else {
                long j5 = kVar.f2585a;
                if (j5 < jG) {
                    interfaceC0132g.accept(new W0.a(j5, jG - j5, listR));
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
        }
        for (int i4 = iA; i4 < dVar.x(); i4++) {
            x(dVar, i4, interfaceC0132g);
        }
        if (kVar.f2586b) {
            if (z4) {
                iA--;
            }
            for (int i5 = 0; i5 < iA; i5++) {
                x(dVar, i5, interfaceC0132g);
            }
            if (z4) {
                interfaceC0132g.accept(new W0.a(dVar.g(iA), j4 - dVar.g(iA), dVar.r(j4)));
            }
        }
    }

    public static int L(Activity activity, String str, int i4) {
        if (i4 == -1) {
            return g(activity, str);
        }
        return 1;
    }

    public static String M(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static ArrayList N(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static ArrayList P(DisplayManager displayManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new ArrayList();
        }
        try {
            Field declaredField = DisplayManager.class.getDeclaredField("mGlobal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(displayManager);
            Field declaredField2 = obj.getClass().getDeclaredField("mDisplayListeners");
            declaredField2.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField2.get(obj);
            ArrayList arrayList2 = new ArrayList();
            Field field = null;
            for (Object obj2 : arrayList) {
                if (field == null) {
                    field = obj2.getClass().getField("mListener");
                    field.setAccessible(true);
                }
                arrayList2.add((DisplayManager.DisplayListener) field.get(obj2));
            }
            return arrayList2;
        } catch (IllegalAccessException | NoSuchFieldException e5) {
            Log.w("DisplayListenerProxy", "Could not extract WebView's display listeners. " + e5);
            return new ArrayList();
        }
    }

    public static final void a(long j4, K3.q qVar, K3.q qVar2, K3.q qVar3, C0072x c0072x, boolean z4) {
        long jNanoTime = System.nanoTime();
        long jMax = Math.max(j4 / ((long) 100), 65536L);
        if (z4 || qVar.f899k - qVar2.f899k >= jMax || jNanoTime - qVar3.f899k >= 100000000) {
            c0072x.invoke(Long.valueOf(qVar.f899k), Long.valueOf(j4));
            qVar2.f899k = qVar.f899k;
            qVar3.f899k = jNanoTime;
        }
    }

    public static final void b(Function1 function1, p056n3.d dVar) {
        function1.invoke(new p097w3.e(p095w1.g.e(dVar)));
    }

    public static F1.a c(G1.a aVar) {
        long j4 = 0;
        String strH = "";
        String strH2 = "";
        while (true) {
            int i4 = aVar.i();
            if (i4 == 0) {
                return new F1.a(j4, strH, strH2);
            }
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            switch (i5) {
                case 1:
                    G1.a.d(i5, 0, i6);
                    aVar.j();
                    break;
                case 2:
                    G1.a.d(i5, 0, i6);
                    j4 = aVar.j();
                    break;
                case 3:
                    G1.a.d(i5, 0, i6);
                    aVar.j();
                    break;
                case 4:
                    G1.a.d(i5, 2, i6);
                    strH = aVar.h();
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    G1.a.d(i5, 0, i6);
                    aVar.j();
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    G1.a.d(i5, 2, i6);
                    strH2 = aVar.h();
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    G1.a.d(i5, 0, i6);
                    aVar.j();
                    break;
                case 8:
                    G1.a.d(i5, 2, i6);
                    aVar.h();
                    break;
                default:
                    aVar.k(i6);
                    break;
            }
        }
    }

    public static L1.g d(G1.a aVar) {
        while (true) {
            int i4 = aVar.i();
            if (i4 == 0) {
                return new L1.g();
            }
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i5 == 1) {
                G1.a.d(i5, 2, i6);
                aVar.h();
            } else if (i5 == 2) {
                G1.a.d(i5, 2, i6);
                aVar.h();
            } else if (i5 == 3) {
                G1.a.d(i5, 0, i6);
                aVar.j();
            } else if (i5 == 4) {
                G1.a.d(i5, 2, i6);
                aVar.f();
            } else if (i5 != 6) {
                aVar.k(i6);
            } else {
                G1.a.d(i5, 2, i6);
                G1.a aVarG = aVar.g();
                while (true) {
                    int i7 = aVarG.i();
                    if (i7 != 0) {
                        int i8 = i7 >>> 3;
                        int i9 = i7 & 7;
                        if (i8 != 1) {
                            aVarG.k(i9);
                        } else {
                            G1.a.d(i8, 2, i9);
                            aVarG.f();
                        }
                    }
                }
            }
        }
    }

    public static void e(G1.a aVar, HashMap map) {
        int i4;
        int i5;
        G1.a aVar2;
        int i6 = 0;
        F1.f fVar = null;
        int iJ = 0;
        while (true) {
            int i7 = aVar.i();
            if (i7 == 0) {
                if (fVar != null) {
                    map.put(Integer.valueOf(iJ), fVar);
                    return;
                }
                return;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            int i10 = 1;
            if (i8 == 1) {
                i4 = i6;
                G1.a.d(i8, i4, i9);
                iJ = (int) aVar.j();
            } else if (i8 != 2) {
                aVar.k(i9);
                i4 = i6;
            } else {
                G1.a.d(i8, 2, i9);
                G1.a aVarG = aVar.g();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int iJ2 = i6;
                String strH = "";
                while (true) {
                    int i11 = aVarG.i();
                    if (i11 != 0) {
                        int i12 = i11 >>> 3;
                        int i13 = i11 & 7;
                        switch (i12) {
                            case 1:
                                i5 = i6;
                                aVar2 = aVarG;
                                G1.a.d(i12, i5, i13);
                                iJ2 = (int) aVar2.j();
                                break;
                            case 2:
                                aVar2 = aVarG;
                                G1.a.d(i12, 2, i13);
                                strH = aVar2.h();
                                i5 = 0;
                                break;
                            case 3:
                                G1.a.d(i12, 2, i13);
                                G1.a aVarG2 = aVarG.g();
                                String strH2 = "";
                                long j4 = 0;
                                while (true) {
                                    int i14 = aVarG2.i();
                                    if (i14 == 0) {
                                        aVar2 = aVarG;
                                        arrayList.add(new F1.c(j4, strH2));
                                        i5 = 0;
                                    } else {
                                        int i15 = i14 >>> 3;
                                        G1.a aVar3 = aVarG;
                                        int i16 = i14 & 7;
                                        if (i15 == i10) {
                                            G1.a.d(i15, 2, i16);
                                            strH2 = aVarG2.h();
                                        } else if (i15 != 2) {
                                            aVarG2.k(i16);
                                        } else {
                                            G1.a.d(i15, 0, i16);
                                            j4 = aVarG2.j();
                                        }
                                        aVarG = aVar3;
                                        i10 = 1;
                                    }
                                    break;
                                }
                                break;
                            case 4:
                                G1.a.d(i12, 2, i13);
                                arrayList4.add(c(aVarG.g()));
                                aVar2 = aVarG;
                                i5 = 0;
                                break;
                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                G1.a.d(i12, 2, i13);
                                arrayList5.add(d(aVarG.g()));
                                aVar2 = aVarG;
                                i5 = 0;
                                break;
                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                G1.a.d(i12, i6, i13);
                                aVarG.j();
                                i5 = i6;
                                aVar2 = aVarG;
                                break;
                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                G1.a.d(i12, 2, i13);
                                arrayList2.add(aVarG.h());
                                aVar2 = aVarG;
                                i5 = 0;
                                break;
                            case 8:
                                G1.a.d(i12, i6, i13);
                                aVarG.j();
                                i5 = i6;
                                aVar2 = aVarG;
                                break;
                            case 9:
                                G1.a.d(i12, 2, i13);
                                arrayList3.add(aVarG.h());
                                aVar2 = aVarG;
                                i5 = 0;
                                break;
                            default:
                                aVarG.k(i13);
                                aVar2 = aVarG;
                                i5 = 0;
                                break;
                        }
                        i6 = i5;
                        aVarG = aVar2;
                        i10 = 1;
                    } else {
                        i4 = i6;
                        fVar = new F1.f(iJ2, strH, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
                    }
                }
            }
            i6 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b A[RETURN] */
    public static String f(Context context, String str) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31 && s(context, str, null)) {
            return str;
        }
        if (i4 >= 29) {
            if (s(context, "android.permission.ACCESS_FINE_LOCATION", null)) {
                return "android.permission.ACCESS_FINE_LOCATION";
            }
            return null;
        }
        if (!s(context, "android.permission.ACCESS_FINE_LOCATION", null)) {
            if (s(context, "android.permission.ACCESS_COARSE_LOCATION", null)) {
                return "android.permission.ACCESS_COARSE_LOCATION";
            }
            return null;
        }
        return "android.permission.ACCESS_FINE_LOCATION";
    }

    public static int g(Activity activity, String str) {
        if (activity != null) {
            boolean z4 = activity.getSharedPreferences(str, 0).getBoolean("sp_permission_handler_permission_was_denied_before", false);
            boolean zM = k2.a.M(activity, str);
            if (z4) {
                zM = !zM;
            }
            if (!z4 && zM) {
                activity.getSharedPreferences(str, 0).edit().putBoolean("sp_permission_handler_permission_was_denied_before", true).apply();
            }
            if (z4 && zM) {
                return 4;
            }
        }
        return 0;
    }

    public static boolean h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int i(float f3) {
        return ((int) (((double) f3) + 16384.0d)) - 16384;
    }

    public static synchronized AudioManager j(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                f2437a = null;
            }
            AudioManager audioManager = f2437a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                C0131f c0131f = new C0131f();
                AbstractC0126a.g().execute(new G2.b(8, applicationContext, c0131f));
                c0131f.a();
                AudioManager audioManager2 = f2437a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
            f2437a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Z.k l(int i4) {
        String str = G.f2730a;
        Locale locale = Locale.US;
        return new Z.k(Uri.parse("rtp://0.0.0.0:" + i4), 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class m(R3.b bVar) {
        K3.i.e(bVar, "<this>");
        Class clsA = ((K3.d) bVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ArrayList n(Context context, int i4) {
        String strF;
        String strF2;
        String strF3;
        ArrayList arrayList = new ArrayList();
        switch (i4) {
            case 0:
            case 37:
                if (s(context, "android.permission.WRITE_CALENDAR", arrayList)) {
                    arrayList.add("android.permission.WRITE_CALENDAR");
                }
                if (s(context, "android.permission.READ_CALENDAR", arrayList)) {
                    arrayList.add("android.permission.READ_CALENDAR");
                }
                return arrayList;
            case 1:
                if (s(context, "android.permission.CAMERA", arrayList)) {
                    arrayList.add("android.permission.CAMERA");
                    return arrayList;
                }
                return arrayList;
            case 2:
                if (s(context, "android.permission.READ_CONTACTS", arrayList)) {
                    arrayList.add("android.permission.READ_CONTACTS");
                }
                if (s(context, "android.permission.WRITE_CONTACTS", arrayList)) {
                    arrayList.add("android.permission.WRITE_CONTACTS");
                }
                if (s(context, "android.permission.GET_ACCOUNTS", arrayList)) {
                    arrayList.add("android.permission.GET_ACCOUNTS");
                    return arrayList;
                }
                return arrayList;
            case 3:
            case 4:
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                if (i4 != 4 || Build.VERSION.SDK_INT < 29) {
                    if (s(context, "android.permission.ACCESS_COARSE_LOCATION", arrayList)) {
                        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if (s(context, "android.permission.ACCESS_FINE_LOCATION", arrayList)) {
                        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                        return arrayList;
                    }
                } else if (s(context, "android.permission.ACCESS_BACKGROUND_LOCATION", arrayList)) {
                    arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                    return arrayList;
                }
                return arrayList;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case 11:
            case 20:
                return null;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 14:
                if (s(context, "android.permission.RECORD_AUDIO", arrayList)) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                    return arrayList;
                }
                return arrayList;
            case 8:
                if (s(context, "android.permission.READ_PHONE_STATE", arrayList)) {
                    arrayList.add("android.permission.READ_PHONE_STATE");
                }
                int i5 = Build.VERSION.SDK_INT;
                if (i5 > 29 && s(context, "android.permission.READ_PHONE_NUMBERS", arrayList)) {
                    arrayList.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (s(context, "android.permission.CALL_PHONE", arrayList)) {
                    arrayList.add("android.permission.CALL_PHONE");
                }
                if (s(context, "android.permission.READ_CALL_LOG", arrayList)) {
                    arrayList.add("android.permission.READ_CALL_LOG");
                }
                if (s(context, "android.permission.WRITE_CALL_LOG", arrayList)) {
                    arrayList.add("android.permission.WRITE_CALL_LOG");
                }
                if (s(context, "com.android.voicemail.permission.ADD_VOICEMAIL", arrayList)) {
                    arrayList.add("com.android.voicemail.permission.ADD_VOICEMAIL");
                }
                if (s(context, "android.permission.USE_SIP", arrayList)) {
                    arrayList.add("android.permission.USE_SIP");
                }
                if (i5 >= 26 && s(context, "android.permission.ANSWER_PHONE_CALLS", arrayList)) {
                    arrayList.add("android.permission.ANSWER_PHONE_CALLS");
                    return arrayList;
                }
                return arrayList;
            case 9:
                if (Build.VERSION.SDK_INT >= 33 && s(context, "android.permission.READ_MEDIA_IMAGES", arrayList)) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                    return arrayList;
                }
                return arrayList;
            case 10:
            case 25:
            case 26:
            default:
                return arrayList;
            case 12:
                if (s(context, "android.permission.BODY_SENSORS", arrayList)) {
                    arrayList.add("android.permission.BODY_SENSORS");
                    return arrayList;
                }
                return arrayList;
            case 13:
                if (s(context, "android.permission.SEND_SMS", arrayList)) {
                    arrayList.add("android.permission.SEND_SMS");
                }
                if (s(context, "android.permission.RECEIVE_SMS", arrayList)) {
                    arrayList.add("android.permission.RECEIVE_SMS");
                }
                if (s(context, "android.permission.READ_SMS", arrayList)) {
                    arrayList.add("android.permission.READ_SMS");
                }
                if (s(context, "android.permission.RECEIVE_WAP_PUSH", arrayList)) {
                    arrayList.add("android.permission.RECEIVE_WAP_PUSH");
                }
                if (s(context, "android.permission.RECEIVE_MMS", arrayList)) {
                    arrayList.add("android.permission.RECEIVE_MMS");
                    return arrayList;
                }
                return arrayList;
            case SentryLockReason.ANY /* 15 */:
                if (s(context, "android.permission.READ_EXTERNAL_STORAGE", arrayList)) {
                    arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                }
                int i6 = Build.VERSION.SDK_INT;
                if ((i6 < 29 || (i6 == 29 && Environment.isExternalStorageLegacy())) && s(context, "android.permission.WRITE_EXTERNAL_STORAGE", arrayList)) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                    return arrayList;
                }
                return arrayList;
            case 16:
                if (s(context, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", arrayList)) {
                    arrayList.add("android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                    return arrayList;
                }
                return arrayList;
            case 17:
                if (Build.VERSION.SDK_INT >= 33 && s(context, "android.permission.POST_NOTIFICATIONS", arrayList)) {
                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                    return arrayList;
                }
                return arrayList;
            case 18:
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                if (s(context, "android.permission.ACCESS_MEDIA_LOCATION", arrayList)) {
                    arrayList.add("android.permission.ACCESS_MEDIA_LOCATION");
                    return arrayList;
                }
                return arrayList;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                if (s(context, "android.permission.ACTIVITY_RECOGNITION", arrayList)) {
                    arrayList.add("android.permission.ACTIVITY_RECOGNITION");
                    return arrayList;
                }
                return arrayList;
            case 21:
                if (s(context, "android.permission.BLUETOOTH", arrayList)) {
                    arrayList.add("android.permission.BLUETOOTH");
                    return arrayList;
                }
                return arrayList;
            case 22:
                if (Build.VERSION.SDK_INT >= 30 && s(context, "android.permission.MANAGE_EXTERNAL_STORAGE", arrayList)) {
                    arrayList.add("android.permission.MANAGE_EXTERNAL_STORAGE");
                    return arrayList;
                }
                return arrayList;
            case 23:
                if (s(context, "android.permission.SYSTEM_ALERT_WINDOW", arrayList)) {
                    arrayList.add("android.permission.SYSTEM_ALERT_WINDOW");
                    return arrayList;
                }
                return arrayList;
            case 24:
                if (s(context, "android.permission.REQUEST_INSTALL_PACKAGES", arrayList)) {
                    arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
                    return arrayList;
                }
                return arrayList;
            case 27:
                if (s(context, "android.permission.ACCESS_NOTIFICATION_POLICY", arrayList)) {
                    arrayList.add("android.permission.ACCESS_NOTIFICATION_POLICY");
                    return arrayList;
                }
                return arrayList;
            case 28:
                if (Build.VERSION.SDK_INT >= 31 && (strF = f(context, "android.permission.BLUETOOTH_SCAN")) != null) {
                    arrayList.add(strF);
                    return arrayList;
                }
                return arrayList;
            case 29:
                if (Build.VERSION.SDK_INT >= 31 && (strF2 = f(context, "android.permission.BLUETOOTH_ADVERTISE")) != null) {
                    arrayList.add(strF2);
                    return arrayList;
                }
                return arrayList;
            case 30:
                if (Build.VERSION.SDK_INT >= 31 && (strF3 = f(context, "android.permission.BLUETOOTH_CONNECT")) != null) {
                    arrayList.add(strF3);
                    return arrayList;
                }
                return arrayList;
            case 31:
                if (Build.VERSION.SDK_INT >= 33 && s(context, "android.permission.NEARBY_WIFI_DEVICES", arrayList)) {
                    arrayList.add("android.permission.NEARBY_WIFI_DEVICES");
                    return arrayList;
                }
                return arrayList;
            case 32:
                if (Build.VERSION.SDK_INT >= 33 && s(context, "android.permission.READ_MEDIA_VIDEO", arrayList)) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                    return arrayList;
                }
                return arrayList;
            case 33:
                if (Build.VERSION.SDK_INT >= 33 && s(context, "android.permission.READ_MEDIA_AUDIO", arrayList)) {
                    arrayList.add("android.permission.READ_MEDIA_AUDIO");
                    return arrayList;
                }
                return arrayList;
            case 34:
                if (s(context, "android.permission.SCHEDULE_EXACT_ALARM", arrayList)) {
                    arrayList.add("android.permission.SCHEDULE_EXACT_ALARM");
                    return arrayList;
                }
                return arrayList;
            case 35:
                if (Build.VERSION.SDK_INT >= 33 && s(context, "android.permission.BODY_SENSORS_BACKGROUND", arrayList)) {
                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                    return arrayList;
                }
                return arrayList;
            case 36:
                if (s(context, "android.permission.WRITE_CALENDAR", arrayList)) {
                    arrayList.add("android.permission.WRITE_CALENDAR");
                    return arrayList;
                }
                return arrayList;
        }
    }

    public static final int o(String str) {
        int iZ;
        char c5 = File.separatorChar;
        int iZ2 = T3.o.Z(str, c5, 0, 4);
        if (iZ2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c5 || (iZ = T3.o.Z(str, c5, 2, 4)) < 0) {
                return 1;
            }
            int iZ3 = T3.o.Z(str, c5, iZ + 1, 4);
            return iZ3 >= 0 ? iZ3 + 1 : str.length();
        }
        if (iZ2 > 0 && str.charAt(iZ2 - 1) == ':') {
            return iZ2 + 1;
        }
        if (iZ2 == -1 && T3.o.T(str, ':')) {
            return str.length();
        }
        return 0;
    }

    public static ResolveInfo p(Context context) {
        K3.i.e(context, "context");
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static String q(p019e.f fVar) {
        K3.i.e(fVar, "input");
        if (fVar instanceof p019e.d) {
            return "image/*";
        }
        if (fVar instanceof p019e.e) {
            return "video/*";
        }
        if (fVar instanceof p019e.c) {
            return null;
        }
        throw new Q1.a();
    }

    public static void r(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean s(Context context, String str, ArrayList arrayList) {
        if (arrayList != null) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equals(str)) {
                        return true;
                    }
                }
            } catch (Exception e5) {
                Log.d("permissions_handler", "Unable to check manifest for permission: ", e5);
                return false;
            }
        }
        if (context == null) {
            Log.d("permissions_handler", "Unable to detect current Activity or App Context.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(4096L)) : packageManager.getPackageInfo(context.getPackageName(), 4096);
        if (packageInfo == null) {
            Log.d("permissions_handler", "Unable to get Package info, will not be able to determine permissions to request.");
            return false;
        }
        Iterator it2 = new ArrayList(Arrays.asList(packageInfo.requestedPermissions)).iterator();
        while (it2.hasNext()) {
            if (((String) it2.next()).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean u(String str) {
        u1.b bVar = u1.j.f8652a;
        Set<u1.d> setUnmodifiableSet = Collections.unmodifiableSet(u1.c.f8646c);
        HashSet hashSet = new HashSet();
        for (u1.d dVar : setUnmodifiableSet) {
            if (((u1.c) dVar).f8647a.equals(str)) {
                hashSet.add(dVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            u1.c cVar = (u1.c) ((u1.d) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public static boolean v(byte b5) {
        return b5 > -65;
    }

    public static final int w(int[] iArr, int i4) {
        int iAbs = Math.abs(iArr[0] - i4);
        int length = iArr.length;
        int i5 = 0;
        for (int i6 = 1; i6 < length; i6++) {
            int iAbs2 = Math.abs(iArr[i6] - i4);
            if (iAbs2 < iAbs) {
                i5 = i6;
                iAbs = iAbs2;
            }
        }
        if (i4 != iArr[i5]) {
            Q3.c cVar = new Q3.c(0, iArr.length - 1, 1);
            ArrayList arrayList = new ArrayList(p100x3.i.p(cVar));
            Iterator it = cVar.iterator();
            while (((Q3.b) it).f1415m) {
                arrayList.add(Integer.valueOf(iArr[((Q3.b) it).nextInt()]));
            }
            Log.d("nearestValue", "Available values: " + arrayList);
            Log.d("nearestValue", "Adjusted to: " + iArr[i5]);
        }
        return iArr[i5];
    }

    public static void x(W0.d dVar, int i4, InterfaceC0132g interfaceC0132g) {
        long jG = dVar.g(i4);
        List listR = dVar.r(jG);
        if (listR.isEmpty()) {
            return;
        }
        if (i4 == dVar.x() - 1) {
            throw new IllegalStateException();
        }
        long jG2 = dVar.g(i4 + 1) - dVar.g(i4);
        if (jG2 > 0) {
            interfaceC0132g.accept(new W0.a(jG, jG2, listR));
        }
    }

    public static void y(p004a3.e eVar, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i4 = 0; i4 < trackCount; i4++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i4);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i5 = eVar.g;
                    int i6 = eVar.f3383f;
                    if (integer != 90 && integer != 270) {
                        i6 = i5;
                        i5 = i6;
                    }
                    eVar.f3381c = i5;
                    eVar.f3379a = i6;
                    eVar.d = integer;
                    return;
                }
            }
        } catch (Exception e5) {
            Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e5);
        }
    }

    public static long z(X.s sVar, int i4, int i5) {
        sVar.M(i4);
        if (sVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iM = sVar.m();
        if ((8388608 & iM) != 0 || ((2096896 & iM) >> 8) != i5 || (iM & 32) == 0 || sVar.z() < 7 || sVar.a() < 7 || (sVar.z() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        sVar.k(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public abstract void C(boolean z4);

    public abstract void E(boolean z4);

    public abstract TransformationMethod O(TransformationMethod transformationMethod);

    public abstract InputFilter[] k(InputFilter[] inputFilterArr);

    public abstract boolean t();
}
