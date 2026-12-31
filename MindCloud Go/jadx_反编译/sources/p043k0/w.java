package p043k0;

import D.b;
import U.C0091p;
import U.G;
import X.AbstractC0126a;
import X.AbstractC0129d;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import k2.a;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f7251a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((n) arrayList.get(0)).f7163a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(n.i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new s(new i()));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((n) arrayList.get(0)).f7163a)) {
            return;
        }
        arrayList.add((n) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i4, int i5) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i4;
        codecProfileLevel.level = i5;
        return codecProfileLevel;
    }

    public static String c(C0091p c0091p) {
        Pair pairC;
        String str = c0091p.n;
        String str2 = c0091p.n;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str2) && (pairC = AbstractC0129d.c(c0091p)) != null) {
            int iIntValue = ((Integer) pairC.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str2)) {
            return "video/hevc";
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List e(String str, boolean z4, boolean z5) {
        try {
            t tVar = new t(str, z4, z5);
            HashMap map = f7251a;
            List list = (List) map.get(tVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListF = f(tVar, new b(z4, z5, str.equals("video/mv-hevc")));
            if (z4) {
                arrayListF.isEmpty();
            }
            a(str, arrayListF);
            I iJ = I.j(arrayListF);
            map.put(tVar, iJ);
            return iJ;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    public static ArrayList f(t tVar, b bVar) throws u {
        int i4;
        String strD;
        String str;
        t tVar2 = tVar;
        int i5 = bVar.f226l;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = tVar2.f7248a;
            boolean z4 = tVar2.f7249b;
            if (((MediaCodecInfo[]) bVar.f227m) == null) {
                bVar.f227m = new MediaCodecList(i5).getCodecInfos();
            }
            int length = ((MediaCodecInfo[]) bVar.f227m).length;
            int i6 = 0;
            while (i6 < length) {
                if (((MediaCodecInfo[]) bVar.f227m) == null) {
                    bVar.f227m = new MediaCodecList(i5).getCodecInfos();
                }
                MediaCodecInfo mediaCodecInfo = ((MediaCodecInfo[]) bVar.f227m)[i6];
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 29 || !mediaCodecInfo.isAlias()) {
                    int i8 = i6;
                    String name = mediaCodecInfo.getName();
                    if (mediaCodecInfo.isEncoder() || (strD = d(mediaCodecInfo, name, str2)) == null) {
                        i4 = i8;
                    } else {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strD);
                            boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                            boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                            boolean z5 = tVar2.f7250c;
                            if ((z5 || !zIsFeatureRequired) && (!z5 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                if ((z4 || !zIsFeatureRequired2) && (!z4 || zIsFeatureSupported2)) {
                                    boolean zIsVendor = true;
                                    boolean zIsHardwareAccelerated = i7 >= 29 ? mediaCodecInfo.isHardwareAccelerated() : !h(mediaCodecInfo, str2);
                                    i4 = i8;
                                    boolean zH = h(mediaCodecInfo, str2);
                                    boolean z6 = zIsHardwareAccelerated;
                                    if (i7 >= 29) {
                                        zIsVendor = mediaCodecInfo.isVendor();
                                    } else {
                                        String strR = a.R(mediaCodecInfo.getName());
                                        if (strR.startsWith("omx.google.") || strR.startsWith("c2.android.") || strR.startsWith("c2.google.")) {
                                            zIsVendor = false;
                                        }
                                    }
                                    if (z4 != zIsFeatureSupported2) {
                                        continue;
                                    } else {
                                        str = strD;
                                        try {
                                            arrayList.add(n.i(name, str2, str, capabilitiesForType, z6, zH, zIsVendor, false));
                                        } catch (Exception e5) {
                                            e = e5;
                                            AbstractC0126a.e("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                    }
                                } else {
                                    i4 = i8;
                                }
                            } else {
                                i4 = i8;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            str = strD;
                        }
                    }
                } else {
                    i4 = i6;
                }
                i6 = i4 + 1;
                tVar2 = tVar;
            }
            return arrayList;
        } catch (Exception e7) {
            throw new u("Failed to query underlying media codecs", e7);
        }
    }

    public static a0 g(i iVar, C0091p c0091p, boolean z4, boolean z5) {
        List listA = iVar.a(c0091p.n, z4, z5);
        String strC = c(c0091p);
        List listA2 = strC == null ? a0.f8942o : iVar.a(strC, z4, z5);
        F fI = I.i();
        fI.c(listA);
        fI.c(listA2);
        return fI.f();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (G.i(str)) {
            return true;
        }
        String strR = a.R(mediaCodecInfo.getName());
        if (strR.startsWith("arc.")) {
            return false;
        }
        if (strR.startsWith("omx.google.") || strR.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strR.startsWith("omx.sec.") && strR.contains(".sw.")) || strR.equals("omx.qcom.video.decoder.hevcswvdec") || strR.startsWith("c2.android.") || strR.startsWith("c2.google.")) {
            return true;
        }
        return (strR.startsWith("omx.") || strR.startsWith("c2.")) ? false : true;
    }
}
