package g4;

import U3.AbstractC0121v;
import U3.B;
import Z3.n;
import android.media.SoundPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k implements g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f5748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p017d2.j f5749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Z3.c f5750m;
    public Integer n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f5751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f4.a f5752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public l f5753q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public h4.d f5754r;

    public k(m mVar, p017d2.j jVar) {
        K3.i.e(jVar, "soundPoolManager");
        this.f5748k = mVar;
        this.f5749l = jVar;
        b4.e eVar = B.f2342a;
        this.f5750m = AbstractC0121v.a(n.f3308a);
        f4.a aVar = mVar.f5760c;
        this.f5752p = aVar;
        jVar.h0(aVar);
        f4.a aVar2 = this.f5752p;
        K3.i.e(aVar2, "audioContext");
        l lVar = (l) ((HashMap) jVar.f4966m).get(aVar2.a());
        if (lVar != null) {
            this.f5753q = lVar;
        } else {
            throw new IllegalStateException(("Could not create SoundPool " + this.f5752p).toString());
        }
    }

    @Override // g4.g
    public final void C(h4.c cVar) {
        K3.i.e(cVar, "source");
        cVar.b(this);
    }

    @Override // g4.g
    public final boolean N() {
        return false;
    }

    @Override // g4.g
    public final void O(float f3) {
        Integer num = this.f5751o;
        if (num != null) {
            this.f5753q.f5755a.setRate(num.intValue(), f3);
        }
    }

    @Override // g4.g
    public final void Q(int i4) {
        if (i4 != 0) {
            throw new UnsupportedOperationException("LOW_LATENCY mode does not support: seek");
        }
        Integer num = this.f5751o;
        if (num != null) {
            int iIntValue = num.intValue();
            stop();
            if (this.f5748k.n) {
                this.f5753q.f5755a.resume(iIntValue);
            }
        }
    }

    @Override // g4.g
    public final void W(float f3, float f5) {
        Integer num = this.f5751o;
        if (num != null) {
            this.f5753q.f5755a.setVolume(num.intValue(), f3, f5);
        }
    }

    @Override // g4.g
    public final /* bridge */ /* synthetic */ Integer X() {
        return null;
    }

    public final void b(h4.d dVar) throws Throwable {
        k kVar;
        h4.d dVar2;
        Throwable th;
        if (dVar != null) {
            synchronized (this.f5753q.f5757c) {
                try {
                    Map map = this.f5753q.f5757c;
                    Object arrayList = map.get(dVar);
                    if (arrayList == null) {
                        try {
                            arrayList = new ArrayList();
                            map.put(dVar, arrayList);
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    List list = (List) arrayList;
                    k kVar2 = (k) p100x3.g.t(list);
                    if (kVar2 != null) {
                        boolean z4 = kVar2.f5748k.f5768m;
                        this.f5748k.h(z4);
                        this.n = kVar2.n;
                        this.f5748k.c("Reusing soundId " + this.n + " for " + dVar + " is prepared=" + z4 + ' ' + this);
                        kVar = this;
                        dVar2 = dVar;
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f5748k.h(false);
                        this.f5748k.c("Fetching actual URL for " + dVar);
                        Z3.c cVar = this.f5750m;
                        b4.e eVar = B.f2342a;
                        kVar = this;
                        dVar2 = dVar;
                        try {
                            AbstractC0121v.g(cVar, b4.d.f4387m, new j(dVar2, kVar, this, jCurrentTimeMillis, null), 2);
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    }
                    list.add(this);
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } else {
            kVar = this;
            dVar2 = dVar;
        }
        kVar.f5754r = dVar2;
    }

    @Override // g4.g
    public final /* bridge */ /* synthetic */ Integer getDuration() {
        return null;
    }

    @Override // g4.g
    public final void h(boolean z4) {
        Integer num = this.f5751o;
        if (num != null) {
            this.f5753q.f5755a.setLoop(num.intValue(), z4 ? -1 : 0);
        }
    }

    @Override // g4.g
    public final void pause() {
        Integer num = this.f5751o;
        if (num != null) {
            this.f5753q.f5755a.pause(num.intValue());
        }
    }

    @Override // g4.g, p043k0.k
    public final void release() {
        stop();
        Integer num = this.n;
        if (num != null) {
            int iIntValue = num.intValue();
            h4.d dVar = this.f5754r;
            if (dVar == null) {
                return;
            }
            synchronized (this.f5753q.f5757c) {
                try {
                    List list = (List) this.f5753q.f5757c.get(dVar);
                    if (list == null) {
                        return;
                    }
                    if ((list.size() == 1 ? list.get(0) : null) == this) {
                        this.f5753q.f5757c.remove(dVar);
                        this.f5753q.f5755a.unload(iIntValue);
                        this.f5753q.f5756b.remove(num);
                        this.f5748k.c("unloaded soundId " + iIntValue);
                    } else {
                        list.remove(this);
                    }
                    this.n = null;
                    b(null);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // g4.g
    public final void start() {
        Integer num = this.f5751o;
        Integer num2 = this.n;
        if (num != null) {
            this.f5753q.f5755a.resume(num.intValue());
            return;
        }
        if (num2 != null) {
            SoundPool soundPool = this.f5753q.f5755a;
            int iIntValue = num2.intValue();
            m mVar = this.f5748k;
            float f3 = mVar.g;
            this.f5751o = Integer.valueOf(soundPool.play(iIntValue, f3, f3, 0, mVar.f5765j == f4.f.f5371l ? -1 : 0, mVar.f5764i));
        }
    }

    @Override // g4.g
    public final void stop() {
        Integer num = this.f5751o;
        if (num != null) {
            this.f5753q.f5755a.stop(num.intValue());
            this.f5751o = null;
        }
    }

    @Override // g4.g
    public final void v(f4.a aVar) {
        if (!this.f5752p.a().equals(aVar.a())) {
            release();
            p017d2.j jVar = this.f5749l;
            jVar.h0(aVar);
            l lVar = (l) ((HashMap) jVar.f4966m).get(aVar.a());
            if (lVar == null) {
                throw new IllegalStateException(("Could not create SoundPool " + aVar).toString());
            }
            this.f5753q = lVar;
        }
        this.f5752p = aVar;
    }

    @Override // g4.g
    public final void a() {
    }

    @Override // g4.g
    public final void reset() {
    }
}
