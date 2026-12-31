package io.flutter.view;

import android.opengl.Matrix;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: io.flutter.view.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0221c implements X2.l, X2.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6420a;

    public /* synthetic */ C0221c(Object obj) {
        this.f6420a = obj;
    }

    public void a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        int i4;
        int i5;
        n nVar;
        int i6;
        int i7;
        n nVar2;
        String str;
        float f3;
        float f5;
        View viewA;
        Integer num;
        View viewA2;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        }
        o oVar = (o) this.f6420a;
        HashMap map = oVar.g;
        io.flutter.plugin.platform.k kVar = oVar.f6512e;
        ArrayList arrayList = oVar.f6522q;
        ArrayList<n> arrayList2 = new ArrayList();
        while (true) {
            i4 = 16;
            if (!byteBuffer.hasRemaining()) {
                break;
            }
            n nVarC = oVar.c(byteBuffer.getInt());
            ArrayList arrayList3 = nVarC.f6477X;
            o oVar2 = nVarC.f6480a;
            nVarC.f6462H = true;
            nVarC.f6467N = nVarC.f6500r;
            nVarC.f6468O = nVarC.f6498p;
            nVarC.f6463I = nVarC.f6484c;
            nVarC.f6464J = nVarC.d;
            nVarC.f6465K = nVarC.g;
            nVarC.L = nVarC.f6491h;
            nVarC.f6466M = nVarC.f6495l;
            nVarC.f6484c = byteBuffer.getLong();
            nVarC.d = byteBuffer.getInt();
            nVarC.f6487e = byteBuffer.getInt();
            nVarC.f6489f = byteBuffer.getInt();
            nVarC.g = byteBuffer.getInt();
            nVarC.f6491h = byteBuffer.getInt();
            nVarC.f6492i = byteBuffer.getInt();
            nVarC.f6493j = byteBuffer.getInt();
            nVarC.f6494k = byteBuffer.getInt();
            byteBuffer.getInt();
            nVarC.f6495l = byteBuffer.getFloat();
            nVarC.f6496m = byteBuffer.getFloat();
            nVarC.n = byteBuffer.getFloat();
            nVarC.f6459E = byteBuffer.getInt();
            nVarC.f6497o = o.d(byteBuffer, strArr);
            nVarC.f6498p = o.d(byteBuffer, strArr);
            nVarC.f6499q = n.d(byteBuffer, byteBufferArr);
            nVarC.f6500r = o.d(byteBuffer, strArr);
            nVarC.f6501s = n.d(byteBuffer, byteBufferArr);
            nVarC.f6502t = o.d(byteBuffer, strArr);
            nVarC.u = n.d(byteBuffer, byteBufferArr);
            nVarC.f6503v = o.d(byteBuffer, strArr);
            nVarC.f6504w = n.d(byteBuffer, byteBufferArr);
            nVarC.x = o.d(byteBuffer, strArr);
            nVarC.y = n.d(byteBuffer, byteBufferArr);
            nVarC.f6505z = o.d(byteBuffer, strArr);
            nVarC.f6455A = o.d(byteBuffer, strArr);
            nVarC.f6456B = o.d(byteBuffer, strArr);
            nVarC.f6457C = o.d(byteBuffer, strArr);
            nVarC.f6458D = o.d(byteBuffer, strArr);
            nVarC.f6460F = byteBuffer.getInt();
            byteBuffer.getInt();
            nVarC.f6469P = byteBuffer.getFloat();
            nVarC.f6470Q = byteBuffer.getFloat();
            nVarC.f6471R = byteBuffer.getFloat();
            nVarC.f6472S = byteBuffer.getFloat();
            float[] fArr = nVarC.f6473T;
            if (fArr == null) {
                fArr = new float[16];
            }
            for (int i8 = 0; i8 < 16; i8++) {
                fArr[i8] = byteBuffer.getFloat();
            }
            nVarC.f6473T = fArr;
            float[] fArr2 = nVarC.f6474U;
            if (fArr2 == null) {
                fArr2 = new float[16];
            }
            for (int i9 = 0; i9 < 16; i9++) {
                fArr2[i9] = byteBuffer.getFloat();
            }
            nVarC.f6474U = fArr2;
            nVarC.f6483b0 = true;
            nVarC.f6486d0 = true;
            int i10 = byteBuffer.getInt();
            ArrayList arrayList4 = nVarC.f6476W;
            arrayList4.clear();
            for (int i11 = 0; i11 < i10; i11++) {
                n nVarC2 = oVar2.c(byteBuffer.getInt());
                nVarC2.f6475V = nVarC;
                arrayList4.add(nVarC2);
            }
            int i12 = byteBuffer.getInt();
            arrayList3.clear();
            for (int i13 = 0; i13 < i12; i13++) {
                n nVarC3 = oVar2.c(byteBuffer.getInt());
                nVarC3.f6475V = nVarC;
                arrayList3.add(nVarC3);
            }
            int i14 = byteBuffer.getInt();
            if (i14 == 0) {
                nVarC.f6478Y = null;
            } else {
                ArrayList arrayList5 = nVarC.f6478Y;
                if (arrayList5 == null) {
                    nVarC.f6478Y = new ArrayList(i14);
                } else {
                    arrayList5.clear();
                }
                for (int i15 = 0; i15 < i14; i15++) {
                    k kVarB = oVar2.b(byteBuffer.getInt());
                    int i16 = kVarB.f6450c;
                    if (i16 == 1) {
                        nVarC.f6479Z = kVarB;
                    } else if (i16 == 2) {
                        nVarC.f6481a0 = kVarB;
                    } else {
                        nVarC.f6478Y.add(kVarB);
                    }
                    nVarC.f6478Y.add(kVarB);
                }
            }
            if (!nVarC.h(14)) {
                if (nVarC.h(6)) {
                    oVar.n = nVarC;
                }
                if (nVarC.f6462H) {
                    arrayList2.add(nVarC);
                }
                int i17 = nVarC.f6492i;
                if (i17 != -1 && !kVar.r(i17) && (viewA2 = kVar.A(nVarC.f6492i)) != null) {
                    viewA2.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        n nVar3 = (n) map.get(0);
        ArrayList<n> arrayList6 = new ArrayList();
        if (nVar3 != null) {
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            nVar3.l(fArr3, hashSet, false, false);
            nVar3.a(arrayList6);
        }
        n nVar4 = null;
        for (n nVar5 : arrayList6) {
            if (!arrayList.contains(Integer.valueOf(nVar5.f6482b))) {
                nVar4 = nVar5;
            }
        }
        if (nVar4 == null && !arrayList6.isEmpty()) {
            nVar4 = (n) arrayList6.get(arrayList6.size() - 1);
        }
        int i18 = 28;
        if (nVar4 != null && (nVar4.f6482b != oVar.f6523r || arrayList6.size() != arrayList.size())) {
            oVar.f6523r = nVar4.f6482b;
            String strC = nVar4.c();
            if (strC == null) {
                strC = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                oVar.f6509a.setAccessibilityPaneTitle(strC);
            } else {
                AccessibilityEvent accessibilityEventE = oVar.e(nVar4.f6482b, 32);
                accessibilityEventE.getText().add(strC);
                oVar.i(accessibilityEventE);
            }
        }
        arrayList.clear();
        Iterator it = arrayList6.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((n) it.next()).f6482b));
        }
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            i5 = 4;
            if (!it2.hasNext()) {
                break;
            }
            n nVar6 = (n) ((Map.Entry) it2.next()).getValue();
            if (!hashSet.contains(nVar6)) {
                nVar6.f6475V = null;
                if (nVar6.f6492i != -1 && (num = oVar.f6516j) != null && oVar.d.platformViewOfNode(num.intValue()) == kVar.A(nVar6.f6492i)) {
                    oVar.h(oVar.f6516j.intValue(), 65536);
                    oVar.f6516j = null;
                }
                int i19 = nVar6.f6492i;
                if (i19 != -1 && (viewA = kVar.A(i19)) != null) {
                    viewA.setImportantForAccessibility(4);
                }
                n nVar7 = oVar.f6515i;
                if (nVar7 == nVar6) {
                    oVar.h(nVar7.f6482b, 65536);
                    oVar.f6515i = null;
                }
                if (oVar.n == nVar6) {
                    oVar.n = null;
                }
                if (oVar.f6521p == nVar6) {
                    oVar.f6521p = null;
                }
                it2.remove();
            }
        }
        int i20 = 0;
        oVar.j(0, 1);
        for (n nVar8 : arrayList2) {
            if (!Float.isNaN(nVar8.f6495l) && !Float.isNaN(nVar8.f6466M) && nVar8.f6466M != nVar8.f6495l) {
                AccessibilityEvent accessibilityEventE2 = oVar.e(nVar8.f6482b, 4096);
                float f6 = nVar8.f6495l;
                float f7 = nVar8.f6496m;
                if (Float.isInfinite(f7)) {
                    if (f6 > 70000.0f) {
                        f6 = 70000.0f;
                    }
                    f7 = 100000.0f;
                }
                if (Float.isInfinite(nVar8.n)) {
                    f3 = f7 + 100000.0f;
                    if (f6 < -70000.0f) {
                        f6 = -70000.0f;
                    }
                    f5 = f6 + 100000.0f;
                } else {
                    float f8 = nVar8.n;
                    f3 = f7 - f8;
                    f5 = f6 - f8;
                }
                int i21 = nVar8.f6464J;
                if ((i21 & 16) != 0 || (i21 & 32) != 0) {
                    accessibilityEventE2.setScrollY((int) f5);
                    accessibilityEventE2.setMaxScrollY((int) f3);
                } else if ((i21 & 4) != 0 || (i21 & 8) != 0) {
                    accessibilityEventE2.setScrollX((int) f5);
                    accessibilityEventE2.setMaxScrollX((int) f3);
                }
                int i22 = nVar8.f6493j;
                if (i22 > 0) {
                    accessibilityEventE2.setItemCount(i22);
                    accessibilityEventE2.setFromIndex(nVar8.f6494k);
                    Iterator it3 = nVar8.f6477X.iterator();
                    int i23 = i20;
                    while (it3.hasNext()) {
                        if (!((n) it3.next()).h(14)) {
                            i23++;
                        }
                    }
                    accessibilityEventE2.setToIndex((nVar8.f6494k + i23) - 1);
                }
                oVar.i(accessibilityEventE2);
            }
            if (nVar8.h(i4) && (((str = nVar8.f6498p) != null || nVar8.f6468O != null) && (str == null || !str.equals(nVar8.f6468O)))) {
                oVar.j(nVar8.f6482b, 1);
            }
            if (Build.VERSION.SDK_INT >= 36) {
                if (nVar8.f6462H && (nVar8.h(2) != nVar8.f(2) || nVar8.h(26) != nVar8.f(26) || nVar8.h(18) != nVar8.f(18))) {
                    oVar.j(nVar8.f6482b, 8192);
                }
                if (nVar8.f6462H && (nVar8.h(i18) != nVar8.f(i18) || nVar8.h(27) != nVar8.f(27))) {
                    oVar.j(nVar8.f6482b, 16384);
                }
            }
            n nVar9 = oVar.f6515i;
            if (nVar9 != null && nVar9.f6482b == nVar8.f6482b && !nVar8.f(3) && nVar8.h(3)) {
                AccessibilityEvent accessibilityEventE3 = oVar.e(nVar8.f6482b, i5);
                accessibilityEventE3.getText().add(nVar8.f6498p);
                oVar.i(accessibilityEventE3);
            }
            n nVar10 = oVar.n;
            if (nVar10 != null && (i6 = nVar10.f6482b) == (i7 = nVar8.f6482b) && ((nVar2 = oVar.f6520o) == null || nVar2.f6482b != i6)) {
                oVar.f6520o = nVar10;
                oVar.i(oVar.e(i7, 8));
            } else if (nVar10 == null) {
                oVar.f6520o = null;
            }
            n nVar11 = oVar.n;
            if (nVar11 != null && nVar11.f6482b == nVar8.f6482b && nVar8.f(5) && nVar8.h(5) && ((nVar = oVar.f6515i) == null || nVar.f6482b == oVar.n.f6482b)) {
                String str2 = nVar8.f6467N;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = nVar8.f6500r;
                String str4 = str3 != null ? str3 : "";
                AccessibilityEvent accessibilityEventE4 = oVar.e(nVar8.f6482b, i4);
                accessibilityEventE4.setBeforeText(str2);
                accessibilityEventE4.getText().add(str4);
                int i24 = i20;
                while (i24 < str2.length() && i24 < str4.length() && str2.charAt(i24) == str4.charAt(i24)) {
                    i24++;
                }
                if (i24 < str2.length() || i24 < str4.length()) {
                    accessibilityEventE4.setFromIndex(i24);
                    int length = str2.length() - 1;
                    int length2 = str4.length() - 1;
                    while (length >= i24 && length2 >= i24 && str2.charAt(length) == str4.charAt(length2)) {
                        length--;
                        length2--;
                    }
                    accessibilityEventE4.setRemovedCount((length - i24) + 1);
                    accessibilityEventE4.setAddedCount((length2 - i24) + 1);
                } else {
                    accessibilityEventE4 = null;
                }
                if (accessibilityEventE4 != null) {
                    oVar.i(accessibilityEventE4);
                }
                if (nVar8.f6465K != nVar8.g || nVar8.L != nVar8.f6491h) {
                    AccessibilityEvent accessibilityEventE5 = oVar.e(nVar8.f6482b, 8192);
                    accessibilityEventE5.getText().add(str4);
                    accessibilityEventE5.setFromIndex(nVar8.g);
                    accessibilityEventE5.setToIndex(nVar8.f6491h);
                    accessibilityEventE5.setItemCount(str4.length());
                    oVar.i(accessibilityEventE5);
                }
            }
            i18 = 28;
            i5 = 4;
            i20 = 0;
            i4 = 16;
        }
    }
}
