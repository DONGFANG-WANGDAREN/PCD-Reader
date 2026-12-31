package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p078s1.a;
import p078s1.b;
import p078s1.c;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f3595a;
        boolean z4 = true;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f3595a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f3596b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f8475e);
        }
        remoteActionCompat.f3596b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f3597c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f8475e);
        }
        remoteActionCompat.f3597c = charSequence2;
        remoteActionCompat.d = (PendingIntent) aVar.f(remoteActionCompat.d, 4);
        boolean z5 = remoteActionCompat.f3598e;
        if (aVar.e(5)) {
            z5 = ((b) aVar).f8475e.readInt() != 0;
        }
        remoteActionCompat.f3598e = z5;
        boolean z6 = remoteActionCompat.f3599f;
        if (!aVar.e(6)) {
            z4 = z6;
        } else if (((b) aVar).f8475e.readInt() == 0) {
            z4 = false;
        }
        remoteActionCompat.f3599f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f3595a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f3596b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f8475e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f3597c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z4 = remoteActionCompat.f3598e;
        aVar.h(5);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = remoteActionCompat.f3599f;
        aVar.h(6);
        parcel.writeInt(z5 ? 1 : 0);
    }
}
