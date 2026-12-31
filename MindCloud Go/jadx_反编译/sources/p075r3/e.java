package p075r3;

import d4.a;
import java.util.List;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8318c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f8319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f8320f;
    public final Long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8321h;

    public e(String str, String str2, String str3, boolean z4, Long l3, Long l4, Long l5, String str4) {
        this.f8316a = str;
        this.f8317b = str2;
        this.f8318c = str3;
        this.d = z4;
        this.f8319e = l3;
        this.f8320f = l4;
        this.g = l5;
        this.f8321h = str4;
    }

    public final List a() {
        return h.o(this.f8316a, this.f8317b, this.f8318c, Boolean.valueOf(this.d), this.f8319e, this.f8320f, this.g, this.f8321h);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(a(), ((e) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "AudioTrackMessage(id=" + this.f8316a + ", label=" + this.f8317b + ", language=" + this.f8318c + ", isSelected=" + this.d + ", bitrate=" + this.f8319e + ", sampleRate=" + this.f8320f + ", channelCount=" + this.g + ", codec=" + this.f8321h + ")";
    }
}
