package p042k;

import V.i;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.mindcloudgo.go.R;
import p038j.a;

/* JADX INFO: renamed from: k.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0243h extends C0261q implements InterfaceC0247j {
    public final /* synthetic */ C0245i n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0243h(C0245i c0245i, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.n = c0245i;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        i.F(this, getContentDescription());
        setOnTouchListener(new a(this, this));
    }

    @Override // p042k.InterfaceC0247j
    public final boolean b() {
        return false;
    }

    @Override // p042k.InterfaceC0247j
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.n.h();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i4, int i5, int i6, int i7) {
        boolean frame = super.setFrame(i4, i5, i6, i7);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
