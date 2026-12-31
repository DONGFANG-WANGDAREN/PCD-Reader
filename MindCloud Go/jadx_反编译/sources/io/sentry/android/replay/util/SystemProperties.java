package io.sentry.android.replay.util;

import C3.a;
import K3.i;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class SystemProperties {
    public static final int $stable = 0;
    public static final SystemProperties INSTANCE = new SystemProperties();

    public enum Property {
        SOC_MODEL,
        SOC_MANUFACTURER;

        private static final /* synthetic */ a $ENTRIES = d4.a.p(values());

        public static a getEntries() {
            return $ENTRIES;
        }
    }

    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Property.values().length];
            try {
                iArr[Property.SOC_MODEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Property.SOC_MANUFACTURER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SystemProperties() {
    }

    public static /* synthetic */ String get$default(SystemProperties systemProperties, Property property, String str, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            str = "";
        }
        return systemProperties.get(property, str);
    }

    public final String get(Property property, String str) {
        String str2;
        i.e(property, "key");
        i.e(str, "defaultValue");
        if (Build.VERSION.SDK_INT < 31) {
            return str;
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[property.ordinal()];
        if (i4 == 1) {
            str2 = Build.SOC_MODEL;
        } else {
            if (i4 != 2) {
                throw new Q1.a();
            }
            str2 = Build.SOC_MANUFACTURER;
        }
        i.b(str2);
        return str2;
    }
}
