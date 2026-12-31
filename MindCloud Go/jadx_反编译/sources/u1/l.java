package u1;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f8655a;

    static {
        m eVar;
        try {
            eVar = new n((WebViewProviderFactoryBoundaryInterface) d4.a.b(WebViewProviderFactoryBoundaryInterface.class, d4.a.q()));
        } catch (ClassNotFoundException unused) {
            eVar = new e();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
        f8655a = eVar;
    }
}
