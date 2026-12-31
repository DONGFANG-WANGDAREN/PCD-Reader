package G3;

import L2.j0;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f488m;
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S3.b f489o;

    public h(j jVar) {
        this.f486k = 0;
        this.f489o = jVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.n = arrayDeque;
        File file = (File) jVar.f492b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new f(file));
        } else {
            this.f487l = 2;
        }
    }

    public void a() {
        j jVar = (j) this.f489o;
        Iterator it = (Iterator) this.f488m;
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((j0) jVar.f493c).invoke(next)).booleanValue()) {
                this.n = next;
                this.f487l = 1;
                return;
            }
        }
        this.f487l = 0;
    }

    public d b(File file) {
        int iOrdinal = ((k) ((j) this.f489o).f493c).ordinal();
        if (iOrdinal == 0) {
            return new g(file);
        }
        if (iOrdinal == 1) {
            return new e(file);
        }
        throw new Q1.a();
    }

    public boolean c() {
        File file;
        this.f487l = 3;
        ArrayDeque arrayDeque = (ArrayDeque) this.n;
        while (true) {
            i iVar = (i) arrayDeque.peek();
            if (iVar == null) {
                file = null;
                break;
            }
            File fileA = iVar.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(iVar.f490a) || !fileA.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file != null) {
            this.f488m = file;
            this.f487l = 1;
        } else {
            this.f487l = 2;
        }
        return this.f487l == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f486k) {
            case 0:
                int i4 = this.f487l;
                if (i4 == 0) {
                    return c();
                }
                if (i4 == 1) {
                    return true;
                }
                if (i4 == 2) {
                    return false;
                }
                throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
            default:
                if (this.f487l == -1) {
                    a();
                }
                return this.f487l == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f486k) {
            case 0:
                int i4 = this.f487l;
                if (i4 == 1) {
                    this.f487l = 0;
                    return (File) this.f488m;
                }
                if (i4 == 2 || !c()) {
                    throw new NoSuchElementException();
                }
                this.f487l = 0;
                return (File) this.f488m;
            default:
                if (this.f487l == -1) {
                    a();
                }
                if (this.f487l == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.n;
                this.n = null;
                this.f487l = -1;
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f486k) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(j jVar, byte b5) {
        this.f486k = 1;
        this.f489o = jVar;
        this.f488m = new h((j) jVar.f492b);
        this.f487l = -1;
    }
}
