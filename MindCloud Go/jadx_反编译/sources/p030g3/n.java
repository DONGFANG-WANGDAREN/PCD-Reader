package p030g3;

import E.C;
import E.C0013n;
import E.H;
import E.h0;
import K.C0042s;
import U.U;
import X3.d;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MenuItem;
import android.view.PointerIcon;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import h3.h;
import h3.m;
import io.flutter.plugin.editing.k;
import io.sentry.MeasurementUnit;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p017d2.i;
import p038j.e;
import p038j.f;
import p038j.j;
import p038j.o;
import p038j.t;
import p041j3.a;
import p042k.AbstractC0253m;
import p042k.C0245i;
import p042k.InterfaceC0242g0;
import p042k.InterfaceC0278z;
import p043k0.l;
import p047l1.c;
import p060o2.b;
import p060o2.w;
import p067q0.g;
import p072r0.d0;
import p072r0.e0;
import p072r0.k0;
import p075r3.x;
import p091v2.C0381v;
import p091v2.F;
import p091v2.G;
import p091v2.I;
import p091v2.r;
import v0.p;

/* JADX INFO: loaded from: classes.dex */
public class n implements h3.n, d0, InterfaceC0242g0, o, InterfaceC0278z, l, c, i, d, p, h, p082t0.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5706k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f5707l;

    public /* synthetic */ n(int i4, Object obj) {
        this.f5706k = i4;
        this.f5707l = obj;
    }

    public static int v(int i4, int i5) {
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            i6++;
            if (i6 == i5) {
                i7++;
                i6 = 0;
            } else if (i6 > i5) {
                i7++;
                i6 = 1;
            }
        }
        return i6 + 1 > i5 ? i7 + 1 : i7;
    }

    public static boolean x(int i4) {
        return (48 <= i4 && i4 <= 57) || i4 == 35 || i4 == 42;
    }

    public void A(boolean z4) {
        ((WebSettingsBoundaryInterface) this.f5707l).setPaymentRequestEnabled(z4);
    }

    @Override // p038j.o
    public void a(p038j.i iVar, boolean z4) {
        if (iVar instanceof t) {
            ((t) iVar).f6860w.j().c(false);
        }
        o oVar = ((C0245i) this.f5707l).f7064o;
        if (oVar != null) {
            oVar.a(iVar, z4);
        }
    }

    @Override // p017d2.i
    public void accept(Object obj, Object obj2) {
        p069q2.c cVar = (p069q2.c) this.f5707l;
        w wVar = (w) ((p060o2.h) obj).p();
        p060o2.d dVar = new p060o2.d(0, (p084t2.d) obj2);
        Parcel parcelA = wVar.a();
        b.b(parcelA, cVar);
        parcelA.writeStrongBinder(dVar);
        parcelA.writeString(null);
        wVar.b(parcelA, 63);
    }

    @Override // p043k0.l
    public void c(int i4, p001a0.b bVar, long j4, int i5) {
        ((MediaCodec) this.f5707l).queueSecureInputBuffer(i4, 0, bVar.f3323i, j4, i5);
    }

    @Override // p043k0.l
    public void d(Bundle bundle) {
        ((MediaCodec) this.f5707l).setParameters(bundle);
    }

    @Override // p043k0.l
    public void f(int i4, int i5, long j4, int i6) {
        ((MediaCodec) this.f5707l).queueInputBuffer(i4, 0, i5, j4, i6);
    }

    @Override // p042k.InterfaceC0242g0
    public void g(p038j.i iVar, MenuItem menuItem) {
        ((f) this.f5707l).f6781p.removeCallbacksAndMessages(iVar);
    }

    @Override // p038j.o
    public boolean i(p038j.i iVar) {
        C0245i c0245i = (C0245i) this.f5707l;
        if (iVar == c0245i.f7063m) {
            return false;
        }
        ((t) iVar).x.getClass();
        c0245i.getClass();
        o oVar = c0245i.f7064o;
        if (oVar != null) {
            return oVar.i(iVar);
        }
        return false;
    }

    @Override // p042k.InterfaceC0242g0
    public void j(p038j.i iVar, j jVar) {
        f fVar = (f) this.f5707l;
        Handler handler = fVar.f6781p;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = fVar.f6783r;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (iVar == ((e) arrayList.get(i4)).f6766b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 == -1) {
            return;
        }
        int i5 = i4 + 1;
        handler.postAtTime(new M2.e(this, i5 < arrayList.size() ? (e) arrayList.get(i5) : null, jVar, iVar, 1), iVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // p047l1.c
    public void k() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p047l1.c
    public void l(int i4, Object obj) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f5707l).setResultCode(i4);
    }

    public void n(String str) {
        a aVar = (a) ((p017d2.j) this.f5707l).f4965l;
        if (p017d2.j.n == null) {
            W2.w wVar = new W2.w();
            wVar.put("alias", 1010);
            wVar.put("allScroll", 1013);
            wVar.put("basic", 1000);
            wVar.put("cell", 1006);
            wVar.put("click", 1002);
            wVar.put("contextMenu", 1001);
            wVar.put("copy", 1011);
            wVar.put("forbidden", 1012);
            wVar.put("grab", 1020);
            wVar.put("grabbing", 1021);
            wVar.put("help", 1003);
            wVar.put("move", 1013);
            wVar.put(MeasurementUnit.NONE, 0);
            wVar.put("noDrop", 1012);
            wVar.put("precise", 1007);
            wVar.put("text", 1008);
            wVar.put("resizeColumn", 1014);
            wVar.put("resizeDown", 1015);
            wVar.put("resizeUpLeft", 1016);
            wVar.put("resizeDownRight", 1017);
            wVar.put("resizeLeft", 1014);
            wVar.put("resizeLeftRight", 1014);
            wVar.put("resizeRight", 1014);
            wVar.put("resizeRow", 1015);
            wVar.put("resizeUp", 1015);
            wVar.put("resizeUpDown", 1015);
            wVar.put("resizeUpLeft", 1017);
            wVar.put("resizeUpRight", 1016);
            wVar.put("resizeUpLeftDownRight", 1017);
            wVar.put("resizeUpRightDownLeft", 1016);
            wVar.put("verticalText", 1009);
            wVar.put("wait", 1004);
            wVar.put("zoomIn", 1018);
            wVar.put("zoomOut", 1019);
            p017d2.j.n = wVar;
        }
        aVar.setPointerIcon(PointerIcon.getSystemIcon(((W2.n) aVar).getContext(), ((Integer) p017d2.j.n.getOrDefault(str, 1000)).intValue()));
    }

    @Override // X3.d
    public Object o(X3.e eVar, p106z3.c cVar) {
        Object objO = ((d) this.f5707l).o(new C0042s(eVar, 1), cVar);
        return objO == A3.a.f67k ? objO : p097w3.h.f9088a;
    }

    @Override // h3.h
    public void onCancel() {
        p053n0.n nVar = ((x) this.f5707l).f8365a;
        nVar.f7454k = null;
        nVar.c();
    }

    @Override // h3.n
    public void onMethodCall(m mVar, h3.o oVar) {
        Bundle bundle;
        p017d2.j jVar = (p017d2.j) this.f5707l;
        if (((io.flutter.plugin.editing.j) jVar.f4966m) == null) {
            return;
        }
        String str = mVar.f5976a;
        Object obj = mVar.f5977b;
        str.getClass();
        switch (str) {
            case "TextInput.setPlatformViewClient":
                try {
                    JSONObject jSONObject = (JSONObject) obj;
                    int i4 = jSONObject.getInt("platformViewId");
                    boolean zOptBoolean = jSONObject.optBoolean("usesVirtualDisplay", false);
                    k kVar = ((io.flutter.plugin.editing.j) jVar.f4966m).f6296a;
                    View view = kVar.f6297a;
                    if (zOptBoolean) {
                        view.requestFocus();
                        kVar.f6300e = new C0013n(3, i4, 6);
                        kVar.f6298b.restartInput(view);
                        kVar.f6303i = false;
                    } else {
                        kVar.f6300e = new C0013n(4, i4, 6);
                        kVar.f6304j = null;
                    }
                    ((M2.f) oVar).c(null);
                    break;
                } catch (JSONException e5) {
                    ((M2.f) oVar).b("error", e5.getMessage(), null);
                    return;
                }
                break;
            case "TextInput.setEditingState":
                try {
                    ((io.flutter.plugin.editing.j) jVar.f4966m).c(q.a((JSONObject) obj));
                    ((M2.f) oVar).c(null);
                    break;
                } catch (JSONException e6) {
                    ((M2.f) oVar).b("error", e6.getMessage(), null);
                    return;
                }
                break;
            case "TextInput.setClient":
                try {
                    JSONArray jSONArray = (JSONArray) obj;
                    ((io.flutter.plugin.editing.j) jVar.f4966m).a(jSONArray.getInt(0), o.a(jSONArray.getJSONObject(1)));
                    ((M2.f) oVar).c(null);
                    break;
                } catch (NoSuchFieldException | JSONException e7) {
                    ((M2.f) oVar).b("error", e7.getMessage(), null);
                    return;
                }
                break;
            case "TextInput.hide":
                k kVar2 = ((io.flutter.plugin.editing.j) jVar.f4966m).f6296a;
                if (kVar2.f6300e.f308b == 4) {
                    kVar2.d();
                } else {
                    View view2 = kVar2.f6297a;
                    kVar2.d();
                    kVar2.f6298b.hideSoftInputFromWindow(view2.getApplicationWindowToken(), 0);
                }
                ((M2.f) oVar).c(null);
                break;
            case "TextInput.show":
                k kVar3 = ((io.flutter.plugin.editing.j) jVar.f4966m).f6296a;
                InputMethodManager inputMethodManager = kVar3.f6298b;
                View view3 = kVar3.f6297a;
                o oVar2 = kVar3.f6301f;
                if (oVar2 == null || oVar2.g.f5719a != 11) {
                    view3.requestFocus();
                    inputMethodManager.showSoftInput(view3, 0);
                } else {
                    kVar3.d();
                    inputMethodManager.hideSoftInputFromWindow(view3.getApplicationWindowToken(), 0);
                }
                ((M2.f) oVar).c(null);
                break;
            case "TextInput.sendAppPrivateCommand":
                try {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    String string = jSONObject2.getString("action");
                    String string2 = jSONObject2.getString("data");
                    if (string2 == null || string2.isEmpty()) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("data", string2);
                    }
                    k kVar4 = ((io.flutter.plugin.editing.j) jVar.f4966m).f6296a;
                    kVar4.f6298b.sendAppPrivateCommand(kVar4.f6297a, string, bundle);
                    ((M2.f) oVar).c(null);
                    break;
                } catch (JSONException e8) {
                    ((M2.f) oVar).b("error", e8.getMessage(), null);
                    return;
                }
                break;
            case "TextInput.setEditableSizeAndTransform":
                try {
                    JSONObject jSONObject3 = (JSONObject) obj;
                    double d = jSONObject3.getDouble("width");
                    double d5 = jSONObject3.getDouble("height");
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                    double[] dArr = new double[16];
                    for (int i5 = 0; i5 < 16; i5++) {
                        dArr[i5] = jSONArray2.getDouble(i5);
                    }
                    ((io.flutter.plugin.editing.j) jVar.f4966m).b(d, d5, dArr);
                    ((M2.f) oVar).c(null);
                    break;
                } catch (JSONException e9) {
                    ((M2.f) oVar).b("error", e9.getMessage(), null);
                    return;
                }
                break;
            case "TextInput.finishAutofillContext":
                io.flutter.plugin.editing.j jVar2 = (io.flutter.plugin.editing.j) jVar.f4966m;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (Build.VERSION.SDK_INT >= 26) {
                    AutofillManager autofillManager = jVar2.f6296a.f6299c;
                    if (autofillManager != null) {
                        if (zBooleanValue) {
                            autofillManager.commit();
                        } else {
                            autofillManager.cancel();
                        }
                    }
                } else {
                    jVar2.getClass();
                }
                ((M2.f) oVar).c(null);
                break;
            case "TextInput.clearClient":
                k kVar5 = ((io.flutter.plugin.editing.j) jVar.f4966m).f6296a;
                View view4 = kVar5.f6297a;
                if (kVar5.f6300e.f308b != 3) {
                    kVar5.f6302h.e(kVar5);
                    kVar5.d();
                    kVar5.f6301f = null;
                    kVar5.e(null);
                    kVar5.f6300e = new C0013n(1, 0, 6);
                    kVar5.f6307m = null;
                    Field field = H.f249a;
                    h0 h0VarA = C.a(view4);
                    if (h0VarA != null && !h0VarA.f298a.s(8)) {
                        kVar5.f6298b.restartInput(view4);
                    }
                }
                ((M2.f) oVar).c(null);
                break;
            case "TextInput.requestAutofill":
                k kVar6 = ((io.flutter.plugin.editing.j) jVar.f4966m).f6296a;
                View view5 = kVar6.f6297a;
                if (Build.VERSION.SDK_INT >= 26 && kVar6.f6299c != null && kVar6.g != null) {
                    String str2 = (String) kVar6.f6301f.f5715j.f162l;
                    int[] iArr = new int[2];
                    view5.getLocationOnScreen(iArr);
                    Rect rect = new Rect(kVar6.f6307m);
                    rect.offset(iArr[0], iArr[1]);
                    kVar6.f6299c.notifyViewEntered(view5, str2.hashCode(), rect);
                }
                ((M2.f) oVar).c(null);
                break;
            default:
                ((M2.f) oVar).a();
                break;
        }
    }

    @Override // p072r0.d0
    public void p(e0 e0Var) {
        p032h0.l lVar = (p032h0.l) this.f5707l;
        lVar.f5833A.p(lVar);
    }

    @Override // v0.p
    public Object q(Uri uri, Z.j jVar) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = ((XmlPullParserFactory) this.f5707l).newPullParser();
            xmlPullParserNewPullParser.setInput(jVar, null);
            return (p067q0.c) new g(uri.toString()).e(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e5) {
            if (e5.getDetail() instanceof IOException) {
                throw ((IOException) e5.getDetail());
            }
            throw U.H.b(null, e5);
        }
    }

    public void r(String str, String str2) {
        u1.n nVar = (u1.n) this.f5707l;
        String strA = p053n0.o.a(str.trim());
        String strTrim = str2.trim();
        nVar.getClass();
        r.c(strA, strTrim);
        C0381v c0381vA = (C0381v) nVar.f8656a;
        if (c0381vA == null) {
            c0381vA = C0381v.a();
            nVar.f8656a = c0381vA;
        }
        p091v2.C f3 = (p091v2.C) c0381vA.get(strA);
        if (f3 == null) {
            G g = I.f8912l;
            r.d(4, "expectedSize");
            f3 = new F(4);
            C0381v c0381vA2 = (C0381v) nVar.f8656a;
            if (c0381vA2 == null) {
                c0381vA2 = C0381v.a();
                nVar.f8656a = c0381vA2;
            }
            c0381vA2.put(strA, f3);
        }
        f3.a(strTrim);
    }

    @Override // h3.h
    public void s(Object obj, h3.g gVar) {
        n nVar = new n(27, gVar);
        p053n0.n nVar2 = ((x) this.f5707l).f8365a;
        nVar2.f7454k = nVar;
        nVar2.c();
    }

    public void t(List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            String str = (String) list.get(i4);
            String str2 = X.G.f2730a;
            String[] strArrSplit = str.split(":\\s?", 2);
            if (strArrSplit.length == 2) {
                r(strArrSplit[0], strArrSplit[1]);
            }
        }
    }

    public KeyListener u(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((T2.d) ((C1.l) this.f5707l).f215l).getClass();
        if (keyListener instanceof Q.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new Q.e(keyListener);
    }

    public String w(String str, String str2) {
        p037i3.a aVar = (p037i3.a) this.f5707l;
        Context contextCreateConfigurationContext = aVar.f6213b;
        if (str2 != null) {
            Locale localeA = p037i3.a.a(str2);
            Configuration configuration = new Configuration(aVar.f6213b.getResources().getConfiguration());
            configuration.setLocale(localeA);
            contextCreateConfigurationContext = aVar.f6213b.createConfigurationContext(configuration);
        }
        int identifier = contextCreateConfigurationContext.getResources().getIdentifier(str, "string", aVar.f6213b.getPackageName());
        if (identifier != 0) {
            return contextCreateConfigurationContext.getResources().getString(identifier);
        }
        return null;
    }

    public void y() {
        p032h0.l lVar = (p032h0.l) this.f5707l;
        int i4 = lVar.f5834B - 1;
        lVar.f5834B = i4;
        if (i4 > 0) {
            return;
        }
        int i5 = 0;
        for (p032h0.r rVar : lVar.f5836D) {
            rVar.k();
            i5 += rVar.f5891S.f8260a;
        }
        U[] uArr = new U[i5];
        int i6 = 0;
        for (p032h0.r rVar2 : lVar.f5836D) {
            rVar2.k();
            int i7 = rVar2.f5891S.f8260a;
            int i8 = 0;
            while (i8 < i7) {
                rVar2.k();
                uArr[i6] = rVar2.f5891S.a(i8);
                i8++;
                i6++;
            }
        }
        lVar.f5835C = new k0(uArr);
        lVar.f5833A.e(lVar);
    }

    public void z(boolean z4) {
        Q.i iVar = (Q.i) ((T2.d) ((C1.l) this.f5707l).f215l).f2006m;
        if (iVar.f1395m != z4) {
            if (iVar.f1394l != null) {
                O.j jVarA = O.j.a();
                Q.h hVar = iVar.f1394l;
                jVarA.getClass();
                D.c.c(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = jVarA.f1316a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    jVarA.f1317b.remove(hVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            iVar.f1395m = z4;
            if (z4) {
                Q.i.a(iVar.f1393k, O.j.a().b());
            }
        }
    }

    public n(int i4) {
        this.f5706k = i4;
        switch (i4) {
            case 4:
                this.f5707l = new SparseArray();
                return;
            case 16:
                this.f5707l = new u1.n();
                return;
            case 18:
                this.f5707l = new SparseIntArray();
                return;
            case 25:
                try {
                    this.f5707l = XmlPullParserFactory.newInstance();
                    return;
                } catch (XmlPullParserException e5) {
                    throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e5);
                }
            case 28:
                this.f5707l = new L1.g();
                return;
            default:
                this.f5707l = new p032h0.d(5, 1.0f, false);
                return;
        }
    }

    public n(AbstractC0253m abstractC0253m) {
        this.f5706k = 11;
        this.f5707l = new C1.l(abstractC0253m);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(String str, int i4, String str2) {
        this(16);
        this.f5706k = 16;
        r("User-Agent", str);
        r("CSeq", String.valueOf(i4));
        if (str2 != null) {
            r("Session", str2);
        }
    }

    @Override // p043k0.l
    public void flush() {
    }

    @Override // p043k0.l
    public void h() {
    }

    @Override // p043k0.l
    public void shutdown() {
    }

    @Override // p043k0.l
    public void start() {
    }

    @Override // p042k.InterfaceC0278z
    public void b(int i4) {
    }

    @Override // p042k.InterfaceC0278z
    public void m(int i4) {
    }
}
