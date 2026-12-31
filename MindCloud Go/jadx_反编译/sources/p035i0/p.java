package p035i0;

import java.util.Collections;
import java.util.List;
import p050m0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6136c;

    public p(String str, List list, boolean z4) {
        this.f6134a = str;
        this.f6135b = Collections.unmodifiableList(list);
        this.f6136c = z4;
    }
}
