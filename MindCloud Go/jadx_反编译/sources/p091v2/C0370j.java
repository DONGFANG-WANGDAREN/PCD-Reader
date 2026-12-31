package p091v2;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: v2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0370j extends C0365e implements SortedSet {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ W f8975m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0370j(W w4, SortedMap sortedMap) {
        super(w4, sortedMap);
        this.f8975m = w4;
    }

    public SortedMap a() {
        return (SortedMap) this.f8955k;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C0370j(this.f8975m, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C0370j(this.f8975m, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C0370j(this.f8975m, a().tailMap(obj));
    }
}
