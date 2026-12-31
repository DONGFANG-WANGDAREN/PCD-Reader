package p015d0;

import E0.a;
import S2.d;
import U.C0079d;
import X.G;
import X.n;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: renamed from: d0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0194d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f4822c;
    public final E2.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f4823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0193c f4824f;
    public C0192b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioDeviceInfo f4825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0079d f4826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4827j;

    public C0194d(Context context, a aVar, C0079d c0079d, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f4820a = applicationContext;
        this.f4821b = aVar;
        this.f4826i = c0079d;
        this.f4825h = audioDeviceInfo;
        String str = G.f2730a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.f4822c = handler;
        this.d = new E2.a(1, this);
        this.f4823e = new d(2, this);
        C0192b c0192b = C0192b.f4813c;
        String str2 = Build.MANUFACTURER;
        Uri uriFor = (str2.equals("Amazon") || str2.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f4824f = uriFor != null ? new C0193c(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final void a(C0192b c0192b) {
        if (!this.f4827j || c0192b.equals(this.g)) {
            return;
        }
        this.g = c0192b;
        x xVar = (x) this.f4821b.f326l;
        xVar.f();
        C0192b c0192b2 = xVar.g;
        if (c0192b2 == null || c0192b.equals(c0192b2)) {
            return;
        }
        xVar.g = c0192b;
        n nVar = xVar.f4906e;
        if (nVar != null) {
            nVar.e(-1, new p011c0.d(12));
        }
    }
}
