package p037i3;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import h3.p;
import java.util.ArrayList;
import java.util.Locale;
import p017d2.j;
import p030g3.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f6212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6213b;

    public a(Context context, j jVar) {
        n nVar = new n(5, this);
        this.f6213b = context;
        this.f6212a = jVar;
        jVar.f4966m = nVar;
    }

    public static Locale a(String str) {
        Locale.Builder builder = new Locale.Builder();
        String[] strArrSplit = str.replace('_', '-').split("-");
        builder.setLanguage(strArrSplit[0]);
        int i4 = 1;
        if (strArrSplit.length > 1 && strArrSplit[1].length() == 4) {
            builder.setScript(strArrSplit[1]);
            i4 = 2;
        }
        if (strArrSplit.length > i4 && strArrSplit[i4].length() >= 2 && strArrSplit[i4].length() <= 3) {
            builder.setRegion(strArrSplit[i4]);
        }
        return builder.build();
    }

    public final void b(Configuration configuration) {
        ArrayList<Locale> arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        int size = locales.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(locales.get(i4));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Locale locale : arrayList) {
            locale.getLanguage();
            locale.getCountry();
            locale.getVariant();
            arrayList2.add(locale.getLanguage());
            arrayList2.add(locale.getCountry());
            arrayList2.add(locale.getScript());
            arrayList2.add(locale.getVariant());
        }
        ((p) this.f6212a.f4965l).a("setLocale", arrayList2, null);
    }
}
