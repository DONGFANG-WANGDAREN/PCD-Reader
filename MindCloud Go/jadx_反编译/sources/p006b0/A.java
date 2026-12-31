package p006b0;

import U.C0091p;
import android.media.MediaFormat;
import p098x0.s;

/* JADX INFO: loaded from: classes.dex */
public final class A implements s, h0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s f3946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public A f3947l;

    @Override // p098x0.s
    public final void a(long j4, long j5, C0091p c0091p, MediaFormat mediaFormat) {
        s sVar = this.f3946k;
        if (sVar != null) {
            sVar.a(j4, j5, c0091p, mediaFormat);
        }
    }

    @Override // p006b0.h0
    public final void b(int i4, Object obj) {
        if (i4 == 7) {
            this.f3946k = (s) obj;
        } else if (i4 == 8) {
            this.f3947l = (A) obj;
        } else if (i4 == 10000 && obj != null) {
            throw new ClassCastException();
        }
    }

    public final void c() {
        A a4 = this.f3947l;
        if (a4 != null) {
            a4.c();
        }
    }

    public final void d() {
        A a4 = this.f3947l;
        if (a4 != null) {
            a4.d();
        }
    }
}
