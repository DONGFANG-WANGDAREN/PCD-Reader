package p104z0;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface r {
    o[] b();

    default o[] c(Uri uri, Map map) {
        return b();
    }
}
