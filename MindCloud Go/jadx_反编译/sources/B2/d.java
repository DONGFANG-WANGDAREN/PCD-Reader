package B2;

import K3.i;
import g4.m;
import kotlin.jvm.functions.Function1;
import p088u3.F;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f168k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f169l;

    public /* synthetic */ d(int i4, Object obj) {
        this.f168k = i4;
        this.f169l = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        J2.f fVar;
        switch (this.f168k) {
            case 0:
                ((M2.f) this.f169l).c((String) obj);
                break;
            case 1:
                J2.b bVar = (J2.b) this.f169l;
                I2.b bVar2 = (I2.b) obj;
                i.e(bVar2, "interruption");
                if (bVar2 == I2.b.f609m && (fVar = bVar.f657c) != null && fVar.g != null && fVar.d.get()) {
                    fVar.b();
                }
                return h.f9088a;
            case 2:
                ((c4.c) this.f169l).e(null);
                break;
            case 3:
                m mVar = (m) this.f169l;
                if (((Boolean) obj).booleanValue()) {
                    g4.g gVar = mVar.f5761e;
                    if (gVar != null) {
                        gVar.pause();
                    }
                } else {
                    mVar.d();
                }
                return h.f9088a;
            case 4:
                ((Function1) this.f169l).invoke(new F(((p097w3.e) obj).f9083k));
                break;
            default:
                return obj == ((p100x3.c) this.f169l) ? "(this Collection)" : String.valueOf(obj);
        }
        return h.f9088a;
    }

    public /* synthetic */ d(c4.c cVar, c4.b bVar) {
        this.f168k = 2;
        this.f169l = cVar;
    }
}
