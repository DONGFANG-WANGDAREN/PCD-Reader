package io.sentry.android.ndk;

import K3.i;
import L2.j0;
import M.j;
import T2.d;
import U.C0091p;
import U.H;
import U.e0;
import X.G;
import X.InterfaceC0132g;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.SparseArray;
import io.flutter.plugin.platform.f;
import io.sentry.Breadcrumb;
import io.sentry.SentryLevel;
import io.sentry.SentryLockReason;
import io.sentry.SpanContext;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.capture.BufferCaptureStrategy;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.flutter.SentryFlutterReplayRecorder;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.vendor.Base64;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p006b0.C0167b;
import p006b0.C0168c;
import p006b0.C0188x;
import p006b0.E;
import p006b0.SurfaceHolderCallbackC0190z;
import p006b0.f0;
import p011c0.k;
import p020e0.g;
import p030g3.n;
import p043k0.r;
import p053n0.A;
import p053n0.B;
import p053n0.C;
import p053n0.D;
import p053n0.l;
import p053n0.m;
import p053n0.o;
import p053n0.u;
import p053n0.y;
import p072r0.U;
import p072r0.Y;
import p088u3.C0344c;
import p088u3.C0350i;
import p088u3.C0357p;
import p091v2.F;
import p091v2.I;
import p091v2.J;
import p091v2.a0;
import p091v2.p0;
import p098x0.C0388c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6635m;

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f6633k = i4;
        this.f6634l = obj;
        this.f6635m = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x035c A[Catch: IllegalArgumentException -> 0x01f4, H -> 0x01f7, TryCatch #0 {IllegalArgumentException -> 0x01f4, blocks: (B:50:0x01d4, B:55:0x01fa, B:57:0x01fe, B:58:0x0201, B:60:0x0209, B:61:0x0211, B:63:0x021d, B:64:0x021f, B:65:0x023b, B:67:0x025e, B:69:0x0266, B:71:0x0271, B:70:0x026c, B:72:0x0276, B:74:0x027a, B:76:0x027e, B:79:0x0291, B:81:0x0297, B:84:0x02a9, B:85:0x02ac, B:86:0x02b4, B:87:0x02bb, B:88:0x02bc, B:89:0x02dc, B:90:0x02df, B:91:0x02e4, B:92:0x02e5, B:95:0x02f3, B:99:0x02fe, B:100:0x0313, B:101:0x031a, B:102:0x031b, B:104:0x0323, B:106:0x032a, B:108:0x0332, B:112:0x0342, B:120:0x0353, B:122:0x035c, B:125:0x036d, B:126:0x0375, B:109:0x0337, B:111:0x033e, B:105:0x0326, B:127:0x0389, B:128:0x038e, B:131:0x03a2, B:133:0x03a8, B:136:0x03b5, B:137:0x03bd, B:138:0x03d8), top: B:235:0x01c2 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x036c  */
    /* JADX WARN: Code duplicated, block: B:125:0x036d A[Catch: IllegalArgumentException -> 0x01f4, H -> 0x01f7, TryCatch #0 {IllegalArgumentException -> 0x01f4, blocks: (B:50:0x01d4, B:55:0x01fa, B:57:0x01fe, B:58:0x0201, B:60:0x0209, B:61:0x0211, B:63:0x021d, B:64:0x021f, B:65:0x023b, B:67:0x025e, B:69:0x0266, B:71:0x0271, B:70:0x026c, B:72:0x0276, B:74:0x027a, B:76:0x027e, B:79:0x0291, B:81:0x0297, B:84:0x02a9, B:85:0x02ac, B:86:0x02b4, B:87:0x02bb, B:88:0x02bc, B:89:0x02dc, B:90:0x02df, B:91:0x02e4, B:92:0x02e5, B:95:0x02f3, B:99:0x02fe, B:100:0x0313, B:101:0x031a, B:102:0x031b, B:104:0x0323, B:106:0x032a, B:108:0x0332, B:112:0x0342, B:120:0x0353, B:122:0x035c, B:125:0x036d, B:126:0x0375, B:109:0x0337, B:111:0x033e, B:105:0x0326, B:127:0x0389, B:128:0x038e, B:131:0x03a2, B:133:0x03a8, B:136:0x03b5, B:137:0x03bd, B:138:0x03d8), top: B:235:0x01c2 }] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        a0 a0VarA;
        int i4;
        boolean z4;
        l lVar;
        long j4;
        int i5 = 4;
        switch (this.f6633k) {
            case 0:
                ((NdkScopeObserver) this.f6634l).lambda$setTrace$6((SpanContext) this.f6635m);
                return;
            case 1:
                ((NdkScopeObserver) this.f6634l).lambda$addBreadcrumb$1((Breadcrumb) this.f6635m);
                return;
            case 2:
                ((NdkScopeObserver) this.f6634l).lambda$setUser$0((User) this.f6635m);
                return;
            case 3:
                BufferCaptureStrategy.stop$lambda$0((File) this.f6634l, (BufferCaptureStrategy) this.f6635m);
                return;
            case 4:
                ReplayExecutorService.submit$lambda$0((Runnable) this.f6634l, (ReplayExecutorService) this.f6635m);
                return;
            case j.STRING_FIELD_NUMBER /* 5 */:
                ((PersistingScopeObserver) this.f6634l).lambda$setReplayId$12((SentryId) this.f6635m);
                return;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((PersistingScopeObserver) this.f6634l).lambda$setContexts$11((Contexts) this.f6635m);
                return;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((PersistingScopeObserver) this.f6634l).lambda$setTransaction$9((String) this.f6635m);
                return;
            case 8:
                ((PersistingScopeObserver) this.f6634l).lambda$setUser$1((User) this.f6635m);
                return;
            case 9:
                ((PersistingScopeObserver) this.f6634l).lambda$setLevel$8((SentryLevel) this.f6635m);
                return;
            case 10:
                ((PersistingScopeObserver) this.f6634l).lambda$serializeToDisk$13((Runnable) this.f6635m);
                return;
            case 11:
                ((PersistingScopeObserver) this.f6634l).lambda$setRequest$6((Request) this.f6635m);
                return;
            case 12:
                ((PersistingScopeObserver) this.f6634l).lambda$setFingerprint$7((Collection) this.f6635m);
                return;
            case 13:
                ((PersistingScopeObserver) this.f6634l).lambda$addBreadcrumb$2((Breadcrumb) this.f6635m);
                return;
            case 14:
                SentryFlutterReplayRecorder.onConfigurationChanged$lambda$0((SentryFlutterReplayRecorder) this.f6634l, (ScreenshotRecorderConfig) this.f6635m);
                return;
            case SentryLockReason.ANY /* 15 */:
                f fVar = (f) this.f6634l;
                a aVar = (a) this.f6635m;
                ((p043k0.l) fVar.f6331o).h();
                p043k0.f fVar2 = (p043k0.f) fVar.n;
                synchronized (fVar2.f7145a) {
                    fVar2.b();
                    aVar.run();
                    break;
                }
                return;
            case 16:
                r rVar = (r) this.f6634l;
                rVar.f7205N.set(rVar.y((d) this.f6635m, rVar.f7194H, 0));
                return;
            case 17:
                p017d2.j jVar = (p017d2.j) this.f6634l;
                I i6 = (I) this.f6635m;
                m mVar = (m) jVar.f4966m;
                mVar.getClass();
                k kVar = mVar.f7447q;
                SparseArray sparseArray = mVar.f7446p;
                Pattern pattern = A.f7337b;
                if (!pattern.matcher((CharSequence) i6.get(0)).matches()) {
                    Matcher matcher = A.f7336a.matcher((CharSequence) i6.get(0));
                    p000a.a.i(matcher.matches());
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    A.a(strGroup);
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    Uri.parse(strGroup2);
                    int iIndexOf = i6.indexOf("");
                    p000a.a.i(iIndexOf > 0);
                    List listSubList = i6.subList(1, iIndexOf);
                    n nVar = new n(16);
                    nVar.t(listSubList);
                    o oVar = new o(nVar);
                    new Y.a(A.f7341h).b(i6.subList(iIndexOf + 1, i6.size()));
                    String strB = oVar.b("CSeq");
                    strB.getClass();
                    int i7 = Integer.parseInt(strB);
                    m mVar2 = (m) kVar.f4443m;
                    o oVar2 = new o(new n(mVar2.f7444m, i7, mVar2.u));
                    k kVar2 = new k();
                    kVar2.f4441k = 405;
                    kVar2.f4442l = oVar2;
                    kVar2.f4443m = "";
                    o oVar3 = (o) kVar2.f4442l;
                    int i8 = kVar2.f4441k;
                    p000a.a.i(oVar3.b("CSeq") != null);
                    F f3 = new F(4);
                    if (i8 == 200) {
                        str = "OK";
                    } else if (i8 == 461) {
                        str = "Unsupported Transport";
                    } else if (i8 == 500) {
                        str = "Internal Server Error";
                    } else if (i8 == 505) {
                        str = "RTSP Version Not Supported";
                    } else if (i8 == 301) {
                        str = "Move Permanently";
                    } else if (i8 == 302) {
                        str = "Move Temporarily";
                    } else if (i8 == 400) {
                        str = "Bad Request";
                    } else if (i8 == 401) {
                        str = "Unauthorized";
                    } else if (i8 == 404) {
                        str = "Not Found";
                    } else if (i8 != 405) {
                        switch (i8) {
                            case 454:
                                str = "Session Not Found";
                                break;
                            case 455:
                                str = "Method Not Valid In This State";
                                break;
                            case 456:
                                str = "Header Field Not Valid";
                                break;
                            case 457:
                                str = "Invalid Range";
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    } else {
                        str = "Method Not Allowed";
                    }
                    String str2 = G.f2730a;
                    Locale locale = Locale.US;
                    f3.b("RTSP/1.0 " + i8 + " " + str);
                    J j5 = oVar3.f7456a;
                    p0 it = j5.n.keySet().iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        I iG = j5.g(str3);
                        for (int i9 = 0; i9 < iG.size(); i9++) {
                            f3.b(String.format(Locale.US, "%s: %s", str3, iG.get(i9)));
                        }
                    }
                    f3.b("");
                    f3.b((String) kVar2.f4443m);
                    mVar2.f7449s.b(f3.f());
                    kVar.f4441k = Math.max(kVar.f4441k, i7 + 1);
                    return;
                }
                Matcher matcher2 = pattern.matcher((CharSequence) i6.get(0));
                p000a.a.i(matcher2.matches());
                String strGroup3 = matcher2.group(1);
                strGroup3.getClass();
                int i10 = Integer.parseInt(strGroup3);
                int iIndexOf2 = i6.indexOf("");
                p000a.a.i(iIndexOf2 > 0);
                List listSubList2 = i6.subList(1, iIndexOf2);
                n nVar2 = new n(16);
                nVar2.t(listSubList2);
                o oVar4 = new o(nVar2);
                String strB2 = new Y.a(A.f7341h).b(i6.subList(iIndexOf2 + 1, i6.size()));
                String strB3 = oVar4.b("CSeq");
                strB3.getClass();
                int i11 = Integer.parseInt(strB3);
                g gVar = mVar.f7442k;
                B b5 = (B) sparseArray.get(i11);
                if (b5 == null) {
                    return;
                }
                sparseArray.remove(i11);
                int i12 = b5.f7343b;
                try {
                    try {
                        if (i10 != 200) {
                            if (i10 == 401) {
                                if (mVar.f7450t == null || mVar.f7439A) {
                                    m.a(mVar, new G3.c(A.g(i12) + " " + i10));
                                    return;
                                }
                                I iG2 = oVar4.f7456a.g(o.a("WWW-Authenticate"));
                                if (iG2.isEmpty()) {
                                    throw H.b("Missing WWW-Authenticate header in a 401 response.", null);
                                }
                                for (int i13 = 0; i13 < iG2.size(); i13++) {
                                    f0 f0VarE = A.e((String) iG2.get(i13));
                                    mVar.x = f0VarE;
                                    if (f0VarE.f4219a == 2) {
                                        kVar.i();
                                        mVar.f7439A = true;
                                        return;
                                    }
                                }
                                kVar.i();
                                mVar.f7439A = true;
                                return;
                            }
                            if (i10 == 461) {
                                String str4 = A.g(i12) + " " + i10;
                                String strB4 = b5.f7344c.b("Transport");
                                strB4.getClass();
                                m.a(mVar, (i12 != 10 || strB4.contains("TCP")) ? new G3.c(str4) : new u(str4));
                                return;
                            }
                            if (i10 != 301 && i10 != 302) {
                                m.a(mVar, new G3.c(A.g(i12) + " " + i10));
                                return;
                            }
                            if (mVar.y != -1) {
                                mVar.y = 0;
                            }
                            String strB5 = oVar4.b("Location");
                            if (strB5 == null) {
                                gVar.h("Redirection without new location.", null);
                                return;
                            }
                            Uri uri = Uri.parse(strB5);
                            mVar.f7448r = uri;
                            L1.a aVarD = A.d(uri);
                            if (aVarD != null) {
                                mVar.f7450t = aVarD;
                            }
                            Uri uri2 = mVar.f7448r;
                            String str5 = mVar.u;
                            kVar.getClass();
                            kVar.j(kVar.e(2, str5, p091v2.f0.b(1, new Object[]{"Accept", "application/sdp"}, null), uri2));
                            return;
                        }
                        switch (i12) {
                            case 1:
                            case 3:
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            case 8:
                            case 9:
                            case 11:
                            case 12:
                                return;
                            case 2:
                                jVar.i0(new p053n0.n(oVar4, p053n0.G.a(strB2)));
                                return;
                            case 4:
                                I iJ = I.j(A.b(oVar4.b("Public")));
                                if (mVar.f7452w != null) {
                                    return;
                                }
                                if (!iJ.isEmpty() && !iJ.contains(2)) {
                                    gVar.h("DESCRIBE not supported.", null);
                                    return;
                                }
                                Uri uri3 = mVar.f7448r;
                                String str6 = mVar.u;
                                kVar.getClass();
                                kVar.j(kVar.e(2, str6, p091v2.f0.b(1, new Object[]{"Accept", "application/sdp"}, null), uri3));
                                return;
                            case j.STRING_FIELD_NUMBER /* 5 */:
                                jVar.j0();
                                return;
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                String strB6 = oVar4.b("Range");
                                C cA = strB6 == null ? C.f7345c : C.a(strB6);
                                try {
                                    String strB7 = oVar4.b("RTP-Info");
                                    if (strB7 == null) {
                                        p091v2.G g = I.f8912l;
                                        a0VarA = a0.f8942o;
                                    } else {
                                        a0VarA = D.a(mVar.f7448r, strB7);
                                    }
                                } catch (H unused) {
                                    p091v2.G g5 = I.f8912l;
                                    a0VarA = a0.f8942o;
                                }
                                I iJ2 = I.j(a0VarA);
                                int i14 = mVar.y;
                                if (i14 != 1) {
                                    i4 = 2;
                                    if (i14 != 2) {
                                        z4 = false;
                                    }
                                    p000a.a.u(z4);
                                    mVar.y = i4;
                                    if (mVar.f7452w == null) {
                                        j4 = mVar.f7451v / 2;
                                        lVar = new l(mVar, j4);
                                        mVar.f7452w = lVar;
                                        if (lVar.f7438m) {
                                            lVar.f7438m = true;
                                            lVar.f7436k.postDelayed(lVar, j4);
                                        }
                                    }
                                    mVar.f7441C = -9223372036854775807L;
                                    mVar.f7443l.f(G.M(cA.f7346a), iJ2);
                                    return;
                                }
                                i4 = 2;
                                z4 = true;
                                p000a.a.u(z4);
                                mVar.y = i4;
                                if (mVar.f7452w == null) {
                                    j4 = mVar.f7451v / 2;
                                    lVar = new l(mVar, j4);
                                    mVar.f7452w = lVar;
                                    if (lVar.f7438m) {
                                        lVar.f7438m = true;
                                        lVar.f7436k.postDelayed(lVar, j4);
                                    }
                                }
                                mVar.f7441C = -9223372036854775807L;
                                mVar.f7443l.f(G.M(cA.f7346a), iJ2);
                                return;
                            case 10:
                                String strB8 = oVar4.b("Session");
                                String strB9 = oVar4.b("Transport");
                                if (strB8 == null || strB9 == null) {
                                    throw H.b("Missing mandatory session or transport header", null);
                                }
                                H0.c cVarC = A.c(strB8);
                                p000a.a.u(mVar.y != -1);
                                mVar.y = 1;
                                mVar.u = (String) cVarC.f542m;
                                mVar.f7451v = cVarC.f541l;
                                mVar.b();
                                return;
                            default:
                                throw new IllegalStateException();
                        }
                    } catch (IllegalArgumentException e5) {
                        e = e5;
                        m.a(mVar, new G3.c(e));
                        return;
                    }
                } catch (H e6) {
                    e = e6;
                    m.a(mVar, new G3.c(e));
                    return;
                }
            case 18:
                y yVar = (y) this.f6634l;
                byte[] bArr = (byte[]) this.f6635m;
                yVar.getClass();
                try {
                    yVar.f7497k.write(bArr);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC0132g) this.f6634l).accept(this.f6635m);
                return;
            case 20:
                ((U) this.f6634l).E((p104z0.y) this.f6635m);
                return;
            case 21:
                C0357p c0357p = (C0357p) this.f6634l;
                String str7 = (String) this.f6635m;
                C0350i c0350i = c0357p.f8773b;
                j0 j0Var = new j0(i5);
                i.e(str7, "messageArg");
                Q2.b bVar = c0350i.f8751a;
                bVar.getClass();
                if (((C0344c) bVar.f1403m).d(c0357p)) {
                    new B2.b((h3.f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", bVar.b(), (L1.g) null).n(p100x3.f.q(new Object[]{c0357p, str7}), new Y(9, j0Var));
                    return;
                } else {
                    p066q.a.h("missing-instance-error", "Callback to `JavaScriptChannel.postMessage` failed because native instance was not in the instance manager.", "");
                    return;
                }
            case 22:
                ((T0.g) this.f6634l).d((Typeface) this.f6635m);
                return;
            case 23:
                ((C0388c) ((p053n0.n) this.f6634l).f7455l).f9102h.a((e0) this.f6635m);
                return;
            case 24:
                p015d0.o oVar5 = (p015d0.o) this.f6634l;
                C0167b c0167b = (C0167b) this.f6635m;
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = oVar5.f4866b;
                String str8 = G.f2730a;
                d.d(surfaceHolderCallbackC0190z.f4322k.f3960H, c0167b);
                return;
            case 25:
                p015d0.o oVar6 = (p015d0.o) this.f6634l;
                e0 e0Var = (e0) this.f6635m;
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z2 = oVar6.f4866b;
                String str9 = G.f2730a;
                E e7 = surfaceHolderCallbackC0190z2.f4322k;
                e7.f3987g0 = e0Var;
                e7.n.e(25, new C0188x(e0Var));
                return;
            case 26:
                p015d0.o oVar7 = (p015d0.o) this.f6634l;
                C0091p c0091p = (C0091p) this.f6635m;
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z3 = oVar7.f4866b;
                String str10 = G.f2730a;
                E e8 = surfaceHolderCallbackC0190z3.f4322k;
                e8.f3970S = c0091p;
                p011c0.f fVar3 = e8.f4003t;
                fVar3.L(fVar3.K(), 1017, new p011c0.c(23));
                return;
            default:
                p015d0.o oVar8 = (p015d0.o) this.f6634l;
                C0168c c0168c = (C0168c) this.f6635m;
                synchronized (c0168c) {
                }
                SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z4 = oVar8.f4866b;
                String str11 = G.f2730a;
                E e9 = surfaceHolderCallbackC0190z4.f4322k;
                p011c0.f fVar4 = e9.f4003t;
                p011c0.a aVarI = fVar4.I((p072r0.B) fVar4.d.f4420e);
                fVar4.L(aVarI, 1020, new E0.a(aVarI, (Object) c0168c, 17));
                e9.f3970S = null;
                return;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i4) {
        this.f6633k = i4;
        this.f6634l = obj;
        this.f6635m = obj2;
    }
}
