package B2;

import B2.b;
import K.C0027c;
import K.C0033i;
import K.C0036l;
import K.K;
import K.O;
import K.d0;
import K.e0;
import K.j0;
import M.i;
import M.j;
import U3.C0109i;
import U3.C0113m;
import U3.C0118s;
import U3.InterfaceC0119t;
import U3.L;
import U3.X;
import W0.k;
import W0.l;
import X.AbstractC0126a;
import X.G;
import X.InterfaceC0132g;
import X.r;
import X.s;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Handler;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.Pair;
import h3.m;
import h3.n;
import h3.o;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.p;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryThread;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.Inflater;
import p015d0.C0192b;
import p015d0.H;
import p030g3.q;
import p072r0.k0;
import p091v2.I;
import p091v2.a0;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final class b implements n, l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f163m;
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f164o;

    public /* synthetic */ b(int i4, boolean z4) {
        this.f161k = i4;
    }

    public static void k(long j4, HashMap map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j4) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            map.remove(arrayList.get(i4));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x0306  */
    /* JADX WARN: Code duplicated, block: B:87:0x0267  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // W0.l
    public void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        boolean z4;
        W.b bVar;
        int i6;
        int iZ;
        W.b bVar2;
        int iC;
        W.b bVar3;
        a0 a0VarN;
        char c5;
        char c6;
        char c7;
        Rect rect;
        int i7 = 255;
        int i8 = 4;
        char c8 = 0;
        int i9 = 2;
        boolean z5 = true;
        switch (this.f161k) {
            case 8:
                Z0.a aVar = (Z0.a) this.n;
                s sVar = (s) this.f163m;
                s sVar2 = (s) this.f162l;
                sVar2.K(bArr, i4 + i5);
                sVar2.M(i4);
                if (((Inflater) this.f164o) == null) {
                    this.f164o = new Inflater();
                }
                if (G.L(sVar2, sVar, (Inflater) this.f164o)) {
                    sVar2.K(sVar.f2798a, sVar.f2800c);
                }
                aVar.d = 0;
                int[] iArr = aVar.f3274b;
                s sVar3 = aVar.f3273a;
                aVar.f3276e = 0;
                aVar.f3277f = 0;
                aVar.g = 0;
                aVar.f3278h = 0;
                aVar.f3279i = 0;
                sVar3.J(0);
                aVar.f3275c = false;
                ArrayList arrayList = new ArrayList();
                for (int i10 = 3; sVar2.a() >= i10; i10 = 3) {
                    int i11 = sVar2.f2800c;
                    int iZ2 = sVar2.z();
                    int iG = sVar2.G();
                    int i12 = sVar2.f2799b + iG;
                    if (i12 > i11) {
                        sVar2.M(i11);
                        z4 = z5;
                        bVar2 = null;
                    } else {
                        char c9 = 128;
                        if (iZ2 != 128) {
                            switch (iZ2) {
                                case 20:
                                    if (iG % 5 != i9) {
                                        z4 = z5;
                                    } else {
                                        sVar2.N(i9);
                                        Arrays.fill(iArr, 0);
                                        int i13 = iG / 5;
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            int iZ3 = sVar2.z();
                                            char c10 = c9;
                                            double dZ = sVar2.z();
                                            double dZ2 = sVar2.z() - 128;
                                            double dZ3 = sVar2.z() - 128;
                                            iArr[iZ3] = G.j((int) ((dZ3 * 1.772d) + dZ), 0, 255) | (sVar2.z() << 24) | (G.j((int) ((1.402d * dZ2) + dZ), 0, 255) << 16) | (G.j((int) ((dZ - (0.34414d * dZ3)) - (dZ2 * 0.71414d)), 0, 255) << 8);
                                            i14++;
                                            c9 = c10;
                                            i13 = i13;
                                            z5 = true;
                                        }
                                        z4 = z5;
                                        aVar.f3275c = z4;
                                    }
                                    break;
                                case 21:
                                    if (iG >= 4) {
                                        sVar2.N(3);
                                        int i15 = iG - 4;
                                        if ((128 & sVar2.z()) != 0 ? z5 : false) {
                                            if (i15 >= 7 && (iC = sVar2.C()) >= 4) {
                                                aVar.f3278h = sVar2.G();
                                                aVar.f3279i = sVar2.G();
                                                sVar3.J(iC - 4);
                                                i15 = iG - 11;
                                            }
                                        }
                                        int i16 = sVar3.f2799b;
                                        int i17 = sVar3.f2800c;
                                        if (i16 < i17 && i15 > 0) {
                                            int iMin = Math.min(i15, i17 - i16);
                                            sVar2.k(sVar3.f2798a, i16, iMin);
                                            sVar3.M(i16 + iMin);
                                        }
                                    }
                                    z4 = z5;
                                    break;
                                case 22:
                                    if (iG >= 19) {
                                        aVar.d = sVar2.G();
                                        aVar.f3276e = sVar2.G();
                                        sVar2.N(11);
                                        aVar.f3277f = sVar2.G();
                                        aVar.g = sVar2.G();
                                    }
                                    z4 = z5;
                                    break;
                                default:
                                    z4 = z5;
                                    break;
                            }
                            bVar = null;
                        } else {
                            z4 = z5;
                            if (aVar.d == 0 || aVar.f3276e == 0 || aVar.f3278h == 0 || aVar.f3279i == 0 || (i6 = sVar3.f2800c) == 0 || sVar3.f2799b != i6 || !aVar.f3275c) {
                                bVar = null;
                            } else {
                                sVar3.M(0);
                                int i18 = aVar.f3278h * aVar.f3279i;
                                int[] iArr2 = new int[i18];
                                int i19 = 0;
                                while (i19 < i18) {
                                    int iZ4 = sVar3.z();
                                    if (iZ4 != 0) {
                                        iZ = i19 + 1;
                                        iArr2[i19] = iArr[iZ4];
                                    } else {
                                        int iZ5 = sVar3.z();
                                        if (iZ5 != 0) {
                                            iZ = ((iZ5 & 64) == 0 ? iZ5 & 63 : ((iZ5 & 63) << 8) | sVar3.z()) + i19;
                                            Arrays.fill(iArr2, i19, iZ, (iZ5 & 128) == 0 ? iArr[0] : iArr[sVar3.z()]);
                                        }
                                    }
                                    i19 = iZ;
                                }
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, aVar.f3278h, aVar.f3279i, Bitmap.Config.ARGB_8888);
                                float f3 = aVar.f3277f;
                                float f5 = aVar.d;
                                float f6 = f3 / f5;
                                float f7 = aVar.g;
                                float f8 = aVar.f3276e;
                                bVar = new W.b(null, null, null, bitmapCreateBitmap, f7 / f8, 0, 0, f6, 0, Integer.MIN_VALUE, -3.4028235E38f, aVar.f3278h / f5, aVar.f3279i / f8, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                            }
                            aVar.d = 0;
                            aVar.f3276e = 0;
                            aVar.f3277f = 0;
                            aVar.g = 0;
                            aVar.f3278h = 0;
                            aVar.f3279i = 0;
                            sVar3.J(0);
                            aVar.f3275c = false;
                        }
                        sVar2.M(i12);
                        bVar2 = bVar;
                    }
                    if (bVar2 != null) {
                        arrayList.add(bVar2);
                    }
                    z5 = z4;
                    i9 = 2;
                }
                interfaceC0132g.accept(new W0.a(-9223372036854775807L, -9223372036854775807L, arrayList));
                break;
            default:
                s sVar4 = (s) this.f162l;
                sVar4.K(bArr, i4 + i5);
                sVar4.M(i4);
                s sVar5 = (s) this.f163m;
                e1.a aVar2 = (e1.a) this.n;
                if (((Inflater) this.f164o) == null) {
                    this.f164o = new Inflater();
                }
                if (G.L(sVar4, sVar5, (Inflater) this.f164o)) {
                    sVar4.K(sVar5.f2798a, sVar5.f2800c);
                }
                aVar2.f5136c = false;
                aVar2.g = null;
                aVar2.f5139h = -1;
                aVar2.f5140i = -1;
                int iA = sVar4.a();
                if (iA < 2 || sVar4.G() != iA) {
                    bVar3 = null;
                } else {
                    if (aVar2.d == null) {
                        AbstractC0126a.s("VobsubParser", "Skipping SPU (no palette)");
                    } else {
                        if (aVar2.f5135b) {
                            int i20 = sVar4.f2799b - 2;
                            sVar4.M(sVar4.G() + i20);
                            while (true) {
                                if (sVar4.a() < i8) {
                                    c5 = c8;
                                    c6 = c5;
                                } else {
                                    int i21 = sVar4.f2799b;
                                    sVar4.N(2);
                                    int iG2 = sVar4.G() + i20;
                                    c5 = (iG2 == i21 || iG2 >= sVar4.f2800c) ? c8 : (char) 1;
                                    int i22 = c5 != 0 ? iG2 : sVar4.f2800c;
                                    char c11 = 1;
                                    while (sVar4.f2799b < i22 && c11 != 0) {
                                        int[] iArr3 = aVar2.f5134a;
                                        char c12 = c8;
                                        int iZ6 = sVar4.z();
                                        if (iZ6 != i7) {
                                            switch (iZ6) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                    c7 = 1;
                                                    break;
                                                case 3:
                                                    if (sVar4.a() < 2) {
                                                        AbstractC0126a.s("VobsubParser", "Incomplete color command");
                                                        c7 = c12;
                                                    } else {
                                                        int iZ7 = sVar4.z();
                                                        int iZ8 = sVar4.z();
                                                        iArr3[3] = e1.a.a(aVar2.d, iZ7 >> 4);
                                                        iArr3[2] = e1.a.a(aVar2.d, iZ7 & 15);
                                                        iArr3[1] = e1.a.a(aVar2.d, iZ8 >> 4);
                                                        iArr3[c12] = e1.a.a(aVar2.d, iZ8 & 15);
                                                        aVar2.f5136c = true;
                                                        c7 = 1;
                                                    }
                                                    break;
                                                case 4:
                                                    if (sVar4.a() < 2) {
                                                        AbstractC0126a.s("VobsubParser", "Incomplete alpha command");
                                                    } else if (aVar2.f5136c) {
                                                        int iZ9 = sVar4.z();
                                                        int iZ10 = sVar4.z();
                                                        iArr3[3] = e1.a.c(iArr3[3], iZ9 >> 4);
                                                        iArr3[2] = e1.a.c(iArr3[2], iZ9 & 15);
                                                        iArr3[1] = e1.a.c(iArr3[1], iZ10 >> 4);
                                                        iArr3[c12] = e1.a.c(iArr3[c12], iZ10 & 15);
                                                        c7 = 1;
                                                    } else {
                                                        AbstractC0126a.s("VobsubParser", "Ignoring alpha command before color command");
                                                    }
                                                    c7 = c12;
                                                    break;
                                                case j.STRING_FIELD_NUMBER /* 5 */:
                                                    if (sVar4.a() < 6) {
                                                        AbstractC0126a.s("VobsubParser", "Incomplete area command");
                                                        c7 = c12;
                                                    } else {
                                                        int iZ11 = sVar4.z();
                                                        int iZ12 = sVar4.z();
                                                        int i23 = (iZ11 << i8) | (iZ12 >> 4);
                                                        int iZ13 = ((iZ12 & 15) << 8) | sVar4.z();
                                                        int iZ14 = sVar4.z();
                                                        int iZ15 = sVar4.z();
                                                        aVar2.g = new Rect(i23, (iZ14 << 4) | (iZ15 >> 4), iZ13 + 1, (((iZ15 & 15) << 8) | sVar4.z()) + 1);
                                                        c7 = 1;
                                                    }
                                                    break;
                                                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                    if (sVar4.a() < i8) {
                                                        AbstractC0126a.s("VobsubParser", "Incomplete offsets command");
                                                        c7 = c12;
                                                    } else {
                                                        aVar2.f5139h = sVar4.G();
                                                        aVar2.f5140i = sVar4.G();
                                                        c7 = 1;
                                                    }
                                                    break;
                                                default:
                                                    A2.j.s("Unrecognized command: ", iZ6, "VobsubParser");
                                                    c7 = c12;
                                                    break;
                                            }
                                        } else {
                                            c7 = c12;
                                        }
                                        c8 = c12;
                                        i7 = 255;
                                        i8 = 4;
                                        c11 = c7;
                                    }
                                    c6 = c8;
                                    if (c5 != 0) {
                                        sVar4.M(iG2);
                                    }
                                }
                                if (c5 != 0) {
                                    i7 = 255;
                                    i8 = 4;
                                    c8 = 0;
                                }
                            }
                        } else {
                            AbstractC0126a.s("VobsubParser", "Skipping SPU (no plane)");
                        }
                        if (aVar2.d != null || !aVar2.f5135b || !aVar2.f5136c || (rect = aVar2.g) == null || aVar2.f5139h == -1 || aVar2.f5140i == -1 || rect.width() < 2 || aVar2.g.height() < 2) {
                            bVar3 = null;
                        } else {
                            Rect rect2 = aVar2.g;
                            int[] iArr4 = new int[rect2.height() * rect2.width()];
                            r rVar = new r();
                            sVar4.M(aVar2.f5139h);
                            rVar.o(sVar4);
                            aVar2.b(rVar, true, rect2, iArr4);
                            sVar4.M(aVar2.f5140i);
                            rVar.o(sVar4);
                            aVar2.b(rVar, c6, rect2, iArr4);
                            bVar3 = new W.b(null, null, null, Bitmap.createBitmap(iArr4, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / aVar2.f5138f, 0, 0, rect2.left / aVar2.f5137e, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / aVar2.f5137e, rect2.height() / aVar2.f5138f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                        }
                    }
                    c6 = 0;
                    if (aVar2.d != null) {
                        bVar3 = null;
                    } else {
                        bVar3 = null;
                    }
                }
                if (bVar3 != null) {
                    a0VarN = I.n(bVar3);
                } else {
                    p091v2.G g = I.f8912l;
                    a0VarN = a0.f8942o;
                }
                interfaceC0132g.accept(new W0.a(-9223372036854775807L, 5000000L, a0VarN));
                break;
        }
    }

    @Override // W0.l
    public int c() {
        switch (this.f161k) {
        }
        return 2;
    }

    public ArrayList d(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.f162l;
        k(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.f163m;
        k(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            p024f0.b bVar = (p024f0.b) list.get(i4);
            if (!map.containsKey(bVar.f5251b) && !map2.containsKey(Integer.valueOf(bVar.f5252c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public SpannableString e() {
        if (((String) this.f162l) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f162l);
        List<io.flutter.view.r> list = (List) this.f163m;
        if (list != null) {
            for (io.flutter.view.r rVar : list) {
                int iA = i.a(rVar.f6531c);
                if (iA == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), rVar.f6529a, rVar.f6530b, 0);
                } else if (iA == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((p) rVar).d)), rVar.f6529a, rVar.f6530b, 0);
                }
            }
        }
        String str = (String) this.f164o;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.f164o), 0, ((String) this.f162l).length(), 0);
        }
        String str2 = (String) this.n;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.n)), 0, ((String) this.f162l).length(), 0);
        }
        return spannableString;
    }

    public void f(g gVar, String str, M2.f fVar) {
        T2.d dVar = gVar.f181h;
        try {
            J2.c cVar = gVar.g;
            if (cVar != null) {
                cVar.b();
            }
        } catch (Exception unused) {
        } finally {
            dVar.x();
            gVar.g = null;
        }
        C1.i iVar = gVar.f177b;
        if (iVar != null) {
            iVar.b0(null);
        }
        gVar.f177b = null;
        C1.i iVar2 = gVar.d;
        if (iVar2 != null) {
            iVar2.b0(null);
        }
        gVar.d = null;
        ((ConcurrentHashMap) this.f164o).remove(str);
        if (fVar != null) {
            fVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object g(B3.c cVar) {
        C0033i c0033i;
        b bVar;
        C0027c c0027c;
        O o4 = (O) this.f164o;
        if (cVar instanceof C0033i) {
            c0033i = (C0033i) cVar;
            int i4 = c0033i.f811q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0033i.f811q = i4 - Integer.MIN_VALUE;
            } else {
                c0033i = new C0033i(this, cVar);
            }
        } else {
            c0033i = new C0033i(this, cVar);
        }
        Object objF = c0033i.f809o;
        A3.a aVar = A3.a.f67k;
        int i5 = c0033i.f811q;
        if (i5 == 0) {
            p095w1.g.n(objF);
            List list = (List) this.n;
            if (list == null || list.isEmpty()) {
                c0033i.n = this;
                c0033i.f811q = 1;
                objF = O.f(o4, false, c0033i);
                if (objF != aVar) {
                    bVar = this;
                    c0027c = (C0027c) objF;
                }
            } else {
                j0 j0VarG = o4.g();
                C0036l c0036l = new C0036l(o4, this, null);
                c0033i.n = this;
                c0033i.f811q = 2;
                objF = j0VarG.b(c0036l, c0033i);
                if (objF != aVar) {
                    bVar = this;
                    c0027c = (C0027c) objF;
                }
            }
            return aVar;
        }
        if (i5 == 1) {
            bVar = c0033i.n;
            p095w1.g.n(objF);
            c0027c = (C0027c) objF;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = c0033i.n;
            p095w1.g.n(objF);
            c0027c = (C0027c) objF;
        }
        ((O) bVar.f164o).f736h.p(c0027c);
        return h.f9088a;
    }

    public File h(Context context) {
        ((L1.g) this.f163m).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public void i(String str, Object... objArr) {
        String str2 = String.format(Locale.US, str, objArr);
        if (((A0.a) this.f164o) != null) {
            FlutterJNI.lambda$loadLibrary$0(str2);
        }
    }

    public void j() {
        synchronized (this.f164o) {
            while (((PriorityQueue) this.f163m).size() + ((PriorityQueue) this.f162l).size() >= 120 && !((PriorityQueue) this.f162l).isEmpty()) {
                try {
                    ((V1.b) ((PriorityQueue) this.f162l).poll()).f2495b.recycle();
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (((PriorityQueue) this.f163m).size() + ((PriorityQueue) this.f162l).size() >= 120 && !((PriorityQueue) this.f163m).isEmpty()) {
                ((V1.b) ((PriorityQueue) this.f163m).poll()).f2495b.recycle();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(B3.c cVar) throws Throwable {
        d0 d0Var;
        b bVar;
        c4.a aVar;
        c4.a aVar2;
        Throwable th;
        b bVar2;
        if (cVar instanceof d0) {
            d0Var = (d0) cVar;
            int i4 = d0Var.f785r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d0Var.f785r = i4 - Integer.MIN_VALUE;
            } else {
                d0Var = new d0(this, cVar);
            }
        } else {
            d0Var = new d0(this, cVar);
        }
        Object obj = d0Var.f783p;
        A3.a aVar3 = A3.a.f67k;
        int i5 = d0Var.f785r;
        h hVar = h.f9088a;
        try {
            if (i5 == 0) {
                p095w1.g.n(obj);
                C0113m c0113m = (C0113m) this.f163m;
                c0113m.getClass();
                if (!(X.f2365k.get(c0113m) instanceof L)) {
                    return hVar;
                }
                c4.c cVar2 = (c4.c) this.f162l;
                d0Var.n = this;
                d0Var.f782o = cVar2;
                d0Var.f785r = 1;
                if (cVar2.c(d0Var) != aVar3) {
                    bVar = this;
                    aVar = cVar2;
                }
                return aVar3;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = d0Var.f782o;
                bVar2 = d0Var.n;
                try {
                    p095w1.g.n(obj);
                    aVar2 = aVar2;
                    ((C0113m) bVar2.f163m).F(hVar);
                    ((c4.c) aVar2).e(null);
                    return hVar;
                } catch (Throwable th2) {
                    th = th2;
                    ((c4.c) aVar2).e(null);
                    throw th;
                }
            }
            c4.a aVar4 = d0Var.f782o;
            bVar = d0Var.n;
            p095w1.g.n(obj);
            aVar = aVar4;
            C0113m c0113m2 = (C0113m) bVar.f163m;
            c0113m2.getClass();
            if (!(X.f2365k.get(c0113m2) instanceof L)) {
                ((c4.c) aVar).e(null);
                return hVar;
            }
            d0Var.n = bVar;
            d0Var.f782o = aVar;
            d0Var.f785r = 2;
            if (bVar.g(d0Var) != aVar3) {
                aVar2 = aVar;
                bVar2 = bVar;
                ((C0113m) bVar2.f163m).F(hVar);
                ((c4.c) aVar2).e(null);
                return hVar;
            }
            return aVar3;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((c4.c) aVar2).e(null);
            throw th;
        }
    }

    public p024f0.b m(List list) {
        p024f0.b bVar;
        HashMap map = (HashMap) this.n;
        ArrayList arrayListD = d(list);
        if (arrayListD.size() < 2) {
            return (p024f0.b) p091v2.r.i(arrayListD, null);
        }
        Collections.sort(arrayListD, new B.c(2));
        ArrayList arrayList = new ArrayList();
        int i4 = ((p024f0.b) arrayListD.get(0)).f5252c;
        for (int i5 = 0; i5 < arrayListD.size(); i5++) {
            p024f0.b bVar2 = (p024f0.b) arrayListD.get(i5);
            if (i4 != bVar2.f5252c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (p024f0.b) arrayListD.get(0);
            }
            arrayList.add(new Pair(bVar2.f5251b, Integer.valueOf(bVar2.d)));
        }
        p024f0.b bVar3 = (p024f0.b) map.get(arrayList);
        if (bVar3 != null) {
            return bVar3;
        }
        List listSubList = arrayListD.subList(0, arrayList.size());
        int i6 = 0;
        for (int i7 = 0; i7 < listSubList.size(); i7++) {
            i6 += ((p024f0.b) listSubList.get(i7)).d;
        }
        int iNextInt = ((Random) this.f164o).nextInt(i6);
        int i8 = 0;
        for (int i9 = 0; i9 < listSubList.size(); i9++) {
            bVar = (p024f0.b) listSubList.get(i9);
            i8 += bVar.d;
            if (iNextInt < i8) {
                map.put(arrayList, bVar);
                return bVar;
            }
        }
        bVar = (p024f0.b) p091v2.r.j(listSubList);
        map.put(arrayList, bVar);
        return bVar;
    }

    public void n(Object obj, h3.c cVar) {
        ((h3.f) this.f163m).f((String) this.f162l, ((h3.l) this.n).a(obj), cVar == null ? null : new h3.a(0, this, cVar));
    }

    public void o(h3.b bVar) {
        String str = (String) this.f162l;
        h3.f fVar = (h3.f) this.f163m;
        L1.g gVar = (L1.g) this.f164o;
        if (gVar != null) {
            fVar.e(str, bVar != null ? new p017d2.j(20, this, bVar) : null, gVar);
        } else {
            fVar.b(str, bVar != null ? new p017d2.j(20, this, bVar) : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172  */
    /* JADX WARN: Code duplicated, block: B:76:0x0175  */
    /* JADX WARN: Code duplicated, block: B:77:0x0178  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h3.n
    public void onMethodCall(m mVar, o oVar) throws Exception {
        String str;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f164o;
        Context context = (Context) this.n;
        K3.i.e(mVar, "call");
        String str2 = mVar.f5976a;
        String str3 = (String) mVar.a("recorderId");
        String str4 = null;
        if (str3 == null || str3.length() == 0) {
            ((M2.f) oVar).b("record", "Call missing mandatory parameter recorderId.", null);
            return;
        }
        if (K3.i.a(str2, "create")) {
            try {
                concurrentHashMap.put(str3, new g(context, str3, (h3.f) this.f163m));
                ((M2.f) oVar).c(null);
                return;
            } catch (Exception e5) {
                ((M2.f) oVar).b("record", "Cannot create recorder.", e5.getMessage());
                return;
            }
        }
        g gVar = (g) concurrentHashMap.get(str3);
        if (gVar == null) {
            ((M2.f) oVar).b("record", "Recorder has not yet been created or has already been disposed.", null);
            return;
        }
        if (str2 != null) {
            boolean z4 = true;
            boolean z5 = false;
            switch (str2.hashCode()) {
                case -2122989593:
                    if (str2.equals("isRecording")) {
                        J2.c cVar = gVar.g;
                        ((M2.f) oVar).c(Boolean.valueOf(cVar != null ? cVar.isRecording() : false));
                        return;
                    }
                    break;
                case -1866158462:
                    if (str2.equals("startStream")) {
                        I2.c cVarS = k2.a.s(mVar, context);
                        if (cVarS.f616i) {
                            throw new Exception("Cannot stream audio while using the legacy recorder");
                        }
                        gVar.c(cVarS, (M2.f) oVar);
                        return;
                    }
                    break;
                case -1367724422:
                    if (str2.equals("cancel")) {
                        try {
                            J2.c cVar2 = gVar.g;
                            if (cVar2 != null) {
                                cVar2.cancel();
                            }
                            ((M2.f) oVar).c(null);
                            break;
                        } catch (Exception e6) {
                            ((M2.f) oVar).b("record", e6.getMessage(), e6.getCause());
                        }
                        gVar.f181h.x();
                        return;
                    }
                    break;
                case -934426579:
                    if (str2.equals("resume")) {
                        try {
                            J2.c cVar3 = gVar.g;
                            if (cVar3 != null) {
                                cVar3.resume();
                            }
                            ((M2.f) oVar).c(null);
                            return;
                        } catch (Exception e7) {
                            ((M2.f) oVar).b("record", e7.getMessage(), e7.getCause());
                            return;
                        }
                    }
                    break;
                case -321287432:
                    if (str2.equals("isPaused")) {
                        J2.c cVar4 = gVar.g;
                        ((M2.f) oVar).c(Boolean.valueOf(cVar4 != null ? cVar4.e() : false));
                        return;
                    }
                    break;
                case 3540994:
                    if (str2.equals("stop")) {
                        try {
                            J2.c cVar5 = gVar.g;
                            if (cVar5 == null) {
                                ((M2.f) oVar).c(null);
                            } else {
                                cVar5.f(new d(z5 ? 1 : 0, (M2.f) oVar));
                            }
                            return;
                        } catch (Exception e8) {
                            ((M2.f) oVar).b("record", e8.getMessage(), e8.getCause());
                            return;
                        }
                    }
                    break;
                case 106440182:
                    if (str2.equals("pause")) {
                        try {
                            J2.c cVar6 = gVar.g;
                            if (cVar6 != null) {
                                cVar6.pause();
                            }
                            ((M2.f) oVar).c(null);
                            return;
                        } catch (Exception e9) {
                            ((M2.f) oVar).b("record", e9.getMessage(), e9.getCause());
                            return;
                        }
                    }
                    break;
                case 109757538:
                    if (str2.equals("start")) {
                        gVar.c(k2.a.s(mVar, context), (M2.f) oVar);
                        return;
                    }
                    break;
                case 115944508:
                    if (str2.equals("isEncoderSupported")) {
                        String str5 = (String) mVar.a("encoder");
                        L1.g gVar2 = I2.a.f601l;
                        if (K3.i.a(str5, "aacLc") || K3.i.a(str5, "aacEld") || K3.i.a(str5, "aacHe")) {
                            str4 = "audio/mp4a-latm";
                        } else if (K3.i.a(str5, "amrNb")) {
                            str4 = "audio/3gpp";
                        } else if (K3.i.a(str5, "amrWb")) {
                            str4 = "audio/amr-wb";
                        } else if (K3.i.a(str5, "wav") || K3.i.a(str5, "pcm16bits")) {
                            str4 = "audio/raw";
                        } else if (K3.i.a(str5, "opus")) {
                            str4 = "audio/opus";
                        } else if (K3.i.a(str5, "flac")) {
                            str4 = "audio/flac";
                        }
                        if (str4 == null) {
                            z4 = false;
                        } else if (!str4.equals("audio/raw")) {
                            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                            K3.i.d(codecInfos, "getCodecInfos(...)");
                            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                                if (mediaCodecInfo.isEncoder()) {
                                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                    K3.i.d(supportedTypes, "getSupportedTypes(...)");
                                    for (String str6 : supportedTypes) {
                                        if (!T3.o.U(str6, str4)) {
                                        }
                                    }
                                }
                            }
                            z4 = false;
                        }
                        ((M2.f) oVar).c(Boolean.valueOf(z4));
                        return;
                    }
                    break;
                case 171850761:
                    if (str2.equals("hasPermission")) {
                        Boolean bool = (Boolean) mVar.a(SentryBaseEvent.JsonKeys.REQUEST);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                        C2.a aVar = (C2.a) this.f162l;
                        M2.f fVar = (M2.f) oVar;
                        a aVar2 = new a(fVar);
                        Activity activity = aVar.f223l;
                        if (activity == null) {
                            fVar.c(Boolean.FALSE);
                            return;
                        }
                        z4 = k2.a.h(activity, "android.permission.RECORD_AUDIO") == 0;
                        if (z4 || !zBooleanValue) {
                            fVar.c(Boolean.valueOf(z4));
                            return;
                        }
                        aVar.f222k = aVar2;
                        Activity activity2 = aVar.f223l;
                        K3.i.b(activity2);
                        k2.a.E(activity2, new String[]{"android.permission.RECORD_AUDIO"}, 1001);
                        return;
                    }
                    break;
                case 806845809:
                    if (str2.equals("listInputDevices")) {
                        K3.i.e(context, "context");
                        Object systemService = context.getSystemService("audio");
                        K3.i.c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                        AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(1);
                        K3.i.b(devices);
                        List listQ = p100x3.f.q(devices);
                        ArrayList<AudioDeviceInfo> arrayList = new ArrayList();
                        for (Object obj : listQ) {
                            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                            if (audioDeviceInfo.isSource() && audioDeviceInfo.getType() != 18 && audioDeviceInfo.getType() != 25 && audioDeviceInfo.getType() != 28) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(p100x3.i.p(arrayList));
                        for (AudioDeviceInfo audioDeviceInfo2 : arrayList) {
                            p097w3.c cVar7 = new p097w3.c("id", String.valueOf(audioDeviceInfo2.getId()));
                            p097w3.c cVar8 = new p097w3.c("label", audioDeviceInfo2.getProductName());
                            int type = audioDeviceInfo2.getType();
                            if (type == 3) {
                                str = "wiredHeadset";
                            } else if (type == 15) {
                                str = "builtIn";
                            } else if (type == 19) {
                                str = "lineIn";
                            } else if (type == 22) {
                                str = "usb";
                            } else if (type == 26 || type == 27) {
                                str = "bluetoothLe";
                            } else if (type == 29) {
                                str = "hdmi";
                            } else if (type != 30) {
                                switch (type) {
                                    case j.STRING_FIELD_NUMBER /* 5 */:
                                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        str = "lineIn";
                                        break;
                                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        str = "bluetoothSco";
                                        break;
                                    case 8:
                                        str = "bluetoothA2dp";
                                        break;
                                    case 9:
                                    case 10:
                                        str = "hdmi";
                                        break;
                                    case 11:
                                    case 12:
                                        str = "usb";
                                        break;
                                    default:
                                        str = "unknown";
                                        break;
                                }
                            } else {
                                str = "bluetoothLe";
                            }
                            p097w3.c cVar9 = new p097w3.c("type", str);
                            int[] sampleRates = audioDeviceInfo2.getSampleRates();
                            K3.i.d(sampleRates, "getSampleRates(...)");
                            arrayList2.add(p100x3.r.q(cVar7, cVar8, cVar9, new p097w3.c("sampleRates", p100x3.f.y(sampleRates))));
                        }
                        ((M2.f) oVar).c(arrayList2);
                        return;
                    }
                    break;
                case 1262423501:
                    if (str2.equals("getAmplitude")) {
                        J2.c cVar10 = gVar.g;
                        if (cVar10 == null) {
                            ((M2.f) oVar).c(null);
                            return;
                        }
                        List listC = cVar10.c();
                        HashMap map = new HashMap();
                        map.put(SentryThread.JsonKeys.CURRENT, listC.get(0));
                        map.put("max", listC.get(1));
                        ((M2.f) oVar).c(map);
                        return;
                    }
                    break;
                case 1671767583:
                    if (str2.equals("dispose")) {
                        f(gVar, str3, (M2.f) oVar);
                        return;
                    }
                    break;
            }
        }
        ((M2.f) oVar).a();
    }

    public b(C2.a aVar, h3.f fVar, Context context) {
        this.f161k = 0;
        K3.i.e(fVar, "messenger");
        K3.i.e(context, "appContext");
        this.f162l = aVar;
        this.f163m = fVar;
        this.n = context;
        this.f164o = new ConcurrentHashMap();
    }

    public b(InterfaceC0119t interfaceC0119t, K k4, K.L l3) {
        this.f161k = 2;
        this.f162l = interfaceC0119t;
        this.f163m = l3;
        this.n = W3.j.a(Integer.MAX_VALUE, null, 6);
        this.f164o = new C1.l(4);
        U3.O o4 = (U3.O) interfaceC0119t.e().c(C0118s.f2397l);
        if (o4 != null) {
            ((X) o4).D(true, new C0109i(1, new e0(k4, this)));
        }
    }

    public b(int i4) {
        this.f161k = i4;
        switch (i4) {
            case j.STRING_FIELD_NUMBER /* 5 */:
                this.f164o = new Object();
                R1.d dVar = new R1.d(0);
                this.f163m = new PriorityQueue(120, dVar);
                this.f162l = new PriorityQueue(120, dVar);
                this.n = new ArrayList();
                break;
            case 8:
                this.f162l = new s();
                this.f163m = new s();
                this.n = new Z0.a();
                break;
            case 11:
                Random random = new Random();
                this.n = new HashMap();
                this.f164o = random;
                this.f162l = new HashMap();
                this.f163m = new HashMap();
                break;
            default:
                L1.g gVar = new L1.g();
                p008b2.g gVar2 = new p008b2.g(12);
                this.f162l = new HashSet();
                this.f163m = gVar;
                this.n = gVar2;
                break;
        }
    }

    public b(List list) {
        int i4;
        this.f161k = 12;
        this.f162l = new s();
        this.f163m = new s();
        e1.a aVar = new e1.a();
        this.n = aVar;
        String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = G.f2730a;
        for (String str2 : strTrim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] strArrSplit = str2.substring(9).split(",", -1);
                aVar.d = new int[strArrSplit.length];
                for (int i5 = 0; i5 < strArrSplit.length; i5++) {
                    int[] iArr = aVar.d;
                    try {
                        i4 = Integer.parseInt(strArrSplit[i5].trim(), 16);
                    } catch (RuntimeException e5) {
                        AbstractC0126a.t("VobsubParser", "Parsing color failed", e5);
                        i4 = 0;
                    }
                    iArr[i5] = i4;
                }
            } else if (str2.startsWith("size: ")) {
                String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    AbstractC0126a.s("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        aVar.f5137e = Integer.parseInt(strArrSplit2[0]);
                        aVar.f5138f = Integer.parseInt(strArrSplit2[1]);
                        aVar.f5135b = true;
                    } catch (RuntimeException e6) {
                        AbstractC0126a.t("VobsubParser", "Parsing IDX failed", e6);
                    }
                }
            }
        }
    }

    public b(h3.f fVar, String str, h3.l lVar, L1.g gVar) {
        this.f161k = 14;
        this.f163m = fVar;
        this.f162l = str;
        this.n = lVar;
        this.f164o = gVar;
    }

    public b(Typeface typeface, P.b bVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        this.f161k = 3;
        this.f164o = typeface;
        this.f162l = bVar;
        this.n = new O.s(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i8 = iA + bVar.f322a;
            i4 = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i8) + i8);
        } else {
            i4 = 0;
        }
        this.f163m = new char[i4 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i9 = iA2 + bVar.f322a;
            i5 = ((ByteBuffer) bVar.d).getInt(((ByteBuffer) bVar.d).getInt(i9) + i9);
        } else {
            i5 = 0;
        }
        for (int i10 = 0; i10 < i5; i10++) {
            O.o oVar = new O.o(this, i10);
            P.a aVarB = oVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarB.d).getInt(iA3 + aVarB.f322a) : 0, (char[]) this.f163m, i10 * 2);
            P.a aVarB2 = oVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i11 = iA4 + aVarB2.f322a;
                i6 = ((ByteBuffer) aVarB2.d).getInt(((ByteBuffer) aVarB2.d).getInt(i11) + i11);
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                O.s sVar = (O.s) this.n;
                P.a aVarB3 = oVar.b();
                int iA5 = aVarB3.a(16);
                if (iA5 != 0) {
                    int i12 = iA5 + aVarB3.f322a;
                    i7 = ((ByteBuffer) aVarB3.d).getInt(((ByteBuffer) aVarB3.d).getInt(i12) + i12);
                } else {
                    i7 = 0;
                }
                sVar.a(oVar, 0, i7 - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public b(Context context) {
        this.f161k = 10;
        this.n = context != null ? context.getApplicationContext() : null;
        this.f163m = H.f4771a;
        if (context == null) {
            this.f164o = C0192b.f4813c;
        }
    }

    public b(a0 a0Var, Y.k kVar, Y.k kVar2, Y.k kVar3) {
        Object objJ;
        this.f161k = 7;
        if (a0Var != null) {
            objJ = I.j(a0Var);
        } else {
            p091v2.G g = I.f8912l;
            objJ = a0.f8942o;
        }
        this.f162l = objJ;
        this.f163m = kVar;
        this.n = kVar2;
        this.f164o = kVar3;
    }

    public b(O o4, List list) {
        this.f161k = 1;
        this.f164o = o4;
        this.f162l = new c4.c();
        C0113m c0113m = new C0113m(true);
        c0113m.C(null);
        this.f163m = c0113m;
        this.n = p100x3.g.B(list);
    }

    public b(AudioTrack audioTrack, p004a3.b bVar) {
        this.f161k = 9;
        this.f162l = audioTrack;
        this.f163m = bVar;
        Handler handlerO = G.o(null);
        this.n = handlerO;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: d0.u
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                b bVar2 = this.f4884a;
                if (((u) bVar2.f164o) == null) {
                    return;
                }
                AbstractC0126a.g().execute(new G2.b(25, bVar2, audioRouting));
            }
        };
        this.f164o = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerO);
    }

    public b(String str, String[] strArr, String str2, q qVar) {
        this.f161k = 13;
        this.f162l = str;
        this.f163m = strArr;
        this.f164o = str2;
        this.n = qVar;
    }

    public b(k0 k0Var, boolean[] zArr) {
        this.f161k = 16;
        this.f162l = k0Var;
        this.f163m = zArr;
        int i4 = k0Var.f8260a;
        this.n = new boolean[i4];
        this.f164o = new boolean[i4];
    }
}
