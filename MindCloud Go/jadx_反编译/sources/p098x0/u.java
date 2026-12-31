package p098x0;

import android.util.Range;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f9209c;
    public Range d;

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public final void a(long j4, long j5) {
        double dDoubleValue;
        a.i(j4 != -9223372036854775807L);
        a.i(j5 != -9223372036854775807L);
        long j6 = this.f9207a;
        if (j6 != -9223372036854775807L) {
            long j7 = this.f9208b;
            if (j7 == -9223372036854775807L || j4 == j6) {
                dDoubleValue = ((Double) this.d.getUpper()).doubleValue();
            } else {
                dDoubleValue = (j5 - j7) / (j4 - j6);
            }
        } else {
            dDoubleValue = ((Double) this.d.getUpper()).doubleValue();
        }
        this.f9209c = (((Double) this.d.clamp(Double.valueOf(dDoubleValue))).doubleValue() * 0.20000000298023224d) + (this.f9209c * 0.800000011920929d);
        this.f9207a = j4;
        this.f9208b = j5;
    }

    public final void b() {
        this.f9209c = ((Double) this.d.getUpper()).doubleValue();
        this.f9207a = -9223372036854775807L;
        this.f9208b = -9223372036854775807L;
    }

    public final void c(float f3) {
        a.i(f3 > 0.0f);
        this.d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f3)));
        b();
    }
}
