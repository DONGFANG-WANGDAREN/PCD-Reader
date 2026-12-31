package p039j0;

import U.C0091p;
import U.H;
import X.G;
import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import p000a.a;
import p001a0.d;
import p001a0.f;
import p001a0.g;
import p001a0.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {
    public final Context n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f6863o;

    public b(Context context) {
        super(new f[1], new a[1]);
        this.n = context;
        this.f6863o = -1;
    }

    @Override // p001a0.i
    public final f f() {
        return new f(1);
    }

    @Override // p001a0.i
    public final g g() {
        return new a(this);
    }

    @Override // p001a0.i
    public final d h(Throwable th) {
        return new c("Unexpected decode error", th);
    }

    @Override // p001a0.i
    public final d i(f fVar, g gVar, boolean z4) {
        a aVar = (a) gVar;
        ByteBuffer byteBuffer = fVar.f3326o;
        byteBuffer.getClass();
        a.u(byteBuffer.hasArray());
        a.i(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f6863o;
            if (iMax == -1) {
                Context context = this.n;
                if (context != null) {
                    Point pointW = G.w(context);
                    int i4 = pointW.x;
                    int i5 = pointW.y;
                    C0091p c0091p = fVar.f3325m;
                    if (c0091p != null) {
                        int i6 = c0091p.f2251M;
                        if (i6 != -1) {
                            i4 *= i6;
                        }
                        int i7 = c0091p.f2252N;
                        if (i7 != -1) {
                            i5 *= i7;
                        }
                    }
                    iMax = (Math.max(i4, i5) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            aVar.f6861o = a.F(byteBuffer.array(), byteBuffer.remaining(), iMax);
            aVar.f3331m = fVar.f3328q;
            return null;
        } catch (H e5) {
            return new c("Could not decode image data with BitmapFactory.", e5);
        } catch (IOException e6) {
            return new c(e6);
        }
    }
}
