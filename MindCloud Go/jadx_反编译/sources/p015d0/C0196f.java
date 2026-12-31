package p015d0;

import A2.j;

/* JADX INFO: renamed from: d0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0196f extends Exception {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4832l;

    public C0196f(int i4, boolean z4) {
        super(j.i(i4, "AudioOutput write failed: "));
        this.f4832l = z4;
        this.f4831k = i4;
    }
}
