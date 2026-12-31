package com.shockwave.pdfium.util;

/* JADX INFO: loaded from: classes.dex */
public class Size {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4699b;

    public Size(int i4, int i5) {
        this.f4698a = i4;
        this.f4699b = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.f4698a == size.f4698a && this.f4699b == size.f4699b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f4698a;
        return ((i4 >>> 16) | (i4 << 16)) ^ this.f4699b;
    }

    public final String toString() {
        return this.f4698a + "x" + this.f4699b;
    }
}
