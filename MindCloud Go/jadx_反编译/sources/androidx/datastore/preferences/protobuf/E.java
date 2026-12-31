package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0154s f3648b = new C0154s(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3649a;

    public E(C0148l c0148l) {
        AbstractC0159x.a(c0148l, "output");
        this.f3649a = c0148l;
        c0148l.f3743b = this;
    }

    public void a(int i4, Object obj, V v4) {
        C0148l c0148l = (C0148l) this.f3649a;
        c0148l.C0(i4, 3);
        v4.b((AbstractC0137a) obj, c0148l.f3743b);
        c0148l.C0(i4, 4);
    }

    public E() {
        K k4;
        S s4 = S.f3677c;
        try {
            k4 = (K) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            k4 = f3648b;
        }
        K[] kArr = {C0154s.f3774b, k4};
        D d = new D();
        d.f3647a = kArr;
        Charset charset = AbstractC0159x.f3778a;
        this.f3649a = d;
    }
}
