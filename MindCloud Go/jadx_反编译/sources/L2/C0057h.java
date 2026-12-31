package L2;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.Map;
import java.util.Objects;
import p075r3.C0340b;
import p075r3.InterfaceC0341c;
import p088u3.C0344c;

/* JADX INFO: renamed from: L2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0057h extends io.flutter.plugin.platform.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1085b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1086c;

    public C0057h(h3.f fVar) {
        super(h3.u.f5981a);
        this.f1086c = fVar;
    }

    @Override // io.flutter.plugin.platform.h
    public final io.flutter.plugin.platform.g a(Context context, int i4, Object obj) {
        switch (this.f1085b) {
            case 0:
                K3.i.e(context, "context");
                Map map = obj instanceof Map ? (Map) obj : null;
                Object obj2 = map != null ? map.get("port") : null;
                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                int iIntValue = number != null ? number.intValue() : 12346;
                Object obj3 = map != null ? map.get("codec") : null;
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null) {
                    str = "h265";
                }
                return new C0056g(context, iIntValue, str, (h3.p) this.f1086c);
            case 1:
                return new U2.b(context, (h3.f) this.f1086c, i4, (Map) obj);
            case 2:
                p075r3.r rVar = (p075r3.r) obj;
                Objects.requireNonNull(rVar);
                return new C0056g(context, ((p075r3.w) ((LongSparseArray) ((io.sentry.util.b) this.f1086c).f6746l).get(rVar.f8354a)).f8363e);
            default:
                Integer num = (Integer) obj;
                if (num == null) {
                    throw new IllegalStateException("An identifier is required to retrieve a View instance.");
                }
                Object objE = ((C0344c) this.f1086c).e(num.intValue());
                if (objE instanceof io.flutter.plugin.platform.g) {
                    return (io.flutter.plugin.platform.g) objE;
                }
                if (objE instanceof View) {
                    return new C0056g((View) objE);
                }
                throw new IllegalStateException("Unable to find a PlatformView or View instance: " + obj + ", " + objE);
        }
    }

    public C0057h(C0344c c0344c) {
        super(h3.u.f5981a);
        this.f1086c = c0344c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0057h(C1.l lVar) {
        super(h3.u.f5981a);
        K3.i.e(lVar, "messenger");
        this.f1086c = new h3.p(lVar, "front-usb-camera-preview/stats");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0057h(io.sentry.util.b bVar) {
        super(C0340b.a());
        InterfaceC0341c.f8314f.getClass();
        this.f1086c = bVar;
    }
}
