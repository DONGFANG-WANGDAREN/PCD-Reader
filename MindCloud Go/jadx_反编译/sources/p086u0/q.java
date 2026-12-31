package p086u0;

import U.U;
import X.AbstractC0126a;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f8632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f8633b;

    public q(int i4, U u, int[] iArr) {
        if (iArr.length == 0) {
            AbstractC0126a.f("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f8632a = u;
        this.f8633b = iArr;
    }
}
