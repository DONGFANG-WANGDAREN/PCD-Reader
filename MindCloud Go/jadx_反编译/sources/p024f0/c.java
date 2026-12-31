package p024f0;

import U.C0096v;
import U.O;
import X.G;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p050m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5255c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5257f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L1.a f5259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0096v f5260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f5261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f5262l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f5263m;

    public c(long j4, long j5, long j6, boolean z4, long j7, long j8, long j9, long j10, i iVar, L1.a aVar, C0096v c0096v, Uri uri, ArrayList arrayList) {
        this.f5253a = j4;
        this.f5254b = j5;
        this.f5255c = j6;
        this.d = z4;
        this.f5256e = j7;
        this.f5257f = j8;
        this.g = j9;
        this.f5258h = j10;
        this.f5262l = iVar;
        this.f5259i = aVar;
        this.f5261k = uri;
        this.f5260j = c0096v;
        this.f5263m = arrayList;
    }

    @Override // p050m0.a
    public final Object a(List list) {
        long j4;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new O());
        ArrayList arrayList = new ArrayList();
        long j5 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= this.f5263m.size()) {
                break;
            }
            if (((O) linkedList.peek()).f2093k != i4) {
                long jC = c(i4);
                if (jC != -9223372036854775807L) {
                    j5 += jC;
                }
            } else {
                h hVarB = b(i4);
                List list2 = hVarB.f5282c;
                O o4 = (O) linkedList.poll();
                int i5 = o4.f2093k;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i6 = o4.f2094l;
                    a aVar = (a) list2.get(i6);
                    List list3 = aVar.f5247c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((m) list3.get(o4.f2095m));
                        o4 = (O) linkedList.poll();
                        if (o4.f2093k != i5) {
                            break;
                        }
                    } while (o4.f2094l == i6);
                    j4 = j5;
                    arrayList2.add(new a(aVar.f5245a, aVar.f5246b, arrayList3, aVar.d, aVar.f5248e, aVar.f5249f));
                    if (o4.f2093k != i5) {
                        break;
                    }
                    j5 = j4;
                }
                linkedList.addFirst(o4);
                arrayList.add(new h(hVarB.f5280a, hVarB.f5281b - j4, arrayList2, hVarB.d));
                j5 = j4;
            }
            i4++;
        }
        long j6 = j5;
        long j7 = this.f5254b;
        return new c(this.f5253a, j7 != -9223372036854775807L ? j7 - j6 : -9223372036854775807L, this.f5255c, this.d, this.f5256e, this.f5257f, this.g, this.f5258h, this.f5262l, this.f5259i, this.f5260j, this.f5261k, arrayList);
    }

    public final h b(int i4) {
        return (h) this.f5263m.get(i4);
    }

    public final long c(int i4) {
        long j4;
        long j5;
        List list = this.f5263m;
        if (i4 == list.size() - 1) {
            j4 = this.f5254b;
            if (j4 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j5 = ((h) list.get(i4)).f5281b;
        } else {
            j4 = ((h) list.get(i4 + 1)).f5281b;
            j5 = ((h) list.get(i4)).f5281b;
        }
        return j4 - j5;
    }

    public final long d(int i4) {
        return G.M(c(i4));
    }
}
