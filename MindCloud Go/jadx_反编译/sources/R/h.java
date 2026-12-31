package R;

import A2.j;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final byte[] f1438A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final byte[] f1439B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final byte[] f1440C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final byte[] f1441D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f1442E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final byte[] f1443F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final byte[] f1444G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final byte[] f1445H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final byte[] f1446I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final byte[] f1447J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final byte[] f1448K;
    public static final byte[] L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final byte[] f1449M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final byte[] f1450N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final byte[] f1451O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final byte[] f1452P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final String[] f1453Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final int[] f1454R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final byte[] f1455S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final e f1456T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final e[][] f1457U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final e[] f1458V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final HashMap[] f1459W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final HashMap[] f1460X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final Set f1461Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final HashMap f1462Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Charset f1463a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final byte[] f1464b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final byte[] f1465c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Pattern f1466d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final Pattern f1467e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Pattern f1468f0;
    public static final boolean u = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f1469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f1470w;
    public static final byte[] x;
    public static final byte[] y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f1471z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileDescriptor f1473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1474c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap[] f1475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f1476f;
    public ByteOrder g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f1482m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1483o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1484p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1485q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1486r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d f1487s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1488t;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f1469v = new int[]{8, 8, 8};
        f1470w = new int[]{8};
        x = new byte[]{-1, -40, -1};
        y = new byte[]{102, 116, 121, 112};
        f1471z = new byte[]{109, 105, 102, 49};
        f1438A = new byte[]{104, 101, 105, 99};
        f1439B = new byte[]{97, 118, 105, 102};
        f1440C = new byte[]{97, 118, 105, 115};
        f1441D = new byte[]{79, 76, 89, 77, 80, 0};
        f1442E = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f1443F = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f1444G = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        f1445H = new byte[]{82, 73, 70, 70};
        f1446I = new byte[]{87, 69, 66, 80};
        f1447J = new byte[]{69, 88, 73, 70};
        f1448K = new byte[]{-99, 1, 42};
        L = "VP8X".getBytes(Charset.defaultCharset());
        f1449M = "VP8L".getBytes(Charset.defaultCharset());
        f1450N = "VP8 ".getBytes(Charset.defaultCharset());
        f1451O = "ANIM".getBytes(Charset.defaultCharset());
        f1452P = "ANMF".getBytes(Charset.defaultCharset());
        f1453Q = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f1454R = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f1455S = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f1456T = new e("StripOffsets", 273, 3);
        f1457U = new e[][]{eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, new e[]{new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)}, new e[]{new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)}, new e[]{new e("AspectFrame", 4371, 3)}, new e[]{new e("ColorSpace", 55, 3)}};
        f1458V = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f1459W = new HashMap[10];
        f1460X = new HashMap[10];
        f1461Y = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f1462Z = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f1463a0 = charsetForName;
        f1464b0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f1465c0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i4 = 0;
        while (true) {
            e[][] eVarArr6 = f1457U;
            if (i4 >= eVarArr6.length) {
                HashMap map = f1462Z;
                e[] eVarArr7 = f1458V;
                map.put(Integer.valueOf(eVarArr7[0].f1433a), 5);
                map.put(Integer.valueOf(eVarArr7[1].f1433a), 1);
                map.put(Integer.valueOf(eVarArr7[2].f1433a), 2);
                map.put(Integer.valueOf(eVarArr7[3].f1433a), 3);
                map.put(Integer.valueOf(eVarArr7[4].f1433a), 7);
                map.put(Integer.valueOf(eVarArr7[5].f1433a), 8);
                Pattern.compile(".*[1-9].*");
                f1466d0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f1467e0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f1468f0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f1459W[i4] = new HashMap();
            f1460X[i4] = new HashMap();
            for (e eVar : eVarArr6[i4]) {
                f1459W[i4].put(Integer.valueOf(eVar.f1433a), eVar);
                f1460X[i4].put(eVar.f1434b, eVar);
            }
            i4++;
        }
    }

    public h(String str) throws Throwable {
        boolean z4;
        e[][] eVarArr = f1457U;
        this.f1475e = new HashMap[eVarArr.length];
        this.f1476f = new HashSet(eVarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        this.f1472a = str;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                try {
                    Os.lseek(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                    z4 = true;
                } catch (Exception unused) {
                    if (u) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                    z4 = false;
                }
                if (z4) {
                    this.f1473b = fileInputStream2.getFD();
                } else {
                    this.f1473b = null;
                }
                r(fileInputStream2);
                p000a.a.w(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                p000a.a.w(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Pair o(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairO = o(strArrSplit[0]);
            if (((Integer) pairO.first).intValue() == 2) {
                return pairO;
            }
            for (int i4 = 1; i4 < strArrSplit.length; i4++) {
                Pair pairO2 = o(strArrSplit[i4]);
                int iIntValue = (((Integer) pairO2.first).equals(pairO.first) || ((Integer) pairO2.second).equals(pairO.first)) ? ((Integer) pairO.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairO.second).intValue() == -1 || !(((Integer) pairO2.first).equals(pairO.second) || ((Integer) pairO2.second).equals(pairO.second))) ? -1 : ((Integer) pairO.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairO = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairO = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairO;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j4 = Long.parseLong(str);
                    if (j4 < 0 || j4 > 65535) {
                        return j4 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j5 = (long) Double.parseDouble(strArrSplit2[0]);
                long j6 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j5 >= 0 && j6 >= 0) {
                    if (j5 <= 2147483647L && j6 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static ByteOrder u(b bVar) throws IOException {
        short s4 = bVar.readShort();
        boolean z4 = u;
        if (s4 == 18761) {
            if (z4) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s4 == 19789) {
            if (z4) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s4));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0088 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0041 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0075 -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0041
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void A(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = R.h.u
            if (r0 == 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "savePngAttributes starting with (inputStream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", outputStream: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExifInterface"
            android.util.Log.d(r1, r0)
        L24:
            R.b r0 = new R.b
            r0.<init>(r9)
            R.c r9 = new R.c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = R.h.f1443F
            int r10 = r10.length
            p000a.a.A(r0, r9, r10)
            R.d r10 = r8.f1487s
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L40
            boolean r10 = r8.f1488t
            if (r10 == 0) goto L75
        L40:
            r10 = r1
        L41:
            if (r1 != 0) goto L4a
            if (r10 == 0) goto L46
            goto L4a
        L46:
            p000a.a.B(r0, r9)
            return
        L4a:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L77
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            p000a.a.A(r0, r9, r3)
            int r3 = r8.f1483o
            if (r3 != 0) goto L6a
            r8.H(r9)
            r1 = r2
        L6a:
            R.d r3 = r8.f1487s
            if (r3 == 0) goto L41
            boolean r3 = r8.f1488t
            if (r3 != 0) goto L41
            r8.I(r9)
        L75:
            r10 = r2
            goto L41
        L77:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L88
            if (r1 == 0) goto L88
            r8.H(r9)
            int r3 = r3 + 4
            r0.a(r3)
            r1 = r2
            goto L41
        L88:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lba
            byte[] r5 = R.h.f1444G
            int r6 = r5.length
            if (r3 < r6) goto Lba
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lad
            R.d r10 = r8.f1487s
            if (r10 == 0) goto La9
            r8.I(r9)
        La9:
            r0.a(r6)
            goto L75
        Lad:
            r9.b(r3)
            r9.b(r4)
            r9.write(r7)
            p000a.a.A(r0, r9, r6)
            goto L41
        Lba:
            r9.b(r3)
            r9.b(r4)
            int r3 = r3 + 4
            p000a.a.A(r0, r9, r3)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: R.h.A(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void B(java.io.BufferedInputStream r23, java.io.BufferedOutputStream r24) {
        /*
            Method dump skipped, instruction units count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R.h.B(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    public final void C(b bVar) throws IOException {
        String str;
        d dVar;
        int i4;
        HashMap map = this.f1475e[4];
        d dVar2 = (d) map.get("Compression");
        if (dVar2 == null) {
            this.n = 6;
            p(bVar, map);
            return;
        }
        int i5 = dVar2.i(this.g);
        this.n = i5;
        int i6 = 1;
        if (i5 != 1) {
            if (i5 == 6) {
                p(bVar, map);
                return;
            } else if (i5 != 7) {
                return;
            }
        }
        d dVar3 = (d) map.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (dVar3 != null) {
            int[] iArr = (int[]) dVar3.k(this.g);
            int[] iArr2 = f1469v;
            if (Arrays.equals(iArr2, iArr) || (this.f1474c == 3 && (dVar = (d) map.get("PhotometricInterpretation")) != null && (((i4 = dVar.i(this.g)) == 1 && Arrays.equals(iArr, f1470w)) || (i4 == 6 && Arrays.equals(iArr, iArr2))))) {
                d dVar4 = (d) map.get("StripOffsets");
                d dVar5 = (d) map.get("StripByteCounts");
                if (dVar4 == null || dVar5 == null) {
                    return;
                }
                long[] jArrZ = p000a.a.z(dVar4.k(this.g));
                long[] jArrZ2 = p000a.a.z(dVar5.k(this.g));
                if (jArrZ == null || jArrZ.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrZ2 == null || jArrZ2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrZ.length != jArrZ2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j4 = 0;
                for (long j5 : jArrZ2) {
                    j4 += j5;
                }
                int i7 = (int) j4;
                byte[] bArr = new byte[i7];
                this.f1479j = true;
                this.f1478i = true;
                this.f1477h = true;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i8 < jArrZ.length) {
                    int i11 = (int) jArrZ[i8];
                    int i12 = (int) jArrZ2[i8];
                    if (i8 < jArrZ.length - i6) {
                        str = str2;
                        if (i11 + i12 != jArrZ[i8 + 1]) {
                            this.f1479j = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i13 = i11 - i9;
                    if (i13 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        bVar.a(i13);
                        int i14 = i9 + i13;
                        byte[] bArr2 = new byte[i12];
                        try {
                            bVar.readFully(bArr2);
                            i9 = i14 + i12;
                            System.arraycopy(bArr2, 0, bArr, i10, i12);
                            i10 += i12;
                            i8++;
                            str2 = str3;
                            i6 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i12 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i13 + " bytes.");
                        return;
                    }
                }
                this.f1482m = bArr;
                if (this.f1479j) {
                    this.f1480k = (int) jArrZ[0];
                    this.f1481l = i7;
                    return;
                }
                return;
            }
        }
        if (u) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void D(int i4, int i5) {
        HashMap[] mapArr = this.f1475e;
        boolean zIsEmpty = mapArr[i4].isEmpty();
        boolean z4 = u;
        if (zIsEmpty || mapArr[i5].isEmpty()) {
            if (z4) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = (d) mapArr[i4].get("ImageLength");
        d dVar2 = (d) mapArr[i4].get("ImageWidth");
        d dVar3 = (d) mapArr[i5].get("ImageLength");
        d dVar4 = (d) mapArr[i5].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (z4) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (z4) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i6 = dVar.i(this.g);
        int i7 = dVar2.i(this.g);
        int i8 = dVar3.i(this.g);
        int i9 = dVar4.i(this.g);
        if (i6 >= i8 || i7 >= i9) {
            return;
        }
        HashMap map = mapArr[i4];
        mapArr[i4] = mapArr[i5];
        mapArr[i5] = map;
    }

    public final void E(g gVar, int i4) throws IOException {
        d dVarF;
        d dVarF2;
        HashMap[] mapArr = this.f1475e;
        d dVar = (d) mapArr[i4].get("DefaultCropSize");
        d dVar2 = (d) mapArr[i4].get("SensorTopBorder");
        d dVar3 = (d) mapArr[i4].get("SensorLeftBorder");
        d dVar4 = (d) mapArr[i4].get("SensorBottomBorder");
        d dVar5 = (d) mapArr[i4].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f1430a == 5) {
                f[] fVarArr = (f[]) dVar.k(this.g);
                if (fVarArr == null || fVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                } else {
                    dVarF = d.e(new f[]{fVarArr[0]}, this.g);
                    dVarF2 = d.e(new f[]{fVarArr[1]}, this.g);
                }
            } else {
                int[] iArr = (int[]) dVar.k(this.g);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                dVarF = d.f(iArr[0], this.g);
                dVarF2 = d.f(iArr[1], this.g);
            }
            mapArr[i4].put("ImageWidth", dVarF);
            mapArr[i4].put("ImageLength", dVarF2);
            return;
        }
        if (dVar2 != null && dVar3 != null && dVar4 != null && dVar5 != null) {
            int i5 = dVar2.i(this.g);
            int i6 = dVar4.i(this.g);
            int i7 = dVar5.i(this.g);
            int i8 = dVar3.i(this.g);
            if (i6 <= i5 || i7 <= i8) {
                return;
            }
            d dVarF3 = d.f(i6 - i5, this.g);
            d dVarF4 = d.f(i7 - i8, this.g);
            mapArr[i4].put("ImageLength", dVarF3);
            mapArr[i4].put("ImageWidth", dVarF4);
            return;
        }
        d dVar6 = (d) mapArr[i4].get("ImageLength");
        d dVar7 = (d) mapArr[i4].get("ImageWidth");
        if (dVar6 == null || dVar7 == null) {
            d dVar8 = (d) mapArr[i4].get("JPEGInterchangeFormat");
            d dVar9 = (d) mapArr[i4].get("JPEGInterchangeFormatLength");
            if (dVar8 == null || dVar9 == null) {
                return;
            }
            int i9 = dVar8.i(this.g);
            int i10 = dVar8.i(this.g);
            gVar.b(i9);
            byte[] bArr = new byte[i10];
            gVar.readFully(bArr);
            e(new b(bArr), i9, i4);
        }
    }

    public final void F() {
        D(0, 5);
        D(0, 4);
        D(5, 4);
        HashMap[] mapArr = this.f1475e;
        d dVar = (d) mapArr[1].get("PixelXDimension");
        d dVar2 = (d) mapArr[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            mapArr[0].put("ImageWidth", dVar);
            mapArr[0].put("ImageLength", dVar2);
        }
        if (mapArr[4].isEmpty() && q(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!q(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        y("ThumbnailOrientation", 0, "Orientation");
        y("ThumbnailImageLength", 0, "ImageLength");
        y("ThumbnailImageWidth", 0, "ImageWidth");
        y("ThumbnailOrientation", 5, "Orientation");
        y("ThumbnailImageLength", 5, "ImageLength");
        y("ThumbnailImageWidth", 5, "ImageWidth");
        y("Orientation", 4, "ThumbnailOrientation");
        y("ImageLength", 4, "ThumbnailImageLength");
        y("ImageWidth", 4, "ThumbnailImageWidth");
    }

    public final int G(c cVar) throws IOException {
        HashMap[] mapArr;
        int i4;
        int[] iArr;
        int i5;
        e[][] eVarArr = f1457U;
        int[] iArr2 = new int[eVarArr.length];
        int[] iArr3 = new int[eVarArr.length];
        e[] eVarArr2 = f1458V;
        for (e eVar : eVarArr2) {
            x(eVar.f1434b);
        }
        if (this.f1477h) {
            if (this.f1478i) {
                x("StripOffsets");
                x("StripByteCounts");
            } else {
                x("JPEGInterchangeFormat");
                x("JPEGInterchangeFormatLength");
            }
        }
        int i6 = 0;
        while (true) {
            int length = eVarArr.length;
            mapArr = this.f1475e;
            if (i6 >= length) {
                break;
            }
            Iterator it = mapArr[i6].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
            i6++;
        }
        if (mapArr[1].isEmpty()) {
            i4 = 1;
        } else {
            i4 = 1;
            mapArr[0].put(eVarArr2[1].f1434b, d.c(0L, this.g));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[r7].put(eVarArr2[2].f1434b, d.c(0L, this.g));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[i4].put(eVarArr2[3].f1434b, d.c(0L, this.g));
        }
        int i7 = 4;
        if (this.f1477h) {
            if (this.f1478i) {
                mapArr[4].put("StripOffsets", d.f(0, this.g));
                mapArr[4].put("StripByteCounts", d.f(this.f1481l, this.g));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.c(0L, this.g));
                mapArr[4].put("JPEGInterchangeFormatLength", d.c(this.f1481l, this.g));
            }
        }
        int i8 = 0;
        while (true) {
            int length2 = eVarArr.length;
            iArr = f1454R;
            if (i8 >= length2) {
                break;
            }
            Iterator it2 = mapArr[i8].entrySet().iterator();
            int i9 = 0;
            while (it2.hasNext()) {
                d dVar = (d) ((Map.Entry) it2.next()).getValue();
                dVar.getClass();
                int i10 = iArr[dVar.f1430a] * dVar.f1431b;
                if (i10 > 4) {
                    i9 += i10;
                }
            }
            iArr3[i8] = iArr3[i8] + i9;
            i8++;
        }
        int size = 8;
        for (int i11 = 0; i11 < eVarArr.length; i11++) {
            if (!mapArr[i11].isEmpty()) {
                iArr2[i11] = size;
                size = (mapArr[i11].size() * 12) + 6 + iArr3[i11] + size;
            }
        }
        if (this.f1477h) {
            if (this.f1478i) {
                mapArr[4].put("StripOffsets", d.f(size, this.g));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.c(size, this.g));
            }
            this.f1480k = size;
            size += this.f1481l;
        }
        if (this.f1474c == 4) {
            size += 8;
        }
        if (u) {
            for (int i12 = 0; i12 < eVarArr.length; i12++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i12), Integer.valueOf(iArr2[i12]), Integer.valueOf(mapArr[i12].size()), Integer.valueOf(iArr3[i12]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[i4].isEmpty()) {
            mapArr[0].put(eVarArr2[i4].f1434b, d.c(iArr2[i4], this.g));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[0].put(eVarArr2[r6].f1434b, d.c(iArr2[2], this.g));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[i4].put(eVarArr2[r6].f1434b, d.c(iArr2[3], this.g));
        }
        int i13 = this.f1474c;
        if (i13 == 4) {
            if (size > 65535) {
                throw new IllegalStateException(j.j("Size of exif data (", size, " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            cVar.e(size);
            cVar.write(f1464b0);
        } else if (i13 == 13) {
            cVar.b(size);
            cVar.b(1700284774);
        } else if (i13 == 14) {
            cVar.write(f1447J);
            cVar.b(size);
        }
        int size2 = cVar.f1428k.size();
        cVar.c(this.g == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.f1429l = this.g;
        cVar.e(42);
        cVar.d(8L);
        int i14 = 0;
        while (i14 < eVarArr.length) {
            if (mapArr[i14].isEmpty()) {
                i5 = i7;
            } else {
                cVar.e(mapArr[i14].size());
                int size3 = (mapArr[i14].size() * 12) + iArr2[i14] + 2 + i7;
                for (Map.Entry entry : mapArr[i14].entrySet()) {
                    int i15 = ((e) f1460X[i14].get(entry.getKey())).f1433a;
                    d dVar2 = (d) entry.getValue();
                    dVar2.getClass();
                    int i16 = dVar2.f1431b;
                    int i17 = dVar2.f1430a;
                    int i18 = iArr[i17] * i16;
                    cVar.e(i15);
                    cVar.e(i17);
                    cVar.b(i16);
                    if (i18 > 4) {
                        cVar.d(size3);
                        size3 += i18;
                    } else {
                        cVar.write(dVar2.d);
                        if (i18 < 4) {
                            while (i18 < 4) {
                                cVar.a(0);
                                i18++;
                            }
                        }
                    }
                    i7 = 4;
                }
                int i19 = i7;
                if (i14 != 0 || mapArr[i19].isEmpty()) {
                    cVar.d(0L);
                } else {
                    cVar.d(iArr2[i19]);
                }
                Iterator it3 = mapArr[i14].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((d) ((Map.Entry) it3.next()).getValue()).d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
                i5 = 4;
            }
            i14++;
            i7 = i5;
        }
        if (this.f1477h) {
            cVar.write(m());
        }
        if (this.f1474c == 14 && size % 2 == i4) {
            cVar.a(0);
        }
        cVar.f1429l = ByteOrder.BIG_ENDIAN;
        return size2;
    }

    public final void H(c cVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f1483o = cVar.f1428k.size() + G(new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.b((int) crc32.getValue());
    }

    public final void I(c cVar) throws IOException {
        cVar.b(this.f1487s.d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.b(1767135348);
        crc32.update(105);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = f1444G;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f1487s.d);
        crc32.update(this.f1487s.d);
        cVar.b((int) crc32.getValue());
        this.f1488t = true;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.f1475e;
        if (strB != null && b("DateTime") == null) {
            mapArr[0].put("DateTime", d.b(strB));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", d.c(0L, this.g));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", d.c(0L, this.g));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", d.c(0L, this.g));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", d.c(0L, this.g));
        }
    }

    public final String b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarC = c(str);
        if (dVarC != null) {
            int i4 = dVarC.f1430a;
            if (str.equals("GPSTimeStamp")) {
                if (i4 != 5 && i4 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i4);
                    return null;
                }
                f[] fVarArr = (f[]) dVarC.k(this.g);
                if (fVarArr == null || fVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                    return null;
                }
                f fVar = fVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (fVar.f1436a / fVar.f1437b));
                f fVar2 = fVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (fVar2.f1436a / fVar2.f1437b));
                f fVar3 = fVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f1436a / fVar3.f1437b)));
            }
            if (!f1461Y.contains(str)) {
                return dVarC.j(this.g);
            }
            try {
                return Double.toString(dVarC.h(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final d c(String str) {
        d dVar;
        int i4;
        d dVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (u) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i4 = this.f1474c) != 4 && ((i4 == 9 || i4 == 15 || i4 == 12 || i4 == 13) && (dVar2 = this.f1487s) != null)) {
            return dVar2;
        }
        for (int i5 = 0; i5 < f1457U.length; i5++) {
            d dVar3 = (d) this.f1475e[i5].get(str);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        if (!"Xmp".equals(str) || (dVar = this.f1487s) == null) {
            return null;
        }
        return dVar;
    }

    public final void d(g gVar, int i4) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i5;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i4 == 15 && i6 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f1475e;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", d.f(Integer.parseInt(strExtractMetadata), this.g));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", d.f(Integer.parseInt(strExtractMetadata3), this.g));
                }
                if (strExtractMetadata2 != null) {
                    int i7 = Integer.parseInt(strExtractMetadata2);
                    if (i7 == 90) {
                        i5 = 6;
                    } else if (i7 != 180) {
                        i5 = i7 != 270 ? 1 : 8;
                    } else {
                        i5 = 3;
                    }
                    mapArr[0].put("Orientation", d.f(i5, this.g));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i8 = Integer.parseInt(strExtractMetadata4);
                    int i9 = Integer.parseInt(strExtractMetadata5);
                    if (i9 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.b(i8);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i10 = i8 + 6;
                    int i11 = i9 - 6;
                    if (!Arrays.equals(bArr, f1464b0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i11];
                    gVar.readFully(bArr2);
                    this.f1483o = i10;
                    v(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata8);
                    int i13 = Integer.parseInt(strExtractMetadata9);
                    long j4 = i12;
                    gVar.b(j4);
                    byte[] bArr3 = new byte[i13];
                    gVar.readFully(bArr3);
                    this.f1487s = new d(j4, bArr3, 1, i13);
                    this.f1488t = true;
                }
                if (u) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e5) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e5);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(R.b r22, int r23, int r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R.h.e(R.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0142  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:119:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x0166  */
    /* JADX WARN: Code duplicated, block: B:124:0x016d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0176 A[LOOP:2: B:122:0x0168->B:127:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x017f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0186  */
    /* JADX WARN: Code duplicated, block: B:138:0x018f A[LOOP:3: B:133:0x0181->B:138:0x018f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x0199  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a3 A[LOOP:4: B:140:0x0194->B:145:0x01a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x01a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:174:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x018c A[EDGE_INSN: B:183:0x018c->B:137:0x018c BREAK  A[LOOP:3: B:133:0x0181->B:138:0x018f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x01a6 A[EDGE_INSN: B:184:0x01a6->B:146:0x01a6 BREAK  A[LOOP:4: B:140:0x0194->B:145:0x01a3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x018c A[EDGE_INSN: B:185:0x018c->B:137:0x018c BREAK  A[LOOP:3: B:133:0x0181->B:138:0x018f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x012b A[RETURN] */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        b bVar;
        int i4;
        b bVar2;
        int i5;
        b bVar3;
        b bVar4;
        int i6;
        b bVar5;
        b bVar6;
        int i7;
        int i8;
        byte[] bArr;
        int i9;
        int i10;
        byte[] bArr2;
        int i11;
        byte[] bArr3;
        b bVar7;
        short s4;
        long j4;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i12 = 0;
        while (true) {
            byte[] bArr5 = x;
            if (i12 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i12] != bArr5[i12]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i13 = 0; i13 < bytes.length; i13++) {
                    if (bArr4[i13] != bytes[i13]) {
                        int i14 = 1;
                        try {
                            bVar2 = new b(bArr4);
                            try {
                                try {
                                    long j5 = bVar2.readInt();
                                    byte[] bArr6 = new byte[4];
                                    bVar2.readFully(bArr6);
                                    if (Arrays.equals(bArr6, y)) {
                                        if (j5 == 1) {
                                            j5 = bVar2.readLong();
                                            j4 = 16;
                                            if (j5 < 16) {
                                                bVar2.close();
                                                i4 = 0;
                                                i5 = 0;
                                            }
                                        } else {
                                            j4 = 8;
                                        }
                                        i4 = 0;
                                        long j6 = 5000;
                                        if (j5 > j6) {
                                            j5 = j6;
                                        }
                                        long j7 = j5 - j4;
                                        if (j7 >= 8) {
                                            try {
                                                byte[] bArr7 = new byte[4];
                                                long j8 = 0;
                                                boolean z4 = false;
                                                boolean z5 = false;
                                                boolean z6 = false;
                                                while (true) {
                                                    if (j8 < j7 / 4) {
                                                        try {
                                                            bVar2.readFully(bArr7);
                                                            if (j8 != 1) {
                                                                if (Arrays.equals(bArr7, f1471z)) {
                                                                    z4 = true;
                                                                } else if (Arrays.equals(bArr7, f1438A)) {
                                                                    z5 = true;
                                                                } else if (Arrays.equals(bArr7, f1439B) || Arrays.equals(bArr7, f1440C)) {
                                                                    z6 = true;
                                                                }
                                                                if (!z4) {
                                                                    continue;
                                                                } else if (z5) {
                                                                    bVar2.close();
                                                                    i5 = 12;
                                                                } else if (z6) {
                                                                    bVar2.close();
                                                                    i5 = 15;
                                                                }
                                                            }
                                                            j8++;
                                                        } catch (EOFException unused) {
                                                            bVar2.close();
                                                            i5 = i4;
                                                        }
                                                    }
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                if (u) {
                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                }
                                                if (bVar2 != null) {
                                                }
                                                i5 = i4;
                                                if (i5 != 0) {
                                                    return i5;
                                                }
                                                try {
                                                    bVar4 = new b(bArr4);
                                                    try {
                                                        ByteOrder byteOrderU = u(bVar4);
                                                        this.g = byteOrderU;
                                                        bVar4.f1426m = byteOrderU;
                                                        s4 = bVar4.readShort();
                                                        if (s4 != 20306) {
                                                            i6 = 1;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        bVar4.close();
                                                    } catch (Exception unused2) {
                                                        if (bVar4 != null) {
                                                            bVar4.close();
                                                        }
                                                        i6 = i4;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        bVar3 = bVar4;
                                                        if (bVar3 != null) {
                                                            bVar3.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception unused3) {
                                                    bVar4 = null;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    bVar3 = null;
                                                }
                                                if (i6 != 0) {
                                                    return 7;
                                                }
                                                try {
                                                    bVar7 = new b(bArr4);
                                                    try {
                                                        ByteOrder byteOrderU2 = u(bVar7);
                                                        this.g = byteOrderU2;
                                                        bVar7.f1426m = byteOrderU2;
                                                        if (bVar7.readShort() == 85) {
                                                            i7 = 1;
                                                        } else {
                                                            i7 = i4;
                                                        }
                                                        bVar7.close();
                                                    } catch (Exception unused4) {
                                                        bVar6 = bVar7;
                                                        if (bVar6 != null) {
                                                            bVar6.close();
                                                        }
                                                        i7 = i4;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        bVar5 = bVar7;
                                                        if (bVar5 != null) {
                                                            bVar5.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception unused5) {
                                                    bVar6 = null;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    bVar5 = null;
                                                }
                                                if (i7 != 0) {
                                                    return 10;
                                                }
                                                i8 = i4;
                                                while (true) {
                                                    bArr = f1443F;
                                                    if (i8 < bArr.length) {
                                                        i9 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i8] != bArr[i8]) {
                                                        i9 = i4;
                                                        break;
                                                    }
                                                    i8++;
                                                }
                                                if (i9 != 0) {
                                                    return 13;
                                                }
                                                i10 = i4;
                                                while (true) {
                                                    bArr2 = f1445H;
                                                    if (i10 < bArr2.length) {
                                                        i11 = i4;
                                                        while (true) {
                                                            bArr3 = f1446I;
                                                            if (i11 >= bArr3.length) {
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i11 + 4] != bArr3[i11]) {
                                                                break;
                                                            }
                                                            i11++;
                                                        }
                                                        if (i14 != 0) {
                                                            return 14;
                                                        }
                                                        return i4;
                                                    }
                                                    if (bArr4[i10] != bArr2[i10]) {
                                                        break;
                                                    }
                                                    i10++;
                                                }
                                                i14 = i4;
                                                if (i14 != 0) {
                                                    return 14;
                                                }
                                                return i4;
                                            }
                                        }
                                        bVar2.close();
                                        i5 = i4;
                                    } else {
                                        bVar2.close();
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    i4 = 0;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                bVar = bVar2;
                                if (bVar != null) {
                                    bVar.close();
                                }
                                throw th;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            i4 = 0;
                            bVar2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            bVar = null;
                        }
                        if (i5 != 0) {
                            return i5;
                        }
                        bVar4 = new b(bArr4);
                        ByteOrder byteOrderU3 = u(bVar4);
                        this.g = byteOrderU3;
                        bVar4.f1426m = byteOrderU3;
                        s4 = bVar4.readShort();
                        if (s4 != 20306 || s4 == 21330) {
                            i6 = 1;
                        } else {
                            i6 = i4;
                        }
                        bVar4.close();
                        if (i6 != 0) {
                            return 7;
                        }
                        bVar7 = new b(bArr4);
                        ByteOrder byteOrderU4 = u(bVar7);
                        this.g = byteOrderU4;
                        bVar7.f1426m = byteOrderU4;
                        if (bVar7.readShort() == 85) {
                            i7 = 1;
                        } else {
                            i7 = i4;
                        }
                        bVar7.close();
                        if (i7 != 0) {
                            return 10;
                        }
                        i8 = i4;
                        while (true) {
                            bArr = f1443F;
                            if (i8 < bArr.length) {
                                i9 = 1;
                                break;
                            }
                            if (bArr4[i8] != bArr[i8]) {
                                i9 = i4;
                                break;
                            }
                            i8++;
                        }
                        if (i9 != 0) {
                            return 13;
                        }
                        i10 = i4;
                        while (true) {
                            bArr2 = f1445H;
                            if (i10 < bArr2.length) {
                                i11 = i4;
                                while (true) {
                                    bArr3 = f1446I;
                                    if (i11 >= bArr3.length) {
                                        break;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i11 + 4] != bArr3[i11]) {
                                        break;
                                        break;
                                    }
                                    i11++;
                                }
                                if (i14 != 0) {
                                    return 14;
                                }
                                return i4;
                            }
                            if (bArr4[i10] != bArr2[i10]) {
                                break;
                                break;
                            }
                            i10++;
                        }
                        i14 = i4;
                        if (i14 != 0) {
                            return 14;
                        }
                        return i4;
                    }
                }
                return 9;
            }
            i12++;
        }
    }

    public final void g(g gVar) throws IOException {
        int i4;
        int i5;
        j(gVar);
        HashMap[] mapArr = this.f1475e;
        d dVar = (d) mapArr[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.d);
            gVar2.f1426m = this.g;
            byte[] bArr = f1441D;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.b(0L);
            byte[] bArr3 = f1442E;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.b(12L);
            }
            w(gVar2, 6);
            d dVar2 = (d) mapArr[7].get("PreviewImageStart");
            d dVar3 = (d) mapArr[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", dVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = (d) mapArr[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.k(this.g);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i6 = iArr[2];
                int i7 = iArr[0];
                if (i6 <= i7 || (i4 = iArr[3]) <= (i5 = iArr[1])) {
                    return;
                }
                int i8 = (i6 - i7) + 1;
                int i9 = (i4 - i5) + 1;
                if (i8 < i9) {
                    int i10 = i8 + i9;
                    i9 = i10 - i9;
                    i8 = i10 - i9;
                }
                d dVarF = d.f(i8, this.g);
                d dVarF2 = d.f(i9, this.g);
                mapArr[0].put("ImageWidth", dVarF);
                mapArr[0].put("ImageLength", dVarF2);
            }
        }
    }

    public final void h(b bVar) throws IOException {
        if (u) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f1426m = ByteOrder.BIG_ENDIAN;
        int i4 = bVar.f1425l;
        bVar.a(f1443F.length);
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            if (z4 && z5) {
                break;
            }
            try {
                int i5 = bVar.readInt();
                int i6 = bVar.readInt();
                int i7 = bVar.f1425l;
                int i8 = i7 + i5 + 4;
                int i9 = i7 - i4;
                if (i9 == 16 && i6 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i6 == 1229278788) {
                    break;
                }
                if (i6 == 1700284774 && !z4) {
                    this.f1483o = i9;
                    byte[] bArr = new byte[i5];
                    bVar.readFully(bArr);
                    int i10 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i6 >>> 24);
                    crc32.update(i6 >>> 16);
                    crc32.update(i6 >>> 8);
                    crc32.update(i6);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i10) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i10 + ", calculated CRC value: " + crc32.getValue());
                    }
                    v(bArr, 0);
                    F();
                    C(new b(bArr));
                    z4 = true;
                } else if (i6 == 1767135348 && !z5) {
                    byte[] bArr2 = f1444G;
                    if (i5 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i11 = bVar.f1425l - i4;
                            int i12 = i5 - length;
                            byte[] bArr4 = new byte[i12];
                            bVar.readFully(bArr4);
                            this.f1487s = new d(i11, bArr4, 1, i12);
                            z5 = true;
                        }
                    }
                }
                bVar.a(i8 - bVar.f1425l);
            } catch (EOFException e5) {
                throw new IOException("Encountered corrupt PNG file.", e5);
            }
        }
        this.f1488t = z5;
    }

    public final void i(b bVar) throws IOException {
        boolean z4 = u;
        if (z4) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i4 = ByteBuffer.wrap(bArr).getInt();
        int i5 = ByteBuffer.wrap(bArr2).getInt();
        int i6 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i5];
        bVar.a(i4 - bVar.f1425l);
        bVar.readFully(bArr4);
        e(new b(bArr4), i4, 5);
        bVar.a(i6 - bVar.f1425l);
        bVar.f1426m = ByteOrder.BIG_ENDIAN;
        int i7 = bVar.readInt();
        if (z4) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i7);
        }
        for (int i8 = 0; i8 < i7; i8++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f1456T.f1433a) {
                short s4 = bVar.readShort();
                short s5 = bVar.readShort();
                d dVarF = d.f(s4, this.g);
                d dVarF2 = d.f(s5, this.g);
                HashMap[] mapArr = this.f1475e;
                mapArr[0].put("ImageLength", dVarF);
                mapArr[0].put("ImageWidth", dVarF2);
                if (z4) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s4) + ", width: " + ((int) s5));
                    return;
                }
                return;
            }
            bVar.a(unsignedShort2);
        }
    }

    public final void j(g gVar) throws IOException {
        s(gVar);
        w(gVar, 0);
        E(gVar, 0);
        E(gVar, 5);
        E(gVar, 4);
        F();
        if (this.f1474c == 8) {
            HashMap[] mapArr = this.f1475e;
            d dVar = (d) mapArr[1].get("MakerNote");
            if (dVar != null) {
                g gVar2 = new g(dVar.d);
                gVar2.f1426m = this.g;
                gVar2.a(6);
                w(gVar2, 9);
                d dVar2 = (d) mapArr[9].get("ColorSpace");
                if (dVar2 != null) {
                    mapArr[1].put("ColorSpace", dVar2);
                }
            }
        }
    }

    public final void k(g gVar) throws IOException {
        if (u) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        j(gVar);
        HashMap[] mapArr = this.f1475e;
        d dVar = (d) mapArr[0].get("JpgFromRaw");
        if (dVar != null) {
            e(new b(dVar.d), (int) dVar.f1432c, 5);
        }
        d dVar2 = (d) mapArr[0].get("ISO");
        d dVar3 = (d) mapArr[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", dVar2);
    }

    public final boolean l(g gVar) throws IOException {
        byte[] bArr = f1464b0;
        byte[] bArr2 = new byte[bArr.length];
        gVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i4 = 0;
        while (true) {
            if (i4 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i5 = gVar.f1424k.read(bArrCopyOf, i4, bArrCopyOf.length - i4);
            if (i5 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i4);
                this.f1483o = bArr.length;
                v(bArrCopyOf2, 0);
                return true;
            }
            i4 += i5;
            gVar.f1425l += i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final byte[] m() throws Throwable {
        FileDescriptor fileDescriptor;
        FileInputStream fileInputStream;
        FileDescriptor fileDescriptor2;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        if (this.f1477h) {
            byte[] bArr = this.f1482m;
            if (bArr != null) {
                return bArr;
            }
            try {
                if (this.f1472a != null) {
                    fileInputStream2 = new FileInputStream(this.f1472a);
                    fileDescriptor = null;
                } else {
                    FileDescriptor fileDescriptorDup = Os.dup(this.f1473b);
                    try {
                        Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                        fileDescriptor = fileDescriptorDup;
                        fileInputStream2 = new FileInputStream(fileDescriptorDup);
                    } catch (Exception e5) {
                        fileDescriptor2 = fileDescriptorDup;
                        e = e5;
                        fileInputStream = null;
                        try {
                            Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                            p000a.a.w(fileInputStream);
                            if (fileDescriptor2 != null) {
                                try {
                                    Os.close(fileDescriptor2);
                                } catch (ErrnoException e6) {
                                    Log.e("ExifInterfaceUtils", "Error closing fd.", e6);
                                }
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream3 = fileInputStream;
                            fileDescriptor = fileDescriptor2;
                            p000a.a.w(fileInputStream3);
                            if (fileDescriptor != null) {
                                try {
                                    Os.close(fileDescriptor);
                                } catch (ErrnoException e7) {
                                    Log.e("ExifInterfaceUtils", "Error closing fd.", e7);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileDescriptor = fileDescriptorDup;
                        p000a.a.w(fileInputStream3);
                        if (fileDescriptor != null) {
                            Os.close(fileDescriptor);
                        }
                        throw th;
                    }
                }
                try {
                    b bVar = new b(fileInputStream2);
                    bVar.a(this.f1480k + this.f1483o);
                    byte[] bArr2 = new byte[this.f1481l];
                    bVar.readFully(bArr2);
                    this.f1482m = bArr2;
                    p000a.a.w(fileInputStream2);
                    if (fileDescriptor != null) {
                        try {
                            Os.close(fileDescriptor);
                            return bArr2;
                        } catch (ErrnoException e8) {
                            Log.e("ExifInterfaceUtils", "Error closing fd.", e8);
                        }
                    }
                    return bArr2;
                } catch (Exception e9) {
                    FileDescriptor fileDescriptor3 = fileDescriptor;
                    fileInputStream = fileInputStream2;
                    e = e9;
                    fileDescriptor2 = fileDescriptor3;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                    p000a.a.w(fileInputStream);
                    if (fileDescriptor2 != null) {
                        Os.close(fileDescriptor2);
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream3 = fileInputStream2;
                    p000a.a.w(fileInputStream3);
                    if (fileDescriptor != null) {
                        Os.close(fileDescriptor);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                fileInputStream = null;
                fileDescriptor2 = null;
            } catch (Throwable th4) {
                th = th4;
                fileDescriptor = null;
            }
        }
        return null;
    }

    public final void n(b bVar) throws IOException {
        if (u) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f1426m = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f1445H.length);
        int i4 = bVar.readInt() + 8;
        byte[] bArr = f1446I;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i5 = bVar.readInt();
                int i6 = length + 8;
                if (Arrays.equals(f1447J, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i5];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f1464b0;
                    if (p000a.a.e0(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i5);
                    }
                    this.f1483o = i6;
                    v(bArrCopyOfRange, 0);
                    C(new b(bArrCopyOfRange));
                    return;
                }
                if (i5 % 2 == 1) {
                    i5++;
                }
                length = i6 + i5;
                if (length == i4) {
                    return;
                }
                if (length > i4) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(i5);
            } catch (EOFException e5) {
                throw new IOException("Encountered corrupt WebP file.", e5);
            }
        }
    }

    public final void p(b bVar, HashMap map) throws IOException {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int i4 = dVar.i(this.g);
        int i5 = dVar2.i(this.g);
        if (this.f1474c == 7) {
            i4 += this.f1484p;
        }
        if (i4 > 0 && i5 > 0) {
            this.f1477h = true;
            if (this.f1472a == null && this.f1473b == null) {
                byte[] bArr = new byte[i5];
                bVar.a(i4);
                bVar.readFully(bArr);
                this.f1482m = bArr;
            }
            this.f1480k = i4;
            this.f1481l = i5;
        }
        if (u) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i4 + ", length: " + i5);
        }
    }

    public final boolean q(HashMap map) {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.i(this.g) <= 512 && dVar2.i(this.g) <= 512;
    }

    public final void r(InputStream inputStream) {
        boolean z4 = u;
        for (int i4 = 0; i4 < f1457U.length; i4++) {
            try {
                try {
                    this.f1475e[i4] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z4) {
                        t();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e5) {
                if (z4) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e5);
                }
                a();
                if (z4) {
                    t();
                    return;
                }
                return;
            }
        }
        boolean z5 = this.d;
        if (!z5) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f1474c = f(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i5 = this.f1474c;
        if (i5 == 4 || i5 == 9 || i5 == 13 || i5 == 14) {
            b bVar = new b(inputStream);
            int i6 = this.f1474c;
            if (i6 == 4) {
                e(bVar, 0, 0);
            } else if (i6 == 13) {
                h(bVar);
            } else if (i6 == 9) {
                i(bVar);
            } else if (i6 == 14) {
                n(bVar);
            }
        } else {
            g gVar = new g(inputStream);
            if (!z5) {
                int i7 = this.f1474c;
                if (i7 == 12 || i7 == 15) {
                    d(gVar, i7);
                } else if (i7 == 7) {
                    g(gVar);
                } else if (i7 == 10) {
                    k(gVar);
                } else {
                    j(gVar);
                }
            } else if (!l(gVar)) {
                a();
                if (z4) {
                    t();
                    return;
                }
                return;
            }
            gVar.b(this.f1483o);
            C(gVar);
        }
        a();
        if (z4) {
            t();
        }
    }

    public final void s(g gVar) throws IOException {
        ByteOrder byteOrderU = u(gVar);
        this.g = byteOrderU;
        gVar.f1426m = byteOrderU;
        int unsignedShort = gVar.readUnsignedShort();
        int i4 = this.f1474c;
        if (i4 != 7 && i4 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i5 = gVar.readInt();
        if (i5 < 8) {
            throw new IOException(j.i(i5, "Invalid first Ifd offset: "));
        }
        int i6 = i5 - 8;
        if (i6 > 0) {
            gVar.a(i6);
        }
    }

    public final void t() {
        int i4 = 0;
        while (true) {
            HashMap[] mapArr = this.f1475e;
            if (i4 >= mapArr.length) {
                return;
            }
            Log.d("ExifInterface", "The size of tag group[" + i4 + "]: " + mapArr[i4].size());
            for (Map.Entry entry : mapArr[i4].entrySet()) {
                d dVar = (d) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + dVar.toString() + ", tagValue: '" + dVar.j(this.g) + "'");
            }
            i4++;
        }
    }

    public final void v(byte[] bArr, int i4) throws IOException {
        g gVar = new g(bArr);
        s(gVar);
        w(gVar, i4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:137:0x0301  */
    /* JADX WARN: Code duplicated, block: B:139:0x0309  */
    /* JADX WARN: Code duplicated, block: B:148:0x0333  */
    /* JADX WARN: Code duplicated, block: B:175:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x0299, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    public final void w(g gVar, int i4) throws IOException {
        HashMap[] mapArr;
        long j4;
        long j5;
        boolean z4;
        int i5;
        long j6;
        Integer num;
        HashSet hashSet;
        long j7;
        String str;
        int unsignedShort;
        long j8;
        String str2;
        int i6;
        int i7 = gVar.f1425l;
        int i8 = gVar.f1427o;
        Integer numValueOf = Integer.valueOf(i7);
        HashSet hashSet2 = this.f1476f;
        hashSet2.add(numValueOf);
        short s4 = gVar.readShort();
        boolean z5 = u;
        if (z5) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s4));
        }
        if (s4 <= 0) {
            return;
        }
        short s5 = 0;
        while (true) {
            mapArr = this.f1475e;
            if (s5 >= s4) {
                break;
            }
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i9 = gVar.readInt();
            long j9 = ((long) gVar.f1425l) + 4;
            short s6 = s4;
            e eVar = (e) f1459W[i4].get(Integer.valueOf(unsignedShort2));
            if (z5) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i4), Integer.valueOf(unsignedShort2), eVar != null ? eVar.f1434b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i9)));
            }
            if (eVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f1454R;
                    if (unsignedShort3 < iArr.length) {
                        int i10 = eVar.f1435c;
                        if (i10 == 7 || unsignedShort3 == 7 || i10 == unsignedShort3 || (i5 = eVar.d) == unsignedShort3 || (((i10 == 4 || i5 == 4) && unsignedShort3 == 3) || (((i10 == 9 || i5 == 9) && unsignedShort3 == 8) || ((i10 == 12 || i5 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i10;
                            }
                            j4 = j9;
                            j5 = ((long) i9) * ((long) iArr[unsignedShort3]);
                            if (j5 < 0 || j5 > 2147483647L) {
                                if (z5 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i9);
                                }
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                        } else if (z5 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f1453Q[unsignedShort3] + ") is unexpected for tag: " + eVar.f1434b);
                        }
                    }
                    if (z4) {
                        j6 = j4;
                        if (j5 > 4) {
                            i6 = gVar.readInt();
                            if (z5 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i6);
                            }
                            if (this.f1474c == 7) {
                                if ("MakerNote".equals(eVar.f1434b)) {
                                    this.f1484p = i6;
                                } else if (i4 != 6 && "ThumbnailImage".equals(eVar.f1434b)) {
                                    this.f1485q = i6;
                                    this.f1486r = i9;
                                    d dVarF = d.f(6, this.g);
                                    d dVarC = d.c(this.f1485q, this.g);
                                    d dVarC2 = d.c(this.f1486r, this.g);
                                    mapArr[4].put("Compression", dVarF);
                                    mapArr[4].put("JPEGInterchangeFormat", dVarC);
                                    mapArr[4].put("JPEGInterchangeFormatLength", dVarC2);
                                }
                            }
                            gVar.b(i6);
                        } else {
                            j6 = j6;
                            unsignedShort2 = unsignedShort2;
                            eVar = eVar;
                        }
                        num = (Integer) f1462Z.get(Integer.valueOf(unsignedShort2));
                        if (z5 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j5);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j8 = ((long) gVar.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = gVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = gVar.readInt();
                                } else {
                                    j8 = -1;
                                }
                                if (z5 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), eVar.f1434b));
                                }
                                if (j8 > 0 || (i8 != -1 && j8 >= i8)) {
                                    hashSet = hashSet2;
                                    if (z5 != 0) {
                                        str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                        if (i8 != -1) {
                                            str2 = str2 + " (total length: " + i8 + ")";
                                        }
                                        Log.d("ExifInterface", str2);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j8))) {
                                        gVar.b(j8);
                                        w(gVar, num.intValue());
                                    } else if (z5 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j8 + ")");
                                    }
                                }
                                gVar.b(j6);
                            } else {
                                unsignedShort = gVar.readUnsignedShort();
                            }
                            j8 = unsignedShort;
                            if (z5 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), eVar.f1434b));
                            }
                            if (j8 > 0) {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            }
                            gVar.b(j6);
                        } else {
                            hashSet = hashSet2;
                            j7 = j6;
                            int i11 = gVar.f1425l + this.f1483o;
                            byte[] bArr = new byte[(int) j5];
                            gVar.readFully(bArr);
                            d dVar = new d(i11, bArr, unsignedShort3, i9);
                            HashMap map = mapArr[i4];
                            str = eVar.f1434b;
                            map.put(str, dVar);
                            if ("DNGVersion".equals(str)) {
                                this.f1474c = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && dVar.j(this.g).contains("PENTAX")) || ("Compression".equals(str) && dVar.i(this.g) == 65535)) {
                                this.f1474c = 8;
                            }
                            if (gVar.f1425l != j7) {
                                gVar.b(j7);
                            }
                        }
                    } else {
                        gVar.b(j4);
                        hashSet = hashSet2;
                    }
                    s5 = (short) (s5 + 1);
                    hashSet2 = hashSet;
                    s4 = s6;
                    z5 = z5;
                }
                j4 = j9;
                if (z5 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j5 = 0;
                z4 = false;
                if (z4) {
                    gVar.b(j4);
                    hashSet = hashSet2;
                } else {
                    j6 = j4;
                    if (j5 > 4) {
                        i6 = gVar.readInt();
                        if (z5 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i6);
                        }
                        if (this.f1474c == 7) {
                            if ("MakerNote".equals(eVar.f1434b)) {
                                this.f1484p = i6;
                            } else if (i4 != 6) {
                            }
                        }
                        gVar.b(i6);
                    } else {
                        j6 = j6;
                        unsignedShort2 = unsignedShort2;
                        eVar = eVar;
                    }
                    num = (Integer) f1462Z.get(Integer.valueOf(unsignedShort2));
                    if (z5 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j5);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j8 = ((long) gVar.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = gVar.readInt();
                            } else {
                                unsignedShort = gVar.readShort();
                            }
                            if (z5 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), eVar.f1434b));
                            }
                            if (j8 > 0) {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z5 != 0) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                    if (i8 != -1) {
                                        str2 = str2 + " (total length: " + i8 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            }
                            gVar.b(j6);
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        j8 = unsignedShort;
                        if (z5 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), eVar.f1434b));
                        }
                        if (j8 > 0) {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        }
                        gVar.b(j6);
                    } else {
                        hashSet = hashSet2;
                        j7 = j6;
                        int i12 = gVar.f1425l + this.f1483o;
                        byte[] bArr2 = new byte[(int) j5];
                        gVar.readFully(bArr2);
                        d dVar2 = new d(i12, bArr2, unsignedShort3, i9);
                        HashMap map2 = mapArr[i4];
                        str = eVar.f1434b;
                        map2.put(str, dVar2);
                        if ("DNGVersion".equals(str)) {
                            this.f1474c = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f1474c = 8;
                        if (gVar.f1425l != j7) {
                            gVar.b(j7);
                        }
                    }
                }
                s5 = (short) (s5 + 1);
                hashSet2 = hashSet;
                s4 = s6;
                z5 = z5;
            } else if (z5) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j4 = j9;
            j5 = 0;
            z4 = false;
            if (z4) {
                gVar.b(j4);
                hashSet = hashSet2;
            } else {
                j6 = j4;
                if (j5 > 4) {
                    i6 = gVar.readInt();
                    if (z5 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i6);
                    }
                    if (this.f1474c == 7) {
                        if ("MakerNote".equals(eVar.f1434b)) {
                            this.f1484p = i6;
                        } else if (i4 != 6) {
                        }
                    }
                    gVar.b(i6);
                } else {
                    j6 = j6;
                    unsignedShort2 = unsignedShort2;
                    eVar = eVar;
                }
                num = (Integer) f1462Z.get(Integer.valueOf(unsignedShort2));
                if (z5 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j5);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j8 = ((long) gVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z5 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), eVar.f1434b));
                        }
                        if (j8 > 0) {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z5 != 0) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                                if (i8 != -1) {
                                    str2 = str2 + " (total length: " + i8 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        }
                        gVar.b(j6);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    j8 = unsignedShort;
                    if (z5 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j8), eVar.f1434b));
                    }
                    if (j8 > 0) {
                        hashSet = hashSet2;
                        if (z5 != 0) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                            if (i8 != -1) {
                                str2 = str2 + " (total length: " + i8 + ")";
                            }
                            Log.d("ExifInterface", str2);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z5 != 0) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + j8;
                            if (i8 != -1) {
                                str2 = str2 + " (total length: " + i8 + ")";
                            }
                            Log.d("ExifInterface", str2);
                        }
                    }
                    gVar.b(j6);
                } else {
                    hashSet = hashSet2;
                    j7 = j6;
                    int i13 = gVar.f1425l + this.f1483o;
                    byte[] bArr3 = new byte[(int) j5];
                    gVar.readFully(bArr3);
                    d dVar3 = new d(i13, bArr3, unsignedShort3, i9);
                    HashMap map3 = mapArr[i4];
                    str = eVar.f1434b;
                    map3.put(str, dVar3);
                    if ("DNGVersion".equals(str)) {
                        this.f1474c = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f1474c = 8;
                    if (gVar.f1425l != j7) {
                        gVar.b(j7);
                    }
                }
            }
            s5 = (short) (s5 + 1);
            hashSet2 = hashSet;
            s4 = s6;
            z5 = z5;
        }
        HashSet hashSet3 = hashSet2;
        boolean z6 = z5;
        int i14 = gVar.readInt();
        if (z6) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i14)));
        }
        long j10 = i14;
        if (j10 <= 0) {
            if (z6) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i14))) {
            if (z6) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        gVar.b(j10);
        if (mapArr[4].isEmpty()) {
            w(gVar, 4);
        } else if (mapArr[5].isEmpty()) {
            w(gVar, 5);
        }
    }

    public final void x(String str) {
        for (int i4 = 0; i4 < f1457U.length; i4++) {
            this.f1475e[i4].remove(str);
        }
    }

    public final void y(String str, int i4, String str2) {
        HashMap[] mapArr = this.f1475e;
        if (mapArr[i4].isEmpty() || mapArr[i4].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i4];
        map.put(str2, (d) map.get(str));
        mapArr[i4].remove(str);
    }

    public final void z(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        byte b5;
        byte[] bArr;
        if (u) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        c cVar = new c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-40);
        cVar.a(-1);
        cVar.a(-31);
        this.f1483o = G(cVar);
        d dVar = this.f1487s;
        byte[] bArr2 = f1465c0;
        if (dVar != null) {
            cVar.write(-1);
            cVar.a(-31);
            cVar.e(bArr2.length + 2 + this.f1487s.d.length);
            cVar.write(bArr2);
            cVar.write(this.f1487s.d);
            this.f1488t = true;
        }
        byte[] bArr3 = new byte[4096];
        while (bVar.readByte() == -1) {
            do {
                b5 = bVar.readByte();
            } while (b5 == -1);
            if (b5 == -39 || b5 == -38) {
                cVar.a(-1);
                cVar.a(b5);
                p000a.a.B(bVar, cVar);
                return;
            }
            if (b5 != -31) {
                cVar.a(-1);
                cVar.a(b5);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.e(unsignedShort);
                int i4 = unsignedShort - 2;
                if (i4 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i4 > 0) {
                    int i5 = bVar.read(bArr3, 0, Math.min(i4, 4096));
                    if (i5 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i5);
                    i4 -= i5;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    throw new IOException("Invalid length");
                }
                int length2 = bArr2.length;
                byte[] bArr4 = f1464b0;
                if (length >= length2) {
                    bArr = new byte[bArr2.length];
                } else {
                    bArr = length >= bArr4.length ? new byte[bArr4.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (p000a.a.e0(bArr, bArr4) || p000a.a.e0(bArr, bArr2)) {
                        bVar.a(length - bArr.length);
                    }
                }
                cVar.a(-1);
                cVar.a(b5);
                cVar.e(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i6 = bVar.read(bArr3, 0, Math.min(length, 4096));
                    if (i6 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i6);
                    length -= i6;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public h(ByteArrayInputStream byteArrayInputStream) {
        e[][] eVarArr = f1457U;
        this.f1475e = new HashMap[eVarArr.length];
        this.f1476f = new HashSet(eVarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        this.f1472a = null;
        this.d = false;
        this.f1473b = null;
        r(byteArrayInputStream);
    }
}
