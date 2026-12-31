package com.google.android.gms.location;

import E.AbstractC0009j;
import H.f;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p021e2.s;
import p026f2.a;
import p060o2.m;
import p069q2.g;
import p076s.e;

/* JADX INFO: loaded from: classes.dex */
public final class LocationResult extends a implements ReflectedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f4622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final List f4621l = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<LocationResult> CREATOR = new f(26);

    public LocationResult(List list) {
        this.f4622k = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        int i4 = Build.VERSION.SDK_INT;
        List<Location> list = this.f4622k;
        if (i4 >= 31) {
            return list.equals(locationResult.f4622k);
        }
        if (list.size() != locationResult.f4622k.size()) {
            return false;
        }
        Iterator it = locationResult.f4622k.iterator();
        for (Location location : list) {
            Location location2 = (Location) it.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !s.f(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4622k});
    }

    public final String toString() {
        String string;
        boolean zI;
        boolean zJ;
        float fG;
        boolean zK;
        float fH;
        StringBuilder sb = new StringBuilder("LocationResult");
        DecimalFormat decimalFormat = g.f8037a;
        List<Location> list = this.f4622k;
        int i4 = 100;
        sb.ensureCapacity(list.size() * 100);
        sb.append("[");
        boolean z4 = false;
        for (Location location : list) {
            DecimalFormat decimalFormat2 = g.f8038b;
            sb.ensureCapacity(i4);
            if (location == null) {
                sb.append((String) null);
            } else {
                sb.append("{");
                sb.append(location.getProvider());
                sb.append(", ");
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 31 ? e.a(location) : location.isFromMockProvider()) {
                    sb.append("mock, ");
                }
                DecimalFormat decimalFormat3 = g.f8037a;
                sb.append(decimalFormat3.format(location.getLatitude()));
                sb.append(",");
                sb.append(decimalFormat3.format(location.getLongitude()));
                if (location.hasAccuracy()) {
                    sb.append("±");
                    sb.append(decimalFormat2.format(location.getAccuracy()));
                    sb.append("m");
                }
                float fD = 0.0f;
                if (location.hasAltitude()) {
                    sb.append(", alt=");
                    sb.append(decimalFormat2.format(location.getAltitude()));
                    if (i5 >= 26) {
                        zK = AbstractC0009j.k(location);
                    } else {
                        Bundle extras = location.getExtras();
                        zK = extras != null && extras.containsKey("verticalAccuracy");
                    }
                    if (zK) {
                        sb.append("±");
                        if (i5 >= 26) {
                            fH = AbstractC0009j.h(location);
                        } else {
                            Bundle extras2 = location.getExtras();
                            fH = extras2 == null ? 0.0f : extras2.getFloat("verticalAccuracy", 0.0f);
                        }
                        sb.append(decimalFormat2.format(fH));
                    }
                    sb.append("m");
                }
                if (location.hasSpeed()) {
                    sb.append(", spd=");
                    sb.append(decimalFormat2.format(location.getSpeed()));
                    if (i5 >= 26) {
                        zJ = AbstractC0009j.j(location);
                    } else {
                        Bundle extras3 = location.getExtras();
                        zJ = extras3 != null && extras3.containsKey("speedAccuracy");
                    }
                    if (zJ) {
                        sb.append("±");
                        if (i5 >= 26) {
                            fG = AbstractC0009j.g(location);
                        } else {
                            Bundle extras4 = location.getExtras();
                            fG = extras4 == null ? 0.0f : extras4.getFloat("speedAccuracy", 0.0f);
                        }
                        sb.append(decimalFormat2.format(fG));
                    }
                    sb.append("m/s");
                }
                if (location.hasBearing()) {
                    sb.append(", brg=");
                    sb.append(decimalFormat2.format(location.getBearing()));
                    if (i5 >= 26) {
                        zI = AbstractC0009j.i(location);
                    } else {
                        Bundle extras5 = location.getExtras();
                        zI = extras5 != null && extras5.containsKey("bearingAccuracy");
                    }
                    if (zI) {
                        sb.append("±");
                        if (i5 >= 26) {
                            fD = AbstractC0009j.d(location);
                        } else {
                            Bundle extras6 = location.getExtras();
                            if (extras6 != null) {
                                fD = extras6.getFloat("bearingAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat2.format(fD));
                    }
                    sb.append("°");
                }
                Bundle extras7 = location.getExtras();
                String string2 = extras7 != null ? extras7.getString("floorLabel") : null;
                if (string2 != null) {
                    sb.append(", fl=");
                    sb.append(string2);
                }
                Bundle extras8 = location.getExtras();
                String string3 = extras8 != null ? extras8.getString("levelId") : null;
                if (string3 != null) {
                    sb.append(", lv=");
                    sb.append(string3);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                sb.append(", ert=");
                long millis = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()) + jCurrentTimeMillis;
                if (millis >= 0) {
                    string = m.f7779a.format(new Date(millis));
                } else {
                    SimpleDateFormat simpleDateFormat = m.f7779a;
                    string = Long.toString(millis);
                }
                sb.append(string);
                sb.append('}');
            }
            sb.append(", ");
            z4 = true;
            i4 = 100;
        }
        if (z4) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.c0(parcel, 1, this.f4622k);
        k2.a.f0(parcel, iD0);
    }
}
