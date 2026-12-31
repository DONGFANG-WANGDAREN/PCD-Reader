package p042k;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import p038j.j;

/* JADX INFO: loaded from: classes.dex */
public final class M0 implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6951k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6952l;

    public M0(S0 s4) {
        this.f6952l = s4;
        s4.f6967a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6951k) {
            case 0:
                O0 o4 = ((Toolbar) this.f6952l).f3568U;
                j jVar = o4 == null ? null : o4.f6957l;
                if (jVar != null) {
                    jVar.collapseActionView();
                }
                break;
            default:
                S0 s4 = (S0) this.f6952l;
                if (s4.f6975k != null) {
                    s4.getClass();
                }
                break;
        }
    }

    public M0(Toolbar toolbar) {
        this.f6952l = toolbar;
    }
}
