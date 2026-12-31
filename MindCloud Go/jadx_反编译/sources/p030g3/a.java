package p030g3;

import Y2.b;
import android.window.BackEvent;
import h3.k;
import h3.p;
import h3.v;
import java.util.Arrays;
import java.util.HashMap;
import p008b2.g;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f5658a;

    public a(b bVar, int i4) {
        switch (i4) {
            case 1:
                g gVar = new g(23);
                p pVar = new p(bVar, "flutter/navigation", k.f5975a);
                this.f5658a = pVar;
                pVar.b(gVar);
                break;
            default:
                g gVar2 = new g(22);
                p pVar2 = new p(bVar, "flutter/backgesture", v.f5984b);
                this.f5658a = pVar2;
                pVar2.b(gVar2);
                break;
        }
    }

    public static HashMap a(BackEvent backEvent) {
        HashMap map = new HashMap(3);
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        map.put("touchOffset", (Float.isNaN(touchX) || Float.isNaN(touchY)) ? null : Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY)));
        map.put("progress", Float.valueOf(backEvent.getProgress()));
        map.put("swipeEdge", Integer.valueOf(backEvent.getSwipeEdge()));
        return map;
    }
}
