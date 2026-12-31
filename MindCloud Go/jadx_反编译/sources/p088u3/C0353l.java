package p088u3;

import K3.u;
import android.webkit.ValueCallback;
import kotlin.jvm.functions.Function1;
import p056n3.g;
import p097w3.e;

/* JADX INFO: renamed from: u3.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0353l implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f8762b;

    public /* synthetic */ C0353l(Function1 function1, int i4) {
        this.f8761a = i4;
        this.f8762b = function1;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f8761a) {
            case 0:
                g gVar = (g) this.f8762b;
                u.a(1, gVar);
                gVar.invoke(new e((Boolean) obj));
                break;
            default:
                g gVar2 = (g) this.f8762b;
                u.a(1, gVar2);
                gVar2.invoke(new e((String) obj));
                break;
        }
    }
}
