package p015d0;

import U.C0079d;
import U.C0091p;
import V.i;
import X.G;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p011c0.j;
import p011c0.k;
import p091v2.F;
import p091v2.I;
import p091v2.L;
import p091v2.M;
import p091v2.a0;
import p091v2.f0;
import p091v2.p0;
import p091v2.r;
import p095w1.g;

/* JADX INFO: renamed from: d0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0192b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0192b f4813c = new C0192b(I.n(C0191a.d));
    public static final a0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f0 f4814e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f4815a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4816b;

    static {
        Object[] objArr = {2, 5, 6};
        r.b(3, objArr);
        d = I.h(3, objArr);
        k kVar = new k(4);
        kVar.g(5, 6);
        kVar.g(17, 6);
        kVar.g(7, 6);
        kVar.g(30, 10);
        kVar.g(18, 6);
        kVar.g(6, 8);
        kVar.g(8, 8);
        kVar.g(14, 8);
        f4814e = kVar.b(true);
    }

    public C0192b(a0 a0Var) {
        for (int i4 = 0; i4 < a0Var.n; i4++) {
            C0191a c0191a = (C0191a) a0Var.get(i4);
            this.f4815a.put(c0191a.f4810a, c0191a);
        }
        int iMax = 0;
        for (int i5 = 0; i5 < this.f4815a.size(); i5++) {
            iMax = Math.max(iMax, ((C0191a) this.f4815a.valueAt(i5)).f4811b);
        }
        this.f4816b = iMax;
    }

    public static a0 a(int[] iArr, int i4) {
        F fI = I.i();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i5 : iArr) {
            fI.b(new C0191a(i5, i4));
        }
        return fI.f();
    }

    public static C0192b b(Context context, C0079d c0079d, AudioDeviceInfo audioDeviceInfo) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c0079d, audioDeviceInfo);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0234  */
    /* JADX WARN: Code duplicated, block: B:83:0x023c  */
    public static C0192b c(Context context, Intent intent, C0079d c0079d, AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo audioDeviceInfo2;
        AudioManager audioManagerJ = i.j(context);
        if (audioDeviceInfo != null) {
            audioDeviceInfo2 = audioDeviceInfo;
        } else if (Build.VERSION.SDK_INT >= 33) {
            List audioDevicesForAttributes = audioManagerJ.getAudioDevicesForAttributes(c0079d.a());
            if (audioDevicesForAttributes.isEmpty()) {
                audioDeviceInfo2 = null;
            } else {
                audioDeviceInfo2 = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
            }
        } else {
            audioDeviceInfo2 = null;
        }
        int i4 = Build.VERSION.SDK_INT;
        f0 f0Var = f4814e;
        if (i4 >= 33 && (G.K(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List directProfilesForAttributes = audioManagerJ.getDirectProfilesForAttributes(c0079d.a());
            HashMap map = new HashMap();
            map.put(2, new HashSet(g.a(12)));
            for (int i5 = 0; i5 < directProfilesForAttributes.size(); i5++) {
                AudioProfile audioProfileC = j.c(directProfilesForAttributes.get(i5));
                if (audioProfileC.getEncapsulationType() != 1) {
                    int format = audioProfileC.getFormat();
                    if (G.H(format) || f0Var.containsKey(Integer.valueOf(format))) {
                        if (map.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) map.get(Integer.valueOf(format));
                            set.getClass();
                            set.addAll(g.a(audioProfileC.getChannelMasks()));
                        } else {
                            map.put(Integer.valueOf(format), new HashSet(g.a(audioProfileC.getChannelMasks())));
                        }
                    }
                }
            }
            F fI = I.i();
            for (Map.Entry entry : map.entrySet()) {
                fI.b(new C0191a(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new C0192b(fI.f());
        }
        AudioDeviceInfo[] devices = audioDeviceInfo2 == null ? audioManagerJ.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo2};
        L l3 = new L(4);
        Integer[] numArr = {8, 7};
        r.b(2, numArr);
        l3.d(2);
        System.arraycopy(numArr, 0, l3.f8901a, l3.f8902b, 2);
        l3.f8902b += 2;
        if (i4 >= 31) {
            Integer[] numArr2 = {26, 27};
            r.b(2, numArr2);
            l3.d(2);
            System.arraycopy(numArr2, 0, l3.f8901a, l3.f8902b, 2);
            l3.f8902b += 2;
        }
        if (i4 >= 33) {
            l3.b(30);
        }
        M mF = l3.f();
        for (AudioDeviceInfo audioDeviceInfo3 : devices) {
            if (mF.contains(Integer.valueOf(audioDeviceInfo3.getType()))) {
                return f4813c;
            }
        }
        L l4 = new L(4);
        l4.b(2);
        if (Build.VERSION.SDK_INT >= 29 && (G.K(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            F fI2 = I.i();
            p0 it = f0Var.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= G.q(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c0079d.a())) {
                    fI2.b(num);
                }
            }
            fI2.b(2);
            a0 a0VarF = fI2.f();
            a0VarF.getClass();
            l4.c(a0VarF);
            return new C0192b(a(g.o(l4.f()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z4 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z4) {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    a0 a0Var = d;
                    a0Var.getClass();
                    l4.c(a0Var);
                }
            }
        } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            a0 a0Var2 = d;
            a0Var2.getClass();
            l4.c(a0Var2);
        }
        if (intent == null || z4 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C0192b(a(g.o(l4.f()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List listA = g.a(intArrayExtra);
            listA.getClass();
            l4.c(listA);
        }
        return new C0192b(a(g.o(l4.f()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00fe  */
    public final Pair d(C0091p c0091p, C0079d c0079d) {
        String str = c0091p.n;
        str.getClass();
        int iC = U.G.c(str, c0091p.f2263k);
        Integer numValueOf = Integer.valueOf(iC);
        f0 f0Var = f4814e;
        if (!f0Var.containsKey(numValueOf)) {
            return null;
        }
        int i4 = 6;
        SparseArray sparseArray = this.f4815a;
        if (iC == 18 && !G.l(sparseArray, 18)) {
            iC = 6;
        } else if ((iC == 8 && !G.l(sparseArray, 8)) || (iC == 30 && !G.l(sparseArray, 30))) {
            iC = 7;
        }
        if (!G.l(sparseArray, iC)) {
            return null;
        }
        C0191a c0191a = (C0191a) sparseArray.get(iC);
        c0191a.getClass();
        int iIntValue = c0191a.f4811b;
        M m4 = c0191a.f4812c;
        int i5 = c0091p.f2245F;
        boolean zContains = false;
        if (i5 == -1 || iC == 18) {
            int i6 = c0091p.f2246G;
            if (i6 == -1) {
                i6 = 48000;
            }
            int i7 = c0191a.f4810a;
            if (m4 == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    iIntValue = 10;
                    while (true) {
                        if (iIntValue <= 0) {
                            iIntValue = 0;
                            break;
                        }
                        int iR = G.r(iIntValue);
                        if (iR != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i7).setSampleRate(i6).setChannelMask(iR).build(), c0079d.a())) {
                            break;
                        }
                        iIntValue--;
                    }
                } else {
                    Object obj = f0Var.get(Integer.valueOf(i7));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i5 = iIntValue;
        } else if (!c0091p.n.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (m4 != null) {
                int iR2 = G.r(i5);
                if (iR2 != 0) {
                    zContains = m4.contains(Integer.valueOf(iR2));
                }
            } else if (i5 <= iIntValue) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (i5 > 10) {
            return null;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 > 28) {
            i4 = i5;
        } else if (i5 == 7) {
            i4 = 8;
        } else if (i5 != 3 && i5 != 4 && i5 != 5) {
            i4 = i5;
        }
        if (i8 <= 26 && "fugu".equals(Build.DEVICE) && i4 == 1) {
            i4 = 2;
        }
        int iR3 = G.r(i4);
        if (iR3 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iC), Integer.valueOf(iR3));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    public final boolean equals(Object obj) {
        boolean zContentEquals;
        if (this != obj) {
            if (obj instanceof C0192b) {
                C0192b c0192b = (C0192b) obj;
                SparseArray sparseArray = c0192b.f4815a;
                String str = G.f2730a;
                SparseArray sparseArray2 = this.f4815a;
                if (sparseArray2 == null) {
                    if (sparseArray == null) {
                        zContentEquals = true;
                    } else {
                        zContentEquals = false;
                    }
                } else if (sparseArray == null) {
                    zContentEquals = false;
                } else if (Build.VERSION.SDK_INT >= 31) {
                    zContentEquals = sparseArray2.contentEquals(sparseArray);
                } else {
                    int size = sparseArray2.size();
                    if (size == sparseArray.size()) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                if (Objects.equals(sparseArray2.valueAt(i4), sparseArray.get(sparseArray2.keyAt(i4)))) {
                                    i4++;
                                }
                            } else {
                                zContentEquals = true;
                            }
                        }
                    }
                    zContentEquals = false;
                }
                if (!zContentEquals || this.f4816b != c0192b.f4816b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        String str = G.f2730a;
        int i4 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.f4815a;
        if (i4 >= 31) {
            iHashCode = sparseArray.contentHashCode();
        } else {
            iHashCode = 17;
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i5)) + ((sparseArray.keyAt(i5) + (iHashCode * 31)) * 31);
            }
        }
        return (iHashCode * 31) + this.f4816b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f4816b + ", audioProfiles=" + this.f4815a + "]";
    }
}
