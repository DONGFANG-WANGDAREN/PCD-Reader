package p004a3;

import M2.f;
import T2.d;
import U.A;
import U.AbstractC0081f;
import X.AbstractC0126a;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import d4.a;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import h3.v;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.ViewOnSystemUiVisibilityChangeListenerC0218e;
import io.flutter.plugin.platform.r;
import io.flutter.view.C0221c;
import io.sentry.SentryLockReason;
import io.sentry.protocol.Device;
import io.sentry.protocol.Message;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.vendor.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p006b0.f0;
import p011c0.k;
import p015d0.I;
import p017d2.j;
import p020e0.i;
import p027g0.e;
import p030g3.g;
import p030g3.h;
import p052m2.c;

/* JADX INFO: loaded from: classes.dex */
public class b implements i, p017d2.i, h3.b, n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f3376l;

    public /* synthetic */ b(int i4) {
        this.f3375k = i4;
    }

    public static p027g0.b f(a aVar) {
        new d(23);
        aVar.getClass();
        new HashMap();
        throw null;
    }

    private final void q(m mVar, o oVar) {
        j jVar = (j) this.f3376l;
        if (((p030g3.j) jVar.f4966m) == null) {
            return;
        }
        String str = mVar.f5976a;
        Object obj = mVar.f5977b;
        str.getClass();
        boolean z4 = false;
        switch (str) {
            case "create":
                Map map = (Map) obj;
                boolean z5 = map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue();
                ByteBuffer byteBufferWrap = map.containsKey(Message.JsonKeys.PARAMS) ? ByteBuffer.wrap((byte[]) map.get(Message.JsonKeys.PARAMS)) : null;
                try {
                    if (((p030g3.j) jVar.f4966m).Z()) {
                        ((p030g3.j) jVar.f4966m).w(new g(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), 0, byteBufferWrap));
                        ((f) oVar).c(null);
                        return;
                    }
                    if (z5) {
                        ((p030g3.j) jVar.f4966m).Y(new g(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), 3, byteBufferWrap));
                        ((f) oVar).c(null);
                        return;
                    }
                    if (map.containsKey("hybridFallback") && ((Boolean) map.get("hybridFallback")).booleanValue()) {
                        z4 = true;
                    }
                    long jK = ((p030g3.j) jVar.f4966m).k(new g(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), map.containsKey(RRWebVideoEvent.JsonKeys.TOP) ? ((Double) map.get(RRWebVideoEvent.JsonKeys.TOP)).doubleValue() : 0.0d, map.containsKey(RRWebVideoEvent.JsonKeys.LEFT) ? ((Double) map.get(RRWebVideoEvent.JsonKeys.LEFT)).doubleValue() : 0.0d, ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue(), ((Integer) map.get("direction")).intValue(), z4 ? 2 : 1, byteBufferWrap));
                    if (jK != -2) {
                        ((f) oVar).c(Long.valueOf(jK));
                        return;
                    } else {
                        if (!z4) {
                            throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                        }
                        ((f) oVar).c(null);
                        return;
                    }
                } catch (IllegalStateException e5) {
                    ((f) oVar).b("error", Log.getStackTraceString(e5), null);
                    return;
                }
            case "offset":
                Map map2 = (Map) obj;
                try {
                    ((p030g3.j) jVar.f4966m).z(((Double) map2.get(RRWebVideoEvent.JsonKeys.TOP)).doubleValue(), ((Double) map2.get(RRWebVideoEvent.JsonKeys.LEFT)).doubleValue(), ((Integer) map2.get("id")).intValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e6) {
                    ((f) oVar).b("error", Log.getStackTraceString(e6), null);
                    return;
                }
            case "resize":
                Map map3 = (Map) obj;
                try {
                    ((p030g3.j) jVar.f4966m).L(new p030g3.i(((Double) map3.get("width")).doubleValue(), ((Double) map3.get("height")).doubleValue(), ((Integer) map3.get("id")).intValue()), new J1.f((f) oVar, 5));
                    return;
                } catch (IllegalStateException e7) {
                    ((f) oVar).b("error", Log.getStackTraceString(e7), null);
                    return;
                }
            case "clearFocus":
                try {
                    ((p030g3.j) jVar.f4966m).D(((Integer) obj).intValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e8) {
                    ((f) oVar).b("error", Log.getStackTraceString(e8), null);
                    return;
                }
            case "synchronizeToNativeViewHierarchy":
                try {
                    ((p030g3.j) jVar.f4966m).m(((Boolean) obj).booleanValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e9) {
                    ((f) oVar).b("error", Log.getStackTraceString(e9), null);
                    return;
                }
            case "touch":
                List list = (List) obj;
                try {
                    ((p030g3.j) jVar.f4966m).t(new h(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e10) {
                    ((f) oVar).b("error", Log.getStackTraceString(e10), null);
                    return;
                }
            case "setDirection":
                Map map4 = (Map) obj;
                try {
                    ((p030g3.j) jVar.f4966m).o(((Integer) map4.get("id")).intValue(), ((Integer) map4.get("direction")).intValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e11) {
                    ((f) oVar).b("error", Log.getStackTraceString(e11), null);
                    return;
                }
            case "dispose":
                try {
                    ((p030g3.j) jVar.f4966m).T(((Integer) ((Map) obj).get("id")).intValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e12) {
                    ((f) oVar).b("error", Log.getStackTraceString(e12), null);
                    return;
                }
            default:
                ((f) oVar).a();
                return;
        }
    }

    private final void r(m mVar, o oVar) {
        j jVar = (j) this.f3376l;
        if (((io.flutter.plugin.platform.o) jVar.f4966m) == null) {
            return;
        }
        String str = mVar.f5976a;
        Object obj = mVar.f5977b;
        str.getClass();
        switch (str) {
            case "create":
                Map map = (Map) obj;
                ByteBuffer byteBufferWrap = map.containsKey(Message.JsonKeys.PARAMS) ? ByteBuffer.wrap((byte[]) map.get(Message.JsonKeys.PARAMS)) : null;
                try {
                    int iIntValue = ((Integer) map.get("id")).intValue();
                    String str2 = (String) map.get("viewType");
                    int iIntValue2 = ((Integer) map.get("direction")).intValue();
                    r rVar = (r) ((io.flutter.plugin.platform.o) jVar.f4966m).f6350l;
                    io.flutter.plugin.platform.h hVar = (io.flutter.plugin.platform.h) ((HashMap) rVar.f6356k.f6350l).get(str2);
                    if (hVar == null) {
                        throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str2);
                    }
                    io.flutter.plugin.platform.g gVarA = hVar.a(rVar.f6358m, iIntValue, byteBufferWrap != null ? hVar.f6333a.b(byteBufferWrap) : null);
                    View view = gVarA.getView();
                    if (view == null) {
                        throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
                    }
                    view.setLayoutDirection(iIntValue2);
                    rVar.f6363s.put(iIntValue, gVarA);
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e5) {
                    ((f) oVar).b("error", Log.getStackTraceString(e5), null);
                    return;
                }
            case "clearFocus":
                try {
                    ((io.flutter.plugin.platform.o) jVar.f4966m).D(((Integer) obj).intValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e6) {
                    ((f) oVar).b("error", Log.getStackTraceString(e6), null);
                    return;
                }
            case "touch":
                List list = (List) obj;
                try {
                    ((io.flutter.plugin.platform.o) jVar.f4966m).t(new h(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e7) {
                    ((f) oVar).b("error", Log.getStackTraceString(e7), null);
                    return;
                }
            case "setDirection":
                Map map2 = (Map) obj;
                try {
                    ((io.flutter.plugin.platform.o) jVar.f4966m).o(((Integer) map2.get("id")).intValue(), ((Integer) map2.get("direction")).intValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e8) {
                    ((f) oVar).b("error", Log.getStackTraceString(e8), null);
                    return;
                }
            case "isSurfaceControlEnabled":
                FlutterJNI flutterJNI = ((r) ((io.flutter.plugin.platform.o) jVar.f4966m).f6350l).f6359o;
                ((f) oVar).c(Boolean.valueOf(flutterJNI != null ? flutterJNI.IsSurfaceControlEnabled() : false));
                return;
            case "dispose":
                try {
                    ((io.flutter.plugin.platform.o) jVar.f4966m).T(((Integer) ((Map) obj).get("id")).intValue());
                    ((f) oVar).c(null);
                    return;
                } catch (IllegalStateException e9) {
                    ((f) oVar).b("error", Log.getStackTraceString(e9), null);
                    return;
                }
            default:
                ((f) oVar).a();
                return;
        }
    }

    private final void t(m mVar, o oVar) {
        b bVar = (b) this.f3376l;
        if (((j) bVar.f3376l) == null) {
            return;
        }
        String str = mVar.f5976a;
        str.getClass();
        boolean z4 = true;
        switch (str) {
            case "Scribe.isFeatureAvailable":
                try {
                    j jVar = (j) bVar.f3376l;
                    if (Build.VERSION.SDK_INT >= 34) {
                        if (((InputMethodManager) jVar.f4965l).isStylusHandwritingAvailable()) {
                        }
                        ((f) oVar).c(Boolean.valueOf(z4));
                        break;
                    } else {
                        jVar.getClass();
                    }
                    z4 = false;
                    ((f) oVar).c(Boolean.valueOf(z4));
                    break;
                } catch (IllegalStateException e5) {
                    ((f) oVar).b("error", e5.getMessage(), null);
                    return;
                }
                break;
            case "Scribe.startStylusHandwriting":
                if (Build.VERSION.SDK_INT >= 33) {
                    try {
                        j jVar2 = (j) bVar.f3376l;
                        ((InputMethodManager) jVar2.f4965l).startStylusHandwriting((View) jVar2.f4966m);
                        ((f) oVar).c(null);
                    } catch (IllegalStateException e6) {
                        ((f) oVar).b("error", e6.getMessage(), null);
                        return;
                    }
                    break;
                } else {
                    ((f) oVar).b("error", "Requires API level 33 or higher.", null);
                    break;
                }
                break;
            case "Scribe.isStylusHandwritingAvailable":
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        ((f) oVar).c(Boolean.valueOf(((InputMethodManager) ((j) bVar.f3376l).f4965l).isStylusHandwritingAvailable()));
                    } catch (IllegalStateException e7) {
                        ((f) oVar).b("error", e7.getMessage(), null);
                        return;
                    }
                    break;
                } else {
                    ((f) oVar).b("error", "Requires API level 34 or higher.", null);
                    break;
                }
                break;
            default:
                ((f) oVar).a();
                break;
        }
    }

    private final void u(m mVar, o oVar) {
        b bVar = (b) this.f3376l;
        if (((k) bVar.f3376l) == null) {
            return;
        }
        String str = mVar.f5976a;
        str.getClass();
        int i4 = 2;
        switch (str) {
            case "SensitiveContent.getContentSensitivity":
                try {
                    int iD = ((k) bVar.f3376l).d();
                    if (iD == 0) {
                        i4 = 0;
                    } else if (iD == 1) {
                        i4 = 1;
                    } else if (iD != 2) {
                        i4 = 3;
                    }
                    ((f) oVar).c(Integer.valueOf(i4));
                    return;
                } catch (IllegalArgumentException | IllegalStateException e5) {
                    ((f) oVar).b("error", e5.getMessage(), null);
                    return;
                }
            case "SensitiveContent.setContentSensitivity":
                int iIntValue = ((Integer) mVar.f5977b).intValue();
                try {
                    k kVar = (k) bVar.f3376l;
                    if (iIntValue == 0) {
                        i4 = 0;
                    } else if (iIntValue == 1) {
                        i4 = 1;
                    } else if (iIntValue != 2) {
                        throw new IllegalArgumentException(A2.j.j("contentSensitivityIndex ", iIntValue, " not known to the SensitiveContentChannel."));
                    }
                    kVar.k(i4);
                    return;
                } catch (IllegalArgumentException | IllegalStateException e6) {
                    ((f) oVar).b("error", e6.getMessage(), null);
                    return;
                }
            case "SensitiveContent.isSupported":
                ((k) bVar.f3376l).getClass();
                ((f) oVar).c(Boolean.valueOf(Build.VERSION.SDK_INT >= 35));
                return;
            default:
                ((f) oVar).a();
                return;
        }
    }

    @Override // p020e0.i
    public long A(long j4, long j5) {
        return 1L;
    }

    @Override // p020e0.i
    public long a(long j4) {
        return 0L;
    }

    @Override // p017d2.i
    public void accept(Object obj, Object obj2) {
        p084t2.d dVar = (p084t2.d) obj2;
        p029g2.a aVar = (p029g2.a) ((p029g2.d) obj).p();
        p021e2.j jVar = (p021e2.j) this.f3376l;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(aVar.d);
        int i4 = c.f7332a;
        if (jVar == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            jVar.writeToParcel(parcelObtain, 0);
        }
        try {
            aVar.f7330c.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            dVar.a(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // p020e0.i
    public long b(long j4, long j5) {
        return 0L;
    }

    @Override // h3.b
    public void c(Object obj, j jVar) {
        C1.i iVar = (C1.i) this.f3376l;
        if (((C0221c) iVar.n) == null) {
            jVar.V(null);
            return;
        }
        HashMap map = (HashMap) obj;
        String str = (String) map.get("type");
        HashMap map2 = (HashMap) map.get("data");
        str.getClass();
        switch (str) {
            case "tooltip":
                String str2 = (String) map2.get("message");
                if (str2 != null) {
                    io.flutter.view.o oVar = (io.flutter.view.o) ((C0221c) iVar.n).f6420a;
                    if (Build.VERSION.SDK_INT < 28) {
                        AccessibilityEvent accessibilityEventE = oVar.e(0, 32);
                        accessibilityEventE.getText().add(str2);
                        oVar.i(accessibilityEventE);
                    }
                    break;
                }
                break;
            case "announce":
                String str3 = (String) map2.get("message");
                if (str3 != null) {
                    C0221c c0221c = (C0221c) iVar.n;
                    if (Build.VERSION.SDK_INT >= 36) {
                        c0221c.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((io.flutter.view.o) c0221c.f6420a).f6509a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) map.get("nodeId");
                if (num != null) {
                    C0221c c0221c2 = (C0221c) iVar.n;
                    ((io.flutter.view.o) c0221c2.f6420a).h(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) map.get("nodeId");
                if (num2 != null) {
                    C0221c c0221c3 = (C0221c) iVar.n;
                    ((io.flutter.view.o) c0221c3.f6420a).h(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) map.get("nodeId");
                if (num3 != null) {
                    C0221c c0221c4 = (C0221c) iVar.n;
                    ((io.flutter.view.o) c0221c4.f6420a).h(num3.intValue(), 2);
                    break;
                }
                break;
        }
        jVar.V(null);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [a3.a] */
    public Bitmap g(ByteBuffer byteBuffer, e eVar) {
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new ImageDecoder.OnHeaderDecodedListener() { // from class: a3.a
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    b bVar = this.f3374a;
                    ColorSpace.Named unused = ColorSpace.Named.SRGB;
                    imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                    imageDecoder.setAllocator(1);
                    X2.k kVar = (X2.k) bVar.f3376l;
                    if (kVar != null) {
                        Size size = imageInfo.getSize();
                        FlutterJNI.nativeImageHeaderCallback(kVar.f2960k, size.getWidth(), size.getHeight());
                    }
                }
            });
        } catch (IOException e5) {
            Log.e("FlutterImageDecoderImplDefault", "Failed to decode image", e5);
            return null;
        }
    }

    public p027g0.i h(A a4) {
        a4.f2026b.getClass();
        a4.f2026b.getClass();
        return p027g0.i.f5379a;
    }

    public p001a0.a i() {
        return null;
    }

    @Override // p020e0.i
    public long j(long j4, long j5) {
        return 0L;
    }

    public p027g0.c k() {
        return (p027g0.c) this.f3376l;
    }

    public UUID l() {
        return AbstractC0081f.f2183a;
    }

    @Override // p020e0.i
    public long m(long j4, long j5) {
        return -9223372036854775807L;
    }

    @Override // p020e0.i
    public p024f0.j n(long j4) {
        return (p024f0.j) this.f3376l;
    }

    public int o() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // h3.n
    public void onMethodCall(m mVar, o oVar) {
        p030g3.d dVarA;
        ClipDescription primaryClipDescription;
        byte b5 = 2;
        boolean zHasMimeType = false;
        switch (this.f3375k) {
            case 14:
                ((L1.g) this.f3376l).getClass();
                return;
            case SentryLockReason.ANY /* 15 */:
            case 18:
            case 25:
            default:
                b bVar = (b) this.f3376l;
                if (((io.flutter.plugin.editing.g) bVar.f3376l) == null) {
                    return;
                }
                String str = mVar.f5976a;
                Object obj = mVar.f5977b;
                str.getClass();
                if (!str.equals("SpellCheck.initiateSpellCheck")) {
                    ((f) oVar).a();
                    return;
                }
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    ((io.flutter.plugin.editing.g) bVar.f3376l).a((String) arrayList.get(0), (String) arrayList.get(1), (f) oVar);
                    return;
                } catch (IllegalStateException e5) {
                    ((f) oVar).b("error", e5.getMessage(), null);
                    return;
                }
            case 16:
                j jVar = (j) this.f3376l;
                if (((p030g3.n) jVar.f4966m) == null) {
                    return;
                }
                String str2 = mVar.f5976a;
                str2.getClass();
                if (!str2.equals("Localization.getStringResource")) {
                    ((f) oVar).a();
                    return;
                }
                JSONObject jSONObject = (JSONObject) mVar.f5977b;
                try {
                    ((f) oVar).c(((p030g3.n) jVar.f4966m).w(jSONObject.getString("key"), jSONObject.has(Device.JsonKeys.LOCALE) ? jSONObject.getString(Device.JsonKeys.LOCALE) : null));
                    return;
                } catch (JSONException e6) {
                    ((f) oVar).b("error", e6.getMessage(), null);
                    return;
                }
            case 17:
                b bVar2 = (b) this.f3376l;
                if (((p030g3.n) bVar2.f3376l) == null) {
                    return;
                }
                String str3 = mVar.f5976a;
                try {
                    if (str3.hashCode() == -1307105544 && str3.equals("activateSystemCursor")) {
                        try {
                            ((p030g3.n) bVar2.f3376l).n((String) ((HashMap) mVar.f5977b).get("kind"));
                            ((f) oVar).c(Boolean.TRUE);
                        } catch (Exception e7) {
                            ((f) oVar).b("error", "Error when setting cursors: " + e7.getMessage(), null);
                        }
                    }
                    return;
                } catch (Exception e8) {
                    ((f) oVar).b("error", "Unhandled error: " + e8.getMessage(), null);
                    return;
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                j jVar2 = (j) this.f3376l;
                if (((io.flutter.plugin.platform.o) jVar2.f4966m) == null) {
                    return;
                }
                String str4 = mVar.f5976a;
                Object obj2 = mVar.f5977b;
                try {
                    switch (str4.hashCode()) {
                        case -1501580720:
                            if (!str4.equals("SystemNavigator.setFrameworkHandlesBack")) {
                                b5 = -1;
                            } else {
                                b5 = 9;
                            }
                            break;
                        case -931781241:
                            if (!str4.equals("Share.invoke")) {
                                b5 = -1;
                            } else {
                                b5 = 14;
                            }
                            break;
                        case -766342101:
                            if (!str4.equals("SystemNavigator.pop")) {
                                b5 = -1;
                            } else {
                                b5 = 10;
                            }
                            break;
                        case -720677196:
                            if (!str4.equals("Clipboard.setData")) {
                                b5 = -1;
                            } else {
                                b5 = 12;
                            }
                            break;
                        case -577225884:
                            if (!str4.equals("SystemChrome.setSystemUIChangeListener")) {
                                b5 = -1;
                            } else {
                                b5 = 6;
                            }
                            break;
                        case -548468504:
                            if (!str4.equals("SystemChrome.setApplicationSwitcherDescription")) {
                                b5 = -1;
                            } else {
                                b5 = 3;
                            }
                            break;
                        case -247230243:
                            if (!str4.equals("HapticFeedback.vibrate")) {
                                b5 = -1;
                            } else {
                                b5 = 1;
                            }
                            break;
                        case -215273374:
                            if (!str4.equals("SystemSound.play")) {
                                b5 = -1;
                            } else {
                                b5 = 0;
                            }
                            break;
                        case 241845679:
                            if (!str4.equals("SystemChrome.restoreSystemUIOverlays")) {
                                b5 = -1;
                            } else {
                                b5 = 7;
                            }
                            break;
                        case 875995648:
                            if (!str4.equals("Clipboard.hasStrings")) {
                                b5 = -1;
                            } else {
                                b5 = 13;
                            }
                            break;
                        case 1128339786:
                            if (!str4.equals("SystemChrome.setEnabledSystemUIMode")) {
                                b5 = -1;
                            } else {
                                b5 = 5;
                            }
                            break;
                        case 1390477857:
                            if (!str4.equals("SystemChrome.setSystemUIOverlayStyle")) {
                                b5 = -1;
                            } else {
                                b5 = 8;
                            }
                            break;
                        case 1514180520:
                            if (!str4.equals("Clipboard.getData")) {
                                b5 = -1;
                            } else {
                                b5 = 11;
                            }
                            break;
                        case 1674312266:
                            if (!str4.equals("SystemChrome.setEnabledSystemUIOverlays")) {
                                b5 = -1;
                            } else {
                                b5 = 4;
                            }
                            break;
                        case 2119655719:
                            if (!str4.equals("SystemChrome.setPreferredOrientations")) {
                                b5 = -1;
                            }
                            break;
                        default:
                            b5 = -1;
                            break;
                    }
                    switch (b5) {
                        case 0:
                            try {
                                int iC = A2.j.c((String) obj2);
                                io.flutter.plugin.platform.f fVar = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l;
                                if (iC == 1) {
                                    ((Activity) fVar.f6330m).getWindow().getDecorView().playSoundEffect(0);
                                }
                                ((f) oVar).c(null);
                                return;
                            } catch (NoSuchFieldException e9) {
                                ((f) oVar).b("error", e9.getMessage(), null);
                                return;
                            }
                        case 1:
                            try {
                                ((io.flutter.plugin.platform.o) jVar2.f4966m).f(A2.j.b((String) obj2));
                                ((f) oVar).c(null);
                                return;
                            } catch (NoSuchFieldException e10) {
                                ((f) oVar).b("error", e10.getMessage(), null);
                                return;
                            }
                        case 2:
                            try {
                                ((Activity) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).f6330m).setRequestedOrientation(j.b0(jVar2, (JSONArray) obj2));
                                ((f) oVar).c(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e11) {
                                ((f) oVar).b("error", e11.getMessage(), null);
                                return;
                            }
                        case 3:
                            try {
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                int i4 = jSONObject2.getInt("primaryColor");
                                if (i4 != 0) {
                                    i4 |= -16777216;
                                }
                                String string = jSONObject2.getString("label");
                                Activity activity = (Activity) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).f6330m;
                                if (Build.VERSION.SDK_INT < 28) {
                                    activity.setTaskDescription(new ActivityManager.TaskDescription(string, (Bitmap) null, i4));
                                } else {
                                    activity.setTaskDescription(P2.a.a(i4, string));
                                }
                                ((f) oVar).c(null);
                                return;
                            } catch (JSONException e12) {
                                ((f) oVar).b("error", e12.getMessage(), null);
                                return;
                            }
                        case 4:
                            try {
                                ((io.flutter.plugin.platform.o) jVar2.f4966m).d(j.c0(jVar2, (JSONArray) obj2));
                                ((f) oVar).c(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e13) {
                                ((f) oVar).b("error", e13.getMessage(), null);
                                return;
                            }
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                ((io.flutter.plugin.platform.o) jVar2.f4966m).e(j.d0(jVar2, (String) obj2));
                                ((f) oVar).c(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e14) {
                                ((f) oVar).b("error", e14.getMessage(), null);
                                return;
                            }
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            io.flutter.plugin.platform.f fVar2 = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l;
                            View decorView = ((Activity) fVar2.f6330m).getWindow().getDecorView();
                            decorView.setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC0218e(fVar2, decorView));
                            ((f) oVar).c(null);
                            return;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).h();
                            ((f) oVar).c(null);
                            return;
                        case 8:
                            try {
                                ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).e(j.e0(jVar2, (JSONObject) obj2));
                                ((f) oVar).c(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e15) {
                                ((f) oVar).b("error", e15.getMessage(), null);
                                return;
                            }
                        case 9:
                            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                            W2.f fVar3 = (W2.f) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).f6331o;
                            if (fVar3 != null) {
                                ((W2.d) fVar3).h(zBooleanValue);
                            }
                            ((f) oVar).c(null);
                            return;
                        case 10:
                            Activity activity2 = (Activity) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).f6330m;
                            if (activity2 instanceof p010c.d) {
                                ((p010c.a) ((p010c.d) activity2)).getClass();
                                throw null;
                            }
                            activity2.finish();
                            ((f) oVar).c(null);
                            return;
                        case 11:
                            String str5 = (String) obj2;
                            if (str5 != null) {
                                try {
                                    dVarA = p030g3.d.a(str5);
                                } catch (NoSuchFieldException unused) {
                                    ((f) oVar).b("error", "No such clipboard content format: ".concat(str5), null);
                                    dVarA = null;
                                }
                                break;
                            } else {
                                dVarA = null;
                            }
                            CharSequence charSequenceB = ((io.flutter.plugin.platform.o) jVar2.f4966m).b(dVarA);
                            if (charSequenceB == null) {
                                ((f) oVar).c(null);
                                return;
                            }
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("text", charSequenceB);
                            ((f) oVar).c(jSONObject3);
                            return;
                        case 12:
                            ((ClipboardManager) ((Activity) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).f6330m).getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", ((JSONObject) obj2).getString("text")));
                            ((f) oVar).c(null);
                            return;
                        case 13:
                            ClipboardManager clipboardManager = (ClipboardManager) ((Activity) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l).f6330m).getSystemService("clipboard");
                            if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            }
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("value", zHasMimeType);
                            ((f) oVar).c(jSONObject4);
                            return;
                        case 14:
                            io.flutter.plugin.platform.f fVar4 = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.o) jVar2.f4966m).f6350l;
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", (String) obj2);
                            ((Activity) fVar4.f6330m).startActivity(Intent.createChooser(intent, null));
                            ((f) oVar).c(null);
                            return;
                        default:
                            ((f) oVar).a();
                            return;
                    }
                } catch (JSONException e16) {
                    ((f) oVar).b("error", "JSON error: " + e16.getMessage(), null);
                    return;
                }
                ((f) oVar).b("error", "JSON error: " + e16.getMessage(), null);
                return;
            case 20:
                q(mVar, oVar);
                return;
            case 21:
                r(mVar, oVar);
                return;
            case 22:
                j jVar3 = (j) this.f3376l;
                if (((p045k3.a) jVar3.f4966m) == null) {
                    return;
                }
                String str6 = mVar.f5976a;
                Object obj3 = mVar.f5977b;
                str6.getClass();
                if (str6.equals("ProcessText.processTextAction")) {
                    try {
                        ArrayList arrayList2 = (ArrayList) obj3;
                        ((p045k3.a) jVar3.f4966m).b((String) arrayList2.get(0), (String) arrayList2.get(1), ((Boolean) arrayList2.get(2)).booleanValue(), (f) oVar);
                        return;
                    } catch (IllegalStateException e17) {
                        ((f) oVar).b("error", e17.getMessage(), null);
                        return;
                    }
                }
                if (!str6.equals("ProcessText.queryTextActions")) {
                    ((f) oVar).a();
                    return;
                }
                try {
                    ((f) oVar).c(((p045k3.a) jVar3.f4966m).c());
                    return;
                } catch (IllegalStateException e18) {
                    ((f) oVar).b("error", e18.getMessage(), null);
                    return;
                }
            case 23:
                p030g3.k kVar = (p030g3.k) this.f3376l;
                String str7 = mVar.f5976a;
                Object obj4 = mVar.f5977b;
                str7.getClass();
                if (!str7.equals("get")) {
                    if (!str7.equals("put")) {
                        ((f) oVar).a();
                        return;
                    } else {
                        kVar.f5697b = (byte[]) obj4;
                        ((f) oVar).c(null);
                        return;
                    }
                }
                kVar.f5700f = true;
                if (kVar.f5699e || !kVar.f5696a) {
                    ((f) oVar).c(p030g3.k.a(kVar.f5697b));
                    return;
                } else {
                    kVar.d = (f) oVar;
                    return;
                }
            case 24:
                t(mVar, oVar);
                return;
            case 26:
                u(mVar, oVar);
                return;
        }
    }

    public void p(Exception exc) {
        AbstractC0126a.f("MediaCodecAudioRenderer", "Audio sink error", exc);
        p015d0.o oVar = ((I) this.f3376l).f4773S0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new p015d0.n(oVar, exc, 8));
        }
    }

    @Override // p020e0.i
    public boolean s() {
        return true;
    }

    @Override // p020e0.i
    public long v() {
        return 0L;
    }

    public boolean x(String str) {
        return false;
    }

    @Override // p020e0.i
    public long z(long j4) {
        return 1L;
    }

    public /* synthetic */ b(int i4, Object obj) {
        this.f3375k = i4;
        this.f3376l = obj;
    }

    public b(f0 f0Var, p017d2.g gVar) {
        this.f3375k = 8;
        this.f3376l = f0Var;
    }

    public b(Y2.b bVar, int i4) {
        this.f3375k = i4;
        switch (i4) {
            case 25:
                new p(bVar, "flutter/scribe", h3.k.f5975a).b(new b(24, this));
                break;
            case 26:
            case 28:
            default:
                new p(bVar, "flutter/mousecursor", v.f5984b).b(new b(17, this));
                break;
            case 27:
                new p(bVar, "flutter/sensitivecontent", v.f5984b).b(new b(26, this));
                break;
            case 29:
                new p(bVar, "flutter/spellcheck", v.f5984b).b(new b(28, this));
                break;
        }
    }

    public b() {
        this.f3375k = 10;
        this.f3376l = new Object();
    }

    public b(h3.f fVar) {
        this.f3375k = 15;
        new p(fVar, "flutter/keyboard", v.f5984b).b(new j(this));
    }

    public void d(e eVar) {
    }

    public void w(e eVar) {
    }

    @Override // p020e0.i
    public long e(long j4, long j5) {
        return j5;
    }
}
