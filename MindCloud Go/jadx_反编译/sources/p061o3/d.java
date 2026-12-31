package p061o3;

import L1.g;
import V.i;
import android.content.Context;
import android.util.Log;
import h3.f;
import h3.k;
import java.io.File;
import java.util.ArrayList;
import p017d2.j;
import p018d3.a;
import p018d3.b;

/* JADX INFO: loaded from: classes.dex */
public class d implements b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f7795k;

    public static void b(f fVar, final d dVar) {
        g gVarC = fVar.c(new k());
        b bVar = b.d;
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", bVar, gVarC);
        if (dVar != null) {
            final int i4 = 0;
            bVar2.o(new h3.b(dVar) { // from class: o3.a

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ d f7792l;

                {
                    this.f7792l = dVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i4) {
                        case 0:
                            d dVar2 = this.f7792l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.f7795k.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = i.N(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            d dVar3 = this.f7792l;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.f7795k;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = i.N(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            d dVar4 = this.f7792l;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.f7795k;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = i.N(th3);
                            }
                            jVar.V(arrayList3);
                            break;
                        case 3:
                            d dVar5 = this.f7792l;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.f7795k.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = i.N(th4);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 4:
                            d dVar6 = this.f7792l;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.f7795k.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = i.N(th5);
                            }
                            jVar.V(arrayList5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            d dVar7 = this.f7792l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.f7795k.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = i.N(th6);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            d dVar8 = this.f7792l;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = i.N(th7);
                            }
                            jVar.V(arrayList8);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", bVar, gVarC);
        if (dVar != null) {
            final int i5 = 1;
            bVar3.o(new h3.b(dVar) { // from class: o3.a

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ d f7792l;

                {
                    this.f7792l = dVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i5) {
                        case 0:
                            d dVar2 = this.f7792l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.f7795k.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = i.N(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            d dVar3 = this.f7792l;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.f7795k;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = i.N(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            d dVar4 = this.f7792l;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.f7795k;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = i.N(th3);
                            }
                            jVar.V(arrayList3);
                            break;
                        case 3:
                            d dVar5 = this.f7792l;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.f7795k.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = i.N(th4);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 4:
                            d dVar6 = this.f7792l;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.f7795k.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = i.N(th5);
                            }
                            jVar.V(arrayList5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            d dVar7 = this.f7792l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.f7795k.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = i.N(th6);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            d dVar8 = this.f7792l;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = i.N(th7);
                            }
                            jVar.V(arrayList8);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", bVar, gVarC);
        if (dVar != null) {
            final int i6 = 2;
            bVar4.o(new h3.b(dVar) { // from class: o3.a

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ d f7792l;

                {
                    this.f7792l = dVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i6) {
                        case 0:
                            d dVar2 = this.f7792l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.f7795k.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = i.N(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            d dVar3 = this.f7792l;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.f7795k;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = i.N(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            d dVar4 = this.f7792l;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.f7795k;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = i.N(th3);
                            }
                            jVar.V(arrayList3);
                            break;
                        case 3:
                            d dVar5 = this.f7792l;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.f7795k.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = i.N(th4);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 4:
                            d dVar6 = this.f7792l;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.f7795k.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = i.N(th5);
                            }
                            jVar.V(arrayList5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            d dVar7 = this.f7792l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.f7795k.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = i.N(th6);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            d dVar8 = this.f7792l;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = i.N(th7);
                            }
                            jVar.V(arrayList8);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", bVar, gVarC);
        if (dVar != null) {
            final int i7 = 3;
            bVar5.o(new h3.b(dVar) { // from class: o3.a

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ d f7792l;

                {
                    this.f7792l = dVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i7) {
                        case 0:
                            d dVar2 = this.f7792l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.f7795k.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = i.N(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            d dVar3 = this.f7792l;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.f7795k;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = i.N(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            d dVar4 = this.f7792l;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.f7795k;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = i.N(th3);
                            }
                            jVar.V(arrayList3);
                            break;
                        case 3:
                            d dVar5 = this.f7792l;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.f7795k.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = i.N(th4);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 4:
                            d dVar6 = this.f7792l;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.f7795k.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = i.N(th5);
                            }
                            jVar.V(arrayList5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            d dVar7 = this.f7792l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.f7795k.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = i.N(th6);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            d dVar8 = this.f7792l;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = i.N(th7);
                            }
                            jVar.V(arrayList8);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        B2.b bVar6 = new B2.b(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", bVar, gVarC);
        if (dVar != null) {
            final int i8 = 4;
            bVar6.o(new h3.b(dVar) { // from class: o3.a

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ d f7792l;

                {
                    this.f7792l = dVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i8) {
                        case 0:
                            d dVar2 = this.f7792l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.f7795k.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = i.N(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            d dVar3 = this.f7792l;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.f7795k;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = i.N(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            d dVar4 = this.f7792l;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.f7795k;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = i.N(th3);
                            }
                            jVar.V(arrayList3);
                            break;
                        case 3:
                            d dVar5 = this.f7792l;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.f7795k.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = i.N(th4);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 4:
                            d dVar6 = this.f7792l;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.f7795k.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = i.N(th5);
                            }
                            jVar.V(arrayList5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            d dVar7 = this.f7792l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.f7795k.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = i.N(th6);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            d dVar8 = this.f7792l;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = i.N(th7);
                            }
                            jVar.V(arrayList8);
                            break;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        B2.b bVar7 = new B2.b(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", bVar, gVarC);
        if (dVar != null) {
            final int i9 = 5;
            bVar7.o(new h3.b(dVar) { // from class: o3.a

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ d f7792l;

                {
                    this.f7792l = dVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i9) {
                        case 0:
                            d dVar2 = this.f7792l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.f7795k.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = i.N(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            d dVar3 = this.f7792l;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.f7795k;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = i.N(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            d dVar4 = this.f7792l;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.f7795k;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = i.N(th3);
                            }
                            jVar.V(arrayList3);
                            break;
                        case 3:
                            d dVar5 = this.f7792l;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.f7795k.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = i.N(th4);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 4:
                            d dVar6 = this.f7792l;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.f7795k.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = i.N(th5);
                            }
                            jVar.V(arrayList5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            d dVar7 = this.f7792l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.f7795k.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = i.N(th6);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            d dVar8 = this.f7792l;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = i.N(th7);
                            }
                            jVar.V(arrayList8);
                            break;
                    }
                }
            });
        } else {
            bVar7.o(null);
        }
        B2.b bVar8 = new B2.b(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", bVar, gVarC);
        if (dVar == null) {
            bVar8.o(null);
        } else {
            final int i10 = 6;
            bVar8.o(new h3.b(dVar) { // from class: o3.a

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ d f7792l;

                {
                    this.f7792l = dVar;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i10) {
                        case 0:
                            d dVar2 = this.f7792l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.f7795k.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = i.N(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            d dVar3 = this.f7792l;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.f7795k;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = i.N(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            d dVar4 = this.f7792l;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.f7795k;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = i.N(th3);
                            }
                            jVar.V(arrayList3);
                            break;
                        case 3:
                            d dVar5 = this.f7792l;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.f7795k.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = i.N(th4);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 4:
                            d dVar6 = this.f7792l;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.f7795k.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = i.N(th5);
                            }
                            jVar.V(arrayList5);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            d dVar7 = this.f7792l;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.f7795k.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = i.N(th6);
                            }
                            jVar.V(arrayList6);
                            break;
                        default:
                            d dVar8 = this.f7792l;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = i.N(th7);
                            }
                            jVar.V(arrayList8);
                            break;
                    }
                }
            });
        }
    }

    public final ArrayList a(c cVar) {
        String str;
        ArrayList arrayList = new ArrayList();
        Context context = this.f7795k;
        switch (cVar.ordinal()) {
            case 0:
                str = null;
                break;
            case 1:
                str = "music";
                break;
            case 2:
                str = "podcasts";
                break;
            case 3:
                str = "ringtones";
                break;
            case 4:
                str = "alarms";
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                str = "notifications";
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "pictures";
                break;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "movies";
                break;
            case 8:
                str = "downloads";
                break;
            case 9:
                str = "dcim";
                break;
            case 10:
                str = "documents";
                break;
            default:
                throw new RuntimeException("Unrecognized directory: " + cVar);
        }
        for (File file : context.getExternalFilesDirs(str)) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(a aVar) {
        f fVar = aVar.f5011b;
        Context context = aVar.f5010a;
        try {
            b(fVar, this);
        } catch (Exception e5) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", e5);
        }
        this.f7795k = context;
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(a aVar) {
        b(aVar.f5011b, null);
    }
}
