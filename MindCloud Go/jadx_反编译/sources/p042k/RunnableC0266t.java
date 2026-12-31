package p042k;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: renamed from: k.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0266t implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ TextView f7111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Typeface f7112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f7113m;

    public RunnableC0266t(TextView textView, Typeface typeface, int i4) {
        this.f7111k = textView;
        this.f7112l = typeface;
        this.f7113m = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7111k.setTypeface(this.f7112l, this.f7113m);
    }
}
