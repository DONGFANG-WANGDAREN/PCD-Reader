package T3;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class c implements S3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f2013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f2015c;

    public c(CharSequence charSequence, int i4, Function2 function2) {
        K3.i.e(charSequence, "input");
        this.f2013a = charSequence;
        this.f2014b = i4;
        this.f2015c = function2;
    }

    @Override // S3.b
    public final Iterator iterator() {
        return new b(this);
    }
}
