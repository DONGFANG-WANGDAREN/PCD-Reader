package androidx.core.graphics.drawable;

import E.AbstractC0004e;
import M.j;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f3600k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3602b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f3608j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3601a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f3603c = null;
    public Parcelable d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3604e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3605f = 0;
    public ColorStateList g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f3606h = f3600k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3607i = null;

    public static IconCompat a(int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3603c = null;
        iconCompat.d = null;
        iconCompat.f3605f = 0;
        iconCompat.g = null;
        iconCompat.f3606h = f3600k;
        iconCompat.f3607i = null;
        iconCompat.f3601a = 2;
        iconCompat.f3604e = i4;
        iconCompat.f3602b = "";
        iconCompat.f3608j = "";
        return iconCompat;
    }

    public final int b() {
        int i4 = this.f3601a;
        if (i4 != -1) {
            if (i4 == 2) {
                return this.f3604e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        Object obj = this.f3602b;
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0004e.d(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e5) {
            Log.e("IconCompat", "Unable to get icon resource", e5);
            return 0;
        } catch (NoSuchMethodException e6) {
            Log.e("IconCompat", "Unable to get icon resource", e6);
            return 0;
        } catch (InvocationTargetException e7) {
            Log.e("IconCompat", "Unable to get icon resource", e7);
            return 0;
        }
    }

    public final Uri c() {
        int i4 = this.f3601a;
        if (i4 != -1) {
            if (i4 == 4 || i4 == 6) {
                return Uri.parse((String) this.f3602b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        Object obj = this.f3602b;
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0004e.m(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e5) {
            Log.e("IconCompat", "Unable to get icon uri", e5);
            return null;
        } catch (NoSuchMethodException e6) {
            Log.e("IconCompat", "Unable to get icon uri", e6);
            return null;
        } catch (InvocationTargetException e7) {
            Log.e("IconCompat", "Unable to get icon uri", e7);
            return null;
        }
    }

    public final String toString() {
        String str;
        if (this.f3601a == -1) {
            return String.valueOf(this.f3602b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f3601a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f3601a) {
            case 1:
            case j.STRING_FIELD_NUMBER /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.f3602b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f3602b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f3608j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(b())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f3604e);
                if (this.f3605f != 0) {
                    sb.append(" off=");
                    sb.append(this.f3605f);
                }
                break;
            case 4:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f3602b);
                break;
        }
        if (this.g != null) {
            sb.append(" tint=");
            sb.append(this.g);
        }
        if (this.f3606h != f3600k) {
            sb.append(" mode=");
            sb.append(this.f3606h);
        }
        sb.append(")");
        return sb.toString();
    }
}
