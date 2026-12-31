package L2;

import com.mindcloudgo.go.MainActivity;
import p006b0.C0189y;
import p006b0.SurfaceHolderCallbackC0190z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f984m;

    public /* synthetic */ I(Object obj, boolean z4, int i4) {
        this.f982k = i4;
        this.f983l = obj;
        this.f984m = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f982k;
        boolean z4 = this.f984m;
        Object obj = this.f983l;
        switch (i4) {
            case 0:
                MainActivity.Companion companion = MainActivity.f4623n0;
                ((M2.f) obj).c(Boolean.valueOf(z4));
                break;
            case 1:
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                ((M2.f) obj).c(Boolean.valueOf(z4));
                break;
            case 2:
                MainActivity.Companion companion3 = MainActivity.f4623n0;
                ((M2.f) obj).c(Boolean.valueOf(z4));
                break;
            case 3:
                MainActivity.Companion companion4 = MainActivity.f4623n0;
                ((M2.f) obj).c(Boolean.valueOf(z4));
                break;
            case 4:
                MainActivity.Companion companion5 = MainActivity.f4623n0;
                ((M2.f) obj).c(Boolean.valueOf(z4));
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                MainActivity.Companion companion6 = MainActivity.f4623n0;
                ((M2.f) obj).c(Boolean.valueOf(z4));
                break;
            default:
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = ((p015d0.o) obj).f4866b;
                String str = X.G.f2730a;
                p006b0.E e5 = surfaceHolderCallbackC0190z.f4322k;
                if (e5.f3979b0 != z4) {
                    e5.f3979b0 = z4;
                    e5.n.e(23, new C0189y(0, z4));
                    break;
                }
                break;
        }
    }
}
