package Z;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class i extends IOException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3223k;

    public i(int i4) {
        this.f3223k = i4;
    }

    public i(int i4, Exception exc) {
        super(exc);
        this.f3223k = i4;
    }

    public i(String str, int i4) {
        super(str);
        this.f3223k = i4;
    }

    public i(String str, Exception exc, int i4) {
        super(str, exc);
        this.f3223k = i4;
    }
}
