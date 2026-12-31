package R0;

import X.AbstractC0126a;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;
import p104z0.k;
import p104z0.x;
import p104z0.y;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class d implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f1500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1501c;
    public final int d;

    public d(SparseArray sparseArray, long j4, int i4, long j5, long j6) {
        k kVar;
        int i5;
        this.f1500b = sparseArray;
        this.f1501c = j4;
        this.d = i4;
        List list = (List) sparseArray.get(i4);
        if (list == null || list.isEmpty()) {
            kVar = null;
        } else {
            int size = list.size();
            int[] iArrCopyOf = new int[size];
            long[] jArrCopyOf = new long[size];
            long[] jArrCopyOf2 = new long[size];
            long[] jArrCopyOf3 = new long[size];
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                c cVar = (c) list.get(i7);
                jArrCopyOf3[i7] = cVar.f1496k;
                jArrCopyOf[i7] = cVar.f1497l;
            }
            while (true) {
                i5 = size - 1;
                if (i6 >= i5) {
                    break;
                }
                int i8 = i6 + 1;
                iArrCopyOf[i6] = (int) (jArrCopyOf[i8] - jArrCopyOf[i6]);
                jArrCopyOf2[i6] = jArrCopyOf3[i8] - jArrCopyOf3[i6];
                i6 = i8;
            }
            int i9 = i5;
            while (i9 > 0 && jArrCopyOf3[i9] >= j4) {
                i9--;
            }
            iArrCopyOf[i9] = (int) ((j5 + j6) - jArrCopyOf[i9]);
            jArrCopyOf2[i9] = j4 - jArrCopyOf3[i9];
            if (i9 < i5) {
                AbstractC0126a.s("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i10 = i9 + 1;
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
            }
            kVar = new k(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }
        this.f1499a = kVar;
    }

    @Override // p104z0.y
    public final boolean d() {
        List list = (List) this.f1500b.get(this.d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        k kVar = this.f1499a;
        if (kVar != null) {
            return kVar.e(j4);
        }
        z zVar = z.f9397c;
        return new x(zVar, zVar);
    }

    @Override // p104z0.y
    public final long g() {
        return this.f1501c;
    }
}
