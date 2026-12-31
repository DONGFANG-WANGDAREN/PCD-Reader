package Z;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p087u2.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3244k;

    @Override // p087u2.e
    public final boolean apply(Object obj) {
        switch (this.f3244k) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            default:
                return ((String) obj) != null;
        }
    }
}
