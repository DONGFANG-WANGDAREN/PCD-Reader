package p075r3;

import d4.a;
import java.util.List;
import p092v3.d;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8343a;

    public n(List list) {
        this.f8343a = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return a.m(d.h(this.f8343a), d.h(((n) obj).f8343a));
    }

    public final int hashCode() {
        return d.h(this.f8343a).hashCode();
    }

    public final String toString() {
        return "NativeAudioTrackData(exoPlayerTracks=" + this.f8343a + ")";
    }
}
