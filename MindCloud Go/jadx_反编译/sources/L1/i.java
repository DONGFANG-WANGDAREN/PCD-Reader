package L1;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h, LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationManager f933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f935c;
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f936e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Location f937f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K1.a f939i;

    public i(Context context, j jVar) {
        this.f933a = (LocationManager) context.getSystemService("location");
        this.f935c = jVar;
        this.d = context;
        this.f934b = new n(context, jVar);
    }

    public static boolean g(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z4 = time > 120000;
        boolean z5 = time < -120000;
        boolean z6 = time > 0;
        if (z4) {
            return true;
        }
        if (z5) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z7 = accuracy > 0.0f;
        boolean z8 = accuracy < 0.0f;
        boolean z9 = accuracy > 200.0f;
        boolean zEquals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z8) {
            return true;
        }
        if (!z6 || z7) {
            return z6 && !z9 && zEquals;
        }
        return true;
    }

    @Override // L1.h
    public final boolean a(int i4, int i5) {
        return false;
    }

    @Override // L1.h
    public final void c(J1.f fVar, J1.f fVar2) {
        LocationManager locationManager = this.f933a;
        Iterator<String> it = locationManager.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && g(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        fVar.a(location);
    }

    @Override // L1.h
    public final void d() {
        this.f936e = false;
        n nVar = this.f934b;
        LocationManager locationManager = nVar.f948b;
        if (nVar.f949c != null && locationManager != null) {
            locationManager.removeNmeaListener(nVar.d);
            locationManager.unregisterGnssStatusCallback(nVar.f950e);
            nVar.f954j = false;
        }
        this.f933a.removeUpdates(this);
    }

    @Override // L1.h
    public final void e(C1.l lVar) {
        if (this.f933a == null) {
            ((M2.f) lVar.f215l).c(Boolean.FALSE);
        } else {
            ((M2.f) lVar.f215l).c(Boolean.valueOf(h.b(this.d)));
        }
    }

    @Override // L1.h
    public final void f(Activity activity, o oVar, K1.a aVar) {
        long j4;
        float f3;
        long j5;
        int i4;
        String str;
        int i5;
        if (!h.b(this.d)) {
            aVar.onError(3);
            return;
        }
        this.f938h = oVar;
        this.f939i = aVar;
        int i6 = 5;
        j jVar = this.f935c;
        if (jVar != null) {
            float f5 = jVar.f941b;
            int i7 = jVar.f940a;
            long j6 = i7 == 1 ? Long.MAX_VALUE : jVar.f942c;
            int iA = M.i.a(i7);
            if (iA == 0 || iA == 1) {
                j4 = Long.MAX_VALUE;
                i5 = 104;
            } else {
                j4 = Long.MAX_VALUE;
                i5 = (iA == 3 || iA == 4 || iA == 5) ? 100 : 102;
            }
            f3 = f5;
            long j7 = j6;
            i4 = i5;
            i6 = i7;
            j5 = j7;
        } else {
            j4 = Long.MAX_VALUE;
            f3 = 0.0f;
            j5 = 0;
            i4 = 102;
        }
        List<String> providers = this.f933a.getProviders(true);
        if (i6 == 1) {
            str = "passive";
        } else {
            str = "fused";
            if (!providers.contains("fused") || Build.VERSION.SDK_INT < 31) {
                str = "gps";
                if (!providers.contains("gps")) {
                    str = "network";
                    if (!providers.contains("network")) {
                        str = !providers.isEmpty() ? providers.get(0) : null;
                    }
                }
            }
        }
        this.g = str;
        if (str == null) {
            aVar.onError(3);
            return;
        }
        D.c.b(j5, "intervalMillis");
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(Float.MAX_VALUE);
        if (f3 < 0.0f) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", "minUpdateDistanceMeters", fValueOf, fValueOf2));
        }
        if (f3 > Float.MAX_VALUE) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", "minUpdateDistanceMeters", fValueOf, fValueOf2));
        }
        D.c.b(j5, "minUpdateIntervalMillis");
        boolean z4 = i4 == 104 || i4 == 102 || i4 == 100;
        Object[] objArr = {Integer.valueOf(i4)};
        if (!z4) {
            throw new IllegalArgumentException(String.format("quality must be a defined QUALITY constant, not %d", objArr));
        }
        if (!((j5 == j4 && j5 == -1) ? false : true)) {
            throw new IllegalStateException("passive location requests must have an explicit minimum update interval");
        }
        p103z.b bVar = new p103z.b(j5, i4, Math.min(j5, j5), f3);
        this.f936e = true;
        this.f934b.b();
        String str2 = this.g;
        Looper mainLooper = Looper.getMainLooper();
        int i8 = p103z.a.f9271a;
        int i9 = Build.VERSION.SDK_INT;
        LocationManager locationManager = this.f933a;
        if (i9 >= 31) {
            p076s.e.b(locationManager, str2, p076s.e.d(bVar), new A.d(new Handler(mainLooper), 0), this);
            return;
        }
        try {
            if (p095w1.g.f9058a == null) {
                p095w1.g.f9058a = Class.forName("android.location.LocationRequest");
            }
            if (p095w1.g.f9059b == null) {
                Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", p095w1.g.f9058a, LocationListener.class, Looper.class);
                p095w1.g.f9059b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            LocationRequest locationRequestA = bVar.a(str2);
            if (locationRequestA != null) {
                p095w1.g.f9059b.invoke(locationManager, locationRequestA, this, mainLooper);
                return;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
        }
        locationManager.requestLocationUpdates(str2, bVar.f9273b, bVar.d, this, mainLooper);
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(List list) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            onLocationChanged((Location) list.get(i4));
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        if (str.equals(this.g)) {
            if (this.f936e) {
                this.f933a.removeUpdates(this);
            }
            K1.a aVar = this.f939i;
            if (aVar != null) {
                aVar.onError(3);
            }
            this.g = null;
        }
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i4, Bundle bundle) {
        if (i4 != 2 && i4 == 0) {
            onProviderDisabled(str);
        }
    }

    @Override // android.location.LocationListener
    public final synchronized void onLocationChanged(Location location) {
        if (g(location, this.f937f)) {
            this.f937f = location;
            if (this.f938h != null) {
                this.f934b.a(location);
                this.f938h.a(this.f937f);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onFlushComplete(int i4) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }
}
