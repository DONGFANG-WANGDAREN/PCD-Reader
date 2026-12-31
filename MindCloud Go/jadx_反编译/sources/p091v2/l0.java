package p091v2;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import p087u2.e;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends k0 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f8979k).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f8979k.iterator();
        it.getClass();
        e eVar = this.f8980l;
        eVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (eVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new l0(((SortedSet) this.f8979k).headSet(obj), this.f8980l);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f8979k;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.f8980l.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new l0(((SortedSet) this.f8979k).subSet(obj, obj2), this.f8980l);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new l0(((SortedSet) this.f8979k).tailSet(obj), this.f8980l);
    }
}
