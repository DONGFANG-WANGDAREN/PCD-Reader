package p091v2;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: v2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0369i extends C0364d implements SortedMap {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SortedSet f8972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ W f8973p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0369i(W w4, SortedMap sortedMap) {
        super(w4, sortedMap);
        this.f8973p = w4;
    }

    public SortedSet b() {
        return new C0370j(this.f8973p, d());
    }

    @Override // p091v2.C0364d, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f8972o;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f8972o = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.f8953m;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C0369i(this.f8973p, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C0369i(this.f8973p, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C0369i(this.f8973p, d().tailMap(obj));
    }
}
