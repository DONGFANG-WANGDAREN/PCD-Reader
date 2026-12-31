package p069q2;

import p008b2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c[] f8043a = {new c(1, "name_ulr_private"), new c(1, "name_sleep_segment_request"), new c(1, "get_last_activity_feature_id"), new c(1, "support_context_feature_id"), new c(2, "get_current_location"), new c(1, "get_last_location_with_request"), new c(1, "set_mock_mode_with_callback"), new c(1, "set_mock_location_with_callback"), new c(1, "inject_location_with_callback"), new c(1, "location_updates_with_callback"), new c(1, "use_safe_parcelable_in_intents"), new c(1, "flp_debug_updates"), new c(1, "google_location_accuracy_enabled"), new c(1, "geofences_with_callback"), new c(1, "location_enabled")};

    public static void a(int i4) {
        boolean z4 = true;
        if (i4 != 100 && i4 != 102 && i4 != 104) {
            if (i4 == 105) {
                i4 = 105;
            } else {
                z4 = false;
            }
        }
        Object[] objArr = {Integer.valueOf(i4)};
        if (!z4) {
            throw new IllegalArgumentException(String.format("priority %d must be a Priority.PRIORITY_* constant", objArr));
        }
    }

    public static String b(int i4) {
        if (i4 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i4 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i4 == 104) {
            return "LOW_POWER";
        }
        if (i4 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }
}
