package U0;

import X.G;
import io.sentry.TransactionOptions;
import java.math.BigInteger;
import p104z0.x;
import p104z0.y;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f2293a;

    public a(b bVar) {
        this.f2293a = bVar;
    }

    @Override // p104z0.y
    public final boolean d() {
        return true;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        b bVar = this.f2293a;
        long j5 = (((long) bVar.n.f2325i) * j4) / 1000000;
        long j6 = bVar.f2295l;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j5);
        long j7 = bVar.f2296m;
        z zVar = new z(j4, G.k((bigIntegerValueOf.multiply(BigInteger.valueOf(j7 - j6)).divide(BigInteger.valueOf(bVar.f2298p)).longValue() + j6) - TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION, bVar.f2295l, j7 - 1));
        return new x(zVar, zVar);
    }

    @Override // p104z0.y
    public final long g() {
        b bVar = this.f2293a;
        return (bVar.f2298p * 1000000) / ((long) bVar.n.f2325i);
    }
}
