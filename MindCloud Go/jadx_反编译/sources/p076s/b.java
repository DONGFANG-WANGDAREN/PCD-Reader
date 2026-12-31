package p076s;

import E.AbstractC0004e;
import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.mindcloudgo.go.R;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f8371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f8372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8373c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f8375f;
    public final PendingIntent g;

    public b(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatA = IconCompat.a(R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.d = true;
        this.f8372b = iconCompatA;
        int iIntValue = iconCompatA.f3601a;
        if (iIntValue == -1) {
            Object obj = iconCompatA.f3602b;
            if (Build.VERSION.SDK_INT >= 28) {
                iIntValue = AbstractC0004e.l(obj);
            } else {
                try {
                    iIntValue = ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
                } catch (IllegalAccessException e5) {
                    Log.e("IconCompat", "Unable to get icon type " + obj, e5);
                    iIntValue = -1;
                } catch (NoSuchMethodException e6) {
                    Log.e("IconCompat", "Unable to get icon type " + obj, e6);
                    iIntValue = -1;
                } catch (InvocationTargetException e7) {
                    Log.e("IconCompat", "Unable to get icon type " + obj, e7);
                    iIntValue = -1;
                }
            }
        }
        if (iIntValue == 2) {
            this.f8374e = iconCompatA.b();
        }
        this.f8375f = c.b(str);
        this.g = pendingIntent;
        this.f8371a = bundle;
        this.f8373c = true;
        this.d = true;
    }
}
