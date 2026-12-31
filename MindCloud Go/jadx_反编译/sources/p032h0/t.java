package p032h0;

import U.E;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class t implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5926c;

    public t(String str, String str2, List list) {
        this.f5924a = str;
        this.f5925b = str2;
        this.f5926c = Collections.unmodifiableList(new ArrayList(list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (TextUtils.equals(this.f5924a, tVar.f5924a) && TextUtils.equals(this.f5925b, tVar.f5925b) && this.f5926c.equals(tVar.f5926c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f5924a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f5925b;
        return this.f5926c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strF;
        StringBuilder sb = new StringBuilder("HlsTrackMetadataEntry");
        String str = this.f5924a;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder(" [");
            sb2.append(str);
            sb2.append(", ");
            strF = a.f(sb2, this.f5925b, "]");
        } else {
            strF = "";
        }
        sb.append(strF);
        return sb.toString();
    }
}
