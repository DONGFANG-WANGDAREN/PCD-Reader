package p024f0;

import U.C0091p;
import android.net.Uri;
import java.util.ArrayList;
import p004a3.b;
import p020e0.i;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final j f5291p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f5292q;

    public l(C0091p c0091p, I i4, r rVar, ArrayList arrayList) {
        super(c0091p, i4, rVar, arrayList);
        Uri.parse(((b) i4.get(0)).f5250a);
        long j4 = rVar.f5307e;
        j jVar = j4 <= 0 ? null : new j(rVar.d, j4, null);
        this.f5291p = jVar;
        this.f5292q = jVar == null ? new b(9, new j(0L, -1L, null)) : null;
    }

    @Override // p024f0.m
    public final String c() {
        return null;
    }

    @Override // p024f0.m
    public final i d() {
        return this.f5292q;
    }

    @Override // p024f0.m
    public final j f() {
        return this.f5291p;
    }
}
