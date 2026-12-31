package F1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f406c;
    public final List d;

    public f(int i4, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f404a = i4;
        this.f405b = str;
        this.f406c = Collections.unmodifiableList(arrayList);
        Collections.unmodifiableList(arrayList2);
        Collections.unmodifiableList(arrayList3);
        this.d = Collections.unmodifiableList(arrayList4);
        Collections.unmodifiableList(arrayList5);
    }
}
