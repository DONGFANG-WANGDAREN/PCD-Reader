package io.sentry.android.replay.video;

import J3.a;
import K3.i;
import K3.j;
import T3.o;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleVideoEncoder$hasExynosCodec$2 extends j implements a {
    public static final SimpleVideoEncoder$hasExynosCodec$2 INSTANCE = new SimpleVideoEncoder$hasExynosCodec$2();

    public SimpleVideoEncoder$hasExynosCodec$2() {
        super(0);
    }

    @Override // J3.a
    public final Boolean invoke() {
        boolean z4 = false;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        i.d(codecInfos, "getCodecInfos(...)");
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            String name = mediaCodecInfo.getName();
            i.d(name, "getName(...)");
            if (o.R(name, "c2.exynos", false)) {
                z4 = true;
                break;
            }
        }
        return Boolean.valueOf(z4);
    }
}
