package p032h0;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5921c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5923f;

    public s(int i4, int i5, String str, String str2, String str3, String str4) {
        this.f5919a = i4;
        this.f5920b = i5;
        this.f5921c = str;
        this.d = str2;
        this.f5922e = str3;
        this.f5923f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s.class == obj.getClass()) {
            s sVar = (s) obj;
            if (this.f5919a == sVar.f5919a && this.f5920b == sVar.f5920b && TextUtils.equals(this.f5921c, sVar.f5921c) && TextUtils.equals(this.d, sVar.d) && TextUtils.equals(this.f5922e, sVar.f5922e) && TextUtils.equals(this.f5923f, sVar.f5923f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = ((this.f5919a * 31) + this.f5920b) * 31;
        String str = this.f5921c;
        int iHashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f5922e;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f5923f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }
}
