package p008b2;

import A2.j;
import L2.AbstractC0061l;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
import k2.a;
import p017d2.z;
import p021e2.l;
import p021e2.m;
import p021e2.s;
import p053n0.n;
import p076s.b;
import p076s.c;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f4337b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f4338c = new d();

    public static AlertDialog d(Activity activity, int i4, m mVar, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i4 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(l.b(activity, i4));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i4 == 1) {
            string = resources.getString(com.mindcloudgo.go.R.string.common_google_play_services_install_button);
        } else if (i4 != 2) {
            string = i4 != 3 ? resources.getString(R.string.ok) : resources.getString(com.mindcloudgo.go.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.mindcloudgo.go.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, mVar);
        }
        String strC = l.c(activity, i4);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", j.i(i4, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        b bVar = new b();
        s.e(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        bVar.f4331k = alertDialog;
        if (onCancelListener != null) {
            bVar.f4332l = onCancelListener;
        }
        bVar.show(fragmentManager, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i4, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogD = d(googleApiActivity, i4, new m(super.a(googleApiActivity, i4, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogD == null) {
            return;
        }
        e(googleApiActivity, alertDialogD, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Context context, int i4, PendingIntent pendingIntent) {
        int i5;
        Log.w("GoogleApiAvailability", j.j("GMS core API Availability. ConnectionResult=", i4, ", tag=null"), new IllegalArgumentException());
        if (i4 == 18) {
            new i(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i4 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i4 == 6 ? l.e(context, "common_google_play_services_resolution_required_title") : l.c(context, i4);
        if (strE == null) {
            strE = context.getResources().getString(com.mindcloudgo.go.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i4 == 6 || i4 == 19) ? l.d(context, "common_google_play_services_resolution_required_text", l.a(context)) : l.b(context, i4);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        s.d(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        c cVar = new c(context, null);
        cVar.f8384k = true;
        cVar.c(16, true);
        cVar.f8379e = c.b(strE);
        n nVar = new n();
        nVar.f7455l = c.b(strD);
        cVar.d(nVar);
        PackageManager packageManager = context.getPackageManager();
        if (a.d == null) {
            a.d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (a.d.booleanValue()) {
            cVar.f8388p.icon = context.getApplicationInfo().icon;
            cVar.f8381h = 2;
            if (a.w(context)) {
                cVar.f8377b.add(new b(resources.getString(com.mindcloudgo.go.R.string.common_open_on_phone), pendingIntent));
            } else {
                cVar.g = pendingIntent;
            }
        } else {
            cVar.f8388p.icon = R.drawable.stat_sys_warning;
            cVar.f8388p.tickerText = c.b(resources.getString(com.mindcloudgo.go.R.string.common_google_play_services_notification_ticker));
            cVar.f8388p.when = System.currentTimeMillis();
            cVar.g = pendingIntent;
            cVar.f8380f = c.b(strD);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            if (i6 < 26) {
                throw new IllegalStateException();
            }
            synchronized (f4337b) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.mindcloudgo.go.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(AbstractC0061l.C(string));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            cVar.n = "com.google.android.gms.availability";
        }
        Notification notificationA = cVar.a();
        if (i4 == 1 || i4 == 2 || i4 == 3) {
            f.f4340a.set(false);
            i5 = 10436;
        } else {
            i5 = 39789;
        }
        notificationManager.notify(i5, notificationA);
    }

    public final void g(Activity activity, z zVar, int i4, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i4, new m(super.a(activity, i4, "d"), zVar, 1), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        e(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
