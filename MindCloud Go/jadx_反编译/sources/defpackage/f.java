package defpackage;

import K3.i;
import h3.u;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import p056n3.a;
import p056n3.b;
import p056n3.c;
import p056n3.e;
import p056n3.r;
import p056n3.s;
import p056n3.t;
import p056n3.v;
import p056n3.w;
import p075r3.d;
import p075r3.g;
import p075r3.j;
import p075r3.k;
import p075r3.n;
import p075r3.o;
import p075r3.q;
import p088u3.EnumC0351j;
import p088u3.EnumC0355n;
import p088u3.EnumC0358q;
import p088u3.G;
import p088u3.T;

/* JADX INFO: loaded from: classes.dex */
public class f extends u {
    public final /* synthetic */ int d;

    public /* synthetic */ f(int i4) {
        this.d = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22, types: [n3.c[]] */
    /* JADX WARN: Type inference failed for: r2v23, types: [n3.v[]] */
    /* JADX WARN: Type inference failed for: r2v24, types: [n3.t[]] */
    /* JADX WARN: Type inference failed for: r2v71, types: [r3.o[]] */
    /* JADX WARN: Type inference failed for: r2v72, types: [r3.q[]] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [n3.c] */
    /* JADX WARN: Type inference failed for: r6v2, types: [n3.v] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [n3.t] */
    /* JADX WARN: Type inference failed for: r6v6, types: [r3.o] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [r3.q] */
    @Override // h3.u
    public Object f(byte b5, ByteBuffer byteBuffer) {
        ?? r6;
        Object gVar;
        Object sVar;
        ?? r7;
        switch (this.d) {
            case 0:
                i.e(byteBuffer, "buffer");
                if (b5 == -127) {
                    Object objE = e(byteBuffer);
                    List list = objE instanceof List ? (List) objE : null;
                    if (list != null) {
                        return new b((Boolean) list.get(0));
                    }
                    return null;
                }
                if (b5 != -126) {
                    return super.f(b5, byteBuffer);
                }
                Object objE2 = e(byteBuffer);
                List list2 = objE2 instanceof List ? (List) objE2 : null;
                if (list2 != null) {
                    return new a((Boolean) list2.get(0));
                }
                return null;
            case 1:
                i.e(byteBuffer, "buffer");
                int i4 = 0;
                if (b5 == -127) {
                    Long l3 = (Long) e(byteBuffer);
                    if (l3 == null) {
                        return null;
                    }
                    int iLongValue = (int) l3.longValue();
                    t.f7642l.getClass();
                    ?? Values = t.values();
                    int length = Values.length;
                    while (i4 < length) {
                        r6 = Values[i4];
                        if (r6.f7644k != iLongValue) {
                            i4++;
                        }
                    }
                    return null;
                }
                if (b5 == -126) {
                    Long l4 = (Long) e(byteBuffer);
                    if (l4 == null) {
                        return null;
                    }
                    int iLongValue2 = (int) l4.longValue();
                    v.f7647l.getClass();
                    ?? Values2 = v.values();
                    int length2 = Values2.length;
                    while (i4 < length2) {
                        r6 = Values2[i4];
                        if (r6.f7649k != iLongValue2) {
                            i4++;
                        }
                    }
                    return null;
                }
                if (b5 == -125) {
                    Long l5 = (Long) e(byteBuffer);
                    if (l5 == null) {
                        return null;
                    }
                    int iLongValue3 = (int) l5.longValue();
                    c.f7598l.getClass();
                    ?? Values3 = c.values();
                    int length3 = Values3.length;
                    while (i4 < length3) {
                        r6 = Values3[i4];
                        if (r6.f7601k != iLongValue3) {
                            i4++;
                        }
                    }
                    return null;
                }
                if (b5 == -124) {
                    Object objE3 = e(byteBuffer);
                    List list3 = objE3 instanceof List ? (List) objE3 : null;
                    if (list3 == null) {
                        return null;
                    }
                    Object obj = list3.get(0);
                    i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    Object obj2 = list3.get(1);
                    i.c(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                    return new e(zBooleanValue, ((Boolean) obj2).booleanValue(), (Long) list3.get(2));
                }
                if (b5 == -123) {
                    Object objE4 = e(byteBuffer);
                    List list4 = objE4 instanceof List ? (List) objE4 : null;
                    if (list4 == null) {
                        return null;
                    }
                    Double d = (Double) list4.get(0);
                    Double d5 = (Double) list4.get(1);
                    Object obj3 = list4.get(2);
                    i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                    return new r(d, d5, ((Long) obj3).longValue());
                }
                if (b5 == -122) {
                    Object objE5 = e(byteBuffer);
                    List list5 = objE5 instanceof List ? (List) objE5 : null;
                    if (list5 == null) {
                        return null;
                    }
                    Object obj4 = list5.get(0);
                    i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                    return new s((r) obj4);
                }
                if (b5 == -121) {
                    Object objE6 = e(byteBuffer);
                    List list6 = objE6 instanceof List ? (List) objE6 : null;
                    if (list6 != null) {
                        return new w((Long) list6.get(0));
                    }
                    return null;
                }
                if (b5 == -120) {
                    Object objE7 = e(byteBuffer);
                    List list7 = objE7 instanceof List ? (List) objE7 : null;
                    if (list7 == null) {
                        return null;
                    }
                    Object obj5 = list7.get(0);
                    i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceType");
                    return new p056n3.u((v) obj5, (t) list7.get(1));
                }
                if (b5 == -119) {
                    Object objE8 = e(byteBuffer);
                    List list8 = objE8 instanceof List ? (List) objE8 : null;
                    if (list8 == null) {
                        return null;
                    }
                    Object obj6 = list8.get(0);
                    i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                    return new a((String) obj6, (String) list8.get(1));
                }
                if (b5 != -118) {
                    return super.f(b5, byteBuffer);
                }
                Object objE9 = e(byteBuffer);
                List list9 = objE9 instanceof List ? (List) objE9 : null;
                if (list9 == null) {
                    return null;
                }
                Object obj7 = list9.get(0);
                i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.CacheRetrievalType");
                a aVar = (a) list9.get(1);
                Object obj8 = list9.get(2);
                i.c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                return new b((c) obj7, aVar, (List) obj8);
                return r6;
            case 2:
                i.e(byteBuffer, "buffer");
                int i5 = 0;
                if (b5 == -127) {
                    Long l6 = (Long) e(byteBuffer);
                    if (l6 == null) {
                        return null;
                    }
                    int iLongValue4 = (int) l6.longValue();
                    q.f8351l.getClass();
                    ?? Values4 = q.values();
                    int length4 = Values4.length;
                    while (i5 < length4) {
                        r7 = Values4[i5];
                        if (r7.f8353k != iLongValue4) {
                            i5++;
                        }
                    }
                    return null;
                }
                if (b5 == -126) {
                    Long l7 = (Long) e(byteBuffer);
                    if (l7 == null) {
                        return null;
                    }
                    int iLongValue5 = (int) l7.longValue();
                    o.f8344l.getClass();
                    ?? Values5 = o.values();
                    int length5 = Values5.length;
                    while (i5 < length5) {
                        r7 = Values5[i5];
                        if (r7.f8350k != iLongValue5) {
                            i5++;
                        }
                    }
                    return null;
                }
                if (b5 == -125) {
                    Object objE10 = e(byteBuffer);
                    List list10 = objE10 instanceof List ? (List) objE10 : null;
                    if (list10 == null) {
                        return null;
                    }
                    Object obj9 = list10.get(0);
                    i.c(obj9, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue = ((Long) obj9).longValue();
                    Object obj10 = list10.get(1);
                    i.c(obj10, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue2 = ((Long) obj10).longValue();
                    Object obj11 = list10.get(2);
                    i.c(obj11, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue3 = ((Long) obj11).longValue();
                    Object obj12 = list10.get(3);
                    i.c(obj12, "null cannot be cast to non-null type kotlin.Long");
                    return new j(jLongValue, jLongValue2, jLongValue3, ((Long) obj12).longValue());
                }
                if (b5 == -124) {
                    Object objE11 = e(byteBuffer);
                    List list11 = objE11 instanceof List ? (List) objE11 : null;
                    if (list11 == null) {
                        return null;
                    }
                    Object obj13 = list11.get(0);
                    i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.PlatformPlaybackState");
                    return new p075r3.t((o) obj13);
                }
                if (b5 == -123) {
                    Object objE12 = e(byteBuffer);
                    List list12 = objE12 instanceof List ? (List) objE12 : null;
                    if (list12 == null) {
                        return null;
                    }
                    Object obj14 = list12.get(0);
                    i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                    return new k(((Boolean) obj14).booleanValue());
                }
                if (b5 == -122) {
                    Object objE13 = e(byteBuffer);
                    List list13 = objE13 instanceof List ? (List) objE13 : null;
                    if (list13 != null) {
                        return new d((String) list13.get(0));
                    }
                    return null;
                }
                if (b5 == -121) {
                    Object objE14 = e(byteBuffer);
                    List list14 = objE14 instanceof List ? (List) objE14 : null;
                    if (list14 == null) {
                        return null;
                    }
                    Object obj15 = list14.get(0);
                    i.c(obj15, "null cannot be cast to non-null type kotlin.Long");
                    return new p075r3.r(((Long) obj15).longValue());
                }
                if (b5 == -120) {
                    Object objE15 = e(byteBuffer);
                    List list15 = objE15 instanceof List ? (List) objE15 : null;
                    if (list15 == null) {
                        return null;
                    }
                    Object obj16 = list15.get(0);
                    i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                    q qVar = (q) list15.get(1);
                    Object obj17 = list15.get(2);
                    i.c(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                    return new p075r3.f((String) obj16, qVar, (Map) obj17, (String) list15.get(3));
                }
                if (b5 == -119) {
                    Object objE16 = e(byteBuffer);
                    List list16 = objE16 instanceof List ? (List) objE16 : null;
                    if (list16 == null) {
                        return null;
                    }
                    Object obj18 = list16.get(0);
                    i.c(obj18, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue4 = ((Long) obj18).longValue();
                    Object obj19 = list16.get(1);
                    i.c(obj19, "null cannot be cast to non-null type kotlin.Long");
                    sVar = new p075r3.v(jLongValue4, ((Long) obj19).longValue());
                } else {
                    if (b5 != -118) {
                        if (b5 == -117) {
                            Object objE17 = e(byteBuffer);
                            List list17 = objE17 instanceof List ? (List) objE17 : null;
                            if (list17 == null) {
                                return null;
                            }
                            Object obj20 = list17.get(0);
                            i.c(obj20, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj20;
                            Object obj21 = list17.get(1);
                            i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj21;
                            Object obj22 = list17.get(2);
                            i.c(obj22, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj22;
                            Object obj23 = list17.get(3);
                            i.c(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            gVar = new p075r3.e(str, str2, str3, ((Boolean) obj23).booleanValue(), (Long) list17.get(4), (Long) list17.get(5), (Long) list17.get(6), (String) list17.get(7));
                        } else {
                            if (b5 != -116) {
                                if (b5 != -115) {
                                    return super.f(b5, byteBuffer);
                                }
                                Object objE18 = e(byteBuffer);
                                List list18 = objE18 instanceof List ? (List) objE18 : null;
                                if (list18 != null) {
                                    return new n((List) list18.get(0));
                                }
                                return null;
                            }
                            Object objE19 = e(byteBuffer);
                            List list19 = objE19 instanceof List ? (List) objE19 : null;
                            if (list19 == null) {
                                return null;
                            }
                            Object obj24 = list19.get(0);
                            i.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue5 = ((Long) obj24).longValue();
                            Object obj25 = list19.get(1);
                            i.c(obj25, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue6 = ((Long) obj25).longValue();
                            String str4 = (String) list19.get(2);
                            String str5 = (String) list19.get(3);
                            Object obj26 = list19.get(4);
                            i.c(obj26, "null cannot be cast to non-null type kotlin.Boolean");
                            gVar = new g(jLongValue5, jLongValue6, str4, str5, ((Boolean) obj26).booleanValue(), (Long) list19.get(5), (Long) list19.get(6), (Long) list19.get(7), (String) list19.get(8));
                        }
                        return gVar;
                    }
                    Object objE20 = e(byteBuffer);
                    List list20 = objE20 instanceof List ? (List) objE20 : null;
                    if (list20 == null) {
                        return null;
                    }
                    Object obj27 = list20.get(0);
                    i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue7 = ((Long) obj27).longValue();
                    Object obj28 = list20.get(1);
                    i.c(obj28, "null cannot be cast to non-null type kotlin.Long");
                    sVar = new p075r3.s(jLongValue7, ((Long) obj28).longValue());
                }
                return sVar;
                return r7;
            default:
                i.e(byteBuffer, "buffer");
                int i6 = 0;
                if (b5 == -127) {
                    Long l8 = (Long) e(byteBuffer);
                    if (l8 != null) {
                        int iLongValue6 = (int) l8.longValue();
                        EnumC0355n.f8764l.getClass();
                        EnumC0355n[] enumC0355nArrValues = EnumC0355n.values();
                        int length6 = enumC0355nArrValues.length;
                        while (i6 < length6) {
                            EnumC0355n enumC0355n = enumC0355nArrValues[i6];
                            if (enumC0355n.f8769k == iLongValue6) {
                                return enumC0355n;
                            }
                            i6++;
                        }
                    }
                } else if (b5 == -126) {
                    Long l9 = (Long) e(byteBuffer);
                    if (l9 != null) {
                        int iLongValue7 = (int) l9.longValue();
                        EnumC0351j.f8752l.getClass();
                        EnumC0351j[] enumC0351jArrValues = EnumC0351j.values();
                        int length7 = enumC0351jArrValues.length;
                        while (i6 < length7) {
                            EnumC0351j enumC0351j = enumC0351jArrValues[i6];
                            if (enumC0351j.f8759k == iLongValue7) {
                                return enumC0351j;
                            }
                            i6++;
                        }
                    }
                } else if (b5 == -125) {
                    Long l10 = (Long) e(byteBuffer);
                    if (l10 != null) {
                        int iLongValue8 = (int) l10.longValue();
                        p088u3.r.f8777l.getClass();
                        p088u3.r[] rVarArrValues = p088u3.r.values();
                        int length8 = rVarArrValues.length;
                        while (i6 < length8) {
                            p088u3.r rVar = rVarArrValues[i6];
                            if (rVar.f8779k == iLongValue8) {
                                return rVar;
                            }
                            i6++;
                        }
                    }
                } else if (b5 == -124) {
                    Long l11 = (Long) e(byteBuffer);
                    if (l11 != null) {
                        int iLongValue9 = (int) l11.longValue();
                        G.f8687l.getClass();
                        G[] gArrValues = G.values();
                        int length9 = gArrValues.length;
                        while (i6 < length9) {
                            G g = gArrValues[i6];
                            if (g.f8695k == iLongValue9) {
                                return g;
                            }
                            i6++;
                        }
                    }
                } else if (b5 == -123) {
                    Long l12 = (Long) e(byteBuffer);
                    if (l12 != null) {
                        int iLongValue10 = (int) l12.longValue();
                        EnumC0358q.f8774l.getClass();
                        EnumC0358q[] enumC0358qArrValues = EnumC0358q.values();
                        int length10 = enumC0358qArrValues.length;
                        while (i6 < length10) {
                            EnumC0358q enumC0358q = enumC0358qArrValues[i6];
                            if (enumC0358q.f8776k == iLongValue10) {
                                return enumC0358q;
                            }
                            i6++;
                        }
                    }
                } else {
                    if (b5 != -122) {
                        return super.f(b5, byteBuffer);
                    }
                    Long l13 = (Long) e(byteBuffer);
                    if (l13 != null) {
                        int iLongValue11 = (int) l13.longValue();
                        T.f8727l.getClass();
                        T[] tArrValues = T.values();
                        int length11 = tArrValues.length;
                        while (i6 < length11) {
                            T t4 = tArrValues[i6];
                            if (t4.f8729k == iLongValue11) {
                                return t4;
                            }
                            i6++;
                        }
                    }
                }
                return null;
        }
    }

    @Override // h3.u
    public void k(h3.t tVar, Object obj) {
        switch (this.d) {
            case 0:
                if (obj instanceof b) {
                    tVar.write(129);
                    k(tVar, p092v3.d.h(((b) obj).f3942a));
                } else if (!(obj instanceof a)) {
                    super.k(tVar, obj);
                } else {
                    tVar.write(130);
                    k(tVar, p092v3.d.h(((a) obj).f3316a));
                }
                break;
            case 1:
                if (obj instanceof t) {
                    tVar.write(129);
                    k(tVar, Long.valueOf(((t) obj).f7644k));
                } else if (obj instanceof v) {
                    tVar.write(130);
                    k(tVar, Long.valueOf(((v) obj).f7649k));
                } else if (obj instanceof c) {
                    tVar.write(131);
                    k(tVar, Long.valueOf(((c) obj).f7601k));
                } else if (obj instanceof e) {
                    tVar.write(132);
                    e eVar = (e) obj;
                    k(tVar, p100x3.f.q(new Object[]{Boolean.valueOf(eVar.f7604a), Boolean.valueOf(eVar.f7605b), eVar.f7606c}));
                } else if (obj instanceof r) {
                    tVar.write(133);
                    r rVar = (r) obj;
                    k(tVar, p100x3.f.q(new Object[]{rVar.f7638a, rVar.f7639b, Long.valueOf(rVar.f7640c)}));
                } else if (obj instanceof s) {
                    tVar.write(134);
                    k(tVar, p092v3.d.h(((s) obj).f7641a));
                } else if (obj instanceof w) {
                    tVar.write(135);
                    k(tVar, p092v3.d.h(((w) obj).f7650a));
                } else if (obj instanceof p056n3.u) {
                    tVar.write(136);
                    p056n3.u uVar = (p056n3.u) obj;
                    k(tVar, p100x3.f.q(new Enum[]{uVar.f7645a, uVar.f7646b}));
                } else if (obj instanceof a) {
                    tVar.write(137);
                    a aVar = (a) obj;
                    k(tVar, p100x3.f.q(new String[]{aVar.f7593a, aVar.f7594b}));
                } else if (!(obj instanceof b)) {
                    super.k(tVar, obj);
                } else {
                    tVar.write(138);
                    b bVar = (b) obj;
                    k(tVar, p100x3.f.q(new Object[]{bVar.f7595a, bVar.f7596b, bVar.f7597c}));
                }
                break;
            case 2:
                if (obj instanceof q) {
                    tVar.write(129);
                    k(tVar, Long.valueOf(((q) obj).f8353k));
                } else if (obj instanceof o) {
                    tVar.write(130);
                    k(tVar, Long.valueOf(((o) obj).f8350k));
                } else if (obj instanceof j) {
                    tVar.write(131);
                    k(tVar, ((j) obj).a());
                } else if (obj instanceof p075r3.t) {
                    tVar.write(132);
                    k(tVar, p092v3.d.h(((p075r3.t) obj).f8357a));
                } else if (obj instanceof k) {
                    tVar.write(133);
                    k(tVar, p092v3.d.h(Boolean.valueOf(((k) obj).f8340a)));
                } else if (obj instanceof d) {
                    tVar.write(134);
                    k(tVar, p092v3.d.h(((d) obj).f8315a));
                } else if (obj instanceof p075r3.r) {
                    tVar.write(135);
                    k(tVar, p092v3.d.h(Long.valueOf(((p075r3.r) obj).f8354a)));
                } else if (obj instanceof p075r3.f) {
                    tVar.write(136);
                    k(tVar, ((p075r3.f) obj).a());
                } else if (obj instanceof p075r3.v) {
                    tVar.write(137);
                    k(tVar, ((p075r3.v) obj).a());
                } else if (obj instanceof p075r3.s) {
                    tVar.write(138);
                    k(tVar, ((p075r3.s) obj).a());
                } else if (obj instanceof p075r3.e) {
                    tVar.write(139);
                    k(tVar, ((p075r3.e) obj).a());
                } else if (obj instanceof g) {
                    tVar.write(140);
                    k(tVar, ((g) obj).a());
                } else if (!(obj instanceof n)) {
                    super.k(tVar, obj);
                } else {
                    tVar.write(141);
                    k(tVar, p092v3.d.h(((n) obj).f8343a));
                }
                break;
            default:
                if (obj instanceof EnumC0355n) {
                    tVar.write(129);
                    k(tVar, Long.valueOf(((EnumC0355n) obj).f8769k));
                } else if (obj instanceof EnumC0351j) {
                    tVar.write(130);
                    k(tVar, Long.valueOf(((EnumC0351j) obj).f8759k));
                } else if (obj instanceof p088u3.r) {
                    tVar.write(131);
                    k(tVar, Long.valueOf(((p088u3.r) obj).f8779k));
                } else if (obj instanceof G) {
                    tVar.write(132);
                    k(tVar, Long.valueOf(((G) obj).f8695k));
                } else if (obj instanceof EnumC0358q) {
                    tVar.write(133);
                    k(tVar, Long.valueOf(((EnumC0358q) obj).f8776k));
                } else if (!(obj instanceof T)) {
                    super.k(tVar, obj);
                } else {
                    tVar.write(134);
                    k(tVar, Long.valueOf(((T) obj).f8729k));
                }
                break;
        }
    }
}
