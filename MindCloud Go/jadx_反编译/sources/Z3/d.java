package Z3;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3288a;

    static {
        try {
            Iterator it = Arrays.asList(new V3.b()).iterator();
            K3.i.e(it, "<this>");
            f3288a = S3.c.c0(new S3.a(new G3.n(1, it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
