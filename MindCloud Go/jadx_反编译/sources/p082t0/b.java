package p082t0;

import W0.c;
import W0.e;
import W0.l;
import java.nio.ByteBuffer;
import p000a.a;
import p001a0.d;
import p001a0.f;
import p001a0.g;
import p001a0.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {
    public final l n;

    public b(l lVar) {
        super(new W0.i[2], new c[2]);
        int i4 = this.g;
        f[] fVarArr = this.f3337e;
        a.u(i4 == fVarArr.length);
        for (f fVar : fVarArr) {
            fVar.h(1024);
        }
        this.n = lVar;
    }

    @Override // p001a0.i
    public final f f() {
        return new W0.i(1);
    }

    @Override // p001a0.i
    public final g g() {
        return new c(this);
    }

    @Override // p001a0.i
    public final d h(Throwable th) {
        return new W0.f("Unexpected decode error", th);
    }

    @Override // p001a0.i
    public final d i(f fVar, g gVar, boolean z4) {
        W0.i iVar = (W0.i) fVar;
        c cVar = (c) gVar;
        try {
            ByteBuffer byteBuffer = iVar.f3326o;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            l lVar = this.n;
            if (z4) {
                lVar.reset();
            }
            W0.d dVarB = lVar.b(bArrArray, 0, iLimit);
            long j4 = iVar.f3328q;
            long j5 = iVar.f2582t;
            cVar.f3331m = j4;
            cVar.f2568o = dVarB;
            if (j5 != Long.MAX_VALUE) {
                j4 = j5;
            }
            cVar.f2569p = j4;
            cVar.n = false;
            return null;
        } catch (W0.f e5) {
            return e5;
        }
    }

    @Override // W0.e
    public final void c(long j4) {
    }
}
