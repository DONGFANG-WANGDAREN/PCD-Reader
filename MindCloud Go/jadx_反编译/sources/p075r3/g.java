package p075r3;

import d4.a;
import java.util.List;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8327c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f8329f;
    public final Long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f8330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8331i;

    public g(long j4, long j5, String str, String str2, boolean z4, Long l3, Long l4, Long l5, String str3) {
        this.f8325a = j4;
        this.f8326b = j5;
        this.f8327c = str;
        this.d = str2;
        this.f8328e = z4;
        this.f8329f = l3;
        this.g = l4;
        this.f8330h = l5;
        this.f8331i = str3;
    }

    public final List a() {
        return h.o(Long.valueOf(this.f8325a), Long.valueOf(this.f8326b), this.f8327c, this.d, Boolean.valueOf(this.f8328e), this.f8329f, this.g, this.f8330h, this.f8331i);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(a(), ((g) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "ExoPlayerAudioTrackData(groupIndex=" + this.f8325a + ", trackIndex=" + this.f8326b + ", label=" + this.f8327c + ", language=" + this.d + ", isSelected=" + this.f8328e + ", bitrate=" + this.f8329f + ", sampleRate=" + this.g + ", channelCount=" + this.f8330h + ", codec=" + this.f8331i + ")";
    }
}
