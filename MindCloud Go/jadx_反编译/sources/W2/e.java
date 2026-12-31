package W2;

import android.os.Build;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements io.flutter.embedding.engine.renderer.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2610b;

    public /* synthetic */ e(int i4, Object obj) {
        this.f2609a = i4;
        this.f2610b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
        switch (this.f2609a) {
            case 0:
                ((g) this.f2610b).f2611a.getClass();
                break;
            case 1:
                n nVar = (n) this.f2610b;
                nVar.f2650p = false;
                Iterator it = nVar.f2649o.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.k) it.next()).a();
                }
                break;
            default:
                ((io.flutter.embedding.engine.renderer.j) this.f2610b).d = false;
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        switch (this.f2609a) {
            case 0:
                g gVar = (g) this.f2610b;
                d dVar = gVar.f2611a;
                if (Build.VERSION.SDK_INT >= 29) {
                    dVar.reportFullyDrawn();
                } else {
                    dVar.getClass();
                }
                gVar.g = true;
                break;
            case 1:
                n nVar = (n) this.f2610b;
                nVar.f2650p = true;
                Iterator it = nVar.f2649o.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.k) it.next()).b();
                }
                break;
            default:
                ((io.flutter.embedding.engine.renderer.j) this.f2610b).d = true;
                break;
        }
    }
}
