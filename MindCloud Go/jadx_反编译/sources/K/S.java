package K;

import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class S extends K3.j implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final S f747k = new S(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        File file = (File) obj;
        K3.i.e(file, "it");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        K3.i.d(absolutePath, "file.canonicalFile.absolutePath");
        return new j0(absolutePath);
    }
}
