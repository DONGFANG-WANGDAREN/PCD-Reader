package p006b0;

import U.T;
import java.util.ArrayList;
import p072r0.AbstractC0314a;
import p072r0.C0336x;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0336x f4168a;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4171e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4170c = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4169b = new Object();

    public c0(AbstractC0314a abstractC0314a, boolean z4) {
        this.f4168a = new C0336x(abstractC0314a, z4);
    }

    @Override // p006b0.V
    public final Object a() {
        return this.f4169b;
    }

    @Override // p006b0.V
    public final T b() {
        return this.f4168a.y;
    }
}
