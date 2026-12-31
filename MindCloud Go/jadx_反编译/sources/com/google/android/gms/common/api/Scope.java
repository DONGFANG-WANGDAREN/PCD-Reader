package com.google.android.gms.common.api;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new f(4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f4582l;

    public Scope(int i4, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("scopeUri must not be null or empty");
        }
        this.f4581k = i4;
        this.f4582l = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f4582l.equals(((Scope) obj).f4582l);
    }

    public final int hashCode() {
        return this.f4582l.hashCode();
    }

    public final String toString() {
        return this.f4582l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f4581k);
        k2.a.a0(parcel, 2, this.f4582l);
        k2.a.f0(parcel, iD0);
    }
}
