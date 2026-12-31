package J1;

import A2.j;
import L1.h;
import L1.o;
import android.location.Location;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements o, K1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W0 f647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f649c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M2.f f650e;

    public /* synthetic */ e(W0 w4, boolean[] zArr, h hVar, String str, M2.f fVar) {
        this.f647a = w4;
        this.f648b = zArr;
        this.f649c = hVar;
        this.d = str;
        this.f650e = fVar;
    }

    @Override // L1.o
    public void a(Location location) {
        boolean[] zArr = this.f648b;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        W0 w4 = this.f647a;
        CopyOnWriteArrayList copyOnWriteArrayList = ((L1.f) w4.f7005m).f930k;
        h hVar = this.f649c;
        copyOnWriteArrayList.remove(hVar);
        hVar.d();
        ((HashMap) w4.f7006o).remove(this.d);
        this.f650e.c(d4.a.U(location));
    }

    @Override // K1.a
    public void onError(int i4) {
        boolean[] zArr = this.f648b;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        W0 w4 = this.f647a;
        CopyOnWriteArrayList copyOnWriteArrayList = ((L1.f) w4.f7005m).f930k;
        h hVar = this.f649c;
        copyOnWriteArrayList.remove(hVar);
        hVar.d();
        ((HashMap) w4.f7006o).remove(this.d);
        this.f650e.b(j.e(i4), j.d(i4), null);
    }
}
