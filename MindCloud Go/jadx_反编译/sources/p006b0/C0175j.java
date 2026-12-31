package p006b0;

import U.C0091p;
import U.I;
import X.G;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import p000a.a;
import p072r0.B;

/* JADX INFO: renamed from: b0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0175j extends I {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4244m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0091p f4246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final B f4248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f4249s;

    public C0175j(int i4, Exception exc, int i5) {
        this(i4, exc, i5, null, -1, null, 4, null, false);
    }

    public final C0175j a(B b5) {
        String message = getMessage();
        String str = G.f2730a;
        return new C0175j(message, getCause(), this.f2080k, this.f4244m, this.n, this.f4245o, this.f4246p, this.f4247q, b5, this.f2081l, this.f4249s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0175j(String str, Throwable th, int i4, int i5, String str2, int i6, C0091p c0091p, int i7, B b5, long j4, boolean z4) {
        super(str, th, i4, j4);
        Bundle bundle = Bundle.EMPTY;
        a.i(!z4 || i5 == 1);
        a.i(th != null || i5 == 3);
        this.f4244m = i5;
        this.n = str2;
        this.f4245o = i6;
        this.f4246p = c0091p;
        this.f4247q = i7;
        this.f4248r = b5;
        this.f4249s = z4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0175j(int i4, Exception exc, int i5, String str, int i6, C0091p c0091p, int i7, B b5, boolean z4) {
        String str2;
        int i8;
        C0091p c0091p2;
        String string;
        String str3;
        if (i4 == 0) {
            str2 = str;
            i8 = i6;
            c0091p2 = c0091p;
            string = "Source error";
        } else if (i4 != 1) {
            if (i4 != 3) {
                string = "Unexpected runtime error";
            } else {
                string = "Remote error";
            }
            str2 = str;
            i8 = i6;
            c0091p2 = c0091p;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i8 = i6;
            sb.append(i8);
            sb.append(", format=");
            c0091p2 = c0091p;
            sb.append(c0091p2);
            sb.append(", format_supported=");
            String str4 = G.f2730a;
            if (i7 == 0) {
                str3 = "NO";
            } else if (i7 == 1) {
                str3 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i7 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i7 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else if (i7 == 4) {
                str3 = "YES";
            } else {
                throw new IllegalStateException();
            }
            sb.append(str3);
            string = sb.toString();
        }
        this(TextUtils.isEmpty(null) ? string : p066q.a.c(string, ": null"), exc, i5, i4, str2, i8, c0091p2, i7, b5, SystemClock.elapsedRealtime(), z4);
    }
}
