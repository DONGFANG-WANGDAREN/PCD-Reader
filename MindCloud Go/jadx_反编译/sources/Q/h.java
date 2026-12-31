package Q;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;
import p042k.AbstractC0253m;

/* JADX INFO: loaded from: classes.dex */
public final class h extends O.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1391a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f1392b;

    public h(SwitchCompat switchCompat) {
        this.f1392b = new WeakReference(switchCompat);
    }

    @Override // O.h
    public void a() {
        switch (this.f1391a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.f1392b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    @Override // O.h
    public final void b() {
        switch (this.f1391a) {
            case 0:
                i.a((EditText) this.f1392b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.f1392b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    public h(AbstractC0253m abstractC0253m) {
        this.f1392b = new WeakReference(abstractC0253m);
    }
}
