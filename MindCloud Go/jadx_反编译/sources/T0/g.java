package T0;

import E.H;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Arrays;
import p042k.AbstractC0274x;
import p042k.C0276y;
import p042k.RunnableC0266t;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1855c = new long[10];
    public Object d = new Object[10];

    public synchronized void a(long j4, Object obj) {
        int i4 = this.f1854b;
        if (i4 > 0) {
            if (j4 <= ((long[]) this.f1855c)[((this.f1853a + i4) - 1) % ((Object[]) this.d).length]) {
                synchronized (this) {
                    this.f1853a = 0;
                    this.f1854b = 0;
                    Arrays.fill((Object[]) this.d, (Object) null);
                }
            }
        }
        c();
        int i5 = this.f1853a;
        int i6 = this.f1854b;
        Object[] objArr = (Object[]) this.d;
        int length = (i5 + i6) % objArr.length;
        ((long[]) this.f1855c)[length] = j4;
        objArr[length] = obj;
        this.f1854b = i6 + 1;
    }

    public void b() {
        new Handler(Looper.getMainLooper()).post(new p089v.j(0, this));
    }

    public void c() {
        int length = ((Object[]) this.d).length;
        if (this.f1854b < length) {
            return;
        }
        int i4 = length * 2;
        long[] jArr = new long[i4];
        Object[] objArr = new Object[i4];
        int i5 = this.f1853a;
        int i6 = length - i5;
        System.arraycopy((long[]) this.f1855c, i5, jArr, 0, i6);
        System.arraycopy((Object[]) this.d, this.f1853a, objArr, 0, i6);
        int i7 = this.f1853a;
        if (i7 > 0) {
            System.arraycopy((long[]) this.f1855c, 0, jArr, i6, i7);
            System.arraycopy((Object[]) this.d, 0, objArr, i6, this.f1853a);
        }
        this.f1855c = jArr;
        this.d = objArr;
        this.f1853a = 0;
    }

    public void d(Typeface typeface) {
        int i4;
        if (Build.VERSION.SDK_INT >= 28 && (i4 = this.f1853a) != -1) {
            typeface = AbstractC0274x.a(typeface, i4, (this.f1854b & 2) != 0);
        }
        C0276y c0276y = (C0276y) this.d;
        WeakReference weakReference = (WeakReference) this.f1855c;
        if (c0276y.f7128m) {
            c0276y.f7127l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                Field field = H.f249a;
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC0266t(textView, typeface, c0276y.f7125j));
                } else {
                    textView.setTypeface(typeface, c0276y.f7125j);
                }
            }
        }
    }

    public synchronized Object e() {
        return this.f1854b == 0 ? null : g();
    }

    public synchronized Object f(long j4) {
        Object objG;
        objG = null;
        while (this.f1854b > 0 && j4 - ((long[]) this.f1855c)[this.f1853a] >= 0) {
            objG = g();
        }
        return objG;
    }

    public Object g() {
        p000a.a.u(this.f1854b > 0);
        Object[] objArr = (Object[]) this.d;
        int i4 = this.f1853a;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f1853a = (i4 + 1) % objArr.length;
        this.f1854b--;
        return obj;
    }

    public synchronized int h() {
        return this.f1854b;
    }
}
