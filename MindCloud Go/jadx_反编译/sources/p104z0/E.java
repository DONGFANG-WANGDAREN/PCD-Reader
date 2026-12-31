package p104z0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9284c;
    public final int d;

    public E(byte[] bArr, int i4, int i5, int i6) {
        this.f9282a = i4;
        this.f9283b = bArr;
        this.f9284c = i5;
        this.d = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && E.class == obj.getClass()) {
            E e5 = (E) obj;
            if (this.f9282a == e5.f9282a && this.f9284c == e5.f9284c && this.d == e5.d && Arrays.equals(this.f9283b, e5.f9283b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f9283b) + (this.f9282a * 31)) * 31) + this.f9284c) * 31) + this.d;
    }
}
