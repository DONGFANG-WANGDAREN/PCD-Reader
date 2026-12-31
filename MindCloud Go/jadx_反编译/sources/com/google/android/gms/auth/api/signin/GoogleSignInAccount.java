package com.google.android.gms.auth.api.signin;

import H.f;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021e2.s;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new f(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f4569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f4570m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f4571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Uri f4572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f4573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f4574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f4575s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f4576t;
    public final String u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f4577v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HashSet f4578w = new HashSet();

    public GoogleSignInAccount(int i4, String str, String str2, String str3, String str4, Uri uri, String str5, long j4, String str6, ArrayList arrayList, String str7, String str8) {
        this.f4568k = i4;
        this.f4569l = str;
        this.f4570m = str2;
        this.n = str3;
        this.f4571o = str4;
        this.f4572p = uri;
        this.f4573q = str5;
        this.f4574r = j4;
        this.f4575s = str6;
        this.f4576t = arrayList;
        this.u = str7;
        this.f4577v = str8;
    }

    public static GoogleSignInAccount a(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j4 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            hashSet.add(new Scope(1, jSONArray.getString(i4)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        s.c(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j4, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f4573q = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f4575s.equals(this.f4575s)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f4576t);
        hashSet.addAll(googleSignInAccount.f4578w);
        HashSet hashSet2 = new HashSet(this.f4576t);
        hashSet2.addAll(this.f4578w);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.f4575s.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f4576t);
        hashSet.addAll(this.f4578w);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f4568k);
        k2.a.a0(parcel, 2, this.f4569l);
        k2.a.a0(parcel, 3, this.f4570m);
        k2.a.a0(parcel, 4, this.n);
        k2.a.a0(parcel, 5, this.f4571o);
        k2.a.Z(parcel, 6, this.f4572p, i4);
        k2.a.a0(parcel, 7, this.f4573q);
        k2.a.g0(parcel, 8, 8);
        parcel.writeLong(this.f4574r);
        k2.a.a0(parcel, 9, this.f4575s);
        k2.a.c0(parcel, 10, this.f4576t);
        k2.a.a0(parcel, 11, this.u);
        k2.a.a0(parcel, 12, this.f4577v);
        k2.a.f0(parcel, iD0);
    }
}
