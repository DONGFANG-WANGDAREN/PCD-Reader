package B2;

import C1.i;
import android.content.Context;
import h3.p;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p097w3.h;
import p100x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f178c;
    public i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T2.d f179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f180f;
    public J2.c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T2.d f181h;

    public g(Context context, String str, h3.f fVar) {
        K3.i.e(context, "context");
        K3.i.e(str, "recorderId");
        K3.i.e(fVar, "messenger");
        this.f176a = context;
        i iVar = new i(2);
        this.f178c = iVar;
        T2.d dVar = new T2.d(6);
        this.f179e = dVar;
        this.f181h = new T2.d(context, 3);
        i iVar2 = new i(fVar, "com.llfbandit.record/events/".concat(str));
        this.f177b = iVar2;
        iVar2.b0(iVar);
        i iVar3 = new i(fVar, "com.llfbandit.record/eventsRecord/".concat(str));
        this.d = iVar3;
        iVar3.b0(dVar);
        this.f180f = new p(fVar, "com.llfbandit.record/configChanged/".concat(str));
    }

    public final void a(I2.c cVar) {
        LinkedHashMap linkedHashMap = cVar.f622p;
        Map mapQ = r.q(new p097w3.c("sampleRate", Integer.valueOf(cVar.f612c)), new p097w3.c("numChannels", Integer.valueOf(cVar.d)), new p097w3.c("bitRate", Integer.valueOf(cVar.f611b)));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.putAll(mapQ);
        this.f180f.a("onConfigChanged", linkedHashMap2, null);
    }

    public final void b(I2.c cVar, M2.f fVar) {
        try {
            I2.c cVarA = cVar.a();
            J2.c cVar2 = this.g;
            K3.i.b(cVar2);
            cVar2.d(cVar);
            fVar.c(null);
            if (cVar.f612c == cVarA.f612c && cVar.d == cVarA.d && cVar.f611b == cVarA.f611b) {
                return;
            }
            a(cVar);
        } catch (Exception e5) {
            fVar.b("record", e5.getMessage(), e5.getCause());
        }
    }

    public final void c(final I2.c cVar, final M2.f fVar) {
        try {
            J2.c cVar2 = this.g;
            T2.d dVar = this.f181h;
            if (cVar2 == null) {
                dVar.r(cVar, new e(this, cVar, fVar, 0));
            } else {
                if (!cVar2.isRecording()) {
                    dVar.r(cVar, new e(this, cVar, fVar, 1));
                    return;
                }
                J2.c cVar3 = this.g;
                K3.i.b(cVar3);
                cVar3.f(new Function1() { // from class: B2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        g gVar = this.f173k;
                        T2.d dVar2 = gVar.f181h;
                        I2.c cVar4 = cVar;
                        dVar2.r(cVar4, new e(gVar, cVar4, fVar, 2));
                        return h.f9088a;
                    }
                });
            }
        } catch (Exception e5) {
            fVar.b("record", e5.getMessage(), e5.getCause());
        }
    }
}
