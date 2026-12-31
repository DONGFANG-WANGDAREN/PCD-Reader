package J1;

import A2.j;
import L1.o;
import android.location.Location;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements K1.a, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M2.f f652b;

    public /* synthetic */ f(M2.f fVar, int i4) {
        this.f651a = i4;
        this.f652b = fVar;
    }

    @Override // L1.o
    public void a(Location location) {
        this.f652b.c(d4.a.U(location));
    }

    @Override // K1.a
    public void onError(int i4) {
        switch (this.f651a) {
            case 1:
                this.f652b.b(j.e(i4), j.d(i4), null);
                break;
            default:
                this.f652b.b(j.e(i4), j.d(i4), null);
                break;
        }
    }
}
