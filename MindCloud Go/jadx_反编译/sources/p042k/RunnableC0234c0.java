package p042k;

import E.H;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: k.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0234c0 implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractC0240f0 f7029l;

    public /* synthetic */ RunnableC0234c0(AbstractC0240f0 abstractC0240f0, int i4) {
        this.f7028k = i4;
        this.f7029l = abstractC0240f0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f7028k;
        AbstractC0240f0 abstractC0240f0 = this.f7029l;
        switch (i4) {
            case 0:
                C0250k0 c0250k0 = abstractC0240f0.f7044m;
                if (c0250k0 != null) {
                    c0250k0.setListSelectionHidden(true);
                    c0250k0.requestLayout();
                }
                break;
            default:
                C0250k0 c0250k1 = abstractC0240f0.f7044m;
                if (c0250k1 != null) {
                    Field field = H.f249a;
                    if (c0250k1.isAttachedToWindow() && abstractC0240f0.f7044m.getCount() > abstractC0240f0.f7044m.getChildCount() && abstractC0240f0.f7044m.getChildCount() <= Integer.MAX_VALUE) {
                        abstractC0240f0.f7041F.setInputMethodMode(2);
                        abstractC0240f0.b();
                        break;
                    }
                }
                break;
        }
    }
}
