package p072r0;

import U.H;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends H {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final I f8266m;

    public l0(String str, a0 a0Var) {
        super(str, null, false, 1);
        this.f8266m = I.j(a0Var);
    }

    @Override // U.H, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        I i4 = this.f8266m;
        if (i4.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + i4;
    }
}
