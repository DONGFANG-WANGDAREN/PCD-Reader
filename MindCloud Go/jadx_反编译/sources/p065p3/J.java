package p065p3;

import K.InterfaceC0032h;
import K3.m;
import K3.s;
import M.a;
import M.b;
import R3.d;
import T3.o;
import U3.AbstractC0121v;
import U3.B;
import U3.d0;
import android.content.Context;
import android.util.Base64;
import b4.e;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p054n1.k;
import p106z3.h;
import p106z3.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d[] f7872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7873b;

    static {
        p106z3.b bVar;
        m mVar = new m(K3.b.f884k, J.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        s.f901a.getClass();
        f7872a = new d[]{mVar};
        e eVar = B.f2342a;
        h bVar2 = b4.d.f4387m;
        d0 d0Var = new d0();
        bVar2.getClass();
        i iVar = i.f9439k;
        if (d0Var != iVar) {
            h hVarF = bVar2.f(d0Var.getKey());
            if (hVarF == iVar) {
                bVar2 = d0Var;
            } else {
                p106z3.d dVar = p106z3.d.f9438k;
                p106z3.e eVar2 = (p106z3.e) hVarF.c(dVar);
                if (eVar2 == null) {
                    bVar = new p106z3.b(hVarF, d0Var);
                } else {
                    h hVarF2 = hVarF.f(dVar);
                    if (hVarF2 == iVar) {
                        bVar2 = new p106z3.b(d0Var, eVar2);
                    } else {
                        bVar = new p106z3.b(new p106z3.b(hVarF2, d0Var), eVar2);
                    }
                }
                bVar2 = bVar;
            }
        }
        f7873b = new b(a.f1189k, AbstractC0121v.a(bVar2));
    }

    public static final InterfaceC0032h a(Context context) {
        K3.i.e(context, "<this>");
        return (InterfaceC0032h) f7873b.getValue(context, f7872a[0]);
    }

    public static final boolean b(String str, Object obj, Set set) {
        K3.i.e(str, "key");
        if (set == null) {
            return (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double);
        }
        return set.contains(str);
    }

    public static final Object c(Object obj, k kVar) {
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (!o.i0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
            if (!o.i0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                return obj;
            }
            String strSubstring = str.substring(40);
            K3.i.d(strSubstring, "substring(...)");
            return Double.valueOf(Double.parseDouble(strSubstring));
        }
        if (o.i0(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return obj;
        }
        String strSubstring2 = str.substring(40);
        K3.i.d(strSubstring2, "substring(...)");
        kVar.getClass();
        K3.i.e(strSubstring2, "listString");
        Object object = new L(new ByteArrayInputStream(Base64.decode(strSubstring2, 0))).readObject();
        K3.i.c(object, "null cannot be cast to non-null type kotlin.collections.List<*>");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) object) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
