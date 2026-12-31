package p042k;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class G extends F {
    @Override // p042k.F, p042k.H
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // p042k.H
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
