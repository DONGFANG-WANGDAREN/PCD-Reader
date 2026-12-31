package S2;

import K3.i;
import M2.f;
import android.webkit.JsPromptResult;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import p088u3.F;
import p088u3.K;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1802k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1803l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1804m;

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f1802k = i4;
        this.f1803l = obj;
        this.f1804m = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f1802k) {
            case 0:
                f fVar = (f) this.f1803l;
                e eVar = (e) this.f1804m;
                c cVar = (c) obj;
                i.e(cVar, "askResult");
                int iOrdinal = cVar.ordinal();
                if (iOrdinal == 0) {
                    fVar.c(Integer.valueOf(eVar.c(false)));
                } else if (iOrdinal == 1) {
                    fVar.c(4);
                } else if (iOrdinal == 2) {
                    fVar.c(3);
                } else {
                    if (iOrdinal != 3) {
                        throw new Q1.a();
                    }
                    fVar.b("NullActivity", "Cannot ask for location permission.", "Looks like called from non-Activity.");
                }
                return h.f9088a;
            case 1:
                f fVar2 = (f) this.f1803l;
                e eVar2 = (e) this.f1804m;
                c cVar2 = (c) obj;
                i.e(cVar2, "askResult");
                int iOrdinal2 = cVar2.ordinal();
                int i4 = 2;
                if (iOrdinal2 == 0) {
                    boolean zE = eVar2.e();
                    boolean zF = eVar2.f();
                    if (zE && zF) {
                        i4 = 1;
                    } else if (zE) {
                        i4 = 5;
                    }
                    fVar2.c(Integer.valueOf(i4));
                } else if (iOrdinal2 == 1) {
                    fVar2.c(4);
                } else if (iOrdinal2 == 2) {
                    fVar2.c(3);
                } else {
                    if (iOrdinal2 != 3) {
                        throw new Q1.a();
                    }
                    fVar2.b("NullActivity", "Cannot ask for location permission.", "Looks like called from non-Activity.");
                }
                return h.f9088a;
            default:
                K k4 = (K) this.f1803l;
                JsPromptResult jsPromptResult = (JsPromptResult) this.f1804m;
                F f3 = (F) obj;
                if (f3.d) {
                    Q2.b bVar = k4.f8703b.f8751a;
                    Throwable th = f3.f8686c;
                    Objects.requireNonNull(th);
                    bVar.getClass();
                    Q2.b.e(th);
                    return null;
                }
                String str = (String) f3.f8685b;
                if (str != null) {
                    jsPromptResult.confirm(str);
                    return null;
                }
                jsPromptResult.cancel();
                return null;
        }
    }
}
