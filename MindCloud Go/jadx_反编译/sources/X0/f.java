package X0;

import A2.j;
import C1.l;
import X.AbstractC0126a;
import X.AbstractC0129d;
import X.r;
import X.s;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f2894h = new s();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f2895i = new r();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2896j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e[] f2898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f2899m;
    public List n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f2900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f2901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2902q;

    public f(int i4, List list) {
        this.f2897k = i4 == -1 ? 1 : i4;
        if (list != null) {
            byte[] bArr = AbstractC0129d.f2757a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b5 = ((byte[]) list.get(0))[0];
            }
        }
        this.f2898l = new e[8];
        for (int i5 = 0; i5 < 8; i5++) {
            this.f2898l[i5] = new e();
        }
        this.f2899m = this.f2898l[0];
    }

    @Override // X0.h
    public final l f() {
        List list = this.n;
        this.f2900o = list;
        list.getClass();
        return new l(23, list);
    }

    @Override // X0.h, p001a0.c
    public final void flush() {
        super.flush();
        this.n = null;
        this.f2900o = null;
        this.f2902q = 0;
        this.f2899m = this.f2898l[0];
        l();
        this.f2901p = null;
    }

    @Override // X0.h
    public final void g(g gVar) {
        ByteBuffer byteBuffer = gVar.f3326o;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        s sVar = this.f2894h;
        sVar.K(bArrArray, iLimit);
        while (sVar.a() >= 3) {
            int iZ = sVar.z();
            int i4 = iZ & 3;
            boolean z4 = (iZ & 4) == 4;
            byte bZ = (byte) sVar.z();
            byte bZ2 = (byte) sVar.z();
            if (i4 == 2 || i4 == 3) {
                if (z4) {
                    if (i4 == 3) {
                        j();
                        int i5 = (bZ & 192) >> 6;
                        int i6 = this.f2896j;
                        if (i6 != -1 && i5 != (i6 + 1) % 4) {
                            l();
                            AbstractC0126a.s("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f2896j + " current=" + i5);
                        }
                        this.f2896j = i5;
                        int i7 = bZ & 63;
                        if (i7 == 0) {
                            i7 = 64;
                        }
                        r rVar = new r(i5, i7);
                        this.f2901p = rVar;
                        byte[] bArr = rVar.d;
                        rVar.f2795e = 1;
                        bArr[0] = bZ2;
                    } else {
                        p000a.a.i(i4 == 2);
                        r rVar2 = this.f2901p;
                        if (rVar2 == null) {
                            AbstractC0126a.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = rVar2.d;
                            int i8 = rVar2.f2795e;
                            int i9 = i8 + 1;
                            rVar2.f2795e = i9;
                            bArr2[i8] = bZ;
                            rVar2.f2795e = i8 + 2;
                            bArr2[i9] = bZ2;
                        }
                    }
                    r rVar3 = this.f2901p;
                    if (rVar3.f2795e == (rVar3.f2794c * 2) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // X0.h
    public final boolean i() {
        return this.n != this.f2900o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:227:0x053f  */
    public final void j() {
        char c5;
        boolean z4;
        r rVar = this.f2901p;
        if (rVar == null) {
            return;
        }
        int i4 = 2;
        if (rVar.f2795e != (rVar.f2794c * 2) - 1) {
            AbstractC0126a.d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f2901p.f2794c * 2) - 1) + ", but current index is " + this.f2901p.f2795e + " (sequence number " + this.f2901p.f2793b + ");");
        }
        r rVar2 = this.f2901p;
        byte[] bArr = rVar2.d;
        int i5 = rVar2.f2795e;
        r rVar3 = this.f2895i;
        rVar3.p(bArr, i5);
        boolean z5 = false;
        while (rVar3.b() > 0) {
            int i6 = 3;
            int i7 = rVar3.i(3);
            int i8 = rVar3.i(5);
            if (i7 == 7) {
                rVar3.t(i4);
                i7 = rVar3.i(6);
                if (i7 < 7) {
                    j.s("Invalid extended service number: ", i7, "Cea708Decoder");
                }
            }
            if (i8 == 0) {
                if (i7 != 0) {
                    AbstractC0126a.s("Cea708Decoder", "serviceNumber is non-zero (" + i7 + ") when blockSize is 0");
                }
                if (z5) {
                    this.n = k();
                }
                this.f2901p = null;
            }
            if (i7 != this.f2897k) {
                rVar3.u(i8);
            } else {
                int iG = (i8 * 8) + rVar3.g();
                while (rVar3.g() < iG) {
                    int i9 = rVar3.i(8);
                    if (i9 != 16) {
                        if (i9 <= 31) {
                            if (i9 != 0) {
                                if (i9 == i6) {
                                    this.n = k();
                                } else if (i9 != 8) {
                                    switch (i9) {
                                        case 12:
                                            l();
                                            break;
                                        case 13:
                                            this.f2899m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (i9 >= 17 && i9 <= 23) {
                                                AbstractC0126a.s("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i9);
                                                rVar3.t(8);
                                            } else if (i9 < 24 || i9 > 31) {
                                                j.s("Invalid C0 command: ", i9, "Cea708Decoder");
                                            } else {
                                                AbstractC0126a.s("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i9);
                                                rVar3.t(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.f2899m.f2878b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (i9 <= 127) {
                            if (i9 == 127) {
                                this.f2899m.a((char) 9835);
                            } else {
                                this.f2899m.a((char) (i9 & 255));
                            }
                            z5 = true;
                        } else {
                            if (i9 <= 159) {
                                e[] eVarArr = this.f2898l;
                                switch (i9) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                        z4 = true;
                                        int i10 = i9 - 128;
                                        if (this.f2902q != i10) {
                                            this.f2902q = i10;
                                            this.f2899m = eVarArr[i10];
                                        }
                                        break;
                                    case 136:
                                        z4 = true;
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (rVar3.h()) {
                                                e eVar = eVarArr[8 - i11];
                                                eVar.f2877a.clear();
                                                eVar.f2878b.clear();
                                                eVar.f2888o = -1;
                                                eVar.f2889p = -1;
                                                eVar.f2890q = -1;
                                                eVar.f2892s = -1;
                                                eVar.u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (rVar3.h()) {
                                                eVarArr[8 - i12].d = true;
                                            }
                                        }
                                        z4 = true;
                                        break;
                                    case 138:
                                        for (int i13 = 1; i13 <= 8; i13++) {
                                            if (rVar3.h()) {
                                                eVarArr[8 - i13].d = false;
                                            }
                                        }
                                        z4 = true;
                                        break;
                                    case 139:
                                        for (int i14 = 1; i14 <= 8; i14++) {
                                            if (rVar3.h()) {
                                                e eVar2 = eVarArr[8 - i14];
                                                eVar2.d = !eVar2.d;
                                            }
                                        }
                                        z4 = true;
                                        break;
                                    case 140:
                                        for (int i15 = 1; i15 <= 8; i15++) {
                                            if (rVar3.h()) {
                                                eVarArr[8 - i15].d();
                                            }
                                        }
                                        z4 = true;
                                        break;
                                    case 141:
                                        rVar3.t(8);
                                        z4 = true;
                                        break;
                                    case 142:
                                        z4 = true;
                                        break;
                                    case 143:
                                        l();
                                        z4 = true;
                                        break;
                                    case 144:
                                        int i16 = i4;
                                        if (this.f2899m.f2879c) {
                                            rVar3.i(4);
                                            rVar3.i(i16);
                                            rVar3.i(i16);
                                            boolean zH = rVar3.h();
                                            boolean zH2 = rVar3.h();
                                            i6 = 3;
                                            rVar3.i(3);
                                            rVar3.i(3);
                                            this.f2899m.e(zH, zH2);
                                            z4 = true;
                                        } else {
                                            rVar3.t(16);
                                            z4 = true;
                                            i6 = 3;
                                        }
                                        break;
                                    case 145:
                                        if (this.f2899m.f2879c) {
                                            int iC = e.c(rVar3.i(2), rVar3.i(2), rVar3.i(2), rVar3.i(2));
                                            int iC2 = e.c(rVar3.i(2), rVar3.i(2), rVar3.i(2), rVar3.i(2));
                                            rVar3.t(2);
                                            e.c(rVar3.i(2), rVar3.i(2), rVar3.i(2), 0);
                                            this.f2899m.f(iC, iC2);
                                        } else {
                                            rVar3.t(24);
                                        }
                                        z4 = true;
                                        i6 = 3;
                                        break;
                                    case 146:
                                        if (this.f2899m.f2879c) {
                                            rVar3.t(4);
                                            int i17 = rVar3.i(4);
                                            rVar3.t(2);
                                            rVar3.i(6);
                                            e eVar3 = this.f2899m;
                                            if (eVar3.u != i17) {
                                                eVar3.a('\n');
                                            }
                                            eVar3.u = i17;
                                        } else {
                                            rVar3.t(16);
                                        }
                                        z4 = true;
                                        i6 = 3;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        j.s("Invalid C1 command: ", i9, "Cea708Decoder");
                                        z4 = true;
                                        break;
                                    case 151:
                                        if (this.f2899m.f2879c) {
                                            int iC3 = e.c(rVar3.i(2), rVar3.i(2), rVar3.i(2), rVar3.i(2));
                                            rVar3.i(2);
                                            e.c(rVar3.i(2), rVar3.i(2), rVar3.i(2), 0);
                                            rVar3.h();
                                            rVar3.h();
                                            rVar3.i(2);
                                            rVar3.i(2);
                                            int i18 = rVar3.i(2);
                                            rVar3.t(8);
                                            e eVar4 = this.f2899m;
                                            eVar4.n = iC3;
                                            eVar4.f2885k = i18;
                                        } else {
                                            rVar3.t(32);
                                        }
                                        z4 = true;
                                        i6 = 3;
                                        break;
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i19 = i9 - 152;
                                        e eVar5 = eVarArr[i19];
                                        rVar3.t(i4);
                                        boolean zH3 = rVar3.h();
                                        rVar3.t(i4);
                                        int i20 = rVar3.i(i6);
                                        boolean zH4 = rVar3.h();
                                        int i21 = rVar3.i(7);
                                        int i22 = rVar3.i(8);
                                        int i23 = rVar3.i(4);
                                        int i24 = rVar3.i(4);
                                        rVar3.t(i4);
                                        rVar3.t(6);
                                        rVar3.t(i4);
                                        int i25 = rVar3.i(3);
                                        int i26 = rVar3.i(3);
                                        ArrayList arrayList = eVar5.f2877a;
                                        eVar5.f2879c = true;
                                        eVar5.d = zH3;
                                        eVar5.f2880e = i20;
                                        eVar5.f2881f = zH4;
                                        eVar5.g = i21;
                                        eVar5.f2882h = i22;
                                        eVar5.f2883i = i23;
                                        int i27 = i24 + 1;
                                        if (eVar5.f2884j != i27) {
                                            eVar5.f2884j = i27;
                                            while (true) {
                                                if (arrayList.size() >= eVar5.f2884j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (i25 != 0 && eVar5.f2886l != i25) {
                                            eVar5.f2886l = i25;
                                            int i28 = i25 - 1;
                                            int i29 = e.f2870B[i28];
                                            boolean z6 = e.f2869A[i28];
                                            int i30 = e.y[i28];
                                            int i31 = e.f2876z[i28];
                                            int i32 = e.x[i28];
                                            eVar5.n = i29;
                                            eVar5.f2885k = i32;
                                        }
                                        if (i26 != 0 && eVar5.f2887m != i26) {
                                            eVar5.f2887m = i26;
                                            int i33 = i26 - 1;
                                            int i34 = e.f2872D[i33];
                                            int i35 = e.f2871C[i33];
                                            eVar5.e(false, false);
                                            eVar5.f(e.f2874v, e.f2873E[i33]);
                                        }
                                        if (this.f2902q != i19) {
                                            this.f2902q = i19;
                                            this.f2899m = eVarArr[i19];
                                        }
                                        z4 = true;
                                        i6 = 3;
                                        break;
                                }
                            } else {
                                z4 = true;
                                if (i9 <= 255) {
                                    this.f2899m.a((char) (i9 & 255));
                                } else {
                                    j.s("Invalid base command: ", i9, "Cea708Decoder");
                                }
                                i4 = 2;
                                c5 = 7;
                            }
                            z5 = z4;
                            i4 = 2;
                            c5 = 7;
                        }
                        c5 = 7;
                    } else {
                        int i36 = rVar3.i(8);
                        if (i36 <= 31) {
                            c5 = 7;
                            if (i36 > 7) {
                                if (i36 <= 15) {
                                    rVar3.t(8);
                                } else if (i36 <= 23) {
                                    rVar3.t(16);
                                } else if (i36 <= 31) {
                                    rVar3.t(24);
                                }
                            }
                        } else {
                            c5 = 7;
                            if (i36 <= 127) {
                                if (i36 == 32) {
                                    this.f2899m.a(' ');
                                } else if (i36 == 33) {
                                    this.f2899m.a((char) 160);
                                } else if (i36 == 37) {
                                    this.f2899m.a((char) 8230);
                                } else if (i36 == 42) {
                                    this.f2899m.a((char) 352);
                                } else if (i36 == 44) {
                                    this.f2899m.a((char) 338);
                                } else if (i36 == 63) {
                                    this.f2899m.a((char) 376);
                                } else if (i36 == 57) {
                                    this.f2899m.a((char) 8482);
                                } else if (i36 == 58) {
                                    this.f2899m.a((char) 353);
                                } else if (i36 == 60) {
                                    this.f2899m.a((char) 339);
                                } else if (i36 != 61) {
                                    switch (i36) {
                                        case 48:
                                            this.f2899m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.f2899m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.f2899m.a((char) 8217);
                                            break;
                                        case 51:
                                            this.f2899m.a((char) 8220);
                                            break;
                                        case 52:
                                            this.f2899m.a((char) 8221);
                                            break;
                                        case 53:
                                            this.f2899m.a((char) 8226);
                                            break;
                                        default:
                                            switch (i36) {
                                                case 118:
                                                    this.f2899m.a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.f2899m.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.f2899m.a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.f2899m.a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.f2899m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.f2899m.a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.f2899m.a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.f2899m.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.f2899m.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.f2899m.a((char) 9484);
                                                    break;
                                                default:
                                                    j.s("Invalid G2 character: ", i36, "Cea708Decoder");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.f2899m.a((char) 8480);
                                }
                                i4 = 2;
                                z5 = true;
                            } else if (i36 > 159) {
                                i4 = 2;
                                if (i36 <= 255) {
                                    if (i36 == 160) {
                                        this.f2899m.a((char) 13252);
                                    } else {
                                        j.s("Invalid G3 character: ", i36, "Cea708Decoder");
                                        this.f2899m.a('_');
                                    }
                                    z5 = true;
                                } else {
                                    j.s("Invalid extended command: ", i36, "Cea708Decoder");
                                }
                            } else if (i36 <= 135) {
                                rVar3.t(32);
                            } else if (i36 <= 143) {
                                rVar3.t(40);
                            } else if (i36 <= 159) {
                                i4 = 2;
                                rVar3.t(2);
                                rVar3.t(rVar3.i(6) * 8);
                            }
                        }
                        i4 = 2;
                    }
                    i4 = i4;
                }
            }
        }
        if (z5) {
            this.n = k();
        }
        this.f2901p = null;
    }

    public final List k() {
        d dVar;
        Layout.Alignment alignment;
        float f3;
        float f5;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < 8; i4++) {
            e[] eVarArr = this.f2898l;
            e eVar = eVarArr[i4];
            if (eVar.f2879c && (!eVar.f2877a.isEmpty() || eVar.f2878b.length() != 0)) {
                e eVar2 = eVarArr[i4];
                if (eVar2.d) {
                    ArrayList arrayList2 = eVar2.f2877a;
                    if (!eVar2.f2879c || (arrayList2.isEmpty() && eVar2.f2878b.length() == 0)) {
                        dVar = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i5));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) eVar2.b());
                        int i6 = eVar2.f2885k;
                        if (i6 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i6 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i6 != 2) {
                            if (i6 != 3) {
                                throw new IllegalArgumentException("Unexpected justification value: " + eVar2.f2885k);
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        if (eVar2.f2881f) {
                            f3 = eVar2.f2882h / 99.0f;
                            f5 = eVar2.g / 99.0f;
                        } else {
                            f3 = eVar2.f2882h / 209.0f;
                            f5 = eVar2.g / 74.0f;
                        }
                        float f6 = (f3 * 0.9f) + 0.05f;
                        float f7 = (f5 * 0.9f) + 0.05f;
                        int i7 = eVar2.f2883i;
                        int i8 = i7 / 3;
                        int i9 = i8 == 0 ? 0 : i8 == 1 ? 1 : 2;
                        int i10 = i7 % 3;
                        int i11 = i10 == 0 ? 0 : i10 == 1 ? 1 : 2;
                        int i12 = eVar2.n;
                        dVar = new d(spannableStringBuilder, alignment2, f7, i9, f6, i11, i12 != e.f2875w, i12, eVar2.f2880e);
                    }
                    if (dVar != null) {
                        arrayList.add(dVar);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, d.f2866c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            arrayList3.add(((d) arrayList.get(i13)).f2867a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i4 = 0; i4 < 8; i4++) {
            this.f2898l[i4].d();
        }
    }
}
