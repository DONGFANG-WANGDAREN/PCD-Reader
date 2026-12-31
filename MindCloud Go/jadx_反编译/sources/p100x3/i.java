package p100x3;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends h {
    public static int p(Iterable iterable) {
        K3.i.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
