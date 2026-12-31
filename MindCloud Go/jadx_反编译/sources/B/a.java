package B;

import U3.AbstractC0121v;
import U3.r;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.storage.StorageManager;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p017d2.w;
import p021e2.AbstractBinderC0204a;
import p021e2.D;
import p021e2.s;
import p042k.C0239f;
import p042k.C0245i;
import p042k.L0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f69k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f70l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f71m;

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f69k = i4;
        this.f70l = obj;
        this.f71m = obj2;
    }

    private final void a() {
        K1.a aVar;
        p017d2.g gVar;
        O.f fVar = (O.f) this.f70l;
        p030g3.n nVar = (p030g3.n) this.f71m;
        Object obj = fVar.f1312b;
        if (obj == null) {
            return;
        }
        switch (nVar.f5706k) {
            case 21:
                L1.d dVar = (L1.d) obj;
                LocationResult locationResult = (LocationResult) nVar.f5707l;
                synchronized (dVar) {
                    if (dVar.f922c.f928h == null) {
                        Log.e("FlutterGeolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
                        L1.e eVar = dVar.f922c;
                        eVar.f925c.d(eVar.f924b);
                        K1.a aVar2 = dVar.f922c.g;
                        if (aVar2 != null) {
                            aVar2.onError(2);
                        }
                        return;
                    }
                    List list = locationResult.f4622k;
                    int size = list.size();
                    Location location = size == 0 ? null : (Location) list.get(size - 1);
                    if (location == null) {
                        return;
                    }
                    if (location.getExtras() == null) {
                        location.setExtras(Bundle.EMPTY);
                    }
                    if (dVar.f920a != null) {
                        location.getExtras().putBoolean("geolocator_use_mslAltitude", dVar.f920a.d);
                    }
                    dVar.f922c.d.a(location);
                    dVar.f922c.f928h.a(location);
                    return;
                }
            case 22:
                L1.d dVar2 = (L1.d) obj;
                LocationAvailability locationAvailability = (LocationAvailability) nVar.f5707l;
                synchronized (dVar2) {
                    if (!(locationAvailability.n < 1000) && !L1.h.b(dVar2.f921b) && (aVar = dVar2.f922c.g) != null) {
                        aVar.onError(3);
                    }
                    break;
                }
                return;
            default:
                p032h0.f fVar2 = ((p060o2.g) nVar.f5707l).f7759c;
                synchronized (fVar2) {
                    fVar2.f5785k = false;
                    gVar = (p017d2.g) ((O.f) fVar2.f5786l).f1313c;
                    break;
                }
                if (gVar != null) {
                    ((p060o2.a) fVar2.f5787m).b(gVar, 2441);
                    return;
                }
                return;
        }
    }

    private final void b() {
        synchronized (((p084t2.g) this.f71m).f8530c) {
            ((p084t2.a) ((p084t2.g) this.f71m).d).K((p084t2.i) this.f70l);
        }
    }

    private final void c() {
        Exception exc;
        synchronized (((p084t2.g) this.f71m).f8530c) {
            p084t2.b bVar = (p084t2.b) ((p084t2.g) this.f71m).d;
            p084t2.i iVar = (p084t2.i) this.f70l;
            synchronized (iVar.f8531a) {
                exc = iVar.f8535f;
            }
            s.d(exc);
            bVar.c(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        M2.a aVarE;
        String strSubstring;
        int i4;
        int i5;
        p021e2.f fVar;
        p030g3.n nVar;
        L0 l3;
        C0239f c0239f;
        int i6 = 0;
        Object[] objArr = null;
        p021e2.f d = null;
        strC = null;
        String strC = null;
        switch (this.f69k) {
            case 0:
                u1.n nVar2 = (u1.n) this.f70l;
                Typeface typeface = (Typeface) this.f71m;
                T0.g gVar = (T0.g) nVar2.f8656a;
                if (gVar != null) {
                    gVar.d(typeface);
                    return;
                }
                return;
            case 1:
                ((h) this.f70l).accept(this.f71m);
                return;
            case 2:
                M2.c cVar = (M2.c) this.f71m;
                Activity activity = cVar.f1215k;
                Intent intent = (Intent) this.f70l;
                if (intent == null) {
                    cVar.c("unknown_activity", "Unknown activity error, please fill an issue.");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (intent.getClipData() != null) {
                    int itemCount = intent.getClipData().getItemCount();
                    while (i6 < itemCount) {
                        Uri uri2 = intent.getClipData().getItemAt(i6).getUri();
                        if (Objects.equals(cVar.f1218o, "image/*") && cVar.f1219p && (i5 = cVar.f1220q) > 0) {
                            uri2 = d4.a.d(uri2, i5, activity.getApplicationContext());
                        }
                        M2.a aVarE2 = d4.a.E(activity, uri2, cVar.n);
                        if (aVarE2 != null) {
                            arrayList.add(aVarE2);
                            Log.d("FilePickerDelegate", "[MultiFilePick] File #" + i6 + " - URI: " + uri2.getPath());
                        }
                        i6++;
                    }
                    cVar.d(arrayList);
                    return;
                }
                if (intent.getData() == null) {
                    if (intent.getExtras() == null) {
                        cVar.c("unknown_activity", "Unknown activity error, please fill an issue.");
                        return;
                    }
                    Bundle extras = intent.getExtras();
                    if (!extras.keySet().contains("selectedItems")) {
                        cVar.c("unknown_path", "Failed to retrieve path from bundle.");
                        return;
                    }
                    ArrayList<Parcelable> parcelableArrayList = Build.VERSION.SDK_INT >= 33 ? extras.getParcelableArrayList("selectedItems", Parcelable.class) : extras.getParcelableArrayList("selectedItems");
                    if (parcelableArrayList != null) {
                        for (Parcelable parcelable : parcelableArrayList) {
                            if ((parcelable instanceof Uri) && (aVarE = d4.a.E(activity, (uri = (Uri) parcelable), cVar.n)) != null) {
                                arrayList.add(aVarE);
                                Log.d("FilePickerDelegate", "[MultiFilePick] File #" + i6 + " - URI: " + uri.getPath());
                            }
                            i6++;
                        }
                    }
                    cVar.d(arrayList);
                    return;
                }
                Uri data = intent.getData();
                if (Objects.equals(cVar.f1218o, "image/*") && cVar.f1219p && (i4 = cVar.f1220q) > 0) {
                    data = d4.a.d(data, i4, activity.getApplicationContext());
                }
                if (!cVar.f1218o.equals("dir")) {
                    M2.a aVarE3 = d4.a.E(activity, data, cVar.n);
                    if (aVarE3 != null) {
                        arrayList.add(aVarE3);
                    }
                    if (arrayList.isEmpty()) {
                        cVar.c("unknown_path", "Failed to retrieve path.");
                        return;
                    }
                    Log.d("FilePickerDelegate", "File path:" + arrayList.toString());
                    cVar.d(arrayList);
                    return;
                }
                int i7 = Build.VERSION.SDK_INT;
                Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(data, DocumentsContract.getTreeDocumentId(data));
                Log.d("FilePickerDelegate", "[SingleFilePick] File URI:" + uriBuildDocumentUriUsingTree.toString());
                if (i7 >= 30 || !"com.android.providers.downloads.documents".equals(uriBuildDocumentUriUsingTree.getAuthority())) {
                    String[] strArrSplit = DocumentsContract.getTreeDocumentId(uriBuildDocumentUriUsingTree).split(":");
                    String str = strArrSplit.length > 0 ? strArrSplit[0] : null;
                    try {
                        StorageManager storageManager = (StorageManager) activity.getSystemService("storage");
                        Class<?> cls = Class.forName("android.os.storage.StorageVolume");
                        Method method = storageManager.getClass().getMethod("getVolumeList", null);
                        Method method2 = cls.getMethod("getUuid", null);
                        Method method3 = cls.getMethod("isPrimary", null);
                        Object objInvoke = method.invoke(storageManager, null);
                        if (objInvoke != null) {
                            int length = Array.getLength(objInvoke);
                            int i8 = 0;
                            while (true) {
                                if (i8 < length) {
                                    Object obj = Array.get(objInvoke, i8);
                                    String str2 = (String) method2.invoke(obj, objArr);
                                    if (((Boolean) method3.invoke(obj, objArr)) != null && "primary".equals(str)) {
                                        strC = d4.a.s(obj, cls);
                                    } else if (str2 == null || !str2.equals(str)) {
                                        i8++;
                                        objArr = null;
                                    } else {
                                        strC = d4.a.s(obj, cls);
                                    }
                                } else {
                                    strC = null;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (strC == null) {
                        strC = File.separator;
                    } else {
                        String str3 = File.separator;
                        if (strC.endsWith(str3)) {
                            strC = strC.substring(0, strC.length() - 1);
                        }
                        String[] strArrSplit2 = DocumentsContract.getTreeDocumentId(uriBuildDocumentUriUsingTree).split(":");
                        if (strArrSplit2.length < 2 || (strSubstring = strArrSplit2[1]) == null) {
                            strSubstring = str3;
                        }
                        if (strSubstring.endsWith(str3)) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                        }
                        if (strSubstring.length() > 0) {
                            strC = strSubstring.startsWith(str3) ? p066q.a.c(strC, strSubstring) : strC + str3 + strSubstring;
                        }
                    }
                } else {
                    String documentId = DocumentsContract.getDocumentId(uriBuildDocumentUriUsingTree);
                    String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
                    if (documentId.equals("downloads")) {
                        strC = path;
                    } else if (documentId.matches("^ms[df]\\:.*")) {
                        strC = path + "/" + d4.a.v(activity, uriBuildDocumentUriUsingTree);
                    } else if (documentId.startsWith("raw:")) {
                        strC = documentId.split(":")[1];
                    }
                }
                if (strC != null) {
                    cVar.d(strC);
                    return;
                } else {
                    cVar.c("unknown_path", "Failed to retrieve directory path.");
                    return;
                }
            case 3:
                ((M2.f) ((M2.f) this.f71m).f1230b).c(this.f70l);
                return;
            case 4:
                R1.h hVar = ((R1.m) this.f71m).f1718a;
                V1.b bVar = (V1.b) this.f70l;
                if (hVar.f1672W == 2) {
                    hVar.f1672W = 3;
                    Q2.b bVar2 = hVar.f1651A;
                    int i9 = hVar.f1678q.f1699c;
                    U2.a aVar = (U2.a) bVar2.f1403m;
                    if (aVar != null) {
                        HashMap map = new HashMap();
                        map.put("pages", Integer.valueOf(i9));
                        aVar.f2334a.f2336l.a("onRender", map, null);
                    }
                }
                if (!bVar.d) {
                    B2.b bVar3 = hVar.n;
                    synchronized (bVar3.f164o) {
                        bVar3.j();
                        ((PriorityQueue) bVar3.f163m).offer(bVar);
                        break;
                    }
                } else {
                    B2.b bVar4 = hVar.n;
                    synchronized (((ArrayList) bVar4.n)) {
                        while (((ArrayList) bVar4.n).size() >= 8) {
                            try {
                                ((V1.b) ((ArrayList) bVar4.n).remove(0)).f2495b.recycle();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        ArrayList arrayList2 = (ArrayList) bVar4.n;
                        Iterator it = arrayList2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                arrayList2.add(bVar);
                            } else if (((V1.b) it.next()).equals(bVar)) {
                                bVar.f2495b.recycle();
                            }
                        }
                        break;
                    }
                }
                hVar.invalidate();
                return;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                R1.h hVar2 = ((R1.m) this.f71m).f1718a;
                S1.a aVar2 = (S1.a) this.f70l;
                Q2.b bVar5 = hVar2.f1651A;
                int i10 = aVar2.f1801k;
                Throwable cause = aVar2.getCause();
                U2.a aVar3 = (U2.a) bVar5.f1402l;
                if (aVar3 == null) {
                    Log.e("h", "Cannot open page " + i10, aVar2.getCause());
                    return;
                }
                HashMap map2 = new HashMap();
                map2.put("page", Integer.valueOf(i10));
                map2.put("error", cause.toString());
                aVar3.f2334a.f2336l.a("onPageError", map2, null);
                return;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                T2.d dVar = ((T2.c) this.f71m).f2003m;
                ArrayList<T2.a> arrayList3 = (ArrayList) this.f70l;
                M2.f fVar2 = (M2.f) dVar.f2006m;
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (T2.a aVar4 : arrayList3) {
                        JSONObject jSONObject = new JSONObject();
                        boolean z4 = aVar4.d;
                        Boolean bool = Boolean.TRUE;
                        if (((Boolean) dVar.f2005l).booleanValue() && !z4) {
                            bool = Boolean.FALSE;
                        }
                        if (bool.booleanValue()) {
                            try {
                                jSONObject.put("IPAddr", aVar4.f1993a);
                                jSONObject.put("HWAddr", aVar4.f1994b);
                                jSONObject.put("Device", aVar4.f1995c);
                                jSONObject.put("isReachable", aVar4.d);
                            } catch (JSONException e5) {
                                fVar2.b("Exception", e5.getMessage(), null);
                            }
                            jSONArray.put(jSONObject);
                            break;
                        }
                    }
                    fVar2.c(jSONArray.toString());
                    return;
                } catch (Exception e6) {
                    fVar2.b("Exception", e6.getMessage(), null);
                    return;
                }
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Z3.g gVar2 = (Z3.g) this.f71m;
                r rVar = gVar2.f3295m;
                while (true) {
                    try {
                        ((Runnable) this.f70l).run();
                    } catch (Throwable th2) {
                        AbstractC0121v.e(th2, p106z3.i.f9439k);
                    }
                    Runnable runnableH = gVar2.h();
                    if (runnableH == null) {
                        return;
                    }
                    this.f70l = runnableH;
                    i6++;
                    if (i6 >= 16 && rVar.e(gVar2)) {
                        rVar.d(gVar2, this);
                        return;
                    }
                    break;
                }
                break;
            case 8:
                p008b2.a aVar5 = (p008b2.a) this.f70l;
                p017d2.o oVar = (p017d2.o) this.f71m;
                p013c2.c cVar2 = (p013c2.c) oVar.f4981b;
                p017d2.m mVar = (p017d2.m) ((p017d2.d) oVar.f4984f).f4959t.get((p017d2.b) oVar.f4982c);
                if (mVar == null) {
                    return;
                }
                if (aVar5.f4329l != 0) {
                    mVar.o(aVar5, null);
                    return;
                }
                oVar.f4980a = true;
                if (cVar2.l()) {
                    if (!oVar.f4980a || (fVar = (p021e2.f) oVar.d) == null) {
                        return;
                    }
                    cVar2.c(fVar, (Set) oVar.f4983e);
                    return;
                }
                try {
                    cVar2.c(null, cVar2.a());
                    return;
                } catch (SecurityException e7) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e7);
                    cVar2.b("Failed to get service from broker.");
                    mVar.o(new p008b2.a(10), null);
                    return;
                }
            case 9:
                a();
                return;
            case 10:
                w wVar = (w) this.f71m;
                p079s2.f fVar3 = (p079s2.f) this.f70l;
                p008b2.a aVar6 = fVar3.f8490l;
                if (aVar6.f4329l == 0) {
                    p021e2.o oVar2 = fVar3.f8491m;
                    s.d(oVar2);
                    p008b2.a aVar7 = oVar2.f5204m;
                    if (aVar7.f4329l != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(aVar7)), new Exception());
                        wVar.f5004i.c(aVar7);
                        wVar.f5003h.k();
                        return;
                    }
                    p017d2.o oVar3 = wVar.f5004i;
                    IBinder iBinder = oVar2.f5203l;
                    if (iBinder != null) {
                        int i11 = AbstractBinderC0204a.f5156c;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        d = iInterfaceQueryLocalInterface instanceof p021e2.f ? (p021e2.f) iInterfaceQueryLocalInterface : new D(iBinder);
                    }
                    Set set = wVar.f5002f;
                    oVar3.getClass();
                    if (d == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        oVar3.c(new p008b2.a(4));
                    } else {
                        oVar3.d = d;
                        oVar3.f4983e = set;
                        if (oVar3.f4980a) {
                            ((p013c2.c) oVar3.f4981b).c(d, set);
                        }
                    }
                } else {
                    wVar.f5004i.c(aVar6);
                }
                wVar.f5003h.k();
                return;
            case 11:
                C0239f c0239f2 = (C0239f) this.f70l;
                C0245i c0245i = (C0245i) this.f71m;
                p038j.i iVar = c0245i.f7063m;
                if (iVar != null && (nVar = iVar.f6798e) != null && (l3 = ((ActionMenuView) nVar.f5707l).f3448D) != null) {
                    Toolbar toolbar = l3.f6950a;
                    C0245i c0245i2 = toolbar.f3574k.f3447C;
                    if (c0245i2 == null || (c0239f = c0245i2.f7056B) == null || !c0239f.b()) {
                        Iterator it2 = toolbar.f3564Q.f299a.iterator();
                        if (it2.hasNext()) {
                            ((S.g) it2.next()).getClass();
                            throw null;
                        }
                    }
                }
                ActionMenuView actionMenuView = c0245i.f7066q;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    if (c0239f2.b()) {
                        c0245i.f7056B = c0239f2;
                    } else if (c0239f2.f6839e != null) {
                        c0239f2.d(0, 0, false, false);
                        c0245i.f7056B = c0239f2;
                    }
                }
                c0245i.f7058D = null;
                return;
            case 12:
                if (((p084t2.i) this.f70l).d) {
                    p084t2.i iVar2 = ((p084t2.f) this.f71m).f8527a;
                    synchronized (iVar2.f8531a) {
                        try {
                            if (!iVar2.f8533c) {
                                iVar2.f8533c = true;
                                iVar2.d = true;
                                iVar2.f8532b.g(iVar2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
                try {
                    ((p084t2.f) this.f71m).f8527a.d(null);
                    return;
                } catch (p084t2.c e8) {
                    if (e8.getCause() instanceof Exception) {
                        ((p084t2.f) this.f71m).f8527a.c((Exception) e8.getCause());
                        return;
                    } else {
                        ((p084t2.f) this.f71m).f8527a.c(e8);
                        return;
                    }
                } catch (Exception e9) {
                    ((p084t2.f) this.f71m).f8527a.c(e9);
                    return;
                }
            case 13:
                b();
                return;
            case 14:
                c();
                return;
            default:
                synchronized (((p084t2.g) this.f71m).f8530c) {
                    E0.a aVar8 = (E0.a) ((p084t2.g) this.f71m).d;
                    Object objA = ((p084t2.i) this.f70l).a();
                    switch (aVar8.f325k) {
                        case 2:
                            L1.e eVar = (L1.e) aVar8.f326l;
                            eVar.h(eVar.f927f);
                            break;
                        default:
                            ((J1.f) aVar8.f326l).a((Location) objA);
                            break;
                    }
                    break;
                }
                return;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, int i4, boolean z4) {
        this.f69k = i4;
        this.f71m = obj;
        this.f70l = obj2;
    }
}
