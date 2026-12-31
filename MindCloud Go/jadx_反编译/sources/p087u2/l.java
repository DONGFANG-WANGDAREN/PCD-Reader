package p087u2;

import M.i;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p000a.a;
import p011c0.k;
import u1.n;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterator {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f8664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CharSequence f8665m;
    public final a n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8667p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ n f8668q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8663k = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8666o = 0;

    public l(n nVar, k kVar, CharSequence charSequence) {
        this.f8668q = nVar;
        this.n = (a) kVar.f4442l;
        this.f8667p = kVar.f4441k;
        this.f8665m = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        a aVar;
        a.u(this.f8663k != 4);
        int iA = i.a(this.f8663k);
        if (iA == 0) {
            return true;
        }
        if (iA != 2) {
            this.f8663k = 4;
            int i4 = this.f8666o;
            while (true) {
                int length = this.f8666o;
                if (length == -1) {
                    this.f8663k = 3;
                    string = null;
                    break;
                }
                b bVar = (b) this.f8668q.f8656a;
                CharSequence charSequence = this.f8665m;
                int length2 = charSequence.length();
                a.r(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (bVar.a(charSequence.charAt(length))) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = charSequence.length();
                    this.f8666o = -1;
                } else {
                    this.f8666o = length + 1;
                }
                int i5 = this.f8666o;
                if (i5 != i4) {
                    while (true) {
                        aVar = this.n;
                        if (i4 >= length || !aVar.a(charSequence.charAt(i4))) {
                            break;
                        }
                        i4++;
                    }
                    while (length > i4 && aVar.a(charSequence.charAt(length - 1))) {
                        length--;
                    }
                    int i6 = this.f8667p;
                    if (i6 == 1) {
                        length = charSequence.length();
                        this.f8666o = -1;
                        while (length > i4 && aVar.a(charSequence.charAt(length - 1))) {
                            length--;
                        }
                    } else {
                        this.f8667p = i6 - 1;
                    }
                    string = charSequence.subSequence(i4, length).toString();
                    break;
                }
                int i7 = i5 + 1;
                this.f8666o = i7;
                if (i7 > charSequence.length()) {
                    this.f8666o = -1;
                }
            }
            this.f8664l = string;
            if (this.f8663k != 3) {
                this.f8663k = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8663k = 2;
        String str = this.f8664l;
        this.f8664l = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
