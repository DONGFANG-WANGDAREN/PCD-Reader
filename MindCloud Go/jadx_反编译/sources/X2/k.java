package X2;

import android.os.Handler;
import p015d0.B;
import p015d0.G;
import p015d0.I;
import p015d0.n;
import p015d0.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements X.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f2960k;

    public /* synthetic */ k(long j4) {
        this.f2960k = j4;
    }

    @Override // X.k
    public void invoke(Object obj) {
        p004a3.b bVar;
        B b5 = (B) obj;
        G g = b5.f4706b;
        if (b5.equals(g.f4758j) && (bVar = g.n) != null) {
            I i4 = (I) bVar.f3376l;
            i4.f4783d1 = true;
            o oVar = i4.f4773S0;
            Handler handler = oVar.f4865a;
            if (handler != null) {
                handler.post(new n(oVar, this.f2960k));
            }
        }
    }
}
