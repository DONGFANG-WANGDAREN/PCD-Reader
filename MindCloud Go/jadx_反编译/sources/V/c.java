package V;

import U.C0079d;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2418b;

    public /* synthetic */ c(int i4, Object obj) {
        this.f2417a = i4;
        this.f2418b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i4) {
        C0079d c0079d;
        switch (this.f2417a) {
            case 0:
                e eVar = (e) this.f2418b;
                eVar.getClass();
                if (i4 == -3 || i4 == -2) {
                    if (i4 != -2 && ((c0079d = eVar.d) == null || c0079d.f2177a != 1)) {
                        eVar.c(4);
                    } else {
                        eVar.b(0);
                        eVar.c(3);
                    }
                } else if (i4 == -1) {
                    eVar.b(-1);
                    eVar.a();
                    eVar.c(1);
                } else if (i4 == 1) {
                    eVar.c(2);
                    eVar.b(1);
                } else {
                    A2.j.s("Unknown focus change type: ", i4, "AudioFocusManager");
                }
                break;
            case 1:
                ((g4.a) this.f2418b).N(i4);
                break;
            default:
                ((g4.a) this.f2418b).N(i4);
                break;
        }
    }
}
