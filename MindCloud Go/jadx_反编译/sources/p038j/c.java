package p038j;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import p042k.C0252l0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f6762l;

    public /* synthetic */ c(k kVar, int i4) {
        this.f6761k = i4;
        this.f6762l = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f6761k) {
            case 0:
                f fVar = (f) this.f6762l;
                ArrayList arrayList = fVar.f6783r;
                if (fVar.h() && arrayList.size() > 0 && !((e) arrayList.get(0)).f6765a.f7040E) {
                    View view = fVar.y;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((e) it.next()).f6765a.b();
                        }
                    } else {
                        fVar.dismiss();
                    }
                    break;
                }
                break;
            default:
                s sVar = (s) this.f6762l;
                C0252l0 c0252l0 = sVar.f6854r;
                if (sVar.h() && !c0252l0.f7040E) {
                    View view2 = sVar.f6858w;
                    if (view2 != null && view2.isShown()) {
                        c0252l0.b();
                    } else {
                        sVar.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
