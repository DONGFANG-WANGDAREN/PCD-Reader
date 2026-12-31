package p062p;

import java.util.LinkedHashMap;
import p104z0.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7801a;

    public b(int i4) {
        switch (i4) {
            case 1:
                this.f7801a = new LinkedHashMap();
                break;
            default:
                this.f7801a = new LinkedHashMap(0, 0.75f, true);
                break;
        }
    }

    public void a(k kVar) {
        long[] jArr = kVar.f9349e;
        if (jArr.length > 0) {
            Long lValueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.f7801a;
            if (linkedHashMap.containsKey(lValueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(kVar.f9349e[0]), kVar);
        }
    }
}
