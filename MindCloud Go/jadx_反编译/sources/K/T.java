package K;

import android.content.Context;
import java.io.File;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class T extends K3.j implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f749l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T(int i4, Object obj) {
        super(0);
        this.f748k = i4;
        this.f749l = obj;
    }

    @Override // J3.a
    public final Object invoke() {
        switch (this.f748k) {
            case 0:
                Object obj = U.d;
                File file = (File) this.f749l;
                synchronized (obj) {
                    U.f750c.remove(file.getAbsolutePath());
                }
                return p097w3.h.f9088a;
            case 1:
                Context context = (Context) this.f749l;
                String strConcat = "FlutterSharedPreferences".concat(".preferences_pb");
                K3.i.e(strConcat, "fileName");
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(strConcat));
            case 2:
                File file2 = (File) ((T) this.f749l).invoke();
                if (G3.l.Q(file2).equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    K3.i.d(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            case 3:
                ((S.d) this.f749l).getClass();
                throw new IllegalStateException("Can't access ViewModels from detached fragment");
            default:
                p095w1.i iVar = (p095w1.i) this.f749l;
                return BigInteger.valueOf(iVar.f9063k).shiftLeft(32).or(BigInteger.valueOf(iVar.f9064l)).shiftLeft(32).or(BigInteger.valueOf(iVar.f9065m));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(Context context, M.b bVar) {
        super(0);
        this.f748k = 1;
        this.f749l = context;
    }
}
