package com.baseflow.geolocator;

import J1.b;
import L1.f;
import L1.h;
import T2.d;
import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class GeolocatorLocationService extends Service {
    public static final /* synthetic */ int u = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f4563q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f4558k = new b(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4559l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4560m = 0;
    public int n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Activity f4561o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f4562p = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PowerManager.WakeLock f4564r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public WifiManager.WifiLock f4565s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public d f4566t = null;

    public final void a(L1.b bVar) {
        WifiManager wifiManager;
        PowerManager powerManager;
        b();
        if (bVar.f915f && (powerManager = (PowerManager) getApplicationContext().getSystemService("power")) != null) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "GeolocatorLocationService:Wakelock");
            this.f4564r = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            this.f4564r.acquire();
        }
        if (!bVar.f914e || (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) == null) {
            return;
        }
        WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(Build.VERSION.SDK_INT < 29 ? 3 : 4, "GeolocatorLocationService:WifiLock");
        this.f4565s = wifiLockCreateWifiLock;
        wifiLockCreateWifiLock.setReferenceCounted(false);
        this.f4565s.acquire();
    }

    public final void b() {
        PowerManager.WakeLock wakeLock = this.f4564r;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f4564r.release();
            this.f4564r = null;
        }
        WifiManager.WifiLock wifiLock = this.f4565s;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.f4565s.release();
        this.f4565s = null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.d("FlutterGeolocator", "Binding to location service.");
        return this.f4558k;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.d("FlutterGeolocator", "Creating service.");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        f fVar;
        Log.d("FlutterGeolocator", "Destroying location service.");
        this.n--;
        Log.d("FlutterGeolocator", "Stopping location service.");
        h hVar = this.f4563q;
        if (hVar != null && (fVar = this.f4562p) != null) {
            fVar.f930k.remove(hVar);
            hVar.d();
        }
        if (this.f4559l) {
            Log.d("FlutterGeolocator", "Stop service in foreground.");
            stopForeground(1);
            b();
            this.f4559l = false;
            this.f4566t = null;
        }
        this.f4562p = null;
        this.f4566t = null;
        Log.d("FlutterGeolocator", "Destroyed location service.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i5) {
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.d("FlutterGeolocator", "Unbinding from location service.");
        return super.onUnbind(intent);
    }
}
