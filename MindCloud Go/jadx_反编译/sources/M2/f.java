package M2;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import h3.o;
import h3.p;
import p017d2.j;
import p030g3.k;

/* JADX INFO: loaded from: classes.dex */
public final class f implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1231c;

    public /* synthetic */ f(int i4, Object obj, Object obj2) {
        this.f1229a = i4;
        this.f1231c = obj;
        this.f1230b = obj2;
    }

    @Override // h3.o
    public final void a() {
        switch (this.f1229a) {
            case 0:
                ((Handler) this.f1231c).post(new B.b(2, this));
                break;
            case 1:
                break;
            default:
                ((Y2.g) this.f1230b).a(null);
                break;
        }
    }

    @Override // h3.o
    public final void b(String str, String str2, Object obj) {
        switch (this.f1229a) {
            case 0:
                ((Handler) this.f1231c).post(new e(this, str, str2, obj, 0));
                break;
            case 1:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                break;
            default:
                ((Y2.g) this.f1230b).a(((p) ((j) this.f1231c).f4966m).f5980c.c(str, str2, obj));
                break;
        }
    }

    @Override // h3.o
    public final void c(Object obj) {
        switch (this.f1229a) {
            case 0:
                ((Handler) this.f1231c).post(new B.a(this, obj, 3, false));
                break;
            case 1:
                ((k) this.f1231c).f5697b = (byte[]) this.f1230b;
                break;
            default:
                ((Y2.g) this.f1230b).a(((p) ((j) this.f1231c).f4966m).f5980c.a(obj));
                break;
        }
    }

    public f(f fVar) {
        this.f1229a = 0;
        this.f1230b = fVar;
        this.f1231c = new Handler(Looper.getMainLooper());
    }

    private final void d() {
    }
}
