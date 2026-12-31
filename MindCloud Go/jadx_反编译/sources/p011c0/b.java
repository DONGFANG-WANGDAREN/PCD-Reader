package p011c0;

import E.C0013n;
import M.j;
import U.AbstractC0081f;
import U.C0087l;
import U.C0089n;
import U.C0091p;
import U.H;
import U.I;
import U.N;
import U.T;
import U.Z;
import U.a0;
import X.InterfaceC0132g;
import X.k;
import X.l;
import Z.A;
import Z.s;
import Z.t;
import Z.u;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.PlaybackMetrics;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.android.core.internal.gestures.SentryGestureListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import p000a.a;
import p006b0.C0175j;
import p006b0.E;
import p015d0.q;
import p015d0.r;
import p027g0.c;
import p027g0.e;
import p043k0.m;
import p043k0.n;
import p043k0.p;
import p043k0.v;
import p043k0.w;
import p058o0.g;
import p072r0.B;
import p091v2.G;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements l, k, Scope.IWithTransaction, ScopeCallback, v, InterfaceC0132g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f4413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4414l;

    public /* synthetic */ b(Object obj, Object obj2) {
        this.f4413k = obj;
        this.f4414l = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:278:0x0527  */
    /* JADX WARN: Code duplicated, block: B:279:0x0529  */
    /* JADX WARN: Code duplicated, block: B:287:0x053f  */
    /* JADX WARN: Code duplicated, block: B:288:0x0541  */
    /* JADX WARN: Code duplicated, block: B:294:0x0557  */
    /* JADX WARN: Code duplicated, block: B:296:0x0562  */
    /* JADX WARN: Code duplicated, block: B:299:0x056d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0575  */
    /* JADX WARN: Code duplicated, block: B:308:0x0586  */
    /* JADX WARN: Code duplicated, block: B:311:0x0597  */
    /* JADX WARN: Code duplicated, block: B:315:0x059f  */
    /* JADX WARN: Code duplicated, block: B:320:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:323:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:327:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:332:0x05df  */
    /* JADX WARN: Code duplicated, block: B:333:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:334:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:335:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:336:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:337:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:338:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:339:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:340:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:341:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:344:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:347:0x0626  */
    /* JADX WARN: Code duplicated, block: B:350:0x0631  */
    /* JADX WARN: Code duplicated, block: B:351:0x0636  */
    /* JADX WARN: Code duplicated, block: B:353:0x0640  */
    /* JADX WARN: Code duplicated, block: B:356:0x064b  */
    /* JADX WARN: Code duplicated, block: B:358:0x064f  */
    /* JADX WARN: Code duplicated, block: B:361:0x0654 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:362:0x0656  */
    /* JADX WARN: Code duplicated, block: B:363:0x0659  */
    /* JADX WARN: Code duplicated, block: B:365:0x065e  */
    /* JADX WARN: Code duplicated, block: B:377:0x067e  */
    /* JADX WARN: Code duplicated, block: B:378:0x0680 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x0682  */
    /* JADX WARN: Code duplicated, block: B:381:0x0688  */
    /* JADX WARN: Code duplicated, block: B:382:0x068a  */
    /* JADX WARN: Code duplicated, block: B:384:0x0693  */
    /* JADX WARN: Code duplicated, block: B:385:0x0696  */
    /* JADX WARN: Code duplicated, block: B:386:0x0698  */
    /* JADX WARN: Code duplicated, block: B:391:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:394:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:397:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:401:0x06e5 A[Catch: all -> 0x06f4, TryCatch #0 {all -> 0x06f4, blocks: (B:399:0x06e1, B:401:0x06e5, B:404:0x06f6, B:405:0x0700, B:407:0x0706, B:409:0x0713, B:411:0x0717), top: B:418:0x06e1 }] */
    /* JADX WARN: Code duplicated, block: B:407:0x0706 A[Catch: all -> 0x06f4, TryCatch #0 {all -> 0x06f4, blocks: (B:399:0x06e1, B:401:0x06e5, B:404:0x06f6, B:405:0x0700, B:407:0x0706, B:409:0x0713, B:411:0x0717), top: B:418:0x06e1 }] */
    /* JADX WARN: Code duplicated, block: B:417:0x0721 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:418:0x06e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x0713 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0700 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.l
    public void a(Object obj, C0089n c0089n) {
        int i4;
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        C0013n c0013n;
        C0013n c0013n2;
        C0013n c0013n3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z5;
        int i16;
        int i17;
        k kVar;
        int i18;
        E e5;
        int i19;
        int iW;
        boolean z6;
        int i20;
        h hVar;
        String str;
        Iterator it;
        g gVar;
        l lVar;
        C0091p c0091p;
        int i21;
        int i22;
        C0091p c0091p2;
        int i23;
        int i24;
        k kVar2;
        C0091p c0091p3;
        int i25;
        int i26;
        C0091p c0091p4;
        int i27;
        int i28;
        C0087l c0087l;
        int i29;
        f fVar = (f) this.f4413k;
        N n = (N) this.f4414l;
        l lVar2 = (l) obj;
        SparseArray sparseArray = fVar.f4425e;
        SparseArray sparseArray2 = new SparseArray(c0089n.f2206a.size());
        for (int i30 = 0; i30 < c0089n.f2206a.size(); i30++) {
            SparseBooleanArray sparseBooleanArray = c0089n.f2206a;
            a.o(i30, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i30);
            a aVar = (a) sparseArray.get(iKeyAt);
            aVar.getClass();
            sparseArray2.append(iKeyAt, aVar);
        }
        lVar2.getClass();
        if (c0089n.f2206a.size() == 0) {
            return;
        }
        int i31 = 0;
        while (true) {
            boolean z7 = true;
            if (i31 >= c0089n.f2206a.size()) {
                break;
            }
            SparseBooleanArray sparseBooleanArray2 = c0089n.f2206a;
            a.o(i31, sparseBooleanArray2.size());
            int iKeyAt2 = sparseBooleanArray2.keyAt(i31);
            a aVar2 = (a) sparseArray2.get(iKeyAt2);
            aVar2.getClass();
            if (iKeyAt2 == 0) {
                h hVar2 = lVar2.f4448c;
                synchronized (hVar2) {
                    try {
                        hVar2.d.getClass();
                        T t4 = hVar2.f4439e;
                        hVar2.f4439e = aVar2.f4406b;
                        Iterator it2 = hVar2.f4438c.values().iterator();
                        while (it2.hasNext()) {
                            g gVar2 = (g) it2.next();
                            if (!gVar2.b(t4, hVar2.f4439e) || gVar2.a(aVar2)) {
                                it2.remove();
                                if (gVar2.f4429a.equals(hVar2.f4440f)) {
                                    hVar2.a(gVar2);
                                }
                                if (gVar2.f4432e) {
                                    hVar2.d.d(aVar2, gVar2.f4429a);
                                }
                            }
                        }
                        hVar2.d(aVar2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iKeyAt2 == 11) {
                h hVar3 = lVar2.f4448c;
                int i32 = lVar2.f4455l;
                synchronized (hVar3) {
                    try {
                        hVar3.d.getClass();
                        if (i32 != 0) {
                            z7 = false;
                        }
                        Iterator it3 = hVar3.f4438c.values().iterator();
                        while (it3.hasNext()) {
                            g gVar3 = (g) it3.next();
                            if (gVar3.a(aVar2)) {
                                it3.remove();
                                boolean zEquals = gVar3.f4429a.equals(hVar3.f4440f);
                                if (zEquals) {
                                    hVar3.a(gVar3);
                                }
                                if (gVar3.f4432e) {
                                    if (z7 && zEquals) {
                                        boolean z8 = gVar3.f4433f;
                                    }
                                    hVar3.d.d(aVar2, gVar3.f4429a);
                                }
                            }
                        }
                        hVar3.d(aVar2);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                lVar2.f4448c.e(aVar2);
            }
            i31++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c0089n.f2206a.get(0)) {
            a aVar3 = (a) sparseArray2.get(0);
            aVar3.getClass();
            if (lVar2.f4454k != null) {
                lVar2.c(aVar3.f4406b, aVar3.d);
            }
        }
        if (c0089n.f2206a.get(2) && lVar2.f4454k != null) {
            E e6 = (E) n;
            e6.N();
            G gListIterator = e6.f3991i0.f4203i.d.f2171a.listIterator(0);
            loop4: while (true) {
                if (!gListIterator.hasNext()) {
                    c0087l = null;
                    break;
                }
                Z z9 = (Z) gListIterator.next();
                for (int i33 = 0; i33 < z9.f2160a; i33++) {
                    if (z9.f2163e[i33] && (c0087l = z9.f2161b.d[i33].f2269r) != null) {
                        break loop4;
                    }
                }
            }
            if (c0087l != null) {
                PlaybackMetrics.Builder builderL = i.l(lVar2.f4454k);
                int i34 = 0;
                while (true) {
                    if (i34 >= c0087l.n) {
                        i29 = 1;
                        break;
                    }
                    UUID uuid = c0087l.f2201k[i34].f2198l;
                    if (uuid.equals(AbstractC0081f.d)) {
                        i29 = 3;
                        break;
                    } else if (uuid.equals(AbstractC0081f.f2186e)) {
                        i29 = 2;
                        break;
                    } else {
                        if (uuid.equals(AbstractC0081f.f2185c)) {
                            i29 = 6;
                            break;
                        }
                        i34++;
                    }
                }
                builderL.setDrmType(i29);
            }
        }
        if (c0089n.f2206a.get(1011)) {
            lVar2.f4444A++;
        }
        I i35 = lVar2.f4457o;
        if (i35 == null) {
            i8 = 4;
            i5 = 5;
            i10 = 13;
            i6 = 7;
            i7 = 6;
            i9 = 9;
        } else {
            int i36 = i35.f2080k;
            Context context = lVar2.f4446a;
            boolean z10 = lVar2.f4464w == 4;
            if (i36 == 1001) {
                c0013n = new C0013n(20, 0, 4);
                i5 = 5;
            } else {
                if (i35 instanceof C0175j) {
                    C0175j c0175j = (C0175j) i35;
                    z4 = c0175j.f4244m == 1;
                    i4 = c0175j.f4247q;
                } else {
                    i4 = 0;
                    z4 = false;
                }
                Throwable cause = i35.getCause();
                cause.getClass();
                if (!(cause instanceof IOException)) {
                    i5 = 5;
                    int i37 = 24;
                    i6 = 7;
                    i7 = 6;
                    i8 = 4;
                    i9 = 9;
                    if (z4 && (i4 == 0 || i4 == 1)) {
                        c0013n3 = new C0013n(35, 0, 4);
                    } else if (z4 && i4 == 3) {
                        c0013n3 = new C0013n(15, 0, 4);
                    } else if (z4 && i4 == 2) {
                        c0013n3 = new C0013n(23, 0, 4);
                    } else {
                        if (cause instanceof p) {
                            i10 = 13;
                            c0013n2 = new C0013n(13, X.G.y(((p) cause).n), 4);
                        } else {
                            i10 = 13;
                            if (cause instanceof m) {
                                c0013n = new C0013n(14, ((m) cause).f7162k, 4);
                            } else if (cause instanceof OutOfMemoryError) {
                                c0013n = new C0013n(14, 0, 4);
                            } else if (cause instanceof q) {
                                c0013n = new C0013n(17, 0, 4);
                            } else if (cause instanceof r) {
                                c0013n2 = new C0013n(18, ((r) cause).f4869k, 4);
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (X.G.x(errorCode)) {
                                    case 6002:
                                        break;
                                    case 6003:
                                        i37 = 28;
                                        break;
                                    case 6004:
                                        i37 = 25;
                                        break;
                                    case 6005:
                                        i37 = 26;
                                        break;
                                    default:
                                        i37 = 27;
                                        break;
                                }
                                c0013n2 = new C0013n(i37, errorCode, 4);
                            } else {
                                c0013n = new C0013n(22, 0, 4);
                            }
                        }
                        c0013n = c0013n2;
                    }
                    c0013n = c0013n3;
                    i10 = 13;
                } else if (cause instanceof u) {
                    i5 = 5;
                    c0013n = new C0013n(5, ((u) cause).f3261m, 4);
                } else {
                    i5 = 5;
                    if ((cause instanceof t) || (cause instanceof H)) {
                        i11 = 4;
                        i12 = 6;
                        i13 = 7;
                        c0013n = new C0013n(z10 ? 10 : 11, 0, 4);
                    } else {
                        boolean z11 = cause instanceof s;
                        if (z11 || (cause instanceof A)) {
                            i14 = 9;
                            if (X.q.a(context).b() == 1) {
                                c0013n = new C0013n(3, 0, 4);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    c0013n = new C0013n(6, 0, 4);
                                    i9 = 9;
                                    i7 = 6;
                                    i10 = 13;
                                    i6 = 7;
                                } else {
                                    i12 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        c0013n = new C0013n(7, 0, 4);
                                        i9 = 9;
                                        i7 = 6;
                                        i6 = 7;
                                        i10 = 13;
                                    } else {
                                        i13 = 7;
                                        if (z11 && ((s) cause).f3260l == 1) {
                                            c0013n = new C0013n(4, 0, 4);
                                            i9 = 9;
                                            i8 = 4;
                                            i7 = 6;
                                            i6 = 7;
                                            i10 = 13;
                                        } else {
                                            i11 = 4;
                                            c0013n = new C0013n(8, 0, 4);
                                        }
                                    }
                                }
                            }
                            i8 = 4;
                        } else if (i36 == 1002) {
                            c0013n = new C0013n(21, 0, 4);
                        } else if (cause instanceof c) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int iY = X.G.y(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (X.G.x(iY)) {
                                    case 6002:
                                        i15 = 24;
                                        break;
                                    case 6003:
                                        i15 = 28;
                                        break;
                                    case 6004:
                                        i15 = 25;
                                        break;
                                    case 6005:
                                        i15 = 26;
                                        break;
                                    default:
                                        i15 = 27;
                                        break;
                                }
                                c0013n = new C0013n(i15, iY, 4);
                            } else if (cause3 instanceof MediaDrmResetException) {
                                c0013n = new C0013n(27, 0, 4);
                            } else if (cause3 instanceof NotProvisionedException) {
                                c0013n = new C0013n(24, 0, 4);
                            } else if (cause3 instanceof DeniedByServerException) {
                                c0013n = new C0013n(29, 0, 4);
                            } else if (cause3 instanceof p027g0.k) {
                                c0013n = new C0013n(23, 0, 4);
                            } else {
                                c0013n = cause3 instanceof p027g0.a ? new C0013n(28, 0, 4) : new C0013n(30, 0, 4);
                            }
                        } else if ((cause instanceof Z.p) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            c0013n = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new C0013n(32, 0, 4) : new C0013n(31, 0, 4);
                        } else {
                            i14 = 9;
                            c0013n = new C0013n(9, 0, 4);
                        }
                        i9 = i14;
                        i10 = 13;
                        i6 = 7;
                        i7 = 6;
                        i8 = 4;
                    }
                    i8 = i11;
                    i7 = i12;
                    i6 = i13;
                    i10 = 13;
                    i9 = 9;
                }
                lVar2.f4447b.execute(new G2.b(19, lVar2, i.f().setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).setErrorCode(c0013n.f308b).setSubErrorCode(c0013n.f309c).setException(i35).build()));
                lVar2.f4445B = true;
                lVar2.f4457o = null;
            }
            i10 = 13;
            i6 = 7;
            i7 = 6;
            i8 = 4;
            i9 = 9;
            lVar2.f4447b.execute(new G2.b(19, lVar2, i.f().setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).setErrorCode(c0013n.f308b).setSubErrorCode(c0013n.f309c).setException(i35).build()));
            lVar2.f4445B = true;
            lVar2.f4457o = null;
        }
        if (c0089n.f2206a.get(2)) {
            E e7 = (E) n;
            e7.N();
            a0 a0Var = e7.f3991i0.f4203i.d;
            boolean zA = a0Var.a(2);
            boolean zA2 = a0Var.a(1);
            i16 = 3;
            boolean zA3 = a0Var.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    c0091p4 = null;
                } else {
                    c0091p4 = null;
                    if (!Objects.equals(lVar2.f4461s, null)) {
                        int i38 = lVar2.f4461s == null ? 1 : 0;
                        lVar2.f4461s = null;
                        i16 = 3;
                        i8 = i8;
                        i17 = 8;
                        lVar2.e(1, jElapsedRealtime, null, i38);
                    }
                    if (!zA2 && !Objects.equals(lVar2.f4462t, c0091p4)) {
                        if (lVar2.f4462t == null) {
                            i28 = 1;
                        } else {
                            i28 = 0;
                        }
                        lVar2.f4462t = c0091p4;
                        lVar2.e(0, jElapsedRealtime, c0091p4, i28);
                    }
                    if (!zA3 && !Objects.equals(lVar2.u, c0091p4)) {
                        if (lVar2.u == null) {
                            i27 = 1;
                        } else {
                            i27 = 0;
                        }
                        lVar2.u = c0091p4;
                        lVar2.e(2, jElapsedRealtime, c0091p4, i27);
                    }
                    kVar = c0091p4;
                }
                i17 = 8;
                if (!zA2) {
                    if (lVar2.f4462t == null) {
                        i28 = 1;
                    } else {
                        i28 = 0;
                    }
                    lVar2.f4462t = c0091p4;
                    lVar2.e(0, jElapsedRealtime, c0091p4, i28);
                }
                if (!zA3) {
                    if (lVar2.u == null) {
                        i27 = 1;
                    } else {
                        i27 = 0;
                    }
                    lVar2.u = c0091p4;
                    lVar2.e(2, jElapsedRealtime, c0091p4, i27);
                }
                kVar = c0091p4;
            } else {
                i16 = 3;
                z5 = false;
            }
            if (lVar2.a(lVar2.f4458p)) {
                kVar2 = lVar2.f4458p;
                c0091p3 = (C0091p) kVar2.f4442l;
                if (c0091p3.f2272v != -1) {
                    i25 = kVar2.f4441k;
                    if (!Objects.equals(lVar2.f4461s, c0091p3)) {
                        if (lVar2.f4461s == null || i25 != 0) {
                            i26 = i25;
                        } else {
                            i26 = 1;
                        }
                        lVar2.f4461s = c0091p3;
                        lVar2.e(1, jElapsedRealtime, c0091p3, i26);
                    }
                    lVar2.f4458p = kVar;
                }
            }
            if (lVar2.a(lVar2.f4459q)) {
                k kVar3 = lVar2.f4459q;
                c0091p2 = (C0091p) kVar3.f4442l;
                i23 = kVar3.f4441k;
                if (!Objects.equals(lVar2.f4462t, c0091p2)) {
                    if (lVar2.f4462t == null || i23 != 0) {
                        i24 = i23;
                    } else {
                        i24 = 1;
                    }
                    lVar2.f4462t = c0091p2;
                    lVar2.e(0, jElapsedRealtime, c0091p2, i24);
                }
                lVar2.f4459q = kVar;
            }
            if (lVar2.a(lVar2.f4460r)) {
                k kVar4 = lVar2.f4460r;
                c0091p = (C0091p) kVar4.f4442l;
                i21 = kVar4.f4441k;
                if (!Objects.equals(lVar2.u, c0091p)) {
                    if (lVar2.u == null || i21 != 0) {
                        i22 = i21;
                    } else {
                        i22 = 1;
                    }
                    lVar2.u = c0091p;
                    lVar2.e(2, jElapsedRealtime, c0091p, i22);
                }
                lVar2.f4460r = kVar;
            }
            switch (X.q.a(lVar2.f4446a).b()) {
                case 0:
                    i18 = 0;
                    break;
                case 1:
                    i18 = i9;
                    break;
                case 2:
                    i18 = 2;
                    break;
                case 3:
                    i18 = i8;
                    break;
                case 4:
                    i18 = i5;
                    break;
                case j.STRING_FIELD_NUMBER /* 5 */:
                    i18 = i7;
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                case 8:
                default:
                    i18 = 1;
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i18 = i16;
                    break;
                case 9:
                    i18 = i17;
                    break;
                case 10:
                    i18 = i6;
                    break;
            }
            if (i18 != lVar2.n) {
                lVar2.n = i18;
                lVar2.f4447b.execute(new G2.b(18, lVar2, i.b().setNetworkType(i18).setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).build()));
            }
            e5 = (E) n;
            if (e5.w() != 2) {
                lVar2.f4463v = false;
            }
            e5.N();
            if (e5.f3991i0.f4201f == null) {
                lVar2.x = false;
                i19 = 10;
            } else {
                i19 = 10;
                if (c0089n.f2206a.get(10)) {
                    lVar2.x = true;
                }
            }
            iW = e5.w();
            if (lVar2.f4463v) {
                if (!lVar2.x) {
                    if (iW == i8) {
                        i10 = 11;
                    } else {
                        i10 = 12;
                        if (iW == 2) {
                            i20 = lVar2.f4456m;
                            if (i20 != 0 || i20 == 2 || i20 == 12) {
                                i10 = 2;
                            } else if (e5.v()) {
                                e5.N();
                                i10 = e5.f3991i0.n != 0 ? i19 : i7;
                            } else {
                                i10 = i6;
                            }
                        } else if (iW == i16) {
                            z6 = true;
                            if (iW == 1 || lVar2.f4456m == 0) {
                                i10 = lVar2.f4456m;
                            }
                        } else if (e5.v()) {
                            e5.N();
                            if (e5.f3991i0.n != 0) {
                                i10 = i9;
                            } else {
                                i10 = i16;
                            }
                        } else {
                            i10 = i8;
                        }
                    }
                }
                if (lVar2.f4456m != i10) {
                    lVar2.f4456m = i10;
                    lVar2.f4445B = z6;
                    lVar2.f4447b.execute(new G2.b(21, lVar2, i.n().setState(lVar2.f4456m).setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).build()));
                }
                if (c0089n.f2206a.get(1028)) {
                    hVar = lVar2.f4448c;
                    a aVar4 = (a) sparseArray2.get(1028);
                    aVar4.getClass();
                    synchronized (hVar) {
                        try {
                            str = hVar.f4440f;
                            if (str != null) {
                                g gVar4 = (g) hVar.f4438c.get(str);
                                gVar4.getClass();
                                hVar.a(gVar4);
                            }
                            it = hVar.f4438c.values().iterator();
                            while (it.hasNext()) {
                                gVar = (g) it.next();
                                it.remove();
                                if (!gVar.f4432e && (lVar = hVar.d) != null) {
                                    lVar.d(aVar4, gVar.f4429a);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            i10 = i5;
            z6 = true;
            if (lVar2.f4456m != i10) {
                lVar2.f4456m = i10;
                lVar2.f4445B = z6;
                lVar2.f4447b.execute(new G2.b(21, lVar2, i.n().setState(lVar2.f4456m).setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).build()));
            }
            if (c0089n.f2206a.get(1028)) {
                hVar = lVar2.f4448c;
                a aVar5 = (a) sparseArray2.get(1028);
                aVar5.getClass();
                synchronized (hVar) {
                    str = hVar.f4440f;
                    if (str != null) {
                        g gVar5 = (g) hVar.f4438c.get(str);
                        gVar5.getClass();
                        hVar.a(gVar5);
                    }
                    it = hVar.f4438c.values().iterator();
                    while (it.hasNext()) {
                        gVar = (g) it.next();
                        it.remove();
                        if (!gVar.f4432e) {
                        }
                    }
                }
            }
        }
        z5 = false;
        i16 = 3;
        i17 = 8;
        kVar = z5;
        if (lVar2.a(lVar2.f4458p)) {
            kVar2 = lVar2.f4458p;
            c0091p3 = (C0091p) kVar2.f4442l;
            if (c0091p3.f2272v != -1) {
                i25 = kVar2.f4441k;
                if (!Objects.equals(lVar2.f4461s, c0091p3)) {
                    if (lVar2.f4461s == null) {
                        i26 = i25;
                    } else {
                        i26 = i25;
                    }
                    lVar2.f4461s = c0091p3;
                    lVar2.e(1, jElapsedRealtime, c0091p3, i26);
                }
                lVar2.f4458p = kVar;
            }
        }
        if (lVar2.a(lVar2.f4459q)) {
            k kVar5 = lVar2.f4459q;
            c0091p2 = (C0091p) kVar5.f4442l;
            i23 = kVar5.f4441k;
            if (!Objects.equals(lVar2.f4462t, c0091p2)) {
                if (lVar2.f4462t == null) {
                    i24 = i23;
                } else {
                    i24 = i23;
                }
                lVar2.f4462t = c0091p2;
                lVar2.e(0, jElapsedRealtime, c0091p2, i24);
            }
            lVar2.f4459q = kVar;
        }
        if (lVar2.a(lVar2.f4460r)) {
            k kVar6 = lVar2.f4460r;
            c0091p = (C0091p) kVar6.f4442l;
            i21 = kVar6.f4441k;
            if (!Objects.equals(lVar2.u, c0091p)) {
                if (lVar2.u == null) {
                    i22 = i21;
                } else {
                    i22 = i21;
                }
                lVar2.u = c0091p;
                lVar2.e(2, jElapsedRealtime, c0091p, i22);
            }
            lVar2.f4460r = kVar;
        }
        switch (X.q.a(lVar2.f4446a).b()) {
            case 0:
                i18 = 0;
                break;
            case 1:
                i18 = i9;
                break;
            case 2:
                i18 = 2;
                break;
            case 3:
                i18 = i8;
                break;
            case 4:
                i18 = i5;
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                i18 = i7;
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
            case 8:
            default:
                i18 = 1;
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                i18 = i16;
                break;
            case 9:
                i18 = i17;
                break;
            case 10:
                i18 = i6;
                break;
        }
        if (i18 != lVar2.n) {
            lVar2.n = i18;
            lVar2.f4447b.execute(new G2.b(18, lVar2, i.b().setNetworkType(i18).setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).build()));
        }
        e5 = (E) n;
        if (e5.w() != 2) {
            lVar2.f4463v = false;
        }
        e5.N();
        if (e5.f3991i0.f4201f == null) {
            lVar2.x = false;
            i19 = 10;
        } else {
            i19 = 10;
            if (c0089n.f2206a.get(10)) {
                lVar2.x = true;
            }
        }
        iW = e5.w();
        if (lVar2.f4463v) {
            if (!lVar2.x) {
                if (iW == i8) {
                    i10 = 11;
                } else {
                    i10 = 12;
                    if (iW == 2) {
                        i20 = lVar2.f4456m;
                        if (i20 != 0) {
                            i10 = 2;
                        } else {
                            i10 = 2;
                        }
                    } else if (iW == i16) {
                        z6 = true;
                        if (iW == 1) {
                            i10 = lVar2.f4456m;
                        } else {
                            i10 = lVar2.f4456m;
                        }
                    } else if (e5.v()) {
                        i10 = i8;
                    } else {
                        e5.N();
                        if (e5.f3991i0.n != 0) {
                            i10 = i9;
                        } else {
                            i10 = i16;
                        }
                    }
                }
            }
            if (lVar2.f4456m != i10) {
                lVar2.f4456m = i10;
                lVar2.f4445B = z6;
                lVar2.f4447b.execute(new G2.b(21, lVar2, i.n().setState(lVar2.f4456m).setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).build()));
            }
            if (c0089n.f2206a.get(1028)) {
                hVar = lVar2.f4448c;
                a aVar6 = (a) sparseArray2.get(1028);
                aVar6.getClass();
                synchronized (hVar) {
                    str = hVar.f4440f;
                    if (str != null) {
                        g gVar6 = (g) hVar.f4438c.get(str);
                        gVar6.getClass();
                        hVar.a(gVar6);
                    }
                    it = hVar.f4438c.values().iterator();
                    while (it.hasNext()) {
                        gVar = (g) it.next();
                        it.remove();
                        if (!gVar.f4432e) {
                        }
                    }
                }
            }
        }
        i10 = i5;
        z6 = true;
        if (lVar2.f4456m != i10) {
            lVar2.f4456m = i10;
            lVar2.f4445B = z6;
            lVar2.f4447b.execute(new G2.b(21, lVar2, i.n().setState(lVar2.f4456m).setTimeSinceCreatedMillis(jElapsedRealtime - lVar2.f4449e).build()));
        }
        if (c0089n.f2206a.get(1028)) {
            hVar = lVar2.f4448c;
            a aVar7 = (a) sparseArray2.get(1028);
            aVar7.getClass();
            synchronized (hVar) {
                str = hVar.f4440f;
                if (str != null) {
                    g gVar7 = (g) hVar.f4438c.get(str);
                    gVar7.getClass();
                    hVar.a(gVar7);
                }
                it = hVar.f4438c.values().iterator();
                while (it.hasNext()) {
                    gVar = (g) it.next();
                    it.remove();
                    if (!gVar.f4432e) {
                    }
                }
            }
        }
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        ((SentryGestureListener) this.f4413k).lambda$clearScope$2((IScope) this.f4414l, iTransaction);
    }

    @Override // p043k0.v
    public int b(Object obj) {
        Context context = (Context) this.f4413k;
        C0091p c0091p = (C0091p) this.f4414l;
        n nVar = (n) obj;
        String str = nVar.f7164b;
        return ((str.equals(c0091p.n) || str.equals(w.c(c0091p))) && nVar.c(context, c0091p, false) && nVar.d(c0091p)) ? 1 : 0;
    }

    @Override // X.k
    public void invoke(Object obj) {
        a aVar = (a) this.f4413k;
        g gVar = (g) this.f4414l;
        l lVar = (l) obj;
        lVar.getClass();
        B b5 = aVar.d;
        if (b5 == null) {
            return;
        }
        C0091p c0091p = (C0091p) gVar.f7734p;
        c0091p.getClass();
        int i4 = gVar.f7732m;
        h hVar = lVar.f4448c;
        T t4 = aVar.f4406b;
        b5.getClass();
        k kVar = new k(c0091p, i4, hVar.c(t4, b5));
        int i5 = gVar.f7731l;
        if (i5 != 0) {
            if (i5 == 1) {
                lVar.f4459q = kVar;
                return;
            } else if (i5 != 2) {
                if (i5 != 3) {
                    return;
                }
                lVar.f4460r = kVar;
                return;
            }
        }
        lVar.f4458p = kVar;
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        ((SentryGestureListener) this.f4413k).lambda$startTracing$0((ITransaction) this.f4414l, iScope);
    }

    @Override // X.InterfaceC0132g
    public void accept(Object obj) {
        e eVar = (e) this.f4413k;
        ((p072r0.H) obj).C(eVar.f5375a, eVar.f5376b, (g) this.f4414l);
    }
}
