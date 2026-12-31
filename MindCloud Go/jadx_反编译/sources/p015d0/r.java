package p015d0;

import A2.j;
import U.C0091p;

/* JADX INFO: loaded from: classes.dex */
public final class r extends Exception {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0091p f4871m;

    public r(int i4, C0091p c0091p, boolean z4) {
        super(j.i(i4, "AudioTrack write failed: "));
        this.f4870l = z4;
        this.f4869k = i4;
        this.f4871m = c0091p;
    }
}
