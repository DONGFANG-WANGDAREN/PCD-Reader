package p088u3;

import Q2.b;
import android.webkit.JsResult;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8699k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ K f8700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ JsResult f8701m;

    public /* synthetic */ J(K k4, JsResult jsResult, int i4) {
        this.f8699k = i4;
        this.f8700l = k4;
        this.f8701m = jsResult;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        F f3 = (F) obj;
        switch (this.f8699k) {
            case 0:
                if (!f3.d) {
                    boolean zEquals = Boolean.TRUE.equals(f3.f8685b);
                    JsResult jsResult = this.f8701m;
                    if (!zEquals) {
                        jsResult.cancel();
                    } else {
                        jsResult.confirm();
                    }
                } else {
                    b bVar = this.f8700l.f8703b.f8751a;
                    Throwable th = f3.f8686c;
                    Objects.requireNonNull(th);
                    bVar.getClass();
                    b.e(th);
                }
                break;
            default:
                if (!f3.d) {
                    this.f8701m.confirm();
                } else {
                    b bVar2 = this.f8700l.f8703b.f8751a;
                    Throwable th2 = f3.f8686c;
                    Objects.requireNonNull(th2);
                    bVar2.getClass();
                    b.e(th2);
                }
                break;
        }
        return null;
    }
}
