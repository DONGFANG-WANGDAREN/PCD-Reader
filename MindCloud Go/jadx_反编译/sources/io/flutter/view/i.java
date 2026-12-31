package io.flutter.view;

import android.content.res.Configuration;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static boolean a(Configuration configuration) {
        int i4 = configuration.fontWeightAdjustment;
        return i4 != Integer.MAX_VALUE && i4 >= 300;
    }
}
