package G3;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ n f498m;

    public m(n nVar) {
        this.f498m = nVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f496k == null && !this.f497l) {
            String line = ((BufferedReader) this.f498m.f500b).readLine();
            this.f496k = line;
            if (line == null) {
                this.f497l = true;
            }
        }
        return this.f496k != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f496k;
        this.f496k = null;
        K3.i.b(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
