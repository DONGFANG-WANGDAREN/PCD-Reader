package p054n1;

import A2.j;
import java.util.ArrayList;

/* JADX INFO: renamed from: n1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0292b extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f7530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f7531f;
    public ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f7532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f7533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f7534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f7535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f7536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f7537m;
    public ArrayList n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f7538o;

    public static void c(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    @Override // p054n1.r
    public final void a() {
        ArrayList arrayList = this.f7533i;
        ArrayList arrayList2 = this.f7534j;
        ArrayList arrayList3 = this.f7531f;
        ArrayList arrayList4 = this.f7535k;
        ArrayList arrayList5 = this.f7532h;
        ArrayList arrayList6 = this.f7530e;
        ArrayList arrayList7 = this.g;
        int size = arrayList7.size() - 1;
        if (size >= 0) {
            j.r(arrayList7.get(size));
            throw null;
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            if (arrayList6.get(size2) != null) {
                throw new ClassCastException();
            }
            if (this.f7578a != null) {
                throw null;
            }
            arrayList6.remove(size2);
        }
        int size3 = arrayList3.size() - 1;
        if (size3 >= 0) {
            arrayList3.get(size3).getClass();
            throw new ClassCastException();
        }
        int size4 = arrayList5.size() - 1;
        if (size4 >= 0) {
            j.r(arrayList5.get(size4));
            throw null;
        }
        arrayList5.clear();
        if (b()) {
            for (int size5 = arrayList2.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList2.get(size5);
                int size6 = arrayList8.size() - 1;
                if (size6 >= 0) {
                    j.r(arrayList8.get(size6));
                    throw null;
                }
            }
            for (int size7 = arrayList.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList.get(size7);
                int size8 = arrayList9.size() - 1;
                if (size8 >= 0) {
                    arrayList9.get(size8).getClass();
                    throw new ClassCastException();
                }
            }
            for (int size9 = arrayList4.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList4.get(size9);
                int size10 = arrayList10.size() - 1;
                if (size10 >= 0) {
                    j.r(arrayList10.get(size10));
                    throw null;
                }
            }
            c(this.n);
            c(this.f7537m);
            c(this.f7536l);
            c(this.f7538o);
            ArrayList arrayList11 = this.f7579b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // p054n1.r
    public final boolean b() {
        return (this.f7531f.isEmpty() && this.f7532h.isEmpty() && this.g.isEmpty() && this.f7530e.isEmpty() && this.f7537m.isEmpty() && this.n.isEmpty() && this.f7536l.isEmpty() && this.f7538o.isEmpty() && this.f7534j.isEmpty() && this.f7533i.isEmpty() && this.f7535k.isEmpty()) ? false : true;
    }
}
