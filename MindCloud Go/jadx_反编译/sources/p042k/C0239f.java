package p042k;

import android.content.Context;
import android.view.View;
import com.mindcloudgo.go.R;
import p038j.i;
import p038j.k;
import p038j.n;
import p038j.t;

/* JADX INFO: renamed from: k.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0239f extends n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7032l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0245i f7033m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0239f(C0245i c0245i, Context context, i iVar, View view) {
        super(context, iVar, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f7033m = c0245i;
        this.f6840f = 8388613;
        p030g3.n nVar = c0245i.f7060F;
        this.f6841h = nVar;
        k kVar = this.f6842i;
        if (kVar != null) {
            kVar.j(nVar);
        }
    }

    @Override // p038j.n
    public final void c() {
        switch (this.f7032l) {
            case 0:
                C0245i c0245i = this.f7033m;
                c0245i.f7057C = null;
                c0245i.getClass();
                super.c();
                break;
            default:
                C0245i c0245i2 = this.f7033m;
                i iVar = c0245i2.f7063m;
                if (iVar != null) {
                    iVar.c(true);
                }
                c0245i2.f7056B = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0239f(C0245i c0245i, Context context, t tVar, View view) {
        super(context, tVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f7033m = c0245i;
        if ((tVar.x.x & 32) != 32) {
            View view2 = c0245i.f7067r;
            this.f6839e = view2 == null ? c0245i.f7066q : view2;
        }
        p030g3.n nVar = c0245i.f7060F;
        this.f6841h = nVar;
        k kVar = this.f6842i;
        if (kVar != null) {
            kVar.j(nVar);
        }
    }
}
