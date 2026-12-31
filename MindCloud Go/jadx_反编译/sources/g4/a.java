package g4;

import L2.AbstractC0061l;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p000a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J2.a f5728c;
    public final B2.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f4.a f5729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5730f;

    public a(m mVar, J2.a aVar, B2.d dVar, int i4) {
        this.f5726a = i4;
        switch (i4) {
            case 1:
                this.f5727b = mVar;
                this.f5728c = aVar;
                this.d = dVar;
                this.f5729e = mVar.f5760c;
                h0();
                break;
            default:
                this.f5727b = mVar;
                this.f5728c = aVar;
                this.d = dVar;
                this.f5729e = mVar.f5760c;
                h0();
                break;
        }
    }

    @Override // p000a.a
    public final f4.a J() {
        switch (this.f5726a) {
            case 0:
                break;
        }
        return this.f5729e;
    }

    @Override // p000a.a
    public final J3.a K() {
        switch (this.f5726a) {
            case 0:
                break;
        }
        return this.f5728c;
    }

    @Override // p000a.a
    public final Function1 L() {
        switch (this.f5726a) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // p000a.a
    public final m M() {
        switch (this.f5726a) {
            case 0:
                break;
        }
        return this.f5727b;
    }

    @Override // p000a.a
    public final void O() {
        AudioFocusRequest audioFocusRequest;
        switch (this.f5726a) {
            case 0:
                if (P()) {
                    M().f5758a.a().abandonAudioFocus((V.c) this.f5730f);
                }
                break;
            default:
                if (P() && (audioFocusRequest = (AudioFocusRequest) this.f5730f) != null) {
                    M().f5758a.a().abandonAudioFocusRequest(audioFocusRequest);
                    break;
                }
                break;
        }
    }

    @Override // p000a.a
    public final boolean P() {
        switch (this.f5726a) {
            case 0:
                return ((V.c) this.f5730f) != null;
            default:
                return ((AudioFocusRequest) this.f5730f) != null;
        }
    }

    @Override // p000a.a
    public final void X() {
        switch (this.f5726a) {
            case 0:
                N(M().f5758a.a().requestAudioFocus((V.c) this.f5730f, 3, this.f5729e.f5358e));
                break;
            default:
                AudioManager audioManagerA = M().f5758a.a();
                AudioFocusRequest audioFocusRequest = (AudioFocusRequest) this.f5730f;
                K3.i.b(audioFocusRequest);
                N(audioManagerA.requestAudioFocus(audioFocusRequest));
                break;
        }
    }

    @Override // p000a.a
    public final void Y(f4.a aVar) {
        switch (this.f5726a) {
            case 0:
                this.f5729e = aVar;
                break;
            default:
                this.f5729e = aVar;
                break;
        }
    }

    @Override // p000a.a
    public final void h0() {
        AudioFocusRequest audioFocusRequestBuild;
        switch (this.f5726a) {
            case 0:
                this.f5730f = this.f5729e.f5358e == 0 ? null : new V.c(1, this);
                break;
            default:
                if (this.f5729e.f5358e == 0) {
                    audioFocusRequestBuild = null;
                } else {
                    AbstractC0061l.r();
                    audioFocusRequestBuild = AbstractC0061l.g(this.f5729e.f5358e).setAudioAttributes(this.f5729e.a()).setOnAudioFocusChangeListener(new V.c(2, this)).build();
                }
                this.f5730f = audioFocusRequestBuild;
                break;
        }
    }
}
