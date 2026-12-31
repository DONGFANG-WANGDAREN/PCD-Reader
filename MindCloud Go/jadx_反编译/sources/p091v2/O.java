package p091v2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p000a.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O f8922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ O[] f8923l;

    static {
        O o4 = new O("INSTANCE", 0);
        f8922k = o4;
        f8923l = new O[]{o4};
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) f8923l.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.t("no calls to next() since the last call to remove()", false);
    }
}
