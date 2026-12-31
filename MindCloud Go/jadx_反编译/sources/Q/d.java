package Q;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f1384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f1385b;

    public d(TextView textView) {
        this.f1384a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i4, int i5, Spanned spanned, int i6, int i7) {
        TextView textView = this.f1384a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iB = O.j.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i7 == 0 && i6 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i4 != 0 || i5 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i4, i5);
                }
                return O.j.a().e(charSequence, 0, charSequence.length());
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        O.j jVarA = O.j.a();
        if (this.f1385b == null) {
            this.f1385b = new c(textView, this);
        }
        jVarA.f(this.f1385b);
        return charSequence;
    }
}
