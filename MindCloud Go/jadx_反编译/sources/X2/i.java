package X2;

import android.content.Context;
import io.flutter.plugin.platform.s;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2956a = new ArrayList();

    public i(W2.d dVar, String[] strArr) {
        p009b3.c cVar = (p009b3.c) C1.i.O().f205l;
        if (cVar.f4360b) {
            return;
        }
        cVar.e(dVar.getApplicationContext());
        cVar.a(dVar.getApplicationContext(), strArr);
    }

    public final c a(h hVar) {
        c cVar;
        Context context = (Context) hVar.f2953m;
        Y2.a aVar = (Y2.a) hVar.n;
        String str = (String) hVar.f2954o;
        List<String> list = (List) hVar.f2955p;
        s sVar = new s();
        boolean z4 = hVar.f2951k;
        boolean z5 = hVar.f2952l;
        if (aVar == null) {
            p009b3.c cVar2 = (p009b3.c) C1.i.O().f205l;
            if (!cVar2.f4360b) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            aVar = new Y2.a((String) ((C1.i) cVar2.f4362e).f206m, SentryThread.JsonKeys.MAIN);
        }
        ArrayList arrayList = this.f2956a;
        if (arrayList.size() == 0) {
            cVar = new c(context, null, sVar, z4, z5);
            if (str != null) {
                cVar.f2916i.f5658a.a("setInitialRoute", str, null);
            }
            cVar.f2912c.a(aVar, list);
        } else {
            c cVar3 = (c) arrayList.get(0);
            if (!cVar3.f2910a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            cVar = new c(context, cVar3.f2910a.spawn(aVar.f3132c, aVar.f3131b, str, list, c.y), sVar, z4, z5);
        }
        arrayList.add(cVar);
        cVar.f2927v.add(new g(this, cVar));
        return cVar;
    }
}
