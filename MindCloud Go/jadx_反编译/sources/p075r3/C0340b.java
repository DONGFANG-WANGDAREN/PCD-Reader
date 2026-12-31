package p075r3;

import A2.j;
import B2.b;
import K3.i;
import L1.g;
import Q2.a;
import android.util.Log;
import android.util.LongSparseArray;
import h3.l;
import java.util.List;
import p092v3.d;
import p093w.k;
import p097w3.f;

/* JADX INFO: renamed from: r3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0340b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0340b f8312a = new C0340b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f8313b = k.h(new a(4));

    public static l a() {
        return (l) f8313b.getValue();
    }

    public static void b(h3.f fVar, final C c5) {
        i.e(fVar, "binaryMessenger");
        b bVar = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.initialize", ""), a(), (g) null);
        if (c5 != null) {
            final int i4 = 0;
            bVar.o(new h3.b() { // from class: r3.a
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i4) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray = ((C) c5).f8307k;
                                for (int i5 = 0; i5 < longSparseArray.size(); i5++) {
                                    ((w) longSparseArray.valueAt(i5)).b();
                                }
                                longSparseArray.clear();
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0341c interfaceC0341c = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ2 = d.h(Long.valueOf(((C) interfaceC0341c).a((f) obj2)));
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0341c interfaceC0341c2 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ3 = d.h(((C) interfaceC0341c2).b((f) obj3));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0341c interfaceC0341c3 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C) interfaceC0341c3).c(((Long) obj4).longValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0341c interfaceC0341c4 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C) interfaceC0341c4).f8309m.f3078a = ((Boolean) obj5).booleanValue();
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            InterfaceC0341c interfaceC0341c5 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj6 = list.get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listQ6 = d.h(((C) interfaceC0341c5).d((String) obj6, (String) list.get(1)));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        b bVar2 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForPlatformView", ""), a(), (g) null);
        if (c5 != null) {
            final int i5 = 1;
            bVar2.o(new h3.b() { // from class: r3.a
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i5) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray = ((C) c5).f8307k;
                                for (int i6 = 0; i6 < longSparseArray.size(); i6++) {
                                    ((w) longSparseArray.valueAt(i6)).b();
                                }
                                longSparseArray.clear();
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0341c interfaceC0341c = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ2 = d.h(Long.valueOf(((C) interfaceC0341c).a((f) obj2)));
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0341c interfaceC0341c2 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ3 = d.h(((C) interfaceC0341c2).b((f) obj3));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0341c interfaceC0341c3 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C) interfaceC0341c3).c(((Long) obj4).longValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0341c interfaceC0341c4 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C) interfaceC0341c4).f8309m.f3078a = ((Boolean) obj5).booleanValue();
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            InterfaceC0341c interfaceC0341c5 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj6 = list.get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listQ6 = d.h(((C) interfaceC0341c5).d((String) obj6, (String) list.get(1)));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        b bVar3 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForTextureView", ""), a(), (g) null);
        if (c5 != null) {
            final int i6 = 2;
            bVar3.o(new h3.b() { // from class: r3.a
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i6) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray = ((C) c5).f8307k;
                                for (int i7 = 0; i7 < longSparseArray.size(); i7++) {
                                    ((w) longSparseArray.valueAt(i7)).b();
                                }
                                longSparseArray.clear();
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0341c interfaceC0341c = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ2 = d.h(Long.valueOf(((C) interfaceC0341c).a((f) obj2)));
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0341c interfaceC0341c2 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ3 = d.h(((C) interfaceC0341c2).b((f) obj3));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0341c interfaceC0341c3 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C) interfaceC0341c3).c(((Long) obj4).longValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0341c interfaceC0341c4 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C) interfaceC0341c4).f8309m.f3078a = ((Boolean) obj5).booleanValue();
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            InterfaceC0341c interfaceC0341c5 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj6 = list.get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listQ6 = d.h(((C) interfaceC0341c5).d((String) obj6, (String) list.get(1)));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        b bVar4 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.dispose", ""), a(), (g) null);
        if (c5 != null) {
            final int i7 = 3;
            bVar4.o(new h3.b() { // from class: r3.a
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i7) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray = ((C) c5).f8307k;
                                for (int i8 = 0; i8 < longSparseArray.size(); i8++) {
                                    ((w) longSparseArray.valueAt(i8)).b();
                                }
                                longSparseArray.clear();
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0341c interfaceC0341c = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ2 = d.h(Long.valueOf(((C) interfaceC0341c).a((f) obj2)));
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0341c interfaceC0341c2 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ3 = d.h(((C) interfaceC0341c2).b((f) obj3));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0341c interfaceC0341c3 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C) interfaceC0341c3).c(((Long) obj4).longValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0341c interfaceC0341c4 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C) interfaceC0341c4).f8309m.f3078a = ((Boolean) obj5).booleanValue();
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            InterfaceC0341c interfaceC0341c5 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj6 = list.get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listQ6 = d.h(((C) interfaceC0341c5).d((String) obj6, (String) list.get(1)));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        b bVar5 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.setMixWithOthers", ""), a(), (g) null);
        if (c5 != null) {
            final int i8 = 4;
            bVar5.o(new h3.b() { // from class: r3.a
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i8) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray = ((C) c5).f8307k;
                                for (int i9 = 0; i9 < longSparseArray.size(); i9++) {
                                    ((w) longSparseArray.valueAt(i9)).b();
                                }
                                longSparseArray.clear();
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0341c interfaceC0341c = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ2 = d.h(Long.valueOf(((C) interfaceC0341c).a((f) obj2)));
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0341c interfaceC0341c2 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ3 = d.h(((C) interfaceC0341c2).b((f) obj3));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0341c interfaceC0341c3 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C) interfaceC0341c3).c(((Long) obj4).longValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0341c interfaceC0341c4 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C) interfaceC0341c4).f8309m.f3078a = ((Boolean) obj5).booleanValue();
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            InterfaceC0341c interfaceC0341c5 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj6 = list.get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listQ6 = d.h(((C) interfaceC0341c5).d((String) obj6, (String) list.get(1)));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        b bVar6 = new b(fVar, j.k("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.getLookupKeyForAsset", ""), a(), (g) null);
        if (c5 == null) {
            bVar6.o(null);
        } else {
            final int i9 = 5;
            bVar6.o(new h3.b() { // from class: r3.a
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listQ;
                    List listQ2;
                    List listQ3;
                    List listQ4;
                    List listQ5;
                    List listQ6;
                    switch (i9) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray = ((C) c5).f8307k;
                                for (int i10 = 0; i10 < longSparseArray.size(); i10++) {
                                    ((w) longSparseArray.valueAt(i10)).b();
                                }
                                longSparseArray.clear();
                                listQ = d.h(null);
                            } catch (Throwable th) {
                                listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                            }
                            jVar.V(listQ);
                            break;
                        case 1:
                            InterfaceC0341c interfaceC0341c = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ2 = d.h(Long.valueOf(((C) interfaceC0341c).a((f) obj2)));
                            } catch (Throwable th2) {
                                listQ2 = p100x3.f.q(new String[]{th2.getClass().getSimpleName(), th2.toString(), j.l("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2))});
                            }
                            jVar.V(listQ2);
                            break;
                        case 2:
                            InterfaceC0341c interfaceC0341c2 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                listQ3 = d.h(((C) interfaceC0341c2).b((f) obj3));
                            } catch (Throwable th3) {
                                listQ3 = p100x3.f.q(new String[]{th3.getClass().getSimpleName(), th3.toString(), j.l("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3))});
                            }
                            jVar.V(listQ3);
                            break;
                        case 3:
                            InterfaceC0341c interfaceC0341c3 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C) interfaceC0341c3).c(((Long) obj4).longValue());
                                listQ4 = d.h(null);
                            } catch (Throwable th4) {
                                listQ4 = p100x3.f.q(new String[]{th4.getClass().getSimpleName(), th4.toString(), j.l("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4))});
                            }
                            jVar.V(listQ4);
                            break;
                        case 4:
                            InterfaceC0341c interfaceC0341c4 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C) interfaceC0341c4).f8309m.f3078a = ((Boolean) obj5).booleanValue();
                                listQ5 = d.h(null);
                            } catch (Throwable th5) {
                                listQ5 = p100x3.f.q(new String[]{th5.getClass().getSimpleName(), th5.toString(), j.l("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5))});
                            }
                            jVar.V(listQ5);
                            break;
                        default:
                            InterfaceC0341c interfaceC0341c5 = c5;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj6 = list.get(0);
                            i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listQ6 = d.h(((C) interfaceC0341c5).d((String) obj6, (String) list.get(1)));
                            } catch (Throwable th6) {
                                listQ6 = p100x3.f.q(new String[]{th6.getClass().getSimpleName(), th6.toString(), j.l("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6))});
                            }
                            jVar.V(listQ6);
                            break;
                    }
                }
            });
        }
    }
}
