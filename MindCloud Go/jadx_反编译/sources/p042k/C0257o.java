package p042k;

import C1.l;
import V.i;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import p023f.a;

/* JADX INFO: renamed from: k.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0257o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f7094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f7095b;

    public C0257o(TextView textView) {
        this.f7094a = textView;
        this.f7095b = new l(textView);
    }

    public final void a(AttributeSet attributeSet, int i4) {
        TypedArray typedArrayObtainStyledAttributes = this.f7094a.getContext().obtainStyledAttributes(attributeSet, a.g, i4, 0);
        try {
            boolean z4 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((i) this.f7095b.f215l).E(z4);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
