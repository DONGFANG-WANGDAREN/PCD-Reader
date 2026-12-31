package L1;

import android.content.Context;
import android.content.Intent;
import h3.r;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f implements r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static f f929l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList f930k = new CopyOnWriteArrayList();

    public static h b(Context context, boolean z4, j jVar) {
        if (z4) {
            return new i(context, jVar);
        }
        try {
            if (p008b2.d.f4338c.b(context, p008b2.e.f4339a) == 0) {
                return new e(context, jVar);
            }
        } catch (NoClassDefFoundError unused) {
        }
        return new i(context, jVar);
    }

    @Override // h3.r
    public final boolean a(int i4, int i5, Intent intent) {
        Iterator it = this.f930k.iterator();
        while (it.hasNext()) {
            if (((h) it.next()).a(i4, i5)) {
                return true;
            }
        }
        return false;
    }
}
