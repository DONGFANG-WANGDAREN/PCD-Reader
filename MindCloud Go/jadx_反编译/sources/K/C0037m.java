package K;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: K.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0037m extends K3.j implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O f835l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0037m(O o4, int i4) {
        super(0);
        this.f834k = i4;
        this.f835l = o4;
    }

    @Override // J3.a
    public final Object invoke() throws IOException {
        switch (this.f834k) {
            case 0:
                return ((X) this.f835l.f738j.getValue()).f765b;
            default:
                U u = this.f835l.f731a;
                File canonicalFile = ((File) u.f752b.invoke()).getCanonicalFile();
                synchronized (U.d) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = U.f750c;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    K3.i.d(absolutePath, "path");
                    linkedHashSet.add(absolutePath);
                }
                return new X(canonicalFile, (j0) u.f751a.invoke(canonicalFile), new T(0, canonicalFile));
        }
    }
}
