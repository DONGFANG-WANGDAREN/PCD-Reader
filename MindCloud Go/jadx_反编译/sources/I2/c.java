package I2;

import android.media.AudioDeviceInfo;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f612c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AudioDeviceInfo f613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f614f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f618k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f619l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f620m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f621o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LinkedHashMap f622p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f623q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f624r;

    public c(String str, String str2, int i4, int i5, int i6, AudioDeviceInfo audioDeviceInfo, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i7, boolean z10, int i8, int i9, Integer num, LinkedHashMap linkedHashMap) {
        b bVar;
        Object next;
        this.f610a = str;
        this.f611b = i4;
        this.f612c = i5;
        this.d = i6;
        this.f613e = audioDeviceInfo;
        this.f614f = z4;
        this.g = z5;
        this.f615h = z6;
        this.f616i = z7;
        this.f617j = z8;
        this.f618k = z9;
        this.f619l = i7;
        this.f620m = z10;
        this.n = i8;
        this.f621o = num;
        this.f622p = linkedHashMap;
        if (i9 != 0) {
            bVar = (i9 == 1 || i9 != 2) ? b.f608l : b.f609m;
        } else {
            bVar = b.f607k;
        }
        this.f623q = bVar;
        a.f601l.getClass();
        C3.b bVar2 = a.f605q;
        bVar2.getClass();
        K3.a aVar = new K3.a(1, bVar2);
        do {
            if (!aVar.hasNext()) {
                next = null;
                break;
            }
            next = aVar.next();
        } while (!((a) next).f606k.equals(str2));
        a aVar2 = (a) next;
        this.f624r = aVar2 == null ? a.AacLc : aVar2;
    }

    public final c a() {
        return new c(this.f610a, this.f624r.f606k, this.f611b, this.f612c, this.d, this.f613e, this.f614f, this.g, this.f615h, this.f616i, this.f617j, this.f618k, this.f619l, this.f620m, this.n, this.f623q.ordinal(), this.f621o, this.f622p);
    }
}
