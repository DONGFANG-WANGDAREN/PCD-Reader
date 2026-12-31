package d4;

import H.b;
import K3.i;
import L1.g;
import Q3.c;
import U.F;
import X.s;
import Z.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.MediaFormat;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.MimeTypeMap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EdgeEffect;
import com.google.android.gms.common.api.Status;
import h3.f;
import h3.l;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONObject;
import p013c2.j;
import p042k.C0256n0;
import p056n3.e;
import p084t2.d;
import p088u3.C0350i;
import p089v.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f5014a;

    public static String A(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i4 = 0;
        for (int i5 = 0; i5 < objArr.length; i5++) {
            Object obj = objArr[i5];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e5) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e5);
                    string = "<" + str2 + " threw " + e5.getClass().getName() + ">";
                }
            }
            objArr[i5] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i6 = 0;
        while (i4 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i6)) != -1) {
            sb.append((CharSequence) strValueOf, i6, iIndexOf);
            sb.append(objArr[i4]);
            i6 = iIndexOf + 2;
            i4++;
        }
        sb.append((CharSequence) strValueOf, i6, strValueOf.length());
        if (i4 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i4]);
            for (int i7 = i4 + 1; i7 < objArr.length; i7++) {
                sb.append(", ");
                sb.append(objArr[i7]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static float D(EdgeEffect edgeEffect, float f3, float f5) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.c(edgeEffect, f3, f5);
        }
        edgeEffect.onPull(f3, f5);
        return f3;
    }

    public static M2.a E(Context context, Uri uri, boolean z4) {
        Exception exc;
        FileOutputStream fileOutputStream;
        Log.i("FilePickerUtils", "Caching from URI: " + uri.toString());
        String strV = v(context, uri);
        StringBuilder sb = new StringBuilder();
        sb.append(context.getCacheDir().getAbsolutePath());
        sb.append("/file_picker/");
        sb.append(System.currentTimeMillis());
        sb.append("/");
        sb.append(strV != null ? strV : "unamed");
        String string = sb.toString();
        File file = new File(string);
        byte[] bArr = null;
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                fileOutputStream = new FileOutputStream(string);
                try {
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        byte[] bArr2 = new byte[8192];
                        while (true) {
                            int i4 = inputStreamOpenInputStream.read(bArr2);
                            if (i4 < 0) {
                                break;
                            }
                            bufferedOutputStream.write(bArr2, 0, i4);
                        }
                        bufferedOutputStream.flush();
                        fileOutputStream.getFD().sync();
                    } catch (Exception e5) {
                        exc = e5;
                        try {
                            fileOutputStream.close();
                            Log.e("FilePickerUtils", "Failed to retrieve path: " + exc.getMessage(), null);
                            return null;
                        } catch (IOException | NullPointerException unused) {
                            Log.e("FilePickerUtils", "Failed to close file streams: " + exc.getMessage(), null);
                            return null;
                        }
                    }
                } catch (Throwable th) {
                    fileOutputStream.getFD().sync();
                    throw th;
                }
            } catch (Exception e6) {
                exc = e6;
                fileOutputStream = null;
            }
        }
        Log.d("FilePickerUtils", "File loaded and cached at:" + string);
        if (z4) {
            try {
                int length = (int) file.length();
                byte[] bArr3 = new byte[length];
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    bufferedInputStream.read(bArr3, 0, length);
                    bufferedInputStream.close();
                } catch (FileNotFoundException e7) {
                    Log.e("FilePickerUtils", "File not found: " + e7.getMessage(), null);
                } catch (IOException e8) {
                    Log.e("FilePickerUtils", "Failed to close file streams: " + e8.getMessage(), null);
                }
                bArr = bArr3;
            } catch (Exception e9) {
                Log.e("FilePickerUtils", "Failed to load bytes into memory with error " + e9.toString() + ". Probably the file is too big to fit device memory. Bytes won't be added to the file this time.");
            }
        }
        return new M2.a(string, strV, uri, Long.parseLong(String.valueOf(file.length())), bArr);
    }

    public static boolean F(Parcel parcel, int i4) {
        Y(parcel, i4, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder G(Parcel parcel, int i4) {
        int iJ = J(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iJ == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iJ);
        return strongBinder;
    }

    public static int H(Parcel parcel, int i4) {
        Y(parcel, i4, 4);
        return parcel.readInt();
    }

    public static long I(Parcel parcel, int i4) {
        Y(parcel, i4, 8);
        return parcel.readLong();
    }

    public static int J(Parcel parcel, int i4) {
        return (i4 & (-65536)) != -65536 ? (char) (i4 >> 16) : parcel.readInt();
    }

    public static void K(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                K(file2);
            }
        }
        file.delete();
    }

    public static void N(Status status, Object obj, d dVar) {
        if (status.f4583k <= 0) {
            dVar.a(obj);
        } else {
            dVar.f8525a.c(status.f4585m != null ? new j(status) : new p013c2.d(status));
        }
    }

    public static void O(f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.instance", fVar2, (g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.t
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0350i3.getClass();
                                cookieManager.setCookie(str, str2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            p056n3.g gVar = new p056n3.g(jVar, 3);
                            c0350i.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0353l(gVar, 0));
                            break;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0350i4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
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
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setCookie", fVar2, (g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.t
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0350i3.getClass();
                                cookieManager.setCookie(str, str2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            p056n3.g gVar = new p056n3.g(jVar, 3);
                            c0350i.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0353l(gVar, 0));
                            break;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0350i4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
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
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.removeAllCookies", fVar2, (g) null);
        if (c0350i != null) {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.t
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0350i3.getClass();
                                cookieManager.setCookie(str, str2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            p056n3.g gVar = new p056n3.g(jVar, 3);
                            c0350i.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0353l(gVar, 0));
                            break;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0350i4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setAcceptThirdPartyCookies", fVar2, (g) null);
        if (c0350i == null) {
            bVar5.o(null);
        } else {
            final int i7 = 3;
            bVar5.o(new h3.b() { // from class: u3.t
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    switch (i7) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0350i3.getClass();
                                cookieManager.setCookie(str, str2);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            p056n3.g gVar = new p056n3.g(jVar, 3);
                            c0350i.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0353l(gVar, 0));
                            break;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0350i4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                    }
                }
            });
        }
    }

    public static void P(f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getCName", fVar2, (g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.x
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(dName.getCName());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(dName2.getDName());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0350i4.getClass();
                                listQ3 = p092v3.d.h(dName3.getOName());
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        default:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0350i5.getClass();
                                listQ4 = p092v3.d.h(dName4.getUName());
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getDName", fVar2, (g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.x
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(dName.getCName());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(dName2.getDName());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0350i4.getClass();
                                listQ3 = p092v3.d.h(dName3.getOName());
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        default:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0350i5.getClass();
                                listQ4 = p092v3.d.h(dName4.getUName());
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getOName", fVar2, (g) null);
        if (c0350i != null) {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.x
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(dName.getCName());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(dName2.getDName());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0350i4.getClass();
                                listQ3 = p092v3.d.h(dName3.getOName());
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        default:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0350i5.getClass();
                                listQ4 = p092v3.d.h(dName4.getUName());
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getUName", fVar2, (g) null);
        if (c0350i == null) {
            bVar5.o(null);
        } else {
            final int i7 = 3;
            bVar5.o(new h3.b() { // from class: u3.x
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    switch (i7) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0350i2.getClass();
                                listQ = p092v3.d.h(dName.getCName());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0350i3.getClass();
                                listQ2 = p092v3.d.h(dName2.getDName());
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0350i4.getClass();
                                listQ3 = p092v3.d.h(dName3.getOName());
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        default:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0350i5.getClass();
                                listQ4 = p092v3.d.h(dName4.getUName());
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                    }
                }
            });
        }
    }

    public static void Q(f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", fVar2, (g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i4) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", fVar2, (g) null);
        if (c0350i != null) {
            final int i5 = 2;
            bVar3.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i5) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", fVar2, (g) null);
        if (c0350i != null) {
            final int i6 = 6;
            bVar4.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i6) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", fVar2, (g) null);
        if (c0350i != null) {
            final int i7 = 7;
            bVar5.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i7) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        B2.b bVar6 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", fVar2, (g) null);
        if (c0350i != null) {
            final int i8 = 8;
            bVar6.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i8) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        B2.b bVar7 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", fVar2, (g) null);
        if (c0350i != null) {
            final int i9 = 9;
            bVar7.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i9) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar7.o(null);
        }
        B2.b bVar8 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", fVar2, (g) null);
        if (c0350i != null) {
            final int i10 = 10;
            bVar8.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i10) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar8.o(null);
        }
        B2.b bVar9 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", fVar2, (g) null);
        if (c0350i != null) {
            final int i11 = 12;
            bVar9.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i11) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar9.o(null);
        }
        B2.b bVar10 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", fVar2, (g) null);
        if (c0350i != null) {
            final int i12 = 13;
            bVar10.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i12) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar10.o(null);
        }
        B2.b bVar11 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", fVar2, (g) null);
        if (c0350i != null) {
            final int i13 = 14;
            bVar11.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i13) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar11.o(null);
        }
        B2.b bVar12 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", fVar2, (g) null);
        if (c0350i != null) {
            final int i14 = 11;
            bVar12.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i14) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar12.o(null);
        }
        B2.b bVar13 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", fVar2, (g) null);
        if (c0350i != null) {
            final int i15 = 15;
            bVar13.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i15) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar13.o(null);
        }
        B2.b bVar14 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", fVar2, (g) null);
        if (c0350i != null) {
            final int i16 = 16;
            bVar14.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i16) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar14.o(null);
        }
        B2.b bVar15 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", fVar2, (g) null);
        if (c0350i != null) {
            final int i17 = 17;
            bVar15.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i17) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar15.o(null);
        }
        B2.b bVar16 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", fVar2, (g) null);
        if (c0350i != null) {
            final int i18 = 18;
            bVar16.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i18) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar16.o(null);
        }
        B2.b bVar17 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", fVar2, (g) null);
        if (c0350i != null) {
            final int i19 = 19;
            bVar17.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i19) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar17.o(null);
        }
        B2.b bVar18 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", fVar2, (g) null);
        if (c0350i != null) {
            final int i20 = 20;
            bVar18.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i20) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar18.o(null);
        }
        B2.b bVar19 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", fVar2, (g) null);
        if (c0350i != null) {
            final int i21 = 21;
            bVar19.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i21) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar19.o(null);
        }
        B2.b bVar20 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", fVar2, (g) null);
        if (c0350i != null) {
            final int i22 = 22;
            bVar20.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i22) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar20.o(null);
        }
        B2.b bVar21 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", fVar2, (g) null);
        if (c0350i != null) {
            final int i23 = 1;
            bVar21.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i23) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar21.o(null);
        }
        B2.b bVar22 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", fVar2, (g) null);
        if (c0350i != null) {
            final int i24 = 3;
            bVar22.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i24) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar22.o(null);
        }
        B2.b bVar23 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", fVar2, (g) null);
        if (c0350i != null) {
            final int i25 = 4;
            bVar23.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i25) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        } else {
            bVar23.o(null);
        }
        B2.b bVar24 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", fVar2, (g) null);
        if (c0350i == null) {
            bVar24.o(null);
        } else {
            final int i26 = 5;
            bVar24.o(new h3.b() { // from class: u3.D
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    List listQ8;
                    List listQ9;
                    List listQ10;
                    List listQ11;
                    List listQ12;
                    List listQ13;
                    List listQ14;
                    List listQ15;
                    List listQ16;
                    List listQ17;
                    List listQ18;
                    List listQ19;
                    List listQ20;
                    List listQ21;
                    List listQ22;
                    switch (i26) {
                        case 0:
                            C0350i c0350i2 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i2.f8751a.f1403m).a(((Long) obj2).longValue(), c0350i2.a());
                                listQ = p092v3.d.h(null);
                                break;
                            } catch (Throwable th) {
                                if (th instanceof C0342a) {
                                    C0342a c0342a = th;
                                    listQ = p100x3.f.q(new Object[]{c0342a.f8730k, c0342a.f8731l, c0342a.f8732m});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0350i3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listQ2 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0344c) c0350i4.f8751a.f1403m).a(((Long) obj5).longValue(), webView2.getSettings());
                                listQ3 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th3) {
                                if (th3 instanceof C0342a) {
                                    C0342a c0342a3 = th3;
                                    listQ3 = p100x3.f.q(new Object[]{c0342a3.f8730k, c0342a3.f8731l, c0342a3.f8732m});
                                } else {
                                    listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), A2.j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                                }
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            C0350i c0350i5 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            K k4 = (K) list3.get(1);
                            try {
                                c0350i5.getClass();
                                webView3.setWebChromeClient(k4);
                                listQ4 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th4) {
                                if (th4 instanceof C0342a) {
                                    C0342a c0342a4 = th4;
                                    listQ4 = p100x3.f.q(new Object[]{c0342a4.f8730k, c0342a4.f8731l, c0342a4.f8732m});
                                } else {
                                    listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), A2.j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                                }
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            C0350i c0350i6 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0350i6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listQ5 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th5) {
                                if (th5 instanceof C0342a) {
                                    C0342a c0342a5 = th5;
                                    listQ5 = p100x3.f.q(new Object[]{c0342a5.f8730k, c0342a5.f8731l, c0342a5.f8732m});
                                } else {
                                    listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), A2.j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                                }
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0350i c0350i7 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0350i7.getClass();
                                webView5.destroy();
                                listQ6 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0350i c0350i8 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0350i8.getClass();
                                webView6.loadData(str, str2, str3);
                                listQ7 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th7) {
                                if (th7 instanceof C0342a) {
                                    C0342a c0342a7 = th7;
                                    listQ7 = p100x3.f.q(new Object[]{c0342a7.f8730k, c0342a7.f8731l, c0342a7.f8732m});
                                } else {
                                    listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), A2.j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                                }
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0350i c0350i9 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0350i9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listQ8 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th8) {
                                if (th8 instanceof C0342a) {
                                    C0342a c0342a8 = th8;
                                    listQ8 = p100x3.f.q(new Object[]{c0342a8.f8730k, c0342a8.f8731l, c0342a8.f8732m});
                                } else {
                                    listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), A2.j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                                }
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            C0350i c0350i10 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0350i10.getClass();
                                webView8.loadUrl(str9, map);
                                listQ9 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th9) {
                                if (th9 instanceof C0342a) {
                                    C0342a c0342a9 = th9;
                                    listQ9 = p100x3.f.q(new Object[]{c0342a9.f8730k, c0342a9.f8731l, c0342a9.f8732m});
                                } else {
                                    listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), A2.j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                                }
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            C0350i c0350i11 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0350i11.getClass();
                                webView9.postUrl(str10, bArr);
                                listQ10 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th10) {
                                if (th10 instanceof C0342a) {
                                    C0342a c0342a10 = th10;
                                    listQ10 = p100x3.f.q(new Object[]{c0342a10.f8730k, c0342a10.f8731l, c0342a10.f8732m});
                                } else {
                                    listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), A2.j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                                }
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            C0350i c0350i12 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0350i12.getClass();
                                listQ11 = p092v3.d.h(webView10.getUrl());
                                break;
                            } catch (Throwable th11) {
                                if (th11 instanceof C0342a) {
                                    C0342a c0342a11 = th11;
                                    listQ11 = p100x3.f.q(new Object[]{c0342a11.f8730k, c0342a11.f8731l, c0342a11.f8732m});
                                } else {
                                    listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), A2.j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                                }
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            C0350i c0350i13 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0350i13.getClass();
                                webView11.goForward();
                                listQ12 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th12) {
                                if (th12 instanceof C0342a) {
                                    C0342a c0342a12 = th12;
                                    listQ12 = p100x3.f.q(new Object[]{c0342a12.f8730k, c0342a12.f8731l, c0342a12.f8732m});
                                } else {
                                    listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), A2.j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                                }
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            C0350i c0350i14 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0350i14.getClass();
                                listQ13 = p092v3.d.h(Boolean.valueOf(webView12.canGoBack()));
                                break;
                            } catch (Throwable th13) {
                                if (th13 instanceof C0342a) {
                                    C0342a c0342a13 = th13;
                                    listQ13 = p100x3.f.q(new Object[]{c0342a13.f8730k, c0342a13.f8731l, c0342a13.f8732m});
                                } else {
                                    listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), A2.j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                                }
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            C0350i c0350i15 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0350i15.getClass();
                                listQ14 = p092v3.d.h(Boolean.valueOf(webView13.canGoForward()));
                                break;
                            } catch (Throwable th14) {
                                if (th14 instanceof C0342a) {
                                    C0342a c0342a14 = th14;
                                    listQ14 = p100x3.f.q(new Object[]{c0342a14.f8730k, c0342a14.f8731l, c0342a14.f8732m});
                                } else {
                                    listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), A2.j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                                }
                            }
                            jVar.V(listQ14);
                            break;
                        case 14:
                            C0350i c0350i16 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0350i16.getClass();
                                webView14.goBack();
                                listQ15 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th15) {
                                if (th15 instanceof C0342a) {
                                    C0342a c0342a15 = th15;
                                    listQ15 = p100x3.f.q(new Object[]{c0342a15.f8730k, c0342a15.f8731l, c0342a15.f8732m});
                                } else {
                                    listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), A2.j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                                }
                            }
                            jVar.V(listQ15);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            C0350i c0350i17 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0350i17.getClass();
                                webView15.reload();
                                listQ16 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th16) {
                                if (th16 instanceof C0342a) {
                                    C0342a c0342a16 = th16;
                                    listQ16 = p100x3.f.q(new Object[]{c0342a16.f8730k, c0342a16.f8731l, c0342a16.f8732m});
                                } else {
                                    listQ16 = p100x3.f.q(new String[]{th16.getClass().getSimpleName(), th16.toString(), A2.j.l("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16))});
                                }
                            }
                            jVar.V(listQ16);
                            break;
                        case 16:
                            C0350i c0350i18 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0350i18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listQ17 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th17) {
                                if (th17 instanceof C0342a) {
                                    C0342a c0342a17 = th17;
                                    listQ17 = p100x3.f.q(new Object[]{c0342a17.f8730k, c0342a17.f8731l, c0342a17.f8732m});
                                } else {
                                    listQ17 = p100x3.f.q(new String[]{th17.getClass().getSimpleName(), th17.toString(), A2.j.l("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17))});
                                }
                            }
                            jVar.V(listQ17);
                            break;
                        case 17:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            p056n3.g gVar = new p056n3.g(jVar, 4);
                            c0350i.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0353l(gVar, 1));
                            break;
                        case 18:
                            C0350i c0350i19 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0350i19.getClass();
                                listQ18 = p092v3.d.h(webView17.getTitle());
                                break;
                            } catch (Throwable th18) {
                                if (th18 instanceof C0342a) {
                                    C0342a c0342a18 = th18;
                                    listQ18 = p100x3.f.q(new Object[]{c0342a18.f8730k, c0342a18.f8731l, c0342a18.f8732m});
                                } else {
                                    listQ18 = p100x3.f.q(new String[]{th18.getClass().getSimpleName(), th18.toString(), A2.j.l("Cause: ", th18.getCause(), ", Stacktrace: ", Log.getStackTraceString(th18))});
                                }
                            }
                            jVar.V(listQ18);
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            C0350i c0350i20 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0350i20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listQ19 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th19) {
                                if (th19 instanceof C0342a) {
                                    C0342a c0342a19 = th19;
                                    listQ19 = p100x3.f.q(new Object[]{c0342a19.f8730k, c0342a19.f8731l, c0342a19.f8732m});
                                } else {
                                    listQ19 = p100x3.f.q(new String[]{th19.getClass().getSimpleName(), th19.toString(), A2.j.l("Cause: ", th19.getCause(), ", Stacktrace: ", Log.getStackTraceString(th19))});
                                }
                            }
                            jVar.V(listQ19);
                            break;
                        case 20:
                            C0350i c0350i21 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0350i21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listQ20 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th20) {
                                if (th20 instanceof C0342a) {
                                    C0342a c0342a20 = th20;
                                    listQ20 = p100x3.f.q(new Object[]{c0342a20.f8730k, c0342a20.f8731l, c0342a20.f8732m});
                                } else {
                                    listQ20 = p100x3.f.q(new String[]{th20.getClass().getSimpleName(), th20.toString(), A2.j.l("Cause: ", th20.getCause(), ", Stacktrace: ", Log.getStackTraceString(th20))});
                                }
                            }
                            jVar.V(listQ20);
                            break;
                        case 21:
                            C0350i c0350i22 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0357p c0357p = (C0357p) obj34;
                            try {
                                c0350i22.getClass();
                                webView19.addJavascriptInterface(c0357p, c0357p.f8772a);
                                listQ21 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th21) {
                                if (th21 instanceof C0342a) {
                                    C0342a c0342a21 = th21;
                                    listQ21 = p100x3.f.q(new Object[]{c0342a21.f8730k, c0342a21.f8731l, c0342a21.f8732m});
                                } else {
                                    listQ21 = p100x3.f.q(new String[]{th21.getClass().getSimpleName(), th21.toString(), A2.j.l("Cause: ", th21.getCause(), ", Stacktrace: ", Log.getStackTraceString(th21))});
                                }
                            }
                            jVar.V(listQ21);
                            break;
                        default:
                            C0350i c0350i23 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0350i23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listQ22 = p092v3.d.h(null);
                                break;
                            } catch (Throwable th22) {
                                if (th22 instanceof C0342a) {
                                    C0342a c0342a22 = th22;
                                    listQ22 = p100x3.f.q(new Object[]{c0342a22.f8730k, c0342a22.f8731l, c0342a22.f8732m});
                                } else {
                                    listQ22 = p100x3.f.q(new String[]{th22.getClass().getSimpleName(), th22.toString(), A2.j.l("Cause: ", th22.getCause(), ", Stacktrace: ", Log.getStackTraceString(th22))});
                                }
                            }
                            jVar.V(listQ22);
                            break;
                    }
                }
            });
        }
    }

    public static void R(Parcel parcel, int i4) {
        parcel.setDataPosition(parcel.dataPosition() + J(parcel, i4));
    }

    public static boolean S(p104z0.l lVar, boolean z4) {
        int i4;
        s sVar = new s(16);
        boolean z5 = true;
        while (true) {
            sVar.J(8);
            if (!lVar.y(sVar.f2798a, 0, 8, true)) {
                break;
            }
            long jB = sVar.B();
            int iM = sVar.m();
            if (jB != 1) {
                i4 = 8;
            } else {
                if (!lVar.y(sVar.f2798a, 8, 8, true)) {
                    break;
                }
                jB = sVar.F();
                i4 = 16;
            }
            long j4 = i4;
            if (jB < j4) {
                break;
            }
            int i5 = (int) (jB - j4);
            if (z5) {
                if (iM != 1718909296 || i5 < 8) {
                    break;
                }
                sVar.J(4);
                lVar.y(sVar.f2798a, 0, 4, false);
                if (sVar.m() != 1751476579) {
                    break;
                }
                if (!z4) {
                    return true;
                }
                lVar.a(i5 - 4, false);
                z5 = false;
            } else {
                if (iM == 1836086884) {
                    return true;
                }
                if (i5 != 0) {
                    lVar.a(i5, false);
                }
            }
        }
        return false;
    }

    public static HashMap U(Location location) {
        if (location == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("latitude", Double.valueOf(location.getLatitude()));
        map.put("longitude", Double.valueOf(location.getLongitude()));
        map.put("timestamp", Long.valueOf(location.getTime()));
        int i4 = Build.VERSION.SDK_INT;
        map.put("is_mocked", Boolean.valueOf(i4 >= 31 ? location.isMock() : location.isFromMockProvider()));
        if (location.hasAltitude()) {
            map.put("altitude", Double.valueOf(location.getAltitude()));
        }
        if (i4 >= 26 && location.hasVerticalAccuracy()) {
            map.put("altitude_accuracy", Float.valueOf(location.getVerticalAccuracyMeters()));
        }
        if (location.hasAccuracy()) {
            map.put("accuracy", Double.valueOf(location.getAccuracy()));
        }
        if (location.hasBearing()) {
            map.put("heading", Double.valueOf(location.getBearing()));
        }
        if (i4 >= 26 && location.hasBearingAccuracy()) {
            map.put("heading_accuracy", Float.valueOf(location.getBearingAccuracyDegrees()));
        }
        if (location.hasSpeed()) {
            map.put("speed", Double.valueOf(location.getSpeed()));
        }
        if (i4 >= 26 && location.hasSpeedAccuracy()) {
            map.put("speed_accuracy", Double.valueOf(location.getSpeedAccuracyMetersPerSecond()));
        }
        if (location.getExtras() != null) {
            if (location.getExtras().containsKey("geolocator_mslAltitude")) {
                map.put("altitude", Double.valueOf(location.getExtras().getDouble("geolocator_mslAltitude")));
            }
            if (location.getExtras().containsKey("geolocator_mslSatelliteCount")) {
                map.put("gnss_satellite_count", Double.valueOf(location.getExtras().getDouble("geolocator_mslSatelliteCount")));
            }
            if (location.getExtras().containsKey("geolocator_mslSatellitesUsedInFix")) {
                map.put("gnss_satellites_used_in_fix", Double.valueOf(location.getExtras().getDouble("geolocator_mslSatellitesUsedInFix")));
            }
            if (i4 >= 34 && location.hasMslAltitude()) {
                map.put("altitude", Double.valueOf(location.getMslAltitudeMeters()));
                if (location.hasMslAltitudeAccuracy()) {
                    map.put("altitude_accuracy", Float.valueOf(location.getMslAltitudeAccuracyMeters()));
                }
            }
        }
        return map;
    }

    public static int V(Parcel parcel) {
        int i4 = parcel.readInt();
        int iJ = J(parcel, i4);
        char c5 = (char) i4;
        int iDataPosition = parcel.dataPosition();
        if (c5 != 20293) {
            throw new Q1.a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i4))), parcel);
        }
        int i5 = iJ + iDataPosition;
        if (i5 < iDataPosition || i5 > parcel.dataSize()) {
            throw new Q1.a(A2.j.h(iDataPosition, i5, "Size read is invalid start=", " end="), parcel);
        }
        return i5;
    }

    public static Object W(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(W(it.next()));
                }
                return jSONArray;
            }
            if (obj.getClass().isArray()) {
                JSONArray jSONArray2 = new JSONArray();
                int length = Array.getLength(obj);
                for (int i4 = 0; i4 < length; i4++) {
                    jSONArray2.put(W(Array.get(obj, i4)));
                }
                return jSONArray2;
            }
            if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    jSONObject.put((String) entry.getKey(), W(entry.getValue()));
                }
                return jSONObject;
            }
            if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                return obj;
            }
            if (obj.getClass().getPackage().getName().startsWith("java.")) {
                return obj.toString();
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public static void Y(Parcel parcel, int i4, int i5) {
        int iJ = J(parcel, i4);
        if (iJ == i5) {
            return;
        }
        String hexString = Integer.toHexString(iJ);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i5);
        sb.append(" got ");
        sb.append(iJ);
        sb.append(" (0x");
        throw new Q1.a(p066q.a.f(sb, hexString, ")"), parcel);
    }

    public static void Z(int i4, int i5) {
        String strE0;
        if (i4 < 0 || i4 >= i5) {
            if (i4 < 0) {
                strE0 = k2.a.e0("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i5 < 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 15);
                    sb.append("negative size: ");
                    sb.append(i5);
                    throw new IllegalArgumentException(sb.toString());
                }
                strE0 = k2.a.e0("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i5));
            }
            throw new IndexOutOfBoundsException(strE0);
        }
    }

    public static final List a(Throwable th) {
        return p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), A2.j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
    }

    public static void a0(int i4, int i5, int i6) {
        String strB0;
        if (i4 < 0 || i5 < i4 || i5 > i6) {
            if (i4 < 0 || i4 > i6) {
                strB0 = b0(i4, i6, "start index");
            } else {
                strB0 = (i5 < 0 || i5 > i6) ? b0(i5, i6, "end index") : k2.a.e0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i5), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strB0);
        }
    }

    public static Object b(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static String b0(int i4, int i5, String str) {
        if (i4 < 0) {
            return k2.a.e0("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i5 >= 0) {
            return k2.a.e0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i5));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 15);
        sb.append("negative size: ");
        sb.append(i5);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void c(h hVar) {
        if (hVar != null) {
            try {
                hVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public static Uri d(Uri uri, int i4, Context context) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                File fileCreateTempFile = File.createTempFile(p066q.a.d("JPEG_", new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()), "_"), ".jpg", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, i4, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                Uri uriFromFile = Uri.fromFile(fileCreateTempFile);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return uriFromFile;
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e5) {
            throw new RuntimeException(e5);
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static Parcelable e(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iJ = J(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iJ == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iJ);
        return parcelable;
    }

    public static String f(Parcel parcel, int i4) {
        int iJ = J(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iJ == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iJ);
        return string;
    }

    public static Object[] g(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iJ = J(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iJ == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iJ);
        return objArrCreateTypedArray;
    }

    public static ArrayList h(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iJ = J(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iJ == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iJ);
        return arrayListCreateTypedArrayList;
    }

    public static boolean l(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                Iterable cVar = new c(0, objArr.length - 1, 1);
                if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
                    Iterator it = cVar.iterator();
                    while (((Q3.b) it).f1415m) {
                        int iNextInt = ((Q3.b) it).nextInt();
                        if (!l(objArr[iNextInt], objArr2[iNextInt])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                Iterable iterableM = p100x3.h.m((Collection) obj);
                if (!(iterableM instanceof Collection) || !((Collection) iterableM).isEmpty()) {
                    Iterator it2 = iterableM.iterator();
                    while (((Q3.b) it2).f1415m) {
                        int iNextInt2 = ((Q3.b) it2).nextInt();
                        if (!l(list.get(iNextInt2), list2.get(iNextInt2))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return i.a(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey()) || !l(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean m(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                Iterable cVar = new c(0, objArr.length - 1, 1);
                if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
                    Iterator it = cVar.iterator();
                    while (((Q3.b) it).f1415m) {
                        int iNextInt = ((Q3.b) it).nextInt();
                        if (!m(objArr[iNextInt], objArr2[iNextInt])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                Iterable iterableM = p100x3.h.m((Collection) obj);
                if (!(iterableM instanceof Collection) || !((Collection) iterableM).isEmpty()) {
                    Iterator it2 = iterableM.iterator();
                    while (((Q3.b) it2).f1415m) {
                        int iNextInt2 = ((Q3.b) it2).nextInt();
                        if (!m(list.get(iNextInt2), list2.get(iNextInt2))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return i.a(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey()) || !m(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean n(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                Iterable cVar = new c(0, objArr.length - 1, 1);
                if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
                    Iterator it = cVar.iterator();
                    while (((Q3.b) it).f1415m) {
                        int iNextInt = ((Q3.b) it).nextInt();
                        if (!n(objArr[iNextInt], objArr2[iNextInt])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                Iterable iterableM = p100x3.h.m((Collection) obj);
                if (!(iterableM instanceof Collection) || !((Collection) iterableM).isEmpty()) {
                    Iterator it2 = iterableM.iterator();
                    while (((Q3.b) it2).f1415m) {
                        int iNextInt2 = ((Q3.b) it2).nextInt();
                        if (!n(list.get(iNextInt2), list2.get(iNextInt2))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return i.a(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey()) || !n(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void o(Parcel parcel, int i4) {
        if (parcel.dataPosition() != i4) {
            throw new Q1.a(A2.j.i(i4, "Overread allowed size end="), parcel);
        }
    }

    public static final C3.b p(Enum[] enumArr) {
        i.e(enumArr, "entries");
        return new C3.b(enumArr);
    }

    public static InvocationHandler q() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e5) {
                throw new RuntimeException(e5);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static ColorStateList r(Context context, int i4) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        p089v.h hVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        p089v.i iVar = new p089v.i(resources, theme);
        synchronized (k.f8823c) {
            try {
                SparseArray sparseArray = (SparseArray) k.f8822b.get(iVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (hVar = (p089v.h) sparseArray.get(i4)) == null) {
                    colorStateList = null;
                } else {
                    if (hVar.f8815b.equals(resources.getConfiguration())) {
                        if (theme != null || hVar.f8816c != 0) {
                            if (theme == null || hVar.f8816c != theme.hashCode()) {
                            }
                        }
                        colorStateList = hVar.f8814a;
                    }
                    sparseArray.remove(i4);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = k.f8821a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i4, typedValue, true);
        int i5 = typedValue.type;
        if (i5 < 28 || i5 > 31) {
            try {
                colorStateListA = p089v.c.a(resources, resources.getXml(i4), theme);
            } catch (Exception e5) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e5);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i4, theme);
        }
        synchronized (k.f8823c) {
            try {
                WeakHashMap weakHashMap = k.f8822b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(iVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(iVar, sparseArray2);
                }
                sparseArray2.append(i4, new p089v.h(colorStateListA, iVar.f8817a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static String s(Object obj, Class cls) {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                return (String) cls.getMethod("getPath", null).invoke(obj, null);
            }
            File file = (File) cls.getMethod("getDirectory", null).invoke(obj, null);
            if (file != null) {
                return file.getPath();
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public static float t(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.b(edgeEffect);
        }
        return 0.0f;
    }

    public static Drawable u(Context context, int i4) {
        return C0256n0.b().c(context, i4);
    }

    public static String v(Context context, Uri uri) {
        Uri uri2;
        int iLastIndexOf;
        String path = null;
        try {
            if (uri.getScheme().equals("content")) {
                uri2 = uri;
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            path = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                        }
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                }
                cursorQuery.close();
            } else {
                uri2 = uri;
            }
            return (path != null || (iLastIndexOf = (path = uri2.getPath()).lastIndexOf(47)) == -1) ? path : path.substring(iLastIndexOf + 1);
        } catch (Exception e5) {
            Log.e("FilePickerUtils", "Failed to handle file name: " + e5.toString());
            return path;
        }
    }

    public static int w(e eVar) {
        Long l3 = eVar.f7606c;
        int i4 = Build.VERSION.SDK_INT;
        int pickImagesMaxLimit = (i4 >= 33 || (i4 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) ? MediaStore.getPickImagesMaxLimit() : Integer.MAX_VALUE;
        return (l3 == null || l3.longValue() >= ((long) pickImagesMaxLimit)) ? pickImagesMaxLimit : Math.toIntExact(l3.longValue());
    }

    public static String[] z(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension((String) arrayList.get(i4));
            if (mimeTypeFromExtension == null) {
                Log.w("FilePickerUtils", "Custom file type " + ((String) arrayList.get(i4)) + " is unsupported and will be ignored.");
            } else {
                arrayList2.add(mimeTypeFromExtension);
            }
        }
        Log.d("FilePickerUtils", "Allowed file extensions mimes: " + arrayList2);
        return (String[]) arrayList2.toArray(new String[0]);
    }

    public abstract void B(Throwable th);

    public abstract void C(B2.b bVar);

    public abstract void M(boolean z4);

    public boolean T(I2.c cVar) {
        return false;
    }

    public abstract void X(byte[] bArr, int i4, int i5);

    public abstract F2.c i(MediaFormat mediaFormat, String str);

    public F j(I0.a aVar) {
        ByteBuffer byteBuffer = aVar.f3326o;
        byteBuffer.getClass();
        p000a.a.i(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return k(aVar, byteBuffer);
    }

    public abstract F k(I0.a aVar, ByteBuffer byteBuffer);

    public abstract MediaFormat x(I2.c cVar);

    public abstract String y();

    public void L(boolean z4) {
    }
}
