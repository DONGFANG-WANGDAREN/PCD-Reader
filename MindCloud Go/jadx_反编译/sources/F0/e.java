package F0;

import U.A;
import U.N;
import U.S;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import java.util.LinkedHashMap;
import p054n1.m;
import p054n1.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f381b;

    public static e a(t tVar, int i4) {
        if (i4 == 0) {
            return new m(tVar, 0);
        }
        if (i4 == 1) {
            return new m(tVar, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d();

    public abstract A e();

    public abstract p072r0.A f(Context context);

    public abstract int g();

    public abstract int h();

    public abstract void i(long j4, int i4);

    public e(int i4) {
        switch (i4) {
            case 2:
                this.f381b = new S();
                break;
            default:
                this.f381b = new LinkedHashMap();
                break;
        }
    }

    public e(t tVar) {
        new Rect();
        this.f381b = tVar;
    }
}
