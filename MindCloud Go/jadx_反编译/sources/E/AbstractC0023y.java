package E;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: E.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0023y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f324c;
    public Object d;

    public AbstractC0023y() {
        if (p008b2.g.f4344m == null) {
            p008b2.g.f4344m = new p008b2.g(9);
        }
    }

    public int a(int i4) {
        if (i4 < this.f324c) {
            return ((ByteBuffer) this.d).getShort(this.f323b + i4);
        }
        return 0;
    }

    public abstract Object b(View view);

    public abstract void c(View view, Object obj);

    public void d(View view, CharSequence charSequence) {
        Object tag;
        C0001b c0001b;
        if (Build.VERSION.SDK_INT >= this.f323b) {
            c(view, charSequence);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f323b) {
            tag = b(view);
        } else {
            tag = view.getTag(this.f322a);
            if (!((Class) this.d).isInstance(tag)) {
                tag = null;
            }
        }
        if (e(tag, charSequence)) {
            View.AccessibilityDelegate accessibilityDelegateA = H.a(view);
            if (accessibilityDelegateA == null) {
                c0001b = null;
            } else {
                c0001b = accessibilityDelegateA instanceof C0000a ? ((C0000a) accessibilityDelegateA).f279a : new C0001b(accessibilityDelegateA);
            }
            if (c0001b == null) {
                c0001b = new C0001b();
            }
            H.d(view, c0001b);
            view.setTag(this.f322a, charSequence);
            H.b(view, this.f324c);
        }
    }

    public abstract boolean e(Object obj, Object obj2);
}
