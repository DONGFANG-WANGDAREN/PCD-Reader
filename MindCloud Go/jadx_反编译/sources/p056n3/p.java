package p056n3;

import C1.i;
import O.m;
import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.q;
import io.sentry.rrweb.RRWebVideoEvent;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Activity f7634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ q f7635l;

    public p(q qVar, Activity activity) {
        this.f7635l = qVar;
        this.f7634k = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f7634k != activity || activity.getApplicationContext() == null) {
            return;
        }
        ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (this.f7634k == activity) {
            o oVar = (o) this.f7635l.f7637l.f7005m;
            synchronized (oVar.f7633v) {
                try {
                    i iVar = oVar.u;
                    if (iVar == null) {
                        return;
                    }
                    r rVar = (r) iVar.f205l;
                    m mVar = oVar.n;
                    int i4 = rVar != null ? 1 : 2;
                    mVar.getClass();
                    int iA = M.i.a(i4);
                    if (iA == 0) {
                        mVar.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", "image").apply();
                    } else if (iA == 1) {
                        mVar.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", RRWebVideoEvent.EVENT_TAG).apply();
                    }
                    if (rVar != null) {
                        SharedPreferences.Editor editorEdit = oVar.n.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
                        Double d = rVar.f7638a;
                        if (d != null) {
                            editorEdit.putLong("flutter_image_picker_max_width", Double.doubleToRawLongBits(d.doubleValue()));
                        }
                        Double d5 = rVar.f7639b;
                        if (d5 != null) {
                            editorEdit.putLong("flutter_image_picker_max_height", Double.doubleToRawLongBits(d5.doubleValue()));
                        }
                        editorEdit.putInt("flutter_image_picker_image_quality", (int) rVar.f7640c);
                        editorEdit.apply();
                    }
                    Uri uri = oVar.f7632t;
                    if (uri != null) {
                        oVar.n.f1325k.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_pending_image_uri", uri.getPath()).apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(q qVar) {
        onActivityDestroyed(this.f7634k);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(q qVar) {
        onActivityStopped(this.f7634k);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(q qVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(q qVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(q qVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(q qVar) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
