package p024f0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5247c;
    public final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f5248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f5249f;

    public a(long j4, int i4, ArrayList arrayList, List list, List list2, List list3) {
        this.f5245a = j4;
        this.f5246b = i4;
        this.f5247c = Collections.unmodifiableList(arrayList);
        this.d = Collections.unmodifiableList(list);
        this.f5248e = Collections.unmodifiableList(list2);
        this.f5249f = Collections.unmodifiableList(list3);
    }
}
