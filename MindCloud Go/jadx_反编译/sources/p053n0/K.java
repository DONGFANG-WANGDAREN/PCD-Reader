package p053n0;

import D.b;
import M.j;
import R.d;
import R.e;
import R.f;
import R.h;
import U.H;
import Z.r;
import Z.u;
import android.location.Location;
import android.os.Parcel;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import p000a.a;
import p008b2.c;
import p017d2.i;
import p060o2.w;
import p077s0.n;
import p104z0.F;
import p104z0.q;
import p104z0.y;
import v0.k;
import v0.m;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC0283d, i, n, k, q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ K f7380k = new K();

    /* JADX WARN: Code duplicated, block: B:109:0x0301  */
    /* JADX WARN: Code duplicated, block: B:110:0x0307  */
    /* JADX WARN: Code duplicated, block: B:112:0x0318  */
    /* JADX WARN: Code duplicated, block: B:128:0x0348  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:148:0x03f7 A[LOOP:3: B:146:0x03f4->B:148:0x03f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x0416 A[LOOP:4: B:150:0x0414->B:151:0x0416, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0437  */
    /* JADX WARN: Code duplicated, block: B:156:0x0447 A[LOOP:5: B:154:0x0444->B:156:0x0447, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x049c A[LOOP:6: B:158:0x049a->B:159:0x049c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:165:0x04d8 A[LOOP:7: B:163:0x04d5->B:165:0x04d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x04f7 A[LOOP:8: B:167:0x04f5->B:168:0x04f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x050e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0524 A[LOOP:9: B:171:0x0521->B:173:0x0524, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x0561  */
    /* JADX WARN: Code duplicated, block: B:178:0x0575 A[LOOP:10: B:176:0x0572->B:178:0x0575, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x058c  */
    /* JADX WARN: Code duplicated, block: B:183:0x05a0 A[LOOP:11: B:181:0x059d->B:183:0x05a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:186:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:278:0x070b A[Catch: all -> 0x0714, Exception -> 0x0719, TryCatch #27 {Exception -> 0x0719, all -> 0x0714, blocks: (B:276:0x0707, B:278:0x070b, B:286:0x072d, B:285:0x071c), top: B:345:0x0707 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x071c A[Catch: all -> 0x0714, Exception -> 0x0719, TryCatch #27 {Exception -> 0x0719, all -> 0x0714, blocks: (B:276:0x0707, B:278:0x070b, B:286:0x072d, B:285:0x071c), top: B:345:0x0707 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x0774  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:98:0x02df  */
    /* JADX WARN: Instruction removed from duplicated block: B:144:0x03d7, please report this as an issue */
    public static void g(h hVar, h hVar2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream3;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        boolean z4;
        boolean z5;
        FileInputStream fileInputStream4;
        FileOutputStream fileOutputStream3;
        FileOutputStream fileOutputStream4;
        String str;
        int i4;
        e eVar;
        int i5;
        int i6;
        Pair pairO;
        int i7;
        String[] strArrSplit;
        int[] iArr;
        int i8;
        String[] strArrSplit2;
        long[] jArr;
        int i9;
        String str2;
        int i10;
        String[] strArrSplit3;
        f[] fVarArr;
        int i11;
        String[] strArrSplit4;
        int length;
        int[] iArr2;
        int i12;
        ByteBuffer byteBufferWrap;
        int i13;
        int i14;
        String[] strArrSplit5;
        int length2;
        f[] fVarArr2;
        int i15;
        f[] fVarArr3;
        ByteBuffer byteBufferWrap2;
        int i16;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i17;
        ByteBuffer byteBufferWrap3;
        int i18;
        String str3;
        f fVar;
        for (String str4 : Arrays.asList("ImageDescription", "Make", "Model", "Software", "DateTime", "Artist", "Copyright", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "ISOSpeedRatings", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ExifVersion", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "FocalLength", "MakerNote", "UserComment", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "FlashpixVersion", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "Orientation")) {
            if (hVar.b(str4) != null) {
                String strB = hVar.b(str4);
                int[] iArr3 = h.f1454R;
                boolean z6 = h.u;
                HashMap[] mapArr = hVar2.f1475e;
                String str5 = "ExifInterface";
                if ("ISOSpeedRatings".equals(str4)) {
                    if (z6) {
                        Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                    }
                    str4 = "PhotographicSensitivity";
                }
                if (strB != null) {
                    String str6 = "Invalid value for ";
                    if (!h.f1461Y.contains(str4) || strB.contains("/")) {
                        str = "/";
                        if (str4.equals("GPSTimeStamp")) {
                            Matcher matcher = h.f1466d0.matcher(strB);
                            if (matcher.find()) {
                                strB = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                            } else {
                                Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strB);
                            }
                        } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                            boolean zFind = h.f1467e0.matcher(strB).find();
                            boolean zFind2 = h.f1468f0.matcher(strB).find();
                            if (strB.length() != 19 || (!zFind && !zFind2)) {
                                Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strB);
                            } else if (zFind2) {
                                strB = strB.replaceAll("-", ":");
                            }
                        }
                    } else {
                        try {
                            double d = Double.parseDouble(strB);
                            str = "/";
                            long j4 = 1;
                            if (d >= 9.223372036854776E18d || d <= -9.223372036854776E18d) {
                                fVar = new f(d > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
                            } else {
                                double dAbs = Math.abs(d);
                                long j5 = 1;
                                double d5 = dAbs;
                                long j6 = 0;
                                long j7 = 0;
                                while (true) {
                                    double d6 = d5 % 1.0d;
                                    long j8 = (long) (d5 - d6);
                                    str3 = str6;
                                    long j9 = (j8 * j4) + j6;
                                    long j10 = (j8 * j7) + j5;
                                    d5 = 1.0d / d6;
                                    j6 = j4;
                                    try {
                                        if (Math.abs(dAbs - (j9 / j10)) <= 1.0E-8d * dAbs) {
                                            if (d < 0.0d) {
                                                j9 = -j9;
                                            }
                                            fVar = new f(j9, j10);
                                        } else {
                                            j4 = j9;
                                            j5 = j7;
                                            str6 = str3;
                                            j7 = j10;
                                        }
                                    } catch (NumberFormatException unused) {
                                        Log.w("ExifInterface", str3 + str4 + " : " + strB);
                                    }
                                }
                            }
                            strB = fVar.toString();
                        } catch (NumberFormatException unused2) {
                            str3 = "Invalid value for ";
                        }
                    }
                } else {
                    str = "/";
                }
                char c5 = '\f';
                int i19 = 9;
                if ("Xmp".equals(str4)) {
                    boolean z7 = mapArr[0].containsKey("Xmp") || mapArr[5].containsKey("Xmp");
                    int i20 = hVar2.f1474c;
                    char c6 = i20 != 4 ? (i20 == 9 || i20 == 15 || i20 == 12 || i20 == 13) ? (char) 2 : (char) 1 : (char) 3;
                    if ((c6 != 2 || (hVar2.f1487s == null && z7)) && (c6 != 3 || z7)) {
                        i4 = 0;
                        while (i4 < h.f1457U.length) {
                            if (i4 == 4) {
                                i5 = eVar.d;
                                i6 = eVar.f1435c;
                                if (strB != null) {
                                    pairO = h.o(strB);
                                    i7 = i19;
                                    if (i6 != ((Integer) pairO.first).intValue()) {
                                        i5 = i6;
                                        switch (i5) {
                                            case 1:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.a(strB));
                                                break;
                                            case 2:
                                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.b(strB));
                                                break;
                                            case 3:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit = strB.split(",", -1);
                                                iArr = new int[strArrSplit.length];
                                                for (i8 = 0; i8 < strArrSplit.length; i8++) {
                                                    iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                                }
                                                mapArr[i4].put(str4, d.g(iArr, hVar2.g));
                                                break;
                                            case 4:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit2 = strB.split(",", -1);
                                                jArr = new long[strArrSplit2.length];
                                                for (i9 = 0; i9 < strArrSplit2.length; i9++) {
                                                    jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                                }
                                                mapArr[i4].put(str4, d.d(jArr, hVar2.g));
                                                break;
                                            case j.STRING_FIELD_NUMBER /* 5 */:
                                                i4 = i4;
                                                str5 = str5;
                                                str2 = str;
                                                i10 = -1;
                                                strArrSplit3 = strB.split(",", -1);
                                                fVarArr = new f[strArrSplit3.length];
                                                i11 = 0;
                                                while (i11 < strArrSplit3.length) {
                                                    String[] strArrSplit7 = strArrSplit3[i11].split(str2, i10);
                                                    int i21 = i11;
                                                    fVarArr[i21] = new f((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                                    i11 = i21 + 1;
                                                    str2 = str2;
                                                    i10 = -1;
                                                }
                                                str = str2;
                                                mapArr[i4].put(str4, d.e(fVarArr, hVar2.g));
                                                break;
                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            case 8:
                                            case 11:
                                            default:
                                                if (z6) {
                                                    Log.d(str5, "Data format isn't one of expected formats: " + i5);
                                                }
                                                break;
                                            case 9:
                                                i4 = i4;
                                                strArrSplit4 = strB.split(",", -1);
                                                length = strArrSplit4.length;
                                                iArr2 = new int[length];
                                                for (i12 = 0; i12 < strArrSplit4.length; i12++) {
                                                    iArr2[i12] = Integer.parseInt(strArrSplit4[i12]);
                                                }
                                                HashMap map = mapArr[i4];
                                                ByteOrder byteOrder = hVar2.g;
                                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr3[i7] * length]);
                                                byteBufferWrap.order(byteOrder);
                                                for (i13 = 0; i13 < length; i13++) {
                                                    byteBufferWrap.putInt(iArr2[i13]);
                                                }
                                                map.put(str4, new d(byteBufferWrap.array(), i7, length));
                                                str = str;
                                                break;
                                            case 10:
                                                i14 = -1;
                                                strArrSplit5 = strB.split(",", -1);
                                                length2 = strArrSplit5.length;
                                                fVarArr2 = new f[length2];
                                                i15 = 0;
                                                while (i15 < strArrSplit5.length) {
                                                    String[] strArrSplit8 = strArrSplit5[i15].split(str, i14);
                                                    int i22 = i15;
                                                    f[] fVarArr4 = fVarArr2;
                                                    fVarArr4[i22] = new f((long) Double.parseDouble(strArrSplit8[0]), (long) Double.parseDouble(strArrSplit8[1]));
                                                    i15 = i22 + 1;
                                                    strArrSplit5 = strArrSplit5;
                                                    fVarArr2 = fVarArr4;
                                                    i4 = i4;
                                                    i14 = -1;
                                                }
                                                i4 = i4;
                                                fVarArr3 = fVarArr2;
                                                HashMap map2 = mapArr[i4];
                                                ByteOrder byteOrder2 = hVar2.g;
                                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr3[10] * length2]);
                                                byteBufferWrap2.order(byteOrder2);
                                                i16 = 0;
                                                while (i16 < length2) {
                                                    f fVar2 = fVarArr3[i16];
                                                    byteBufferWrap2.putInt((int) fVar2.f1436a);
                                                    byteBufferWrap2.putInt((int) fVar2.f1437b);
                                                    i16++;
                                                    length2 = length2;
                                                }
                                                map2.put(str4, new d(byteBufferWrap2.array(), 10, length2));
                                                str = str;
                                                break;
                                            case 12:
                                                strArrSplit6 = strB.split(",", -1);
                                                length3 = strArrSplit6.length;
                                                dArr = new double[length3];
                                                for (i17 = 0; i17 < strArrSplit6.length; i17++) {
                                                    dArr[i17] = Double.parseDouble(strArrSplit6[i17]);
                                                }
                                                HashMap map3 = mapArr[i4];
                                                ByteOrder byteOrder3 = hVar2.g;
                                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr3[c5] * length3]);
                                                byteBufferWrap3.order(byteOrder3);
                                                i18 = 0;
                                                while (i18 < length3) {
                                                    double[] dArr2 = dArr;
                                                    byteBufferWrap3.putDouble(dArr2[i18]);
                                                    i18++;
                                                    str5 = str5;
                                                    dArr = dArr2;
                                                }
                                                str5 = str5;
                                                map3.put(str4, new d(byteBufferWrap3.array(), c5, length3));
                                                break;
                                        }
                                    } else {
                                        i5 = i6;
                                        switch (i5) {
                                            case 1:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.a(strB));
                                                break;
                                            case 2:
                                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.b(strB));
                                                break;
                                            case 3:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit = strB.split(",", -1);
                                                iArr = new int[strArrSplit.length];
                                                while (i8 < strArrSplit.length) {
                                                    iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                                }
                                                mapArr[i4].put(str4, d.g(iArr, hVar2.g));
                                                break;
                                            case 4:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit2 = strB.split(",", -1);
                                                jArr = new long[strArrSplit2.length];
                                                while (i9 < strArrSplit2.length) {
                                                    jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                                }
                                                mapArr[i4].put(str4, d.d(jArr, hVar2.g));
                                                break;
                                            case j.STRING_FIELD_NUMBER /* 5 */:
                                                i4 = i4;
                                                str5 = str5;
                                                str2 = str;
                                                i10 = -1;
                                                strArrSplit3 = strB.split(",", -1);
                                                fVarArr = new f[strArrSplit3.length];
                                                i11 = 0;
                                                while (i11 < strArrSplit3.length) {
                                                    String[] strArrSplit9 = strArrSplit3[i11].split(str2, i10);
                                                    int i23 = i11;
                                                    fVarArr[i23] = new f((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[1]));
                                                    i11 = i23 + 1;
                                                    str2 = str2;
                                                    i10 = -1;
                                                }
                                                str = str2;
                                                mapArr[i4].put(str4, d.e(fVarArr, hVar2.g));
                                                break;
                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            case 8:
                                            case 11:
                                            default:
                                                if (z6) {
                                                    Log.d(str5, "Data format isn't one of expected formats: " + i5);
                                                }
                                                break;
                                            case 9:
                                                i4 = i4;
                                                strArrSplit4 = strB.split(",", -1);
                                                length = strArrSplit4.length;
                                                iArr2 = new int[length];
                                                while (i12 < strArrSplit4.length) {
                                                    iArr2[i12] = Integer.parseInt(strArrSplit4[i12]);
                                                }
                                                HashMap map4 = mapArr[i4];
                                                ByteOrder byteOrder4 = hVar2.g;
                                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr3[i7] * length]);
                                                byteBufferWrap.order(byteOrder4);
                                                while (i13 < length) {
                                                    byteBufferWrap.putInt(iArr2[i13]);
                                                }
                                                map4.put(str4, new d(byteBufferWrap.array(), i7, length));
                                                str = str;
                                                break;
                                            case 10:
                                                i14 = -1;
                                                strArrSplit5 = strB.split(",", -1);
                                                length2 = strArrSplit5.length;
                                                fVarArr2 = new f[length2];
                                                i15 = 0;
                                                while (i15 < strArrSplit5.length) {
                                                    String[] strArrSplit10 = strArrSplit5[i15].split(str, i14);
                                                    int i24 = i15;
                                                    f[] fVarArr5 = fVarArr2;
                                                    fVarArr5[i24] = new f((long) Double.parseDouble(strArrSplit10[0]), (long) Double.parseDouble(strArrSplit10[1]));
                                                    i15 = i24 + 1;
                                                    strArrSplit5 = strArrSplit5;
                                                    fVarArr2 = fVarArr5;
                                                    i4 = i4;
                                                    i14 = -1;
                                                }
                                                i4 = i4;
                                                fVarArr3 = fVarArr2;
                                                HashMap map5 = mapArr[i4];
                                                ByteOrder byteOrder5 = hVar2.g;
                                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr3[10] * length2]);
                                                byteBufferWrap2.order(byteOrder5);
                                                i16 = 0;
                                                while (i16 < length2) {
                                                    f fVar3 = fVarArr3[i16];
                                                    byteBufferWrap2.putInt((int) fVar3.f1436a);
                                                    byteBufferWrap2.putInt((int) fVar3.f1437b);
                                                    i16++;
                                                    length2 = length2;
                                                }
                                                map5.put(str4, new d(byteBufferWrap2.array(), 10, length2));
                                                str = str;
                                                break;
                                            case 12:
                                                strArrSplit6 = strB.split(",", -1);
                                                length3 = strArrSplit6.length;
                                                dArr = new double[length3];
                                                while (i17 < strArrSplit6.length) {
                                                    dArr[i17] = Double.parseDouble(strArrSplit6[i17]);
                                                }
                                                HashMap map6 = mapArr[i4];
                                                ByteOrder byteOrder6 = hVar2.g;
                                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr3[c5] * length3]);
                                                byteBufferWrap3.order(byteOrder6);
                                                i18 = 0;
                                                while (i18 < length3) {
                                                    double[] dArr3 = dArr;
                                                    byteBufferWrap3.putDouble(dArr3[i18]);
                                                    i18++;
                                                    str5 = str5;
                                                    dArr = dArr3;
                                                }
                                                str5 = str5;
                                                map6.put(str4, new d(byteBufferWrap3.array(), c5, length3));
                                                break;
                                        }
                                    }
                                } else {
                                    mapArr[i4].remove(str4);
                                }
                                str5 = str5;
                            } else {
                                i5 = eVar.d;
                                i6 = eVar.f1435c;
                                if (strB != null) {
                                    pairO = h.o(strB);
                                    i7 = i19;
                                    if (i6 != ((Integer) pairO.first).intValue()) {
                                        i5 = i6;
                                        switch (i5) {
                                            case 1:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.a(strB));
                                                break;
                                            case 2:
                                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.b(strB));
                                                break;
                                            case 3:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit = strB.split(",", -1);
                                                iArr = new int[strArrSplit.length];
                                                while (i8 < strArrSplit.length) {
                                                    iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                                }
                                                mapArr[i4].put(str4, d.g(iArr, hVar2.g));
                                                break;
                                            case 4:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit2 = strB.split(",", -1);
                                                jArr = new long[strArrSplit2.length];
                                                while (i9 < strArrSplit2.length) {
                                                    jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                                }
                                                mapArr[i4].put(str4, d.d(jArr, hVar2.g));
                                                break;
                                            case j.STRING_FIELD_NUMBER /* 5 */:
                                                i4 = i4;
                                                str5 = str5;
                                                str2 = str;
                                                i10 = -1;
                                                strArrSplit3 = strB.split(",", -1);
                                                fVarArr = new f[strArrSplit3.length];
                                                i11 = 0;
                                                while (i11 < strArrSplit3.length) {
                                                    String[] strArrSplit11 = strArrSplit3[i11].split(str2, i10);
                                                    int i25 = i11;
                                                    fVarArr[i25] = new f((long) Double.parseDouble(strArrSplit11[0]), (long) Double.parseDouble(strArrSplit11[1]));
                                                    i11 = i25 + 1;
                                                    str2 = str2;
                                                    i10 = -1;
                                                }
                                                str = str2;
                                                mapArr[i4].put(str4, d.e(fVarArr, hVar2.g));
                                                break;
                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            case 8:
                                            case 11:
                                            default:
                                                if (z6) {
                                                    Log.d(str5, "Data format isn't one of expected formats: " + i5);
                                                }
                                                break;
                                            case 9:
                                                i4 = i4;
                                                strArrSplit4 = strB.split(",", -1);
                                                length = strArrSplit4.length;
                                                iArr2 = new int[length];
                                                while (i12 < strArrSplit4.length) {
                                                    iArr2[i12] = Integer.parseInt(strArrSplit4[i12]);
                                                }
                                                HashMap map7 = mapArr[i4];
                                                ByteOrder byteOrder7 = hVar2.g;
                                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr3[i7] * length]);
                                                byteBufferWrap.order(byteOrder7);
                                                while (i13 < length) {
                                                    byteBufferWrap.putInt(iArr2[i13]);
                                                }
                                                map7.put(str4, new d(byteBufferWrap.array(), i7, length));
                                                str = str;
                                                break;
                                            case 10:
                                                i14 = -1;
                                                strArrSplit5 = strB.split(",", -1);
                                                length2 = strArrSplit5.length;
                                                fVarArr2 = new f[length2];
                                                i15 = 0;
                                                while (i15 < strArrSplit5.length) {
                                                    String[] strArrSplit12 = strArrSplit5[i15].split(str, i14);
                                                    int i26 = i15;
                                                    f[] fVarArr6 = fVarArr2;
                                                    fVarArr6[i26] = new f((long) Double.parseDouble(strArrSplit12[0]), (long) Double.parseDouble(strArrSplit12[1]));
                                                    i15 = i26 + 1;
                                                    strArrSplit5 = strArrSplit5;
                                                    fVarArr2 = fVarArr6;
                                                    i4 = i4;
                                                    i14 = -1;
                                                }
                                                i4 = i4;
                                                fVarArr3 = fVarArr2;
                                                HashMap map8 = mapArr[i4];
                                                ByteOrder byteOrder8 = hVar2.g;
                                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr3[10] * length2]);
                                                byteBufferWrap2.order(byteOrder8);
                                                i16 = 0;
                                                while (i16 < length2) {
                                                    f fVar4 = fVarArr3[i16];
                                                    byteBufferWrap2.putInt((int) fVar4.f1436a);
                                                    byteBufferWrap2.putInt((int) fVar4.f1437b);
                                                    i16++;
                                                    length2 = length2;
                                                }
                                                map8.put(str4, new d(byteBufferWrap2.array(), 10, length2));
                                                str = str;
                                                break;
                                            case 12:
                                                strArrSplit6 = strB.split(",", -1);
                                                length3 = strArrSplit6.length;
                                                dArr = new double[length3];
                                                while (i17 < strArrSplit6.length) {
                                                    dArr[i17] = Double.parseDouble(strArrSplit6[i17]);
                                                }
                                                HashMap map9 = mapArr[i4];
                                                ByteOrder byteOrder9 = hVar2.g;
                                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr3[c5] * length3]);
                                                byteBufferWrap3.order(byteOrder9);
                                                i18 = 0;
                                                while (i18 < length3) {
                                                    double[] dArr4 = dArr;
                                                    byteBufferWrap3.putDouble(dArr4[i18]);
                                                    i18++;
                                                    str5 = str5;
                                                    dArr = dArr4;
                                                }
                                                str5 = str5;
                                                map9.put(str4, new d(byteBufferWrap3.array(), c5, length3));
                                                break;
                                        }
                                    } else {
                                        i5 = i6;
                                        switch (i5) {
                                            case 1:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.a(strB));
                                                break;
                                            case 2:
                                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                i4 = i4;
                                                str5 = str5;
                                                mapArr[i4].put(str4, d.b(strB));
                                                break;
                                            case 3:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit = strB.split(",", -1);
                                                iArr = new int[strArrSplit.length];
                                                while (i8 < strArrSplit.length) {
                                                    iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                                }
                                                mapArr[i4].put(str4, d.g(iArr, hVar2.g));
                                                break;
                                            case 4:
                                                i4 = i4;
                                                str5 = str5;
                                                strArrSplit2 = strB.split(",", -1);
                                                jArr = new long[strArrSplit2.length];
                                                while (i9 < strArrSplit2.length) {
                                                    jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                                }
                                                mapArr[i4].put(str4, d.d(jArr, hVar2.g));
                                                break;
                                            case j.STRING_FIELD_NUMBER /* 5 */:
                                                i4 = i4;
                                                str5 = str5;
                                                str2 = str;
                                                i10 = -1;
                                                strArrSplit3 = strB.split(",", -1);
                                                fVarArr = new f[strArrSplit3.length];
                                                i11 = 0;
                                                while (i11 < strArrSplit3.length) {
                                                    String[] strArrSplit13 = strArrSplit3[i11].split(str2, i10);
                                                    int i27 = i11;
                                                    fVarArr[i27] = new f((long) Double.parseDouble(strArrSplit13[0]), (long) Double.parseDouble(strArrSplit13[1]));
                                                    i11 = i27 + 1;
                                                    str2 = str2;
                                                    i10 = -1;
                                                }
                                                str = str2;
                                                mapArr[i4].put(str4, d.e(fVarArr, hVar2.g));
                                                break;
                                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            case 8:
                                            case 11:
                                            default:
                                                if (z6) {
                                                    Log.d(str5, "Data format isn't one of expected formats: " + i5);
                                                }
                                                break;
                                            case 9:
                                                i4 = i4;
                                                strArrSplit4 = strB.split(",", -1);
                                                length = strArrSplit4.length;
                                                iArr2 = new int[length];
                                                while (i12 < strArrSplit4.length) {
                                                    iArr2[i12] = Integer.parseInt(strArrSplit4[i12]);
                                                }
                                                HashMap map10 = mapArr[i4];
                                                ByteOrder byteOrder10 = hVar2.g;
                                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr3[i7] * length]);
                                                byteBufferWrap.order(byteOrder10);
                                                while (i13 < length) {
                                                    byteBufferWrap.putInt(iArr2[i13]);
                                                }
                                                map10.put(str4, new d(byteBufferWrap.array(), i7, length));
                                                str = str;
                                                break;
                                            case 10:
                                                i14 = -1;
                                                strArrSplit5 = strB.split(",", -1);
                                                length2 = strArrSplit5.length;
                                                fVarArr2 = new f[length2];
                                                i15 = 0;
                                                while (i15 < strArrSplit5.length) {
                                                    String[] strArrSplit14 = strArrSplit5[i15].split(str, i14);
                                                    int i28 = i15;
                                                    f[] fVarArr7 = fVarArr2;
                                                    fVarArr7[i28] = new f((long) Double.parseDouble(strArrSplit14[0]), (long) Double.parseDouble(strArrSplit14[1]));
                                                    i15 = i28 + 1;
                                                    strArrSplit5 = strArrSplit5;
                                                    fVarArr2 = fVarArr7;
                                                    i4 = i4;
                                                    i14 = -1;
                                                }
                                                i4 = i4;
                                                fVarArr3 = fVarArr2;
                                                HashMap map11 = mapArr[i4];
                                                ByteOrder byteOrder11 = hVar2.g;
                                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr3[10] * length2]);
                                                byteBufferWrap2.order(byteOrder11);
                                                i16 = 0;
                                                while (i16 < length2) {
                                                    f fVar5 = fVarArr3[i16];
                                                    byteBufferWrap2.putInt((int) fVar5.f1436a);
                                                    byteBufferWrap2.putInt((int) fVar5.f1437b);
                                                    i16++;
                                                    length2 = length2;
                                                }
                                                map11.put(str4, new d(byteBufferWrap2.array(), 10, length2));
                                                str = str;
                                                break;
                                            case 12:
                                                strArrSplit6 = strB.split(",", -1);
                                                length3 = strArrSplit6.length;
                                                dArr = new double[length3];
                                                while (i17 < strArrSplit6.length) {
                                                    dArr[i17] = Double.parseDouble(strArrSplit6[i17]);
                                                }
                                                HashMap map12 = mapArr[i4];
                                                ByteOrder byteOrder12 = hVar2.g;
                                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr3[c5] * length3]);
                                                byteBufferWrap3.order(byteOrder12);
                                                i18 = 0;
                                                while (i18 < length3) {
                                                    double[] dArr5 = dArr;
                                                    byteBufferWrap3.putDouble(dArr5[i18]);
                                                    i18++;
                                                    str5 = str5;
                                                    dArr = dArr5;
                                                }
                                                str5 = str5;
                                                map12.put(str4, new d(byteBufferWrap3.array(), c5, length3));
                                                break;
                                        }
                                    }
                                } else {
                                    mapArr[i4].remove(str4);
                                }
                                str5 = str5;
                            }
                            i4++;
                            str5 = str5;
                            c5 = '\f';
                            i19 = 9;
                        }
                    } else {
                        hVar2.f1487s = strB != null ? d.a(strB) : null;
                    }
                } else {
                    i4 = 0;
                    while (i4 < h.f1457U.length) {
                        if ((i4 == 4 || hVar2.f1477h) && (eVar = (e) h.f1460X[i4].get(str4)) != null) {
                            i5 = eVar.d;
                            i6 = eVar.f1435c;
                            if (strB != null) {
                                pairO = h.o(strB);
                                i7 = i19;
                                if (i6 != ((Integer) pairO.first).intValue() || i6 == ((Integer) pairO.second).intValue()) {
                                    i5 = i6;
                                    switch (i5) {
                                        case 1:
                                            i4 = i4;
                                            str5 = str5;
                                            mapArr[i4].put(str4, d.a(strB));
                                            break;
                                        case 2:
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            i4 = i4;
                                            str5 = str5;
                                            mapArr[i4].put(str4, d.b(strB));
                                            break;
                                        case 3:
                                            i4 = i4;
                                            str5 = str5;
                                            strArrSplit = strB.split(",", -1);
                                            iArr = new int[strArrSplit.length];
                                            while (i8 < strArrSplit.length) {
                                                iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                            }
                                            mapArr[i4].put(str4, d.g(iArr, hVar2.g));
                                            break;
                                        case 4:
                                            i4 = i4;
                                            str5 = str5;
                                            strArrSplit2 = strB.split(",", -1);
                                            jArr = new long[strArrSplit2.length];
                                            while (i9 < strArrSplit2.length) {
                                                jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                            }
                                            mapArr[i4].put(str4, d.d(jArr, hVar2.g));
                                            break;
                                        case j.STRING_FIELD_NUMBER /* 5 */:
                                            i4 = i4;
                                            str5 = str5;
                                            str2 = str;
                                            i10 = -1;
                                            strArrSplit3 = strB.split(",", -1);
                                            fVarArr = new f[strArrSplit3.length];
                                            i11 = 0;
                                            while (i11 < strArrSplit3.length) {
                                                String[] strArrSplit15 = strArrSplit3[i11].split(str2, i10);
                                                int i29 = i11;
                                                fVarArr[i29] = new f((long) Double.parseDouble(strArrSplit15[0]), (long) Double.parseDouble(strArrSplit15[1]));
                                                i11 = i29 + 1;
                                                str2 = str2;
                                                i10 = -1;
                                            }
                                            str = str2;
                                            mapArr[i4].put(str4, d.e(fVarArr, hVar2.g));
                                            break;
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case 8:
                                        case 11:
                                        default:
                                            if (z6) {
                                                Log.d(str5, "Data format isn't one of expected formats: " + i5);
                                            }
                                            break;
                                        case 9:
                                            i4 = i4;
                                            strArrSplit4 = strB.split(",", -1);
                                            length = strArrSplit4.length;
                                            iArr2 = new int[length];
                                            while (i12 < strArrSplit4.length) {
                                                iArr2[i12] = Integer.parseInt(strArrSplit4[i12]);
                                            }
                                            HashMap map13 = mapArr[i4];
                                            ByteOrder byteOrder13 = hVar2.g;
                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr3[i7] * length]);
                                            byteBufferWrap.order(byteOrder13);
                                            while (i13 < length) {
                                                byteBufferWrap.putInt(iArr2[i13]);
                                            }
                                            map13.put(str4, new d(byteBufferWrap.array(), i7, length));
                                            str = str;
                                            break;
                                        case 10:
                                            i14 = -1;
                                            strArrSplit5 = strB.split(",", -1);
                                            length2 = strArrSplit5.length;
                                            fVarArr2 = new f[length2];
                                            i15 = 0;
                                            while (i15 < strArrSplit5.length) {
                                                String[] strArrSplit16 = strArrSplit5[i15].split(str, i14);
                                                int i210 = i15;
                                                f[] fVarArr8 = fVarArr2;
                                                fVarArr8[i210] = new f((long) Double.parseDouble(strArrSplit16[0]), (long) Double.parseDouble(strArrSplit16[1]));
                                                i15 = i210 + 1;
                                                strArrSplit5 = strArrSplit5;
                                                fVarArr2 = fVarArr8;
                                                i4 = i4;
                                                i14 = -1;
                                            }
                                            i4 = i4;
                                            fVarArr3 = fVarArr2;
                                            HashMap map14 = mapArr[i4];
                                            ByteOrder byteOrder14 = hVar2.g;
                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr3[10] * length2]);
                                            byteBufferWrap2.order(byteOrder14);
                                            i16 = 0;
                                            while (i16 < length2) {
                                                f fVar6 = fVarArr3[i16];
                                                byteBufferWrap2.putInt((int) fVar6.f1436a);
                                                byteBufferWrap2.putInt((int) fVar6.f1437b);
                                                i16++;
                                                length2 = length2;
                                            }
                                            map14.put(str4, new d(byteBufferWrap2.array(), 10, length2));
                                            str = str;
                                            break;
                                        case 12:
                                            strArrSplit6 = strB.split(",", -1);
                                            length3 = strArrSplit6.length;
                                            dArr = new double[length3];
                                            while (i17 < strArrSplit6.length) {
                                                dArr[i17] = Double.parseDouble(strArrSplit6[i17]);
                                            }
                                            HashMap map15 = mapArr[i4];
                                            ByteOrder byteOrder15 = hVar2.g;
                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr3[c5] * length3]);
                                            byteBufferWrap3.order(byteOrder15);
                                            i18 = 0;
                                            while (i18 < length3) {
                                                double[] dArr6 = dArr;
                                                byteBufferWrap3.putDouble(dArr6[i18]);
                                                i18++;
                                                str5 = str5;
                                                dArr = dArr6;
                                            }
                                            str5 = str5;
                                            map15.put(str4, new d(byteBufferWrap3.array(), c5, length3));
                                            break;
                                    }
                                } else if (i5 != -1 && (i5 == ((Integer) pairO.first).intValue() || i5 == ((Integer) pairO.second).intValue())) {
                                    switch (i5) {
                                        case 1:
                                            i4 = i4;
                                            str5 = str5;
                                            mapArr[i4].put(str4, d.a(strB));
                                            break;
                                        case 2:
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            i4 = i4;
                                            str5 = str5;
                                            mapArr[i4].put(str4, d.b(strB));
                                            break;
                                        case 3:
                                            i4 = i4;
                                            str5 = str5;
                                            strArrSplit = strB.split(",", -1);
                                            iArr = new int[strArrSplit.length];
                                            while (i8 < strArrSplit.length) {
                                                iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                            }
                                            mapArr[i4].put(str4, d.g(iArr, hVar2.g));
                                            break;
                                        case 4:
                                            i4 = i4;
                                            str5 = str5;
                                            strArrSplit2 = strB.split(",", -1);
                                            jArr = new long[strArrSplit2.length];
                                            while (i9 < strArrSplit2.length) {
                                                jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                            }
                                            mapArr[i4].put(str4, d.d(jArr, hVar2.g));
                                            break;
                                        case j.STRING_FIELD_NUMBER /* 5 */:
                                            i4 = i4;
                                            str5 = str5;
                                            str2 = str;
                                            i10 = -1;
                                            strArrSplit3 = strB.split(",", -1);
                                            fVarArr = new f[strArrSplit3.length];
                                            i11 = 0;
                                            while (i11 < strArrSplit3.length) {
                                                String[] strArrSplit17 = strArrSplit3[i11].split(str2, i10);
                                                int i211 = i11;
                                                fVarArr[i211] = new f((long) Double.parseDouble(strArrSplit17[0]), (long) Double.parseDouble(strArrSplit17[1]));
                                                i11 = i211 + 1;
                                                str2 = str2;
                                                i10 = -1;
                                            }
                                            str = str2;
                                            mapArr[i4].put(str4, d.e(fVarArr, hVar2.g));
                                            break;
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case 8:
                                        case 11:
                                        default:
                                            if (z6) {
                                                Log.d(str5, "Data format isn't one of expected formats: " + i5);
                                            }
                                            break;
                                        case 9:
                                            i4 = i4;
                                            strArrSplit4 = strB.split(",", -1);
                                            length = strArrSplit4.length;
                                            iArr2 = new int[length];
                                            while (i12 < strArrSplit4.length) {
                                                iArr2[i12] = Integer.parseInt(strArrSplit4[i12]);
                                            }
                                            HashMap map16 = mapArr[i4];
                                            ByteOrder byteOrder16 = hVar2.g;
                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr3[i7] * length]);
                                            byteBufferWrap.order(byteOrder16);
                                            while (i13 < length) {
                                                byteBufferWrap.putInt(iArr2[i13]);
                                            }
                                            map16.put(str4, new d(byteBufferWrap.array(), i7, length));
                                            str = str;
                                            break;
                                        case 10:
                                            i14 = -1;
                                            strArrSplit5 = strB.split(",", -1);
                                            length2 = strArrSplit5.length;
                                            fVarArr2 = new f[length2];
                                            i15 = 0;
                                            while (i15 < strArrSplit5.length) {
                                                String[] strArrSplit18 = strArrSplit5[i15].split(str, i14);
                                                int i212 = i15;
                                                f[] fVarArr9 = fVarArr2;
                                                fVarArr9[i212] = new f((long) Double.parseDouble(strArrSplit18[0]), (long) Double.parseDouble(strArrSplit18[1]));
                                                i15 = i212 + 1;
                                                strArrSplit5 = strArrSplit5;
                                                fVarArr2 = fVarArr9;
                                                i4 = i4;
                                                i14 = -1;
                                            }
                                            i4 = i4;
                                            fVarArr3 = fVarArr2;
                                            HashMap map17 = mapArr[i4];
                                            ByteOrder byteOrder17 = hVar2.g;
                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr3[10] * length2]);
                                            byteBufferWrap2.order(byteOrder17);
                                            i16 = 0;
                                            while (i16 < length2) {
                                                f fVar7 = fVarArr3[i16];
                                                byteBufferWrap2.putInt((int) fVar7.f1436a);
                                                byteBufferWrap2.putInt((int) fVar7.f1437b);
                                                i16++;
                                                length2 = length2;
                                            }
                                            map17.put(str4, new d(byteBufferWrap2.array(), 10, length2));
                                            str = str;
                                            break;
                                        case 12:
                                            strArrSplit6 = strB.split(",", -1);
                                            length3 = strArrSplit6.length;
                                            dArr = new double[length3];
                                            while (i17 < strArrSplit6.length) {
                                                dArr[i17] = Double.parseDouble(strArrSplit6[i17]);
                                            }
                                            HashMap map18 = mapArr[i4];
                                            ByteOrder byteOrder18 = hVar2.g;
                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr3[c5] * length3]);
                                            byteBufferWrap3.order(byteOrder18);
                                            i18 = 0;
                                            while (i18 < length3) {
                                                double[] dArr7 = dArr;
                                                byteBufferWrap3.putDouble(dArr7[i18]);
                                                i18++;
                                                str5 = str5;
                                                dArr = dArr7;
                                            }
                                            str5 = str5;
                                            map18.put(str4, new d(byteBufferWrap3.array(), c5, length3));
                                            break;
                                    }
                                } else if (i6 == 1 || i6 == 7 || i6 == 2) {
                                    i5 = i6;
                                    switch (i5) {
                                        case 1:
                                            i4 = i4;
                                            str5 = str5;
                                            mapArr[i4].put(str4, d.a(strB));
                                            break;
                                        case 2:
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            i4 = i4;
                                            str5 = str5;
                                            mapArr[i4].put(str4, d.b(strB));
                                            break;
                                        case 3:
                                            i4 = i4;
                                            str5 = str5;
                                            strArrSplit = strB.split(",", -1);
                                            iArr = new int[strArrSplit.length];
                                            while (i8 < strArrSplit.length) {
                                                iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                            }
                                            mapArr[i4].put(str4, d.g(iArr, hVar2.g));
                                            break;
                                        case 4:
                                            i4 = i4;
                                            str5 = str5;
                                            strArrSplit2 = strB.split(",", -1);
                                            jArr = new long[strArrSplit2.length];
                                            while (i9 < strArrSplit2.length) {
                                                jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                            }
                                            mapArr[i4].put(str4, d.d(jArr, hVar2.g));
                                            break;
                                        case j.STRING_FIELD_NUMBER /* 5 */:
                                            i4 = i4;
                                            str5 = str5;
                                            str2 = str;
                                            i10 = -1;
                                            strArrSplit3 = strB.split(",", -1);
                                            fVarArr = new f[strArrSplit3.length];
                                            i11 = 0;
                                            while (i11 < strArrSplit3.length) {
                                                String[] strArrSplit19 = strArrSplit3[i11].split(str2, i10);
                                                int i213 = i11;
                                                fVarArr[i213] = new f((long) Double.parseDouble(strArrSplit19[0]), (long) Double.parseDouble(strArrSplit19[1]));
                                                i11 = i213 + 1;
                                                str2 = str2;
                                                i10 = -1;
                                            }
                                            str = str2;
                                            mapArr[i4].put(str4, d.e(fVarArr, hVar2.g));
                                            break;
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case 8:
                                        case 11:
                                        default:
                                            if (z6) {
                                                Log.d(str5, "Data format isn't one of expected formats: " + i5);
                                            }
                                            break;
                                        case 9:
                                            i4 = i4;
                                            strArrSplit4 = strB.split(",", -1);
                                            length = strArrSplit4.length;
                                            iArr2 = new int[length];
                                            while (i12 < strArrSplit4.length) {
                                                iArr2[i12] = Integer.parseInt(strArrSplit4[i12]);
                                            }
                                            HashMap map19 = mapArr[i4];
                                            ByteOrder byteOrder19 = hVar2.g;
                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr3[i7] * length]);
                                            byteBufferWrap.order(byteOrder19);
                                            while (i13 < length) {
                                                byteBufferWrap.putInt(iArr2[i13]);
                                            }
                                            map19.put(str4, new d(byteBufferWrap.array(), i7, length));
                                            str = str;
                                            break;
                                        case 10:
                                            i14 = -1;
                                            strArrSplit5 = strB.split(",", -1);
                                            length2 = strArrSplit5.length;
                                            fVarArr2 = new f[length2];
                                            i15 = 0;
                                            while (i15 < strArrSplit5.length) {
                                                String[] strArrSplit110 = strArrSplit5[i15].split(str, i14);
                                                int i214 = i15;
                                                f[] fVarArr10 = fVarArr2;
                                                fVarArr10[i214] = new f((long) Double.parseDouble(strArrSplit110[0]), (long) Double.parseDouble(strArrSplit110[1]));
                                                i15 = i214 + 1;
                                                strArrSplit5 = strArrSplit5;
                                                fVarArr2 = fVarArr10;
                                                i4 = i4;
                                                i14 = -1;
                                            }
                                            i4 = i4;
                                            fVarArr3 = fVarArr2;
                                            HashMap map110 = mapArr[i4];
                                            ByteOrder byteOrder110 = hVar2.g;
                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr3[10] * length2]);
                                            byteBufferWrap2.order(byteOrder110);
                                            i16 = 0;
                                            while (i16 < length2) {
                                                f fVar8 = fVarArr3[i16];
                                                byteBufferWrap2.putInt((int) fVar8.f1436a);
                                                byteBufferWrap2.putInt((int) fVar8.f1437b);
                                                i16++;
                                                length2 = length2;
                                            }
                                            map110.put(str4, new d(byteBufferWrap2.array(), 10, length2));
                                            str = str;
                                            break;
                                        case 12:
                                            strArrSplit6 = strB.split(",", -1);
                                            length3 = strArrSplit6.length;
                                            dArr = new double[length3];
                                            while (i17 < strArrSplit6.length) {
                                                dArr[i17] = Double.parseDouble(strArrSplit6[i17]);
                                            }
                                            HashMap map111 = mapArr[i4];
                                            ByteOrder byteOrder111 = hVar2.g;
                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr3[c5] * length3]);
                                            byteBufferWrap3.order(byteOrder111);
                                            i18 = 0;
                                            while (i18 < length3) {
                                                double[] dArr8 = dArr;
                                                byteBufferWrap3.putDouble(dArr8[i18]);
                                                i18++;
                                                str5 = str5;
                                                dArr = dArr8;
                                            }
                                            str5 = str5;
                                            map111.put(str4, new d(byteBufferWrap3.array(), c5, length3));
                                            break;
                                    }
                                } else if (z6) {
                                    StringBuilder sb = new StringBuilder("Given tag (");
                                    sb.append(str4);
                                    sb.append(") value didn't match with one of expected formats: ");
                                    String[] strArr = h.f1453Q;
                                    sb.append(strArr[i6]);
                                    sb.append(i5 == -1 ? "" : ", " + strArr[i5]);
                                    sb.append(" (guess: ");
                                    sb.append(strArr[((Integer) pairO.first).intValue()]);
                                    sb.append(((Integer) pairO.second).intValue() != -1 ? ", " + strArr[((Integer) pairO.second).intValue()] : "");
                                    sb.append(")");
                                    Log.d(str5, sb.toString());
                                } else {
                                    i4 = i4;
                                    str5 = str5;
                                }
                            } else {
                                mapArr[i4].remove(str4);
                            }
                            str5 = str5;
                        } else {
                            str5 = str5;
                        }
                        i4++;
                        str5 = str5;
                        c5 = '\f';
                        i19 = 9;
                    }
                }
            }
        }
        int i30 = hVar2.f1474c;
        if (i30 != 4 && i30 != 13 && i30 != 14) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (hVar2.f1473b == null && hVar2.f1472a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (hVar2.f1477h && hVar2.f1478i && !hVar2.f1479j) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        int i31 = hVar2.n;
        hVar2.f1482m = (i31 == 6 || i31 == 7) ? hVar2.m() : null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (hVar2.f1472a != null) {
                try {
                    fileInputStream2 = new FileInputStream(hVar2.f1472a);
                } catch (Exception e5) {
                    e = e5;
                    fileOutputStream = null;
                    fileInputStream = null;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th) {
                        th = th;
                        a.w(fileInputStream);
                        a.w(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                    fileInputStream = null;
                    a.w(fileInputStream);
                    a.w(fileOutputStream);
                    throw th;
                }
            } else {
                Os.lseek(hVar2.f1473b, 0L, OsConstants.SEEK_SET);
                fileInputStream2 = new FileInputStream(hVar2.f1473b);
            }
            FileInputStream fileInputStream5 = fileInputStream2;
            try {
                FileOutputStream fileOutputStream5 = new FileOutputStream(fileCreateTempFile);
                try {
                    a.B(fileInputStream5, fileOutputStream5);
                    a.w(fileInputStream5);
                    a.w(fileOutputStream5);
                    try {
                        try {
                            FileInputStream fileInputStream6 = new FileInputStream(fileCreateTempFile);
                            try {
                                if (hVar2.f1472a != null) {
                                    try {
                                        fileOutputStream4 = new FileOutputStream(hVar2.f1472a);
                                    } catch (Exception e6) {
                                        e = e6;
                                        fileInputStream3 = fileInputStream6;
                                        fileOutputStream2 = null;
                                        bufferedOutputStream = null;
                                        bufferedInputStream = null;
                                        try {
                                            fileInputStream4 = new FileInputStream(fileCreateTempFile);
                                            try {
                                                if (hVar2.f1472a != null) {
                                                    fileOutputStream3 = new FileOutputStream(hVar2.f1472a);
                                                } else {
                                                    Os.lseek(hVar2.f1473b, 0L, OsConstants.SEEK_SET);
                                                    fileOutputStream3 = new FileOutputStream(hVar2.f1473b);
                                                }
                                                fileOutputStream2 = fileOutputStream3;
                                                a.B(fileInputStream4, fileOutputStream2);
                                                try {
                                                    a.w(fileInputStream4);
                                                    a.w(fileOutputStream2);
                                                    throw new IOException("Failed to save new file", e);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z4 = false;
                                                    bufferedInputStream2 = bufferedInputStream;
                                                    a.w(bufferedInputStream2);
                                                    a.w(bufferedOutputStream);
                                                    if (!z4) {
                                                        fileCreateTempFile.delete();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                fileInputStream3 = fileInputStream4;
                                                try {
                                                    throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    z5 = true;
                                                    try {
                                                        a.w(fileInputStream3);
                                                        a.w(fileOutputStream2);
                                                        throw th;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        z4 = z5;
                                                        bufferedInputStream2 = bufferedInputStream;
                                                        a.w(bufferedInputStream2);
                                                        a.w(bufferedOutputStream);
                                                        if (!z4) {
                                                            fileCreateTempFile.delete();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                fileInputStream3 = fileInputStream4;
                                                z5 = false;
                                                a.w(fileInputStream3);
                                                a.w(fileOutputStream2);
                                                throw th;
                                            }
                                        } catch (Exception e8) {
                                            e = e8;
                                        } catch (Throwable th7) {
                                            th = th7;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        z4 = false;
                                        bufferedOutputStream = null;
                                        bufferedInputStream2 = null;
                                        a.w(bufferedInputStream2);
                                        a.w(bufferedOutputStream);
                                        if (!z4) {
                                            fileCreateTempFile.delete();
                                        }
                                        throw th;
                                    }
                                } else {
                                    Os.lseek(hVar2.f1473b, 0L, OsConstants.SEEK_SET);
                                    fileOutputStream4 = new FileOutputStream(hVar2.f1473b);
                                }
                                FileOutputStream fileOutputStream6 = fileOutputStream4;
                                try {
                                    bufferedInputStream2 = new BufferedInputStream(fileInputStream6);
                                    try {
                                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream6);
                                        try {
                                            int i32 = hVar2.f1474c;
                                            if (i32 == 4) {
                                                hVar2.z(bufferedInputStream2, bufferedOutputStream);
                                            } else if (i32 == 13) {
                                                hVar2.A(bufferedInputStream2, bufferedOutputStream);
                                            } else if (i32 == 14) {
                                                hVar2.B(bufferedInputStream2, bufferedOutputStream);
                                            }
                                            a.w(bufferedInputStream2);
                                            a.w(bufferedOutputStream);
                                            fileCreateTempFile.delete();
                                            hVar2.f1482m = null;
                                        } catch (Exception e9) {
                                            e = e9;
                                            fileOutputStream2 = fileOutputStream6;
                                            bufferedInputStream = bufferedInputStream2;
                                            fileInputStream3 = fileInputStream6;
                                            fileInputStream4 = new FileInputStream(fileCreateTempFile);
                                            if (hVar2.f1472a != null) {
                                                fileOutputStream3 = new FileOutputStream(hVar2.f1472a);
                                            } else {
                                                Os.lseek(hVar2.f1473b, 0L, OsConstants.SEEK_SET);
                                                fileOutputStream3 = new FileOutputStream(hVar2.f1473b);
                                            }
                                            fileOutputStream2 = fileOutputStream3;
                                            a.B(fileInputStream4, fileOutputStream2);
                                            a.w(fileInputStream4);
                                            a.w(fileOutputStream2);
                                            throw new IOException("Failed to save new file", e);
                                        } catch (Throwable th9) {
                                            th = th9;
                                            bufferedOutputStream = bufferedOutputStream;
                                            z4 = false;
                                            a.w(bufferedInputStream2);
                                            a.w(bufferedOutputStream);
                                            if (!z4) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        bufferedOutputStream = null;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        bufferedOutputStream = null;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    bufferedOutputStream = null;
                                    bufferedInputStream = null;
                                    fileInputStream3 = fileInputStream6;
                                    fileOutputStream2 = fileOutputStream6;
                                    fileInputStream4 = new FileInputStream(fileCreateTempFile);
                                    if (hVar2.f1472a != null) {
                                        fileOutputStream3 = new FileOutputStream(hVar2.f1472a);
                                    } else {
                                        Os.lseek(hVar2.f1473b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(hVar2.f1473b);
                                    }
                                    fileOutputStream2 = fileOutputStream3;
                                    a.B(fileInputStream4, fileOutputStream2);
                                    a.w(fileInputStream4);
                                    a.w(fileOutputStream2);
                                    throw new IOException("Failed to save new file", e);
                                }
                            } catch (Exception e12) {
                                e = e12;
                                fileOutputStream2 = null;
                                bufferedOutputStream = null;
                                bufferedInputStream = null;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            bufferedOutputStream = null;
                            bufferedInputStream2 = null;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        fileOutputStream2 = null;
                        fileInputStream3 = null;
                        bufferedOutputStream = null;
                        bufferedInputStream = null;
                    }
                } catch (Exception e14) {
                    e = e14;
                    fileInputStream = fileInputStream5;
                    fileOutputStream = fileOutputStream5;
                    throw new IOException("Failed to copy original file to temp file", e);
                } catch (Throwable th12) {
                    th = th12;
                    fileInputStream = fileInputStream5;
                    fileOutputStream = fileOutputStream5;
                    a.w(fileInputStream);
                    a.w(fileOutputStream);
                    throw th;
                }
            } catch (Exception e15) {
                e = e15;
                fileOutputStream = null;
                fileInputStream = fileInputStream5;
            } catch (Throwable th13) {
                th = th13;
                fileOutputStream = null;
                fileInputStream = fileInputStream5;
            }
        } catch (Exception e16) {
            e = e16;
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th14) {
            th = th14;
            fileOutputStream = null;
            fileInputStream = null;
        }
    }

    public static h1.e i(v0.h hVar, b bVar) {
        IOException iOException = (IOException) bVar.f227m;
        if (!(iOException instanceof u)) {
            return null;
        }
        int i4 = ((u) iOException).f3261m;
        if (i4 != 403 && i4 != 404 && i4 != 410 && i4 != 416 && i4 != 500 && i4 != 503) {
            return null;
        }
        if (hVar.a(1)) {
            return new h1.e(300000L, 1);
        }
        if (hVar.a(2)) {
            return new h1.e(60000L, 2);
        }
        return null;
    }

    public static long k(b bVar) {
        for (Throwable cause = (IOException) bVar.f227m; cause != null; cause = cause.getCause()) {
            if ((cause instanceof H) || (cause instanceof FileNotFoundException) || (cause instanceof r) || (cause instanceof m)) {
                return -9223372036854775807L;
            }
            if ((cause instanceof Z.i) && ((Z.i) cause).f3223k == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((bVar.f226l - 1) * 1000, 5000);
    }

    @Override // p077s0.n
    public long a() {
        throw new NoSuchElementException();
    }

    @Override // p017d2.i
    public void accept(Object obj, Object obj2) {
        c cVar;
        p084t2.d dVar = (p084t2.d) obj2;
        p060o2.h hVar = (p060o2.h) obj;
        p069q2.a aVar = new p069q2.a(Long.MAX_VALUE, 0, false, null);
        c[] cVarArrG = hVar.g();
        c cVar2 = null;
        if (cVarArrG != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= cVarArrG.length) {
                    cVar = null;
                    break;
                }
                cVar = cVarArrG[i4];
                if ("location_updates_with_callback".equals(cVar.f4334k)) {
                    break;
                } else {
                    i4++;
                }
            }
            if (cVar != null && cVar.a() >= 1) {
                w wVar = (w) hVar.p();
                p060o2.j jVar = new p060o2.j(4, null, new p060o2.d(1, dVar), null, null);
                Parcel parcelA = wVar.a();
                p060o2.b.b(parcelA, aVar);
                p060o2.b.b(parcelA, jVar);
                wVar.b(parcelA, 90);
                return;
            }
        }
        c[] cVarArrG2 = hVar.g();
        if (cVarArrG2 != null) {
            for (c cVar3 : cVarArrG2) {
                if ("get_last_location_with_request".equals(cVar3.f4334k)) {
                    cVar2 = cVar3;
                    break;
                }
            }
            if (cVar2 != null && cVar2.a() >= 1) {
                w wVar2 = (w) hVar.p();
                p060o2.d dVar2 = new p060o2.d(1, dVar);
                Parcel parcelA2 = wVar2.a();
                p060o2.b.b(parcelA2, aVar);
                parcelA2.writeStrongBinder(dVar2);
                wVar2.b(parcelA2, 82);
                return;
            }
        }
        w wVar3 = (w) hVar.p();
        Parcel parcelA3 = wVar3.a();
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                wVar3.f7330c.transact(7, parcelA3, parcelObtain, 0);
                parcelObtain.readException();
                parcelA3.recycle();
                Location location = (Location) p060o2.b.a(parcelObtain, Location.CREATOR);
                parcelObtain.recycle();
                dVar.a(location);
            } catch (RuntimeException e5) {
                parcelObtain.recycle();
                throw e5;
            }
        } catch (Throwable th) {
            parcelA3.recycle();
            throw th;
        }
    }

    @Override // p053n0.InterfaceC0283d
    public InterfaceC0284e b(int i4) throws IOException {
        J j4 = new J();
        J j5 = new J();
        try {
            j4.f7378k.g(V.i.l(0));
            int i5 = j4.i();
            boolean z4 = i5 % 2 == 0;
            j5.f7378k.g(V.i.l(z4 ? i5 + 1 : i5 - 1));
            if (z4) {
                j4.f7379l = j5;
                return j4;
            }
            j5.f7379l = j4;
            return j5;
        } catch (IOException e5) {
            d4.a.c(j4);
            d4.a.c(j5);
            throw e5;
        }
    }

    @Override // p053n0.InterfaceC0283d
    public InterfaceC0283d c() {
        return new I();
    }

    @Override // p077s0.n
    public long d() {
        throw new NoSuchElementException();
    }

    @Override // p104z0.q
    public void f() {
        throw new UnsupportedOperationException();
    }

    public String h(List list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.flush();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (IOException e5) {
            throw new RuntimeException(e5);
        }
    }

    public int j(int i4) {
        return i4 == 7 ? 6 : 3;
    }

    @Override // v0.k
    public void load() {
        synchronized (p094w0.b.f9043a) {
            Object obj = p094w0.b.f9044b;
            synchronized (obj) {
                if (p094w0.b.f9045c) {
                    return;
                }
                long jA = p094w0.b.a();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    p094w0.b.d = jA;
                    p094w0.b.f9045c = true;
                }
            }
        }
    }

    @Override // p077s0.n
    public boolean next() {
        return false;
    }

    @Override // p104z0.q
    public void o(y yVar) {
        throw new UnsupportedOperationException();
    }

    @Override // p104z0.q
    public F u(int i4, int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // v0.k
    public void e() {
    }
}
