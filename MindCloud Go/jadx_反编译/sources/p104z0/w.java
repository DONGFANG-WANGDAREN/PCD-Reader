package p104z0;

import D.b;
import X.G;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class w implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f9392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9394c;

    public w(long j4, long[] jArr, long[] jArr2) {
        a.i(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f9392a = new b(length, 4);
            this.f9393b = new b(length, 4);
        } else {
            int i4 = length + 1;
            b bVar = new b(i4, 4);
            this.f9392a = bVar;
            b bVar2 = new b(i4, 4);
            this.f9393b = bVar2;
            bVar.b(0L);
            bVar2.b(0L);
        }
        this.f9392a.c(jArr);
        this.f9393b.c(jArr2);
        this.f9394c = j4;
    }

    @Override // p104z0.y
    public final boolean d() {
        return this.f9393b.f226l > 0;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        b bVar = this.f9393b;
        if (bVar.f226l == 0) {
            z zVar = z.f9397c;
            return new x(zVar, zVar);
        }
        int iC = G.c(bVar, j4);
        long jD = bVar.d(iC);
        b bVar2 = this.f9392a;
        z zVar2 = new z(jD, bVar2.d(iC));
        if (jD == j4 || iC == bVar.f226l - 1) {
            return new x(zVar2, zVar2);
        }
        int i4 = iC + 1;
        return new x(zVar2, new z(bVar.d(i4), bVar2.d(i4)));
    }

    @Override // p104z0.y
    public final long g() {
        return this.f9394c;
    }
}
