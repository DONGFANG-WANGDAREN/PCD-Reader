package p011c0;

import G3.c;
import U.C0091p;
import U.H;
import X.E;
import X.G;
import X.s;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p023f.a;
import p030g3.n;
import p042k.C0255n;
import p042k.I0;
import p042k.N;
import p053n0.A;
import p053n0.B;
import p053n0.m;
import p053n0.o;
import p087u2.l;
import p091v2.C;
import p091v2.J;
import p091v2.K;
import p091v2.d0;
import p091v2.f0;
import p091v2.p0;
import p091v2.r;
import p104z0.i;
import p104z0.j;
import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f4442l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f4443m;

    public k(ImageView imageView) {
        this.f4441k = 0;
        this.f4442l = imageView;
    }

    @Override // p104z0.j
    public i I(p pVar, long j4) {
        long j5;
        long position = pVar.getPosition();
        int iMin = (int) Math.min(112800, pVar.getLength() - position);
        s sVar = (s) this.f4443m;
        sVar.J(iMin);
        pVar.D(sVar.f2798a, 0, iMin);
        int i4 = sVar.f2800c;
        long j6 = -1;
        long j7 = -1;
        long j8 = -9223372036854775807L;
        while (true) {
            if (sVar.a() < 188) {
                j5 = -9223372036854775807L;
                break;
            }
            byte[] bArr = sVar.f2798a;
            int i5 = sVar.f2799b;
            while (true) {
                if (i5 >= i4) {
                    j5 = -9223372036854775807L;
                    break;
                }
                j5 = -9223372036854775807L;
                if (bArr[i5] == 71) {
                    break;
                }
                i5++;
            }
            int i6 = i5 + 188;
            if (i6 > i4) {
                break;
            }
            long jZ = V.i.z(sVar, i5, this.f4441k);
            if (jZ != j5) {
                long jB = ((E) this.f4442l).b(jZ);
                if (jB > j4) {
                    return j8 == j5 ? new i(-1, jB, position) : new i(0, -9223372036854775807L, position + j7);
                }
                if (100000 + jB > j4) {
                    return new i(0, -9223372036854775807L, position + ((long) i5));
                }
                j8 = jB;
                j7 = i5;
            }
            sVar.M(i6);
            j6 = i6;
        }
        return j8 != j5 ? new i(-2, j8, position + j6) : i.d;
    }

    @Override // p104z0.j
    public void U() {
        s sVar = (s) this.f4443m;
        byte[] bArr = G.f2731b;
        sVar.getClass();
        sVar.K(bArr, bArr.length);
    }

    public void a() {
        I0 i1;
        ImageView imageView = (ImageView) this.f4442l;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            N.a(drawable);
        }
        if (drawable == null || (i1 = (I0) this.f4443m) == null) {
            return;
        }
        C0255n.c(drawable, i1, imageView.getDrawableState());
    }

    public f0 b(boolean z4) {
        K k4;
        K k5;
        if (z4 && (k5 = (K) this.f4443m) != null) {
            throw k5.a();
        }
        f0 f0VarB = f0.b(this.f4441k, (Object[]) this.f4442l, this);
        if (!z4 || (k4 = (K) this.f4443m) == null) {
            return f0VarB;
        }
        throw k4.a();
    }

    public Object c(int i4) {
        SparseArray sparseArray = (SparseArray) this.f4442l;
        if (this.f4441k == -1) {
            this.f4441k = 0;
        }
        while (true) {
            int i5 = this.f4441k;
            if (i5 <= 0 || i4 >= sparseArray.keyAt(i5)) {
                break;
            }
            this.f4441k--;
        }
        while (this.f4441k < sparseArray.size() - 1 && i4 >= sparseArray.keyAt(this.f4441k + 1)) {
            this.f4441k++;
        }
        return sparseArray.valueAt(this.f4441k);
    }

    public int d() {
        int i4 = this.f4441k;
        if (Build.VERSION.SDK_INT < 35) {
            return 2;
        }
        View viewFindViewById = ((Activity) this.f4442l).findViewById(i4);
        if (viewFindViewById != null) {
            return viewFindViewById.getContentSensitivity();
        }
        throw new IllegalArgumentException(A2.j.j("FlutterView with ID ", i4, "not found"));
    }

    public B e(int i4, String str, Map map, Uri uri) {
        m mVar = (m) this.f4443m;
        String str2 = mVar.f7444m;
        int i5 = this.f4441k;
        this.f4441k = i5 + 1;
        n nVar = new n(str2, i5, str);
        if (mVar.x != null) {
            mVar.f7450t.getClass();
            try {
                nVar.r("Authorization", mVar.x.b(mVar.f7450t, uri, i4));
            } catch (H e5) {
                m.a(mVar, new c(e5));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            nVar.r((String) entry.getKey(), (String) entry.getValue());
        }
        return new B(uri, i4, new o(nVar), "");
    }

    public void f(int i4) {
        int resourceId;
        ImageView imageView = (ImageView) this.f4442l;
        Context context = imageView.getContext();
        int[] iArr = a.f5230e;
        C1.i iVarR = C1.i.R(context, null, iArr, i4);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        E.H.c(imageView, imageView.getContext(), iArr, null, (TypedArray) iVarR.f206m, i4);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = d4.a.u(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                N.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(iVarR.F(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(N.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            iVarR.V();
        }
    }

    public void g(Object obj, Object obj2) {
        int i4 = (this.f4441k + 1) * 2;
        Object[] objArr = (Object[]) this.f4442l;
        if (i4 > objArr.length) {
            this.f4442l = Arrays.copyOf(objArr, C.e(objArr.length, i4));
        }
        r.c(obj, obj2);
        Object[] objArr2 = (Object[]) this.f4442l;
        int i5 = this.f4441k;
        int i6 = i5 * 2;
        objArr2[i6] = obj;
        objArr2[i6 + 1] = obj2;
        this.f4441k = i5 + 1;
    }

    public void h(Set set) {
        if (set != null) {
            int size = (set.size() + this.f4441k) * 2;
            Object[] objArr = (Object[]) this.f4442l;
            if (size > objArr.length) {
                this.f4442l = Arrays.copyOf(objArr, C.e(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        ((B) this.f4442l).getClass();
        J j4 = ((B) this.f4442l).f7344c.f7456a;
        HashMap map = new HashMap();
        p0 it = ((d0) j4.n.keySet()).iterator();
        while (true) {
            p091v2.G g = (p091v2.G) it;
            if (!g.hasNext()) {
                B b5 = (B) this.f4442l;
                j(e(b5.f7343b, ((m) this.f4443m).u, map, b5.f7342a));
                return;
            }
            String str = (String) g.next();
            if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals("Authorization")) {
                map.put(str, (String) r.j(j4.g(str)));
            }
        }
    }

    public void j(B b5) {
        String strB = b5.f7344c.b("CSeq");
        strB.getClass();
        int i4 = Integer.parseInt(strB);
        m mVar = (m) this.f4443m;
        SparseArray sparseArray = mVar.f7446p;
        p000a.a.u(sparseArray.get(i4) == null);
        sparseArray.append(i4, b5);
        mVar.f7449s.b(A.f(b5));
        this.f4442l = b5;
    }

    public void k(int i4) {
        int i5 = this.f4441k;
        if (Build.VERSION.SDK_INT < 35) {
            throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
        }
        View viewFindViewById = ((Activity) this.f4442l).findViewById(i5);
        if (viewFindViewById == null) {
            throw new IllegalArgumentException(A2.j.j("FlutterView with ID ", i5, "not found"));
        }
        if (viewFindViewById.getContentSensitivity() == i4) {
            return;
        }
        viewFindViewById.setContentSensitivity(i4);
        viewFindViewById.invalidate();
    }

    public List l(CharSequence charSequence) {
        charSequence.getClass();
        u1.n nVar = (u1.n) this.f4443m;
        nVar.getClass();
        l lVar = new l(nVar, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (lVar.hasNext()) {
            arrayList.add((String) lVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public k(u1.n nVar) {
        this.f4443m = nVar;
        this.f4442l = p087u2.c.f8658l;
        this.f4441k = Integer.MAX_VALUE;
    }

    public k(int i4) {
        this.f4442l = new Object[i4 * 2];
        this.f4441k = 0;
    }

    public k(C0091p c0091p, int i4, String str) {
        this.f4442l = c0091p;
        this.f4441k = i4;
        this.f4443m = str;
    }
}
