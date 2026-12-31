package io.sentry.android.core.internal.util;

import io.sentry.protocol.Device;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceOrientations {
    private DeviceOrientations() {
    }

    public static Device.DeviceOrientation getOrientation(int i4) {
        if (i4 == 1) {
            return Device.DeviceOrientation.PORTRAIT;
        }
        if (i4 != 2) {
            return null;
        }
        return Device.DeviceOrientation.LANDSCAPE;
    }
}
