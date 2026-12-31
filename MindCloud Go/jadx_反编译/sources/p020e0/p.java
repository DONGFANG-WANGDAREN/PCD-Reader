package p020e0;

import C1.i;
import J0.b;
import X.G;
import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
import p024f0.c;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f5126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f5127l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f5130p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5131q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5132r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5133s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TreeMap f5129o = new TreeMap();
    public final Handler n = G.o(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f5128m = new b(1);

    public p(c cVar, d dVar, i iVar) {
        this.f5130p = cVar;
        this.f5127l = dVar;
        this.f5126k = iVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f5133s) {
            if (message.what != 1) {
                return false;
            }
            n nVar = (n) message.obj;
            long j4 = nVar.f5120a;
            long j5 = nVar.f5121b;
            Long lValueOf = Long.valueOf(j5);
            TreeMap treeMap = this.f5129o;
            Long l3 = (Long) treeMap.get(lValueOf);
            if (l3 == null) {
                treeMap.put(Long.valueOf(j5), Long.valueOf(j4));
                return true;
            }
            if (l3.longValue() > j4) {
                treeMap.put(Long.valueOf(j5), Long.valueOf(j4));
            }
        }
        return true;
    }
}
