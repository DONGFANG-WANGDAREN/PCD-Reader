package D2;

import B2.d;
import K3.i;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Integer[] f238i = {4, 8, 3, 5, 2, 1, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J2.a f239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioManager f241c;
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f243f;
    public b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioFocusRequest f244h;

    public c(Context context, J2.a aVar, d dVar) {
        i.e(context, "context");
        this.f239a = aVar;
        this.f240b = dVar;
        Object systemService = context.getSystemService("audio");
        i.c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f241c = (AudioManager) systemService;
        this.d = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [D2.b, android.media.AudioManager$OnAudioFocusChangeListener] */
    public final void a(I2.c cVar, boolean z4) {
        final I2.b bVar;
        i.e(cVar, "config");
        AudioManager audioManager = this.f241c;
        if (z4 && (bVar = cVar.f623q) != I2.b.f607k) {
            ?? r4 = new AudioManager.OnAudioFocusChangeListener() { // from class: D2.b
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i4) {
                    boolean zContains = k.j(-1, -2, -3).contains(Integer.valueOf(i4));
                    c cVar2 = this.f236a;
                    if (zContains) {
                        cVar2.f239a.invoke();
                    } else if (i4 == 1) {
                        cVar2.f240b.invoke(bVar);
                    }
                }
            };
            this.g = r4;
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest.Builder acceptsDelayedFocusGain = A2.a.d().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build()).setAcceptsDelayedFocusGain(true);
                b bVar2 = this.g;
                i.b(bVar2);
                AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(bVar2, new Handler(Looper.getMainLooper())).build();
                this.f244h = audioFocusRequestBuild;
                i.b(audioFocusRequestBuild);
                audioManager.requestAudioFocus(audioFocusRequestBuild);
            } else {
                audioManager.requestAudioFocus(r4, 0, 1);
            }
        }
        if (cVar.f617j) {
            c(true);
        }
        int i4 = cVar.n;
        if (i4 != 0) {
            audioManager.setMode(i4);
        }
        if (cVar.f620m) {
            audioManager.setSpeakerphoneOn(true);
        }
    }

    public final void b(I2.c cVar) {
        int i4 = Build.VERSION.SDK_INT;
        AudioManager audioManager = this.f241c;
        if (i4 >= 26) {
            AudioFocusRequest audioFocusRequest = this.f244h;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
                this.f244h = null;
            }
        } else {
            b bVar = this.g;
            if (bVar != null) {
                audioManager.abandonAudioFocus(bVar);
            }
        }
        this.g = null;
        if (cVar == null) {
            return;
        }
        if (cVar.f617j) {
            c(false);
        }
        if (cVar.n != 0) {
            audioManager.setMode(this.f242e);
        }
        if (cVar.f620m) {
            audioManager.setSpeakerphoneOn(this.f243f);
        }
    }

    public final void c(boolean z4) {
        int iIntValue;
        for (int i4 = 0; i4 < 7; i4++) {
            int iIntValue2 = f238i[i4].intValue();
            if (z4) {
                iIntValue = -100;
            } else {
                Integer num = (Integer) this.d.get(Integer.valueOf(iIntValue2));
                iIntValue = num != null ? num.intValue() : 100;
            }
            this.f241c.setStreamVolume(iIntValue2, iIntValue, 0);
        }
    }
}
