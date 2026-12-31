package p054n1;

import A.f;
import B0.c;
import R1.d;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import p015d0.D;

/* JADX INFO: renamed from: n1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0298h implements Runnable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ThreadLocal f7565o = new ThreadLocal();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f7566p = new d(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f7567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7569m;
    public ArrayList n;

    public final void a(RecyclerView recyclerView, int i4, int i5) {
        if (recyclerView.f3923w && this.f7568l == 0) {
            this.f7568l = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        c cVar = recyclerView.f3902g0;
        cVar.f110a = i4;
        cVar.f111b = i5;
    }

    public final void b(long j4) {
        C0297g c0297g;
        RecyclerView recyclerView;
        ArrayList arrayList = this.n;
        ArrayList arrayList2 = this.f7567k;
        int size = arrayList2.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView2 = (RecyclerView) arrayList2.get(i5);
            int windowVisibility = recyclerView2.getWindowVisibility();
            c cVar = recyclerView2.f3902g0;
            if (windowVisibility == 0) {
                cVar.f112c = 0;
                i4 += cVar.f112c;
            }
        }
        arrayList.ensureCapacity(i4);
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i6);
            if (recyclerView3.getWindowVisibility() == 0) {
                c cVar2 = recyclerView3.f3902g0;
                Math.abs(cVar2.f110a);
                Math.abs(cVar2.f111b);
                if (cVar2.f112c * 2 > 0) {
                    if (arrayList.size() <= 0) {
                        arrayList.add(new C0297g());
                    }
                    throw null;
                }
            }
        }
        Collections.sort(arrayList, f7566p);
        if (arrayList.size() <= 0 || (recyclerView = (c0297g = (C0297g) arrayList.get(0)).d) == null) {
            return;
        }
        int i7 = c0297g.f7564e;
        if (recyclerView.n.K() > 0) {
            RecyclerView.j(recyclerView.n.J(0));
            throw null;
        }
        D d = recyclerView.f3906k;
        try {
            recyclerView.f3880G++;
            d.c(i7);
            throw null;
        } catch (Throwable th) {
            int i8 = recyclerView.f3880G - 1;
            recyclerView.f3880G = i8;
            if (i8 < 1) {
                recyclerView.f3880G = 0;
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f7567k;
        try {
            int i4 = f.f3a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i5);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f7569m);
                }
            }
            this.f7568l = 0L;
        } finally {
            this.f7568l = 0L;
            int i6 = f.f3a;
            Trace.endSection();
        }
    }
}
