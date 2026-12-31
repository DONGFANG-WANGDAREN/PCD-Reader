package S2;

import K3.i;
import android.net.Uri;
import android.util.Log;
import android.webkit.ValueCallback;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import p088u3.F;
import p088u3.K;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1805k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f1806l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1807m;
    public final /* synthetic */ Object n;

    public /* synthetic */ b(e eVar, Function1 function1, boolean z4) {
        this.f1807m = eVar;
        this.n = function1;
        this.f1806l = z4;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c cVar;
        switch (this.f1805k) {
            case 0:
                e eVar = (e) this.f1807m;
                Function1 function1 = (Function1) this.n;
                int[] iArr = (int[]) obj;
                i.e(iArr, "grantArray");
                Log.d(eVar.f1814k, "permissionResultCallback: args(" + iArr + ')');
                int length = iArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    if (iArr[i4] != 0) {
                        if (!this.f1806l) {
                            cVar = c.f1810m;
                        } else {
                            if (iArr.length == 0) {
                                throw new NoSuchElementException("Array is empty.");
                            }
                            if (iArr[0] == 0) {
                                cVar = c.f1809l;
                            } else {
                                cVar = c.f1810m;
                            }
                        }
                        function1.invoke(cVar);
                        return Boolean.TRUE;
                    }
                }
                cVar = c.f1808k;
                function1.invoke(cVar);
                return Boolean.TRUE;
            default:
                K k4 = (K) this.f1807m;
                ValueCallback valueCallback = (ValueCallback) this.n;
                F f3 = (F) obj;
                if (f3.d) {
                    Q2.b bVar = k4.f8703b.f8751a;
                    Throwable th = f3.f8686c;
                    Objects.requireNonNull(th);
                    bVar.getClass();
                    Q2.b.e(th);
                    return null;
                }
                List list = (List) f3.f8685b;
                Objects.requireNonNull(list);
                if (!this.f1806l) {
                    return null;
                }
                Uri[] uriArr = new Uri[list.size()];
                for (int i5 = 0; i5 < list.size(); i5++) {
                    uriArr[i5] = Uri.parse((String) list.get(i5));
                }
                valueCallback.onReceiveValue(uriArr);
                return null;
        }
    }

    public /* synthetic */ b(K k4, boolean z4, ValueCallback valueCallback) {
        this.f1807m = k4;
        this.f1806l = z4;
        this.n = valueCallback;
    }
}
