package p098x0;

import T0.b;
import X.AbstractC0126a;
import X.B;
import X.G;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import io.sentry.TransactionOptions;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f9196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f9197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9198c;
    public boolean d;
    public long g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9203j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9206m;
    public boolean n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9199e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9200f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9201h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9202i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9204k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B f9205l = B.f2723a;

    public t(Context context, k kVar, long j4) {
        this.f9196a = kVar;
        this.f9198c = j4;
        this.f9197b = new y(context);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01be  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:109:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:110:0x0202  */
    /* JADX WARN: Code duplicated, block: B:114:0x0216  */
    /* JADX WARN: Code duplicated, block: B:121:0x022f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0232  */
    /* JADX WARN: Code duplicated, block: B:125:0x024a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0254  */
    /* JADX WARN: Code duplicated, block: B:129:0x025c  */
    /* JADX WARN: Code duplicated, block: B:130:0x025f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0263  */
    /* JADX WARN: Code duplicated, block: B:134:0x0267  */
    /* JADX WARN: Code duplicated, block: B:135:0x026e  */
    /* JADX WARN: Code duplicated, block: B:139:0x027e  */
    /* JADX WARN: Code duplicated, block: B:146:0x029d  */
    /* JADX WARN: Code duplicated, block: B:149:0x02aa A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:151:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x02bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x02be  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:86:0x017a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x017b  */
    /* JADX WARN: Code duplicated, block: B:94:0x019d  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int a(long j4, long j5, long j6, long j7, boolean z4, boolean z5, b bVar) {
        long j8;
        long j9;
        long j10;
        int i4;
        int i5;
        boolean z6;
        y yVar;
        long j11;
        int i6;
        long j12;
        v vVar;
        long j13;
        boolean z7;
        long j14;
        int i7;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long jAbs;
        long j21;
        long j22;
        long j23;
        long j24;
        float f3;
        float f5;
        long j25;
        C0390e c0390e;
        long j26;
        C0389d c0389d;
        long j27;
        bVar.f1838a = -9223372036854775807L;
        bVar.f1839b = -9223372036854775807L;
        if (this.d && this.f9200f == -9223372036854775807L) {
            this.f9200f = j5;
        }
        if (this.f9201h != j4) {
            y yVar2 = this.f9197b;
            j8 = -9223372036854775807L;
            long j28 = yVar2.n;
            if (j28 != -1) {
                yVar2.f9227q = j28;
                yVar2.f9228r = yVar2.f9225o;
                yVar2.f9229s = yVar2.f9226p;
                yVar2.f9222k = yVar2.f9223l;
            }
            yVar2.f9224m++;
            C0390e c0390e2 = yVar2.f9214a;
            j9 = 1000;
            long j29 = j4 * 1000;
            c0390e2.f9111a.b(j29);
            if (c0390e2.f9111a.a()) {
                c0390e2.f9113c = false;
                j10 = 0;
            } else {
                j10 = 0;
                if (c0390e2.d != -9223372036854775807L) {
                    if (c0390e2.f9113c) {
                        C0389d c0389d2 = c0390e2.f9112b;
                        long j30 = c0389d2.d;
                        if (j30 == 0 ? false : c0389d2.g[(int) ((j30 - 1) % 15)]) {
                            c0390e2.f9112b.c();
                            c0390e2.f9112b.b(c0390e2.d);
                        }
                    } else {
                        c0390e2.f9112b.c();
                        c0390e2.f9112b.b(c0390e2.d);
                    }
                    c0390e2.f9113c = true;
                    c0390e2.f9112b.b(j29);
                }
            }
            if (c0390e2.f9113c && c0390e2.f9112b.a()) {
                C0389d c0389d3 = c0390e2.f9111a;
                c0390e2.f9111a = c0390e2.f9112b;
                c0390e2.f9112b = c0389d3;
                c0390e2.f9113c = false;
            }
            c0390e2.d = j29;
            c0390e2.f9114e = c0390e2.f9111a.a() ? 0 : c0390e2.f9114e + 1;
            yVar2.c();
            this.f9201h = j4;
        } else {
            j8 = -9223372036854775807L;
            j9 = 1000;
            j10 = 0;
        }
        long jM = (long) ((j4 - j5) / ((double) this.f9204k));
        if (this.d) {
            this.f9205l.getClass();
            jM -= G.M(SystemClock.elapsedRealtime()) - j6;
        }
        bVar.f1838a = jM;
        if (!z4 || z5) {
            if (this.f9206m) {
                int i8 = 2;
                if (this.f9202i == j8 || this.f9203j) {
                    int i9 = this.f9199e;
                    if (i9 != 0) {
                        if (i9 == 1) {
                            i4 = 3;
                            i5 = 5;
                        } else if (i9 == 2) {
                            i4 = 3;
                            i5 = 5;
                            if (j5 >= j7) {
                            }
                        } else {
                            if (i9 != 3) {
                                throw new IllegalStateException();
                            }
                            this.f9205l.getClass();
                            i4 = 3;
                            i5 = 5;
                            long jM2 = G.M(SystemClock.elapsedRealtime()) - this.g;
                            if (this.d) {
                                long j31 = this.f9200f;
                                if (j31 == j8 || j31 == j5 || jM >= -30000 || jM2 <= 100000) {
                                }
                            }
                        }
                        z6 = true;
                    } else {
                        i4 = 3;
                        i5 = 5;
                        z6 = this.d;
                    }
                    if (z6) {
                        return 0;
                    }
                    if (this.d && j5 != this.f9200f) {
                        this.f9205l.getClass();
                        long jNanoTime = System.nanoTime();
                        yVar = this.f9197b;
                        j11 = (bVar.f1838a * j9) + jNanoTime;
                        if (yVar.f9227q != -1) {
                            if (yVar.f9214a.f9111a.a()) {
                                c0390e = yVar.f9214a;
                                if (c0390e.f9111a.a()) {
                                    c0389d = c0390e.f9111a;
                                    j12 = -30000;
                                    j27 = c0389d.f9108e;
                                    i6 = 1;
                                    if (j27 == j10) {
                                        j26 = j10;
                                    } else {
                                        j26 = c0389d.f9109f / j27;
                                    }
                                } else {
                                    i6 = 1;
                                    j12 = -30000;
                                    j26 = j8;
                                }
                                f3 = (yVar.f9224m - yVar.f9227q) * j26;
                                f5 = yVar.f9220i;
                            } else {
                                i6 = 1;
                                j12 = -30000;
                                f3 = (j4 - yVar.f9229s) * j9;
                                f5 = yVar.f9220i;
                            }
                            j25 = yVar.f9228r + ((long) (f3 / f5));
                            if (Math.abs(j11 - j25) <= 20000000) {
                                j11 = j25;
                            } else {
                                yVar.b();
                            }
                        } else {
                            i6 = 1;
                            j12 = -30000;
                            i8 = 2;
                        }
                        yVar.n = yVar.f9224m;
                        yVar.f9225o = j11;
                        yVar.f9226p = j4;
                        vVar = yVar.f9216c;
                        if (vVar != null) {
                            j15 = vVar.f9212c;
                            j16 = yVar.f9216c.d;
                            if (j15 != j8 && j16 != j8) {
                                j17 = (((j11 - j15) / j16) * j16) + j15;
                                if (j11 <= j17) {
                                    j18 = j17 - j16;
                                } else {
                                    j17 += j16;
                                    j18 = j17;
                                }
                                j19 = j17 - j11;
                                j20 = j11 - j18;
                                jAbs = Math.abs(j19 - j20);
                                if (jAbs < j16 / 2) {
                                    j22 = j16;
                                    j23 = j22 / 4;
                                    if (jAbs < j23) {
                                        j21 = j18;
                                        j24 = yVar.f9222k;
                                        if (j24 != j10) {
                                            yVar.f9223l = j24;
                                        } else {
                                            if (j19 < j20) {
                                                j23 = -j23;
                                            }
                                            yVar.f9223l = j23;
                                        }
                                    } else {
                                        j21 = j18;
                                        yVar.f9223l = j10;
                                    }
                                } else {
                                    j21 = j18;
                                    j22 = j16;
                                    yVar.f9223l = yVar.f9222k;
                                }
                                if (j19 + yVar.f9223l >= j20) {
                                    j17 = j21;
                                }
                                j11 = j17 - ((j22 * 80) / 100);
                            }
                        }
                        bVar.f1839b = j11;
                        j13 = (j11 - jNanoTime) / j9;
                        bVar.f1838a = j13;
                        if (this.f9202i != j8 || this.f9203j) {
                            z7 = 0;
                        } else {
                            z7 = i6;
                        }
                        if (this.f9196a.O0(j13, j5, z5, z7)) {
                            return 4;
                        }
                        j14 = bVar.f1838a;
                        if (j14 < j12 || z5) {
                            i7 = 0;
                        } else {
                            i7 = i6;
                        }
                        if (i7 != 0) {
                            if (z7 != 0) {
                                return i4;
                            }
                            return i8;
                        }
                        if (j14 > 50000) {
                            return i6;
                        }
                    }
                    return i5;
                }
                i4 = 3;
                i5 = 5;
                z6 = false;
                if (z6) {
                    return 0;
                }
                if (this.d) {
                    this.f9205l.getClass();
                    long jNanoTime2 = System.nanoTime();
                    yVar = this.f9197b;
                    j11 = (bVar.f1838a * j9) + jNanoTime2;
                    if (yVar.f9227q != -1) {
                        if (yVar.f9214a.f9111a.a()) {
                            c0390e = yVar.f9214a;
                            if (c0390e.f9111a.a()) {
                                c0389d = c0390e.f9111a;
                                j12 = -30000;
                                j27 = c0389d.f9108e;
                                i6 = 1;
                                if (j27 == j10) {
                                    j26 = j10;
                                } else {
                                    j26 = c0389d.f9109f / j27;
                                }
                            } else {
                                i6 = 1;
                                j12 = -30000;
                                j26 = j8;
                            }
                            f3 = (yVar.f9224m - yVar.f9227q) * j26;
                            f5 = yVar.f9220i;
                        } else {
                            i6 = 1;
                            j12 = -30000;
                            f3 = (j4 - yVar.f9229s) * j9;
                            f5 = yVar.f9220i;
                        }
                        j25 = yVar.f9228r + ((long) (f3 / f5));
                        if (Math.abs(j11 - j25) <= 20000000) {
                            j11 = j25;
                        } else {
                            yVar.b();
                        }
                    } else {
                        i6 = 1;
                        j12 = -30000;
                        i8 = 2;
                    }
                    yVar.n = yVar.f9224m;
                    yVar.f9225o = j11;
                    yVar.f9226p = j4;
                    vVar = yVar.f9216c;
                    if (vVar != null) {
                        j15 = vVar.f9212c;
                        j16 = yVar.f9216c.d;
                        if (j15 != j8) {
                            j17 = (((j11 - j15) / j16) * j16) + j15;
                            if (j11 <= j17) {
                                j18 = j17 - j16;
                            } else {
                                j17 += j16;
                                j18 = j17;
                            }
                            j19 = j17 - j11;
                            j20 = j11 - j18;
                            jAbs = Math.abs(j19 - j20);
                            if (jAbs < j16 / 2) {
                                j22 = j16;
                                j23 = j22 / 4;
                                if (jAbs < j23) {
                                    j21 = j18;
                                    j24 = yVar.f9222k;
                                    if (j24 != j10) {
                                        yVar.f9223l = j24;
                                    } else {
                                        if (j19 < j20) {
                                            j23 = -j23;
                                        }
                                        yVar.f9223l = j23;
                                    }
                                } else {
                                    j21 = j18;
                                    yVar.f9223l = j10;
                                }
                            } else {
                                j21 = j18;
                                j22 = j16;
                                yVar.f9223l = yVar.f9222k;
                            }
                            if (j19 + yVar.f9223l >= j20) {
                                j17 = j21;
                            }
                            j11 = j17 - ((j22 * 80) / 100);
                        }
                    }
                    bVar.f1839b = j11;
                    j13 = (j11 - jNanoTime2) / j9;
                    bVar.f1838a = j13;
                    if (this.f9202i != j8) {
                        z7 = 0;
                    } else {
                        z7 = 0;
                    }
                    if (this.f9196a.O0(j13, j5, z5, z7)) {
                        return 4;
                    }
                    j14 = bVar.f1838a;
                    if (j14 < j12) {
                        i7 = 0;
                    } else {
                        i7 = 0;
                    }
                    if (i7 != 0) {
                        if (z7 != 0) {
                            return i4;
                        }
                        return i8;
                    }
                    if (j14 > 50000) {
                        return i6;
                    }
                }
                return i5;
            }
            if (this.f9196a.O0(jM, j5, z5, true)) {
                return 4;
            }
            if (!this.d || bVar.f1838a >= TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION) {
                this.n = true;
                return 5;
            }
        }
        return 3;
    }

    public final boolean b(boolean z4) {
        if (z4 && (this.f9199e == 3 || (!this.f9206m && this.n))) {
            this.f9202i = -9223372036854775807L;
            return true;
        }
        if (this.f9202i == -9223372036854775807L) {
            return false;
        }
        this.f9205l.getClass();
        if (SystemClock.elapsedRealtime() < this.f9202i) {
            return true;
        }
        this.f9202i = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z4) {
        long jElapsedRealtime;
        this.f9203j = z4;
        long j4 = this.f9198c;
        if (j4 > 0) {
            this.f9205l.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j4;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.f9202i = jElapsedRealtime;
    }

    public final void d() {
        this.d = true;
        this.f9205l.getClass();
        this.g = G.M(SystemClock.elapsedRealtime());
        y yVar = this.f9197b;
        yVar.d = true;
        yVar.b();
        DisplayManager displayManager = (DisplayManager) yVar.f9215b.getSystemService("display");
        v xVar = null;
        if (displayManager != null) {
            try {
                Choreographer choreographer = Choreographer.getInstance();
                xVar = Build.VERSION.SDK_INT >= 33 ? new x(choreographer, displayManager) : new w(choreographer, displayManager);
            } catch (RuntimeException e5) {
                AbstractC0126a.t("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e5);
            }
        }
        yVar.f9216c = xVar;
        if (xVar != null) {
            xVar.a();
        }
        yVar.d(false);
    }

    public final void e(int i4) {
        if (i4 == 0) {
            this.f9199e = 1;
        } else if (i4 == 1) {
            this.f9199e = 0;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException();
            }
            this.f9199e = Math.min(this.f9199e, 2);
        }
        this.f9197b.b();
    }

    public final void f(float f3) {
        y yVar = this.f9197b;
        yVar.f9218f = f3;
        C0390e c0390e = yVar.f9214a;
        c0390e.f9111a.c();
        c0390e.f9112b.c();
        c0390e.f9113c = false;
        c0390e.d = -9223372036854775807L;
        c0390e.f9114e = 0;
        yVar.c();
    }

    public final void g(Surface surface) {
        this.f9206m = surface != null;
        this.n = false;
        y yVar = this.f9197b;
        if (yVar.f9217e != surface) {
            yVar.a();
            yVar.f9217e = surface;
            yVar.d(true);
        }
        this.f9199e = Math.min(this.f9199e, 1);
    }

    public final void h(float f3) {
        a.i(f3 > 0.0f);
        if (f3 == this.f9204k) {
            return;
        }
        this.f9204k = f3;
        y yVar = this.f9197b;
        yVar.f9220i = f3;
        yVar.d(false);
    }
}
