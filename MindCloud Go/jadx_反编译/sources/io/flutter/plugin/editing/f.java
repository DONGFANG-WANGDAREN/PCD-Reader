package io.flutter.plugin.editing;

import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;
import p030g3.q;

/* JADX INFO: loaded from: classes.dex */
public final class f extends SpannableStringBuilder {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6277k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6278l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f6279m = new ArrayList();
    public final ArrayList n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f6280o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f6281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f6282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6284s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6285t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final d f6286v;

    public f(q qVar, View view) {
        this.f6286v = new d(view, this);
        if (qVar != null) {
            f(qVar);
        }
    }

    public final void a(e eVar) {
        if (this.f6278l > 0) {
            Log.e("ListenableEditingState", "adding a listener " + eVar.toString() + " in a listener callback");
        }
        if (this.f6277k <= 0) {
            this.f6279m.add(eVar);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.n.add(eVar);
        }
    }

    public final void b() {
        this.f6277k++;
        if (this.f6278l > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f6277k != 1 || this.f6279m.isEmpty()) {
            return;
        }
        this.f6282q = toString();
        this.f6283r = Selection.getSelectionStart(this);
        this.f6284s = Selection.getSelectionEnd(this);
        this.f6285t = BaseInputConnection.getComposingSpanStart(this);
        this.u = BaseInputConnection.getComposingSpanEnd(this);
    }

    public final void c() {
        int i4 = this.f6277k;
        if (i4 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f6279m;
        ArrayList<e> arrayList2 = this.n;
        if (i4 == 1) {
            for (e eVar : arrayList2) {
                this.f6278l++;
                eVar.a(true);
                this.f6278l--;
            }
            if (!arrayList.isEmpty()) {
                arrayList.size();
                d(!toString().equals(this.f6282q), (this.f6283r == Selection.getSelectionStart(this) && this.f6284s == Selection.getSelectionEnd(this)) ? false : true, (this.f6285t == BaseInputConnection.getComposingSpanStart(this) && this.u == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f6277k--;
    }

    public final void d(boolean z4, boolean z5, boolean z6) {
        if (z4 || z5 || z6) {
            for (e eVar : this.f6279m) {
                this.f6278l++;
                eVar.a(z4);
                this.f6278l--;
            }
        }
    }

    public final void e(e eVar) {
        if (this.f6278l > 0) {
            Log.e("ListenableEditingState", "removing a listener " + eVar.toString() + " in a listener callback");
        }
        this.f6279m.remove(eVar);
        if (this.f6277k > 0) {
            this.n.remove(eVar);
        }
    }

    public final void f(q qVar) {
        b();
        replace(0, length(), (CharSequence) qVar.f5722a);
        int i4 = qVar.f5723b;
        if (i4 >= 0) {
            Selection.setSelection(this, i4, qVar.f5724c);
        } else {
            Selection.removeSelection(this);
        }
        int i5 = qVar.d;
        int i6 = qVar.f5725e;
        if (i5 < 0 || i5 >= i6) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f6286v.setComposingRegion(i5, i6);
        }
        this.f6280o.clear();
        c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i4, int i5, int i6) {
        super.setSpan(obj, i4, i5, i6);
        String string = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.f6293e = selectionStart;
        hVar.f6294f = selectionEnd;
        hVar.g = composingSpanStart;
        hVar.f6295h = composingSpanEnd;
        hVar.f6290a = string;
        hVar.f6291b = "";
        hVar.f6292c = -1;
        hVar.d = -1;
        this.f6280o.add(hVar);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f6281p;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.f6281p = string;
        return string;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i4, int i5, CharSequence charSequence, int i6, int i7) {
        if (this.f6278l > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String string = toString();
        int i8 = i5 - i4;
        boolean z4 = i8 != i7 - i6;
        for (int i9 = 0; i9 < i8 && !z4; i9++) {
            z4 |= charAt(i4 + i9) != charSequence.charAt(i6 + i9);
        }
        if (z4) {
            this.f6281p = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i4, i5, charSequence, i6, i7);
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.f6293e = selectionStart2;
        hVar.f6294f = selectionEnd2;
        hVar.g = composingSpanStart2;
        hVar.f6295h = composingSpanEnd2;
        String string2 = charSequence.toString();
        hVar.f6290a = string;
        hVar.f6291b = string2;
        hVar.f6292c = i4;
        hVar.d = i5;
        this.f6280o.add(hVar);
        if (this.f6277k > 0) {
            return spannableStringBuilderReplace;
        }
        d(z4, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return spannableStringBuilderReplace;
    }
}
