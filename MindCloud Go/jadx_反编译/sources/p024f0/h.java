package p024f0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5282c;
    public final List d;

    public h(String str, long j4, ArrayList arrayList, List list) {
        this.f5280a = str;
        this.f5281b = j4;
        this.f5282c = Collections.unmodifiableList(arrayList);
        this.d = Collections.unmodifiableList(list);
    }
}
