package O;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class t implements TextWatcher, SpanWatcher {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f1346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f1347l = new AtomicInteger(0);

    public t(Object obj) {
        this.f1346k = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f1346k).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        ((TextWatcher) this.f1346k).beforeTextChanged(charSequence, i4, i5, i6);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i4, int i5) {
        if (this.f1347l.get() <= 0 || !(obj instanceof v)) {
            ((SpanWatcher) this.f1346k).onSpanAdded(spannable, obj, i4, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c A[PHI: r11
      0x001c: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0011, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        if (this.f1347l.get() <= 0 || !(obj instanceof v)) {
            if (Build.VERSION.SDK_INT >= 28) {
                i8 = i4;
                i9 = i6;
            } else {
                if (i4 > i5) {
                    i4 = 0;
                }
                if (i6 > i7) {
                    i8 = i4;
                    i9 = 0;
                } else {
                    i8 = i4;
                    i9 = i6;
                }
            }
            ((SpanWatcher) this.f1346k).onSpanChanged(spannable, obj, i8, i5, i9, i7);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i4, int i5) {
        if (this.f1347l.get() <= 0 || !(obj instanceof v)) {
            ((SpanWatcher) this.f1346k).onSpanRemoved(spannable, obj, i4, i5);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        ((TextWatcher) this.f1346k).onTextChanged(charSequence, i4, i5, i6);
    }
}
