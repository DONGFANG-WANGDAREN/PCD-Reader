package B;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f86b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f87c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f88e;

    public /* synthetic */ g(String str, Context context, Object obj, int i4, int i5) {
        this.f85a = i5;
        this.f86b = str;
        this.f87c = context;
        this.f88e = obj;
        this.d = i4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f85a) {
            case 0:
                Object[] objArr = {(f) this.f88e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return j.b(this.f86b, this.f87c, Collections.unmodifiableList(arrayList), this.d);
            default:
                try {
                    return j.b(this.f86b, this.f87c, (ArrayList) this.f88e, this.d);
                } catch (Throwable unused) {
                    return new i(-3);
                }
        }
    }
}
