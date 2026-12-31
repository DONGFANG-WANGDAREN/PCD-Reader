package defpackage;

import A2.j;
import B2.b;
import K3.i;
import L1.g;
import Q2.a;
import R2.c;
import android.app.Activity;
import h3.l;
import java.util.List;
import p092v3.d;
import p093w.k;
import p097w3.f;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d f4702a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f4703b = k.h(new a(1));

    public static void a(d dVar, h3.f fVar, final c cVar) {
        dVar.getClass();
        i.e(fVar, "binaryMessenger");
        String strConcat = "".length() > 0 ? ".".concat("") : "";
        String strK = j.k("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.toggle", strConcat);
        f fVar2 = f4703b;
        b bVar = new b(fVar, strK, (l) fVar2.getValue(), (g) null);
        if (cVar != null) {
            final int i4 = 0;
            bVar.o(new h3.b() { // from class: c
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listA;
                    List listA2;
                    switch (i4) {
                        case 0:
                            e eVar = cVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type <root>.ToggleMessage");
                            try {
                                ((R2.c) eVar).a((b) obj2);
                                listA = d.h(null);
                                break;
                            } catch (Throwable th) {
                                listA = d4.a.a(th);
                            }
                            jVar.V(listA);
                            return;
                        default:
                            try {
                                R2.b bVar2 = ((R2.c) cVar).f1723k;
                                i.b(bVar2);
                                Activity activity = bVar2.f1722a;
                                if (activity == null) {
                                    throw new R2.a();
                                }
                                i.b(activity);
                                listA2 = d.h(new a(Boolean.valueOf((activity.getWindow().getAttributes().flags & 128) != 0)));
                                jVar.V(listA2);
                                return;
                            } catch (Throwable th2) {
                                listA2 = d4.a.a(th2);
                            }
                            break;
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        b bVar2 = new b(fVar, j.k("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.isEnabled", strConcat), (l) fVar2.getValue(), (g) null);
        if (cVar == null) {
            bVar2.o(null);
        } else {
            final int i5 = 1;
            bVar2.o(new h3.b() { // from class: c
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    List listA;
                    List listA2;
                    switch (i5) {
                        case 0:
                            e eVar = cVar;
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            i.c(obj2, "null cannot be cast to non-null type <root>.ToggleMessage");
                            try {
                                ((R2.c) eVar).a((b) obj2);
                                listA = d.h(null);
                                break;
                            } catch (Throwable th) {
                                listA = d4.a.a(th);
                            }
                            jVar.V(listA);
                            return;
                        default:
                            try {
                                R2.b bVar3 = ((R2.c) cVar).f1723k;
                                i.b(bVar3);
                                Activity activity = bVar3.f1722a;
                                if (activity == null) {
                                    throw new R2.a();
                                }
                                i.b(activity);
                                listA2 = d.h(new a(Boolean.valueOf((activity.getWindow().getAttributes().flags & 128) != 0)));
                                jVar.V(listA2);
                                return;
                            } catch (Throwable th2) {
                                listA2 = d4.a.a(th2);
                            }
                            break;
                    }
                }
            });
        }
    }
}
