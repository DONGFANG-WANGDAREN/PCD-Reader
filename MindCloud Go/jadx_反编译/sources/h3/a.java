package h3;

import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5969c;

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f5967a = i4;
        this.f5969c = obj;
        this.f5968b = obj2;
    }

    @Override // h3.e
    public final void a(ByteBuffer byteBuffer) {
        switch (this.f5967a) {
            case 0:
                B2.b bVar = (B2.b) this.f5969c;
                try {
                    ((c) this.f5968b).V(((l) bVar.n).b(byteBuffer));
                } catch (RuntimeException e5) {
                    Log.e("BasicMessageChannel#" + ((String) bVar.f162l), "Failed to handle message reply", e5);
                    return;
                }
                break;
            default:
                p pVar = (p) this.f5969c;
                o oVar = (o) this.f5968b;
                try {
                    if (byteBuffer == null) {
                        oVar.a();
                    } else {
                        try {
                            oVar.c(pVar.f5980c.f(byteBuffer));
                        } catch (i e6) {
                            oVar.b(e6.f5972k, e6.getMessage(), e6.f5973l);
                        }
                    }
                } catch (RuntimeException e7) {
                    Log.e("MethodChannel#" + pVar.f5979b, "Failed to handle method call result", e7);
                    return;
                }
                break;
        }
    }
}
