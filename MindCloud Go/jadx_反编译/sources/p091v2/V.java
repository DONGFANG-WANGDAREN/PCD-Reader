package p091v2;

import java.io.Serializable;
import java.util.ArrayList;
import p087u2.m;

/* JADX INFO: loaded from: classes.dex */
public final class V implements m, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8932k;

    public V() {
        r.d(2, "expectedValuesPerKey");
        this.f8932k = 2;
    }

    @Override // p087u2.m
    public final Object get() {
        return new ArrayList(this.f8932k);
    }
}
