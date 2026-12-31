package io.flutter.view;

import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f6455A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f6456B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f6457C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f6458D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f6459E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f6460F;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f6463I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f6464J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f6465K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f6466M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public String f6467N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public String f6468O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f6469P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f6470Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f6471R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f6472S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float[] f6473T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float[] f6474U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public n f6475V;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ArrayList f6478Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public k f6479Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f6480a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public k f6481a0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6484c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float[] f6485c0;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6487e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float[] f6488e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6489f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Rect f6490f0;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6492i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6493j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6494k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f6495l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f6496m;
    public float n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f6497o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f6498p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f6499q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f6500r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f6501s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f6502t;
    public ArrayList u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f6503v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f6504w;
    public String x;
    public ArrayList y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f6505z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6482b = -1;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f6461G = -1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f6462H = false;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ArrayList f6476W = new ArrayList();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ArrayList f6477X = new ArrayList();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f6483b0 = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f6486d0 = true;

    public n(o oVar) {
        this.f6480a = oVar;
    }

    public static ArrayList d(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i4 = byteBuffer.getInt();
        if (i4 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = byteBuffer.getInt();
            int i7 = byteBuffer.getInt();
            int i8 = M.i.b(2)[byteBuffer.getInt()];
            int iA = M.i.a(i8);
            if (iA == 0) {
                byteBuffer.getInt();
                q qVar = new q();
                qVar.f6529a = i6;
                qVar.f6530b = i7;
                qVar.f6531c = i8;
                arrayList.add(qVar);
            } else if (iA == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                p pVar = new p();
                pVar.f6529a = i6;
                pVar.f6530b = i7;
                pVar.f6531c = i8;
                pVar.d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                arrayList.add(pVar);
            }
        }
        return arrayList;
    }

    public static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f3 = fArr[3];
        fArr[0] = fArr[0] / f3;
        fArr[1] = fArr[1] / f3;
        fArr[2] = fArr[2] / f3;
        fArr[3] = 0.0f;
    }

    public final void a(ArrayList arrayList) {
        if (h(12)) {
            arrayList.add(this);
        }
        Iterator it = this.f6476W.iterator();
        while (it.hasNext()) {
            ((n) it.next()).a(arrayList);
        }
    }

    public final String b() {
        String str = this.f6456B;
        return (str == null || str.isEmpty()) ? this.f6480a.f6519m : this.f6456B;
    }

    public final String c() {
        String str;
        if (h(13) && (str = this.f6498p) != null && !str.isEmpty()) {
            return this.f6498p;
        }
        Iterator it = this.f6476W.iterator();
        while (it.hasNext()) {
            String strC = ((n) it.next()).c();
            if (strC != null && !strC.isEmpty()) {
                return strC;
            }
        }
        return null;
    }

    public final CharSequence e() {
        int i4 = 15;
        boolean z4 = false;
        B2.b bVar = new B2.b(i4, z4);
        bVar.f162l = this.f6500r;
        bVar.f163m = this.f6501s;
        bVar.n = b();
        SpannableString spannableStringE = bVar.e();
        B2.b bVar2 = new B2.b(i4, z4);
        bVar2.f162l = this.f6498p;
        bVar2.f163m = this.f6499q;
        bVar2.f164o = this.f6455A;
        bVar2.n = b();
        SpannableString spannableStringE2 = bVar2.e();
        B2.b bVar3 = new B2.b(i4, z4);
        bVar3.f162l = this.x;
        bVar3.f163m = this.y;
        bVar3.n = b();
        CharSequence[] charSequenceArr = {spannableStringE, spannableStringE2, bVar3.e()};
        CharSequence charSequenceConcat = null;
        for (int i5 = 0; i5 < 3; i5++) {
            CharSequence charSequence = charSequenceArr[i5];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    public final boolean f(int i4) {
        return (this.f6463I & ((long) A2.j.g(i4))) != 0;
    }

    public final boolean g(g gVar) {
        return (gVar.f6447k & this.d) != 0;
    }

    public final boolean h(int i4) {
        return (this.f6484c & ((long) A2.j.g(i4))) != 0;
    }

    public final n i(float[] fArr, boolean z4) {
        float f3 = fArr[3];
        boolean z5 = false;
        float f5 = fArr[0] / f3;
        float f6 = fArr[1] / f3;
        if (f5 < this.f6469P || f5 >= this.f6471R || f6 < this.f6470Q || f6 >= this.f6472S) {
            return null;
        }
        float[] fArr2 = new float[4];
        for (n nVar : this.f6477X) {
            if (!nVar.h(14)) {
                if (nVar.f6483b0) {
                    nVar.f6483b0 = false;
                    if (nVar.f6485c0 == null) {
                        nVar.f6485c0 = new float[16];
                    }
                    if (nVar.f6474U == null) {
                        float[] fArr3 = new float[16];
                        nVar.f6474U = fArr3;
                        Matrix.setIdentityM(fArr3, 0);
                    }
                    if (!Matrix.invertM(nVar.f6485c0, 0, nVar.f6474U, 0)) {
                        Arrays.fill(nVar.f6485c0, 0.0f);
                    }
                }
                float[] fArr4 = fArr;
                Matrix.multiplyMV(fArr2, 0, nVar.f6485c0, 0, fArr4, 0);
                n nVarI = nVar.i(fArr2, z4);
                if (nVarI != null) {
                    return nVarI;
                }
                fArr = fArr4;
            }
        }
        if (z4 && this.f6492i != -1) {
            z5 = true;
        }
        if (j() || z5) {
            return this;
        }
        return null;
    }

    public final boolean j() {
        if (h(12)) {
            return false;
        }
        if (h(22)) {
            return true;
        }
        if (h(32)) {
            return false;
        }
        int i4 = this.d;
        int i5 = o.f6506A;
        if ((i4 & (-61)) != 0 || (this.f6484c & ((long) 10682871)) != 0) {
            return true;
        }
        String str = this.f6498p;
        if (str != null && !str.isEmpty()) {
            return true;
        }
        String str2 = this.f6500r;
        if (str2 != null && !str2.isEmpty()) {
            return true;
        }
        String str3 = this.x;
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public final void l(float[] fArr, HashSet hashSet, boolean z4, boolean z5) {
        float[] fArr2;
        hashSet.add(this);
        if (this.f6486d0) {
            z4 = true;
        }
        if (z4) {
            if (this.f6488e0 == null) {
                this.f6488e0 = new float[16];
            }
            if (z5) {
                if (this.f6474U == null) {
                    float[] fArr3 = new float[16];
                    this.f6474U = fArr3;
                    Matrix.setIdentityM(fArr3, 0);
                }
                fArr2 = this.f6474U;
            } else {
                if (this.f6473T == null) {
                    float[] fArr4 = new float[16];
                    this.f6473T = fArr4;
                    Matrix.setIdentityM(fArr4, 0);
                }
                fArr2 = this.f6473T;
            }
            Matrix.multiplyMM(this.f6488e0, 0, fArr, 0, fArr2, 0);
            float[] fArr5 = {this.f6469P, this.f6470Q, 0.0f, 1.0f};
            float[] fArr6 = new float[4];
            float[] fArr7 = new float[4];
            float[] fArr8 = new float[4];
            float[] fArr9 = new float[4];
            k(fArr6, this.f6488e0, fArr5);
            fArr5[0] = this.f6471R;
            fArr5[1] = this.f6470Q;
            k(fArr7, this.f6488e0, fArr5);
            fArr5[0] = this.f6471R;
            fArr5[1] = this.f6472S;
            k(fArr8, this.f6488e0, fArr5);
            fArr5[0] = this.f6469P;
            fArr5[1] = this.f6472S;
            k(fArr9, this.f6488e0, fArr5);
            if (this.f6490f0 == null) {
                this.f6490f0 = new Rect();
            }
            this.f6490f0.set(Math.round(Math.min(fArr6[0], Math.min(fArr7[0], Math.min(fArr8[0], fArr9[0])))), Math.round(Math.min(fArr6[1], Math.min(fArr7[1], Math.min(fArr8[1], fArr9[1])))), Math.round(Math.max(fArr6[0], Math.max(fArr7[0], Math.max(fArr8[0], fArr9[0])))), Math.round(Math.max(fArr6[1], Math.max(fArr7[1], Math.max(fArr8[1], fArr9[1])))));
            this.f6486d0 = false;
        }
        int i4 = -1;
        for (n nVar : this.f6476W) {
            nVar.f6461G = i4;
            i4 = nVar.f6482b;
            nVar.l(this.f6488e0, hashSet, z4, false);
        }
        for (n nVar2 : this.f6477X) {
            if (!hashSet.contains(nVar2)) {
                nVar2.l(this.f6488e0, hashSet, z4, true);
            }
        }
    }
}
