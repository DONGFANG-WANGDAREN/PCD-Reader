package p056n3;

import C1.i;
import O.m;
import R2.b;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import h3.r;
import h3.s;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import p054n1.k;
import p097w3.e;

/* JADX INFO: loaded from: classes.dex */
public final class o implements r, s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f7624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Activity f7625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f7626m;
    public final m n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f7627o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f7628p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k f7629q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ExecutorService f7630r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7631s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Uri f7632t;
    public i u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f7633v;

    public o(Activity activity, m mVar, m mVar2) {
        b bVar = new b(activity);
        b bVar2 = new b(activity);
        k kVar = new k();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f7633v = new Object();
        this.f7625l = activity;
        this.f7626m = mVar;
        this.f7624k = activity.getPackageName() + ".flutter.image_provider";
        this.f7627o = bVar;
        this.f7628p = bVar2;
        this.f7629q = kVar;
        this.n = mVar2;
        this.f7630r = executorServiceNewSingleThreadExecutor;
    }

    public static void c(Function1 function1) {
        V.i.b(function1, new d("already_active", "Image picker is already active"));
    }

    @Override // h3.r
    public final boolean a(int i4, final int i5, final Intent intent) {
        Runnable runnable;
        if (i4 == 2342) {
            final int i6 = 0;
            runnable = new Runnable(this) { // from class: n3.j

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ o f7614l;

                {
                    this.f7614l = this;
                }

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    Intent intent6;
                    switch (i6) {
                        case 0:
                            o oVar = this.f7614l;
                            oVar.getClass();
                            if (i5 == -1 && (intent2 = intent) != null) {
                                ArrayList arrayListG = oVar.g(intent2, false);
                                if (arrayListG != null) {
                                    oVar.i(arrayListG);
                                } else {
                                    oVar.d("no_valid_image_uri", "Cannot find the selected image.");
                                }
                            } else {
                                oVar.f(null);
                            }
                            break;
                        case 1:
                            o oVar2 = this.f7614l;
                            oVar2.getClass();
                            if (i5 == -1 && (intent3 = intent) != null) {
                                ArrayList arrayListG2 = oVar2.g(intent3, false);
                                if (arrayListG2 != null) {
                                    oVar2.i(arrayListG2);
                                } else {
                                    oVar2.d("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                }
                            } else {
                                oVar2.f(null);
                            }
                            break;
                        case 2:
                            o oVar3 = this.f7614l;
                            oVar3.getClass();
                            if (i5 == -1 && (intent4 = intent) != null) {
                                ArrayList arrayListG3 = oVar3.g(intent4, false);
                                if (arrayListG3 != null) {
                                    oVar3.i(arrayListG3);
                                } else {
                                    oVar3.d("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                }
                            } else {
                                oVar3.f(null);
                            }
                            break;
                        case 3:
                            o oVar4 = this.f7614l;
                            oVar4.getClass();
                            if (i5 == -1 && (intent5 = intent) != null) {
                                ArrayList arrayListG4 = oVar4.g(intent5, true);
                                if (arrayListG4 != null) {
                                    oVar4.i(arrayListG4);
                                } else {
                                    oVar4.d("no_valid_media_uri", "Cannot find the selected media.");
                                }
                            } else {
                                oVar4.f(null);
                            }
                            break;
                        default:
                            o oVar5 = this.f7614l;
                            oVar5.getClass();
                            if (i5 == -1 && (intent6 = intent) != null) {
                                ArrayList arrayListG5 = oVar5.g(intent6, false);
                                if (arrayListG5 != null && arrayListG5.size() >= 1) {
                                    oVar5.f(((n) arrayListG5.get(0)).f7622a);
                                } else {
                                    oVar5.d("no_valid_video_uri", "Cannot find the selected video.");
                                }
                            } else {
                                oVar5.f(null);
                            }
                            break;
                    }
                }
            };
        } else if (i4 == 2343) {
            final int i7 = 0;
            runnable = new Runnable(this) { // from class: n3.k

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ o f7617l;

                {
                    this.f7617l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i7) {
                        case 0:
                            int i8 = i5;
                            o oVar = this.f7617l;
                            if (i8 != -1) {
                                oVar.f(null);
                            } else {
                                Uri uri = oVar.f7632t;
                                b bVar = oVar.f7628p;
                                if (uri == null) {
                                    uri = Uri.parse(oVar.n.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final l lVar = new l(oVar, 0);
                                MediaScannerConnection.scanFile(bVar.f1722a, new String[]{uri != null ? uri.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: n3.m
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri2) throws Throwable {
                                        r rVar;
                                        l lVar2 = lVar;
                                        int i9 = lVar2.f7619a;
                                        o oVar2 = lVar2.f7620b;
                                        switch (i9) {
                                            case 0:
                                                synchronized (oVar2.f7633v) {
                                                    i iVar = oVar2.u;
                                                    rVar = iVar != null ? (r) iVar.f205l : null;
                                                    break;
                                                }
                                                if (rVar == null) {
                                                    oVar2.f(str);
                                                    return;
                                                }
                                                String strD = oVar2.f7626m.d(str, rVar.f7638a, rVar.f7639b, (int) rVar.f7640c);
                                                if (strD != null && !strD.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                oVar2.f(strD);
                                                return;
                                            default:
                                                oVar2.f(str);
                                                return;
                                        }
                                    }
                                });
                            }
                            break;
                        default:
                            int i9 = i5;
                            o oVar2 = this.f7617l;
                            if (i9 != -1) {
                                oVar2.f(null);
                            } else {
                                Uri uri2 = oVar2.f7632t;
                                b bVar2 = oVar2.f7628p;
                                if (uri2 == null) {
                                    uri2 = Uri.parse(oVar2.n.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final l lVar2 = new l(oVar2, 1);
                                MediaScannerConnection.scanFile(bVar2.f1722a, new String[]{uri2 != null ? uri2.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: n3.m
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri3) throws Throwable {
                                        r rVar;
                                        l lVar3 = lVar2;
                                        int i10 = lVar3.f7619a;
                                        o oVar3 = lVar3.f7620b;
                                        switch (i10) {
                                            case 0:
                                                synchronized (oVar3.f7633v) {
                                                    i iVar = oVar3.u;
                                                    rVar = iVar != null ? (r) iVar.f205l : null;
                                                    break;
                                                }
                                                if (rVar == null) {
                                                    oVar3.f(str);
                                                    return;
                                                }
                                                String strD = oVar3.f7626m.d(str, rVar.f7638a, rVar.f7639b, (int) rVar.f7640c);
                                                if (strD != null && !strD.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                oVar3.f(strD);
                                                return;
                                            default:
                                                oVar3.f(str);
                                                return;
                                        }
                                    }
                                });
                            }
                            break;
                    }
                }
            };
        } else if (i4 == 2352) {
            final int i8 = 4;
            runnable = new Runnable(this) { // from class: n3.j

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ o f7614l;

                {
                    this.f7614l = this;
                }

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    Intent intent6;
                    switch (i8) {
                        case 0:
                            o oVar = this.f7614l;
                            oVar.getClass();
                            if (i5 == -1 && (intent2 = intent) != null) {
                                ArrayList arrayListG = oVar.g(intent2, false);
                                if (arrayListG != null) {
                                    oVar.i(arrayListG);
                                } else {
                                    oVar.d("no_valid_image_uri", "Cannot find the selected image.");
                                }
                            } else {
                                oVar.f(null);
                            }
                            break;
                        case 1:
                            o oVar2 = this.f7614l;
                            oVar2.getClass();
                            if (i5 == -1 && (intent3 = intent) != null) {
                                ArrayList arrayListG2 = oVar2.g(intent3, false);
                                if (arrayListG2 != null) {
                                    oVar2.i(arrayListG2);
                                } else {
                                    oVar2.d("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                }
                            } else {
                                oVar2.f(null);
                            }
                            break;
                        case 2:
                            o oVar3 = this.f7614l;
                            oVar3.getClass();
                            if (i5 == -1 && (intent4 = intent) != null) {
                                ArrayList arrayListG3 = oVar3.g(intent4, false);
                                if (arrayListG3 != null) {
                                    oVar3.i(arrayListG3);
                                } else {
                                    oVar3.d("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                }
                            } else {
                                oVar3.f(null);
                            }
                            break;
                        case 3:
                            o oVar4 = this.f7614l;
                            oVar4.getClass();
                            if (i5 == -1 && (intent5 = intent) != null) {
                                ArrayList arrayListG4 = oVar4.g(intent5, true);
                                if (arrayListG4 != null) {
                                    oVar4.i(arrayListG4);
                                } else {
                                    oVar4.d("no_valid_media_uri", "Cannot find the selected media.");
                                }
                            } else {
                                oVar4.f(null);
                            }
                            break;
                        default:
                            o oVar5 = this.f7614l;
                            oVar5.getClass();
                            if (i5 == -1 && (intent6 = intent) != null) {
                                ArrayList arrayListG5 = oVar5.g(intent6, false);
                                if (arrayListG5 != null && arrayListG5.size() >= 1) {
                                    oVar5.f(((n) arrayListG5.get(0)).f7622a);
                                } else {
                                    oVar5.d("no_valid_video_uri", "Cannot find the selected video.");
                                }
                            } else {
                                oVar5.f(null);
                            }
                            break;
                    }
                }
            };
        } else if (i4 != 2353) {
            switch (i4) {
                case 2346:
                    final int i9 = 1;
                    runnable = new Runnable(this) { // from class: n3.j

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ o f7614l;

                        {
                            this.f7614l = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i9) {
                                case 0:
                                    o oVar = this.f7614l;
                                    oVar.getClass();
                                    if (i5 == -1 && (intent2 = intent) != null) {
                                        ArrayList arrayListG = oVar.g(intent2, false);
                                        if (arrayListG != null) {
                                            oVar.i(arrayListG);
                                        } else {
                                            oVar.d("no_valid_image_uri", "Cannot find the selected image.");
                                        }
                                    } else {
                                        oVar.f(null);
                                    }
                                    break;
                                case 1:
                                    o oVar2 = this.f7614l;
                                    oVar2.getClass();
                                    if (i5 == -1 && (intent3 = intent) != null) {
                                        ArrayList arrayListG2 = oVar2.g(intent3, false);
                                        if (arrayListG2 != null) {
                                            oVar2.i(arrayListG2);
                                        } else {
                                            oVar2.d("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                        }
                                    } else {
                                        oVar2.f(null);
                                    }
                                    break;
                                case 2:
                                    o oVar3 = this.f7614l;
                                    oVar3.getClass();
                                    if (i5 == -1 && (intent4 = intent) != null) {
                                        ArrayList arrayListG3 = oVar3.g(intent4, false);
                                        if (arrayListG3 != null) {
                                            oVar3.i(arrayListG3);
                                        } else {
                                            oVar3.d("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                        }
                                    } else {
                                        oVar3.f(null);
                                    }
                                    break;
                                case 3:
                                    o oVar4 = this.f7614l;
                                    oVar4.getClass();
                                    if (i5 == -1 && (intent5 = intent) != null) {
                                        ArrayList arrayListG4 = oVar4.g(intent5, true);
                                        if (arrayListG4 != null) {
                                            oVar4.i(arrayListG4);
                                        } else {
                                            oVar4.d("no_valid_media_uri", "Cannot find the selected media.");
                                        }
                                    } else {
                                        oVar4.f(null);
                                    }
                                    break;
                                default:
                                    o oVar5 = this.f7614l;
                                    oVar5.getClass();
                                    if (i5 == -1 && (intent6 = intent) != null) {
                                        ArrayList arrayListG5 = oVar5.g(intent6, false);
                                        if (arrayListG5 != null && arrayListG5.size() >= 1) {
                                            oVar5.f(((n) arrayListG5.get(0)).f7622a);
                                        } else {
                                            oVar5.d("no_valid_video_uri", "Cannot find the selected video.");
                                        }
                                    } else {
                                        oVar5.f(null);
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                case 2347:
                    final int i10 = 3;
                    runnable = new Runnable(this) { // from class: n3.j

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ o f7614l;

                        {
                            this.f7614l = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i10) {
                                case 0:
                                    o oVar = this.f7614l;
                                    oVar.getClass();
                                    if (i5 == -1 && (intent2 = intent) != null) {
                                        ArrayList arrayListG = oVar.g(intent2, false);
                                        if (arrayListG != null) {
                                            oVar.i(arrayListG);
                                        } else {
                                            oVar.d("no_valid_image_uri", "Cannot find the selected image.");
                                        }
                                    } else {
                                        oVar.f(null);
                                    }
                                    break;
                                case 1:
                                    o oVar2 = this.f7614l;
                                    oVar2.getClass();
                                    if (i5 == -1 && (intent3 = intent) != null) {
                                        ArrayList arrayListG2 = oVar2.g(intent3, false);
                                        if (arrayListG2 != null) {
                                            oVar2.i(arrayListG2);
                                        } else {
                                            oVar2.d("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                        }
                                    } else {
                                        oVar2.f(null);
                                    }
                                    break;
                                case 2:
                                    o oVar3 = this.f7614l;
                                    oVar3.getClass();
                                    if (i5 == -1 && (intent4 = intent) != null) {
                                        ArrayList arrayListG3 = oVar3.g(intent4, false);
                                        if (arrayListG3 != null) {
                                            oVar3.i(arrayListG3);
                                        } else {
                                            oVar3.d("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                        }
                                    } else {
                                        oVar3.f(null);
                                    }
                                    break;
                                case 3:
                                    o oVar4 = this.f7614l;
                                    oVar4.getClass();
                                    if (i5 == -1 && (intent5 = intent) != null) {
                                        ArrayList arrayListG4 = oVar4.g(intent5, true);
                                        if (arrayListG4 != null) {
                                            oVar4.i(arrayListG4);
                                        } else {
                                            oVar4.d("no_valid_media_uri", "Cannot find the selected media.");
                                        }
                                    } else {
                                        oVar4.f(null);
                                    }
                                    break;
                                default:
                                    o oVar5 = this.f7614l;
                                    oVar5.getClass();
                                    if (i5 == -1 && (intent6 = intent) != null) {
                                        ArrayList arrayListG5 = oVar5.g(intent6, false);
                                        if (arrayListG5 != null && arrayListG5.size() >= 1) {
                                            oVar5.f(((n) arrayListG5.get(0)).f7622a);
                                        } else {
                                            oVar5.d("no_valid_video_uri", "Cannot find the selected video.");
                                        }
                                    } else {
                                        oVar5.f(null);
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                case 2348:
                    final int i11 = 2;
                    runnable = new Runnable(this) { // from class: n3.j

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ o f7614l;

                        {
                            this.f7614l = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i11) {
                                case 0:
                                    o oVar = this.f7614l;
                                    oVar.getClass();
                                    if (i5 == -1 && (intent2 = intent) != null) {
                                        ArrayList arrayListG = oVar.g(intent2, false);
                                        if (arrayListG != null) {
                                            oVar.i(arrayListG);
                                        } else {
                                            oVar.d("no_valid_image_uri", "Cannot find the selected image.");
                                        }
                                    } else {
                                        oVar.f(null);
                                    }
                                    break;
                                case 1:
                                    o oVar2 = this.f7614l;
                                    oVar2.getClass();
                                    if (i5 == -1 && (intent3 = intent) != null) {
                                        ArrayList arrayListG2 = oVar2.g(intent3, false);
                                        if (arrayListG2 != null) {
                                            oVar2.i(arrayListG2);
                                        } else {
                                            oVar2.d("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                        }
                                    } else {
                                        oVar2.f(null);
                                    }
                                    break;
                                case 2:
                                    o oVar3 = this.f7614l;
                                    oVar3.getClass();
                                    if (i5 == -1 && (intent4 = intent) != null) {
                                        ArrayList arrayListG3 = oVar3.g(intent4, false);
                                        if (arrayListG3 != null) {
                                            oVar3.i(arrayListG3);
                                        } else {
                                            oVar3.d("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                        }
                                    } else {
                                        oVar3.f(null);
                                    }
                                    break;
                                case 3:
                                    o oVar4 = this.f7614l;
                                    oVar4.getClass();
                                    if (i5 == -1 && (intent5 = intent) != null) {
                                        ArrayList arrayListG4 = oVar4.g(intent5, true);
                                        if (arrayListG4 != null) {
                                            oVar4.i(arrayListG4);
                                        } else {
                                            oVar4.d("no_valid_media_uri", "Cannot find the selected media.");
                                        }
                                    } else {
                                        oVar4.f(null);
                                    }
                                    break;
                                default:
                                    o oVar5 = this.f7614l;
                                    oVar5.getClass();
                                    if (i5 == -1 && (intent6 = intent) != null) {
                                        ArrayList arrayListG5 = oVar5.g(intent6, false);
                                        if (arrayListG5 != null && arrayListG5.size() >= 1) {
                                            oVar5.f(((n) arrayListG5.get(0)).f7622a);
                                        } else {
                                            oVar5.d("no_valid_video_uri", "Cannot find the selected video.");
                                        }
                                    } else {
                                        oVar5.f(null);
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                default:
                    return false;
            }
        } else {
            final int i12 = 1;
            runnable = new Runnable(this) { // from class: n3.k

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ o f7617l;

                {
                    this.f7617l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i12) {
                        case 0:
                            int i13 = i5;
                            o oVar = this.f7617l;
                            if (i13 != -1) {
                                oVar.f(null);
                            } else {
                                Uri uri = oVar.f7632t;
                                b bVar = oVar.f7628p;
                                if (uri == null) {
                                    uri = Uri.parse(oVar.n.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final l lVar = new l(oVar, 0);
                                MediaScannerConnection.scanFile(bVar.f1722a, new String[]{uri != null ? uri.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: n3.m
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri3) throws Throwable {
                                        r rVar;
                                        l lVar3 = lVar;
                                        int i14 = lVar3.f7619a;
                                        o oVar3 = lVar3.f7620b;
                                        switch (i14) {
                                            case 0:
                                                synchronized (oVar3.f7633v) {
                                                    i iVar = oVar3.u;
                                                    rVar = iVar != null ? (r) iVar.f205l : null;
                                                    break;
                                                }
                                                if (rVar == null) {
                                                    oVar3.f(str);
                                                    return;
                                                }
                                                String strD = oVar3.f7626m.d(str, rVar.f7638a, rVar.f7639b, (int) rVar.f7640c);
                                                if (strD != null && !strD.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                oVar3.f(strD);
                                                return;
                                            default:
                                                oVar3.f(str);
                                                return;
                                        }
                                    }
                                });
                            }
                            break;
                        default:
                            int i14 = i5;
                            o oVar2 = this.f7617l;
                            if (i14 != -1) {
                                oVar2.f(null);
                            } else {
                                Uri uri2 = oVar2.f7632t;
                                b bVar2 = oVar2.f7628p;
                                if (uri2 == null) {
                                    uri2 = Uri.parse(oVar2.n.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final l lVar2 = new l(oVar2, 1);
                                MediaScannerConnection.scanFile(bVar2.f1722a, new String[]{uri2 != null ? uri2.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: n3.m
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri3) throws Throwable {
                                        r rVar;
                                        l lVar3 = lVar2;
                                        int i15 = lVar3.f7619a;
                                        o oVar3 = lVar3.f7620b;
                                        switch (i15) {
                                            case 0:
                                                synchronized (oVar3.f7633v) {
                                                    i iVar = oVar3.u;
                                                    rVar = iVar != null ? (r) iVar.f205l : null;
                                                    break;
                                                }
                                                if (rVar == null) {
                                                    oVar3.f(str);
                                                    return;
                                                }
                                                String strD = oVar3.f7626m.d(str, rVar.f7638a, rVar.f7639b, (int) rVar.f7640c);
                                                if (strD != null && !strD.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                oVar3.f(strD);
                                                return;
                                            default:
                                                oVar3.f(str);
                                                return;
                                        }
                                    }
                                });
                            }
                            break;
                    }
                }
            };
        }
        this.f7630r.execute(runnable);
        return true;
    }

    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        boolean z4 = iArr.length > 0 && iArr[0] == 0;
        if (i4 != 2345) {
            if (i4 != 2355) {
                return false;
            }
            if (z4) {
                k();
            }
        } else if (z4) {
            j();
        }
        if (!z4 && (i4 == 2345 || i4 == 2355)) {
            d("camera_access_denied", "The user did not allow camera access.");
        }
        return true;
    }

    public final void d(String str, String str2) {
        Function1 function1;
        synchronized (this.f7633v) {
            i iVar = this.u;
            function1 = iVar != null ? (Function1) iVar.n : null;
            this.u = null;
        }
        if (function1 == null) {
            this.n.f(null, str, str2);
        } else {
            V.i.b(function1, new d(str, str2));
        }
    }

    public final void e(ArrayList arrayList) {
        Function1 function1;
        synchronized (this.f7633v) {
            i iVar = this.u;
            function1 = iVar != null ? (Function1) iVar.n : null;
            this.u = null;
        }
        if (function1 == null) {
            this.n.f(arrayList, null, null);
        } else {
            function1.invoke(new e(arrayList));
        }
    }

    public final void f(String str) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        synchronized (this.f7633v) {
            i iVar = this.u;
            function1 = iVar != null ? (Function1) iVar.n : null;
            this.u = null;
        }
        if (function1 != null) {
            function1.invoke(new e(arrayList));
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            this.n.f(arrayList, null, null);
        }
    }

    public final ArrayList g(Intent intent, boolean z4) {
        ArrayList arrayList = new ArrayList();
        Uri data = intent.getData();
        k kVar = this.f7629q;
        Activity activity = this.f7625l;
        if (data != null) {
            kVar.getClass();
            String strE = k.e(activity, data);
            if (strE != null) {
                arrayList.add(new n(strE, null));
                return arrayList;
            }
        } else if (intent.getClipData() != null) {
            for (int i4 = 0; i4 < intent.getClipData().getItemCount(); i4++) {
                Uri uri = intent.getClipData().getItemAt(i4).getUri();
                if (uri != null) {
                    kVar.getClass();
                    String strE2 = k.e(activity, uri);
                    if (strE2 != null) {
                        arrayList.add(new n(strE2, z4 ? activity.getContentResolver().getType(uri) : null));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public final void h(Intent intent, Uri uri) {
        Activity activity = this.f7625l;
        PackageManager packageManager = activity.getPackageManager();
        Iterator<ResolveInfo> it = (Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)) : packageManager.queryIntentActivities(intent, 65536)).iterator();
        while (it.hasNext()) {
            activity.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    public final void i(ArrayList arrayList) throws Throwable {
        r rVar;
        synchronized (this.f7633v) {
            i iVar = this.u;
            rVar = iVar != null ? (r) iVar.f205l : null;
        }
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        if (rVar == null) {
            while (i4 < arrayList.size()) {
                arrayList2.add(((n) arrayList.get(i4)).f7622a);
                i4++;
            }
            e(arrayList2);
            return;
        }
        while (i4 < arrayList.size()) {
            n nVar = (n) arrayList.get(i4);
            String strD = nVar.f7622a;
            String str = nVar.f7623b;
            if (str == null || !str.startsWith("video/")) {
                strD = this.f7626m.d(nVar.f7622a, rVar.f7638a, rVar.f7639b, (int) rVar.f7640c);
            }
            arrayList2.add(strD);
            i4++;
        }
        e(arrayList2);
    }

    public final void j() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (this.f7631s == 2) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
            if (Build.VERSION.SDK_INT >= 26) {
                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
            }
        }
        String string = UUID.randomUUID().toString();
        Activity activity = this.f7625l;
        File cacheDir = activity.getCacheDir();
        try {
            cacheDir.mkdirs();
            File fileCreateTempFile = File.createTempFile(string, ".jpg", cacheDir);
            this.f7632t = Uri.parse("file:" + fileCreateTempFile.getAbsolutePath());
            Uri uriD = p081t.b.d(this.f7628p.f1722a, this.f7624k, fileCreateTempFile);
            intent.putExtra("output", uriD);
            h(intent, uriD);
            try {
                try {
                    activity.startActivityForResult(intent, 2343);
                } catch (ActivityNotFoundException unused) {
                    fileCreateTempFile.delete();
                    d("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (SecurityException e5) {
                e5.printStackTrace();
                d("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void k() {
        w wVar;
        Long l3;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        synchronized (this.f7633v) {
            i iVar = this.u;
            wVar = iVar != null ? (w) iVar.f206m : null;
        }
        if (wVar != null && (l3 = wVar.f7650a) != null) {
            intent.putExtra("android.intent.extra.durationLimit", l3.intValue());
        }
        if (this.f7631s == 2) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
            if (Build.VERSION.SDK_INT >= 26) {
                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
            }
        }
        String string = UUID.randomUUID().toString();
        File cacheDir = this.f7625l.getCacheDir();
        try {
            cacheDir.mkdirs();
            File fileCreateTempFile = File.createTempFile(string, ".mp4", cacheDir);
            this.f7632t = Uri.parse("file:" + fileCreateTempFile.getAbsolutePath());
            Uri uriD = p081t.b.d(this.f7628p.f1722a, this.f7624k, fileCreateTempFile);
            intent.putExtra("output", uriD);
            h(intent, uriD);
            try {
                try {
                    this.f7625l.startActivityForResult(intent, 2353);
                } catch (ActivityNotFoundException unused) {
                    fileCreateTempFile.delete();
                    d("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (SecurityException e5) {
                e5.printStackTrace();
                d("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final boolean l() {
        b bVar = this.f7627o;
        if (bVar == null) {
            return false;
        }
        Activity activity = bVar.f1722a;
        try {
            PackageManager packageManager = activity.getPackageManager();
            return Arrays.asList((Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(activity.getPackageName(), PackageManager.PackageInfoFlags.of(4096L)) : packageManager.getPackageInfo(activity.getPackageName(), 4096)).requestedPermissions).contains("android.permission.CAMERA");
        } catch (PackageManager.NameNotFoundException e5) {
            e5.printStackTrace();
            return false;
        }
    }

    public final boolean m(r rVar, w wVar, Function1 function1) {
        synchronized (this.f7633v) {
            try {
                if (this.u != null) {
                    return false;
                }
                this.u = new i(rVar, wVar, function1, 23);
                this.n.c();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
