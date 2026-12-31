package M1;

import J1.f;
import K1.b;
import M.i;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import h3.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {
    public static a n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Activity f1205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f1206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f1207m;

    public static int a(Context context) {
        Iterator it = c(context).iterator();
        while (it.hasNext()) {
            if (k2.a.h(context, (String) it.next()) == 0) {
                if (Build.VERSION.SDK_INT < 29) {
                    return 4;
                }
                return (p000a.a.Q(context, "android.permission.ACCESS_BACKGROUND_LOCATION") && k2.a.h(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) ? 4 : 3;
            }
        }
        return 1;
    }

    public static ArrayList c(Context context) throws b {
        boolean zQ = p000a.a.Q(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean zQ2 = p000a.a.Q(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zQ && !zQ2) {
            throw new b();
        }
        ArrayList arrayList = new ArrayList();
        if (zQ) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (zQ2) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        int iIndexOf;
        int i5 = 0;
        if (i4 == 109) {
            Activity activity = this.f1205k;
            if (activity == null) {
                Log.e("Geolocator", "Trying to process permission result without an valid Activity instance");
                f fVar = this.f1206l;
                if (fVar != null) {
                    fVar.onError(1);
                    return false;
                }
            } else {
                int i6 = 4;
                try {
                    ArrayList<String> arrayListC = c(activity);
                    if (iArr.length == 0) {
                        Log.i("Geolocator", "The grantResults array is empty. This can happen when the user cancels the permission request");
                        return false;
                    }
                    byte b5 = -1;
                    boolean z4 = false;
                    boolean z5 = false;
                    for (String str : arrayListC) {
                        int iIndexOf2 = Arrays.asList(strArr).indexOf(str);
                        if (iIndexOf2 >= 0) {
                            z4 = true;
                        }
                        if (iArr[iIndexOf2] == 0) {
                            b5 = 0;
                        }
                        if (k2.a.M(this.f1205k, str)) {
                            z5 = true;
                        }
                    }
                    if (!z4) {
                        Log.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                        return false;
                    }
                    if (b5 != 0) {
                        i6 = !z5 ? 2 : 1;
                    } else if (Build.VERSION.SDK_INT >= 29 && ((iIndexOf = Arrays.asList(strArr).indexOf("android.permission.ACCESS_BACKGROUND_LOCATION")) < 0 || iArr[iIndexOf] != 0)) {
                        i6 = 3;
                    }
                    f fVar2 = this.f1207m;
                    if (fVar2 != null) {
                        M2.f fVar3 = fVar2.f652b;
                        int iA = i.a(i6);
                        if (iA != 0) {
                            if (iA == 1) {
                                i5 = 1;
                            } else if (iA == 2) {
                                i5 = 2;
                            } else {
                                if (iA != 3) {
                                    throw new IndexOutOfBoundsException();
                                }
                                i5 = 3;
                            }
                        }
                        fVar3.c(Integer.valueOf(i5));
                    }
                    return true;
                } catch (b unused) {
                    f fVar4 = this.f1206l;
                    if (fVar4 != null) {
                        fVar4.onError(4);
                    }
                }
            }
        }
        return false;
    }

    public final void d(Activity activity, f fVar, f fVar2) {
        if (activity == null) {
            fVar2.onError(1);
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        ArrayList arrayListC = c(activity);
        if (i4 >= 29 && p000a.a.Q(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && a(activity) == 3) {
            arrayListC.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.f1206l = fVar2;
        this.f1207m = fVar;
        this.f1205k = activity;
        k2.a.E(activity, (String[]) arrayListC.toArray(new String[0]), 109);
    }
}
