package L2;

import io.sentry.Integration;
import io.sentry.flutter.SentryFlutterPlugin;
import java.io.File;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements Function1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1118k;

    public /* synthetic */ j0(int i4) {
        this.f1118k = i4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f1118k) {
            case 0:
                File file = (File) obj;
                K3.i.e(file, "it");
                return Boolean.valueOf(file.isFile());
            case 1:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 2:
                p106z3.f fVar = (p106z3.f) obj;
                if (fVar instanceof U3.r) {
                    return (U3.r) fVar;
                }
                return null;
            case 3:
                return Boolean.valueOf(SentryFlutterPlugin.Companion.setupReplay$lambda$0((Integration) obj));
            case 4:
                return null;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                int i4 = p088u3.K.f8702h;
                return null;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                int i5 = p088u3.N.f8713c;
                return null;
            default:
                int i6 = p088u3.S.n;
                return null;
        }
    }
}
