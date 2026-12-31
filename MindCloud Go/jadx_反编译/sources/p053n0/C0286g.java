package p053n0;

import X.s;
import p017d2.r;
import p030g3.c;
import p058o0.a;
import p058o0.b;
import p058o0.d;
import p058o0.e;
import p058o0.f;
import p058o0.g;
import p058o0.h;
import p058o0.i;
import p058o0.j;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: renamed from: n0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0286g implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f7409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f7410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f7411c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f7412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f7413f;
    public q g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f7415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f7416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7417k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7418l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7419m;

    public C0286g(C0290k c0290k, int i4) {
        i dVar;
        i iVar;
        this.d = i4;
        String str = c0290k.f7434c.n;
        str.getClass();
        switch (str) {
            case "video/3gpp":
                dVar = new d(c0290k, 0);
                iVar = dVar;
                break;
            case "video/hevc":
                dVar = new e(c0290k, 1);
                iVar = dVar;
                break;
            case "audio/amr-wb":
            case "audio/3gpp":
                dVar = new p058o0.c(c0290k);
                iVar = dVar;
                break;
            case "audio/mp4a-latm":
                dVar = c0290k.f7435e.equals("MP4A-LATM") ? new f(c0290k) : new a(c0290k);
                iVar = dVar;
                break;
            case "audio/ac3":
                dVar = new b(c0290k);
                iVar = dVar;
                break;
            case "audio/raw":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                dVar = new r(c0290k);
                iVar = dVar;
                break;
            case "video/mp4v-es":
                dVar = new g(c0290k);
                iVar = dVar;
                break;
            case "video/avc":
                dVar = new e(c0290k, 0);
                iVar = dVar;
                break;
            case "audio/opus":
                dVar = new h(c0290k);
                iVar = dVar;
                break;
            case "video/x-vnd.on2.vp8":
                dVar = new j(c0290k);
                iVar = dVar;
                break;
            case "video/x-vnd.on2.vp9":
                dVar = new d(c0290k, 1);
                iVar = dVar;
                break;
            default:
                iVar = null;
                break;
        }
        iVar.getClass();
        this.f7409a = iVar;
        this.f7410b = new s(65507);
        this.f7411c = new s();
        this.f7412e = new Object();
        this.f7413f = new c();
        this.f7415i = -9223372036854775807L;
        this.f7416j = -1;
        this.f7418l = -9223372036854775807L;
        this.f7419m = -9223372036854775807L;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        synchronized (this.f7412e) {
            try {
                if (!this.f7417k) {
                    this.f7417k = true;
                }
                this.f7418l = j4;
                this.f7419m = j5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    /* JADX WARN: Failed to calculate best type for var: r0v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v31 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v4 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // p104z0.o
    public final int d(p104z0.p r18, U.C0093s r19) {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p053n0.C0286g.d(z0.p, U.s):int");
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f7409a.b(qVar, this.d);
        qVar.f();
        qVar.o(new B0.b(-9223372036854775807L));
        this.g = qVar;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
