package p011c0;

import U.Q;
import U.S;
import U.T;
import X.G;
import java.util.HashMap;
import java.util.Random;
import p006b0.C0177l;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0177l f4434h = new C0177l(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Random f4435i = new Random();
    public l d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4440f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f4436a = new S();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f4437b = new Q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4438c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f4439e = T.f2116a;
    public long g = -1;

    public final void a(g gVar) {
        long j4 = gVar.f4431c;
        if (j4 != -1 && gVar.f4432e) {
            this.g = j4;
        }
        this.f4440f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final g b(int i4, B b5) {
        long j4;
        long j5;
        long j6;
        HashMap map = this.f4438c;
        g gVar = null;
        long j7 = Long.MAX_VALUE;
        for (g gVar2 : map.values()) {
            long j8 = gVar2.f4431c;
            B b6 = gVar2.d;
            if (j8 == -1 && i4 == gVar2.f4430b && b5 != null) {
                long j9 = b5.d;
                h hVar = gVar2.g;
                j4 = -1;
                g gVar3 = (g) hVar.f4438c.get(hVar.f4440f);
                if (gVar3 != null) {
                    j6 = gVar3.f4431c;
                    if (j6 == -1) {
                        j6 = hVar.g + 1;
                    }
                } else {
                    j6 = hVar.g + 1;
                }
                if (j9 >= j6) {
                    gVar2.f4431c = j9;
                }
            } else {
                j4 = -1;
            }
            if (b5 != null) {
                long j10 = b5.d;
                if (j10 != j4) {
                    if (b6 == null) {
                        if (!b5.b() && j10 == gVar2.f4431c) {
                            j5 = gVar2.f4431c;
                            if (j5 != j4 || j5 < j7) {
                                gVar = gVar2;
                                j7 = j5;
                            } else if (j5 == j7) {
                                String str = G.f2730a;
                                if (gVar.d != null && b6 != null) {
                                    gVar = gVar2;
                                }
                            }
                        }
                    } else if (j10 == b6.d && b5.f8059b == b6.f8059b && b5.f8060c == b6.f8060c) {
                        j5 = gVar2.f4431c;
                        if (j5 != j4) {
                        }
                        gVar = gVar2;
                        j7 = j5;
                    }
                }
            }
            if (i4 == gVar2.f4430b) {
                j5 = gVar2.f4431c;
                if (j5 != j4) {
                }
                gVar = gVar2;
                j7 = j5;
            }
        }
        if (gVar != null) {
            return gVar;
        }
        String str2 = (String) f4434h.get();
        g gVar4 = new g(this, str2, i4, b5);
        map.put(str2, gVar4);
        return gVar4;
    }

    public final synchronized String c(T t4, B b5) {
        return b(t4.g(b5.f8058a, this.f4437b).f2098c, b5).f4429a;
    }

    public final void d(a aVar) {
        B b5;
        T t4 = aVar.f4406b;
        int i4 = aVar.f4407c;
        B b6 = aVar.d;
        boolean zP = t4.p();
        HashMap map = this.f4438c;
        if (zP) {
            String str = this.f4440f;
            if (str != null) {
                g gVar = (g) map.get(str);
                gVar.getClass();
                a(gVar);
                return;
            }
            return;
        }
        g gVar2 = (g) map.get(this.f4440f);
        this.f4440f = b(i4, b6).f4429a;
        e(aVar);
        if (b6 != null) {
            long j4 = b6.d;
            if (b6.b()) {
                if (gVar2 != null && gVar2.f4431c == j4 && (b5 = gVar2.d) != null && b5.f8059b == b6.f8059b && b5.f8060c == b6.f8060c) {
                    return;
                }
                b(i4, new B(j4, b6.f8058a));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x001c, B:13:0x0028, B:16:0x002f, B:22:0x003a, B:24:0x0046, B:26:0x004c, B:32:0x0057, B:34:0x0063, B:35:0x0067, B:37:0x006c, B:39:0x0072, B:41:0x0089, B:42:0x00b6, B:44:0x00ba, B:45:0x00c1, B:47:0x00cb, B:49:0x00cf, B:51:0x00dc, B:54:0x00e3), top: B:59:0x0001 }] */
    public final synchronized void e(a aVar) {
        long j4;
        this.d.getClass();
        if (aVar.f4406b.p()) {
            return;
        }
        B b5 = aVar.d;
        if (b5 != null) {
            long j5 = b5.d;
            if (j5 != -1) {
                g gVar = (g) this.f4438c.get(this.f4440f);
                if (gVar != null) {
                    j4 = gVar.f4431c;
                    if (j4 == -1) {
                        j4 = this.g + 1;
                    }
                } else {
                    j4 = this.g + 1;
                }
                if (j5 < j4) {
                    return;
                }
            }
            g gVar2 = (g) this.f4438c.get(this.f4440f);
            if (gVar2 != null && gVar2.f4431c == -1 && gVar2.f4430b != aVar.f4407c) {
                return;
            }
        }
        g gVarB = b(aVar.f4407c, aVar.d);
        if (this.f4440f == null) {
            this.f4440f = gVarB.f4429a;
        }
        B b6 = aVar.d;
        if (b6 != null && b6.b()) {
            B b7 = aVar.d;
            g gVarB2 = b(aVar.f4407c, new B(b7.f8058a, b7.d, b7.f8059b));
            if (!gVarB2.f4432e) {
                gVarB2.f4432e = true;
                aVar.f4406b.g(aVar.d.f8058a, this.f4437b);
                this.f4437b.d(aVar.d.f8059b);
                Math.max(0L, G.Z(0L) + G.Z(this.f4437b.f2099e));
                this.d.getClass();
            }
        }
        if (!gVarB.f4432e) {
            gVarB.f4432e = true;
            this.d.getClass();
        }
        if (gVarB.f4429a.equals(this.f4440f) && !gVarB.f4433f) {
            gVarB.f4433f = true;
            l lVar = this.d;
            String str = gVarB.f4429a;
            lVar.getClass();
            B b8 = aVar.d;
            if (b8 == null || !b8.b()) {
                lVar.b();
                lVar.f4453j = str;
                lVar.f4454k = j.f().setPlayerName("AndroidXMedia3").setPlayerVersion("1.9.2");
                lVar.c(aVar.f4406b, aVar.d);
            }
        }
    }
}
