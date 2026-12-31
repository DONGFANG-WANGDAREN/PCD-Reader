package Q2;

import M.j;
import defpackage.f;
import p065p3.C0302b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1400k;

    public /* synthetic */ a(int i4) {
        this.f1400k = i4;
    }

    @Override // J3.a
    public final Object invoke() {
        switch (this.f1400k) {
            case 0:
                return 33554432;
            case 1:
                return new f(0);
            case 2:
                return new f(1);
            case 3:
                return new C0302b(1);
            case 4:
                return new f(2);
            case j.STRING_FIELD_NUMBER /* 5 */:
                return new f(2);
            default:
                return new f(3);
        }
    }
}
