package A2;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ NotificationChannel b() {
        return new NotificationChannel("device_connection_channel", "设备连接状态", 2);
    }

    public static /* synthetic */ NotificationChannel c(String str) {
        return new NotificationChannel("geolocator_channel_01", str, 0);
    }

    public static /* synthetic */ AudioFocusRequest.Builder d() {
        return new AudioFocusRequest.Builder(1);
    }

    public static /* synthetic */ void k() {
    }
}
