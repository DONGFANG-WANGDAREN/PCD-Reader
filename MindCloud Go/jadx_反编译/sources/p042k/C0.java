package p042k;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f6905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f6906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f6907c;
    public final ImageView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f6908e;

    public C0(View view) {
        this.f6905a = (TextView) view.findViewById(R.id.text1);
        this.f6906b = (TextView) view.findViewById(R.id.text2);
        this.f6907c = (ImageView) view.findViewById(R.id.icon1);
        this.d = (ImageView) view.findViewById(R.id.icon2);
        this.f6908e = (ImageView) view.findViewById(com.mindcloudgo.go.R.id.edit_query);
    }
}
