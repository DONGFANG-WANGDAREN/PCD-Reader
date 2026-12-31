package g4;

import android.media.SoundPool;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SoundPool f5755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f5756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f5757c;

    public l(SoundPool soundPool) {
        this.f5755a = soundPool;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        K3.i.d(mapSynchronizedMap, "synchronizedMap(...)");
        this.f5756b = mapSynchronizedMap;
        Map mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap());
        K3.i.d(mapSynchronizedMap2, "synchronizedMap(...)");
        this.f5757c = mapSynchronizedMap2;
    }
}
