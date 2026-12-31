package p086u0;

import U.C0091p;
import p006b0.AbstractC0166a;
import p091v2.AbstractC0385z;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f8580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8581l;

    public h(C0091p c0091p, int i4) {
        this.f8580k = (c0091p.f2258e & 1) != 0;
        this.f8581l = AbstractC0166a.n(i4, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        return AbstractC0385z.f9014a.c(this.f8581l, hVar.f8581l).c(this.f8580k, hVar.f8580k).e();
    }
}
