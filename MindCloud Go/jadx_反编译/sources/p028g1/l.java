package p028g1;

import p000a.a;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f5499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5501c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5503f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5504h;

    public l(F f3) {
        this.f5499a = f3;
    }

    public final void a(byte[] bArr, int i4, int i5) {
        if (this.f5501c) {
            int i6 = this.f5503f;
            int i7 = (i4 + 1) - i6;
            if (i7 >= i5) {
                this.f5503f = (i5 - i4) + i6;
            } else {
                this.d = ((bArr[i7] & 192) >> 6) == 0;
                this.f5501c = false;
            }
        }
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
    public final void b(int i4, long j4, boolean z4) {
        a.u(this.f5504h != -9223372036854775807L);
        if (this.f5502e == 182 && z4 && this.f5500b) {
            this.f5499a.g(this.f5504h, this.d ? 1 : 0, (int) (j4 - this.g), i4, null);
        }
        if (this.f5502e != 179) {
            this.g = j4;
        }
    }
}
