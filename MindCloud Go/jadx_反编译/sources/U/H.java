package U;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class H extends IOException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2078k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2079l;

    public H(String str, Throwable th, boolean z4, int i4) {
        super(str, th);
        this.f2078k = z4;
        this.f2079l = i4;
    }

    public static H a(RuntimeException runtimeException, String str) {
        return new H(str, runtimeException, true, 1);
    }

    public static H b(String str, Exception exc) {
        return new H(str, exc, true, 4);
    }

    public static H c(String str) {
        return new H(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.f2078k);
        sb.append(", dataType=");
        return p066q.a.e(sb, this.f2079l, "}");
    }
}
