package p060o2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import p021e2.C0206c;
import p021e2.s;
import p026f2.a;
import p069q2.j;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a {
    public static final Parcelable.Creator<k> CREATOR = new f(19);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LocationRequest f7772k;

    /* JADX WARN: Code duplicated, block: B:103:0x0182  */
    /* JADX WARN: Code duplicated, block: B:108:0x0190  */
    /* JADX WARN: Code duplicated, block: B:109:0x0192  */
    /* JADX WARN: Code duplicated, block: B:111:0x0196  */
    /* JADX WARN: Code duplicated, block: B:112:0x0199  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:124:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:74:0x011d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0133  */
    /* JADX WARN: Code duplicated, block: B:88:0x015e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:91:0x0165  */
    /* JADX WARN: Code duplicated, block: B:93:0x0169  */
    /* JADX WARN: Code duplicated, block: B:95:0x016d  */
    /* JADX WARN: Code duplicated, block: B:96:0x016f  */
    /* JADX WARN: Code duplicated, block: B:99:0x017a  */
    public k(LocationRequest locationRequest, ArrayList arrayList, boolean z4, boolean z5, boolean z6, boolean z7, long j4) {
        long j5;
        int i4;
        int i5;
        int i6;
        Object[] objArr;
        int i7;
        int i8;
        int i9;
        Object[] objArr2;
        boolean z8;
        WorkSource workSource;
        i iVar;
        boolean z9;
        int i10;
        boolean z10;
        long jMin;
        boolean z11;
        Iterator it;
        int i11;
        String str;
        Method method;
        boolean z12;
        Method method2;
        String str2;
        int i12 = locationRequest.f4610k;
        long j6 = locationRequest.f4611l;
        s.a("intervalMillis must be greater than or equal to 0", j6 >= 0);
        j.a(i12);
        long j7 = locationRequest.f4612m;
        s.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", j7 == -1 || j7 >= 0);
        long j8 = locationRequest.n;
        s.a("maxUpdateDelayMillis must be greater than or equal to 0", j8 >= 0);
        long j9 = locationRequest.f4613o;
        s.a("durationMillis must be greater than 0", j9 > 0);
        int i13 = locationRequest.f4614p;
        s.a("maxUpdates must be greater than 0", i13 > 0);
        float f3 = locationRequest.f4615q;
        s.a("minUpdateDistanceMeters must be greater than or equal to 0", f3 >= 0.0f);
        boolean z13 = locationRequest.f4616r;
        long j10 = locationRequest.f4617s;
        s.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", j10 == -1 || j10 >= 0);
        int i14 = locationRequest.f4618t;
        if (i14 != 0) {
            j5 = j9;
            i4 = 1;
            if (i14 != 1) {
                if (i14 == 2) {
                    i5 = 1;
                    i6 = 2;
                } else {
                    i6 = i14;
                    i5 = 0;
                }
            }
            objArr = new Object[]{Integer.valueOf(i6)};
            if (i5 != 0) {
                throw new IllegalArgumentException(String.format("granularity %d must be a Granularity.GRANULARITY_* constant", objArr));
            }
            i7 = locationRequest.u;
            if (i7 != 0 || i7 == i4) {
                i8 = i4;
                i9 = i7;
            } else if (i7 == 2) {
                i8 = i4;
                i9 = 2;
            } else {
                i9 = i7;
                i8 = 0;
            }
            objArr2 = new Object[]{Integer.valueOf(i9)};
            if (i8 != 0) {
                throw new IllegalArgumentException(String.format("throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", objArr2));
            }
            z8 = locationRequest.f4619v;
            workSource = locationRequest.f4620w;
            iVar = locationRequest.x;
            if (iVar == null && iVar.f7767p != null) {
                throw new IllegalArgumentException();
            }
            if (arrayList != null) {
                if (arrayList.isEmpty()) {
                    workSource = null;
                } else {
                    workSource = new WorkSource();
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        C0206c c0206c = (C0206c) it.next();
                        boolean z14 = z8;
                        i11 = c0206c.f5157k;
                        str = c0206c.f5158l;
                        method = p036i2.a.f6210b;
                        int i15 = i7;
                        if (method != null) {
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            z12 = z13;
                            try {
                                method.invoke(workSource, Integer.valueOf(i11), str2);
                            } catch (Exception e5) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e5);
                            }
                        } else {
                            f3 = f3;
                            z12 = z13;
                            method2 = p036i2.a.f6209a;
                            if (method2 != null) {
                                try {
                                    method2.invoke(workSource, Integer.valueOf(i11));
                                } catch (Exception e6) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e6);
                                }
                            }
                        }
                        z8 = z14;
                        i7 = i15;
                        f3 = f3;
                        z13 = z12;
                    }
                }
            }
            boolean z15 = z8;
            int i16 = i7;
            float f5 = f3;
            z9 = z13;
            if (z4) {
                i10 = 1;
            } else {
                i10 = i14;
            }
            i16 = z5 ? 2 : i16;
            z15 = z6 ? true : z15;
            if (z7) {
                z10 = true;
            } else {
                z10 = z9;
            }
            if (j4 != Long.MAX_VALUE) {
                if (j4 != -1 || j4 >= 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                s.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z11);
                j10 = j4;
            }
            if (j7 == -1) {
                jMin = j6;
            } else if (i12 == 105) {
                jMin = j7;
            } else {
                jMin = Math.min(j7, j6);
            }
            this.f7772k = new LocationRequest(i12, j6, jMin, Math.max(j8, j6), Long.MAX_VALUE, j5, i13, f5, z10, j10 == -1 ? j6 : j10, i10, i16, z15, new WorkSource(workSource), null);
        }
        j5 = j9;
        i4 = 1;
        i5 = i4;
        i6 = i14;
        objArr = new Object[]{Integer.valueOf(i6)};
        if (i5 != 0) {
            throw new IllegalArgumentException(String.format("granularity %d must be a Granularity.GRANULARITY_* constant", objArr));
        }
        i7 = locationRequest.u;
        if (i7 != 0) {
            i8 = i4;
            i9 = i7;
        } else {
            i8 = i4;
            i9 = i7;
        }
        objArr2 = new Object[]{Integer.valueOf(i9)};
        if (i8 != 0) {
            throw new IllegalArgumentException(String.format("throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", objArr2));
        }
        z8 = locationRequest.f4619v;
        workSource = locationRequest.f4620w;
        iVar = locationRequest.x;
        if (iVar == null) {
        }
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                it = arrayList.iterator();
                while (it.hasNext()) {
                    C0206c c0206c2 = (C0206c) it.next();
                    boolean z16 = z8;
                    i11 = c0206c2.f5157k;
                    str = c0206c2.f5158l;
                    method = p036i2.a.f6210b;
                    int i17 = i7;
                    if (method != null) {
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        z12 = z13;
                        method.invoke(workSource, Integer.valueOf(i11), str2);
                    } else {
                        f3 = f3;
                        z12 = z13;
                        method2 = p036i2.a.f6209a;
                        if (method2 != null) {
                            method2.invoke(workSource, Integer.valueOf(i11));
                        }
                    }
                    z8 = z16;
                    i7 = i17;
                    f3 = f3;
                    z13 = z12;
                }
            }
        }
        boolean z17 = z8;
        int i18 = i7;
        float f6 = f3;
        z9 = z13;
        if (z4) {
            i10 = 1;
        } else {
            i10 = i14;
        }
        if (z5) {
        }
        if (z6) {
        }
        if (z7) {
            z10 = true;
        } else {
            z10 = z9;
        }
        if (j4 != Long.MAX_VALUE) {
            if (j4 != -1) {
                z11 = true;
            } else {
                z11 = true;
            }
            s.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z11);
            j10 = j4;
        }
        if (j7 == -1) {
            jMin = j6;
        } else if (i12 == 105) {
            jMin = j7;
        } else {
            jMin = Math.min(j7, j6);
        }
        this.f7772k = new LocationRequest(i12, j6, jMin, Math.max(j8, j6), Long.MAX_VALUE, j5, i13, f6, z10, j10 == -1 ? j6 : j10, i10, i18, z17, new WorkSource(workSource), null);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return s.f(this.f7772k, ((k) obj).f7772k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7772k.hashCode();
    }

    public final String toString() {
        return this.f7772k.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.Z(parcel, 1, this.f7772k, i4);
        k2.a.f0(parcel, iD0);
    }
}
