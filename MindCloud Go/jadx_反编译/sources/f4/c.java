package f4;

import K3.h;
import K3.i;
import android.media.AudioManager;
import g4.g;
import h3.m;
import h3.o;
import java.io.FileNotFoundException;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import p017d2.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c extends h implements Function2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5362s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i4, Object obj, Class cls, String str, String str2, int i5, int i6, int i7) {
        super(i4, obj, cls, str, str2, i5, i6);
        this.f5362s = i7;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        g gVar;
        g gVar2;
        g gVar3;
        g gVar4;
        g gVar5;
        g gVar6;
        g gVar7;
        int i4 = this.f5362s;
        p097w3.h hVar = p097w3.h.f9088a;
        Object obj3 = this.f886l;
        switch (i4) {
            case 0:
                m mVar = (m) obj;
                o oVar = (o) obj2;
                i.e(mVar, "p0");
                i.e(oVar, "p1");
                d dVar = (d) obj3;
                ConcurrentHashMap concurrentHashMap = dVar.f5366o;
                Object objA = mVar.a("playerId");
                String str = mVar.f5976a;
                String str2 = (String) objA;
                if (str2 != null) {
                    if (!i.a(str, "create")) {
                        g4.m mVar2 = (g4.m) concurrentHashMap.get(str2);
                        if (mVar2 == null) {
                            throw new IllegalStateException("Player has not yet been created or has already been disposed.");
                        }
                        j jVar = mVar2.f5759b;
                        if (str != null) {
                            try {
                                switch (str.hashCode()) {
                                    case -1757019252:
                                        if (str.equals("getCurrentPosition")) {
                                            oVar.c((!mVar2.f5768m || (gVar = mVar2.f5761e) == null) ? null : gVar.X());
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case -1722943962:
                                        if (str.equals("setPlayerMode")) {
                                            String str3 = (String) mVar.a("playerMode");
                                            e eVarValueOf = str3 == null ? null : e.valueOf(p000a.a.f0((String) p100x3.g.x(T3.o.g0(str3, new char[]{'.'}))));
                                            if (eVarValueOf == null) {
                                                throw new IllegalStateException("playerMode is required");
                                            }
                                            mVar2.g(eVarValueOf);
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case -1660487654:
                                        if (str.equals("setBalance")) {
                                            Double d = (Double) mVar.a("balance");
                                            if (d == null) {
                                                throw new IllegalStateException("balance is required");
                                            }
                                            float fDoubleValue = (float) d.doubleValue();
                                            if (mVar2.f5763h != fDoubleValue) {
                                                mVar2.f5763h = fDoubleValue;
                                                if (!mVar2.f5767l && (gVar2 = mVar2.f5761e) != null) {
                                                    g4.m.j(gVar2, mVar2.g, fDoubleValue);
                                                }
                                            }
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case -1630329231:
                                        if (str.equals("emitLog")) {
                                            String str4 = (String) mVar.a("message");
                                            if (str4 == null) {
                                                throw new IllegalStateException("message is required");
                                            }
                                            mVar2.c(str4);
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case -934426579:
                                        if (str.equals("resume")) {
                                            if (!mVar2.n && !mVar2.f5767l) {
                                                mVar2.n = true;
                                                if (mVar2.f5761e == null) {
                                                    g gVarB = mVar2.b();
                                                    mVar2.f5761e = gVarB;
                                                    h4.c cVar = mVar2.f5762f;
                                                    if (cVar != null) {
                                                        gVarB.C(cVar);
                                                        mVar2.a(gVarB);
                                                    }
                                                } else if (mVar2.f5768m) {
                                                    mVar2.f();
                                                }
                                            }
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case -402284771:
                                        if (str.equals("setPlaybackRate")) {
                                            Double d5 = (Double) mVar.a("playbackRate");
                                            if (d5 == null) {
                                                throw new IllegalStateException("playbackRate is required");
                                            }
                                            float fDoubleValue2 = (float) d5.doubleValue();
                                            if (mVar2.f5764i != fDoubleValue2) {
                                                mVar2.f5764i = fDoubleValue2;
                                                if (mVar2.n && (gVar3 = mVar2.f5761e) != null) {
                                                    gVar3.O(fDoubleValue2);
                                                }
                                            }
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case -159032046:
                                        if (str.equals("setSourceUrl")) {
                                            String str5 = (String) mVar.a("url");
                                            if (str5 == null) {
                                                throw new IllegalStateException("url is required");
                                            }
                                            Boolean bool = (Boolean) mVar.a("isLocal");
                                            try {
                                                mVar2.i(new h4.d(str5, bool != null ? bool.booleanValue() : false));
                                                oVar.c(1);
                                                return hVar;
                                            } catch (FileNotFoundException e5) {
                                                oVar.b("AndroidAudioError", "Failed to set source. For troubleshooting, see: https://github.com/bluefireteam/audioplayers/blob/main/troubleshooting.md", e5);
                                                return hVar;
                                            }
                                        }
                                        break;
                                        break;
                                    case 3526264:
                                        if (str.equals("seek")) {
                                            Integer num = (Integer) mVar.a("position");
                                            if (num == null) {
                                                throw new IllegalStateException("position is required");
                                            }
                                            int iIntValue = num.intValue();
                                            if (mVar2.f5768m && ((gVar4 = mVar2.f5761e) == null || !gVar4.N())) {
                                                g gVar8 = mVar2.f5761e;
                                                if (gVar8 != null) {
                                                    gVar8.Q(iIntValue);
                                                }
                                                iIntValue = -1;
                                            }
                                            mVar2.f5769o = iIntValue;
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 3540994:
                                        if (str.equals("stop")) {
                                            mVar2.k();
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 85887754:
                                        if (str.equals("getDuration")) {
                                            oVar.c((!mVar2.f5768m || (gVar5 = mVar2.f5761e) == null) ? null : gVar5.getDuration());
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 106440182:
                                        if (str.equals("pause")) {
                                            mVar2.d();
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 670514716:
                                        if (str.equals("setVolume")) {
                                            Double d6 = (Double) mVar.a("volume");
                                            if (d6 == null) {
                                                throw new IllegalStateException("volume is required");
                                            }
                                            float fDoubleValue3 = (float) d6.doubleValue();
                                            if (mVar2.g != fDoubleValue3) {
                                                mVar2.g = fDoubleValue3;
                                                if (!mVar2.f5767l && (gVar6 = mVar2.f5761e) != null) {
                                                    g4.m.j(gVar6, fDoubleValue3, mVar2.f5763h);
                                                }
                                            }
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 910310901:
                                        if (str.equals("emitError")) {
                                            String str6 = (String) mVar.a("code");
                                            if (str6 == null) {
                                                throw new IllegalStateException("code is required");
                                            }
                                            String str7 = (String) mVar.a("message");
                                            if (str7 == null) {
                                                throw new IllegalStateException("message is required");
                                            }
                                            mVar2.f5758a.getClass();
                                            h3.g gVar9 = (h3.g) jVar.f4966m;
                                            if (gVar9 != null) {
                                                gVar9.b(str6, str7, null);
                                            }
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 1090594823:
                                        if (str.equals("release")) {
                                            mVar2.e();
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 1671767583:
                                        if (str.equals("dispose")) {
                                            mVar2.e();
                                            h3.g gVar10 = (h3.g) jVar.f4966m;
                                            if (gVar10 != null) {
                                                gVar10.a();
                                                jVar.f4966m = null;
                                            }
                                            ((C1.i) jVar.f4965l).b0(null);
                                            concurrentHashMap.remove(str2);
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 1771699022:
                                        if (str.equals("setSourceBytes")) {
                                            byte[] bArr = (byte[]) mVar.a("bytes");
                                            if (bArr == null) {
                                                throw new IllegalStateException("bytes are required");
                                            }
                                            mVar2.i(new h4.b(bArr));
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 1902436987:
                                        if (str.equals("setAudioContext")) {
                                            mVar2.l(p000a.a.a(mVar));
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    case 2096116872:
                                        if (str.equals("setReleaseMode")) {
                                            String str8 = (String) mVar.a("releaseMode");
                                            f fVarValueOf = str8 == null ? null : f.valueOf(p000a.a.f0((String) p100x3.g.x(T3.o.g0(str8, new char[]{'.'}))));
                                            if (fVarValueOf == null) {
                                                throw new IllegalStateException("releaseMode is required");
                                            }
                                            if (mVar2.f5765j != fVarValueOf) {
                                                mVar2.f5765j = fVarValueOf;
                                                if (!mVar2.f5767l && (gVar7 = mVar2.f5761e) != null) {
                                                    gVar7.h(fVarValueOf == f.f5371l);
                                                }
                                            }
                                            oVar.c(1);
                                            return hVar;
                                        }
                                        break;
                                        break;
                                    default:
                                        break;
                                }
                            } catch (Exception e6) {
                                oVar.b("AndroidAudioError", e6.getMessage(), e6);
                                return hVar;
                            }
                        }
                        oVar.a();
                        return hVar;
                    }
                    h3.f fVar = dVar.f5365m;
                    if (fVar == null) {
                        i.g("binaryMessenger");
                        throw null;
                    }
                    j jVar2 = new j(new C1.i(fVar, "xyz.luan/audioplayers/events/".concat(str2)));
                    a aVarB = a.b(dVar.f5367p);
                    j jVar3 = dVar.n;
                    if (jVar3 == null) {
                        i.g("soundPoolManager");
                        throw null;
                    }
                    concurrentHashMap.put(str2, new g4.m(dVar, jVar2, aVarB, jVar3));
                    oVar.c(1);
                }
                return hVar;
            default:
                m mVar3 = (m) obj;
                o oVar2 = (o) obj2;
                i.e(mVar3, "p0");
                i.e(oVar2, "p1");
                d dVar2 = (d) obj3;
                ConcurrentHashMap concurrentHashMap2 = dVar2.f5366o;
                String str9 = mVar3.f5976a;
                if (str9 != null) {
                    switch (str9) {
                        case "emitLog":
                            String str10 = (String) mVar3.a("message");
                            if (str10 == null) {
                                throw new IllegalStateException("message is required");
                            }
                            dVar2.b(str10);
                            break;
                        case "init":
                            Collection<g4.m> collectionValues = concurrentHashMap2.values();
                            i.d(collectionValues, "<get-values>(...)");
                            for (g4.m mVar4 : collectionValues) {
                                mVar4.e();
                                j jVar4 = mVar4.f5759b;
                                h3.g gVar11 = (h3.g) jVar4.f4966m;
                                if (gVar11 != null) {
                                    gVar11.a();
                                    jVar4.f4966m = null;
                                }
                                ((C1.i) jVar4.f4965l).b0(null);
                            }
                            concurrentHashMap2.clear();
                            break;
                        case "emitError":
                            String str11 = (String) mVar3.a("code");
                            if (str11 == null) {
                                throw new IllegalStateException("code is required");
                            }
                            String str12 = (String) mVar3.a("message");
                            if (str12 == null) {
                                throw new IllegalStateException("message is required");
                            }
                            j jVar5 = dVar2.f5363k;
                            if (jVar5 == null) {
                                i.g("globalEvents");
                                throw null;
                            }
                            h3.g gVar12 = (h3.g) jVar5.f4966m;
                            if (gVar12 != null) {
                                gVar12.b(str11, str12, null);
                            }
                            break;
                        case "setAudioContext":
                            AudioManager audioManagerA = dVar2.a();
                            audioManagerA.setMode(dVar2.f5367p.f5359f);
                            audioManagerA.setSpeakerphoneOn(dVar2.f5367p.f5355a);
                            dVar2.f5367p = p000a.a.a(mVar3);
                            break;
                        default:
                            oVar2.a();
                            break;
                    }
                    oVar2.c(1);
                } else {
                    oVar2.a();
                }
                return hVar;
        }
    }
}
