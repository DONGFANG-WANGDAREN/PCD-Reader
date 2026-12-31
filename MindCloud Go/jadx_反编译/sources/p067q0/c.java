package p067q0;

import U.C0091p;
import U.O;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p050m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7992c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f7994f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7995h;

    public c(int i4, int i5, long j4, long j5, int i6, boolean z4, a aVar, b[] bVarArr) {
        this.f7990a = i4;
        this.f7991b = i5;
        this.g = j4;
        this.f7995h = j5;
        this.f7992c = i6;
        this.d = z4;
        this.f7993e = aVar;
        this.f7994f = bVarArr;
    }

    @Override // p050m0.a
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            O o4 = (O) arrayList.get(i4);
            b bVar2 = this.f7994f[o4.f2094l];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.a((C0091p[]) arrayList3.toArray(new C0091p[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f7984j[o4.f2095m]);
            i4++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.a((C0091p[]) arrayList3.toArray(new C0091p[0])));
        }
        return new c(this.f7990a, this.f7991b, this.g, this.f7995h, this.f7992c, this.d, this.f7993e, (b[]) arrayList2.toArray(new b[0]));
    }
}
