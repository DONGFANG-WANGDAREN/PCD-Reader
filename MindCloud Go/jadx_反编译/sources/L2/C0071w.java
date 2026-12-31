package L2;

import com.mindcloudgo.go.MainActivity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: L2.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0071w implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1180l;

    public /* synthetic */ C0071w(MainActivity mainActivity, int i4) {
        this.f1179k = i4;
        this.f1180l = mainActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i4 = this.f1179k;
        final int iIntValue = ((Integer) obj).intValue();
        switch (i4) {
            case 0:
                final MainActivity mainActivity = this.f1180l;
                final int i5 = 1;
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                h3.g gVar = mainActivity.f4643U;
                                if (gVar != null) {
                                    gVar.c(Integer.valueOf(iIntValue));
                                }
                                break;
                            default:
                                h3.g gVar2 = mainActivity.f4649a0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.p(new p097w3.c("id", Integer.valueOf(iIntValue))));
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final MainActivity mainActivity2 = this.f1180l;
                final int i6 = 0;
                mainActivity2.f4639Q.post(new Runnable() { // from class: L2.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                h3.g gVar = mainActivity2.f4643U;
                                if (gVar != null) {
                                    gVar.c(Integer.valueOf(iIntValue));
                                }
                                break;
                            default:
                                h3.g gVar2 = mainActivity2.f4649a0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.p(new p097w3.c("id", Integer.valueOf(iIntValue))));
                                }
                                break;
                        }
                    }
                });
                break;
        }
        return p097w3.h.f9088a;
    }
}
