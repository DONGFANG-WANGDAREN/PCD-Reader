package W2;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class c implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f2604a;

    public c(d dVar) {
        this.f2604a = dVar;
    }

    public final void onBackCancelled() {
        d dVar = this.f2604a;
        if (dVar.k("cancelBackGesture")) {
            g gVar = dVar.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                cVar.f2917j.f5658a.a("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        d dVar = this.f2604a;
        if (dVar.k("commitBackGesture")) {
            g gVar = dVar.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                cVar.f2917j.f5658a.a("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        d dVar = this.f2604a;
        if (dVar.k("updateBackGestureProgress")) {
            g gVar = dVar.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                cVar.f2917j.f5658a.a("updateBackGestureProgress", p030g3.a.a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        d dVar = this.f2604a;
        if (dVar.k("startBackGesture")) {
            g gVar = dVar.f2607l;
            gVar.c();
            X2.c cVar = gVar.f2612b;
            if (cVar != null) {
                cVar.f2917j.f5658a.a("startBackGesture", p030g3.a.a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }
}
