package p028g1;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.io.Serializable;
import java.util.ArrayList;
import p054n1.G;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5410c;
    public final Serializable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5411e;

    public E(int i4, int i5) {
        this(Integer.MIN_VALUE, i4, i5);
    }

    public void a() {
        int i4 = this.f5410c;
        this.f5410c = i4 == Integer.MIN_VALUE ? this.f5408a : i4 + this.f5409b;
        this.f5411e = ((String) this.d) + this.f5410c;
    }

    public int b(int i4) {
        int i5 = this.f5409b;
        if (i5 != Integer.MIN_VALUE) {
            return i5;
        }
        if (((ArrayList) this.d).size() == 0) {
            return i4;
        }
        ArrayList arrayList = (ArrayList) this.d;
        View view = (View) arrayList.get(arrayList.size() - 1);
        G g = (G) view.getLayoutParams();
        this.f5409b = ((StaggeredGridLayoutManager) this.f5411e).f3927j.b(view);
        g.getClass();
        return this.f5409b;
    }

    public void c() {
        if (this.f5410c == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public E(int i4, int i5, int i6) {
        String str;
        if (i4 != Integer.MIN_VALUE) {
            str = i4 + "/";
        } else {
            str = "";
        }
        this.d = str;
        this.f5408a = i5;
        this.f5409b = i6;
        this.f5410c = Integer.MIN_VALUE;
        this.f5411e = "";
    }

    public E(StaggeredGridLayoutManager staggeredGridLayoutManager, int i4) {
        this.f5411e = staggeredGridLayoutManager;
        this.d = new ArrayList();
        this.f5408a = Integer.MIN_VALUE;
        this.f5409b = Integer.MIN_VALUE;
        this.f5410c = i4;
    }
}
