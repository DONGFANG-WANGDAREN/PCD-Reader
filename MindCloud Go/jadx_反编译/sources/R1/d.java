package R1;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import p054n1.C0297g;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1624k;

    public /* synthetic */ d(int i4) {
        this.f1624k = i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0024, code lost:
    
        if (r0 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0026, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return 1;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.f1624k) {
            case 0:
                int i4 = ((V1.b) obj).f2497e;
                int i5 = ((V1.b) obj2).f2497e;
                if (i4 == i5) {
                    return 0;
                }
                return i4 > i5 ? 1 : -1;
            default:
                C0297g c0297g = (C0297g) obj;
                C0297g c0297g2 = (C0297g) obj2;
                RecyclerView recyclerView = c0297g.d;
                if ((recyclerView == null) == (c0297g2.d == null)) {
                    boolean z4 = c0297g.f7561a;
                    if (z4 == c0297g2.f7561a) {
                        int i6 = c0297g2.f7562b - c0297g.f7562b;
                        if (i6 != 0) {
                            return i6;
                        }
                        int i7 = c0297g.f7563c - c0297g2.f7563c;
                        if (i7 != 0) {
                            return i7;
                        }
                        return 0;
                    }
                }
                break;
        }
    }
}
