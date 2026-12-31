package p008b2;

import H.f;
import M.j;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.Arrays;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import p021e2.s;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p026f2.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4329l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final PendingIntent f4330m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f4327o = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new f(2);

    public a(int i4, int i5, PendingIntent pendingIntent, String str) {
        this.f4328k = i4;
        this.f4329l = i5;
        this.f4330m = pendingIntent;
        this.n = str;
    }

    public static String a(int i4) {
        if (i4 == 99) {
            return "UNFINISHED";
        }
        if (i4 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i4) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case j.STRING_FIELD_NUMBER /* 5 */:
                return "INVALID_ACCOUNT";
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RESOLUTION_REQUIRED";
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i4) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case SentryLockReason.ANY /* 15 */:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return A2.j.j("UNKNOWN_ERROR_CODE(", i4, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4329l == aVar.f4329l && s.f(this.f4330m, aVar.f4330m) && s.f(this.n, aVar.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4329l), this.f4330m, this.n});
    }

    public final String toString() {
        p017d2.j jVar = new p017d2.j(this);
        jVar.f0(a(this.f4329l), "statusCode");
        jVar.f0(this.f4330m, "resolution");
        jVar.f0(this.n, "message");
        return jVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f4328k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f4329l);
        k2.a.Z(parcel, 3, this.f4330m, i4);
        k2.a.a0(parcel, 4, this.n);
        k2.a.f0(parcel, iD0);
    }

    public a(int i4) {
        this(1, i4, null, null);
    }

    public a(int i4, PendingIntent pendingIntent) {
        this(1, i4, pendingIntent, null);
    }
}
