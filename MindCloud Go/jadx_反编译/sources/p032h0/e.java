package p032h0;

import d4.a;
import java.util.Arrays;
import p077s0.f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte[] f5783t;
    public volatile boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f5784v;

    @Override // v0.k
    public final void e() {
        this.u = true;
    }

    @Override // v0.k
    public final void load() {
        try {
            this.f8434s.g(this.f8428l);
            int i4 = 0;
            int i5 = 0;
            while (i4 != -1 && !this.u) {
                byte[] bArr = this.f5783t;
                if (bArr.length < i5 + 16384) {
                    this.f5783t = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i4 = this.f8434s.read(this.f5783t, i5, 16384);
                if (i4 != -1) {
                    i5 += i4;
                }
            }
            if (!this.u) {
                this.f5784v = Arrays.copyOf(this.f5783t, i5);
            }
        } finally {
            a.c(this.f8434s);
        }
    }
}
