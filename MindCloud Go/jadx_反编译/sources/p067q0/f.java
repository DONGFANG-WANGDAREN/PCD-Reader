package p067q0;

import F0.d;
import U.C0090o;
import U.C0091p;
import U.H;
import X.AbstractC0129d;
import X.G;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0091p f8001e;

    public static ArrayList m(String str) {
        byte[][] bArr;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            byte[] bArrT = G.t(str);
            byte[] bArr2 = AbstractC0129d.f2757a;
            if (bArrT.length > 4) {
                int i4 = 0;
                while (true) {
                    byte[] bArr3 = AbstractC0129d.f2757a;
                    if (i4 >= 4) {
                        ArrayList arrayList2 = new ArrayList();
                        int i5 = 0;
                        do {
                            arrayList2.add(Integer.valueOf(i5));
                            i5 += 4;
                            int length = bArrT.length - 4;
                            while (true) {
                                if (i5 > length) {
                                    i5 = -1;
                                    break;
                                }
                                if (bArrT.length - i5 > 4) {
                                    int i6 = 0;
                                    while (true) {
                                        byte[] bArr4 = AbstractC0129d.f2757a;
                                        if (i6 >= 4) {
                                            break;
                                        }
                                        if (bArrT[i5 + i6] != bArr4[i6]) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                                i5++;
                            }
                        } while (i5 != -1);
                        byte[][] bArr5 = new byte[arrayList2.size()][];
                        int i7 = 0;
                        while (i7 < arrayList2.size()) {
                            int iIntValue = ((Integer) arrayList2.get(i7)).intValue();
                            int iIntValue2 = (i7 < arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i7 + 1)).intValue() : bArrT.length) - iIntValue;
                            byte[] bArr6 = new byte[iIntValue2];
                            System.arraycopy(bArrT, iIntValue, bArr6, 0, iIntValue2);
                            bArr5[i7] = bArr6;
                            i7++;
                        }
                        bArr = bArr5;
                        break;
                    }
                    if (bArrT[i4] != bArr3[i4]) {
                        bArr = null;
                        break;
                    }
                    i4++;
                }
            } else {
                bArr = null;
                break;
            }
            if (bArr == null) {
                arrayList.add(bArrT);
                return arrayList;
            }
            Collections.addAll(arrayList, bArr);
        }
        return arrayList;
    }

    @Override // p067q0.d
    public final Object b() {
        return this.f8001e;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0164  */
    @Override // p067q0.d
    public final void j(XmlPullParser xmlPullParser) throws H {
        String str;
        int i4;
        C0090o c0090o = new C0090o();
        String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
        if (attributeValue == null) {
            throw new d("FourCC", 1);
        }
        if (attributeValue.equalsIgnoreCase("H264") || attributeValue.equalsIgnoreCase("X264") || attributeValue.equalsIgnoreCase("AVC1") || attributeValue.equalsIgnoreCase("DAVC")) {
            str = "video/avc";
        } else if (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) {
            str = "audio/mp4a-latm";
        } else if (attributeValue.equalsIgnoreCase("TTML") || attributeValue.equalsIgnoreCase("DFXP")) {
            str = "application/ttml+xml";
        } else if (attributeValue.equalsIgnoreCase("ac-3") || attributeValue.equalsIgnoreCase("dac3")) {
            str = "audio/ac3";
        } else if (attributeValue.equalsIgnoreCase("ec-3") || attributeValue.equalsIgnoreCase("dec3")) {
            str = "audio/eac3";
        } else if (attributeValue.equalsIgnoreCase("dtsc")) {
            str = "audio/vnd.dts";
        } else if (attributeValue.equalsIgnoreCase("dtsh") || attributeValue.equalsIgnoreCase("dtsl")) {
            str = "audio/vnd.dts.hd";
        } else if (attributeValue.equalsIgnoreCase("dtse")) {
            str = "audio/vnd.dts.hd;profile=lbr";
        } else {
            str = attributeValue.equalsIgnoreCase("opus") ? "audio/opus" : null;
        }
        int iIntValue = ((Integer) c("Type")).intValue();
        if (iIntValue == 2) {
            ArrayList arrayListM = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            c0090o.f2229l = U.G.n("video/mp4");
            c0090o.f2236t = d.i(xmlPullParser, "MaxWidth");
            c0090o.u = d.i(xmlPullParser, "MaxHeight");
            c0090o.f2232p = arrayListM;
        } else if (iIntValue == 1) {
            if (str == null) {
                str = "audio/mp4a-latm";
            }
            int i5 = d.i(xmlPullParser, "Channels");
            int i6 = d.i(xmlPullParser, "SamplingRate");
            ArrayList arrayListM2 = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            boolean zIsEmpty = arrayListM2.isEmpty();
            List listSingletonList = arrayListM2;
            if (zIsEmpty) {
                listSingletonList = arrayListM2;
                if ("audio/mp4a-latm".equals(str)) {
                    listSingletonList = Collections.singletonList(AbstractC0392b.a(i6, i5));
                }
            }
            c0090o.f2229l = U.G.n("audio/mp4");
            c0090o.f2211E = i5;
            c0090o.f2212F = i6;
            c0090o.f2232p = listSingletonList;
        } else if (iIntValue == 3) {
            String str2 = (String) c("Subtype");
            if (str2 == null) {
                i4 = 0;
            } else if (str2.equals("CAPT")) {
                i4 = 64;
            } else if (str2.equals("DESC")) {
                i4 = 1024;
            } else {
                i4 = 0;
            }
            c0090o.f2229l = U.G.n("application/mp4");
            c0090o.f2224f = i4;
        } else {
            c0090o.f2229l = U.G.n("application/mp4");
        }
        c0090o.f2220a = xmlPullParser.getAttributeValue(null, "Index");
        c0090o.f2221b = (String) c("Name");
        c0090o.f2230m = U.G.n(str);
        c0090o.f2225h = d.i(xmlPullParser, "Bitrate");
        c0090o.d = (String) c("Language");
        this.f8001e = new C0091p(c0090o);
    }
}
