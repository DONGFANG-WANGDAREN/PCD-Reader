package F0;

import X.s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f379c;
    public long[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f380e;

    public static Serializable j(int i4, s sVar) {
        if (i4 == 0) {
            return Double.valueOf(Double.longBitsToDouble(sVar.t()));
        }
        if (i4 == 1) {
            return Boolean.valueOf(sVar.z() == 1);
        }
        if (i4 == 2) {
            return l(sVar);
        }
        if (i4 != 3) {
            if (i4 == 8) {
                return k(sVar);
            }
            if (i4 != 10) {
                if (i4 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(sVar.t()));
                sVar.N(2);
                return date;
            }
            int iD = sVar.D();
            ArrayList arrayList = new ArrayList(iD);
            for (int i5 = 0; i5 < iD; i5++) {
                Serializable serializableJ = j(sVar.z(), sVar);
                if (serializableJ != null) {
                    arrayList.add(serializableJ);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strL = l(sVar);
            int iZ = sVar.z();
            if (iZ == 9) {
                return map;
            }
            Serializable serializableJ2 = j(iZ, sVar);
            if (serializableJ2 != null) {
                map.put(strL, serializableJ2);
            }
        }
    }

    public static HashMap k(s sVar) {
        int iD = sVar.D();
        HashMap map = new HashMap(iD);
        for (int i4 = 0; i4 < iD; i4++) {
            String strL = l(sVar);
            Serializable serializableJ = j(sVar.z(), sVar);
            if (serializableJ != null) {
                map.put(strL, serializableJ);
            }
        }
        return map;
    }

    public static String l(s sVar) {
        int iG = sVar.G();
        int i4 = sVar.f2799b;
        sVar.N(iG);
        return new String(sVar.f2798a, i4, iG);
    }
}
