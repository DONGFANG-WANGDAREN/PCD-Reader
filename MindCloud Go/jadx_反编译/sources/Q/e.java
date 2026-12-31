package Q;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyListener f1386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L1.g f1387b;

    public e(KeyListener keyListener) {
        L1.g gVar = new L1.g();
        this.f1386a = keyListener;
        this.f1387b = gVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i4) {
        this.f1386a.clearMetaKeyState(view, editable, i4);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f1386a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i4, KeyEvent keyEvent) {
        boolean zG;
        boolean z4;
        this.f1387b.getClass();
        if (i4 != 67) {
            zG = i4 != 112 ? false : T2.d.g(editable, keyEvent, true);
        } else {
            zG = T2.d.g(editable, keyEvent, false);
        }
        if (zG) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z4 = true;
        } else {
            z4 = false;
        }
        return z4 || this.f1386a.onKeyDown(view, editable, i4, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f1386a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i4, KeyEvent keyEvent) {
        return this.f1386a.onKeyUp(view, editable, i4, keyEvent);
    }
}
