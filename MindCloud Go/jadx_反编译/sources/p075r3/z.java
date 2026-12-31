package p075r3;

import A2.j;
import B2.b;
import F0.e;
import K3.i;
import L1.g;
import Q2.a;
import android.util.Log;
import h3.l;
import java.util.List;
import p006b0.E;
import p092v3.d;
import p093w.k;
import p097w3.f;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ z f8368a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f8369b = k.h(new a(5));

    public static l a() {
        return (l) f8369b.getValue();
    }

    public static void b(h3.f fVar, final w wVar, String str) {
        i.e(fVar, "binaryMessenger");
        i.e(str, "messageChannelSuffix");
        String strConcat = str.length() > 0 ? ".".concat(str) : "";
        b bVar = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setLooping", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i4 = 1;
            bVar.o(new h3.b() { // from class: r3.y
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
                    switch (i4) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        b bVar2 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setVolume", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i5 = 2;
            bVar2.o(new h3.b() { // from class: r3.y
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
                    switch (i5) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        b bVar3 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setPlaybackSpeed", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i6 = 3;
            bVar3.o(new h3.b() { // from class: r3.y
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
                    switch (i6) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        b bVar4 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.play", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i7 = 4;
            bVar4.o(new h3.b() { // from class: r3.y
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
                    switch (i7) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        b bVar5 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.pause", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i8 = 5;
            bVar5.o(new h3.b() { // from class: r3.y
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
                    switch (i8) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        b bVar6 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.seekTo", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i9 = 6;
            bVar6.o(new h3.b() { // from class: r3.y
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
                    switch (i9) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        b bVar7 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getCurrentPosition", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i10 = 7;
            bVar7.o(new h3.b() { // from class: r3.y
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
                    switch (i10) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar7.o(null);
        }
        b bVar8 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getBufferedPosition", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i11 = 8;
            bVar8.o(new h3.b() { // from class: r3.y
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
                    switch (i11) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar8.o(null);
        }
        b bVar9 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getAudioTracks", strConcat), a(), (g) null);
        if (wVar != null) {
            final int i12 = 9;
            bVar9.o(new h3.b() { // from class: r3.y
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
                    switch (i12) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        } else {
            bVar9.o(null);
        }
        b bVar10 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.selectAudioTrack", strConcat), a(), (g) null);
        if (wVar == null) {
            bVar10.o(null);
        } else {
            final int i13 = 0;
            bVar10.o(new h3.b() { // from class: r3.y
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
                    switch (i13) {
                        case 0:
                            A a4 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((w) a4).d(jLongValue, ((Long) obj3).longValue());
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            A a5 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((w) a5).e(((Boolean) obj4).booleanValue());
                                listQ2 = d.h(null);
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            A a6 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a6).g(((Double) obj5).doubleValue());
                                listQ3 = d.h(null);
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            A a7 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.Double");
                            try {
                                ((w) a7).f(((Double) obj6).doubleValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            try {
                                e eVar = (e) ((w) wVar).f8363e;
                                eVar.getClass();
                                E e5 = (E) eVar;
                                e5.N();
                                e5.K(1, true);
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            try {
                                e eVar2 = (e) ((w) wVar).f8363e;
                                eVar2.getClass();
                                E e6 = (E) eVar2;
                                e6.N();
                                e6.K(1, false);
                                listQ6 = d.h(null);
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            A a8 = wVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj).get(0);
                            i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj7).longValue();
                            try {
                                e eVar3 = (e) ((w) a8).f8363e;
                                eVar3.getClass();
                                eVar3.i(jLongValue2, ((E) eVar3).o());
                                listQ7 = d.h(null);
                            } catch (Throwable th7) {
                                listQ7 = p100x3.f.q(new String[]{th7.getClass().getSimpleName(), th7.toString(), j.l("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7))});
                            }
                            jVar.V(listQ7);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            try {
                                listQ8 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).q()));
                            } catch (Throwable th8) {
                                listQ8 = p100x3.f.q(new String[]{th8.getClass().getSimpleName(), th8.toString(), j.l("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8))});
                            }
                            jVar.V(listQ8);
                            break;
                        case 8:
                            try {
                                listQ9 = d.h(Long.valueOf(((E) ((w) wVar).f8363e).k()));
                            } catch (Throwable th9) {
                                listQ9 = p100x3.f.q(new String[]{th9.getClass().getSimpleName(), th9.toString(), j.l("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9))});
                            }
                            jVar.V(listQ9);
                            break;
                        default:
                            try {
                                listQ10 = d.h(((w) wVar).c());
                            } catch (Throwable th10) {
                                listQ10 = p100x3.f.q(new String[]{th10.getClass().getSimpleName(), th10.toString(), j.l("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10))});
                            }
                            jVar.V(listQ10);
                            break;
                    }
                }
            });
        }
    }
}
