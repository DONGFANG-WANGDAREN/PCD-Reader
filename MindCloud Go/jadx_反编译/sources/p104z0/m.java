package p104z0;

import A0.b;
import B.k;
import D0.a;
import E0.d;
import L1.g;
import M.j;
import R0.f;
import T0.o;
import T0.s;
import android.net.Uri;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p028g1.C;
import p028g1.C0208a;
import p028g1.C0210c;
import p028g1.C0211d;
import p028g1.y;
import p053n0.n;
import p088u3.E;
import p091v2.G;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements r {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f9357p = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final n f9358q = new n(new E(14));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final n f9359r = new n(new E(15));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a0 f9360k;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9363o;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f9362m = new g();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9361l = true;

    public final void a(int i4, ArrayList arrayList) {
        switch (i4) {
            case 0:
                arrayList.add(new C0208a());
                break;
            case 1:
                arrayList.add(new C0210c());
                break;
            case 2:
                arrayList.add(new C0211d(0));
                break;
            case 3:
                arrayList.add(new b());
                break;
            case 4:
                o oVarB = f9358q.b(0);
                if (oVarB == null) {
                    arrayList.add(new d());
                } else {
                    arrayList.add(oVarB);
                }
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                arrayList.add(new F0.b());
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                arrayList.add(new f(this.f9362m, this.f9361l ? 0 : 2));
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                arrayList.add(new S0.d(0));
                break;
            case 8:
                g gVar = this.f9362m;
                int i5 = this.f9361l ? 0 : 32;
                G g = I.f8912l;
                arrayList.add(new o(gVar, i5, null, null, a0.f8942o, null));
                arrayList.add(new s(this.f9362m, this.f9361l ? 0 : 16));
                break;
            case 9:
                arrayList.add(new U0.d());
                break;
            case 10:
                arrayList.add(new y());
                break;
            case 11:
                if (this.f9360k == null) {
                    G g5 = I.f8912l;
                    this.f9360k = a0.f8942o;
                }
                arrayList.add(new C(1, !this.f9361l ? 1 : 0, this.f9362m, new X.E(0L), new k(0, this.f9360k)));
                break;
            case 12:
                arrayList.add(new h1.d());
                break;
            case 14:
                arrayList.add(new a(this.n));
                break;
            case SentryLockReason.ANY /* 15 */:
                o oVarB2 = f9359r.b(new Object[0]);
                if (oVarB2 != null) {
                    arrayList.add(oVarB2);
                }
                break;
            case 16:
                arrayList.add(new B0.d(1 ^ (this.f9361l ? 1 : 0), this.f9362m));
                break;
            case 17:
                arrayList.add(new a(1, (byte) 0));
                break;
            case 18:
                arrayList.add(new C0.a(1));
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                arrayList.add(new a(0, (byte) 0));
                break;
            case 20:
                arrayList.add(new G0.b(this.f9363o));
                break;
            case 21:
                arrayList.add(new C0.a(0));
                break;
        }
    }

    @Override // p104z0.r
    public final synchronized o[] b() {
        return c(Uri.EMPTY, new HashMap());
    }

    @Override // p104z0.r
    public final synchronized o[] c(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = f9357p;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            int iS = p000a.a.S((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (iS != -1) {
                a(iS, arrayList);
            }
            int iT = p000a.a.T(uri);
            if (iT != -1 && iT != iS) {
                a(iT, arrayList);
            }
            for (int i4 = 0; i4 < 21; i4++) {
                int i5 = iArr[i4];
                if (i5 != iS && i5 != iT) {
                    a(i5, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (o[]) arrayList.toArray(new o[0]);
    }
}
