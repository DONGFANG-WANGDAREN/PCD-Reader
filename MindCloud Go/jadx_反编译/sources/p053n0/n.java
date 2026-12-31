package p053n0;

import X.AbstractC0126a;
import android.os.Parcel;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import p008b2.c;
import p017d2.i;
import p032h0.f;
import p054n1.s;
import p054n1.t;
import p054n1.u;
import p060o2.b;
import p060o2.e;
import p060o2.g;
import p060o2.j;
import p060o2.k;
import p060o2.l;
import p060o2.w;
import p072r0.b0;
import p075r3.p;
import p084t2.d;
import p088u3.E;
import p104z0.F;
import p104z0.o;
import p104z0.q;
import p104z0.y;
import z1.h;

/* JADX INFO: loaded from: classes.dex */
public final class n implements q, i, h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f7454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f7455l;

    public /* synthetic */ n(Object obj, Object obj2) {
        this.f7454k = obj;
        this.f7455l = obj2;
    }

    public View a(int i4, int i5, int i6, int i7) {
        int iS;
        int i8;
        int iT;
        View viewO;
        int left;
        int i9;
        int right;
        int i10;
        T0.i iVar = (T0.i) this.f7455l;
        s sVar = (s) this.f7454k;
        switch (sVar.f7581a) {
            case 0:
                iS = sVar.f7582b.s();
                break;
            default:
                iS = sVar.f7582b.u();
                break;
        }
        switch (sVar.f7581a) {
            case 0:
                t tVar = sVar.f7582b;
                i8 = tVar.f7587f;
                iT = tVar.t();
                break;
            default:
                t tVar2 = sVar.f7582b;
                i8 = tVar2.g;
                iT = tVar2.r();
                break;
        }
        int i11 = i8 - iT;
        int i12 = i5 > i4 ? 1 : -1;
        View view = null;
        while (i4 != i5) {
            switch (sVar.f7581a) {
                case 0:
                    viewO = sVar.f7582b.o(i4);
                    break;
                default:
                    viewO = sVar.f7582b.o(i4);
                    break;
            }
            switch (sVar.f7581a) {
                case 0:
                    u uVar = (u) viewO.getLayoutParams();
                    left = viewO.getLeft() - ((u) viewO.getLayoutParams()).f7588a.left;
                    i9 = ((ViewGroup.MarginLayoutParams) uVar).leftMargin;
                    break;
                default:
                    u uVar2 = (u) viewO.getLayoutParams();
                    left = viewO.getTop() - ((u) viewO.getLayoutParams()).f7588a.top;
                    i9 = ((ViewGroup.MarginLayoutParams) uVar2).topMargin;
                    break;
            }
            int i13 = left - i9;
            switch (sVar.f7581a) {
                case 0:
                    u uVar3 = (u) viewO.getLayoutParams();
                    right = viewO.getRight() + ((u) viewO.getLayoutParams()).f7588a.right;
                    i10 = ((ViewGroup.MarginLayoutParams) uVar3).rightMargin;
                    break;
                default:
                    u uVar4 = (u) viewO.getLayoutParams();
                    right = viewO.getBottom() + ((u) viewO.getLayoutParams()).f7588a.bottom;
                    i10 = ((ViewGroup.MarginLayoutParams) uVar4).bottomMargin;
                    break;
            }
            int i14 = right + i10;
            iVar.f1861b = iS;
            iVar.f1862c = i11;
            iVar.d = i13;
            iVar.f1863e = i14;
            if (i6 != 0) {
                iVar.f1860a = i6;
                if (iVar.a()) {
                    return viewO;
                }
            }
            if (i7 != 0) {
                iVar.f1860a = i7;
                if (iVar.a()) {
                    view = viewO;
                }
            }
            i4 += i12;
        }
        return view;
    }

    @Override // p017d2.i
    public void accept(Object obj, Object obj2) {
        g gVar;
        c cVar;
        d dVar = (d) obj2;
        p060o2.h hVar = (p060o2.h) obj;
        f fVar = (f) this.f7454k;
        LocationRequest locationRequest = (LocationRequest) this.f7455l;
        hVar.getClass();
        O.f fVarE = fVar.e();
        p017d2.g gVar2 = (p017d2.g) fVarE.f1313c;
        Objects.requireNonNull(gVar2);
        c[] cVarArrG = hVar.g();
        boolean z4 = false;
        if (cVarArrG != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= cVarArrG.length) {
                    cVar = null;
                    break;
                }
                cVar = cVarArrG[i4];
                if ("location_updates_with_callback".equals(cVar.f4334k)) {
                    break;
                } else {
                    i4++;
                }
            }
            if (cVar != null && cVar.a() >= 1) {
                z4 = true;
            }
        }
        synchronized (hVar.f7761J) {
            try {
                g gVar3 = (g) hVar.f7761J.get(gVar2);
                if (gVar3 == null || z4) {
                    g gVar4 = new g(fVar);
                    hVar.f7761J.put(gVar2, gVar4);
                    gVar = gVar4;
                } else {
                    f fVar2 = gVar3.f7759c;
                    synchronized (fVar2) {
                        O.f fVar3 = (O.f) fVar2.f5786l;
                        if (fVar3 != fVarE) {
                            fVar3.f1312b = null;
                            fVar3.f1313c = null;
                            fVar2.f5786l = fVarE;
                        }
                    }
                    gVar = gVar3;
                    gVar3 = null;
                }
                if (z4) {
                    w wVar = (w) hVar.p();
                    j jVar = new j(2, gVar3 == null ? null : gVar3, gVar, null, gVar2.f4963b + "@" + System.identityHashCode(gVar2.f4962a));
                    e eVar = new e(null, dVar);
                    Parcel parcelA = wVar.a();
                    b.b(parcelA, jVar);
                    b.b(parcelA, locationRequest);
                    parcelA.writeStrongBinder(eVar);
                    wVar.b(parcelA, 88);
                } else {
                    g gVar5 = gVar;
                    w wVar2 = (w) hVar.p();
                    l lVar = new l(1, new k(locationRequest, null, false, false, false, false, Long.MAX_VALUE), null, gVar5, null, new p060o2.c(dVar, gVar5), gVar2.f4963b + "@" + System.identityHashCode(gVar2.f4962a));
                    Parcel parcelA2 = wVar2.a();
                    b.b(parcelA2, lVar);
                    wVar2.b(parcelA2, 59);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public o b(Object... objArr) {
        Constructor constructorD;
        synchronized (((AtomicBoolean) this.f7455l)) {
            try {
                if (!((AtomicBoolean) this.f7455l).get()) {
                    try {
                        constructorD = ((E) this.f7454k).d();
                    } catch (ClassNotFoundException unused) {
                        ((AtomicBoolean) this.f7455l).set(true);
                        constructorD = null;
                    } catch (Exception e5) {
                        throw new RuntimeException("Error instantiating extension", e5);
                    }
                }
                constructorD = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (constructorD == null) {
            return null;
        }
        try {
            return (o) constructorD.newInstance(objArr);
        } catch (Exception e6) {
            throw new IllegalStateException("Unexpected error creating extractor", e6);
        }
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.f7455l;
        if (((p030g3.n) this.f7454k) == null) {
            return;
        }
        for (Object obj : arrayList) {
            if (obj instanceof p075r3.u) {
                p075r3.u uVar = (p075r3.u) obj;
                p030g3.n nVar = (p030g3.n) this.f7454k;
                uVar.getClass();
                String str = uVar.f8358a;
                nVar.getClass();
                ((h3.g) nVar.f5707l).b("VideoError", str, null);
            } else {
                ((h3.g) ((p030g3.n) this.f7454k).f5707l).c((p) obj);
            }
        }
        arrayList.clear();
    }

    public F d(int i4) {
        int i5 = 0;
        while (true) {
            int[] iArr = (int[]) this.f7454k;
            if (i5 >= iArr.length) {
                AbstractC0126a.e("BaseMediaChunkOutput", "Unmatched track of type: " + i4);
                return new p104z0.n();
            }
            if (i4 == iArr[i5]) {
                return ((b0[]) this.f7455l)[i5];
            }
            i5++;
        }
    }

    @Override // p104z0.q
    public void f() {
        s sVar = (s) this.f7455l;
        sVar.f7474l.post(new p(sVar, 0));
    }

    @Override // p104z0.q
    public F u(int i4, int i5) {
        return (b0) this.f7454k;
    }

    public n(int i4) {
        switch (i4) {
            case 8:
                this.f7454k = new ReentrantLock();
                this.f7455l = new LinkedHashMap();
                break;
            default:
                this.f7455l = new ArrayList();
                break;
        }
    }

    public n(s sVar) {
        this.f7454k = sVar;
        T0.i iVar = new T0.i();
        iVar.f1860a = 0;
        this.f7455l = iVar;
    }

    public n(E e5) {
        this.f7454k = e5;
        this.f7455l = new AtomicBoolean(false);
    }

    @Override // p104z0.q
    public void o(y yVar) {
    }
}
