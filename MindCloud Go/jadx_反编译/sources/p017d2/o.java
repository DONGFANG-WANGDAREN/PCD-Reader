package p017d2;

import A2.j;
import L1.g;
import T2.d;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory;
import java.util.HashMap;
import p006b0.C0176k;
import p008b2.a;
import p013c2.c;
import p017d2.o;
import p021e2.InterfaceC0205b;
import p072r0.A;
import p087u2.m;

/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC0205b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4982c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4984f;

    public o(d dVar, c cVar, b bVar) {
        this.f4984f = dVar;
        this.d = null;
        this.f4983e = null;
        this.f4980a = false;
        this.f4981b = cVar;
        this.f4982c = bVar;
    }

    @Override // p021e2.InterfaceC0205b
    public void a(a aVar) {
        ((d) this.f4984f).f4961w.post(new B.a(this, aVar, 8, false));
    }

    public m b(int i4) {
        m mVar;
        m c0176k;
        HashMap map = (HashMap) this.f4982c;
        m mVar2 = (m) map.get(Integer.valueOf(i4));
        if (mVar2 != null) {
            return mVar2;
        }
        final d dVar = (d) this.f4983e;
        dVar.getClass();
        if (i4 == 0) {
            final Class clsAsSubclass = DashMediaSource$Factory.class.asSubclass(A.class);
            final int i5 = 0;
            mVar = new m() { // from class: r0.o
                @Override // p087u2.m
                public final Object get() {
                    switch (i5) {
                        case 0:
                            return C0329p.e((Class) clsAsSubclass, dVar);
                        case 1:
                            return C0329p.e((Class) clsAsSubclass, dVar);
                        case 2:
                            return C0329p.e((Class) clsAsSubclass, dVar);
                        default:
                            return new V(dVar, (p104z0.m) ((o) clsAsSubclass).f4981b);
                    }
                }
            };
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    final Class clsAsSubclass2 = HlsMediaSource$Factory.class.asSubclass(A.class);
                    final int i6 = 2;
                    mVar = new m() { // from class: r0.o
                        @Override // p087u2.m
                        public final Object get() {
                            switch (i6) {
                                case 0:
                                    return C0329p.e((Class) clsAsSubclass2, dVar);
                                case 1:
                                    return C0329p.e((Class) clsAsSubclass2, dVar);
                                case 2:
                                    return C0329p.e((Class) clsAsSubclass2, dVar);
                                default:
                                    return new V(dVar, (p104z0.m) ((o) clsAsSubclass2).f4981b);
                            }
                        }
                    };
                } else if (i4 == 3) {
                    c0176k = new C0176k(2, RtspMediaSource$Factory.class.asSubclass(A.class));
                } else {
                    if (i4 != 4) {
                        throw new IllegalArgumentException(j.i(i4, "Unrecognized contentType: "));
                    }
                    final int i7 = 3;
                    c0176k = new m() { // from class: r0.o
                        @Override // p087u2.m
                        public final Object get() {
                            switch (i7) {
                                case 0:
                                    return C0329p.e((Class) this, dVar);
                                case 1:
                                    return C0329p.e((Class) this, dVar);
                                case 2:
                                    return C0329p.e((Class) this, dVar);
                                default:
                                    return new V(dVar, (p104z0.m) ((o) this).f4981b);
                            }
                        }
                    };
                }
                map.put(Integer.valueOf(i4), c0176k);
                return c0176k;
            }
            final Class clsAsSubclass3 = SsMediaSource$Factory.class.asSubclass(A.class);
            final int i8 = 1;
            mVar = new m() { // from class: r0.o
                @Override // p087u2.m
                public final Object get() {
                    switch (i8) {
                        case 0:
                            return C0329p.e((Class) clsAsSubclass3, dVar);
                        case 1:
                            return C0329p.e((Class) clsAsSubclass3, dVar);
                        case 2:
                            return C0329p.e((Class) clsAsSubclass3, dVar);
                        default:
                            return new V(dVar, (p104z0.m) ((o) clsAsSubclass3).f4981b);
                    }
                }
            };
        }
        c0176k = mVar;
        map.put(Integer.valueOf(i4), c0176k);
        return c0176k;
    }

    public void c(a aVar) {
        m mVar = (m) ((d) this.f4984f).f4959t.get((b) this.f4982c);
        if (mVar != null) {
            mVar.p(aVar);
        }
    }

    public o(p104z0.m mVar, g gVar) {
        this.f4981b = mVar;
        this.f4984f = gVar;
        this.f4982c = new HashMap();
        this.d = new HashMap();
        this.f4980a = true;
    }
}
