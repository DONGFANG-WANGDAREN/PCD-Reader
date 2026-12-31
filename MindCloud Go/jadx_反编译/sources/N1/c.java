package N1;

import J1.f;
import M.j;
import V.i;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import h3.r;
import h3.s;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements r, s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f1295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f1296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Activity f1297m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HashMap f1298o;

    public c(Context context) {
        this.f1295k = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h3.r
    public final boolean a(int i4, int i5, Intent intent) {
        int i6;
        int iCanScheduleExactAlarms;
        Activity activity = this.f1297m;
        boolean z4 = false;
        z4 = false;
        if (activity != null) {
            if (this.f1298o == null) {
                this.n = 0;
                return false;
            }
            if (i4 == 209) {
                Context context = this.f1295k;
                String packageName = context.getPackageName();
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                    z4 = true;
                }
                i6 = 16;
                iCanScheduleExactAlarms = z4;
            } else if (i4 == 210) {
                if (Build.VERSION.SDK_INT >= 30) {
                    i6 = 22;
                    iCanScheduleExactAlarms = Environment.isExternalStorageManager();
                }
            } else if (i4 == 211) {
                i6 = 23;
                iCanScheduleExactAlarms = Settings.canDrawOverlays(activity);
            } else if (i4 == 212) {
                if (Build.VERSION.SDK_INT >= 26) {
                    i6 = 24;
                    iCanScheduleExactAlarms = activity.getPackageManager().canRequestPackageInstalls();
                }
            } else if (i4 == 213) {
                i6 = 27;
                iCanScheduleExactAlarms = ((NotificationManager) activity.getSystemService("notification")).isNotificationPolicyAccessGranted();
            } else if (i4 == 214) {
                i6 = 34;
                iCanScheduleExactAlarms = Build.VERSION.SDK_INT >= 31 ? ((AlarmManager) activity.getSystemService("alarm")).canScheduleExactAlarms() : true;
            }
            this.f1298o.put(Integer.valueOf(i6), Integer.valueOf(iCanScheduleExactAlarms));
            int i7 = this.n - 1;
            this.n = i7;
            f fVar = this.f1296l;
            if (fVar != null && i7 == 0) {
                fVar.f652b.c(this.f1298o);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        int i5;
        int i6 = 8;
        if (i4 != 24) {
            this.n = 0;
            return false;
        }
        if (this.f1298o == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            Log.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List listAsList = Arrays.asList(strArr);
        int iIndexOf = listAsList.indexOf("android.permission.WRITE_CALENDAR");
        if (iIndexOf >= 0) {
            int iL = i.L(this.f1297m, "android.permission.WRITE_CALENDAR", iArr[iIndexOf]);
            this.f1298o.put(36, Integer.valueOf(iL));
            int iIndexOf2 = listAsList.indexOf("android.permission.READ_CALENDAR");
            if (iIndexOf2 >= 0) {
                int iL2 = i.L(this.f1297m, "android.permission.READ_CALENDAR", iArr[iIndexOf2]);
                Integer numValueOf = Integer.valueOf(iL);
                Integer numValueOf2 = Integer.valueOf(iL2);
                HashSet hashSet = new HashSet();
                hashSet.add(numValueOf);
                hashSet.add(numValueOf2);
                Integer numI = i.I(hashSet);
                this.f1298o.put(37, numI);
                this.f1298o.put(0, numI);
            }
        }
        int i7 = 0;
        while (i7 < strArr.length) {
            String str = strArr[i7];
            if (!str.equals("android.permission.WRITE_CALENDAR") && !str.equals("android.permission.READ_CALENDAR")) {
                int i8 = -1;
                switch (str.hashCode()) {
                    case -2062386608:
                        if (str.equals("android.permission.READ_SMS")) {
                            i8 = 0;
                        }
                        break;
                    case -1928411001:
                        if (str.equals("android.permission.READ_CALENDAR")) {
                            i8 = 1;
                        }
                        break;
                    case -1925850455:
                        if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                            i8 = 2;
                        }
                        break;
                    case -1921431796:
                        if (str.equals("android.permission.READ_CALL_LOG")) {
                            i8 = 3;
                        }
                        break;
                    case -1888586689:
                        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                            i8 = 4;
                        }
                        break;
                    case -1813079487:
                        if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                            i8 = 5;
                        }
                        break;
                    case -1783097621:
                        if (str.equals("android.permission.ACCESS_NOTIFICATION_POLICY")) {
                            i8 = 6;
                        }
                        break;
                    case -1561629405:
                        if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                            i8 = 7;
                        }
                        break;
                    case -1479758289:
                        if (str.equals("android.permission.RECEIVE_WAP_PUSH")) {
                            i8 = i6;
                        }
                        break;
                    case -1238066820:
                        if (str.equals("android.permission.BODY_SENSORS")) {
                            i8 = 9;
                        }
                        break;
                    case -1164582768:
                        if (str.equals("android.permission.READ_PHONE_NUMBERS")) {
                            i8 = 10;
                        }
                        break;
                    case -909527021:
                        if (str.equals("android.permission.NEARBY_WIFI_DEVICES")) {
                            i8 = 11;
                        }
                        break;
                    case -895679497:
                        if (str.equals("android.permission.RECEIVE_MMS")) {
                            i8 = 12;
                        }
                        break;
                    case -895673731:
                        if (str.equals("android.permission.RECEIVE_SMS")) {
                            i8 = 13;
                        }
                        break;
                    case -798669607:
                        if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                            i8 = 14;
                        }
                        break;
                    case -406040016:
                        if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                            i8 = 15;
                        }
                        break;
                    case -63024214:
                        if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                            i8 = 16;
                        }
                        break;
                    case -5573545:
                        if (str.equals("android.permission.READ_PHONE_STATE")) {
                            i8 = 17;
                        }
                        break;
                    case 52602690:
                        if (str.equals("android.permission.SEND_SMS")) {
                            i8 = 18;
                        }
                        break;
                    case 112197485:
                        if (str.equals("android.permission.CALL_PHONE")) {
                            i8 = 19;
                        }
                        break;
                    case 175802396:
                        if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                            i8 = 20;
                        }
                        break;
                    case 214526995:
                        if (str.equals("android.permission.WRITE_CONTACTS")) {
                            i8 = 21;
                        }
                        break;
                    case 361658321:
                        if (str.equals("android.permission.BODY_SENSORS_BACKGROUND")) {
                            i8 = 22;
                        }
                        break;
                    case 463403621:
                        if (str.equals("android.permission.CAMERA")) {
                            i8 = 23;
                        }
                        break;
                    case 603653886:
                        if (str.equals("android.permission.WRITE_CALENDAR")) {
                            i8 = 24;
                        }
                        break;
                    case 610633091:
                        if (str.equals("android.permission.WRITE_CALL_LOG")) {
                            i8 = 25;
                        }
                        break;
                    case 691260818:
                        if (str.equals("android.permission.READ_MEDIA_AUDIO")) {
                            i8 = 26;
                        }
                        break;
                    case 710297143:
                        if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                            i8 = 27;
                        }
                        break;
                    case 784519842:
                        if (str.equals("android.permission.USE_SIP")) {
                            i8 = 28;
                        }
                        break;
                    case 970694249:
                        if (str.equals("android.permission.SCHEDULE_EXACT_ALARM")) {
                            i8 = 29;
                        }
                        break;
                    case 1166454870:
                        if (str.equals("android.permission.BLUETOOTH_ADVERTISE")) {
                            i8 = 30;
                        }
                        break;
                    case 1271781903:
                        if (str.equals("android.permission.GET_ACCOUNTS")) {
                            i8 = 31;
                        }
                        break;
                    case 1365911975:
                        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            i8 = 32;
                        }
                        break;
                    case 1777263169:
                        if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                            i8 = 33;
                        }
                        break;
                    case 1780337063:
                        if (str.equals("android.permission.ACTIVITY_RECOGNITION")) {
                            i8 = 34;
                        }
                        break;
                    case 1831139720:
                        if (str.equals("android.permission.RECORD_AUDIO")) {
                            i8 = 35;
                        }
                        break;
                    case 1977429404:
                        if (str.equals("android.permission.READ_CONTACTS")) {
                            i8 = 36;
                        }
                        break;
                    case 2024715147:
                        if (str.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                            i8 = 37;
                        }
                        break;
                    case 2062356686:
                        if (str.equals("android.permission.BLUETOOTH_SCAN")) {
                            i8 = 38;
                        }
                        break;
                    case 2114579147:
                        if (str.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                            i8 = 39;
                        }
                        break;
                    case 2133799037:
                        if (str.equals("com.android.voicemail.permission.ADD_VOICEMAIL")) {
                            i8 = 40;
                        }
                        break;
                }
                switch (i8) {
                    case 0:
                    case 8:
                    case 12:
                    case 13:
                    case 18:
                        i5 = 13;
                        break;
                    case 1:
                    case 24:
                        i5 = 0;
                        break;
                    case 2:
                        i5 = 17;
                        break;
                    case 3:
                    case 10:
                    case 17:
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                    case 25:
                    case 28:
                    case 40:
                        i5 = i6;
                        break;
                    case 4:
                    case 16:
                        i5 = 3;
                        break;
                    case j.STRING_FIELD_NUMBER /* 5 */:
                        i5 = 22;
                        break;
                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                        i5 = 27;
                        break;
                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                        i5 = 23;
                        break;
                    case 9:
                        i5 = 12;
                        break;
                    case 11:
                        i5 = 31;
                        break;
                    case 14:
                        i5 = 30;
                        break;
                    case SentryLockReason.ANY /* 15 */:
                    case 32:
                        i5 = 15;
                        break;
                    case 20:
                        i5 = 9;
                        break;
                    case 21:
                    case 31:
                    case 36:
                        i5 = 2;
                        break;
                    case 22:
                        i5 = 35;
                        break;
                    case 23:
                        i5 = 1;
                        break;
                    case 26:
                        i5 = 33;
                        break;
                    case 27:
                        i5 = 32;
                        break;
                    case 29:
                        i5 = 34;
                        break;
                    case 30:
                        i5 = 29;
                        break;
                    case 33:
                        i5 = 24;
                        break;
                    case 34:
                        i5 = 19;
                        break;
                    case 35:
                        i5 = 7;
                        break;
                    case 37:
                        i5 = 4;
                        break;
                    case 38:
                        i5 = 28;
                        break;
                    case 39:
                        i5 = 18;
                        break;
                    default:
                        i5 = 20;
                        break;
                }
                if (i5 != 20) {
                    int i9 = iArr[i7];
                    if (i5 == i6) {
                        Integer num = (Integer) this.f1298o.get(8);
                        Integer numValueOf3 = Integer.valueOf(i.L(this.f1297m, str, i9));
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add(num);
                        hashSet2.add(numValueOf3);
                        this.f1298o.put(8, i.I(hashSet2));
                    } else if (i5 == 7) {
                        if (!this.f1298o.containsKey(7)) {
                            this.f1298o.put(7, Integer.valueOf(i.L(this.f1297m, str, i9)));
                        }
                        if (!this.f1298o.containsKey(14)) {
                            this.f1298o.put(14, Integer.valueOf(i.L(this.f1297m, str, i9)));
                        }
                    } else if (i5 == 4) {
                        int iL3 = i.L(this.f1297m, str, i9);
                        if (!this.f1298o.containsKey(4)) {
                            this.f1298o.put(4, Integer.valueOf(iL3));
                        }
                    } else if (i5 == 3) {
                        int iL4 = i.L(this.f1297m, str, i9);
                        if (Build.VERSION.SDK_INT < 29 && !this.f1298o.containsKey(4)) {
                            this.f1298o.put(4, Integer.valueOf(iL4));
                        }
                        if (!this.f1298o.containsKey(5)) {
                            this.f1298o.put(5, Integer.valueOf(iL4));
                        }
                        this.f1298o.put(Integer.valueOf(i5), Integer.valueOf(iL4));
                    } else if (i5 == 9 || i5 == 32) {
                        this.f1298o.put(Integer.valueOf(i5), Integer.valueOf(c(i5)));
                    } else if (!this.f1298o.containsKey(Integer.valueOf(i5))) {
                        this.f1298o.put(Integer.valueOf(i5), Integer.valueOf(i.L(this.f1297m, str, i9)));
                    }
                }
            }
            i7++;
            i6 = 8;
        }
        int length = this.n - iArr.length;
        this.n = length;
        f fVar = this.f1296l;
        if (fVar != null && length == 0) {
            fVar.f652b.c(this.f1298o);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0021, code lost:
    
        if (new p076s.j(r6).f8406a.areNotificationsEnabled() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(int i4) {
        int i5;
        int i6 = 1;
        Context context = this.f1295k;
        if (i4 == 17) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    return i.g(this.f1297m, "android.permission.POST_NOTIFICATIONS");
                }
            }
            return 1;
        }
        if (i4 == 21) {
            ArrayList arrayListN = i.n(context, 21);
            if (arrayListN != null && !arrayListN.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i4 == 30 || i4 == 28 || i4 == 29) && Build.VERSION.SDK_INT < 31) {
            ArrayList arrayListN2 = i.n(context, 21);
            if (arrayListN2 != null && !arrayListN2.isEmpty()) {
                return 1;
            }
            Log.d("permissions_handler", "Bluetooth permission missing in manifest");
            return 0;
        }
        if ((i4 != 37 && i4 != 0) || d()) {
            ArrayList<String> arrayListN3 = i.n(context, i4);
            if (arrayListN3 == null) {
                Log.d("permissions_handler", "No android specific permissions needed for: " + i4);
                return 1;
            }
            if (arrayListN3.size() != 0) {
                if (context.getApplicationInfo().targetSdkVersion >= 23) {
                    HashSet hashSet = new HashSet();
                    for (String str : arrayListN3) {
                        if (i4 == 16) {
                            String packageName = context.getPackageName();
                            PowerManager powerManager = (PowerManager) context.getSystemService("power");
                            if (powerManager == null || !powerManager.isIgnoringBatteryOptimizations(packageName)) {
                                hashSet.add(0);
                            } else {
                                hashSet.add(1);
                            }
                        } else if (i4 == 22) {
                            if (Build.VERSION.SDK_INT < 30) {
                                hashSet.add(2);
                            }
                            hashSet.add(Integer.valueOf(Environment.isExternalStorageManager() ? 1 : 0));
                        } else if (i4 == 23) {
                            hashSet.add(Integer.valueOf(Settings.canDrawOverlays(context) ? 1 : 0));
                        } else if (i4 == 24) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                hashSet.add(Integer.valueOf(context.getPackageManager().canRequestPackageInstalls() ? 1 : 0));
                            }
                        } else if (i4 == 27) {
                            hashSet.add(Integer.valueOf(((NotificationManager) context.getSystemService("notification")).isNotificationPolicyAccessGranted() ? 1 : 0));
                        } else if (i4 != 34) {
                            if (i4 == 9 || i4 == 32) {
                                int iH = k2.a.h(context, str);
                                i5 = i6;
                                if ((Build.VERSION.SDK_INT >= 34 ? k2.a.h(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : iH) == 0 && iH == -1) {
                                    hashSet.add(3);
                                } else if (iH == 0) {
                                    hashSet.add(1);
                                } else {
                                    hashSet.add(Integer.valueOf(i.g(this.f1297m, str)));
                                }
                            } else if (k2.a.h(context, str) != 0) {
                                hashSet.add(Integer.valueOf(i.g(this.f1297m, str)));
                            }
                            i6 = i5;
                        } else if (Build.VERSION.SDK_INT >= 31) {
                            hashSet.add(Integer.valueOf(((AlarmManager) context.getSystemService("alarm")).canScheduleExactAlarms() ? 1 : 0));
                        } else {
                            hashSet.add(1);
                        }
                        i5 = i6;
                        i6 = i5;
                    }
                    return !hashSet.isEmpty() ? i.I(hashSet).intValue() : i6;
                }
                return 1;
            }
            Log.d("permissions_handler", "No permissions found in manifest for: " + arrayListN3 + i4);
            if (i4 == 22 && Build.VERSION.SDK_INT < 30) {
                return 2;
            }
        }
        return 0;
    }

    public final boolean d() {
        ArrayList arrayListN = i.n(this.f1295k, 37);
        boolean z4 = arrayListN != null && arrayListN.contains("android.permission.WRITE_CALENDAR");
        boolean z5 = arrayListN != null && arrayListN.contains("android.permission.READ_CALENDAR");
        if (z4 && z5) {
            return true;
        }
        if (!z4) {
            Log.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if (!z5) {
            Log.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    public final void e(int i4, String str) {
        if (this.f1297m == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.f1297m.getPackageName()));
        }
        this.f1297m.startActivityForResult(intent, i4);
        this.n++;
    }
}
