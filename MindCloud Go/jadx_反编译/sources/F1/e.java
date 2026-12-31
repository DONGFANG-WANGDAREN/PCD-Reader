package F1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f401c;
    public final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f403f;
    public final List g;

    public e(int i4, int i5, ArrayList arrayList, d dVar, String str, ArrayList arrayList2, ArrayList arrayList3, HashMap map, HashMap map2, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6) {
        this.f399a = i4;
        this.f400b = i5;
        this.f401c = Collections.unmodifiableList(arrayList);
        this.d = dVar;
        this.f402e = str;
        Collections.unmodifiableList(arrayList2);
        Collections.unmodifiableList(arrayList3);
        this.f403f = Collections.unmodifiableMap(map);
        Collections.unmodifiableMap(map2);
        this.g = Collections.unmodifiableList(arrayList4);
        Collections.unmodifiableList(arrayList5);
        Collections.unmodifiableList(arrayList6);
    }
}
