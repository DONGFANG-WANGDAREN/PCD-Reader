package p056n3;

import A2.j;
import B2.b;
import K3.i;
import L1.g;
import Q2.a;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.util.Log;
import h3.l;
import java.util.List;
import p019e.c;
import p019e.d;
import p019e.e;
import p042k.W0;
import p093w.k;
import p097w3.f;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ h f7611a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f7612b = k.h(new a(2));

    public static void a(h3.f fVar, final q qVar) {
        i.e(fVar, "binaryMessenger");
        g gVarC = fVar.c(new h3.k());
        String strK = j.k("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickImages", "");
        f fVar2 = f7612b;
        b bVar = new b(fVar, strK, (l) fVar2.getValue(), gVarC);
        if (qVar != null) {
            final int i4 = 0;
            bVar.o(new h3.b() { // from class: n3.f
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List listQ;
                    switch (i4) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            r rVar = (r) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj4;
                            g gVar = new g(jVar, 2);
                            W0 w4 = ((q) qVar).f7637l;
                            o oVar = (w4 == null || ((Activity) w4.f7004l) == null) ? null : (o) w4.f7005m;
                            if (oVar == null) {
                                V.i.b(gVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity = oVar.f7625l;
                                t tVar = uVar.f7646b;
                                if (tVar != null) {
                                    oVar.f7631s = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z4 = eVar.f7604a;
                                boolean z5 = eVar.f7605b;
                                d dVar = d.f5020a;
                                c cVar = c.f5019a;
                                int pickImagesMaxLimit = Integer.MAX_VALUE;
                                p019e.b bVar2 = p019e.b.f5018a;
                                if (z4) {
                                    int iW = d4.a.w(eVar);
                                    if (!oVar.m(rVar, null, gVar)) {
                                        o.c(gVar);
                                    } else {
                                        if (z5) {
                                            p019e.a aVar = new p019e.a(iW);
                                            int i5 = Build.VERSION.SDK_INT;
                                            if (i5 >= 33 || (i5 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i6 = pickImagesMaxLimit;
                                            p011c0.k kVar = new p011c0.k();
                                            kVar.f4442l = cVar;
                                            if (i5 >= 33 || (i5 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar.f4442l = dVar;
                                            kVar.f4441k = i6;
                                            kVar.f4443m = bVar2;
                                            intent2 = aVar.h0(activity, kVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f7645a.ordinal();
                                    if (iOrdinal == 0) {
                                        R2.b bVar3 = oVar.f7627o;
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else if (oVar.l() && k2.a.h(bVar3.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar3.f1722a, new String[]{"android.permission.CAMERA"}, 2345);
                                        } else {
                                            oVar.j();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else {
                                            if (z5) {
                                                p019e.g gVar2 = new p019e.g();
                                                int i7 = Build.VERSION.SDK_INT;
                                                if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i8 = pickImagesMaxLimit;
                                                p011c0.k kVar2 = new p011c0.k();
                                                kVar2.f4442l = cVar;
                                                if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar2.f4442l = dVar;
                                                kVar2.f4441k = i8;
                                                kVar2.f4443m = bVar2;
                                                intent = gVar2.h0(activity, kVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj7;
                            g gVar3 = new g(jVar, 0);
                            W0 w5 = ((q) qVar).f7637l;
                            o oVar2 = (w5 == null || ((Activity) w5.f7004l) == null) ? null : (o) w5.f7005m;
                            if (oVar2 == null) {
                                V.i.b(gVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity2 = oVar2.f7625l;
                                t tVar2 = uVar2.f7646b;
                                if (tVar2 != null) {
                                    oVar2.f7631s = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z6 = eVar2.f7604a;
                                boolean z7 = eVar2.f7605b;
                                e eVar3 = e.f5021a;
                                c cVar2 = c.f5019a;
                                int pickImagesMaxLimit2 = Integer.MAX_VALUE;
                                p019e.b bVar4 = p019e.b.f5018a;
                                if (z6) {
                                    int iW2 = d4.a.w(eVar2);
                                    if (!oVar2.m(null, wVar, gVar3)) {
                                        o.c(gVar3);
                                    } else {
                                        if (z7) {
                                            p019e.a aVar2 = new p019e.a(iW2);
                                            int i9 = Build.VERSION.SDK_INT;
                                            if (i9 >= 33 || (i9 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i10 = pickImagesMaxLimit2;
                                            p011c0.k kVar3 = new p011c0.k();
                                            kVar3.f4442l = cVar2;
                                            if (i9 >= 33 || (i9 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar3.f4442l = eVar3;
                                            kVar3.f4441k = i10;
                                            kVar3.f4443m = bVar4;
                                            intent4 = aVar2.h0(activity2, kVar3);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                    }
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f7645a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        R2.b bVar5 = oVar2.f7627o;
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else if (oVar2.l() && k2.a.h(bVar5.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar5.f1722a, new String[]{"android.permission.CAMERA"}, 2355);
                                        } else {
                                            oVar2.k();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else {
                                            if (z7) {
                                                p019e.g gVar4 = new p019e.g();
                                                int i11 = Build.VERSION.SDK_INT;
                                                if (i11 >= 33 || (i11 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i12 = pickImagesMaxLimit2;
                                                p011c0.k kVar4 = new p011c0.k();
                                                kVar4.f4442l = cVar2;
                                                if (i11 >= 33 || (i11 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar4.f4442l = eVar3;
                                                kVar4.f4441k = i12;
                                                kVar4.f4443m = bVar4;
                                                intent3 = gVar4.h0(activity2, kVar4);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj8 = list3.get(0);
                            i.c(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            s sVar = (s) obj8;
                            Object obj9 = list3.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar4 = (e) obj9;
                            g gVar5 = new g(jVar, 1);
                            W0 w6 = ((q) qVar).f7637l;
                            o oVar3 = (w6 == null || ((Activity) w6.f7004l) == null) ? null : (o) w6.f7005m;
                            if (oVar3 == null) {
                                V.i.b(gVar5, new d("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!oVar3.m(sVar.f7641a, null, gVar5)) {
                                o.c(gVar5);
                            } else {
                                Activity activity3 = oVar3.f7625l;
                                boolean z8 = eVar4.f7605b;
                                boolean z9 = eVar4.f7604a;
                                if (z8) {
                                    p019e.b bVar6 = p019e.b.f5018a;
                                    int pickImagesMaxLimit3 = Integer.MAX_VALUE;
                                    c cVar3 = c.f5019a;
                                    if (z9) {
                                        p019e.a aVar3 = new p019e.a(d4.a.w(eVar4));
                                        int i13 = Build.VERSION.SDK_INT;
                                        if (i13 >= 33 || (i13 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar5 = new p011c0.k();
                                        kVar5.f4442l = cVar3;
                                        if (i13 >= 33 || (i13 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar5.f4442l = cVar3;
                                        kVar5.f4441k = pickImagesMaxLimit3;
                                        kVar5.f4443m = bVar6;
                                        intent5 = aVar3.h0(activity3, kVar5);
                                    } else {
                                        p019e.g gVar6 = new p019e.g();
                                        int i14 = Build.VERSION.SDK_INT;
                                        if (i14 >= 33 || (i14 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar6 = new p011c0.k();
                                        kVar6.f4442l = cVar3;
                                        if (i14 >= 33 || (i14 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar6.f4442l = cVar3;
                                        kVar6.f4441k = pickImagesMaxLimit3;
                                        kVar6.f4443m = bVar6;
                                        intent5 = gVar6.h0(activity3, kVar6);
                                    }
                                } else {
                                    intent5 = new Intent("android.intent.action.GET_CONTENT");
                                    intent5.setType("*/*");
                                    intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", z9);
                                }
                                activity3.startActivityForResult(intent5, 2347);
                            }
                            break;
                        default:
                            try {
                                listQ = p092v3.d.h(((q) qVar).a());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof d) {
                                    d dVar2 = th;
                                    listQ = p100x3.f.q(new Object[]{dVar2.f7602k, dVar2.f7603l, null});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        b bVar2 = new b(fVar, j.k("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickVideos", ""), (l) fVar2.getValue(), gVarC);
        if (qVar != null) {
            final int i5 = 1;
            bVar2.o(new h3.b() { // from class: n3.f
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List listQ;
                    switch (i5) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            r rVar = (r) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj4;
                            g gVar = new g(jVar, 2);
                            W0 w4 = ((q) qVar).f7637l;
                            o oVar = (w4 == null || ((Activity) w4.f7004l) == null) ? null : (o) w4.f7005m;
                            if (oVar == null) {
                                V.i.b(gVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity = oVar.f7625l;
                                t tVar = uVar.f7646b;
                                if (tVar != null) {
                                    oVar.f7631s = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z4 = eVar.f7604a;
                                boolean z5 = eVar.f7605b;
                                d dVar = d.f5020a;
                                c cVar = c.f5019a;
                                int pickImagesMaxLimit = Integer.MAX_VALUE;
                                p019e.b bVar3 = p019e.b.f5018a;
                                if (z4) {
                                    int iW = d4.a.w(eVar);
                                    if (!oVar.m(rVar, null, gVar)) {
                                        o.c(gVar);
                                    } else {
                                        if (z5) {
                                            p019e.a aVar = new p019e.a(iW);
                                            int i6 = Build.VERSION.SDK_INT;
                                            if (i6 >= 33 || (i6 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i7 = pickImagesMaxLimit;
                                            p011c0.k kVar = new p011c0.k();
                                            kVar.f4442l = cVar;
                                            if (i6 >= 33 || (i6 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar.f4442l = dVar;
                                            kVar.f4441k = i7;
                                            kVar.f4443m = bVar3;
                                            intent2 = aVar.h0(activity, kVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f7645a.ordinal();
                                    if (iOrdinal == 0) {
                                        R2.b bVar4 = oVar.f7627o;
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else if (oVar.l() && k2.a.h(bVar4.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar4.f1722a, new String[]{"android.permission.CAMERA"}, 2345);
                                        } else {
                                            oVar.j();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else {
                                            if (z5) {
                                                p019e.g gVar2 = new p019e.g();
                                                int i8 = Build.VERSION.SDK_INT;
                                                if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i9 = pickImagesMaxLimit;
                                                p011c0.k kVar2 = new p011c0.k();
                                                kVar2.f4442l = cVar;
                                                if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar2.f4442l = dVar;
                                                kVar2.f4441k = i9;
                                                kVar2.f4443m = bVar3;
                                                intent = gVar2.h0(activity, kVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj7;
                            g gVar3 = new g(jVar, 0);
                            W0 w5 = ((q) qVar).f7637l;
                            o oVar2 = (w5 == null || ((Activity) w5.f7004l) == null) ? null : (o) w5.f7005m;
                            if (oVar2 == null) {
                                V.i.b(gVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity2 = oVar2.f7625l;
                                t tVar2 = uVar2.f7646b;
                                if (tVar2 != null) {
                                    oVar2.f7631s = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z6 = eVar2.f7604a;
                                boolean z7 = eVar2.f7605b;
                                e eVar3 = e.f5021a;
                                c cVar2 = c.f5019a;
                                int pickImagesMaxLimit2 = Integer.MAX_VALUE;
                                p019e.b bVar5 = p019e.b.f5018a;
                                if (z6) {
                                    int iW2 = d4.a.w(eVar2);
                                    if (!oVar2.m(null, wVar, gVar3)) {
                                        o.c(gVar3);
                                    } else {
                                        if (z7) {
                                            p019e.a aVar2 = new p019e.a(iW2);
                                            int i10 = Build.VERSION.SDK_INT;
                                            if (i10 >= 33 || (i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i11 = pickImagesMaxLimit2;
                                            p011c0.k kVar3 = new p011c0.k();
                                            kVar3.f4442l = cVar2;
                                            if (i10 >= 33 || (i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar3.f4442l = eVar3;
                                            kVar3.f4441k = i11;
                                            kVar3.f4443m = bVar5;
                                            intent4 = aVar2.h0(activity2, kVar3);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                    }
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f7645a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        R2.b bVar6 = oVar2.f7627o;
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else if (oVar2.l() && k2.a.h(bVar6.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar6.f1722a, new String[]{"android.permission.CAMERA"}, 2355);
                                        } else {
                                            oVar2.k();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else {
                                            if (z7) {
                                                p019e.g gVar4 = new p019e.g();
                                                int i12 = Build.VERSION.SDK_INT;
                                                if (i12 >= 33 || (i12 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i13 = pickImagesMaxLimit2;
                                                p011c0.k kVar4 = new p011c0.k();
                                                kVar4.f4442l = cVar2;
                                                if (i12 >= 33 || (i12 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar4.f4442l = eVar3;
                                                kVar4.f4441k = i13;
                                                kVar4.f4443m = bVar5;
                                                intent3 = gVar4.h0(activity2, kVar4);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj8 = list3.get(0);
                            i.c(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            s sVar = (s) obj8;
                            Object obj9 = list3.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar4 = (e) obj9;
                            g gVar5 = new g(jVar, 1);
                            W0 w6 = ((q) qVar).f7637l;
                            o oVar3 = (w6 == null || ((Activity) w6.f7004l) == null) ? null : (o) w6.f7005m;
                            if (oVar3 == null) {
                                V.i.b(gVar5, new d("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!oVar3.m(sVar.f7641a, null, gVar5)) {
                                o.c(gVar5);
                            } else {
                                Activity activity3 = oVar3.f7625l;
                                boolean z8 = eVar4.f7605b;
                                boolean z9 = eVar4.f7604a;
                                if (z8) {
                                    p019e.b bVar7 = p019e.b.f5018a;
                                    int pickImagesMaxLimit3 = Integer.MAX_VALUE;
                                    c cVar3 = c.f5019a;
                                    if (z9) {
                                        p019e.a aVar3 = new p019e.a(d4.a.w(eVar4));
                                        int i14 = Build.VERSION.SDK_INT;
                                        if (i14 >= 33 || (i14 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar5 = new p011c0.k();
                                        kVar5.f4442l = cVar3;
                                        if (i14 >= 33 || (i14 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar5.f4442l = cVar3;
                                        kVar5.f4441k = pickImagesMaxLimit3;
                                        kVar5.f4443m = bVar7;
                                        intent5 = aVar3.h0(activity3, kVar5);
                                    } else {
                                        p019e.g gVar6 = new p019e.g();
                                        int i15 = Build.VERSION.SDK_INT;
                                        if (i15 >= 33 || (i15 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar6 = new p011c0.k();
                                        kVar6.f4442l = cVar3;
                                        if (i15 >= 33 || (i15 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar6.f4442l = cVar3;
                                        kVar6.f4441k = pickImagesMaxLimit3;
                                        kVar6.f4443m = bVar7;
                                        intent5 = gVar6.h0(activity3, kVar6);
                                    }
                                } else {
                                    intent5 = new Intent("android.intent.action.GET_CONTENT");
                                    intent5.setType("*/*");
                                    intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", z9);
                                }
                                activity3.startActivityForResult(intent5, 2347);
                            }
                            break;
                        default:
                            try {
                                listQ = p092v3.d.h(((q) qVar).a());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof d) {
                                    d dVar2 = th;
                                    listQ = p100x3.f.q(new Object[]{dVar2.f7602k, dVar2.f7603l, null});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        b bVar3 = new b(fVar, j.k("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickMedia", ""), (l) fVar2.getValue(), (g) null);
        if (qVar != null) {
            final int i6 = 2;
            bVar3.o(new h3.b() { // from class: n3.f
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List listQ;
                    switch (i6) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            r rVar = (r) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj4;
                            g gVar = new g(jVar, 2);
                            W0 w4 = ((q) qVar).f7637l;
                            o oVar = (w4 == null || ((Activity) w4.f7004l) == null) ? null : (o) w4.f7005m;
                            if (oVar == null) {
                                V.i.b(gVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity = oVar.f7625l;
                                t tVar = uVar.f7646b;
                                if (tVar != null) {
                                    oVar.f7631s = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z4 = eVar.f7604a;
                                boolean z5 = eVar.f7605b;
                                d dVar = d.f5020a;
                                c cVar = c.f5019a;
                                int pickImagesMaxLimit = Integer.MAX_VALUE;
                                p019e.b bVar4 = p019e.b.f5018a;
                                if (z4) {
                                    int iW = d4.a.w(eVar);
                                    if (!oVar.m(rVar, null, gVar)) {
                                        o.c(gVar);
                                    } else {
                                        if (z5) {
                                            p019e.a aVar = new p019e.a(iW);
                                            int i7 = Build.VERSION.SDK_INT;
                                            if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i8 = pickImagesMaxLimit;
                                            p011c0.k kVar = new p011c0.k();
                                            kVar.f4442l = cVar;
                                            if (i7 >= 33 || (i7 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar.f4442l = dVar;
                                            kVar.f4441k = i8;
                                            kVar.f4443m = bVar4;
                                            intent2 = aVar.h0(activity, kVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f7645a.ordinal();
                                    if (iOrdinal == 0) {
                                        R2.b bVar5 = oVar.f7627o;
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else if (oVar.l() && k2.a.h(bVar5.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar5.f1722a, new String[]{"android.permission.CAMERA"}, 2345);
                                        } else {
                                            oVar.j();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else {
                                            if (z5) {
                                                p019e.g gVar2 = new p019e.g();
                                                int i9 = Build.VERSION.SDK_INT;
                                                if (i9 >= 33 || (i9 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i10 = pickImagesMaxLimit;
                                                p011c0.k kVar2 = new p011c0.k();
                                                kVar2.f4442l = cVar;
                                                if (i9 >= 33 || (i9 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar2.f4442l = dVar;
                                                kVar2.f4441k = i10;
                                                kVar2.f4443m = bVar4;
                                                intent = gVar2.h0(activity, kVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj7;
                            g gVar3 = new g(jVar, 0);
                            W0 w5 = ((q) qVar).f7637l;
                            o oVar2 = (w5 == null || ((Activity) w5.f7004l) == null) ? null : (o) w5.f7005m;
                            if (oVar2 == null) {
                                V.i.b(gVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity2 = oVar2.f7625l;
                                t tVar2 = uVar2.f7646b;
                                if (tVar2 != null) {
                                    oVar2.f7631s = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z6 = eVar2.f7604a;
                                boolean z7 = eVar2.f7605b;
                                e eVar3 = e.f5021a;
                                c cVar2 = c.f5019a;
                                int pickImagesMaxLimit2 = Integer.MAX_VALUE;
                                p019e.b bVar6 = p019e.b.f5018a;
                                if (z6) {
                                    int iW2 = d4.a.w(eVar2);
                                    if (!oVar2.m(null, wVar, gVar3)) {
                                        o.c(gVar3);
                                    } else {
                                        if (z7) {
                                            p019e.a aVar2 = new p019e.a(iW2);
                                            int i11 = Build.VERSION.SDK_INT;
                                            if (i11 >= 33 || (i11 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i12 = pickImagesMaxLimit2;
                                            p011c0.k kVar3 = new p011c0.k();
                                            kVar3.f4442l = cVar2;
                                            if (i11 >= 33 || (i11 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar3.f4442l = eVar3;
                                            kVar3.f4441k = i12;
                                            kVar3.f4443m = bVar6;
                                            intent4 = aVar2.h0(activity2, kVar3);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                    }
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f7645a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        R2.b bVar7 = oVar2.f7627o;
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else if (oVar2.l() && k2.a.h(bVar7.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar7.f1722a, new String[]{"android.permission.CAMERA"}, 2355);
                                        } else {
                                            oVar2.k();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else {
                                            if (z7) {
                                                p019e.g gVar4 = new p019e.g();
                                                int i13 = Build.VERSION.SDK_INT;
                                                if (i13 >= 33 || (i13 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i14 = pickImagesMaxLimit2;
                                                p011c0.k kVar4 = new p011c0.k();
                                                kVar4.f4442l = cVar2;
                                                if (i13 >= 33 || (i13 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar4.f4442l = eVar3;
                                                kVar4.f4441k = i14;
                                                kVar4.f4443m = bVar6;
                                                intent3 = gVar4.h0(activity2, kVar4);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj8 = list3.get(0);
                            i.c(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            s sVar = (s) obj8;
                            Object obj9 = list3.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar4 = (e) obj9;
                            g gVar5 = new g(jVar, 1);
                            W0 w6 = ((q) qVar).f7637l;
                            o oVar3 = (w6 == null || ((Activity) w6.f7004l) == null) ? null : (o) w6.f7005m;
                            if (oVar3 == null) {
                                V.i.b(gVar5, new d("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!oVar3.m(sVar.f7641a, null, gVar5)) {
                                o.c(gVar5);
                            } else {
                                Activity activity3 = oVar3.f7625l;
                                boolean z8 = eVar4.f7605b;
                                boolean z9 = eVar4.f7604a;
                                if (z8) {
                                    p019e.b bVar8 = p019e.b.f5018a;
                                    int pickImagesMaxLimit3 = Integer.MAX_VALUE;
                                    c cVar3 = c.f5019a;
                                    if (z9) {
                                        p019e.a aVar3 = new p019e.a(d4.a.w(eVar4));
                                        int i15 = Build.VERSION.SDK_INT;
                                        if (i15 >= 33 || (i15 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar5 = new p011c0.k();
                                        kVar5.f4442l = cVar3;
                                        if (i15 >= 33 || (i15 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar5.f4442l = cVar3;
                                        kVar5.f4441k = pickImagesMaxLimit3;
                                        kVar5.f4443m = bVar8;
                                        intent5 = aVar3.h0(activity3, kVar5);
                                    } else {
                                        p019e.g gVar6 = new p019e.g();
                                        int i16 = Build.VERSION.SDK_INT;
                                        if (i16 >= 33 || (i16 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar6 = new p011c0.k();
                                        kVar6.f4442l = cVar3;
                                        if (i16 >= 33 || (i16 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar6.f4442l = cVar3;
                                        kVar6.f4441k = pickImagesMaxLimit3;
                                        kVar6.f4443m = bVar8;
                                        intent5 = gVar6.h0(activity3, kVar6);
                                    }
                                } else {
                                    intent5 = new Intent("android.intent.action.GET_CONTENT");
                                    intent5.setType("*/*");
                                    intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", z9);
                                }
                                activity3.startActivityForResult(intent5, 2347);
                            }
                            break;
                        default:
                            try {
                                listQ = p092v3.d.h(((q) qVar).a());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof d) {
                                    d dVar2 = th;
                                    listQ = p100x3.f.q(new Object[]{dVar2.f7602k, dVar2.f7603l, null});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        b bVar4 = new b(fVar, j.k("dev.flutter.pigeon.image_picker_android.ImagePickerApi.retrieveLostResults", ""), (l) fVar2.getValue(), gVarC);
        if (qVar == null) {
            bVar4.o(null);
        } else {
            final int i7 = 3;
            bVar4.o(new h3.b() { // from class: n3.f
                @Override // h3.b
                public final void c(Object obj, p017d2.j jVar) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List listQ;
                    switch (i7) {
                        case 0:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            i.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj2;
                            Object obj3 = list.get(1);
                            i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            r rVar = (r) obj3;
                            Object obj4 = list.get(2);
                            i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj4;
                            g gVar = new g(jVar, 2);
                            W0 w4 = ((q) qVar).f7637l;
                            o oVar = (w4 == null || ((Activity) w4.f7004l) == null) ? null : (o) w4.f7005m;
                            if (oVar == null) {
                                V.i.b(gVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity = oVar.f7625l;
                                t tVar = uVar.f7646b;
                                if (tVar != null) {
                                    oVar.f7631s = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z4 = eVar.f7604a;
                                boolean z5 = eVar.f7605b;
                                d dVar = d.f5020a;
                                c cVar = c.f5019a;
                                int pickImagesMaxLimit = Integer.MAX_VALUE;
                                p019e.b bVar5 = p019e.b.f5018a;
                                if (z4) {
                                    int iW = d4.a.w(eVar);
                                    if (!oVar.m(rVar, null, gVar)) {
                                        o.c(gVar);
                                    } else {
                                        if (z5) {
                                            p019e.a aVar = new p019e.a(iW);
                                            int i8 = Build.VERSION.SDK_INT;
                                            if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i9 = pickImagesMaxLimit;
                                            p011c0.k kVar = new p011c0.k();
                                            kVar.f4442l = cVar;
                                            if (i8 >= 33 || (i8 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar.f4442l = dVar;
                                            kVar.f4441k = i9;
                                            kVar.f4443m = bVar5;
                                            intent2 = aVar.h0(activity, kVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f7645a.ordinal();
                                    if (iOrdinal == 0) {
                                        R2.b bVar6 = oVar.f7627o;
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else if (oVar.l() && k2.a.h(bVar6.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar6.f1722a, new String[]{"android.permission.CAMERA"}, 2345);
                                        } else {
                                            oVar.j();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        if (!oVar.m(rVar, null, gVar)) {
                                            o.c(gVar);
                                        } else {
                                            if (z5) {
                                                p019e.g gVar2 = new p019e.g();
                                                int i10 = Build.VERSION.SDK_INT;
                                                if (i10 >= 33 || (i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i11 = pickImagesMaxLimit;
                                                p011c0.k kVar2 = new p011c0.k();
                                                kVar2.f4442l = cVar;
                                                if (i10 >= 33 || (i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar2.f4442l = dVar;
                                                kVar2.f4441k = i11;
                                                kVar2.f4443m = bVar5;
                                                intent = gVar2.h0(activity, kVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj5;
                            Object obj6 = list2.get(1);
                            i.c(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj6;
                            Object obj7 = list2.get(2);
                            i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj7;
                            g gVar3 = new g(jVar, 0);
                            W0 w5 = ((q) qVar).f7637l;
                            o oVar2 = (w5 == null || ((Activity) w5.f7004l) == null) ? null : (o) w5.f7005m;
                            if (oVar2 == null) {
                                V.i.b(gVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                Activity activity2 = oVar2.f7625l;
                                t tVar2 = uVar2.f7646b;
                                if (tVar2 != null) {
                                    oVar2.f7631s = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean z6 = eVar2.f7604a;
                                boolean z7 = eVar2.f7605b;
                                e eVar3 = e.f5021a;
                                c cVar2 = c.f5019a;
                                int pickImagesMaxLimit2 = Integer.MAX_VALUE;
                                p019e.b bVar7 = p019e.b.f5018a;
                                if (z6) {
                                    int iW2 = d4.a.w(eVar2);
                                    if (!oVar2.m(null, wVar, gVar3)) {
                                        o.c(gVar3);
                                    } else {
                                        if (z7) {
                                            p019e.a aVar2 = new p019e.a(iW2);
                                            int i12 = Build.VERSION.SDK_INT;
                                            if (i12 >= 33 || (i12 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            }
                                            int i13 = pickImagesMaxLimit2;
                                            p011c0.k kVar3 = new p011c0.k();
                                            kVar3.f4442l = cVar2;
                                            if (i12 >= 33 || (i12 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                MediaStore.getPickImagesMaxLimit();
                                            }
                                            kVar3.f4442l = eVar3;
                                            kVar3.f4441k = i13;
                                            kVar3.f4443m = bVar7;
                                            intent4 = aVar2.h0(activity2, kVar3);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                    }
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f7645a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        R2.b bVar8 = oVar2.f7627o;
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else if (oVar2.l() && k2.a.h(bVar8.f1722a, "android.permission.CAMERA") != 0) {
                                            k2.a.E(bVar8.f1722a, new String[]{"android.permission.CAMERA"}, 2355);
                                        } else {
                                            oVar2.k();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        if (!oVar2.m(null, wVar, gVar3)) {
                                            o.c(gVar3);
                                        } else {
                                            if (z7) {
                                                p019e.g gVar4 = new p019e.g();
                                                int i14 = Build.VERSION.SDK_INT;
                                                if (i14 >= 33 || (i14 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                                }
                                                int i15 = pickImagesMaxLimit2;
                                                p011c0.k kVar4 = new p011c0.k();
                                                kVar4.f4442l = cVar2;
                                                if (i14 >= 33 || (i14 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                                    MediaStore.getPickImagesMaxLimit();
                                                }
                                                kVar4.f4442l = eVar3;
                                                kVar4.f4441k = i15;
                                                kVar4.f4443m = bVar7;
                                                intent3 = gVar4.h0(activity2, kVar4);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj8 = list3.get(0);
                            i.c(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            s sVar = (s) obj8;
                            Object obj9 = list3.get(1);
                            i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar4 = (e) obj9;
                            g gVar5 = new g(jVar, 1);
                            W0 w6 = ((q) qVar).f7637l;
                            o oVar3 = (w6 == null || ((Activity) w6.f7004l) == null) ? null : (o) w6.f7005m;
                            if (oVar3 == null) {
                                V.i.b(gVar5, new d("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!oVar3.m(sVar.f7641a, null, gVar5)) {
                                o.c(gVar5);
                            } else {
                                Activity activity3 = oVar3.f7625l;
                                boolean z8 = eVar4.f7605b;
                                boolean z9 = eVar4.f7604a;
                                if (z8) {
                                    p019e.b bVar9 = p019e.b.f5018a;
                                    int pickImagesMaxLimit3 = Integer.MAX_VALUE;
                                    c cVar3 = c.f5019a;
                                    if (z9) {
                                        p019e.a aVar3 = new p019e.a(d4.a.w(eVar4));
                                        int i16 = Build.VERSION.SDK_INT;
                                        if (i16 >= 33 || (i16 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar5 = new p011c0.k();
                                        kVar5.f4442l = cVar3;
                                        if (i16 >= 33 || (i16 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar5.f4442l = cVar3;
                                        kVar5.f4441k = pickImagesMaxLimit3;
                                        kVar5.f4443m = bVar9;
                                        intent5 = aVar3.h0(activity3, kVar5);
                                    } else {
                                        p019e.g gVar6 = new p019e.g();
                                        int i17 = Build.VERSION.SDK_INT;
                                        if (i17 >= 33 || (i17 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                        }
                                        p011c0.k kVar6 = new p011c0.k();
                                        kVar6.f4442l = cVar3;
                                        if (i17 >= 33 || (i17 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                                            MediaStore.getPickImagesMaxLimit();
                                        }
                                        kVar6.f4442l = cVar3;
                                        kVar6.f4441k = pickImagesMaxLimit3;
                                        kVar6.f4443m = bVar9;
                                        intent5 = gVar6.h0(activity3, kVar6);
                                    }
                                } else {
                                    intent5 = new Intent("android.intent.action.GET_CONTENT");
                                    intent5.setType("*/*");
                                    intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", z9);
                                }
                                activity3.startActivityForResult(intent5, 2347);
                            }
                            break;
                        default:
                            try {
                                listQ = p092v3.d.h(((q) qVar).a());
                                break;
                            } catch (Throwable th) {
                                if (th instanceof d) {
                                    d dVar2 = th;
                                    listQ = p100x3.f.q(new Object[]{dVar2.f7602k, dVar2.f7603l, null});
                                } else {
                                    listQ = p100x3.f.q(new String[]{th.getClass().getSimpleName(), th.toString(), j.l("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th))});
                                }
                            }
                            jVar.V(listQ);
                            break;
                    }
                }
            });
        }
    }
}
