package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f6342c;

    public /* synthetic */ l(k kVar, int i4, int i5) {
        this.f6340a = i5;
        this.f6342c = kVar;
        this.f6341b = i4;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z4) {
        switch (this.f6340a) {
            case 0:
                s sVar = (s) this.f6342c;
                int i4 = this.f6341b;
                if (!z4) {
                    io.flutter.plugin.editing.k kVar = sVar.f6381q;
                    if (kVar != null) {
                        kVar.b(i4);
                    }
                    break;
                } else {
                    h3.p pVar = (h3.p) sVar.f6382r.f4965l;
                    if (pVar != null) {
                        pVar.a("viewFocused", Integer.valueOf(i4), null);
                        break;
                    }
                }
                break;
            default:
                r rVar = (r) this.f6342c;
                int i5 = this.f6341b;
                if (!z4) {
                    io.flutter.plugin.editing.k kVar2 = rVar.f6360p;
                    if (kVar2 != null) {
                        kVar2.b(i5);
                    }
                    break;
                } else {
                    h3.p pVar2 = (h3.p) rVar.f6361q.f4965l;
                    if (pVar2 != null) {
                        pVar2.a("viewFocused", Integer.valueOf(i5), null);
                        break;
                    }
                }
                break;
        }
    }
}
