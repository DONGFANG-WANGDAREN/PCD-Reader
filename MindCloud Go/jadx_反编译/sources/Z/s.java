package Z;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class s extends i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3260l;

    public s() {
        super(2008);
        this.f3260l = 1;
    }

    public static s a(IOException iOException, int i4) {
        int i5;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i5 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i5 = 1004;
        } else {
            i5 = (message == null || !k2.a.R(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i5 == 2007 ? new r("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007) : new s(iOException, i5, i4);
    }

    public s(String str, int i4) {
        super(str, i4 == 2000 ? 2001 : i4);
        this.f3260l = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s(IOException iOException, int i4, int i5) {
        if (i4 == 2000 && i5 == 1) {
            i4 = 2001;
        }
        super(i4, iOException);
        this.f3260l = i5;
    }

    public s(String str, IOException iOException, int i4) {
        super(str, iOException, i4 == 2000 ? 2001 : i4);
        this.f3260l = 1;
    }
}
