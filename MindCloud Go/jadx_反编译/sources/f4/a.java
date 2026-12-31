package f4;

import K3.i;
import android.media.AudioAttributes;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5357c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5359f;

    public a(boolean z4, boolean z5, int i4, int i5, int i6, int i7) {
        this.f5355a = z4;
        this.f5356b = z5;
        this.f5357c = i4;
        this.d = i5;
        this.f5358e = i6;
        this.f5359f = i7;
    }

    public static a b(a aVar) {
        boolean z4 = aVar.f5355a;
        boolean z5 = aVar.f5356b;
        int i4 = aVar.f5357c;
        int i5 = aVar.d;
        int i6 = aVar.f5358e;
        int i7 = aVar.f5359f;
        aVar.getClass();
        return new a(z4, z5, i4, i5, i6, i7);
    }

    public final AudioAttributes a() {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(this.d).setContentType(this.f5357c).build();
        i.d(audioAttributesBuild, "build(...)");
        return audioAttributesBuild;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5355a == aVar.f5355a && this.f5356b == aVar.f5356b && this.f5357c == aVar.f5357c && this.d == aVar.d && this.f5358e == aVar.f5358e && this.f5359f == aVar.f5359f;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f5355a), Boolean.valueOf(this.f5356b), Integer.valueOf(this.f5357c), Integer.valueOf(this.d), Integer.valueOf(this.f5358e), Integer.valueOf(this.f5359f));
    }

    public final String toString() {
        return "AudioContextAndroid(isSpeakerphoneOn=" + this.f5355a + ", stayAwake=" + this.f5356b + ", contentType=" + this.f5357c + ", usageType=" + this.d + ", audioFocus=" + this.f5358e + ", audioMode=" + this.f5359f + ')';
    }
}
