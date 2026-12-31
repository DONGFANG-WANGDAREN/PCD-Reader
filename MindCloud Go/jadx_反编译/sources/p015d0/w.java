package p015d0;

import C1.i;
import X.AbstractC0126a;
import X.B;
import X.G;
import X.n;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import io.sentry.TransactionOptions;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ScheduledExecutorService;
import p004a3.b;
import p011c0.d;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f4886r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static ScheduledExecutorService f4887s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f4888t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioTrack f4889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0203m f4890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f4891c;
    public B2.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f4892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4893f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f4894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f4895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4899m;
    public ByteBuffer n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4902q;

    public w(AudioTrack audioTrack, C0203m c0203m, b bVar, B b5) {
        this.f4889a = audioTrack;
        this.f4890b = c0203m;
        this.f4891c = bVar;
        n nVar = new n(Thread.currentThread());
        this.f4895i = nVar;
        nVar.f2782i = false;
        boolean zH = G.H(c0203m.f4854a);
        this.f4893f = zH;
        if (zH) {
            this.g = G.s(c0203m.f4854a) * Integer.bitCount(c0203m.f4856c);
        } else {
            this.g = -1;
        }
        this.f4892e = new y(new b(4, this), b5, audioTrack, c0203m.f4854a, this.g, c0203m.f4858f);
        if (bVar != null) {
            this.d = new B2.b(audioTrack, bVar);
        }
        this.f4894h = c() ? new i(this) : null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:101:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:109:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:111:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:116:0x0307  */
    /* JADX WARN: Code duplicated, block: B:122:0x0311  */
    /* JADX WARN: Code duplicated, block: B:125:0x031f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0354  */
    /* JADX WARN: Code duplicated, block: B:133:0x0357  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:51:0x012b  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0143  */
    /* JADX WARN: Code duplicated, block: B:57:0x0171  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x0202  */
    /* JADX WARN: Code duplicated, block: B:63:0x0209  */
    /* JADX WARN: Code duplicated, block: B:64:0x020e  */
    /* JADX WARN: Code duplicated, block: B:68:0x021a  */
    /* JADX WARN: Code duplicated, block: B:70:0x021d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0220  */
    /* JADX WARN: Code duplicated, block: B:74:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0227  */
    /* JADX WARN: Code duplicated, block: B:78:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x022f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0235  */
    /* JADX WARN: Code duplicated, block: B:82:0x0238  */
    /* JADX WARN: Code duplicated, block: B:83:0x023d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0241  */
    /* JADX WARN: Code duplicated, block: B:88:0x024a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0273  */
    /* JADX WARN: Code duplicated, block: B:91:0x0278  */
    /* JADX WARN: Code duplicated, block: B:93:0x0282  */
    /* JADX WARN: Code duplicated, block: B:94:0x0287  */
    /* JADX WARN: Code duplicated, block: B:95:0x0292  */
    /* JADX WARN: Code duplicated, block: B:96:0x0297  */
    /* JADX WARN: Code duplicated, block: B:98:0x029c  */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0171, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x01bf, please report this as an issue */
    public final long a() {
        B b5;
        long j4;
        boolean z4;
        long jNanoTime;
        boolean z5;
        y yVar;
        long jB;
        long jK;
        int playState;
        long j5;
        long j6;
        long jZ;
        long j7;
        int i4;
        long j8;
        long j9;
        boolean z6;
        float f3;
        long jB2;
        s sVar;
        s sVar2;
        int i5;
        AudioTimestamp audioTimestamp;
        boolean timestamp;
        boolean z7;
        AudioTimestamp audioTimestamp2;
        int i6;
        int i7;
        AudioTimestamp audioTimestamp3;
        long j10;
        AudioTimestamp audioTimestamp4;
        long j11;
        long j12;
        b bVar;
        long j13;
        long jZ2;
        long j14;
        long j15;
        Method method;
        Method method2;
        y yVar2 = this.f4892e;
        B b6 = yVar2.f4914b;
        t tVar = yVar2.f4918h;
        AudioTrack audioTrack = yVar2.d;
        if (audioTrack.getPlayState() == 3) {
            long[] jArr = yVar2.f4915c;
            b6.getClass();
            long jNanoTime2 = System.nanoTime() / 1000;
            j4 = 1000;
            if (jNanoTime2 - yVar2.f4922l >= TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION) {
                long jS = G.S(yVar2.a(), yVar2.f4916e);
                if (jS == 0) {
                    yVar2 = yVar2;
                    b5 = b6;
                    tVar = tVar;
                    audioTrack = audioTrack;
                } else {
                    jArr[yVar2.f4928s] = G.C(jS, yVar2.f4919i) - jNanoTime2;
                    yVar2.f4928s = (yVar2.f4928s + 1) % 10;
                    int i8 = yVar2.f4929t;
                    if (i8 < 10) {
                        yVar2.f4929t = i8 + 1;
                    }
                    yVar2.f4922l = jNanoTime2;
                    yVar2.f4921k = 0L;
                    int i9 = 0;
                    while (true) {
                        int i10 = yVar2.f4929t;
                        if (i9 >= i10) {
                            break;
                        }
                        yVar2.f4921k = (jArr[i9] / ((long) i10)) + yVar2.f4921k;
                        i9++;
                    }
                    j8 = yVar2.n;
                    if (yVar2.g || (method = yVar2.f4923m) == null) {
                        j9 = 500000;
                    } else {
                        j9 = 500000;
                        if (jNanoTime2 - yVar2.f4924o >= 500000) {
                            try {
                                Integer num = (Integer) method.invoke(audioTrack, null);
                                String str = G.f2730a;
                                try {
                                    long jIntValue = (((long) num.intValue()) * 1000) - yVar2.f4917f;
                                    yVar2.n = jIntValue;
                                    long jMax = Math.max(jIntValue, 0L);
                                    yVar2.n = jMax;
                                    if (jMax > 10000000) {
                                        AbstractC0126a.s("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + jMax);
                                        yVar2.n = 0L;
                                    }
                                } catch (Exception unused) {
                                    method2 = null;
                                    yVar2.f4923m = method2;
                                }
                            } catch (Exception unused2) {
                                method2 = null;
                            }
                            yVar2.f4924o = jNanoTime2;
                        }
                    }
                    if (j8 != yVar2.n) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    f3 = yVar2.f4919i;
                    jB2 = yVar2.b(jNanoTime2);
                    sVar = tVar.f4877a;
                    sVar2 = tVar.f4877a;
                    i5 = tVar.f4878b;
                    if (!z6 || jNanoTime2 - tVar.g >= tVar.f4881f) {
                        tVar.g = jNanoTime2;
                        AudioTrack audioTrack2 = sVar.f4872a;
                        audioTimestamp = sVar.f4873b;
                        timestamp = audioTrack2.getTimestamp(audioTimestamp);
                        if (timestamp) {
                            j14 = audioTimestamp.framePosition;
                            j15 = sVar.d;
                            if (j15 > j14) {
                                b5 = b6;
                                if (sVar.f4876f) {
                                    sVar.g += j15;
                                    sVar.f4876f = false;
                                } else {
                                    sVar.f4874c++;
                                }
                            } else {
                                b5 = b6;
                            }
                            sVar.d = j14;
                            sVar.f4875e = j14 + sVar.g + (sVar.f4874c << 32);
                        } else {
                            b5 = b6;
                        }
                        if (timestamp) {
                            bVar = tVar.f4879c;
                            j13 = audioTimestamp.nanoTime / 1000;
                            z7 = timestamp;
                            audioTimestamp2 = audioTimestamp;
                            jZ2 = G.z(jNanoTime2 - (sVar2.f4873b.nanoTime / 1000), f3) + G.S(sVar2.f4875e, i5);
                            if (Math.abs(j13 - jNanoTime2) > 5000000) {
                                long j16 = sVar.f4875e;
                                bVar.getClass();
                                AbstractC0126a.s("AudioTrackAudioOutput", "Spurious audio timestamp (system clock mismatch): " + j16 + ", " + j13 + ", " + jNanoTime2 + ", " + jB2 + ", " + ((w) bVar.f3376l).b());
                                tVar.a(4);
                            } else {
                                tVar = tVar;
                                if (Math.abs(jZ2 - jB2) > 5000000) {
                                    long j17 = sVar.f4875e;
                                    bVar.getClass();
                                    audioTrack = audioTrack;
                                    AbstractC0126a.s("AudioTrackAudioOutput", "Spurious audio timestamp (frame position mismatch): " + j17 + ", " + j13 + ", " + jNanoTime2 + ", " + jB2 + ", " + ((w) bVar.f3376l).b());
                                    tVar = tVar;
                                    i6 = 4;
                                    tVar.a(4);
                                } else {
                                    audioTrack = audioTrack;
                                    i6 = 4;
                                    if (tVar.d == 4) {
                                        tVar.a(0);
                                    }
                                }
                            }
                            i7 = tVar.d;
                            if (i7 != 0) {
                                audioTimestamp3 = audioTimestamp2;
                                z4 = false;
                                if (z7) {
                                    j10 = audioTimestamp3.nanoTime;
                                    if (j10 / 1000 >= tVar.f4880e) {
                                        tVar.f4882h = sVar.f4875e;
                                        tVar.f4883i = j10 / 1000;
                                        tVar.a(1);
                                    }
                                } else if (jNanoTime2 - tVar.f4880e > j9) {
                                    tVar.a(3);
                                }
                            } else if (i7 != 1) {
                                audioTimestamp4 = audioTimestamp2;
                                if (z7) {
                                    j11 = sVar.f4875e;
                                    j12 = tVar.f4882h;
                                    if (j11 <= j12) {
                                        if (Math.abs((G.z(jNanoTime2 - (sVar2.f4873b.nanoTime / 1000), f3) + G.S(sVar2.f4875e, i5)) - (G.z(jNanoTime2 - tVar.f4883i, f3) + G.S(j12, i5))) < 1000) {
                                            tVar.a(2);
                                        } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                                            tVar.a(3);
                                        } else {
                                            tVar.f4882h = sVar.f4875e;
                                            tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                                        }
                                    } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                                        tVar.a(3);
                                    } else {
                                        tVar.f4882h = sVar.f4875e;
                                        tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                                    }
                                } else {
                                    z4 = false;
                                    tVar.a(0);
                                }
                            } else if (i7 != 2) {
                                z4 = false;
                                if (!z7) {
                                    tVar.a(0);
                                }
                            } else if (i7 != 3) {
                                if (i7 != i6) {
                                    throw new IllegalStateException();
                                }
                            } else if (z7) {
                                z4 = false;
                                tVar.a(0);
                            }
                        } else {
                            z7 = timestamp;
                            audioTimestamp2 = audioTimestamp;
                        }
                        i6 = 4;
                        i7 = tVar.d;
                        if (i7 != 0) {
                            audioTimestamp3 = audioTimestamp2;
                            z4 = false;
                            if (z7) {
                                j10 = audioTimestamp3.nanoTime;
                                if (j10 / 1000 >= tVar.f4880e) {
                                    tVar.f4882h = sVar.f4875e;
                                    tVar.f4883i = j10 / 1000;
                                    tVar.a(1);
                                }
                            } else if (jNanoTime2 - tVar.f4880e > j9) {
                                tVar.a(3);
                            }
                        } else if (i7 != 1) {
                            audioTimestamp4 = audioTimestamp2;
                            if (z7) {
                                j11 = sVar.f4875e;
                                j12 = tVar.f4882h;
                                if (j11 <= j12) {
                                    if (Math.abs((G.z(jNanoTime2 - (sVar2.f4873b.nanoTime / 1000), f3) + G.S(sVar2.f4875e, i5)) - (G.z(jNanoTime2 - tVar.f4883i, f3) + G.S(j12, i5))) < 1000) {
                                        tVar.a(2);
                                    } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                                        tVar.a(3);
                                    } else {
                                        tVar.f4882h = sVar.f4875e;
                                        tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                                    }
                                } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                                    tVar.a(3);
                                } else {
                                    tVar.f4882h = sVar.f4875e;
                                    tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                                }
                            } else {
                                z4 = false;
                                tVar.a(0);
                            }
                        } else if (i7 != 2) {
                            z4 = false;
                            if (!z7) {
                                tVar.a(0);
                            }
                        } else if (i7 != 3) {
                            if (i7 != i6) {
                                throw new IllegalStateException();
                            }
                        } else if (z7) {
                            z4 = false;
                            tVar.a(0);
                        }
                    } else {
                        yVar2 = yVar2;
                        b5 = b6;
                        tVar = tVar;
                        audioTrack = audioTrack;
                    }
                }
            } else {
                j8 = yVar2.n;
                if (yVar2.g) {
                    j9 = 500000;
                } else {
                    j9 = 500000;
                }
                if (j8 != yVar2.n) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                f3 = yVar2.f4919i;
                jB2 = yVar2.b(jNanoTime2);
                sVar = tVar.f4877a;
                sVar2 = tVar.f4877a;
                i5 = tVar.f4878b;
                if (z6) {
                }
                tVar.g = jNanoTime2;
                AudioTrack audioTrack3 = sVar.f4872a;
                audioTimestamp = sVar.f4873b;
                timestamp = audioTrack3.getTimestamp(audioTimestamp);
                if (timestamp) {
                    j14 = audioTimestamp.framePosition;
                    j15 = sVar.d;
                    if (j15 > j14) {
                        b5 = b6;
                        if (sVar.f4876f) {
                            sVar.g += j15;
                            sVar.f4876f = false;
                        } else {
                            sVar.f4874c++;
                        }
                    } else {
                        b5 = b6;
                    }
                    sVar.d = j14;
                    sVar.f4875e = j14 + sVar.g + (sVar.f4874c << 32);
                } else {
                    b5 = b6;
                }
                if (timestamp) {
                    bVar = tVar.f4879c;
                    j13 = audioTimestamp.nanoTime / 1000;
                    z7 = timestamp;
                    audioTimestamp2 = audioTimestamp;
                    jZ2 = G.z(jNanoTime2 - (sVar2.f4873b.nanoTime / 1000), f3) + G.S(sVar2.f4875e, i5);
                    if (Math.abs(j13 - jNanoTime2) > 5000000) {
                        long j18 = sVar.f4875e;
                        bVar.getClass();
                        AbstractC0126a.s("AudioTrackAudioOutput", "Spurious audio timestamp (system clock mismatch): " + j18 + ", " + j13 + ", " + jNanoTime2 + ", " + jB2 + ", " + ((w) bVar.f3376l).b());
                        tVar.a(4);
                    } else {
                        tVar = tVar;
                        if (Math.abs(jZ2 - jB2) > 5000000) {
                            long j19 = sVar.f4875e;
                            bVar.getClass();
                            audioTrack = audioTrack;
                            AbstractC0126a.s("AudioTrackAudioOutput", "Spurious audio timestamp (frame position mismatch): " + j19 + ", " + j13 + ", " + jNanoTime2 + ", " + jB2 + ", " + ((w) bVar.f3376l).b());
                            tVar = tVar;
                            i6 = 4;
                            tVar.a(4);
                        } else {
                            audioTrack = audioTrack;
                            i6 = 4;
                            if (tVar.d == 4) {
                                tVar.a(0);
                            }
                        }
                    }
                    i7 = tVar.d;
                    if (i7 != 0) {
                        audioTimestamp3 = audioTimestamp2;
                        z4 = false;
                        if (z7) {
                            j10 = audioTimestamp3.nanoTime;
                            if (j10 / 1000 >= tVar.f4880e) {
                                tVar.f4882h = sVar.f4875e;
                                tVar.f4883i = j10 / 1000;
                                tVar.a(1);
                            }
                        } else if (jNanoTime2 - tVar.f4880e > j9) {
                            tVar.a(3);
                        }
                    } else if (i7 != 1) {
                        audioTimestamp4 = audioTimestamp2;
                        if (z7) {
                            j11 = sVar.f4875e;
                            j12 = tVar.f4882h;
                            if (j11 <= j12) {
                                if (Math.abs((G.z(jNanoTime2 - (sVar2.f4873b.nanoTime / 1000), f3) + G.S(sVar2.f4875e, i5)) - (G.z(jNanoTime2 - tVar.f4883i, f3) + G.S(j12, i5))) < 1000) {
                                    tVar.a(2);
                                } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                                    tVar.a(3);
                                } else {
                                    tVar.f4882h = sVar.f4875e;
                                    tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                                }
                            } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                                tVar.a(3);
                            } else {
                                tVar.f4882h = sVar.f4875e;
                                tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                            }
                        } else {
                            z4 = false;
                            tVar.a(0);
                        }
                    } else if (i7 != 2) {
                        z4 = false;
                        if (!z7) {
                            tVar.a(0);
                        }
                    } else if (i7 != 3) {
                        if (i7 != i6) {
                            throw new IllegalStateException();
                        }
                    } else if (z7) {
                        z4 = false;
                        tVar.a(0);
                    }
                } else {
                    z7 = timestamp;
                    audioTimestamp2 = audioTimestamp;
                }
                i6 = 4;
                i7 = tVar.d;
                if (i7 != 0) {
                    audioTimestamp3 = audioTimestamp2;
                    z4 = false;
                    if (z7) {
                        j10 = audioTimestamp3.nanoTime;
                        if (j10 / 1000 >= tVar.f4880e) {
                            tVar.f4882h = sVar.f4875e;
                            tVar.f4883i = j10 / 1000;
                            tVar.a(1);
                        }
                    } else if (jNanoTime2 - tVar.f4880e > j9) {
                        tVar.a(3);
                    }
                } else if (i7 != 1) {
                    audioTimestamp4 = audioTimestamp2;
                    if (z7) {
                        j11 = sVar.f4875e;
                        j12 = tVar.f4882h;
                        if (j11 <= j12) {
                            if (Math.abs((G.z(jNanoTime2 - (sVar2.f4873b.nanoTime / 1000), f3) + G.S(sVar2.f4875e, i5)) - (G.z(jNanoTime2 - tVar.f4883i, f3) + G.S(j12, i5))) < 1000) {
                                tVar.a(2);
                            } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                                tVar.a(3);
                            } else {
                                tVar.f4882h = sVar.f4875e;
                                tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                            }
                        } else if (jNanoTime2 - tVar.f4880e > 2000000) {
                            tVar.a(3);
                        } else {
                            tVar.f4882h = sVar.f4875e;
                            tVar.f4883i = audioTimestamp4.nanoTime / 1000;
                        }
                    } else {
                        z4 = false;
                        tVar.a(0);
                    }
                } else if (i7 != 2) {
                    z4 = false;
                    if (!z7) {
                        tVar.a(0);
                    }
                } else if (i7 != 3) {
                    if (i7 != i6) {
                        throw new IllegalStateException();
                    }
                } else if (z7) {
                    z4 = false;
                    tVar.a(0);
                }
            }
            b5.getClass();
            jNanoTime = System.nanoTime() / j4;
            if (tVar.d == 2) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (z5) {
                yVar = yVar2;
                float f5 = yVar.f4919i;
                s sVar3 = tVar.f4877a;
                jB = G.z(jNanoTime - (sVar3.f4873b.nanoTime / j4), f5) + G.S(sVar3.f4875e, tVar.f4878b);
            } else {
                yVar = yVar2;
                jB = yVar.b(jNanoTime);
            }
            jK = jB;
            playState = audioTrack.getPlayState();
            if (playState == 3) {
                if (z5 || ((i4 = tVar.d) != 0 && i4 != 1)) {
                    yVar.d(jK);
                }
                j5 = yVar.f4932z;
                if (j5 != -9223372036854775807L) {
                    j6 = jK - yVar.y;
                    jZ = G.z(jNanoTime - j5, yVar.f4919i);
                    j7 = yVar.y + jZ;
                    long jAbs = Math.abs(j7 - jK);
                    if (j6 != 0 && jAbs < 1000000) {
                        long j20 = (jZ * 10) / 100;
                        jK = G.k(jK, j7 - j20, j7 + j20);
                    }
                }
                yVar.f4932z = jNanoTime;
                yVar.y = jK;
            } else if (playState == 1) {
                yVar.d(jK);
            }
            return jK;
        }
        yVar2 = yVar2;
        b5 = b6;
        tVar = tVar;
        audioTrack = audioTrack;
        j4 = 1000;
        z4 = false;
        b5.getClass();
        jNanoTime = System.nanoTime() / j4;
        if (tVar.d == 2) {
            z5 = true;
        } else {
            z5 = z4;
        }
        if (z5) {
            yVar = yVar2;
            float f6 = yVar.f4919i;
            s sVar4 = tVar.f4877a;
            jB = G.z(jNanoTime - (sVar4.f4873b.nanoTime / j4), f6) + G.S(sVar4.f4875e, tVar.f4878b);
        } else {
            yVar = yVar2;
            jB = yVar.b(jNanoTime);
        }
        jK = jB;
        playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z5) {
                yVar.d(jK);
            } else {
                yVar.d(jK);
            }
            j5 = yVar.f4932z;
            if (j5 != -9223372036854775807L) {
                j6 = jK - yVar.y;
                jZ = G.z(jNanoTime - j5, yVar.f4919i);
                j7 = yVar.y + jZ;
                long jAbs2 = Math.abs(j7 - jK);
                if (j6 != 0) {
                    long j21 = (jZ * 10) / 100;
                    jK = G.k(jK, j7 - j21, j7 + j21);
                }
            }
            yVar.f4932z = jNanoTime;
            yVar.y = jK;
        } else if (playState == 1) {
            yVar.d(jK);
        }
        return jK;
    }

    public final long b() {
        if (!this.f4893f) {
            return this.f4898l;
        }
        long j4 = this.f4897k;
        long j5 = this.g;
        String str = G.f2730a;
        return ((j4 + j5) - 1) / j5;
    }

    public final boolean c() {
        return Build.VERSION.SDK_INT >= 29 && this.f4889a.isOffloadedPlayback();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    public final boolean d(long j4, ByteBuffer byteBuffer, int i4) throws C0196f {
        int iWrite;
        boolean z4;
        b bVar;
        x xVar;
        C0194d c0194d;
        C0203m c0203m = this.f4890b;
        boolean z5 = this.f4893f;
        if (!z5 && this.f4901p == 0) {
            this.f4901p = G.i(c0203m.f4854a, byteBuffer);
        }
        b();
        AudioTrack audioTrack = this.f4889a;
        int underrunCount = audioTrack.getUnderrunCount();
        boolean z6 = underrunCount > this.f4902q;
        this.f4902q = underrunCount;
        if (z6) {
            this.f4895i.e(-1, new d(9));
        }
        int iRemaining = byteBuffer.remaining();
        if (c0203m.d) {
            if (j4 == Long.MIN_VALUE) {
                j4 = this.f4899m;
            } else {
                this.f4899m = j4;
            }
            int iRemaining2 = byteBuffer.remaining();
            if (Build.VERSION.SDK_INT >= 26) {
                iWrite = audioTrack.write(byteBuffer, iRemaining2, 1, 1000 * j4);
            } else {
                if (this.n == null) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                    this.n = byteBufferAllocate;
                    byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                    this.n.putInt(1431633921);
                }
                if (this.f4900o == 0) {
                    this.n.putInt(4, iRemaining2);
                    this.n.putLong(8, j4 * 1000);
                    this.n.position(0);
                    this.f4900o = iRemaining2;
                }
                int iRemaining3 = this.n.remaining();
                if (iRemaining3 <= 0) {
                    iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                    if (iWrite < 0) {
                        this.f4900o = 0;
                    } else {
                        this.f4900o -= iWrite;
                    }
                } else {
                    int iWrite2 = audioTrack.write(this.n, iRemaining3, 1);
                    if (iWrite2 < 0) {
                        this.f4900o = 0;
                        iWrite = iWrite2;
                    } else if (iWrite2 < iRemaining3) {
                        iWrite = 0;
                    } else {
                        iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                        if (iWrite < 0) {
                            this.f4900o = 0;
                        } else {
                            this.f4900o -= iWrite;
                        }
                    }
                }
            }
        } else {
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite >= 0) {
            z4 = iWrite == iRemaining;
            if (z5) {
                this.f4897k += (long) iWrite;
                return z4;
            }
            if (z4) {
                this.f4898l = (((long) this.f4901p) * ((long) i4)) + this.f4898l;
            }
            return z4;
        }
        z4 = iWrite == -6 || iWrite == -32;
        if (z4 && (bVar = this.f4891c) != null && (c0194d = (xVar = (x) bVar.f3376l).f4908h) != null) {
            C0192b c0192b = C0192b.f4813c;
            xVar.g = c0192b;
            c0194d.a(c0192b);
        }
        throw new C0196f(iWrite, z4);
    }
}
