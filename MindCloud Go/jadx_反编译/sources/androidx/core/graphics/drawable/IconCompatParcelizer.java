package androidx.core.graphics.drawable;

import M.j;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import p078s1.a;
import p078s1.b;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i4 = iconCompat.f3601a;
        if (aVar.e(1)) {
            i4 = ((b) aVar).f8475e.readInt();
        }
        iconCompat.f3601a = i4;
        byte[] bArr = iconCompat.f3603c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f8475e;
            int i5 = parcel.readInt();
            if (i5 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i5];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f3603c = bArr;
        iconCompat.d = aVar.f(iconCompat.d, 3);
        int i6 = iconCompat.f3604e;
        if (aVar.e(4)) {
            i6 = ((b) aVar).f8475e.readInt();
        }
        iconCompat.f3604e = i6;
        int i7 = iconCompat.f3605f;
        if (aVar.e(5)) {
            i7 = ((b) aVar).f8475e.readInt();
        }
        iconCompat.f3605f = i7;
        iconCompat.g = (ColorStateList) aVar.f(iconCompat.g, 6);
        String string = iconCompat.f3607i;
        if (aVar.e(7)) {
            string = ((b) aVar).f8475e.readString();
        }
        iconCompat.f3607i = string;
        String string2 = iconCompat.f3608j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f8475e.readString();
        }
        iconCompat.f3608j = string2;
        iconCompat.f3606h = PorterDuff.Mode.valueOf(iconCompat.f3607i);
        switch (iconCompat.f3601a) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f3602b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case j.STRING_FIELD_NUMBER /* 5 */:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.f3602b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f3603c;
                iconCompat.f3602b = bArr3;
                iconCompat.f3601a = 3;
                iconCompat.f3604e = 0;
                iconCompat.f3605f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(iconCompat.f3603c, Charset.forName("UTF-16"));
                iconCompat.f3602b = str;
                if (iconCompat.f3601a == 2 && iconCompat.f3608j == null) {
                    iconCompat.f3608j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f3602b = iconCompat.f3603c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f3607i = iconCompat.f3606h.name();
        switch (iconCompat.f3601a) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                iconCompat.d = (Parcelable) iconCompat.f3602b;
                break;
            case 1:
            case j.STRING_FIELD_NUMBER /* 5 */:
                iconCompat.d = (Parcelable) iconCompat.f3602b;
                break;
            case 2:
                iconCompat.f3603c = ((String) iconCompat.f3602b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f3603c = (byte[]) iconCompat.f3602b;
                break;
            case 4:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f3603c = iconCompat.f3602b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i4 = iconCompat.f3601a;
        if (-1 != i4) {
            aVar.h(1);
            ((b) aVar).f8475e.writeInt(i4);
        }
        byte[] bArr = iconCompat.f3603c;
        if (bArr != null) {
            aVar.h(2);
            Parcel parcel = ((b) aVar).f8475e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f8475e.writeParcelable(parcelable, 0);
        }
        int i5 = iconCompat.f3604e;
        if (i5 != 0) {
            aVar.h(4);
            ((b) aVar).f8475e.writeInt(i5);
        }
        int i6 = iconCompat.f3605f;
        if (i6 != 0) {
            aVar.h(5);
            ((b) aVar).f8475e.writeInt(i6);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f8475e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f3607i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f8475e.writeString(str);
        }
        String str2 = iconCompat.f3608j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f8475e.writeString(str2);
        }
    }
}
