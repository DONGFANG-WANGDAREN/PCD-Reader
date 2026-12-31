package L1;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f942c;
    public final boolean d;

    public j(int i4, long j4, long j5, boolean z4) {
        this.f940a = i4;
        this.f941b = j4;
        this.f942c = j5;
        this.d = z4;
    }

    public static j a(Map map) {
        int i4;
        int i5 = 5;
        if (map == null) {
            return new j(5, 0L, 5000L, false);
        }
        Integer num = (Integer) map.get("accuracy");
        Integer num2 = (Integer) map.get("distanceFilter");
        Integer num3 = (Integer) map.get("timeInterval");
        Boolean bool = (Boolean) map.get("useMSLAltitude");
        if (num == null) {
            i4 = i5;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                i4 = 1;
            } else if (iIntValue != 1) {
                i4 = 3;
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        i5 = 4;
                    } else if (iIntValue == 5) {
                        i5 = 6;
                    }
                    i4 = i5;
                }
            } else {
                i4 = 2;
            }
        }
        return new j(i4, num2 != null ? num2.intValue() : 0L, num3 != null ? num3.intValue() : 5000L, bool != null && bool.booleanValue());
    }
}
