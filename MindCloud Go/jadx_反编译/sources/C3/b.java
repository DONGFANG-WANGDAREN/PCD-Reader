package C3;

import A2.j;
import K3.i;
import java.io.Serializable;
import p100x3.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c implements a, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Enum[] f224k;

    public b(Enum[] enumArr) {
        i.e(enumArr, "entries");
        this.f224k = enumArr;
    }

    @Override // p100x3.c
    public final int a() {
        return this.f224k.length;
    }

    @Override // p100x3.c, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r4 = (Enum) obj;
        i.e(r4, "element");
        int iOrdinal = r4.ordinal();
        Enum[] enumArr = this.f224k;
        i.e(enumArr, "<this>");
        return ((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r4;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Enum[] enumArr = this.f224k;
        int length = enumArr.length;
        if (i4 < 0 || i4 >= length) {
            throw new IndexOutOfBoundsException(j.h(i4, length, "index: ", ", size: "));
        }
        return enumArr[i4];
    }

    @Override // p100x3.c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        i.e(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f224k;
        i.e(enumArr, "<this>");
        if (((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p100x3.c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        i.e(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f224k;
        i.e(enumArr, "<this>");
        if (((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5) {
            return iOrdinal;
        }
        return -1;
    }
}
