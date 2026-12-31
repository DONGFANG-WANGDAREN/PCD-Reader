package com.google.android.gms.common.api;

import H.f;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.Arrays;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import p017d2.j;
import p021e2.s;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new f(5);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f4584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final PendingIntent f4585m;
    public final p008b2.a n;

    public Status(int i4, String str, PendingIntent pendingIntent, p008b2.a aVar) {
        this.f4583k = i4;
        this.f4584l = str;
        this.f4585m = pendingIntent;
        this.n = aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f4583k == status.f4583k && s.f(this.f4584l, status.f4584l) && s.f(this.f4585m, status.f4585m) && s.f(this.n, status.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4583k), this.f4584l, this.f4585m, this.n});
    }

    public final String toString() {
        j jVar = new j(this);
        String strI = this.f4584l;
        if (strI == null) {
            int i4 = this.f4583k;
            switch (i4) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    strI = "SUCCESS_CACHE";
                    break;
                case 0:
                    strI = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strI = A2.j.i(i4, "unknown status code: ");
                    break;
                case 2:
                    strI = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strI = "SERVICE_DISABLED";
                    break;
                case 4:
                    strI = "SIGN_IN_REQUIRED";
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    strI = "INVALID_ACCOUNT";
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    strI = "RESOLUTION_REQUIRED";
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    strI = "NETWORK_ERROR";
                    break;
                case 8:
                    strI = "INTERNAL_ERROR";
                    break;
                case 10:
                    strI = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strI = "ERROR";
                    break;
                case 14:
                    strI = "INTERRUPTED";
                    break;
                case SentryLockReason.ANY /* 15 */:
                    strI = "TIMEOUT";
                    break;
                case 16:
                    strI = "CANCELED";
                    break;
                case 17:
                    strI = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strI = "DEAD_CLIENT";
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    strI = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strI = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strI = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strI = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        jVar.f0(strI, "statusCode");
        jVar.f0(this.f4585m, "resolution");
        return jVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f4583k);
        k2.a.a0(parcel, 2, this.f4584l);
        k2.a.Z(parcel, 3, this.f4585m, i4);
        k2.a.Z(parcel, 4, this.n, i4);
        k2.a.f0(parcel, iD0);
    }
}
