package com.shockwave.pdfium.util;

/* JADX INFO: loaded from: classes.dex */
public class SizeF {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4701b;

    public SizeF(float f3, float f5) {
        this.f4700a = f3;
        this.f4701b = f5;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof SizeF) {
            SizeF sizeF = (SizeF) obj;
            if (this.f4700a == sizeF.f4700a && this.f4701b == sizeF.f4701b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f4700a) ^ Float.floatToIntBits(this.f4701b);
    }

    public final String toString() {
        return this.f4700a + "x" + this.f4701b;
    }
}
