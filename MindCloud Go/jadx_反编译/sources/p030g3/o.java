package p030g3;

import B2.b;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5710c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5712f;
    public final p g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f5713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f5715j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String[] f5716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o[] f5717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Locale[] f5718m;

    public o(boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i4, p pVar, Integer num, String str, b bVar, String[] strArr, o[] oVarArr, Locale[] localeArr) {
        this.f5708a = z4;
        this.f5709b = z5;
        this.f5710c = z6;
        this.d = z7;
        this.f5711e = z8;
        this.f5712f = i4;
        this.g = pVar;
        this.f5713h = num;
        this.f5714i = str;
        this.f5715j = bVar;
        this.f5716k = strArr;
        this.f5717l = oVarArr;
        this.f5718m = localeArr;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v1 g3.o, still in use, count: 2, list:
          (r8v1 g3.o) from 0x021e: PHI (r8v2 g3.o) = (r8v1 g3.o), (r8v4 g3.o) binds: [B:120:0x0211, B:312:0x04fc] A[DONT_GENERATE, DONT_INLINE]
          (r8v1 g3.o) from 0x01e8: MOVE (r30v5 g3.o) = (r8v1 g3.o) (LINE:489)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static p030g3.o a(org.json.JSONObject r35) {
        /*
            Method dump skipped, instruction units count: 1740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p030g3.o.a(org.json.JSONObject):g3.o");
    }
}
