package p091v2;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p000a.a;

/* JADX INFO: renamed from: v2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0363c implements Iterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8946k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Iterator f8947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f8948m;
    public final /* synthetic */ Object n;

    public C0363c(C0372l c0372l) {
        this.n = c0372l;
        Collection collection = c0372l.f8982l;
        this.f8948m = collection;
        this.f8947l = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        C0372l c0372l = (C0372l) this.n;
        c0372l.b();
        if (c0372l.f8982l != ((Collection) this.f8948m)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8946k) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.f8947l.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f8946k) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f8947l.next();
                this.f8948m = (Collection) entry.getValue();
                return ((C0364d) this.n).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f8947l.next();
                this.f8948m = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f8947l.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8946k) {
            case 0:
                a.t("no calls to next() since the last call to remove()", ((Collection) this.f8948m) != null);
                this.f8947l.remove();
                ((C0364d) this.n).n.f8933o -= ((Collection) this.f8948m).size();
                ((Collection) this.f8948m).clear();
                this.f8948m = null;
                break;
            case 1:
                a.t("no calls to next() since the last call to remove()", ((Map.Entry) this.f8948m) != null);
                Collection collection = (Collection) ((Map.Entry) this.f8948m).getValue();
                this.f8947l.remove();
                ((C0365e) this.n).f8956l.f8933o -= collection.size();
                collection.clear();
                this.f8948m = null;
                break;
            default:
                this.f8947l.remove();
                C0372l c0372l = (C0372l) this.n;
                c0372l.f8984o.f8933o--;
                c0372l.c();
                break;
        }
    }

    public C0363c(C0372l c0372l, ListIterator listIterator) {
        this.n = c0372l;
        this.f8948m = c0372l.f8982l;
        this.f8947l = listIterator;
    }

    public C0363c(C0365e c0365e, Iterator it) {
        this.f8947l = it;
        this.n = c0365e;
    }

    public C0363c(C0364d c0364d) {
        this.n = c0364d;
        this.f8947l = c0364d.f8953m.entrySet().iterator();
    }
}
