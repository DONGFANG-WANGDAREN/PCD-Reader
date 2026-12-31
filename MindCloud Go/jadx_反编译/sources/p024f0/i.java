package p024f0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5285c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5286e;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f5283a = str;
        this.f5284b = str2;
        this.f5285c = str3;
        this.d = str4;
        this.f5286e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Objects.equals(this.f5283a, iVar.f5283a) && Objects.equals(this.f5284b, iVar.f5284b) && Objects.equals(this.f5285c, iVar.f5285c) && Objects.equals(this.d, iVar.d) && Objects.equals(this.f5286e, iVar.f5286e);
    }

    public final int hashCode() {
        String str = this.f5283a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f5284b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f5285c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f5286e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
