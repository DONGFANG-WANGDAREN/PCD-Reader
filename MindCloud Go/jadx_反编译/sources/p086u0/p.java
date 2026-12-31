package p086u0;

import B.c;
import U.C0079d;
import U.C0091p;
import U.U;
import U.V;
import U.r;
import V.b;
import X.AbstractC0126a;
import X.G;
import android.content.Context;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import p000a.a;
import p006b0.L;
import p054n1.k;
import p072r0.k0;
import p091v2.C0382w;
import p091v2.I;
import p091v2.Z;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Z f8625k = new C0382w(new c(9));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8626c;
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f8627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f8628f;
    public Thread g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f8629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0079d f8630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f8631j;

    public p(Context context) {
        k kVar = new k();
        j jVar = j.f8589F;
        this.f8626c = new Object();
        this.d = context != null ? context.getApplicationContext() : null;
        this.f8627e = kVar;
        if (jVar != null) {
            this.f8628f = jVar;
        } else {
            jVar.getClass();
            i iVar = new i(jVar);
            iVar.a(jVar);
            this.f8628f = new j(iVar);
        }
        this.f8630i = C0079d.f2176c;
        if (this.f8628f.f8590A && context == null) {
            AbstractC0126a.s("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static int b(C0091p c0091p, I i4) {
        for (int i5 = 0; i5 < i4.size(); i5++) {
            for (int i6 = 0; i6 < c0091p.f2257c.size(); i6++) {
                if (((r) c0091p.f2257c.get(i6)).f2277b.equals(i4.get(i5))) {
                    return i5;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static void c(k0 k0Var, j jVar, HashMap map) {
        for (int i4 = 0; i4 < k0Var.f8260a; i4++) {
            V v4 = (V) jVar.u.get(k0Var.a(i4));
            if (v4 != null) {
                U u = v4.f2121a;
                V v5 = (V) map.get(Integer.valueOf(u.f2119c));
                if (v5 == null || (v5.f2122b.isEmpty() && !v4.f2122b.isEmpty())) {
                    map.put(Integer.valueOf(u.f2119c), v4);
                }
            }
        }
    }

    public static int d(C0091p c0091p, String str, boolean z4) {
        if (!TextUtils.isEmpty(str) && str.equals(c0091p.d)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(c0091p.d);
        if (strF2 == null || strF == null) {
            return (z4 && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        String str2 = G.f2730a;
        return strF2.split("-", 2)[0].equals(strF.split("-", 2)[0]) ? 2 : 0;
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static Pair g(int i4, t tVar, int[][][] iArr, m mVar, Comparator comparator) {
        int i5;
        RandomAccess randomAccessN;
        t tVar2 = tVar;
        ArrayList arrayList = new ArrayList();
        int i6 = tVar2.f8634a;
        int i7 = 0;
        while (i7 < i6) {
            if (i4 == tVar2.f8635b[i7]) {
                k0 k0Var = tVar2.f8636c[i7];
                for (int i8 = 0; i8 < k0Var.f8260a; i8++) {
                    U uA = k0Var.a(i8);
                    a0 a0VarA = mVar.a(i7, uA, iArr[i7][i8]);
                    int i9 = uA.f2117a;
                    boolean[] zArr = new boolean[i9];
                    int i10 = 0;
                    while (i10 < i9) {
                        n nVar = (n) a0VarA.get(i10);
                        int iA = nVar.a();
                        if (zArr[i10] || iA == 0) {
                            i5 = i6;
                        } else {
                            if (iA == 1) {
                                randomAccessN = I.n(nVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(nVar);
                                int i11 = i10 + 1;
                                while (i11 < i9) {
                                    n nVar2 = (n) a0VarA.get(i11);
                                    int i12 = i6;
                                    if (nVar2.a() == 2 && nVar.b(nVar2)) {
                                        arrayList2.add(nVar2);
                                        zArr[i11] = true;
                                    }
                                    i11++;
                                    i6 = i12;
                                }
                                randomAccessN = arrayList2;
                            }
                            i5 = i6;
                            arrayList.add(randomAccessN);
                        }
                        i10++;
                        i6 = i5;
                    }
                }
            }
            i7++;
            tVar2 = tVar;
            i6 = i6;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i13 = 0; i13 < list.size(); i13++) {
            iArr2[i13] = ((n) list.get(i13)).f8608m;
        }
        n nVar3 = (n) list.get(0);
        return Pair.create(new q(0, nVar3.f8607l, iArr2), Integer.valueOf(nVar3.f8606k));
    }

    @Override // p086u0.u
    public final void a() {
        b bVar;
        k kVar;
        synchronized (this.f8626c) {
            try {
                Thread thread = this.g;
                if (thread != null) {
                    a.t("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (bVar = this.f8629h) != null) {
            Handler handler = (Handler) bVar.f2416m;
            Spatializer spatializer = (Spatializer) bVar.f2415l;
            if (spatializer != null && (kVar = (k) bVar.n) != null && handler != null) {
                spatializer.removeOnSpatializerStateChangedListener(kVar);
                handler.removeCallbacksAndMessages(null);
            }
            this.f8629h = null;
        }
        this.f8639a = null;
        this.f8640b = null;
    }

    public final void e() {
        boolean z4;
        L l3;
        b bVar;
        synchronized (this.f8626c) {
            try {
                z4 = this.f8628f.f8590A && Build.VERSION.SDK_INT >= 32 && (bVar = this.f8629h) != null && bVar.f2414k;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z4 || (l3 = this.f8639a) == null) {
            return;
        }
        l3.f4073r.e(10);
    }

    public final void h(j jVar) {
        boolean zEquals;
        synchronized (this.f8626c) {
            zEquals = this.f8628f.equals(jVar);
            this.f8628f = jVar;
        }
        if (zEquals) {
            return;
        }
        if (jVar.f8590A && this.d == null) {
            AbstractC0126a.s("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        L l3 = this.f8639a;
        if (l3 != null) {
            l3.f4073r.e(10);
        }
    }
}
