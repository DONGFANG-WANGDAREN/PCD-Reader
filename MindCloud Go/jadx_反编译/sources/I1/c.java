package I1;

import h3.o;
import java.util.ArrayList;
import java.util.List;
import p017d2.m;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f570m;

    public /* synthetic */ c(int i4, int i5, Object obj) {
        this.f568k = i5;
        this.f570m = obj;
        this.f569l = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f568k) {
            case 0:
                ((o) this.f570m).c(Boolean.valueOf(this.f569l == 0));
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.f570m;
                int size = arrayList.size();
                int i4 = 0;
                if (this.f569l == 1) {
                    while (i4 < size) {
                        ((O.h) arrayList.get(i4)).b();
                        i4++;
                    }
                } else {
                    while (i4 < size) {
                        ((O.h) arrayList.get(i4)).a();
                        i4++;
                    }
                }
                break;
            default:
                ((m) this.f570m).i(this.f569l);
                break;
        }
    }

    public c(List list, int i4, Throwable th) {
        this.f568k = 1;
        D.c.c(list, "initCallbacks cannot be null");
        this.f570m = new ArrayList(list);
        this.f569l = i4;
    }
}
