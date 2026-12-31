package p053n0;

import U.C0082g;
import U.C0090o;
import U.C0091p;
import U.G;
import U.H;
import X.AbstractC0129d;
import X.r;
import X.s;
import Y.j;
import Y.m;
import Y.p;
import Y.q;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import p000a.a;
import p011c0.k;
import p091v2.I;
import p091v2.a0;
import p091v2.f0;
import p104z0.AbstractC0392b;
import p104z0.C0391a;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0290k f7492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f7493b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x019c  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f1 A[LOOP:2: B:114:0x01ef->B:115:0x01f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0220  */
    /* JADX WARN: Code duplicated, block: B:122:0x0226  */
    /* JADX WARN: Code duplicated, block: B:123:0x022a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0230  */
    /* JADX WARN: Code duplicated, block: B:126:0x0234  */
    /* JADX WARN: Code duplicated, block: B:128:0x023a  */
    /* JADX WARN: Code duplicated, block: B:129:0x023e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0244  */
    /* JADX WARN: Code duplicated, block: B:132:0x0248  */
    /* JADX WARN: Code duplicated, block: B:134:0x024e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0250  */
    /* JADX WARN: Code duplicated, block: B:137:0x0256  */
    /* JADX WARN: Code duplicated, block: B:138:0x0258  */
    /* JADX WARN: Code duplicated, block: B:140:0x025e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0260  */
    /* JADX WARN: Code duplicated, block: B:143:0x0266  */
    /* JADX WARN: Code duplicated, block: B:144:0x0268  */
    /* JADX WARN: Code duplicated, block: B:146:0x026e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0271  */
    /* JADX WARN: Code duplicated, block: B:149:0x0277  */
    /* JADX WARN: Code duplicated, block: B:150:0x027a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0282  */
    /* JADX WARN: Code duplicated, block: B:153:0x0284  */
    /* JADX WARN: Code duplicated, block: B:155:0x028c  */
    /* JADX WARN: Code duplicated, block: B:156:0x028e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0296  */
    /* JADX WARN: Code duplicated, block: B:159:0x0299  */
    /* JADX WARN: Code duplicated, block: B:161:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:168:0x02be  */
    /* JADX WARN: Code duplicated, block: B:170:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:174:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:177:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:178:0x02df  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:181:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:184:0x0307  */
    /* JADX WARN: Code duplicated, block: B:186:0x0316  */
    /* JADX WARN: Code duplicated, block: B:187:0x0318  */
    /* JADX WARN: Code duplicated, block: B:191:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:192:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:194:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:195:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:198:0x0442  */
    /* JADX WARN: Code duplicated, block: B:199:0x044c  */
    /* JADX WARN: Code duplicated, block: B:200:0x045a  */
    /* JADX WARN: Code duplicated, block: B:201:0x0462  */
    /* JADX WARN: Code duplicated, block: B:203:0x0477  */
    /* JADX WARN: Code duplicated, block: B:206:0x048e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0495  */
    /* JADX WARN: Code duplicated, block: B:216:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:219:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:222:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:224:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:227:0x0501  */
    /* JADX WARN: Code duplicated, block: B:228:0x0503  */
    /* JADX WARN: Code duplicated, block: B:231:0x0523 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x0525  */
    /* JADX WARN: Code duplicated, block: B:233:0x0527  */
    /* JADX WARN: Code duplicated, block: B:236:0x0532 A[LOOP:1: B:235:0x0530->B:236:0x0532, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x057e  */
    /* JADX WARN: Code duplicated, block: B:242:0x058a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0596  */
    /* JADX WARN: Code duplicated, block: B:246:0x059d  */
    /* JADX WARN: Code duplicated, block: B:247:0x059f  */
    /* JADX WARN: Code duplicated, block: B:250:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:251:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:253:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:255:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:256:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:258:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:260:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:261:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:264:0x060b  */
    /* JADX WARN: Code duplicated, block: B:266:0x0613  */
    /* JADX WARN: Code duplicated, block: B:269:0x0623  */
    /* JADX WARN: Code duplicated, block: B:272:0x063e  */
    /* JADX WARN: Code duplicated, block: B:273:0x0640  */
    /* JADX WARN: Code duplicated, block: B:276:0x0657  */
    /* JADX WARN: Code duplicated, block: B:277:0x0659  */
    /* JADX WARN: Code duplicated, block: B:280:0x0665  */
    /* JADX WARN: Code duplicated, block: B:281:0x0667  */
    /* JADX WARN: Code duplicated, block: B:284:0x0678  */
    /* JADX WARN: Code duplicated, block: B:285:0x067a  */
    /* JADX WARN: Code duplicated, block: B:288:0x0687  */
    /* JADX WARN: Code duplicated, block: B:289:0x0689  */
    /* JADX WARN: Code duplicated, block: B:296:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:299:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:303:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:306:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:309:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:313:0x0710  */
    /* JADX WARN: Code duplicated, block: B:315:0x071e  */
    /* JADX WARN: Code duplicated, block: B:316:0x0727  */
    /* JADX WARN: Code duplicated, block: B:318:0x0733  */
    /* JADX WARN: Code duplicated, block: B:319:0x073c  */
    /* JADX WARN: Code duplicated, block: B:323:0x0747  */
    /* JADX WARN: Code duplicated, block: B:329:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x049f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x003f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0194  */
    /* JADX WARN: Code duplicated, block: B:99:0x0199  */
    public w(o oVar, C0282c c0282c, Uri uri) {
        String str;
        int i4;
        String str2;
        int i5;
        String str3;
        String[] strArrSplit;
        boolean z4;
        int i6;
        String[] strArrSplit2;
        k kVar;
        int length;
        char c5;
        f0 f0VarB;
        int i7;
        String str4;
        int i8;
        boolean z5;
        boolean z6;
        boolean z7;
        String str5;
        boolean z8;
        boolean z9;
        String str6;
        boolean z10;
        r rVar;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        String str7;
        byte[] bArrT;
        s sVar;
        int i9;
        int i10;
        boolean z18;
        r rVar2;
        boolean z19;
        int i11;
        boolean z20;
        int i12;
        int i13;
        String[] strArrSplit3;
        boolean z21;
        p pVarK;
        String str8;
        j jVar;
        int i14;
        boolean z22;
        boolean z23;
        int i15;
        String str9;
        Uri uriBuild;
        int i16;
        f0 f0Var = c0282c.f7397i;
        a.h("missing attribute control", f0Var.containsKey("control"));
        C0090o c0090o = new C0090o();
        int i17 = c0282c.f7394e;
        C0281b c0281b = c0282c.f7398j;
        if (i17 > 0) {
            c0090o.f2225h = i17;
        }
        int i18 = c0281b.f7388a;
        String str10 = c0281b.f7389b;
        String strS = k2.a.S(str10);
        strS.getClass();
        switch (strS) {
            case "MPEG4-GENERIC":
            case "MP4A-LATM":
                str = "audio/mp4a-latm";
                c0090o.f2230m = G.n(str);
                i4 = c0281b.f7390c;
                if ("audio".equals(c0282c.f7391a)) {
                    i16 = c0281b.d;
                    if (i16 != -1) {
                        str2 = str;
                    } else {
                        str2 = str;
                        if (str2.equals("audio/ac3")) {
                            i16 = 6;
                        } else {
                            i16 = 1;
                        }
                    }
                    c0090o.f2212F = i4;
                    c0090o.f2211E = i16;
                    i5 = i16;
                } else {
                    str2 = str;
                    i5 = -1;
                }
                str3 = (String) f0Var.get("fmtp");
                if (str3 == null) {
                    f0VarB = f0.f8960q;
                } else {
                    String str11 = X.G.f2730a;
                    strArrSplit = str3.split(" ", 2);
                    if (strArrSplit.length == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    a.h(str3, z4);
                    i6 = 0;
                    strArrSplit2 = strArrSplit[1].split(";\\s?", 0);
                    kVar = new k(4);
                    length = strArrSplit2.length;
                    c5 = 0;
                    while (i6 < length) {
                        String[] strArr = strArrSplit2;
                        String[] strArrSplit4 = strArr[i6].split("=", 2);
                        kVar.g(strArrSplit4[c5], strArrSplit4[1]);
                        i6++;
                        strArrSplit2 = strArr;
                        length = length;
                        c5 = 0;
                    }
                    f0VarB = kVar.b(true);
                }
                switch (str2) {
                    case "audio/mp4a-latm":
                        i7 = i5;
                        str4 = str10;
                        i8 = i4;
                        if (i7 != -1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        a.i(z5);
                        a.h("missing attribute fmtp", !f0VarB.isEmpty());
                        if (str4.equals("MP4A-LATM")) {
                            if (f0VarB.containsKey("cpresent") || !((String) f0VarB.get("cpresent")).equals("0")) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            a.h("Only supports cpresent=0 in AAC audio.", z9);
                            str6 = (String) f0VarB.get("config");
                            a.q(str6, "AAC audio stream must include config fmtp parameter");
                            if (str6.length() % 2 == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            a.m(z10, "Malformat MPEG4 config: %s", str6);
                            byte[] bArrT2 = X.G.t(str6);
                            rVar = new r(bArrT2, bArrT2.length);
                            z7 = true;
                            if (rVar.i(1) == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            a.h("Only supports audio mux version 0.", z11);
                            if (rVar.i(1) == 1) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            a.h("Only supports allStreamsSameTimeFraming.", z12);
                            rVar.t(6);
                            if (rVar.i(4) == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            a.h("Only supports one program.", z13);
                            if (rVar.i(3) == 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            a.h("Only supports one numLayer.", z14);
                            z6 = false;
                            try {
                                C0391a c0391aS = AbstractC0392b.s(rVar, false);
                                c0090o.f2212F = c0391aS.f9291b;
                                c0090o.f2211E = c0391aS.f9292c;
                                c0090o.f2227j = c0391aS.f9290a;
                            } catch (H e5) {
                                throw new IllegalArgumentException(e5);
                            }
                        } else {
                            z6 = false;
                            z7 = true;
                        }
                        str5 = (String) f0VarB.get("profile-level-id");
                        if (str5 == null && str4.equals("MP4A-LATM")) {
                            str5 = "30";
                        }
                        if (str5 != null || str5.isEmpty()) {
                            z8 = z6;
                        } else {
                            z8 = z7;
                        }
                        a.h("missing profile-level-id param", z8);
                        c0090o.f2227j = "mp4a.40." + str5;
                        c0090o.f2232p = I.n(AbstractC0392b.a(i8, i7));
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = uri;
                            } else {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "audio/3gpp":
                    case "audio/amr-wb":
                        str4 = str10;
                        i8 = i4;
                        z7 = true;
                        if (i5 == 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        a.h("Multi channel AMR is not currently supported.", z15);
                        a.h("fmtp parameters must include octet-align.", !f0VarB.isEmpty());
                        a.h("Only octet aligned mode is currently supported.", f0VarB.containsKey("octet-align"));
                        a.h("Interleaving mode is not currently supported.", !f0VarB.containsKey("interleaving"));
                        z6 = false;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "audio/opus":
                        str4 = str10;
                        if (i5 != -1) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        a.i(z16);
                        i8 = i4;
                        if (i8 == 48000) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        a.h("Invalid OPUS clock rate.", z17);
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "video/mp4v-es":
                        str4 = str10;
                        a.i(!f0VarB.isEmpty());
                        str7 = (String) f0VarB.get("config");
                        if (str7 != null) {
                            bArrT = X.G.t(str7);
                            c0090o.f2232p = I.n(bArrT);
                            byte[] bArr = AbstractC0129d.f2757a;
                            sVar = new s(bArrT);
                            i9 = 0;
                            while (true) {
                                i10 = i9 + 3;
                                if (i10 >= bArrT.length) {
                                    z18 = false;
                                } else if (sVar.C() == 1 || (bArrT[i10] & 240) != 32) {
                                    sVar.M(sVar.f2799b - 2);
                                    i9++;
                                } else {
                                    z18 = true;
                                }
                            }
                            a.h("Invalid input: VOL not found.", z18);
                            rVar2 = new r(bArrT, bArrT.length);
                            rVar2.t((i9 + 4) * 8);
                            rVar2.t(1);
                            rVar2.t(8);
                            if (rVar2.h()) {
                                rVar2.t(4);
                                rVar2.t(3);
                            }
                            if (rVar2.i(4) == 15) {
                                rVar2.t(8);
                                rVar2.t(8);
                            }
                            if (rVar2.h()) {
                                rVar2.t(2);
                                rVar2.t(1);
                                if (rVar2.h()) {
                                    rVar2.t(79);
                                }
                            }
                            if (rVar2.i(2) == 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            a.h("Only supports rectangular video object layer shape.", z19);
                            a.i(rVar2.h());
                            i11 = rVar2.i(16);
                            a.i(rVar2.h());
                            if (rVar2.h()) {
                                if (i11 > 0) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                a.i(z20);
                                i13 = 0;
                                for (i12 = i11 - 1; i12 > 0; i12 >>= 1) {
                                    i13++;
                                }
                                rVar2.t(i13);
                            }
                            a.i(rVar2.h());
                            int i19 = rVar2.i(13);
                            a.i(rVar2.h());
                            int i20 = rVar2.i(13);
                            a.i(rVar2.h());
                            rVar2.t(1);
                            Pair pairCreate = Pair.create(Integer.valueOf(i19), Integer.valueOf(i20));
                            c0090o.f2236t = ((Integer) pairCreate.first).intValue();
                            c0090o.u = ((Integer) pairCreate.second).intValue();
                        } else {
                            c0090o.f2236t = 352;
                            c0090o.u = 288;
                        }
                        String str12 = (String) f0VarB.get("profile-level-id");
                        c0090o.f2227j = "mp4v.".concat(str12 == null ? "1" : str12);
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "video/3gpp":
                        str4 = str10;
                        c0090o.f2236t = 352;
                        c0090o.u = 288;
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "video/avc":
                        str4 = str10;
                        a.h("missing attribute fmtp", !f0VarB.isEmpty());
                        a.h("missing sprop parameter", f0VarB.containsKey("sprop-parameter-sets"));
                        String str13 = (String) f0VarB.get("sprop-parameter-sets");
                        str13.getClass();
                        String str14 = X.G.f2730a;
                        strArrSplit3 = str13.split(",", -1);
                        if (strArrSplit3.length == 2) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        a.h("empty sprop value", z21);
                        a0 a0VarO = I.o(a(strArrSplit3[0]), a(strArrSplit3[1]));
                        c0090o.f2232p = a0VarO;
                        byte[] bArr2 = (byte[]) a0VarO.get(0);
                        pVarK = q.k(bArr2, 4, bArr2.length);
                        c0090o.f2239z = pVarK.g;
                        c0090o.u = pVarK.f3063f;
                        c0090o.f2236t = pVarK.f3062e;
                        c0090o.f2209C = new C0082g(pVarK.f3071p, pVarK.f3072q, pVarK.f3073r, null, pVarK.f3064h + 8, pVarK.f3065i + 8);
                        str8 = (String) f0VarB.get("profile-level-id");
                        if (str8 != null) {
                            c0090o.f2227j = "avc1.".concat(str8);
                        } else {
                            c0090o.f2227j = AbstractC0129d.a(pVarK.f3059a, pVarK.f3060b, pVarK.f3061c);
                        }
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "video/hevc":
                        str4 = str10;
                        a.h("missing attribute fmtp", !f0VarB.isEmpty());
                        if (f0VarB.containsKey("sprop-max-don-diff")) {
                            String str15 = (String) f0VarB.get("sprop-max-don-diff");
                            str15.getClass();
                            i14 = Integer.parseInt(str15);
                            if (i14 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            a.g(i14, "non-zero sprop-max-don-diff %s is not supported", z22);
                        }
                        a.h("missing sprop-vps parameter", f0VarB.containsKey("sprop-vps"));
                        String str16 = (String) f0VarB.get("sprop-vps");
                        str16.getClass();
                        a.h("missing sprop-sps parameter", f0VarB.containsKey("sprop-sps"));
                        String str17 = (String) f0VarB.get("sprop-sps");
                        str17.getClass();
                        a.h("missing sprop-pps parameter", f0VarB.containsKey("sprop-pps"));
                        String str18 = (String) f0VarB.get("sprop-pps");
                        str18.getClass();
                        Object[] objArr = {a(str16), a(str17), a(str18)};
                        p091v2.r.b(3, objArr);
                        a0 a0VarH = I.h(3, objArr);
                        c0090o.f2232p = a0VarH;
                        byte[] bArr3 = (byte[]) a0VarH.get(1);
                        m mVarI = q.i(bArr3, 4, bArr3.length, null);
                        c0090o.f2239z = mVarI.f3049i;
                        c0090o.u = mVarI.f3047f;
                        c0090o.f2236t = mVarI.f3046e;
                        c0090o.f2209C = new C0082g(mVarI.f3051k, mVarI.f3052l, mVarI.f3053m, null, mVarI.f3045c + 8, mVarI.d + 8);
                        jVar = mVarI.f3044b;
                        if (jVar != null) {
                            c0090o.f2227j = AbstractC0129d.b(jVar.f3032a, jVar.f3033b, jVar.f3034c, jVar.d, jVar.f3035e, jVar.f3036f);
                        }
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "video/x-vnd.on2.vp8":
                        str4 = str10;
                        c0090o.f2236t = 320;
                        c0090o.u = 240;
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "video/x-vnd.on2.vp9":
                        str4 = str10;
                        c0090o.f2236t = 320;
                        c0090o.u = 240;
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "audio/raw":
                        str4 = str10;
                        if (!str4.equals("L8") || str4.equals("L16")) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        a.i(z23);
                        if (str4.equals("L8")) {
                            i15 = 3;
                        } else {
                            i15 = 268435456;
                        }
                        c0090o.f2213G = i15;
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                    case "audio/ac3":
                    case "audio/g711-alaw":
                    case "audio/g711-mlaw":
                    default:
                        str4 = str10;
                        i8 = i4;
                        z6 = false;
                        z7 = true;
                        a.i(i8 > 0 ? z7 : z6);
                        this.f7492a = new C0290k(new C0091p(c0090o), i18, i8, f0VarB, str4);
                        str9 = (String) f0Var.get("control");
                        uriBuild = Uri.parse(str9);
                        if (!uriBuild.isAbsolute()) {
                            if (!TextUtils.isEmpty(oVar.b("Content-Base"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Base"));
                            } else if (TextUtils.isEmpty(oVar.b("Content-Location"))) {
                                uriBuild = Uri.parse(oVar.b("Content-Location"));
                            } else {
                                uriBuild = uri;
                            }
                            if (!str9.equals("*")) {
                                uriBuild = uriBuild.buildUpon().appendEncodedPath(str9).build();
                            }
                        }
                        this.f7493b = uriBuild;
                        return;
                }
            case "L8":
            case "L16":
                str = "audio/raw";
                c0090o.f2230m = G.n(str);
                i4 = c0281b.f7390c;
                if ("audio".equals(c0282c.f7391a)) {
                    i16 = c0281b.d;
                    if (i16 != -1) {
                        str2 = str;
                    } else {
                        str2 = str;
                        if (str2.equals("audio/ac3")) {
                            i16 = 6;
                        } else {
                            i16 = 1;
                        }
                    }
                    c0090o.f2212F = i4;
                    c0090o.f2211E = i16;
                    i5 = i16;
                } else {
                    str2 = str;
                    i5 = -1;
                }
                str3 = (String) f0Var.get("fmtp");
                if (str3 == null) {
                    f0VarB = f0.f8960q;
                } else {
                    String str19 = X.G.f2730a;
                    strArrSplit = str3.split(" ", 2);
                    if (strArrSplit.length == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    a.h(str3, z4);
                    i6 = 0;
                    strArrSplit2 = strArrSplit[1].split(";\\s?", 0);
                    kVar = new k(4);
                    length = strArrSplit2.length;
                    c5 = 0;
                    while (i6 < length) {
                        String[] strArr2 = strArrSplit2;
                        String[] strArrSplit5 = strArr2[i6].split("=", 2);
                        kVar.g(strArrSplit5[c5], strArrSplit5[1]);
                        i6++;
                        strArrSplit2 = strArr2;
                        length = length;
                        c5 = 0;
                    }
                    f0VarB = kVar.b(true);
                }
                switch (str2) {
                    case -1664118616:
                        if (!str2.equals("video/3gpp")) {
                        }
                        break;
                    case -1662541442:
                        if (!str2.equals("video/hevc")) {
                        }
                        break;
                    case -1606874997:
                        if (!str2.equals("audio/amr-wb")) {
                        }
                        break;
                    case -53558318:
                        if (!str2.equals("audio/mp4a-latm")) {
                        }
                        break;
                    case 187078296:
                        if (!str2.equals("audio/ac3")) {
                        }
                        break;
                    case 187094639:
                        if (!str2.equals("audio/raw")) {
                        }
                        break;
                    case 1187890754:
                        if (!str2.equals("video/mp4v-es")) {
                        }
                        break;
                    case 1331836730:
                        if (!str2.equals("video/avc")) {
                        }
                        break;
                    case 1503095341:
                        if (!str2.equals("audio/3gpp")) {
                        }
                        break;
                    case 1504891608:
                        if (!str2.equals("audio/opus")) {
                        }
                        break;
                    case 1599127256:
                        if (!str2.equals("video/x-vnd.on2.vp8")) {
                        }
                        break;
                    case 1599127257:
                        if (!str2.equals("video/x-vnd.on2.vp9")) {
                        }
                        break;
                    case 1903231877:
                        if (!str2.equals("audio/g711-alaw")) {
                        }
                        break;
                    case 1903589369:
                        if (!str2.equals("audio/g711-mlaw")) {
                        }
                        break;
                    default:
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Unknown Source)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    */
                /*
                    Method dump skipped, instruction units count: 2070
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: p053n0.w.<init>(n0.o, n0.c, android.net.Uri):void");
            }

            public static byte[] a(String str) {
                byte[] bArrDecode = Base64.decode(str, 0);
                byte[] bArr = new byte[bArrDecode.length + 4];
                System.arraycopy(q.f3075a, 0, bArr, 0, 4);
                System.arraycopy(bArrDecode, 0, bArr, 4, bArrDecode.length);
                return bArr;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && w.class == obj.getClass()) {
                    w wVar = (w) obj;
                    if (this.f7492a.equals(wVar.f7492a) && this.f7493b.equals(wVar.f7493b)) {
                        return true;
                    }
                }
                return false;
            }

            public final int hashCode() {
                return this.f7493b.hashCode() + ((this.f7492a.hashCode() + 217) * 31);
            }
        }
