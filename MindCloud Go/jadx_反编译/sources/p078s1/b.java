package p078s1;

import android.os.Parcel;
import android.util.SparseIntArray;
import p057o.e;
import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final SparseIntArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f8475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8476f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8480k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new e(0), new e(0), new e(0));
    }

    @Override // p078s1.a
    public final b a() {
        Parcel parcel = this.f8475e;
        int iDataPosition = parcel.dataPosition();
        int i4 = this.f8479j;
        if (i4 == this.f8476f) {
            i4 = this.g;
        }
        return new b(parcel, iDataPosition, i4, a.f(new StringBuilder(), this.f8477h, "  "), this.f8472a, this.f8473b, this.f8474c);
    }

    @Override // p078s1.a
    public final boolean e(int i4) {
        while (this.f8479j < this.g) {
            int i5 = this.f8480k;
            if (i5 == i4) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            int i6 = this.f8479j;
            Parcel parcel = this.f8475e;
            parcel.setDataPosition(i6);
            int i7 = parcel.readInt();
            this.f8480k = parcel.readInt();
            this.f8479j += i7;
        }
        return this.f8480k == i4;
    }

    @Override // p078s1.a
    public final void h(int i4) {
        int i5 = this.f8478i;
        SparseIntArray sparseIntArray = this.d;
        Parcel parcel = this.f8475e;
        if (i5 >= 0) {
            int i6 = sparseIntArray.get(i5);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i6);
            parcel.writeInt(iDataPosition - i6);
            parcel.setDataPosition(iDataPosition);
        }
        this.f8478i = i4;
        sparseIntArray.put(i4, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i4);
    }

    public b(Parcel parcel, int i4, int i5, String str, e eVar, e eVar2, e eVar3) {
        super(eVar, eVar2, eVar3);
        this.d = new SparseIntArray();
        this.f8478i = -1;
        this.f8480k = -1;
        this.f8475e = parcel;
        this.f8476f = i4;
        this.g = i5;
        this.f8479j = i4;
        this.f8477h = str;
    }
}
