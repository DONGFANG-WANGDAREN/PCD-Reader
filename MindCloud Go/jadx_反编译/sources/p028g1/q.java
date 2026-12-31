package p028g1;

import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f5556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5558c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5560f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5563j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5564k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5565l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5566m;

    public q(F f3) {
        this.f5556a = f3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(int i4) {
        long j4 = this.f5565l;
        if (j4 != -9223372036854775807L) {
            long j5 = this.f5557b;
            long j6 = this.f5564k;
            if (j5 == j6) {
                return;
            }
            int i5 = (int) (j5 - j6);
            this.f5556a.g(j4, this.f5566m ? 1 : 0, i5, i4, null);
        }
    }
}
