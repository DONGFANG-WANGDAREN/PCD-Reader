package O;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Spannable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1353k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Spannable f1354l;

    public x(Spannable spannable) {
        this.f1354l = spannable;
    }

    public final void a() {
        Spannable spannable = this.f1354l;
        if (!this.f1353k) {
            if ((Build.VERSION.SDK_INT < 28 ? new L1.g() : new w()).j(spannable)) {
                this.f1354l = new SpannableString(spannable);
            }
        }
        this.f1353k = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f1354l.charAt(i4);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1354l.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1354l.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1354l.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1354l.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1354l.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i4, int i5, Class cls) {
        return this.f1354l.getSpans(i4, i5, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1354l.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i4, int i5, Class cls) {
        return this.f1354l.nextSpanTransition(i4, i5, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f1354l.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i4, int i5, int i6) {
        a();
        this.f1354l.setSpan(obj, i4, i5, i6);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i5) {
        return this.f1354l.subSequence(i4, i5);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1354l.toString();
    }

    public x(CharSequence charSequence) {
        this.f1354l = new SpannableString(charSequence);
    }
}
