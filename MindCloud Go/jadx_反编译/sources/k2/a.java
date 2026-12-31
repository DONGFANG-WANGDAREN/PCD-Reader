package k2;

import E.AbstractC0004e;
import E.AbstractC0009j;
import E.B;
import E.C0015p;
import E.H;
import G3.k;
import H.h;
import K3.e;
import K3.i;
import L2.j0;
import Q2.b;
import X.r;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.StatFs;
import android.text.SpannableStringBuilder;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AtomicFile;
import android.util.Log;
import android.util.Range;
import android.view.ActionMode;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.View;
import android.widget.TextView;
import androidx.datastore.preferences.protobuf.C0143g;
import h3.f;
import h3.l;
import h3.m;
import io.sentry.protocol.Device;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p006b0.C0185u;
import p009b3.c;
import p017d2.j;
import p088u3.C0344c;
import p088u3.C0346e;
import p088u3.C0350i;
import p092v3.d;
import p095w1.g;
import p100x3.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f7261a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f7262b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f7263c = 0.3f;
    public static Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f7264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f7265f;
    public static Boolean g;

    public static P.b A(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j4;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i4 = byteBufferDuplicate.getShort() & 65535;
        if (i4 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                j4 = -1;
                break;
            }
            int i6 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i6) {
                break;
            }
            i5++;
        }
        if (j4 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j4 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j5 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i7 = 0; i7 < j5; i7++) {
                int i8 = byteBufferDuplicate.getInt();
                long j6 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i8 || 1701669481 == i8) {
                    byteBufferDuplicate.position((int) (j6 + j4));
                    P.b bVar = new P.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.d = byteBufferDuplicate;
                    bVar.f322a = iPosition;
                    int i9 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f323b = i9;
                    bVar.f324c = ((ByteBuffer) bVar.d).getShort(i9);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static int B(r rVar, int i4, int i5, int i6) {
        p000a.a.i(Math.max(Math.max(i4, i5), i6) <= 31);
        int i7 = (1 << i4) - 1;
        int i8 = (1 << i5) - 1;
        g.b(g.b(i7, i8), 1 << i6);
        if (rVar.b() < i4) {
            return -1;
        }
        int i9 = rVar.i(i4);
        if (i9 == i7) {
            if (rVar.b() < i5) {
                return -1;
            }
            int i10 = rVar.i(i5);
            i9 += i10;
            if (i10 == i8) {
                if (rVar.b() < i6) {
                    return -1;
                }
                return rVar.i(i6) + i9;
            }
        }
        return i9;
    }

    public static void C(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            AbstractC0009j.n(context, broadcastReceiver, intentFilter);
        } else if (i4 >= 26) {
            AbstractC0009j.m(context, broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    public static Uri D(Uri uri) {
        if (!uri.isHierarchical() || uri.getQueryParameter("CMCD") == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!str.equals("CMCD")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str, it.next());
                }
            }
        }
        return builderBuildUpon.build();
    }

    public static void E(Activity activity, String[] strArr, int i4) {
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < strArr.length; i5++) {
            if (TextUtils.isEmpty(strArr[i5])) {
                throw new IllegalArgumentException(p066q.a.f(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i5], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i5));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i6 = 0;
            for (int i7 = 0; i7 < strArr.length; i7++) {
                if (!hashSet.contains(Integer.valueOf(i7))) {
                    strArr2[i6] = strArr[i7];
                    i6++;
                }
            }
        }
        activity.requestPermissions(strArr, i4);
    }

    public static int F(double d5) {
        if (Double.isNaN(d5)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d5 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d5 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d5);
    }

    public static int G(float f3) {
        if (Float.isNaN(f3)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f3);
    }

    public static void H(TextView textView, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC0004e.o(textView, i4);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i5 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i4 > Math.abs(i5)) {
            textView.setPadding(textView.getPaddingLeft(), i4 + i5, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void I(TextView textView, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i5 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i4 > Math.abs(i5)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i4 - i5);
        }
    }

    public static void J(f fVar, final C0344c c0344c) {
        i.e(fVar, "binaryMessenger");
        p097w3.f fVar2 = C0346e.f8745b;
        B2.b bVar = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (l) fVar2.getValue(), (L1.g) null);
        if (c0344c != null) {
            final int i4 = 0;
            bVar.o(new h3.b() { // from class: u3.d
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    switch (i4) {
                        case 0:
                            C0344c c0344c2 = c0344c;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l3 = (Long) obj2;
                            long jLongValue = l3.longValue();
                            try {
                                c0344c2.f();
                                Object objE = c0344c2.e(jLongValue);
                                if (objE instanceof S) {
                                    ((S) objE).destroy();
                                }
                                c0344c2.d.remove(l3);
                                listQ = d.h(null);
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
                        default:
                            C0344c c0344c3 = c0344c;
                            try {
                                c0344c3.f8735b.clear();
                                c0344c3.f8736c.clear();
                                c0344c3.d.clear();
                                c0344c3.f8738f.clear();
                                listQ2 = d.h(null);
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
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.clear", (l) fVar2.getValue(), (L1.g) null);
        if (c0344c == null) {
            bVar2.o(null);
        } else {
            final int i5 = 1;
            bVar2.o(new h3.b() { // from class: u3.d
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    switch (i5) {
                        case 0:
                            C0344c c0344c2 = c0344c;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l3 = (Long) obj2;
                            long jLongValue = l3.longValue();
                            try {
                                c0344c2.f();
                                Object objE = c0344c2.e(jLongValue);
                                if (objE instanceof S) {
                                    ((S) objE).destroy();
                                }
                                c0344c2.d.remove(l3);
                                listQ = d.h(null);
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
                        default:
                            C0344c c0344c3 = c0344c;
                            try {
                                c0344c3.f8735b.clear();
                                c0344c3.f8736c.clear();
                                c0344c3.d.clear();
                                c0344c3.f8738f.clear();
                                listQ2 = d.h(null);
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
                    }
                }
            });
        }
    }

    public static void K(f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.instance", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.u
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
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                b bVar3 = c0350i2.f8751a;
                                ((C0344c) bVar3.f1403m).a(jLongValue, (C0356o) bVar3.f1404o);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0356o c0356o = (C0356o) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0350i3.getClass();
                                try {
                                    String[] list2 = c0356o.f8770a.list(str);
                                    listQ2 = d.h(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e5) {
                                    throw new RuntimeException(e5.getMessage());
                                }
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            return;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0356o c0356o2 = (C0356o) obj5;
                            Object obj6 = list3.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0350i4.getClass();
                                listQ3 = d.h(((c) c0356o2.f8771b.f215l).b(str2));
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
                            return;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.list", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.u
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
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                b bVar4 = c0350i2.f8751a;
                                ((C0344c) bVar4.f1403m).a(jLongValue, (C0356o) bVar4.f1404o);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0356o c0356o = (C0356o) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0350i3.getClass();
                                try {
                                    String[] list2 = c0356o.f8770a.list(str);
                                    listQ2 = d.h(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e5) {
                                    throw new RuntimeException(e5.getMessage());
                                }
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            return;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0356o c0356o2 = (C0356o) obj5;
                            Object obj6 = list3.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0350i4.getClass();
                                listQ3 = d.h(((c) c0356o2.f8771b.f215l).b(str2));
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
                            return;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.getAssetFilePathByName", fVar2, (L1.g) null);
        if (c0350i == null) {
            bVar4.o(null);
        } else {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.u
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
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                b bVar5 = c0350i2.f8751a;
                                ((C0344c) bVar5.f1403m).a(jLongValue, (C0356o) bVar5.f1404o);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            C0350i c0350i3 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0356o c0356o = (C0356o) obj3;
                            Object obj4 = list.get(1);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0350i3.getClass();
                                try {
                                    String[] list2 = c0356o.f8770a.list(str);
                                    listQ2 = d.h(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e5) {
                                    throw new RuntimeException(e5.getMessage());
                                }
                            } catch (Throwable th2) {
                                if (th2 instanceof C0342a) {
                                    C0342a c0342a2 = th2;
                                    listQ2 = p100x3.f.q(new Object[]{c0342a2.f8730k, c0342a2.f8731l, c0342a2.f8732m});
                                } else {
                                    listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), A2.j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                                }
                            }
                            jVar.V(listQ2);
                            return;
                        default:
                            C0350i c0350i4 = c0350i;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0356o c0356o2 = (C0356o) obj5;
                            Object obj6 = list3.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0350i4.getClass();
                                listQ3 = d.h(((c) c0356o2.f8771b.f215l).b(str2));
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
                            return;
                    }
                }
            });
        }
    }

    public static void L(f fVar, final C0350i c0350i) {
        Q2.b bVar;
        i.e(fVar, "binaryMessenger");
        l fVar2 = (c0350i == null || (bVar = c0350i.f8751a) == null) ? new defpackage.f(3) : bVar.b();
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.scrollTo", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i4 = 0;
            bVar2.o(new h3.b() { // from class: u3.y
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    int i5;
                    int i6 = i4;
                    int i7 = 0;
                    C0350i c0350i2 = c0350i;
                    switch (i6) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0350i2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0350i2.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listQ2 = d.h(null);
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
                            return;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0350i2.getClass();
                                listQ3 = d.h(new P(view3.getScrollX(), view3.getScrollY()));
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
                            return;
                        case 3:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i2.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listQ4 = d.h(null);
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
                            return;
                        case 4:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i2.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listQ5 = d.h(null);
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
                            return;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            r rVar = (r) obj14;
                            try {
                                c0350i2.getClass();
                                int iOrdinal = rVar.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    b bVar3 = c0350i2.f8751a;
                                    r rVar2 = r.UNKNOWN;
                                    bVar3.getClass();
                                    throw new IllegalArgumentException(rVar2 + " doesn't represent a native value.");
                                }
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            return;
                        default:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj15 = list6.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj15;
                            Object obj16 = list6.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            List list7 = (List) obj16;
                            try {
                                c0350i2.getClass();
                                if (list7.isEmpty()) {
                                    E e5 = new E(11);
                                    Field field = H.f249a;
                                    B.c(view7, e5);
                                } else {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        switch (((T) it.next()).ordinal()) {
                                            case 0:
                                                i5 = i7 | 519;
                                                break;
                                            case 1:
                                                i5 = i7 | 128;
                                                break;
                                            case 2:
                                                i5 = i7 | 4;
                                                break;
                                            case 3:
                                                i5 = i7 | 8;
                                                break;
                                            case 4:
                                                i5 = i7 | 32;
                                                break;
                                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                i5 = i7 | 2;
                                                break;
                                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                i5 = i7 | 1;
                                                break;
                                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i5 = i7 | 16;
                                                break;
                                            case 8:
                                                i5 = i7 | 64;
                                                break;
                                            default:
                                                continue;
                                        }
                                        i7 = i5;
                                    }
                                    C0185u c0185u = new C0185u(i7, 4);
                                    Field field2 = H.f249a;
                                    B.c(view7, c0185u);
                                }
                                listQ7 = d.h(null);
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
                            return;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.scrollBy", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i5 = 1;
            bVar3.o(new h3.b() { // from class: u3.y
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    int i6;
                    int i7 = i5;
                    int i8 = 0;
                    C0350i c0350i2 = c0350i;
                    switch (i7) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0350i2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0350i2.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listQ2 = d.h(null);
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
                            return;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0350i2.getClass();
                                listQ3 = d.h(new P(view3.getScrollX(), view3.getScrollY()));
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
                            return;
                        case 3:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i2.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listQ4 = d.h(null);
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
                            return;
                        case 4:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i2.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listQ5 = d.h(null);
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
                            return;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            r rVar = (r) obj14;
                            try {
                                c0350i2.getClass();
                                int iOrdinal = rVar.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    b bVar4 = c0350i2.f8751a;
                                    r rVar2 = r.UNKNOWN;
                                    bVar4.getClass();
                                    throw new IllegalArgumentException(rVar2 + " doesn't represent a native value.");
                                }
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            return;
                        default:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj15 = list6.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj15;
                            Object obj16 = list6.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            List list7 = (List) obj16;
                            try {
                                c0350i2.getClass();
                                if (list7.isEmpty()) {
                                    E e5 = new E(11);
                                    Field field = H.f249a;
                                    B.c(view7, e5);
                                } else {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        switch (((T) it.next()).ordinal()) {
                                            case 0:
                                                i6 = i8 | 519;
                                                break;
                                            case 1:
                                                i6 = i8 | 128;
                                                break;
                                            case 2:
                                                i6 = i8 | 4;
                                                break;
                                            case 3:
                                                i6 = i8 | 8;
                                                break;
                                            case 4:
                                                i6 = i8 | 32;
                                                break;
                                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                i6 = i8 | 2;
                                                break;
                                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                i6 = i8 | 1;
                                                break;
                                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i6 = i8 | 16;
                                                break;
                                            case 8:
                                                i6 = i8 | 64;
                                                break;
                                            default:
                                                continue;
                                        }
                                        i8 = i6;
                                    }
                                    C0185u c0185u = new C0185u(i8, 4);
                                    Field field2 = H.f249a;
                                    B.c(view7, c0185u);
                                }
                                listQ7 = d.h(null);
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
                            return;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.getScrollPosition", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i6 = 2;
            bVar4.o(new h3.b() { // from class: u3.y
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    int i7;
                    int i8 = i6;
                    int i9 = 0;
                    C0350i c0350i2 = c0350i;
                    switch (i8) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0350i2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0350i2.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listQ2 = d.h(null);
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
                            return;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0350i2.getClass();
                                listQ3 = d.h(new P(view3.getScrollX(), view3.getScrollY()));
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
                            return;
                        case 3:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i2.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listQ4 = d.h(null);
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
                            return;
                        case 4:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i2.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listQ5 = d.h(null);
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
                            return;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            r rVar = (r) obj14;
                            try {
                                c0350i2.getClass();
                                int iOrdinal = rVar.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    b bVar5 = c0350i2.f8751a;
                                    r rVar2 = r.UNKNOWN;
                                    bVar5.getClass();
                                    throw new IllegalArgumentException(rVar2 + " doesn't represent a native value.");
                                }
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            return;
                        default:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj15 = list6.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj15;
                            Object obj16 = list6.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            List list7 = (List) obj16;
                            try {
                                c0350i2.getClass();
                                if (list7.isEmpty()) {
                                    E e5 = new E(11);
                                    Field field = H.f249a;
                                    B.c(view7, e5);
                                } else {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        switch (((T) it.next()).ordinal()) {
                                            case 0:
                                                i7 = i9 | 519;
                                                break;
                                            case 1:
                                                i7 = i9 | 128;
                                                break;
                                            case 2:
                                                i7 = i9 | 4;
                                                break;
                                            case 3:
                                                i7 = i9 | 8;
                                                break;
                                            case 4:
                                                i7 = i9 | 32;
                                                break;
                                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                i7 = i9 | 2;
                                                break;
                                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                i7 = i9 | 1;
                                                break;
                                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i7 = i9 | 16;
                                                break;
                                            case 8:
                                                i7 = i9 | 64;
                                                break;
                                            default:
                                                continue;
                                        }
                                        i9 = i7;
                                    }
                                    C0185u c0185u = new C0185u(i9, 4);
                                    Field field2 = H.f249a;
                                    B.c(view7, c0185u);
                                }
                                listQ7 = d.h(null);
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
                            return;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.setVerticalScrollBarEnabled", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i7 = 3;
            bVar5.o(new h3.b() { // from class: u3.y
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    int i8;
                    int i9 = i7;
                    int i10 = 0;
                    C0350i c0350i2 = c0350i;
                    switch (i9) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0350i2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0350i2.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listQ2 = d.h(null);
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
                            return;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0350i2.getClass();
                                listQ3 = d.h(new P(view3.getScrollX(), view3.getScrollY()));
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
                            return;
                        case 3:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i2.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listQ4 = d.h(null);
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
                            return;
                        case 4:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i2.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listQ5 = d.h(null);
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
                            return;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            r rVar = (r) obj14;
                            try {
                                c0350i2.getClass();
                                int iOrdinal = rVar.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    b bVar6 = c0350i2.f8751a;
                                    r rVar2 = r.UNKNOWN;
                                    bVar6.getClass();
                                    throw new IllegalArgumentException(rVar2 + " doesn't represent a native value.");
                                }
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            return;
                        default:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj15 = list6.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj15;
                            Object obj16 = list6.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            List list7 = (List) obj16;
                            try {
                                c0350i2.getClass();
                                if (list7.isEmpty()) {
                                    E e5 = new E(11);
                                    Field field = H.f249a;
                                    B.c(view7, e5);
                                } else {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        switch (((T) it.next()).ordinal()) {
                                            case 0:
                                                i8 = i10 | 519;
                                                break;
                                            case 1:
                                                i8 = i10 | 128;
                                                break;
                                            case 2:
                                                i8 = i10 | 4;
                                                break;
                                            case 3:
                                                i8 = i10 | 8;
                                                break;
                                            case 4:
                                                i8 = i10 | 32;
                                                break;
                                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                i8 = i10 | 2;
                                                break;
                                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                i8 = i10 | 1;
                                                break;
                                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i8 = i10 | 16;
                                                break;
                                            case 8:
                                                i8 = i10 | 64;
                                                break;
                                            default:
                                                continue;
                                        }
                                        i10 = i8;
                                    }
                                    C0185u c0185u = new C0185u(i10, 4);
                                    Field field2 = H.f249a;
                                    B.c(view7, c0185u);
                                }
                                listQ7 = d.h(null);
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
                            return;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        B2.b bVar6 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.setHorizontalScrollBarEnabled", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i8 = 4;
            bVar6.o(new h3.b() { // from class: u3.y
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    int i9;
                    int i10 = i8;
                    int i11 = 0;
                    C0350i c0350i2 = c0350i;
                    switch (i10) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0350i2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0350i2.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listQ2 = d.h(null);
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
                            return;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0350i2.getClass();
                                listQ3 = d.h(new P(view3.getScrollX(), view3.getScrollY()));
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
                            return;
                        case 3:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i2.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listQ4 = d.h(null);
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
                            return;
                        case 4:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i2.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listQ5 = d.h(null);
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
                            return;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            r rVar = (r) obj14;
                            try {
                                c0350i2.getClass();
                                int iOrdinal = rVar.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    b bVar7 = c0350i2.f8751a;
                                    r rVar2 = r.UNKNOWN;
                                    bVar7.getClass();
                                    throw new IllegalArgumentException(rVar2 + " doesn't represent a native value.");
                                }
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            return;
                        default:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj15 = list6.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj15;
                            Object obj16 = list6.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            List list7 = (List) obj16;
                            try {
                                c0350i2.getClass();
                                if (list7.isEmpty()) {
                                    E e5 = new E(11);
                                    Field field = H.f249a;
                                    B.c(view7, e5);
                                } else {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        switch (((T) it.next()).ordinal()) {
                                            case 0:
                                                i9 = i11 | 519;
                                                break;
                                            case 1:
                                                i9 = i11 | 128;
                                                break;
                                            case 2:
                                                i9 = i11 | 4;
                                                break;
                                            case 3:
                                                i9 = i11 | 8;
                                                break;
                                            case 4:
                                                i9 = i11 | 32;
                                                break;
                                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                i9 = i11 | 2;
                                                break;
                                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                i9 = i11 | 1;
                                                break;
                                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i9 = i11 | 16;
                                                break;
                                            case 8:
                                                i9 = i11 | 64;
                                                break;
                                            default:
                                                continue;
                                        }
                                        i11 = i9;
                                    }
                                    C0185u c0185u = new C0185u(i11, 4);
                                    Field field2 = H.f249a;
                                    B.c(view7, c0185u);
                                }
                                listQ7 = d.h(null);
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
                            return;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        B2.b bVar7 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.setOverScrollMode", fVar2, (L1.g) null);
        if (c0350i != null) {
            final int i9 = 5;
            bVar7.o(new h3.b() { // from class: u3.y
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    int i10;
                    int i11 = i9;
                    int i12 = 0;
                    C0350i c0350i2 = c0350i;
                    switch (i11) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0350i2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0350i2.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listQ2 = d.h(null);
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
                            return;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0350i2.getClass();
                                listQ3 = d.h(new P(view3.getScrollX(), view3.getScrollY()));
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
                            return;
                        case 3:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i2.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listQ4 = d.h(null);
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
                            return;
                        case 4:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i2.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listQ5 = d.h(null);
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
                            return;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            r rVar = (r) obj14;
                            try {
                                c0350i2.getClass();
                                int iOrdinal = rVar.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    b bVar8 = c0350i2.f8751a;
                                    r rVar2 = r.UNKNOWN;
                                    bVar8.getClass();
                                    throw new IllegalArgumentException(rVar2 + " doesn't represent a native value.");
                                }
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            return;
                        default:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj15 = list6.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj15;
                            Object obj16 = list6.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            List list7 = (List) obj16;
                            try {
                                c0350i2.getClass();
                                if (list7.isEmpty()) {
                                    E e5 = new E(11);
                                    Field field = H.f249a;
                                    B.c(view7, e5);
                                } else {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        switch (((T) it.next()).ordinal()) {
                                            case 0:
                                                i10 = i12 | 519;
                                                break;
                                            case 1:
                                                i10 = i12 | 128;
                                                break;
                                            case 2:
                                                i10 = i12 | 4;
                                                break;
                                            case 3:
                                                i10 = i12 | 8;
                                                break;
                                            case 4:
                                                i10 = i12 | 32;
                                                break;
                                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                i10 = i12 | 2;
                                                break;
                                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                i10 = i12 | 1;
                                                break;
                                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i10 = i12 | 16;
                                                break;
                                            case 8:
                                                i10 = i12 | 64;
                                                break;
                                            default:
                                                continue;
                                        }
                                        i12 = i10;
                                    }
                                    C0185u c0185u = new C0185u(i12, 4);
                                    Field field2 = H.f249a;
                                    B.c(view7, c0185u);
                                }
                                listQ7 = d.h(null);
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
                            return;
                    }
                }
            });
        } else {
            bVar7.o(null);
        }
        B2.b bVar8 = new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.setInsetListenerToSetInsetsToZero", fVar2, (L1.g) null);
        if (c0350i == null) {
            bVar8.o(null);
        } else {
            final int i10 = 6;
            bVar8.o(new h3.b() { // from class: u3.y
                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    List listQ7;
                    int i11;
                    int i12 = i10;
                    int i13 = 0;
                    C0350i c0350i2 = c0350i;
                    switch (i12) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0350i2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listQ = d.h(null);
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
                            return;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0350i2.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listQ2 = d.h(null);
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
                            return;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0350i2.getClass();
                                listQ3 = d.h(new P(view3.getScrollX(), view3.getScrollY()));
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
                            return;
                        case 3:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0350i2.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listQ4 = d.h(null);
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
                            return;
                        case 4:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0350i2.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listQ5 = d.h(null);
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
                            return;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            r rVar = (r) obj14;
                            try {
                                c0350i2.getClass();
                                int iOrdinal = rVar.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    b bVar9 = c0350i2.f8751a;
                                    r rVar2 = r.UNKNOWN;
                                    bVar9.getClass();
                                    throw new IllegalArgumentException(rVar2 + " doesn't represent a native value.");
                                }
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C0342a) {
                                    C0342a c0342a6 = th6;
                                    listQ6 = p100x3.f.q(new Object[]{c0342a6.f8730k, c0342a6.f8731l, c0342a6.f8732m});
                                } else {
                                    listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), A2.j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                                }
                            }
                            jVar.V(listQ6);
                            return;
                        default:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj15 = list6.get(0);
                            i.c(obj15, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj15;
                            Object obj16 = list6.get(1);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            List list7 = (List) obj16;
                            try {
                                c0350i2.getClass();
                                if (list7.isEmpty()) {
                                    E e5 = new E(11);
                                    Field field = H.f249a;
                                    B.c(view7, e5);
                                } else {
                                    Iterator it = list7.iterator();
                                    while (it.hasNext()) {
                                        switch (((T) it.next()).ordinal()) {
                                            case 0:
                                                i11 = i13 | 519;
                                                break;
                                            case 1:
                                                i11 = i13 | 128;
                                                break;
                                            case 2:
                                                i11 = i13 | 4;
                                                break;
                                            case 3:
                                                i11 = i13 | 8;
                                                break;
                                            case 4:
                                                i11 = i13 | 32;
                                                break;
                                            case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                i11 = i13 | 2;
                                                break;
                                            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                i11 = i13 | 1;
                                                break;
                                            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i11 = i13 | 16;
                                                break;
                                            case 8:
                                                i11 = i13 | 64;
                                                break;
                                            default:
                                                continue;
                                        }
                                        i13 = i11;
                                    }
                                    C0185u c0185u = new C0185u(i13, 4);
                                    Field field2 = H.f249a;
                                    B.c(view7, c0185u);
                                }
                                listQ7 = d.h(null);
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
                            return;
                    }
                }
            });
        }
    }

    public static boolean M(Activity activity, String str) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i4 >= 32) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        if (i4 != 31) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        try {
            return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    public static void N(r rVar) {
        rVar.t(3);
        rVar.t(8);
        boolean zH = rVar.h();
        boolean zH2 = rVar.h();
        if (zH) {
            rVar.t(5);
        }
        if (zH2) {
            rVar.t(6);
        }
    }

    public static void O(r rVar) {
        int i4;
        int i5 = rVar.i(2);
        if (i5 == 0) {
            rVar.t(6);
            return;
        }
        int iB = B(rVar, 5, 8, 16) + 1;
        if (i5 == 1) {
            rVar.t(iB * 7);
            return;
        }
        if (i5 == 2) {
            boolean zH = rVar.h();
            int i6 = zH ? 1 : 5;
            int i7 = zH ? 7 : 5;
            int i8 = zH ? 8 : 6;
            int i9 = 0;
            while (i9 < iB) {
                if (rVar.h()) {
                    rVar.t(7);
                    i4 = 0;
                } else {
                    if (rVar.i(2) == 3 && rVar.i(i7) * i6 != 0) {
                        rVar.s();
                    }
                    i4 = rVar.i(i8) * i6;
                    if (i4 != 0 && i4 != 180) {
                        rVar.s();
                    }
                    rVar.s();
                }
                if (i4 != 0 && i4 != 180 && rVar.h()) {
                    i9++;
                }
                i9++;
            }
        }
    }

    public static Map P(String str) {
        StatFs statFs = new StatFs(str);
        return p100x3.r.q(new p097w3.c("availableBytes", Long.valueOf(statFs.getAvailableBytes())), new p097w3.c("totalBytes", Long.valueOf(statFs.getTotalBytes())));
    }

    public static String Q() {
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US).format(new Date());
        i.d(str, "format(...)");
        return str;
    }

    public static String R(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            if (v(str.charAt(i4))) {
                char[] charArray = str.toCharArray();
                while (i4 < length) {
                    char c5 = charArray[i4];
                    if (v(c5)) {
                        charArray[i4] = (char) (c5 ^ ' ');
                    }
                    i4++;
                }
                return String.valueOf(charArray);
            }
            i4++;
        }
        return str;
    }

    public static String S(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i4 < length) {
                    char c5 = charArray[i4];
                    if (c5 >= 'a' && c5 <= 'z') {
                        charArray[i4] = (char) (c5 ^ ' ');
                    }
                    i4++;
                }
                return String.valueOf(charArray);
            }
            i4++;
        }
        return str;
    }

    public static ActionMode.Callback T(ActionMode.Callback callback) {
        return (!(callback instanceof h) || Build.VERSION.SDK_INT < 26) ? callback : ((h) callback).f524a;
    }

    public static final boolean U(String str, J3.a aVar) {
        try {
            boolean zBooleanValue = ((Boolean) aVar.invoke()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static ActionMode.Callback V(ActionMode.Callback callback, TextView textView) {
        int i4 = Build.VERSION.SDK_INT;
        return (i4 < 26 || i4 > 27 || (callback instanceof h) || callback == null) ? callback : new h(callback, textView);
    }

    public static void W(File file, JSONObject jSONObject) throws Exception {
        i.e(jSONObject, "record");
        AtomicFile atomicFile = new AtomicFile(new File(file, "project_record.json"));
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            String string = jSONObject.toString();
            i.d(string, "toString(...)");
            byte[] bytes = string.getBytes(T3.a.f2007a);
            i.d(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e5) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e5;
        }
    }

    public static void X(Parcel parcel, int i4, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iD0 = d0(parcel, i4);
        parcel.writeStrongBinder(iBinder);
        f0(parcel, iD0);
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, java.util.List] */
    public static void Y(File file) throws Exception {
        int i4;
        String string;
        List listH;
        String path;
        JSONObject jSONObject = new JSONObject();
        byte[] bArr = new byte[65536];
        k kVar = k.f494k;
        int i5 = 0;
        G3.h hVar = new G3.h(new G3.j(new G3.j(file), new j0(i5)), (byte) 0);
        while (true) {
            int i6 = 1;
            if (!hVar.hasNext()) {
                AtomicFile atomicFile = new AtomicFile(new File(file, "odin_integrity.json"));
                FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                try {
                    String string2 = new JSONObject().put("version", 1).put("files", jSONObject).toString();
                    i.d(string2, "toString(...)");
                    byte[] bytes = string2.getBytes(T3.a.f2007a);
                    i.d(bytes, "getBytes(...)");
                    fileOutputStreamStartWrite.write(bytes);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    return;
                } catch (Exception e5) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    throw e5;
                }
            }
            File file2 = (File) hVar.next();
            if (p100x3.f.q(new String[]{"project_record.json", "odin_integrity.json"}).contains(file2.getName())) {
                i4 = i5;
            } else {
                G3.b bVarJ = V.i.J(file2);
                File file3 = bVarJ.f478a;
                ArrayList arrayListS = G3.l.S(bVarJ.f479b);
                G3.b bVarJ2 = V.i.J(file);
                File file4 = bVarJ2.f478a;
                ArrayList arrayListS2 = G3.l.S(bVarJ2.f479b);
                if (file3.equals(file4)) {
                    int size = arrayListS2.size();
                    int size2 = arrayListS.size();
                    int iMin = Math.min(size2, size);
                    int i7 = i5;
                    while (i7 < iMin && i.a(arrayListS.get(i7), arrayListS2.get(i7))) {
                        i7++;
                    }
                    StringBuilder sb = new StringBuilder();
                    int i8 = size - 1;
                    if (i7 <= i8) {
                        while (true) {
                            if (i.a(((File) arrayListS2.get(i8)).getName(), "..")) {
                                string = null;
                            } else {
                                sb.append("..");
                                if (i8 != i7) {
                                    sb.append(File.separatorChar);
                                }
                                if (i8 != i7) {
                                    i8--;
                                }
                            }
                        }
                    }
                    if (i7 < size2) {
                        if (i7 < size) {
                            sb.append(File.separatorChar);
                        }
                        if (i7 < 0) {
                            throw new IllegalArgumentException(A2.j.j("Requested element count ", i7, " is less than zero.").toString());
                        }
                        if (i7 == 0) {
                            listH = p100x3.g.B(arrayListS);
                        } else {
                            int size3 = arrayListS.size() - i7;
                            if (size3 <= 0) {
                                listH = o.f9257k;
                            } else if (size3 == 1) {
                                listH = d.h(p100x3.g.x(arrayListS));
                            } else {
                                ArrayList arrayList = new ArrayList(size3);
                                int size4 = arrayListS.size();
                                while (i7 < size4) {
                                    arrayList.add(arrayListS.get(i7));
                                    i7++;
                                }
                                listH = arrayList;
                            }
                        }
                        String str = File.separator;
                        i.d(str, "separator");
                        p100x3.g.u(listH, sb, str, "", "", "...", null);
                    }
                    string = sb.toString();
                } else {
                    string = null;
                }
                if (string == null) {
                    throw new IllegalArgumentException("this and base files have different roots: " + file2 + " and " + file + '.');
                }
                File file5 = new File(string);
                char c5 = File.separatorChar;
                if (c5 != '/') {
                    String path2 = file5.getPath();
                    i.d(path2, "getPath(...)");
                    path = path2.replace(c5, '/');
                    i.d(path, "replace(...)");
                } else {
                    path = file5.getPath();
                    i.d(path, "getPath(...)");
                }
                if (path.equals("ar_point_measure/videoMeasurePoints.json")) {
                    i4 = 0;
                } else {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        for (int i9 = fileInputStream.read(bArr); i9 >= 0; i9 = fileInputStream.read(bArr)) {
                            messageDigest.update(bArr, 0, i9);
                        }
                        i4 = 0;
                        fileInputStream.close();
                        byte[] bArrDigest = messageDigest.digest();
                        i.d(bArrDigest, "digest(...)");
                        jSONObject.put(path, new JSONObject().put("bytes", file2.length()).put("sha256", p100x3.f.v(bArrDigest, "", new j0(i6), 30)));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            i(fileInputStream, th);
                            throw th2;
                        }
                    }
                }
            }
            i5 = i4;
        }
    }

    public static void Z(Parcel parcel, int i4, Parcelable parcelable, int i5) {
        if (parcelable == null) {
            return;
        }
        int iD0 = d0(parcel, i4);
        parcelable.writeToParcel(parcel, i5);
        f0(parcel, iD0);
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, Object obj, int i4, int i5) {
        for (Object obj2 : spannableStringBuilder.getSpans(i4, i5, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i4 && spannableStringBuilder.getSpanEnd(obj2) == i5 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i4, i5, 33);
    }

    public static void a0(Parcel parcel, int i4, String str) {
        if (str == null) {
            return;
        }
        int iD0 = d0(parcel, i4);
        parcel.writeString(str);
        f0(parcel, iD0);
    }

    public static boolean b(MediaCodecInfo.CodecCapabilities codecCapabilities, I2.c cVar, MediaFormat mediaFormat) {
        boolean zIsFormatSupported = codecCapabilities.isFormatSupported(mediaFormat);
        if (!zIsFormatSupported) {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities != null) {
                Range<Integer> bitrateRange = audioCapabilities.getBitrateRange();
                i.d(bitrateRange, "getBitrateRange(...)");
                mediaFormat.setInteger("bitrate", g(bitrateRange, mediaFormat.getInteger("bitrate")));
                if (audioCapabilities.getSupportedSampleRates() != null) {
                    int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
                    i.d(supportedSampleRates, "getSupportedSampleRates(...)");
                    mediaFormat.setInteger("sample-rate", V.i.w(supportedSampleRates, mediaFormat.getInteger("sample-rate")));
                }
                mediaFormat.setInteger("channel-count", g(new Range(1, Integer.valueOf(audioCapabilities.getMaxInputChannelCount())), mediaFormat.getInteger("channel-count")));
            }
            zIsFormatSupported = codecCapabilities.isFormatSupported(mediaFormat);
        }
        if (zIsFormatSupported) {
            cVar.f612c = mediaFormat.getInteger("sample-rate");
            cVar.d = mediaFormat.getInteger("channel-count");
            if (mediaFormat.containsKey("bitrate")) {
                cVar.f611b = mediaFormat.getInteger("bitrate");
            }
        }
        return zIsFormatSupported;
    }

    public static void b0(Parcel parcel, int i4, Parcelable[] parcelableArr, int i5) {
        if (parcelableArr == null) {
            return;
        }
        int iD0 = d0(parcel, i4);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i5);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        f0(parcel, iD0);
    }

    public static Bitmap c(Bitmap bitmap, int i4) {
        if (bitmap != null) {
            switch (i4) {
                case 1:
                case 3:
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                case 8:
                    break;
                case 2:
                case 4:
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    if (i4 == 2 || i4 == 7) {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    } else {
                        if (i4 != 4 && i4 != 5) {
                            return bitmap;
                        }
                        matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                    if (bitmapCreateBitmap != bitmap) {
                        bitmap.recycle();
                    }
                    return bitmapCreateBitmap;
                default:
                    Log.e("ImageUtils", "Unknown EXIF orientation: " + i4);
                    return bitmap;
            }
        }
        return bitmap;
    }

    public static void c0(Parcel parcel, int i4, List list) {
        if (list == null) {
            return;
        }
        int iD0 = d0(parcel, i4);
        int size = list.size();
        parcel.writeInt(size);
        for (int i5 = 0; i5 < size; i5++) {
            Parcelable parcelable = (Parcelable) list.get(i5);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        f0(parcel, iD0);
    }

    public static int d0(Parcel parcel, int i4) {
        parcel.writeInt(i4 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static String e0(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            length = objArr.length;
            if (i5 >= length) {
                break;
            }
            Object obj = objArr[i5];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e5) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
                    sb.append(name);
                    sb.append("@");
                    sb.append(hexString);
                    String string2 = sb.toString();
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(string2), (Throwable) e5);
                    String name2 = e5.getClass().getName();
                    StringBuilder sb2 = new StringBuilder(name2.length() + string2.length() + 8 + 1);
                    sb2.append("<");
                    sb2.append(string2);
                    sb2.append(" threw ");
                    sb2.append(name2);
                    sb2.append(">");
                    string = sb2.toString();
                }
            }
            objArr[i5] = string;
            i5++;
        }
        StringBuilder sb3 = new StringBuilder(str.length() + (length * 16));
        int i6 = 0;
        while (true) {
            length2 = objArr.length;
            if (i4 >= length2 || (iIndexOf = str.indexOf("%s", i6)) == -1) {
                break;
            }
            sb3.append((CharSequence) str, i6, iIndexOf);
            sb3.append(objArr[i4]);
            i4++;
            i6 = iIndexOf + 2;
        }
        sb3.append((CharSequence) str, i6, str.length());
        if (i4 < length2) {
            sb3.append(" [");
            sb3.append(objArr[i4]);
            for (int i7 = i4 + 1; i7 < objArr.length; i7++) {
                sb3.append(", ");
                sb3.append(objArr[i7]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    public static void f0(Parcel parcel, int i4) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i4 - 4);
        parcel.writeInt(iDataPosition - i4);
        parcel.setDataPosition(iDataPosition);
    }

    public static int g(Range range, int i4) {
        if (((Number) range.getLower()).intValue() > i4) {
            Object lower = range.getLower();
            i.d(lower, "getLower(...)");
            return ((Number) lower).intValue();
        }
        if (((Number) range.getUpper()).intValue() >= i4) {
            return i4;
        }
        Object upper = range.getUpper();
        i.d(upper, "getUpper(...)");
        return ((Number) upper).intValue();
    }

    public static void g0(Parcel parcel, int i4, int i5) {
        parcel.writeInt(i4 | (i5 << 16));
    }

    public static int h(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new p076s.j(context).f8406a.areNotificationsEnabled() ? 0 : -1;
    }

    public static final void i(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                p093w.j.a(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [x3.o] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public static String j(File file) {
        ?? arrayList;
        if (new File(file, "preview_error.txt").exists()) {
            return "预览数据写盘失败";
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    i.d(name, "getName(...)");
                    Pattern patternCompile = Pattern.compile("odin(_\\d+)?");
                    i.d(patternCompile, "compile(...)");
                    if (patternCompile.matcher(name).matches()) {
                        arrayList.add(file2);
                    }
                }
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = o.f9257k;
        }
        if (arrayList.isEmpty()) {
            return "原始数据目录缺失";
        }
        for (File file3 : arrayList) {
            if (new File(file3, "recording_error.txt").exists()) {
                return "原始数据录制不完整";
            }
            List listQ = p100x3.f.q(new String[]{"OdinPose.bin", "OdinImage.bin", "OdinIMU.bin", "calib_online.yaml", "image/info.txt", "image/cam_in_ex.txt"});
            if (!listQ.isEmpty()) {
                Iterator it = listQ.iterator();
                while (it.hasNext()) {
                    if (new File(file3, (String) it.next()).length() <= 0) {
                        return "原始数据文件缺失或为空";
                    }
                }
            }
            File[] fileArrListFiles2 = file3.listFiles();
            if (fileArrListFiles2 == null) {
                fileArrListFiles2 = new File[0];
            }
            for (File file4 : fileArrListFiles2) {
                i.b(file4);
                if (!G3.l.Q(file4).equals("olx") || file4.length() <= 16) {
                }
            }
            return "原始数据文件缺失或为空";
        }
        List listQ2 = p100x3.f.q(new String[]{"ram", "disk", "static"});
        if (listQ2.isEmpty()) {
            return "降采样预览点云缺失";
        }
        Iterator it2 = listQ2.iterator();
        while (it2.hasNext()) {
            File file5 = new File(file, (String) it2.next());
            k kVar = k.f494k;
            G3.h hVar = new G3.h(new G3.j(file5));
            while (hVar.hasNext()) {
                File file6 = (File) hVar.next();
                if (file6.isFile() && G3.l.Q(file6).equals("iboct") && file6.length() > 0) {
                    return null;
                }
            }
        }
        return "降采样预览点云缺失";
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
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
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (dArr.length == dArr2.length) {
                    int length = dArr.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        if (n(dArr[i4], dArr2[i4])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (fArr.length == fArr2.length) {
                    int length2 = fArr.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        if (r(fArr[i5], fArr2[i5])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (objArr.length == objArr2.length) {
                    int length3 = objArr.length;
                    for (int i6 = 0; i6 < length3; i6++) {
                        if (k(objArr[i6], objArr2[i6])) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof List) && (obj2 instanceof List)) {
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list.size() == list2.size()) {
                    Iterator it = list.iterator();
                    Iterator it2 = list2.iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        if (!k(it.next(), it2.next())) {
                        }
                    }
                    return true;
                }
            } else {
                if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
                    if ((obj instanceof Double) && (obj2 instanceof Double)) {
                        return n(((Number) obj).doubleValue(), ((Number) obj2).doubleValue());
                    }
                    return ((obj instanceof Float) && (obj2 instanceof Float)) ? r(((Number) obj).floatValue(), ((Number) obj2).floatValue()) : obj.equals(obj2);
                }
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                if (map.size() == map2.size()) {
                    loop4: for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if (k(key, entry2.getKey())) {
                                if (!k(entry.getValue(), entry2.getValue())) {
                                    break loop4;
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static int l(Object obj) {
        int iL = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int iL2 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (iL < length) {
                double d5 = dArr[iL];
                int i4 = iL2 * 31;
                if (d5 == 0.0d) {
                    d5 = 0.0d;
                }
                long jDoubleToLongBits = Double.doubleToLongBits(d5);
                iL2 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                iL++;
            }
            return iL2;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (iL < length2) {
                float f3 = fArr[iL];
                int i5 = iL2 * 31;
                if (f3 == 0.0f) {
                    f3 = 0.0f;
                }
                iL2 = i5 + Float.floatToIntBits(f3);
                iL++;
            }
            return iL2;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (iL < length3) {
                iL2 = (iL2 * 31) + l(objArr[iL]);
                iL++;
            }
            return iL2;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iL2 = (iL2 * 31) + l(it.next());
            }
            return iL2;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                iL += l(entry.getValue()) ^ (l(entry.getKey()) * 31);
            }
            return iL;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Number) obj).doubleValue();
            long jDoubleToLongBits2 = Double.doubleToLongBits(dDoubleValue != 0.0d ? dDoubleValue : 0.0d);
            return (int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32));
        }
        if (!(obj instanceof Float)) {
            return obj.hashCode();
        }
        float fFloatValue = ((Number) obj).floatValue();
        return Float.floatToIntBits(fFloatValue != 0.0f ? fFloatValue : 0.0f);
    }

    public static boolean m(Method method, e eVar) {
        Class clsA = eVar.a();
        i.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return method.getReturnType().equals(clsA);
    }

    public static boolean n(double d5, double d6) {
        if ((d5 == 0.0d ? 0.0d : d5) == (d6 != 0.0d ? d6 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d5) && Double.isNaN(d6);
    }

    public static final boolean o(char c5, char c6, boolean z4) {
        if (c5 == c6) {
            return true;
        }
        if (!z4) {
            return false;
        }
        char upperCase = Character.toUpperCase(c5);
        char upperCase2 = Character.toUpperCase(c6);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static boolean p(String str, String str2) {
        char c5;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                char cCharAt2 = str2.charAt(i4);
                if (cCharAt == cCharAt2 || ((c5 = (char) ((cCharAt | ' ') - 97)) < 26 && c5 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static String q(C0143g c0143g) {
        StringBuilder sb = new StringBuilder(c0143g.size());
        for (int i4 = 0; i4 < c0143g.size(); i4++) {
            byte bA = c0143g.a(i4);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static boolean r(float f3, float f5) {
        if ((f3 == 0.0f ? 0.0f : f3) == (f5 != 0.0f ? f5 : 0.0f)) {
            return true;
        }
        return Float.isNaN(f3) && Float.isNaN(f5);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    public static I2.c s(m mVar, Context context) {
        int i4;
        int i5;
        int i6;
        Object next;
        AudioDeviceInfo audioDeviceInfo;
        i.e(mVar, "call");
        i.e(context, "context");
        Object obj = mVar.f5977b;
        i.c(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
        int iO = p100x3.r.o(p100x3.i.p(setEntrySet));
        if (iO < 16) {
            iO = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iO);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(String.valueOf(entry.getKey()), entry.getValue());
        }
        Map map = (Map) mVar.a("androidConfig");
        Object obj2 = map != null ? map.get("audioSource") : null;
        if (i.a(obj2, "defaultSource")) {
            i5 = 0;
        } else if (i.a(obj2, "mic")) {
            i5 = 1;
        } else if (i.a(obj2, "voiceUplink")) {
            i5 = 2;
        } else if (i.a(obj2, "voiceDownlink")) {
            i5 = 3;
        } else if (i.a(obj2, "voiceCall")) {
            i5 = 4;
        } else if (i.a(obj2, "camcorder")) {
            i5 = 5;
        } else if (i.a(obj2, "voiceRecognition")) {
            i5 = 6;
        } else {
            if (i.a(obj2, "voiceCommunication")) {
                i4 = 7;
            } else if (i.a(obj2, "remoteSubMix")) {
                i4 = 8;
            } else if (i.a(obj2, "unprocessed")) {
                i4 = 9;
            } else if (!i.a(obj2, "voicePerformance") || Build.VERSION.SDK_INT < 29) {
                i5 = 0;
            } else {
                i4 = 10;
            }
            i5 = i4;
        }
        Object obj3 = map != null ? map.get("audioManagerMode") : null;
        if (i.a(obj3, "modeNormal")) {
            i6 = 0;
        } else if (i.a(obj3, "modeRingtone")) {
            i6 = 1;
        } else if (i.a(obj3, "modeInCall")) {
            i6 = 2;
        } else if (i.a(obj3, "modeInCommunication")) {
            i6 = 3;
        } else if (i.a(obj3, "modeCallScreening")) {
            if (Build.VERSION.SDK_INT >= 30) {
                i6 = 4;
            } else {
                i6 = 0;
            }
        } else if (i.a(obj3, "modeCallRedirect")) {
            if (Build.VERSION.SDK_INT >= 33) {
                i6 = 5;
            } else {
                i6 = 0;
            }
        } else if (!i.a(obj3, "modeCommunicationRedirect") || Build.VERSION.SDK_INT < 33) {
            i6 = 0;
        } else {
            i6 = 6;
        }
        String str = (String) mVar.a("path");
        Object objA = mVar.a("encoder");
        if (objA == null) {
            objA = "aacLc";
        }
        String str2 = (String) objA;
        Object objA2 = mVar.a("bitRate");
        if (objA2 == null) {
            objA2 = 128000;
        }
        int iIntValue = ((Number) objA2).intValue();
        Object objA3 = mVar.a("sampleRate");
        if (objA3 == null) {
            objA3 = 44100;
        }
        int iIntValue2 = ((Number) objA3).intValue();
        Object objA4 = mVar.a("numChannels");
        if (objA4 == null) {
            objA4 = 2;
        }
        int iIntValue3 = ((Number) objA4).intValue();
        Map map2 = (Map) mVar.a(Device.TYPE);
        if (map2 == null) {
            audioDeviceInfo = null;
        } else {
            Object systemService = context.getSystemService("audio");
            i.c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(1);
            i.b(devices);
            List listQ = p100x3.f.q(devices);
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : listQ) {
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) obj4;
                if (audioDeviceInfo2.isSource() && audioDeviceInfo2.getType() != 18 && audioDeviceInfo2.getType() != 25 && audioDeviceInfo2.getType() != 28) {
                    arrayList.add(obj4);
                }
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!i.a(String.valueOf(((AudioDeviceInfo) next).getId()), map2.get("id")));
            audioDeviceInfo = (AudioDeviceInfo) next;
        }
        Object objA5 = mVar.a("autoGain");
        Boolean bool = Boolean.FALSE;
        if (objA5 == null) {
            objA5 = bool;
        }
        boolean zBooleanValue = ((Boolean) objA5).booleanValue();
        Object objA6 = mVar.a("echoCancel");
        if (objA6 == null) {
            objA6 = bool;
        }
        boolean zBooleanValue2 = ((Boolean) objA6).booleanValue();
        Object objA7 = mVar.a("noiseSuppress");
        if (objA7 == null) {
            objA7 = bool;
        }
        boolean zBooleanValue3 = ((Boolean) objA7).booleanValue();
        Boolean bool2 = (Boolean) (map != null ? map.get("useLegacy") : null);
        if (bool2 == null) {
            bool2 = bool;
        }
        boolean zBooleanValue4 = bool2.booleanValue();
        Boolean bool3 = (Boolean) (map != null ? map.get("muteAudio") : null);
        if (bool3 == null) {
            bool3 = bool;
        }
        boolean zBooleanValue5 = bool3.booleanValue();
        Boolean bool4 = (Boolean) (map != null ? map.get("manageBluetooth") : null);
        Boolean bool5 = Boolean.TRUE;
        if (bool4 == null) {
            bool4 = bool5;
        }
        boolean zBooleanValue6 = bool4.booleanValue();
        Boolean bool6 = (Boolean) (map != null ? map.get("speakerphone") : null);
        if (bool6 != null) {
            bool = bool6;
        }
        boolean zBooleanValue7 = bool.booleanValue();
        Object objA8 = mVar.a("audioInterruption");
        I2.b bVar = I2.b.f607k;
        if (objA8 == null) {
            objA8 = 1;
        }
        return new I2.c(str, str2, iIntValue, iIntValue2, iIntValue3, audioDeviceInfo, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, i5, zBooleanValue7, i6, ((Number) objA8).intValue(), (Integer) mVar.a("streamBufferSize"), linkedHashMap);
    }

    public static C0015p t(Display display, int i4) {
        RoundedCorner roundedCorner;
        int i5;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i4)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i5 = 1;
            if (position != 1) {
                i5 = 2;
                if (position != 2) {
                    i5 = 3;
                    if (position != 3) {
                        throw new IllegalArgumentException(A2.j.i(position, "Invalid position: "));
                    }
                }
            }
        } else {
            i5 = 0;
        }
        return new C0015p(i5, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static C.b u(p042k.B b5) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            return new C.b(AbstractC0004e.k(b5));
        }
        TextPaint textPaint = new TextPaint(b5.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = b5.getBreakStrategy();
        int hyphenationFrequency = b5.getHyphenationFrequency();
        if (b5.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i4 < 28 || (b5.getInputType() & 15) != 3) {
            boolean z4 = b5.getLayoutDirection() == 1;
            switch (b5.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z4) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(AbstractC0004e.a(DecimalFormatSymbols.getInstance(b5.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new C.b(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static boolean v(char c5) {
        return c5 >= 'A' && c5 <= 'Z';
    }

    public static boolean w(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (d == null) {
            d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        d.booleanValue();
        if (f7264e == null) {
            f7264e = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (!f7264e.booleanValue()) {
            return false;
        }
        int i4 = Build.VERSION.SDK_INT;
        return i4 < 26 || i4 >= 30;
    }

    public static C1.i x(Context context) {
        String string;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            String str = X2.f.f2938a.f2936b;
            String str2 = X2.f.f2939b.f2936b;
            String string2 = null;
            if (bundle == null) {
                string = null;
            } else {
                string = bundle.getString(str, null);
                if (string == null) {
                    string = bundle.getString(str2);
                }
            }
            Bundle bundle2 = applicationInfo.metaData;
            String str3 = X2.f.f2942f.f2936b;
            if (bundle2 != null) {
                bundle2.getString(str3, null);
            }
            Bundle bundle3 = applicationInfo.metaData;
            String str4 = X2.f.g.f2936b;
            if (bundle3 != null) {
                bundle3.getString(str4, null);
            }
            Bundle bundle4 = applicationInfo.metaData;
            String str5 = X2.f.f2940c.f2936b;
            String str6 = X2.f.d.f2936b;
            if (bundle4 != null && (string2 = bundle4.getString(str5, null)) == null) {
                string2 = bundle4.getString(str6);
            }
            return new C1.i(string, string2, applicationInfo.nativeLibraryDir);
        } catch (PackageManager.NameNotFoundException e5) {
            throw new RuntimeException(e5);
        }
    }

    public abstract boolean d(p066q.h hVar, p066q.d dVar, p066q.d dVar2);

    public abstract boolean e(p066q.h hVar, Object obj, Object obj2);

    public abstract boolean f(p066q.h hVar, p066q.g gVar, p066q.g gVar2);

    public abstract void y(p066q.g gVar, p066q.g gVar2);

    public abstract void z(p066q.g gVar, Thread thread);
}
