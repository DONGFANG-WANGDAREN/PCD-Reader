package p076s;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f8403c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static i f8405f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f8406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8402b = new Object();
    public static HashSet d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f8404e = new Object();

    public j(Context context) {
        this.f8406a = (NotificationManager) context.getSystemService("notification");
    }
}
