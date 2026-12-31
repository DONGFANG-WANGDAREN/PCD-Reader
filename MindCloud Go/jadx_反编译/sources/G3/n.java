package G3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements S3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f500b;

    public /* synthetic */ n(int i4, Object obj) {
        this.f499a = i4;
        this.f500b = obj;
    }

    @Override // S3.b
    public final Iterator iterator() {
        switch (this.f499a) {
            case 0:
                return new m(this);
            default:
                return (Iterator) this.f500b;
        }
    }
}
