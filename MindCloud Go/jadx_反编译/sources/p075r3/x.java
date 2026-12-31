package p075r3;

import K3.i;
import h3.f;
import p053n0.n;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f8365a;

    public /* synthetic */ x(n nVar) {
        this.f8365a = nVar;
    }

    public static x a(f fVar, String str) {
        n nVar = new n(4);
        x xVar = new x(nVar);
        i.e(fVar, "messenger");
        i.e(str, "instanceName");
        new C1.i(fVar, str.length() > 0 ? "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents.".concat(str) : "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents", m.f8342a, 17).b0(new p030g3.n(26, xVar));
        return new x(nVar);
    }
}
