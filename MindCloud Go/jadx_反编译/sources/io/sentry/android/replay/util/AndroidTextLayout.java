package io.sentry.android.replay.util;

import K3.i;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class AndroidTextLayout implements TextLayout {
    public static final int $stable = 8;
    private final Layout layout;

    public AndroidTextLayout(Layout layout) {
        i.e(layout, "layout");
        this.layout = layout;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public Integer getDominantTextColor() {
        int i4;
        if (!(this.layout.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = this.layout.getText();
        i.c(text, "null cannot be cast to non-null type android.text.Spanned");
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) ((Spanned) text).getSpans(0, this.layout.getText().length(), ForegroundColorSpan.class);
        i.b(foregroundColorSpanArr);
        int i5 = Integer.MIN_VALUE;
        Integer numValueOf = null;
        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
            CharSequence text2 = this.layout.getText();
            i.c(text2, "null cannot be cast to non-null type android.text.Spanned");
            int spanStart = ((Spanned) text2).getSpanStart(foregroundColorSpan);
            CharSequence text3 = this.layout.getText();
            i.c(text3, "null cannot be cast to non-null type android.text.Spanned");
            int spanEnd = ((Spanned) text3).getSpanEnd(foregroundColorSpan);
            if (spanStart != -1 && spanEnd != -1 && (i4 = spanEnd - spanStart) > i5) {
                numValueOf = Integer.valueOf(foregroundColorSpan.getForegroundColor());
                i5 = i4;
            }
        }
        if (numValueOf != null) {
            return Integer.valueOf(ViewsKt.toOpaque(numValueOf.intValue()));
        }
        return null;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineBottom(int i4) {
        return this.layout.getLineBottom(i4);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineCount() {
        return this.layout.getLineCount();
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineLeft(int i4) {
        if (this.layout.getEllipsizedWidth() <= 0 || this.layout.getEllipsizedWidth() >= this.layout.getWidth()) {
            return this.layout.getLineLeft(i4);
        }
        return 0.0f;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineRight(int i4) {
        return (this.layout.getEllipsizedWidth() <= 0 || this.layout.getEllipsizedWidth() >= this.layout.getWidth()) ? this.layout.getLineRight(i4) : this.layout.getEllipsizedWidth();
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineTop(int i4) {
        return this.layout.getLineTop(i4);
    }
}
