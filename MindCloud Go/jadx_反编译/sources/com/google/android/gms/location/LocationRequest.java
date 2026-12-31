package com.google.android.gms.location;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.lang.reflect.Method;
import java.util.Arrays;
import p021e2.s;
import p026f2.a;
import p060o2.i;
import p060o2.m;
import p069q2.j;

/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new f(25);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4612m;
    public final long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f4613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4614p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f4616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4618t;
    public final int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f4619v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final WorkSource f4620w;
    public final i x;

    public LocationRequest(int i4, long j4, long j5, long j6, long j7, long j8, int i5, float f3, boolean z4, long j9, int i6, int i7, boolean z5, WorkSource workSource, i iVar) {
        this.f4610k = i4;
        if (i4 == 105) {
            this.f4611l = Long.MAX_VALUE;
        } else {
            this.f4611l = j4;
        }
        this.f4612m = j5;
        this.n = j6;
        this.f4613o = j7 == Long.MAX_VALUE ? j8 : Math.min(Math.max(1L, j7 - SystemClock.elapsedRealtime()), j8);
        this.f4614p = i5;
        this.f4615q = f3;
        this.f4616r = z4;
        this.f4617s = j9 != -1 ? j9 : j4;
        this.f4618t = i6;
        this.u = i7;
        this.f4619v = z5;
        this.f4620w = workSource;
        this.x = iVar;
    }

    public static String b(long j4) {
        String string;
        if (j4 == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb = m.f7780b;
        synchronized (sb) {
            sb.setLength(0);
            m.a(j4, sb);
            string = sb.toString();
        }
        return string;
    }

    public final boolean a() {
        long j4 = this.n;
        return j4 > 0 && (j4 >> 1) >= this.f4611l;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        int i4 = this.f4610k;
        if (i4 != locationRequest.f4610k) {
            return false;
        }
        if ((i4 == 105 || this.f4611l == locationRequest.f4611l) && this.f4612m == locationRequest.f4612m && a() == locationRequest.a()) {
            return (!a() || this.n == locationRequest.n) && this.f4613o == locationRequest.f4613o && this.f4614p == locationRequest.f4614p && this.f4615q == locationRequest.f4615q && this.f4616r == locationRequest.f4616r && this.f4618t == locationRequest.f4618t && this.u == locationRequest.u && this.f4619v == locationRequest.f4619v && this.f4620w.equals(locationRequest.f4620w) && s.f(this.x, locationRequest.x);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4610k), Long.valueOf(this.f4611l), Long.valueOf(this.f4612m), this.f4620w});
    }

    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:80:0x014f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String toString() {
        Method method;
        int iIntValue;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i4 = this.f4610k;
        long j4 = this.n;
        if (i4 == 105) {
            sb.append(j.b(i4));
            if (j4 > 0) {
                sb.append("/");
                m.a(j4, sb);
            }
        } else {
            sb.append("@");
            if (a()) {
                m.a(this.f4611l, sb);
                sb.append("/");
                m.a(j4, sb);
            } else {
                m.a(this.f4611l, sb);
            }
            sb.append(" ");
            sb.append(j.b(this.f4610k));
        }
        if (this.f4610k == 105 || this.f4612m != this.f4611l) {
            sb.append(", minUpdateInterval=");
            sb.append(b(this.f4612m));
        }
        if (this.f4615q > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f4615q);
        }
        if (this.f4610k != 105 ? this.f4617s != this.f4611l : this.f4617s != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            sb.append(b(this.f4617s));
        }
        long j5 = this.f4613o;
        if (j5 != Long.MAX_VALUE) {
            sb.append(", duration=");
            m.a(j5, sb);
        }
        int i5 = this.f4614p;
        if (i5 != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(i5);
        }
        boolean zBooleanValue = true;
        int i6 = this.u;
        if (i6 != 0) {
            sb.append(", ");
            if (i6 == 0) {
                str2 = "THROTTLE_BACKGROUND";
            } else if (i6 == 1) {
                str2 = "THROTTLE_ALWAYS";
            } else {
                if (i6 != 2) {
                    throw new IllegalArgumentException();
                }
                str2 = "THROTTLE_NEVER";
            }
            sb.append(str2);
        }
        int i7 = this.f4618t;
        if (i7 != 0) {
            sb.append(", ");
            if (i7 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i7 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i7 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sb.append(str);
        }
        if (this.f4616r) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.f4619v) {
            sb.append(", bypass");
        }
        Method method2 = p036i2.a.d;
        WorkSource workSource = this.f4620w;
        if (method2 != null) {
            try {
                Object objInvoke = method2.invoke(workSource, null);
                s.d(objInvoke);
                zBooleanValue = ((Boolean) objInvoke).booleanValue();
            } catch (Exception e5) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e5);
                method = p036i2.a.f6211c;
                if (method != null) {
                    try {
                        Object objInvoke2 = method.invoke(workSource, null);
                        s.d(objInvoke2);
                        iIntValue = ((Integer) objInvoke2).intValue();
                    } catch (Exception e6) {
                        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e6);
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                if (iIntValue != 0) {
                    zBooleanValue = false;
                }
            }
        } else {
            method = p036i2.a.f6211c;
            if (method != null) {
                Object objInvoke3 = method.invoke(workSource, null);
                s.d(objInvoke3);
                iIntValue = ((Integer) objInvoke3).intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue != 0) {
                zBooleanValue = false;
            }
        }
        if (!zBooleanValue) {
            sb.append(", ");
            sb.append(workSource);
        }
        i iVar = this.x;
        if (iVar != null) {
            sb.append(", impersonation=");
            sb.append(iVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        int i5 = this.f4610k;
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(i5);
        long j4 = this.f4611l;
        k2.a.g0(parcel, 2, 8);
        parcel.writeLong(j4);
        long j5 = this.f4612m;
        k2.a.g0(parcel, 3, 8);
        parcel.writeLong(j5);
        k2.a.g0(parcel, 6, 4);
        parcel.writeInt(this.f4614p);
        float f3 = this.f4615q;
        k2.a.g0(parcel, 7, 4);
        parcel.writeFloat(f3);
        k2.a.g0(parcel, 8, 8);
        parcel.writeLong(this.n);
        k2.a.g0(parcel, 9, 4);
        parcel.writeInt(this.f4616r ? 1 : 0);
        k2.a.g0(parcel, 10, 8);
        parcel.writeLong(this.f4613o);
        long j6 = this.f4617s;
        k2.a.g0(parcel, 11, 8);
        parcel.writeLong(j6);
        k2.a.g0(parcel, 12, 4);
        parcel.writeInt(this.f4618t);
        k2.a.g0(parcel, 13, 4);
        parcel.writeInt(this.u);
        k2.a.g0(parcel, 15, 4);
        parcel.writeInt(this.f4619v ? 1 : 0);
        k2.a.Z(parcel, 16, this.f4620w, i4);
        k2.a.Z(parcel, 17, this.x, i4);
        k2.a.f0(parcel, iD0);
    }
}
