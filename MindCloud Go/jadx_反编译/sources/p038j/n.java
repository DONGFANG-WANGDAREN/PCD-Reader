package p038j;

import E.H;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.mindcloudgo.go.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f6837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6838c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f6839e;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f6841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f6842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f6843j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6840f = 8388611;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l f6844k = new l(this);

    public n(Context context, i iVar, View view, boolean z4, int i4, int i5) {
        this.f6836a = context;
        this.f6837b = iVar;
        this.f6839e = view;
        this.f6838c = z4;
        this.d = i4;
    }

    public final k a() {
        k sVar;
        if (this.f6842i == null) {
            Context context = this.f6836a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            m.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                sVar = new f(context, this.f6839e, this.d, this.f6838c);
            } else {
                sVar = new s(this.f6836a, this.f6837b, this.f6839e, this.d, this.f6838c);
            }
            sVar.l(this.f6837b);
            sVar.r(this.f6844k);
            sVar.n(this.f6839e);
            sVar.j(this.f6841h);
            sVar.o(this.g);
            sVar.p(this.f6840f);
            this.f6842i = sVar;
        }
        return this.f6842i;
    }

    public final boolean b() {
        k kVar = this.f6842i;
        return kVar != null && kVar.h();
    }

    public void c() {
        this.f6842i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f6843j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i4, int i5, boolean z4, boolean z5) {
        k kVarA = a();
        kVarA.s(z5);
        if (z4) {
            int i6 = this.f6840f;
            View view = this.f6839e;
            Field field = H.f249a;
            if ((Gravity.getAbsoluteGravity(i6, view.getLayoutDirection()) & 7) == 5) {
                i4 -= this.f6839e.getWidth();
            }
            kVarA.q(i4);
            kVarA.t(i5);
            int i7 = (int) ((this.f6836a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarA.f6834k = new Rect(i4 - i7, i5 - i7, i4 + i7, i5 + i7);
        }
        kVarA.b();
    }
}
