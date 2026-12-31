package T3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator, L3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f2016k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2017l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2018m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2019o;

    public d(CharSequence charSequence) {
        K3.i.e(charSequence, "string");
        this.f2016k = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        int i5;
        int i6 = this.f2017l;
        if (i6 != 0) {
            return i6 == 1;
        }
        if (this.f2019o < 0) {
            this.f2017l = 2;
            return false;
        }
        CharSequence charSequence = this.f2016k;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i7 = this.f2018m; i7 < length2; i7++) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i4 = (cCharAt == '\r' && (i5 = i7 + 1) < charSequence.length() && charSequence.charAt(i5) == '\n') ? 2 : 1;
                length = i7;
                this.f2017l = 1;
                this.f2019o = i4;
                this.n = length;
                return true;
            }
        }
        i4 = -1;
        this.f2017l = 1;
        this.f2019o = i4;
        this.n = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2017l = 0;
        int i4 = this.n;
        int i5 = this.f2018m;
        this.f2018m = this.f2019o + i4;
        return this.f2016k.subSequence(i5, i4).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
