package p065p3;

import A2.j;
import B2.b;
import K3.i;
import L1.g;
import Q2.a;
import android.util.Log;
import h3.l;
import java.util.List;
import p092v3.d;
import p093w.k;
import p097w3.f;

/* JADX INFO: renamed from: p3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0305e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0305e f7888a = new C0305e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f7889b = k.h(new a(3));

    public static l a() {
        return (l) f7889b.getValue();
    }

    public static void b(h3.f fVar, final InterfaceC0306f interfaceC0306f, String str) {
        i.e(fVar, "binaryMessenger");
        String strConcat = str.length() > 0 ? ".".concat(str) : "";
        g gVarC = fVar.c(new h3.k());
        b bVar = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i4 = 6;
            bVar.o(new h3.b() { // from class: p3.d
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
                    switch (i4) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        b bVar2 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i5 = 12;
            bVar2.o(new h3.b() { // from class: p3.d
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
                    switch (i5) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        b bVar3 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i6 = 13;
            bVar3.o(new h3.b() { // from class: p3.d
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
                    switch (i6) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        b bVar4 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i7 = 14;
            bVar4.o(new h3.b() { // from class: p3.d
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
                    switch (i7) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        b bVar5 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i8 = 0;
            bVar5.o(new h3.b() { // from class: p3.d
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
                    switch (i8) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        b bVar6 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i9 = 1;
            bVar6.o(new h3.b() { // from class: p3.d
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
                    switch (i9) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        b bVar7 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i10 = 2;
            bVar7.o(new h3.b() { // from class: p3.d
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
                    switch (i10) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar7.o(null);
        }
        b bVar8 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i11 = 3;
            bVar8.o(new h3.b() { // from class: p3.d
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
                    switch (i11) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar8.o(null);
        }
        b bVar9 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i12 = 4;
            bVar9.o(new h3.b() { // from class: p3.d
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
                    switch (i12) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar9.o(null);
        }
        b bVar10 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i13 = 5;
            bVar10.o(new h3.b() { // from class: p3.d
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
                    switch (i13) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar10.o(null);
        }
        b bVar11 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i14 = 7;
            bVar11.o(new h3.b() { // from class: p3.d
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
                    switch (i14) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar11.o(null);
        }
        b bVar12 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i15 = 8;
            bVar12.o(new h3.b() { // from class: p3.d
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
                    switch (i15) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar12.o(null);
        }
        b bVar13 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i16 = 9;
            bVar13.o(new h3.b() { // from class: p3.d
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
                    switch (i16) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar13.o(null);
        }
        b bVar14 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", strConcat), a(), gVarC);
        if (interfaceC0306f != null) {
            final int i17 = 10;
            bVar14.o(new h3.b() { // from class: p3.d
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
                    switch (i17) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        } else {
            bVar14.o(null);
        }
        b bVar15 = new b(fVar, j.k("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", strConcat), a(), gVarC);
        if (interfaceC0306f == null) {
            bVar15.o(null);
        } else {
            final int i18 = 11;
            bVar15.o(new h3.b() { // from class: p3.d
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
                    switch (i18) {
                        case 0:
                            InterfaceC0306f interfaceC0306f2 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f2.i(str2, str3, (C0307g) obj4);
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0306f interfaceC0306f3 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f3.w(str4, list3, (C0307g) obj7);
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0306f interfaceC0306f4 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ3 = d.h(interfaceC0306f4.q(str5, (C0307g) obj9));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0306f interfaceC0306f5 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ4 = d.h(interfaceC0306f5.n(str6, (C0307g) obj11));
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0306f interfaceC0306f6 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ5 = d.h(interfaceC0306f6.c(str7, (C0307g) obj13));
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            InterfaceC0306f interfaceC0306f7 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ6 = d.h(interfaceC0306f7.k(str8, (C0307g) obj15));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0306f interfaceC0306f8 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            i.c(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            i.c(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f8.d(str9, zBooleanValue, (C0307g) obj18);
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0306f interfaceC0306f9 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ8 = d.h(interfaceC0306f9.m(str10, (C0307g) obj20));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            InterfaceC0306f interfaceC0306f10 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ9 = d.h(interfaceC0306f10.v(str11, (C0307g) obj22));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        case 9:
                            InterfaceC0306f interfaceC0306f11 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            i.c(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f11.h(list12, (C0307g) obj23);
                                listQ10 = d.h(null);
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                        case 10:
                            InterfaceC0306f interfaceC0306f12 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            i.c(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ11 = d.h(interfaceC0306f12.t(list14, (C0307g) obj24));
                            } catch (Throwable th11) {
                                listQ11 = p100x3.f.q(new String[]{th11.getClass().getSimpleName(), th11.toString(), j.l("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11))});
                            }
                            jVar.V(listQ11);
                            break;
                        case 11:
                            InterfaceC0306f interfaceC0306f13 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listQ12 = d.h(interfaceC0306f13.j(list16, (C0307g) obj25));
                            } catch (Throwable th12) {
                                listQ12 = p100x3.f.q(new String[]{th12.getClass().getSimpleName(), th12.toString(), j.l("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12))});
                            }
                            jVar.V(listQ12);
                            break;
                        case 12:
                            InterfaceC0306f interfaceC0306f14 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f14.f(str12, str13, (C0307g) obj28);
                                listQ13 = d.h(null);
                            } catch (Throwable th13) {
                                listQ13 = p100x3.f.q(new String[]{th13.getClass().getSimpleName(), th13.toString(), j.l("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13))});
                            }
                            jVar.V(listQ13);
                            break;
                        case 13:
                            InterfaceC0306f interfaceC0306f15 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            i.c(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f15.u(str14, jLongValue, (C0307g) obj31);
                                listQ14 = d.h(null);
                            } catch (Throwable th14) {
                                listQ14 = p100x3.f.q(new String[]{th14.getClass().getSimpleName(), th14.toString(), j.l("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14))});
                            }
                            jVar.V(listQ14);
                            break;
                        default:
                            InterfaceC0306f interfaceC0306f16 = interfaceC0306f;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            i.c(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0306f16.l(str15, dDoubleValue, (C0307g) obj34);
                                listQ15 = d.h(null);
                            } catch (Throwable th15) {
                                listQ15 = p100x3.f.q(new String[]{th15.getClass().getSimpleName(), th15.toString(), j.l("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15))});
                            }
                            jVar.V(listQ15);
                            break;
                    }
                }
            });
        }
    }
}
