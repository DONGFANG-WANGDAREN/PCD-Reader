package com.mindcloudgo.go;

import K3.i;
import L1.g;
import L2.i0;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import p097w3.c;
import p100x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class OdinCaptureService extends Service {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile OdinCaptureService f4683p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PowerManager.WakeLock f4685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4686l = "starting";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4687m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f4682o = r.q(new c("title", "Odin capture"), new c("starting", "Initialising the device. Please wait."), new c("recording", "Recording. Keep USB-C connected."), new c("stopping", "Saving. Do not disconnect the cable."), new c("saved", "Saved"), new c("incomplete", "Project data is incomplete"), new c("openFailed", "Device initialisation failed. Check USB-C and try again."), new c("streamStartFailed", "Unable to start the Odin data stream. Check USB-C and try again."), new c("streamStalled", "Odin point cloud data stopped. Scanning has ended; project data may be incomplete."), new c("detached", "USB disconnected"), new c("lowStorage", "Phone storage is low. Scanning will stop automatically soon."), new c("storageRetry", "Unable to read free storage. Retrying."), new c("lowStorageSaved", "Scanning stopped and saved due to low storage"), new c("serviceStopped", "Background capture stopped. Open the app to check the saved result."), new c("idle", "Capture stopped"));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Handler f4684q = new Handler(Looper.getMainLooper());

    public final void a(String str) {
        String strD = g.d(str);
        getSharedPreferences("odin_notifications", 0).edit().putString("resultKey", strD).apply();
        ((NotificationManager) getSystemService(NotificationManager.class)).notify(1003, g.o(this, strD, false));
    }

    public final void b() {
        if (this.f4687m) {
            i0 i0Var = i0.f1096a;
            if (i0.c()) {
                return;
            }
            Object obj = i0.f().get("message");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "采集已停止";
            }
            a(str);
            stopSelfResult(this.n);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f4683p = this;
        ((NotificationManager) getSystemService(NotificationManager.class)).cancel(1003);
        g.g(this);
        Object systemService = getSystemService("power");
        i.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, getPackageName() + ":odinCapture");
        wakeLockNewWakeLock.acquire();
        this.f4685k = wakeLockNewWakeLock;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f4687m = false;
        i0 i0Var = i0.f1096a;
        if (i0.c() && !i.a(i0.f1101h, "stopping")) {
            a("后台采集服务已停止，请打开应用查看保存结果");
        }
        f4683p = null;
        PowerManager.WakeLock wakeLock = this.f4685k;
        if (wakeLock != null && wakeLock.isHeld()) {
            wakeLock.release();
        }
        this.f4685k = null;
        if (i0.c()) {
            i0Var.h(i.a(i0.f1101h, "stopping") ? "" : "后台采集服务已停止，数据可能不完整");
        } else {
            i0.e();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i5) {
        i0 i0Var = i0.f1096a;
        Object obj = i0.f().get("message");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        String strD = g.d(str);
        this.f4686l = strD;
        startForeground(1002, g.o(this, strD, true));
        this.f4687m = true;
        this.n = i5;
        b();
        return 2;
    }
}
