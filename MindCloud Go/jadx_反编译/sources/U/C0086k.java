package U;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: U.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0086k implements Parcelable {
    public static final Parcelable.Creator<C0086k> CREATOR = new C0085j(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final UUID f2198l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f2199m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final byte[] f2200o;

    public C0086k(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f2198l = uuid;
        this.f2199m = str;
        str2.getClass();
        this.n = G.n(str2);
        this.f2200o = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0086k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0086k c0086k = (C0086k) obj;
        return Objects.equals(this.f2199m, c0086k.f2199m) && Objects.equals(this.n, c0086k.n) && Objects.equals(this.f2198l, c0086k.f2198l) && Arrays.equals(this.f2200o, c0086k.f2200o);
    }

    public final int hashCode() {
        if (this.f2197k == 0) {
            int iHashCode = this.f2198l.hashCode() * 31;
            String str = this.f2199m;
            this.f2197k = Arrays.hashCode(this.f2200o) + ((this.n.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
        }
        return this.f2197k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        UUID uuid = this.f2198l;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f2199m);
        parcel.writeString(this.n);
        parcel.writeByteArray(this.f2200o);
    }

    public C0086k(Parcel parcel) {
        this.f2198l = new UUID(parcel.readLong(), parcel.readLong());
        this.f2199m = parcel.readString();
        String string = parcel.readString();
        String str = X.G.f2730a;
        this.n = string;
        this.f2200o = parcel.createByteArray();
    }
}
