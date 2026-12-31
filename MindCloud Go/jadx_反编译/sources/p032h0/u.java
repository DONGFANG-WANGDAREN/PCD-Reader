package p032h0;

import U.C0090o;
import U.C0093s;
import U.H;
import V.b;
import W0.j;
import X.E;
import X.G;
import X.s;
import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p025f1.i;
import p025f1.k;
import p104z0.F;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class u implements o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f5927i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f5928j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f5930b;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f5933f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5934h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5931c = new s();
    public byte[] g = new byte[1024];

    public u(String str, E e5, j jVar, boolean z4) {
        this.f5929a = str;
        this.f5930b = e5;
        this.d = jVar;
        this.f5932e = z4;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        throw new IllegalStateException();
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        l lVar = (l) pVar;
        lVar.y(this.g, 0, 6, false);
        byte[] bArr = this.g;
        s sVar = this.f5931c;
        sVar.K(bArr, 6);
        if (k.a(sVar)) {
            return true;
        }
        lVar.y(this.g, 6, 3, false);
        sVar.K(this.g, 9);
        return k.a(sVar);
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        String strN;
        this.f5933f.getClass();
        int length = (int) pVar.getLength();
        int i4 = this.f5934h;
        byte[] bArr = this.g;
        if (i4 == bArr.length) {
            this.g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.g;
        int i5 = this.f5934h;
        int i6 = pVar.read(bArr2, i5, bArr2.length - i5);
        if (i6 != -1) {
            int i7 = this.f5934h + i6;
            this.f5934h = i7;
            if (length == -1 || i7 != length) {
                return 0;
            }
        }
        s sVar = new s(this.g);
        k.d(sVar);
        String strN2 = sVar.n(StandardCharsets.UTF_8);
        long jU = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strN2)) {
                while (true) {
                    String strN3 = sVar.n(StandardCharsets.UTF_8);
                    if (strN3 == null) {
                        break;
                    }
                    if (k.f5354a.matcher(strN3).matches()) {
                        do {
                            strN = sVar.n(StandardCharsets.UTF_8);
                            if (strN == null) {
                                break;
                            }
                        } while (!strN.isEmpty());
                    } else {
                        Matcher matcher2 = i.f5349a.matcher(strN3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    f(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = k.c(strGroup);
                String str = G.f2730a;
                long jB = this.f5930b.b(G.U((jU + jC2) - jC, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                F f3 = f(jB - jC2);
                byte[] bArr3 = this.g;
                int i8 = this.f5934h;
                s sVar2 = this.f5931c;
                sVar2.K(bArr3, i8);
                f3.e(this.f5934h, sVar2);
                f3.g(jB, 1, this.f5934h, 0, null);
                return -1;
            }
            if (strN2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f5927i.matcher(strN2);
                if (!matcher3.find()) {
                    throw H.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strN2));
                }
                Matcher matcher4 = f5928j.matcher(strN2);
                if (!matcher4.find()) {
                    throw H.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strN2));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = k.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                long j4 = Long.parseLong(strGroup3);
                String str2 = G.f2730a;
                jU = G.U(j4, 1000000L, 90000L, RoundingMode.DOWN);
            }
            strN2 = sVar.n(StandardCharsets.UTF_8);
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        if (this.f5932e) {
            qVar = new b(qVar, this.d);
        }
        this.f5933f = qVar;
        qVar.o(new B0.b(-9223372036854775807L));
    }

    public final F f(long j4) {
        F fU = this.f5933f.u(0, 3);
        C0090o c0090o = new C0090o();
        c0090o.f2230m = U.G.n("text/vtt");
        c0090o.d = this.f5929a;
        c0090o.f2234r = j4;
        A2.j.p(c0090o, fU);
        this.f5933f.f();
        return fU;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
