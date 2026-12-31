package p039j0;

import O.m;
import T2.d;
import U.C0091p;
import android.graphics.Bitmap;
import android.os.Trace;
import io.sentry.TransactionOptions;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p000a.a;
import p001a0.f;
import p006b0.AbstractC0166a;
import p006b0.C0175j;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0166a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final m f6871C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final f f6872D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ArrayDeque f6873E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f6874F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f6875G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public e f6876H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f6877I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f6878J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f6879K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0091p f6880M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public b f6881N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public f f6882O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public d f6883P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Bitmap f6884Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f6885R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public f f6886S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public f f6887T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f6888U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f6889V;

    public g(m mVar) {
        super(4);
        this.f6871C = mVar;
        this.f6883P = d.f6864a;
        this.f6872D = new f(0);
        this.f6876H = e.f6865c;
        this.f6873E = new ArrayDeque();
        this.f6878J = -9223372036854775807L;
        this.f6877I = -9223372036854775807L;
        this.f6879K = 0;
        this.L = 1;
    }

    @Override // p006b0.AbstractC0166a
    public final int D(C0091p c0091p) {
        this.f6871C.getClass();
        return m.g(c0091p);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146  */
    public final boolean G(long j4) throws C0175j {
        boolean z4;
        f fVar;
        boolean z5;
        int i4;
        boolean z6;
        int i5;
        int i6;
        C0091p c0091p;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.f6884Q;
        if ((bitmap == null || this.f6886S != null) && (this.L != 0 || this.f4145r == 2)) {
            ArrayDeque arrayDeque = this.f6873E;
            if (bitmap == null) {
                this.f6881N.getClass();
                a aVar = (a) this.f6881N.d();
                if (aVar != null) {
                    if (!aVar.d(4)) {
                        a.q(aVar.f6861o, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.f6884Q = aVar.f6861o;
                        aVar.f();
                        if (this.f6885R && this.f6884Q != null && this.f6886S != null) {
                            this.f6880M.getClass();
                            C0091p c0091p2 = this.f6880M;
                            int i7 = c0091p2.f2251M;
                            int i8 = c0091p2.f2252N;
                            z4 = ((i7 != 1 && i8 == 1) || i7 == -1 || i8 == -1) ? false : true;
                            fVar = this.f6886S;
                            if (((Bitmap) fVar.f6870c) == null) {
                                if (z4) {
                                    int i9 = fVar.f6868a;
                                    this.f6884Q.getClass();
                                    int width = this.f6884Q.getWidth();
                                    C0091p c0091p3 = this.f6880M;
                                    c0091p3.getClass();
                                    int i10 = width / c0091p3.f2251M;
                                    int height = this.f6884Q.getHeight();
                                    C0091p c0091p4 = this.f6880M;
                                    c0091p4.getClass();
                                    int i11 = height / c0091p4.f2252N;
                                    int i12 = this.f6880M.f2251M;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.f6884Q, (i9 % i12) * i10, (i9 / i12) * i11, i10, i11);
                                } else {
                                    bitmapCreateBitmap = this.f6884Q;
                                    bitmapCreateBitmap.getClass();
                                }
                                fVar.f6870c = bitmapCreateBitmap;
                            }
                            ((Bitmap) this.f6886S.f6870c).getClass();
                            long j5 = this.f6886S.f6869b - j4;
                            if (this.f4145r == 2) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            i4 = this.L;
                            if (i4 != 0) {
                                if (i4 != 1) {
                                    z5 = true;
                                } else {
                                    if (i4 == 3) {
                                        throw new IllegalStateException();
                                    }
                                    z5 = false;
                                }
                            }
                            if (!z5 || j5 < TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION) {
                                d dVar = this.f6883P;
                                long j6 = this.f6876H.f6867b;
                                dVar.getClass();
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                f fVar2 = this.f6886S;
                                fVar2.getClass();
                                long j7 = fVar2.f6869b;
                                this.f6877I = j7;
                                while (!arrayDeque.isEmpty() && j7 >= ((e) arrayDeque.peek()).f6866a) {
                                    this.f6876H = (e) arrayDeque.removeFirst();
                                }
                                this.L = 3;
                                if (z4) {
                                    f fVar3 = this.f6886S;
                                    fVar3.getClass();
                                    i5 = fVar3.f6868a;
                                    C0091p c0091p5 = this.f6880M;
                                    c0091p5.getClass();
                                    i6 = c0091p5.f2252N;
                                    c0091p = this.f6880M;
                                    c0091p.getClass();
                                    if (i5 == (i6 * c0091p.f2251M) - 1) {
                                        this.f6884Q = null;
                                    }
                                } else {
                                    this.f6884Q = null;
                                }
                                this.f6886S = this.f6887T;
                                this.f6887T = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.f6879K == 3) {
                            J();
                            this.f6880M.getClass();
                            I();
                            return false;
                        }
                        aVar.f();
                        if (arrayDeque.isEmpty()) {
                            this.f6875G = true;
                            return false;
                        }
                    }
                }
            } else if (this.f6885R) {
                this.f6880M.getClass();
                C0091p c0091p6 = this.f6880M;
                int i13 = c0091p6.f2251M;
                int i14 = c0091p6.f2252N;
                if (i13 != 1) {
                }
                fVar = this.f6886S;
                if (((Bitmap) fVar.f6870c) == null) {
                    if (z4) {
                        int i15 = fVar.f6868a;
                        this.f6884Q.getClass();
                        int width2 = this.f6884Q.getWidth();
                        C0091p c0091p7 = this.f6880M;
                        c0091p7.getClass();
                        int i16 = width2 / c0091p7.f2251M;
                        int height2 = this.f6884Q.getHeight();
                        C0091p c0091p8 = this.f6880M;
                        c0091p8.getClass();
                        int i17 = height2 / c0091p8.f2252N;
                        int i18 = this.f6880M.f2251M;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.f6884Q, (i15 % i18) * i16, (i15 / i18) * i17, i16, i17);
                    } else {
                        bitmapCreateBitmap = this.f6884Q;
                        bitmapCreateBitmap.getClass();
                    }
                    fVar.f6870c = bitmapCreateBitmap;
                }
                ((Bitmap) this.f6886S.f6870c).getClass();
                long j8 = this.f6886S.f6869b - j4;
                if (this.f4145r == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                i4 = this.L;
                if (i4 != 0) {
                    if (i4 != 1) {
                        z5 = true;
                    } else {
                        if (i4 == 3) {
                            throw new IllegalStateException();
                        }
                        z5 = false;
                    }
                }
                if (z5) {
                    d dVar2 = this.f6883P;
                    long j9 = this.f6876H.f6867b;
                    dVar2.getClass();
                    z6 = true;
                } else {
                    d dVar3 = this.f6883P;
                    long j10 = this.f6876H.f6867b;
                    dVar3.getClass();
                    z6 = true;
                }
                if (z6) {
                    f fVar4 = this.f6886S;
                    fVar4.getClass();
                    long j11 = fVar4.f6869b;
                    this.f6877I = j11;
                    while (!arrayDeque.isEmpty()) {
                        this.f6876H = (e) arrayDeque.removeFirst();
                    }
                    this.L = 3;
                    if (z4) {
                        f fVar5 = this.f6886S;
                        fVar5.getClass();
                        i5 = fVar5.f6868a;
                        C0091p c0091p9 = this.f6880M;
                        c0091p9.getClass();
                        i6 = c0091p9.f2252N;
                        c0091p = this.f6880M;
                        c0091p.getClass();
                        if (i5 == (i6 * c0091p.f2251M) - 1) {
                            this.f6884Q = null;
                        }
                    } else {
                        this.f6884Q = null;
                    }
                    this.f6886S = this.f6887T;
                    this.f6887T = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0109  */
    /* JADX WARN: Code duplicated, block: B:80:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0122  */
    /* JADX WARN: Code duplicated, block: B:85:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x0138  */
    /* JADX WARN: Code duplicated, block: B:88:0x013b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147  */
    public final boolean H(long j4) {
        int iY;
        ByteBuffer byteBuffer;
        f fVar;
        boolean z4;
        f fVar2;
        long j5;
        boolean z5;
        f fVar3;
        boolean z6;
        C0091p c0091p;
        boolean z7;
        boolean z8;
        C0091p c0091p2;
        int i4;
        f fVar4;
        if (!this.f6885R || this.f6886S == null) {
            d dVar = this.f4141m;
            dVar.e();
            b bVar = this.f6881N;
            if (bVar != null && this.f6879K != 3 && !this.f6874F) {
                if (this.f6882O == null) {
                    f fVar5 = (f) bVar.e();
                    this.f6882O = fVar5;
                    if (fVar5 != null) {
                        if (this.f6879K == 2) {
                            this.f6882O.getClass();
                            this.f6882O.f3024l = 4;
                            b bVar2 = this.f6881N;
                            bVar2.getClass();
                            bVar2.a(this.f6882O);
                            this.f6882O = null;
                            this.f6879K = 3;
                            return false;
                        }
                        iY = y(dVar, this.f6882O, 0);
                        if (iY != -5) {
                            C0091p c0091p3 = (C0091p) dVar.f2006m;
                            c0091p3.getClass();
                            this.f6880M = c0091p3;
                            this.f6889V = true;
                            this.f6879K = 2;
                            return true;
                        }
                        if (iY != -4) {
                            this.f6882O.i();
                            byteBuffer = this.f6882O.f3326o;
                            if (byteBuffer != null || byteBuffer.remaining() <= 0) {
                                fVar = this.f6882O;
                                fVar.getClass();
                                if (fVar.d(4)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                f fVar6 = this.f6882O;
                                fVar6.getClass();
                                fVar6.f3325m = this.f6880M;
                                b bVar3 = this.f6881N;
                                bVar3.getClass();
                                f fVar7 = this.f6882O;
                                fVar7.getClass();
                                bVar3.a(fVar7);
                                this.f6888U = 0;
                            }
                            fVar2 = this.f6882O;
                            fVar2.getClass();
                            if (fVar2.d(4)) {
                                this.f6885R = true;
                            } else {
                                int i5 = this.f6888U;
                                j5 = fVar2.f3328q;
                                f fVar8 = new f();
                                fVar8.f6868a = i5;
                                fVar8.f6869b = j5;
                                this.f6887T = fVar8;
                                this.f6888U = i5 + 1;
                                if (this.f6885R) {
                                    this.f6886S = this.f6887T;
                                    this.f6887T = null;
                                } else {
                                    if (j5 - TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION <= j4 || j4 > TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION + j5) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    fVar3 = this.f6886S;
                                    if (fVar3 != null || fVar3.f6869b > j4 || j4 >= j5) {
                                        z6 = false;
                                    } else {
                                        z6 = true;
                                    }
                                    c0091p = this.f6880M;
                                    c0091p.getClass();
                                    if (c0091p.f2251M != -1 || (i4 = (c0091p2 = this.f6880M).f2252N) == -1 || i5 == (i4 * c0091p2.f2251M) - 1) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z5 || z6 || z7) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    this.f6885R = z8;
                                    if (z6 || z5) {
                                        this.f6886S = this.f6887T;
                                        this.f6887T = null;
                                    }
                                }
                            }
                            fVar4 = this.f6882O;
                            fVar4.getClass();
                            if (fVar4.d(4)) {
                                this.f6874F = true;
                                this.f6882O = null;
                                return false;
                            }
                            long j6 = this.f6878J;
                            f fVar9 = this.f6882O;
                            fVar9.getClass();
                            this.f6878J = Math.max(j6, fVar9.f3328q);
                            if (z4) {
                                this.f6882O = null;
                            } else {
                                f fVar10 = this.f6882O;
                                fVar10.getClass();
                                fVar10.e();
                            }
                            return !this.f6885R;
                        }
                        if (iY != -3) {
                            throw new IllegalStateException();
                        }
                    }
                } else {
                    if (this.f6879K == 2) {
                        this.f6882O.getClass();
                        this.f6882O.f3024l = 4;
                        b bVar4 = this.f6881N;
                        bVar4.getClass();
                        bVar4.a(this.f6882O);
                        this.f6882O = null;
                        this.f6879K = 3;
                        return false;
                    }
                    iY = y(dVar, this.f6882O, 0);
                    if (iY != -5) {
                        C0091p c0091p4 = (C0091p) dVar.f2006m;
                        c0091p4.getClass();
                        this.f6880M = c0091p4;
                        this.f6889V = true;
                        this.f6879K = 2;
                        return true;
                    }
                    if (iY != -4) {
                        this.f6882O.i();
                        byteBuffer = this.f6882O.f3326o;
                        if (byteBuffer != null) {
                            fVar = this.f6882O;
                            fVar.getClass();
                            if (fVar.d(4)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            fVar = this.f6882O;
                            fVar.getClass();
                            if (fVar.d(4)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            f fVar11 = this.f6882O;
                            fVar11.getClass();
                            fVar11.f3325m = this.f6880M;
                            b bVar5 = this.f6881N;
                            bVar5.getClass();
                            f fVar12 = this.f6882O;
                            fVar12.getClass();
                            bVar5.a(fVar12);
                            this.f6888U = 0;
                        }
                        fVar2 = this.f6882O;
                        fVar2.getClass();
                        if (fVar2.d(4)) {
                            this.f6885R = true;
                        } else {
                            int i6 = this.f6888U;
                            j5 = fVar2.f3328q;
                            f fVar13 = new f();
                            fVar13.f6868a = i6;
                            fVar13.f6869b = j5;
                            this.f6887T = fVar13;
                            this.f6888U = i6 + 1;
                            if (this.f6885R) {
                                this.f6886S = this.f6887T;
                                this.f6887T = null;
                            } else {
                                if (j5 - TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION <= j4) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                fVar3 = this.f6886S;
                                if (fVar3 != null) {
                                    z6 = false;
                                } else {
                                    z6 = false;
                                }
                                c0091p = this.f6880M;
                                c0091p.getClass();
                                if (c0091p.f2251M != -1) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                }
                                if (z5) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                this.f6885R = z8;
                                if (z6) {
                                    this.f6886S = this.f6887T;
                                    this.f6887T = null;
                                } else {
                                    this.f6886S = this.f6887T;
                                    this.f6887T = null;
                                }
                            }
                        }
                        fVar4 = this.f6882O;
                        fVar4.getClass();
                        if (fVar4.d(4)) {
                            this.f6874F = true;
                            this.f6882O = null;
                            return false;
                        }
                        long j7 = this.f6878J;
                        f fVar14 = this.f6882O;
                        fVar14.getClass();
                        this.f6878J = Math.max(j7, fVar14.f3328q);
                        if (z4) {
                            this.f6882O = null;
                        } else {
                            f fVar15 = this.f6882O;
                            fVar15.getClass();
                            fVar15.e();
                        }
                        return !this.f6885R;
                    }
                    if (iY != -3) {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        return false;
    }

    public final void I() throws C0175j {
        if (this.f6889V) {
            C0091p c0091p = this.f6880M;
            c0091p.getClass();
            m mVar = this.f6871C;
            mVar.getClass();
            int iG = m.g(c0091p);
            if (iG != AbstractC0166a.f(4, 0, 0, 0) && iG != AbstractC0166a.f(3, 0, 0, 0)) {
                throw g(new c("Provided decoder factory can't create decoder for format."), this.f6880M, false, 4005);
            }
            b bVar = this.f6881N;
            if (bVar != null) {
                bVar.release();
            }
            this.f6881N = new b(mVar.f1325k);
            this.f6889V = false;
        }
    }

    public final void J() {
        this.f6882O = null;
        this.f6879K = 0;
        this.f6878J = -9223372036854775807L;
        b bVar = this.f6881N;
        if (bVar != null) {
            bVar.release();
            this.f6881N = null;
        }
    }

    @Override // p006b0.AbstractC0166a, p006b0.h0
    public final void b(int i4, Object obj) {
        if (i4 != 15) {
            return;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar == null) {
            dVar = d.f6864a;
        }
        this.f6883P = dVar;
    }

    @Override // p006b0.AbstractC0166a
    public final String k() {
        return "ImageRenderer";
    }

    @Override // p006b0.AbstractC0166a
    public final boolean m() {
        return this.f6875G;
    }

    @Override // p006b0.AbstractC0166a
    public final boolean o() {
        int i4 = this.L;
        if (i4 != 3) {
            return i4 == 0 && this.f6885R;
        }
        return true;
    }

    @Override // p006b0.AbstractC0166a
    public final void p() {
        this.f6880M = null;
        this.f6876H = e.f6865c;
        this.f6873E.clear();
        J();
        this.f6883P.getClass();
    }

    @Override // p006b0.AbstractC0166a
    public final void q(boolean z4, boolean z5) {
        this.L = z5 ? 1 : 0;
    }

    @Override // p006b0.AbstractC0166a
    public final void r(long j4, boolean z4, boolean z5) {
        this.L = Math.min(this.L, 1);
        this.f6875G = false;
        this.f6874F = false;
        this.f6884Q = null;
        this.f6886S = null;
        this.f6887T = null;
        this.f6885R = false;
        this.f6882O = null;
        b bVar = this.f6881N;
        if (bVar != null) {
            bVar.flush();
        }
        this.f6873E.clear();
    }

    @Override // p006b0.AbstractC0166a
    public final void s() {
        J();
    }

    @Override // p006b0.AbstractC0166a
    public final void t() {
        J();
        this.L = Math.min(this.L, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // p006b0.AbstractC0166a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(C0091p[] c0091pArr, long j4, long j5, B b5) {
        if (this.f6876H.f6867b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.f6873E;
            if (arrayDeque.isEmpty()) {
                long j6 = this.f6878J;
                if (j6 != -9223372036854775807L) {
                    long j7 = this.f6877I;
                    if (j7 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new e(this.f6878J, j5));
            return;
        }
        this.f6876H = new e(-9223372036854775807L, j5);
    }

    @Override // p006b0.AbstractC0166a
    public final void z(long j4, long j5) throws C0175j {
        if (this.f6875G) {
            return;
        }
        if (this.f6880M == null) {
            d dVar = this.f4141m;
            dVar.e();
            f fVar = this.f6872D;
            fVar.e();
            int iY = y(dVar, fVar, 2);
            if (iY != -5) {
                if (iY == -4) {
                    a.u(fVar.d(4));
                    this.f6874F = true;
                    this.f6875G = true;
                    return;
                }
                return;
            }
            C0091p c0091p = (C0091p) dVar.f2006m;
            c0091p.getClass();
            this.f6880M = c0091p;
            this.f6889V = true;
        }
        if (this.f6881N == null) {
            I();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (G(j4)) {
            }
            while (H(j4)) {
            }
            Trace.endSection();
        } catch (c e5) {
            throw g(e5, null, false, 4003);
        }
    }
}
