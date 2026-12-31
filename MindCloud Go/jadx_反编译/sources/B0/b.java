package B0;

import X.G;
import p053n0.n;
import p104z0.s;
import p104z0.x;
import p104z0.y;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public class b implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f109c;

    public /* synthetic */ b(Object obj, long j4, int i4) {
        this.f107a = i4;
        this.f109c = obj;
        this.f108b = j4;
    }

    @Override // p104z0.y
    public final boolean d() {
        switch (this.f107a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // p104z0.y
    public final x e(long j4) {
        switch (this.f107a) {
            case 0:
                d dVar = (d) this.f109c;
                x xVarB = dVar.f119i[0].b(j4);
                int i4 = 1;
                while (true) {
                    g[] gVarArr = dVar.f119i;
                    if (i4 >= gVarArr.length) {
                        return xVarB;
                    }
                    x xVarB2 = gVarArr[i4].b(j4);
                    if (xVarB2.f9395a.f9399b < xVarB.f9395a.f9399b) {
                        xVarB = xVarB2;
                    }
                    i4++;
                }
                break;
            case 1:
                s sVar = (s) this.f109c;
                sVar.f9374k.getClass();
                n nVar = sVar.f9374k;
                long[] jArr = (long[]) nVar.f7454k;
                long[] jArr2 = (long[]) nVar.f7455l;
                int iF = G.f(jArr, G.k((((long) sVar.f9369e) * j4) / 1000000, 0L, sVar.f9373j - 1), false);
                long j5 = iF == -1 ? 0L : jArr[iF];
                long j6 = iF != -1 ? jArr2[iF] : 0L;
                int i5 = sVar.f9369e;
                long j7 = (j5 * 1000000) / ((long) i5);
                long j8 = this.f108b;
                z zVar = new z(j7, j6 + j8);
                if (j7 == j4 || iF == jArr.length - 1) {
                    return new x(zVar, zVar);
                }
                int i6 = iF + 1;
                return new x(zVar, new z((jArr[i6] * 1000000) / ((long) i5), j8 + jArr2[i6]));
            default:
                return (x) this.f109c;
        }
    }

    @Override // p104z0.y
    public final long g() {
        switch (this.f107a) {
            case 0:
                return this.f108b;
            case 1:
                return ((s) this.f109c).b();
            default:
                return this.f108b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(long j4) {
        this(j4, 0L);
        this.f107a = 2;
    }

    public b(long j4, long j5) {
        this.f107a = 2;
        this.f108b = j4;
        z zVar = j5 == 0 ? z.f9397c : new z(0L, j5);
        this.f109c = new x(zVar, zVar);
    }
}
