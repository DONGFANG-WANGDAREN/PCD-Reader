package p035i0;

import U.C0091p;
import U.O;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final o f6127l;
    public final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f6128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f6129f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0091p f6130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f6131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f6132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f6133k;

    static {
        List list = Collections.EMPTY_LIST;
        f6127l = new o("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public o(String str, List list, List list2, List list3, List list4, List list5, List list6, C0091p c0091p, List list7, boolean z4, Map map, List list8) {
        super(str, list, z4);
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list2.size(); i4++) {
            Uri uri = ((n) list2.get(i4)).f6122a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        b(list6, arrayList);
        this.d = Collections.unmodifiableList(arrayList);
        this.f6128e = Collections.unmodifiableList(list2);
        Collections.unmodifiableList(list3);
        this.f6129f = Collections.unmodifiableList(list4);
        this.g = Collections.unmodifiableList(list5);
        Collections.unmodifiableList(list6);
        this.f6130h = c0091p;
        this.f6131i = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f6132j = Collections.unmodifiableMap(map);
        this.f6133k = Collections.unmodifiableList(list8);
    }

    public static void b(List list, ArrayList arrayList) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            Uri uri = ((m) list.get(i4)).f6119a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(List list, int i4, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i5 = 0; i5 < list.size(); i5++) {
            Object obj = list.get(i5);
            for (int i6 = 0; i6 < list2.size(); i6++) {
                O o4 = (O) list2.get(i6);
                if (o4.f2094l == i4 && o4.f2095m == i5) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // p050m0.a
    public final Object a(List list) {
        ArrayList arrayListC = c(this.f6128e, 0, list);
        List list2 = Collections.EMPTY_LIST;
        return new o(this.f6134a, this.f6135b, arrayListC, list2, c(this.f6129f, 1, list), c(this.g, 2, list), list2, this.f6130h, this.f6131i, this.f6136c, this.f6132j, this.f6133k);
    }
}
