package com.google.android.gms.common.internal;

import U.C0088m;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p004a3.b;
import p008b2.d;
import p011c0.e;
import p013c2.c;
import p013c2.g;
import p017d2.m;
import p021e2.C;
import p021e2.D;
import p021e2.InterfaceC0205b;
import p021e2.f;
import p021e2.h;
import p021e2.p;
import p021e2.r;
import p021e2.s;
import p021e2.t;
import p021e2.u;
import p021e2.v;
import p021e2.w;
import p021e2.x;
import p021e2.y;
import p021e2.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p008b2.c[] f4586H = new p008b2.c[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final String f4587A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile String f4588B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public p008b2.a f4589C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f4590D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public volatile y f4591E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final AtomicInteger f4592F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Set f4593G;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile String f4594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0088m f4595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Context f4596m;
    public final C n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f4597o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f4598p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f4599q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public r f4600r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0205b f4601s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public IInterface f4602t;
    public final ArrayList u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public v f4603v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4604w;
    public final h x;
    public final h y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f4605z;

    public a(Context context, Looper looper, int i4, e eVar, g gVar, p013c2.h hVar) {
        synchronized (C.g) {
            try {
                if (C.f5148h == null) {
                    C.f5148h = new C(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C c5 = C.f5148h;
        Object obj = d.f4337b;
        s.d(gVar);
        s.d(hVar);
        h hVar2 = new h(gVar);
        h hVar3 = new h(hVar);
        String str = (String) eVar.d;
        this.f4594k = null;
        this.f4598p = new Object();
        this.f4599q = new Object();
        this.u = new ArrayList();
        this.f4604w = 1;
        this.f4589C = null;
        this.f4590D = false;
        this.f4591E = null;
        this.f4592F = new AtomicInteger(0);
        s.e(context, "Context must not be null");
        this.f4596m = context;
        s.e(looper, "Looper must not be null");
        s.e(c5, "Supervisor must not be null");
        this.n = c5;
        this.f4597o = new t(this, looper);
        this.f4605z = i4;
        this.x = hVar2;
        this.y = hVar3;
        this.f4587A = str;
        Set set = (Set) eVar.f4418b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f4593G = set;
    }

    public static /* bridge */ /* synthetic */ boolean u(a aVar, int i4, int i5, IInterface iInterface) {
        synchronized (aVar.f4598p) {
            try {
                if (aVar.f4604w != i4) {
                    return false;
                }
                aVar.v(i5, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p013c2.c
    public final Set a() {
        return l() ? this.f4593G : Collections.EMPTY_SET;
    }

    @Override // p013c2.c
    public final void b(String str) {
        this.f4594k = str;
        k();
    }

    @Override // p013c2.c
    public final void c(f fVar, Set set) {
        Bundle bundleO = o();
        String str = this.f4588B;
        int i4 = p008b2.e.f4339a;
        Scope[] scopeArr = p021e2.e.y;
        Bundle bundle = new Bundle();
        int i5 = this.f4605z;
        p008b2.c[] cVarArr = p021e2.e.f5164z;
        p021e2.e eVar = new p021e2.e(6, i5, i4, null, null, scopeArr, bundle, null, cVarArr, cVarArr, true, 0, false, str);
        eVar.n = this.f4596m.getPackageName();
        eVar.f5170q = bundleO;
        if (set != null) {
            eVar.f5169p = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            eVar.f5171r = new Account("<<default account>>", "com.google");
            if (fVar != null) {
                eVar.f5168o = ((D) fVar).f5155b;
            }
        }
        eVar.f5172s = f4586H;
        eVar.f5173t = n();
        if (this instanceof p060o2.h) {
            eVar.f5175w = true;
        }
        try {
            synchronized (this.f4599q) {
                try {
                    r rVar = this.f4600r;
                    if (rVar != null) {
                        rVar.a(new u(this, this.f4592F.get()), eVar);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e5) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e5);
            int i6 = this.f4592F.get();
            t tVar = this.f4597o;
            tVar.sendMessage(tVar.obtainMessage(6, i6, 3));
        } catch (RemoteException e6) {
            e = e6;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i7 = this.f4592F.get();
            w wVar = new w(this, 8, null, null);
            t tVar2 = this.f4597o;
            tVar2.sendMessage(tVar2.obtainMessage(1, i7, -1, wVar));
        } catch (SecurityException e7) {
            throw e7;
        } catch (RuntimeException e8) {
            e = e8;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i8 = this.f4592F.get();
            w wVar2 = new w(this, 8, null, null);
            t tVar3 = this.f4597o;
            tVar3.sendMessage(tVar3.obtainMessage(1, i8, -1, wVar2));
        }
    }

    @Override // p013c2.c
    public final void e(InterfaceC0205b interfaceC0205b) {
        this.f4601s = interfaceC0205b;
        v(2, null);
    }

    @Override // p013c2.c
    public final boolean f() {
        boolean z4;
        synchronized (this.f4598p) {
            int i4 = this.f4604w;
            z4 = true;
            if (i4 != 2 && i4 != 3) {
                z4 = false;
            }
        }
        return z4;
    }

    @Override // p013c2.c
    public final p008b2.c[] g() {
        y yVar = this.f4591E;
        if (yVar == null) {
            return null;
        }
        return yVar.f5221l;
    }

    @Override // p013c2.c
    public final void h() {
        if (!isConnected() || this.f4595l == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // p013c2.c
    public final String i() {
        return this.f4594k;
    }

    @Override // p013c2.c
    public final boolean isConnected() {
        boolean z4;
        synchronized (this.f4598p) {
            z4 = this.f4604w == 4;
        }
        return z4;
    }

    @Override // p013c2.c
    public final void j(b bVar) {
        ((m) bVar.f3376l).n.f4961w.post(new B.b(5, bVar));
    }

    @Override // p013c2.c
    public final void k() {
        this.f4592F.incrementAndGet();
        synchronized (this.u) {
            try {
                int size = this.u.size();
                for (int i4 = 0; i4 < size; i4++) {
                    p pVar = (p) this.u.get(i4);
                    synchronized (pVar) {
                        pVar.f5206a = null;
                    }
                }
                this.u.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f4599q) {
            this.f4600r = null;
        }
        v(1, null);
    }

    @Override // p013c2.c
    public boolean l() {
        return false;
    }

    public abstract IInterface m(IBinder iBinder);

    public p008b2.c[] n() {
        return f4586H;
    }

    public Bundle o() {
        return new Bundle();
    }

    public final IInterface p() {
        IInterface iInterface;
        synchronized (this.f4598p) {
            try {
                if (this.f4604w == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f4602t;
                s.e(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String q();

    public abstract String r();

    public boolean s() {
        return d() >= 211700000;
    }

    public void t() {
        System.currentTimeMillis();
    }

    public final void v(int i4, IInterface iInterface) {
        C0088m c0088m;
        if ((i4 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f4598p) {
            try {
                this.f4604w = i4;
                this.f4602t = iInterface;
                if (i4 == 1) {
                    v vVar = this.f4603v;
                    if (vVar != null) {
                        C c5 = this.n;
                        String str = (String) this.f4595l.f2205b;
                        s.d(str);
                        this.f4595l.getClass();
                        if (this.f4587A == null) {
                            this.f4596m.getClass();
                        }
                        c5.a(str, vVar, this.f4595l.f2204a);
                        this.f4603v = null;
                    }
                } else if (i4 == 2 || i4 == 3) {
                    v vVar2 = this.f4603v;
                    if (vVar2 != null && (c0088m = this.f4595l) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) c0088m.f2205b) + " on com.google.android.gms");
                        C c6 = this.n;
                        String str2 = (String) this.f4595l.f2205b;
                        s.d(str2);
                        this.f4595l.getClass();
                        if (this.f4587A == null) {
                            this.f4596m.getClass();
                        }
                        c6.a(str2, vVar2, this.f4595l.f2204a);
                        this.f4592F.incrementAndGet();
                    }
                    v vVar3 = new v(this, this.f4592F.get());
                    this.f4603v = vVar3;
                    String strR = r();
                    boolean zS = s();
                    C0088m c0088m2 = new C0088m();
                    c0088m2.f2205b = strR;
                    c0088m2.f2204a = zS;
                    this.f4595l = c0088m2;
                    if (zS && d() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f4595l.f2205b)));
                    }
                    C c7 = this.n;
                    String str3 = (String) this.f4595l.f2205b;
                    s.d(str3);
                    this.f4595l.getClass();
                    String name = this.f4587A;
                    if (name == null) {
                        name = this.f4596m.getClass().getName();
                    }
                    if (!c7.b(new z(str3, this.f4595l.f2204a), vVar3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + ((String) this.f4595l.f2205b) + " on com.google.android.gms");
                        int i5 = this.f4592F.get();
                        x xVar = new x(this, 16);
                        t tVar = this.f4597o;
                        tVar.sendMessage(tVar.obtainMessage(7, i5, -1, xVar));
                    }
                } else if (i4 == 4) {
                    s.d(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
