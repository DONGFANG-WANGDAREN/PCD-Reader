package com.mindcloudgo.go;

import A2.a;
import K3.i;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import p076s.c;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceConnectionService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            a.k();
            NotificationChannel notificationChannelB = a.b();
            notificationChannelB.setDescription("保持与扫描设备的连接");
            notificationChannelB.setShowBadge(false);
            ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannelB);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i5) {
        PendingIntent activity = PendingIntent.getActivity(this, 0, getPackageManager().getLaunchIntentForPackage(getPackageName()), 201326592);
        c cVar = new c(this, "device_connection_channel");
        cVar.f8379e = c.b("设备连接中");
        cVar.f8380f = c.b("正在与扫描设备保持连接...");
        cVar.f8388p.icon = android.R.drawable.ic_menu_manage;
        cVar.c(2, true);
        cVar.g = activity;
        Notification notificationA = cVar.a();
        i.d(notificationA, "build(...)");
        startForeground(1001, notificationA);
        return 1;
    }
}
