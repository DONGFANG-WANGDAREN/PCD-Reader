package Q;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import p042k.AbstractC0253m;

/* JADX INFO: loaded from: classes.dex */
public final class i implements TextWatcher {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC0253m f1393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f1394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1395m = true;

    public i(AbstractC0253m abstractC0253m) {
        this.f1393k = abstractC0253m;
    }

    public static void a(EditText editText, int i4) {
        int length;
        if (i4 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            O.j jVarA = O.j.a();
            if (editableText == null) {
                length = 0;
            } else {
                jVarA.getClass();
                length = editableText.length();
            }
            jVarA.e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        AbstractC0253m abstractC0253m = this.f1393k;
        if (abstractC0253m.isInEditMode() || !this.f1395m || O.j.f1315j == null || i5 > i6 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iB = O.j.a().b();
        if (iB != 0) {
            if (iB == 1) {
                O.j.a().e((Spannable) charSequence, i4, i6 + i4);
                return;
            } else if (iB != 3) {
                return;
            }
        }
        O.j jVarA = O.j.a();
        if (this.f1394l == null) {
            this.f1394l = new h(abstractC0253m);
        }
        jVarA.f(this.f1394l);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
    }
}
