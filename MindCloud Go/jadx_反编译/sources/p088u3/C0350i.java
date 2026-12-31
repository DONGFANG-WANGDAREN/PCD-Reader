package p088u3;

import K3.i;
import M.j;
import Q2.b;
import android.content.Context;
import android.hardware.display.DisplayManager;
import io.flutter.view.A;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: u3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0350i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f8751a;

    public C0350i(b bVar, int i4) {
        switch (i4) {
            case 1:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 2:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 3:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 4:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 8:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 9:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 10:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 11:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 12:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 13:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            case 14:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
            default:
                i.e(bVar, "pigeonRegistrar");
                this.f8751a = bVar;
                break;
        }
    }

    public S a() {
        DisplayManager displayManager = (DisplayManager) ((Context) this.f8751a.f1401k).getSystemService("display");
        ArrayList arrayListP = V.i.P(displayManager);
        S s4 = new S(this);
        ArrayList arrayListP2 = V.i.P(displayManager);
        arrayListP2.removeAll(arrayListP);
        if (!arrayListP2.isEmpty()) {
            Iterator it = arrayListP2.iterator();
            while (it.hasNext()) {
                displayManager.unregisterDisplayListener((DisplayManager.DisplayListener) it.next());
                displayManager.registerDisplayListener(new A(arrayListP2, displayManager, 1), null);
            }
        }
        return s4;
    }
}
