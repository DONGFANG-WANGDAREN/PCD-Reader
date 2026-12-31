package io.sentry.android.replay.util;

import K3.i;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextLayoutResult;
import k2.a;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ComposeTextLayout implements TextLayout {
    public static final int $stable = TextLayoutResult.$stable;
    private final TextLayoutResult layout;

    public ComposeTextLayout(TextLayoutResult textLayoutResult) {
        i.e(textLayoutResult, "layout");
        this.layout = textLayoutResult;
    }

    private final boolean getParagraphWidthExceedsNode() {
        return this.layout.getMultiParagraph().getWidth() > ((float) ((int) (this.layout.getSize-YbymL2g() >> 32)));
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public Integer getDominantTextColor() {
        return null;
    }

    public final TextLayoutResult getLayout$sentry_android_replay_release() {
        return this.layout;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineBottom(int i4) {
        return a.G(this.layout.getLineBottom(i4));
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineCount() {
        return this.layout.getLineCount();
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineLeft(int i4) {
        if (getParagraphWidthExceedsNode()) {
            return 0.0f;
        }
        return this.layout.getLineLeft(i4);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineRight(int i4) {
        return getParagraphWidthExceedsNode() ? this.layout.getMultiParagraph().getLineWidth(i4) : this.layout.getLineRight(i4);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineTop(int i4) {
        return a.G(this.layout.getLineTop(i4));
    }
}
