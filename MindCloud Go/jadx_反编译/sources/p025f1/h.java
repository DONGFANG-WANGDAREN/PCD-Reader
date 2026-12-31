package p025f1;

import A2.j;
import W.a;
import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f5342c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5340a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5341b = 0;
    public int d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5343e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5344f = 1;
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5345h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5346i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5347j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5348k = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    public final a a() {
        Layout.Alignment alignment;
        float f3 = this.f5345h;
        float f5 = -3.4028235E38f;
        if (f3 == -3.4028235E38f) {
            int i4 = this.d;
            if (i4 != 4) {
                f3 = i4 != 5 ? 0.5f : 1.0f;
            } else {
                f3 = 0.0f;
            }
        }
        int i5 = this.f5346i;
        if (i5 == Integer.MIN_VALUE) {
            int i6 = this.d;
            if (i6 == 1) {
                i5 = 0;
            } else if (i6 == 3) {
                i5 = 2;
            } else if (i6 == 4) {
                i5 = 0;
            } else if (i6 != 5) {
                i5 = 1;
            } else {
                i5 = 2;
            }
        }
        a aVar = new a();
        int i7 = this.d;
        if (i7 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i7 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i7 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i7 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i7 != 5) {
            j.s("Unknown textAlignment: ", i7, "WebvttCueParser");
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        aVar.f2503c = alignment;
        float f6 = this.f5343e;
        int i8 = this.f5344f;
        if (f6 != -3.4028235E38f && i8 == 0 && (f6 < 0.0f || f6 > 1.0f)) {
            f5 = 1.0f;
        } else if (f6 != -3.4028235E38f) {
            f5 = f6;
        } else if (i8 == 0) {
            f5 = 1.0f;
        }
        aVar.f2504e = f5;
        aVar.f2505f = i8;
        aVar.g = this.g;
        aVar.f2506h = f3;
        aVar.f2507i = i5;
        float f7 = this.f5347j;
        if (i5 == 0) {
            f3 = 1.0f - f3;
        } else if (i5 == 1) {
            f3 = f3 <= 0.5f ? f3 * 2.0f : (1.0f - f3) * 2.0f;
        } else if (i5 != 2) {
            throw new IllegalStateException(String.valueOf(i5));
        }
        aVar.f2510l = Math.min(f7, f3);
        aVar.f2513p = this.f5348k;
        CharSequence charSequence = this.f5342c;
        if (charSequence != null) {
            aVar.f2501a = charSequence;
            aVar.f2502b = null;
        }
        return aVar;
    }
}
