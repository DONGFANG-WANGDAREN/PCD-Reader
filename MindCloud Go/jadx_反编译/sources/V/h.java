package V;

import L2.AbstractC0061l;
import U.C0079d;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f2433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f2434c;
    public final C0079d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2436f;

    public h(int i4, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, C0079d c0079d, boolean z4) {
        this.f2432a = i4;
        this.f2434c = handler;
        this.d = c0079d;
        this.f2435e = z4;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 26) {
            this.f2433b = new g(onAudioFocusChangeListener, handler);
        } else {
            this.f2433b = onAudioFocusChangeListener;
        }
        if (i5 >= 26) {
            this.f2436f = AbstractC0061l.g(i4).setAudioAttributes(c0079d.a()).setWillPauseWhenDucked(z4).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        } else {
            this.f2436f = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f2432a == hVar.f2432a && this.f2435e == hVar.f2435e && Objects.equals(this.f2433b, hVar.f2433b) && Objects.equals(this.f2434c, hVar.f2434c) && Objects.equals(this.d, hVar.d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2432a), this.f2433b, this.f2434c, this.d, Boolean.valueOf(this.f2435e));
    }
}
