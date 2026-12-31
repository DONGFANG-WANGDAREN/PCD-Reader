package G3;

import L2.j0;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j implements S3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f491a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f493c;

    public j(File file) {
        k kVar = k.f494k;
        this.f492b = file;
        this.f493c = kVar;
    }

    @Override // S3.b
    public final Iterator iterator() {
        switch (this.f491a) {
            case 0:
                return new h(this);
            default:
                return new h(this, (byte) 0);
        }
    }

    public j(j jVar, j0 j0Var) {
        this.f492b = jVar;
        this.f493c = j0Var;
    }
}
