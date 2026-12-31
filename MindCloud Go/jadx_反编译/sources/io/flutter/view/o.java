package io.flutter.view;

import E.f0;
import android.R;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import io.sentry.SentryLockReason;
import io.sentry.SentryMaskingOptions;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1.i f6510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AccessibilityManager f6511c;
    public final AccessibilityViewEmbedder d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.flutter.plugin.platform.k f6512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContentResolver f6513f;
    public final HashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f6514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f6515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f6516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f6517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f6519m;
    public n n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public n f6520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public n f6521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f6522q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6523r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C1.l f6524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6525t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final d f6526v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final e f6527w;
    public final j x;
    public final m y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final l f6528z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f6508C = M.i.b(33);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f6506A = 267386881;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f6507B = -1;

    public o(View view, C1.i iVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.k kVar) {
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.g = new HashMap();
        this.f6514h = new HashMap();
        this.f6518l = 0;
        this.f6522q = new ArrayList();
        this.f6523r = 0;
        this.f6525t = false;
        this.u = false;
        C0221c c0221c = new C0221c(this);
        d dVar = new d(this);
        this.f6526v = dVar;
        int i4 = Build.VERSION.SDK_INT;
        j c0219a = i4 >= 34 ? new C0219a(this) : new p011c0.d(22);
        this.x = c0219a;
        this.f6509a = view;
        this.f6510b = iVar;
        this.f6511c = accessibilityManager;
        this.f6513f = contentResolver;
        this.d = accessibilityViewEmbedder;
        this.f6512e = kVar;
        iVar.n = c0221c;
        ((FlutterJNI) iVar.f206m).setAccessibilityDelegate(c0221c);
        dVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(dVar);
        e eVar = new e(this, accessibilityManager);
        this.f6527w = eVar;
        eVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(eVar);
        this.f6518l |= 128;
        l lVar = new l(this);
        this.f6528z = lVar;
        n(lVar.f6424a, lVar.a());
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, lVar);
        if (i4 >= 31 && view.getResources() != null) {
            n(4, i.a(view.getResources().getConfiguration()));
        }
        m mVar = new m(this);
        this.y = mVar;
        n(mVar.f6424a, mVar.a());
        contentResolver.registerContentObserver(Settings.Secure.getUriFor("accessibility_display_inversion_enabled"), false, mVar);
        if (i4 >= 34) {
            l();
            Context context = view.getContext();
            UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
            if (uiModeManager != null) {
                uiModeManager.addContrastChangeListener(context.getMainExecutor(), f0.h(c0219a));
            }
        }
        kVar.n(this);
    }

    public static String d(ByteBuffer byteBuffer, String[] strArr) {
        int i4 = byteBuffer.getInt();
        if (i4 == f6507B) {
            return null;
        }
        return strArr[i4];
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 8) {
            this.f6517k = recordFlutterId;
            this.n = null;
            return true;
        }
        if (eventType == 128) {
            this.f6521p = null;
            return true;
        }
        if (eventType == 32768) {
            this.f6516j = recordFlutterId;
            this.f6515i = null;
            return true;
        }
        if (eventType != 65536) {
            return true;
        }
        this.f6517k = null;
        this.f6516j = null;
        return true;
    }

    public final k b(int i4) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.f6514h;
        k kVar = (k) map.get(numValueOf);
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k();
        kVar2.f6450c = -1;
        kVar2.f6449b = i4;
        kVar2.f6448a = f6506A + i4;
        map.put(Integer.valueOf(i4), kVar2);
        return kVar2;
    }

    public final n c(int i4) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.g;
        n nVar = (n) map.get(numValueOf);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this);
        nVar2.f6482b = i4;
        map.put(Integer.valueOf(i4), nVar2);
        return nVar2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
        L1.g gVar;
        boolean zH;
        int i5;
        String str;
        int i6;
        int i7;
        boolean z4 = true;
        k(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.d;
        if (i4 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i4);
        }
        HashMap map = this.g;
        View view = this.f6509a;
        if (i4 == -1) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            if (map.containsKey(0)) {
                accessibilityNodeInfoObtain.addChild(view, 0);
            }
            accessibilityNodeInfoObtain.setImportantForAccessibility(false);
            return accessibilityNodeInfoObtain;
        }
        n nVar = (n) map.get(Integer.valueOf(i4));
        if (nVar != null) {
            int i8 = nVar.f6492i;
            io.flutter.plugin.platform.k kVar = this.f6512e;
            if (i8 == -1 || !kVar.r(i8)) {
                AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(view, i4);
                accessibilityNodeInfoObtain2.setImportantForAccessibility((nVar.h(12) || (nVar.e() == null && nVar.d == 0)) ? false : true);
                accessibilityNodeInfoObtain2.setViewIdResourceName("");
                String str2 = nVar.f6497o;
                if (str2 != null) {
                    accessibilityNodeInfoObtain2.setViewIdResourceName(str2);
                }
                accessibilityNodeInfoObtain2.setPackageName(view.getContext().getPackageName());
                accessibilityNodeInfoObtain2.setClassName("android.view.View");
                accessibilityNodeInfoObtain2.setSource(view, i4);
                int iA = M.i.a(f6508C[nVar.f6459E]);
                if (iA == 12) {
                    gVar = w.f6542b;
                } else if (iA == 23) {
                    gVar = w.f6541a;
                } else if (iA != 25) {
                    switch (iA) {
                        case 14:
                            gVar = w.f6543c;
                            break;
                        case SentryLockReason.ANY /* 15 */:
                        case 16:
                        case 17:
                            gVar = w.f6545f;
                            break;
                        case 18:
                            gVar = w.d;
                            break;
                        default:
                            gVar = w.g;
                            break;
                    }
                } else {
                    gVar = w.f6544e;
                }
                accessibilityNodeInfoObtain2.setFocusable(nVar.j());
                o oVar = nVar.f6480a;
                n nVar2 = oVar.n;
                if (nVar2 != null) {
                    accessibilityNodeInfoObtain2.setFocused(nVar2.f6482b == nVar.f6482b);
                }
                n nVar3 = oVar.f6515i;
                if (nVar3 != null) {
                    accessibilityNodeInfoObtain2.setAccessibilityFocused(nVar3.f6482b == nVar.f6482b);
                }
                n nVar4 = oVar.f6515i;
                if (nVar4 == null || nVar4.f6482b != nVar.f6482b) {
                    accessibilityNodeInfoObtain2.addAction(64);
                } else {
                    accessibilityNodeInfoObtain2.addAction(128);
                }
                if (nVar.g(g.SET_SELECTION)) {
                    accessibilityNodeInfoObtain2.addAction(131072);
                }
                if (nVar.g(g.COPY)) {
                    accessibilityNodeInfoObtain2.addAction(16384);
                }
                if (nVar.g(g.CUT)) {
                    accessibilityNodeInfoObtain2.addAction(65536);
                }
                if (nVar.g(g.PASTE)) {
                    accessibilityNodeInfoObtain2.addAction(32768);
                }
                if (nVar.g(g.SET_TEXT)) {
                    accessibilityNodeInfoObtain2.addAction(2097152);
                }
                if (nVar.g(g.DISMISS)) {
                    accessibilityNodeInfoObtain2.setDismissable(true);
                    accessibilityNodeInfoObtain2.addAction(1048576);
                }
                g gVar2 = g.TAP;
                if (nVar.g(gVar2)) {
                    if (nVar.f6479Z != null) {
                        accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nVar.f6479Z.f6451e));
                        accessibilityNodeInfoObtain2.setClickable(true);
                    } else {
                        accessibilityNodeInfoObtain2.addAction(16);
                        accessibilityNodeInfoObtain2.setClickable(true);
                    }
                }
                if (nVar.g(g.LONG_PRESS)) {
                    if (nVar.f6481a0 != null) {
                        accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, nVar.f6481a0.f6451e));
                        accessibilityNodeInfoObtain2.setLongClickable(true);
                    } else {
                        accessibilityNodeInfoObtain2.addAction(32);
                        accessibilityNodeInfoObtain2.setLongClickable(true);
                    }
                }
                if (nVar.h(16)) {
                    accessibilityNodeInfoObtain2.setLiveRegion(1);
                }
                accessibilityNodeInfoObtain2.setSelected(nVar.h(3));
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfoObtain2.setHeading(nVar.f6460F > 0);
                }
                ArrayList<k> arrayList = nVar.f6478Y;
                if (arrayList != null) {
                    for (k kVar2 : arrayList) {
                        accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(kVar2.f6448a, kVar2.d));
                    }
                }
                if (nVar.h(5)) {
                    accessibilityNodeInfoObtain2.setPassword(nVar.h(11));
                    if (!nVar.h(21)) {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.EditText");
                    }
                    accessibilityNodeInfoObtain2.setEditable(!nVar.h(21));
                    int i9 = nVar.g;
                    if (i9 != -1 && (i7 = nVar.f6491h) != -1) {
                        accessibilityNodeInfoObtain2.setTextSelection(i9, i7);
                    }
                    n nVar5 = oVar.f6515i;
                    if (nVar5 != null && nVar5.f6482b == nVar.f6482b) {
                        accessibilityNodeInfoObtain2.setLiveRegion(1);
                    }
                    if (nVar.g(g.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                        accessibilityNodeInfoObtain2.addAction(256);
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    if (nVar.g(g.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                        accessibilityNodeInfoObtain2.addAction(512);
                        i6 = 1;
                    }
                    if (nVar.g(g.MOVE_CURSOR_FORWARD_BY_WORD)) {
                        accessibilityNodeInfoObtain2.addAction(256);
                        i6 |= 2;
                    }
                    if (nVar.g(g.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                        accessibilityNodeInfoObtain2.addAction(512);
                        i6 |= 2;
                    }
                    accessibilityNodeInfoObtain2.setMovementGranularities(i6);
                    if (nVar.f6487e >= 0) {
                        String str3 = nVar.f6500r;
                        accessibilityNodeInfoObtain2.setMaxTextLength(((str3 == null ? 0 : str3.length()) - nVar.f6489f) + nVar.f6487e);
                    }
                }
                if (nVar.h(4)) {
                    zH = true;
                } else {
                    String str4 = nVar.f6455A;
                    zH = (str4 == null || str4.isEmpty()) ? nVar.h(23) : false;
                }
                if (zH) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.Button");
                }
                if (nVar.h(15)) {
                    accessibilityNodeInfoObtain2.setClassName(SentryMaskingOptions.IMAGE_VIEW_CLASS_NAME);
                }
                if (!nVar.g(gVar2) && nVar.h(24)) {
                    accessibilityNodeInfoObtain2.addAction(16);
                    accessibilityNodeInfoObtain2.setClickable(true);
                }
                g gVar3 = g.INCREASE;
                boolean zG = nVar.g(gVar3);
                g gVar4 = g.DECREASE;
                if (zG || nVar.g(gVar4)) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.SeekBar");
                    if (nVar.g(gVar3)) {
                        accessibilityNodeInfoObtain2.addAction(4096);
                    }
                    if (nVar.g(gVar4)) {
                        accessibilityNodeInfoObtain2.addAction(8192);
                    }
                }
                g gVar5 = g.SCROLL_LEFT;
                boolean zG2 = nVar.g(gVar5);
                g gVar6 = g.SCROLL_DOWN;
                g gVar7 = g.SCROLL_UP;
                g gVar8 = g.SCROLL_RIGHT;
                if (zG2 || nVar.g(gVar7) || nVar.g(gVar8) || nVar.g(gVar6)) {
                    accessibilityNodeInfoObtain2.setScrollable(true);
                    if (nVar.h(19)) {
                        if (nVar.g(gVar5) || nVar.g(gVar8)) {
                            accessibilityNodeInfoObtain2.setClassName("android.widget.HorizontalScrollView");
                        } else {
                            accessibilityNodeInfoObtain2.setClassName("android.widget.ScrollView");
                        }
                    }
                }
                if (nVar.g(gVar5) || nVar.g(gVar7)) {
                    accessibilityNodeInfoObtain2.addAction(4096);
                }
                if (nVar.g(gVar8) || nVar.g(gVar6)) {
                    accessibilityNodeInfoObtain2.addAction(8192);
                }
                if (oVar.m(nVar)) {
                    if (nVar.g(gVar5) || nVar.g(gVar8)) {
                        if (Build.VERSION.SDK_INT < 33) {
                            accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, nVar.f6493j, false));
                        } else {
                            accessibilityNodeInfoObtain2.setCollectionInfo(N1.b.C(nVar.f6493j));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(nVar.f6493j, 1, false));
                    } else {
                        accessibilityNodeInfoObtain2.setCollectionInfo(N1.b.n(nVar.f6493j));
                    }
                }
                n nVar6 = nVar.f6475V;
                if (nVar6 != null && oVar.m(nVar6) && nVar.f6475V.h(19)) {
                    n nVar7 = nVar.f6475V;
                    ArrayList arrayList2 = nVar7.f6476W;
                    boolean z5 = (nVar7.g(gVar5) || nVar7.g(gVar8)) ? false : true;
                    int iIndexOf = arrayList2.indexOf(nVar);
                    if (z5) {
                        if (Build.VERSION.SDK_INT < 33) {
                            accessibilityNodeInfoObtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(iIndexOf, 1, 0, 1, nVar.h(10)));
                        } else {
                            accessibilityNodeInfoObtain2.setCollectionItemInfo(N1.b.o(iIndexOf, nVar.h(10)));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        accessibilityNodeInfoObtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, iIndexOf, 1, nVar.h(10)));
                    } else {
                        accessibilityNodeInfoObtain2.setCollectionItemInfo(N1.b.D(iIndexOf, nVar.h(10)));
                    }
                }
                if (nVar.h(5)) {
                    B2.b bVar = new B2.b(15, false);
                    bVar.f162l = nVar.f6500r;
                    bVar.f163m = nVar.f6501s;
                    bVar.n = nVar.b();
                    accessibilityNodeInfoObtain2.setText(bVar.e());
                    if (Build.VERSION.SDK_INT >= 28) {
                        int i10 = 15;
                        boolean z6 = false;
                        B2.b bVar2 = new B2.b(i10, z6);
                        bVar2.f162l = nVar.f6498p;
                        bVar2.f163m = nVar.f6499q;
                        bVar2.f164o = nVar.f6455A;
                        bVar2.n = nVar.b();
                        SpannableString spannableStringE = bVar2.e();
                        B2.b bVar3 = new B2.b(i10, z6);
                        bVar3.f162l = nVar.x;
                        bVar3.f163m = nVar.y;
                        bVar3.n = nVar.b();
                        CharSequence[] charSequenceArr = {spannableStringE, bVar3.e()};
                        CharSequence charSequence = null;
                        for (int i11 = 0; i11 < 2; i11++) {
                            CharSequence charSequenceConcat = charSequenceArr[i11];
                            if (charSequenceConcat != null && charSequenceConcat.length() > 0) {
                                if (charSequence != null && charSequence.length() != 0) {
                                    charSequenceConcat = TextUtils.concat(charSequence, ", ", charSequenceConcat);
                                }
                                charSequence = charSequenceConcat;
                            }
                        }
                        i5 = 3;
                        accessibilityNodeInfoObtain2.setHintText(charSequence);
                    } else {
                        i5 = 3;
                    }
                } else {
                    i5 = 3;
                    if (!nVar.h(12)) {
                        CharSequence charSequenceE = nVar.e();
                        if (Build.VERSION.SDK_INT < 28 && nVar.f6505z != null) {
                            charSequenceE = ((Object) (charSequenceE != null ? charSequenceE : "")) + "\n" + nVar.f6505z;
                        }
                        if (charSequenceE != null) {
                            accessibilityNodeInfoObtain2.setContentDescription(charSequenceE);
                        }
                    }
                }
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 28 && (str = nVar.f6505z) != null) {
                    accessibilityNodeInfoObtain2.setTooltipText(str);
                    if (nVar.e() == null) {
                        accessibilityNodeInfoObtain2.setContentDescription(nVar.f6505z);
                    }
                }
                boolean zH2 = nVar.h(1);
                boolean zH3 = nVar.h(17);
                accessibilityNodeInfoObtain2.setCheckable(zH2 || zH3);
                if (zH2) {
                    if (nVar.h(9)) {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.RadioButton");
                    } else {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.CheckBox");
                    }
                    boolean zH4 = nVar.h(2);
                    boolean zH5 = nVar.h(26);
                    if (i12 >= 36) {
                        accessibilityNodeInfoObtain2.setChecked(zH5 ? 2 : zH4 ? 1 : 0);
                    } else {
                        accessibilityNodeInfoObtain2.setChecked(zH4);
                    }
                } else if (zH3) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.Switch");
                    boolean zH6 = nVar.h(18);
                    if (i12 >= 36) {
                        accessibilityNodeInfoObtain2.setChecked(zH6 ? 1 : 0);
                    } else {
                        accessibilityNodeInfoObtain2.setChecked(zH6);
                    }
                }
                if (i12 >= 36 && nVar.h(27)) {
                    accessibilityNodeInfoObtain2.setExpandedState(nVar.h(28) ? i5 : 1);
                    if (nVar.g(g.EXPAND)) {
                        accessibilityNodeInfoObtain2.addAction(262144);
                    }
                    if (nVar.g(g.COLLAPSE)) {
                        accessibilityNodeInfoObtain2.addAction(524288);
                    }
                }
                gVar.f(accessibilityNodeInfoObtain2, nVar);
                n nVar8 = nVar.f6475V;
                if (nVar8 != null) {
                    accessibilityNodeInfoObtain2.setParent(view, nVar8.f6482b);
                } else {
                    accessibilityNodeInfoObtain2.setParent(view);
                }
                int i13 = nVar.f6461G;
                if (i13 != -1) {
                    accessibilityNodeInfoObtain2.setTraversalAfter(view, i13);
                }
                Rect rect = nVar.f6490f0;
                n nVar9 = nVar.f6475V;
                if (nVar9 != null) {
                    Rect rect2 = nVar9.f6490f0;
                    Rect rect3 = new Rect(rect);
                    rect3.offset(-rect2.left, -rect2.top);
                    accessibilityNodeInfoObtain2.setBoundsInParent(rect3);
                } else {
                    accessibilityNodeInfoObtain2.setBoundsInParent(rect);
                }
                Rect rect4 = new Rect(rect);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                rect4.offset(iArr[0], iArr[1]);
                accessibilityNodeInfoObtain2.setBoundsInScreen(rect4);
                accessibilityNodeInfoObtain2.setVisibleToUser(true);
                if (nVar.h(7) && !nVar.h(8)) {
                    z4 = false;
                }
                accessibilityNodeInfoObtain2.setEnabled(z4);
                for (n nVar10 : nVar.f6476W) {
                    if (!nVar10.h(14)) {
                        int i14 = nVar10.f6492i;
                        if (i14 != -1) {
                            View viewA = kVar.A(i14);
                            if (!kVar.r(nVar10.f6492i) && viewA != null) {
                                viewA.setImportantForAccessibility(0);
                                accessibilityNodeInfoObtain2.addChild(viewA);
                            }
                        }
                        accessibilityNodeInfoObtain2.addChild(view, nVar10.f6482b);
                    }
                }
                return accessibilityNodeInfoObtain2;
            }
            View viewA2 = kVar.A(nVar.f6492i);
            if (viewA2 != null) {
                return accessibilityViewEmbedder.getRootNode(viewA2, nVar.f6482b, nVar.f6490f0);
            }
        }
        return null;
    }

    public final AccessibilityEvent e(int i4, int i5) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i5);
        View view = this.f6509a;
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        accessibilityEventObtain.setSource(view, i4);
        return accessibilityEventObtain;
    }

    public final boolean f(MotionEvent motionEvent, boolean z4) {
        n nVarI;
        if (this.f6511c.isTouchExplorationEnabled()) {
            HashMap map = this.g;
            if (!map.isEmpty()) {
                n nVarI2 = ((n) map.get(0)).i(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z4);
                if (nVarI2 == null || nVarI2.f6492i == -1) {
                    if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (!map.isEmpty() && (nVarI = ((n) map.get(0)).i(new float[]{x, y, 0.0f, 1.0f}, z4)) != this.f6521p) {
                            if (nVarI != null) {
                                h(nVarI.f6482b, 128);
                            }
                            n nVar = this.f6521p;
                            if (nVar != null) {
                                h(nVar.f6482b, 256);
                            }
                            this.f6521p = nVarI;
                        }
                    } else {
                        if (motionEvent.getAction() != 10) {
                            motionEvent.toString();
                            return false;
                        }
                        n nVar2 = this.f6521p;
                        if (nVar2 != null) {
                            h(nVar2.f6482b, 256);
                            this.f6521p = null;
                        }
                    }
                    return true;
                }
                if (!z4) {
                    return this.d.onAccessibilityHoverEvent(nVarI2.f6482b, motionEvent);
                }
            }
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i4) {
        if (i4 == 1) {
            n nVar = this.n;
            if (nVar != null) {
                return createAccessibilityNodeInfo(nVar.f6482b);
            }
            Integer num = this.f6517k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        } else if (i4 != 2) {
            return null;
        }
        n nVar2 = this.f6515i;
        if (nVar2 != null) {
            return createAccessibilityNodeInfo(nVar2.f6482b);
        }
        Integer num2 = this.f6516j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final boolean g(n nVar, int i4, Bundle bundle, boolean z4) {
        int i5;
        int i6 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z5 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i7 = nVar.g;
        int i8 = nVar.f6491h;
        if (i8 >= 0 && i7 >= 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 4) {
                        if (i6 == 8 || i6 == 16) {
                            if (z4) {
                                nVar.f6491h = nVar.f6500r.length();
                            } else {
                                nVar.f6491h = 0;
                            }
                        }
                    } else if (z4 && i8 < nVar.f6500r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(nVar.f6500r.substring(nVar.f6491h));
                        if (matcher.find()) {
                            nVar.f6491h = matcher.start(1) + nVar.f6491h;
                        } else {
                            nVar.f6491h = nVar.f6500r.length();
                        }
                    } else if (!z4 && nVar.f6491h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(nVar.f6500r.substring(0, nVar.f6491h));
                        if (matcher2.find()) {
                            nVar.f6491h = matcher2.start(1);
                        } else {
                            nVar.f6491h = 0;
                        }
                    }
                } else if (z4 && i8 < nVar.f6500r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(nVar.f6500r.substring(nVar.f6491h));
                    matcher3.find();
                    if (matcher3.find()) {
                        nVar.f6491h = matcher3.start(1) + nVar.f6491h;
                    } else {
                        nVar.f6491h = nVar.f6500r.length();
                    }
                } else if (!z4 && nVar.f6491h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(nVar.f6500r.substring(0, nVar.f6491h));
                    if (matcher4.find()) {
                        nVar.f6491h = matcher4.start(1);
                    }
                }
            } else if (z4 && i8 < nVar.f6500r.length()) {
                nVar.f6491h++;
            } else if (!z4 && (i5 = nVar.f6491h) > 0) {
                nVar.f6491h = i5 - 1;
            }
            if (!z5) {
                nVar.g = nVar.f6491h;
            }
        }
        if (i7 != nVar.g || i8 != nVar.f6491h) {
            String str = nVar.f6500r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent accessibilityEventE = e(nVar.f6482b, 8192);
            accessibilityEventE.getText().add(str);
            accessibilityEventE.setFromIndex(nVar.g);
            accessibilityEventE.setToIndex(nVar.f6491h);
            accessibilityEventE.setItemCount(str.length());
            i(accessibilityEventE);
        }
        C1.i iVar = this.f6510b;
        if (i6 == 1) {
            if (z4) {
                g gVar = g.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (nVar.g(gVar)) {
                    iVar.C(i4, gVar, Boolean.valueOf(z5));
                    return true;
                }
            }
            if (!z4) {
                g gVar2 = g.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
                if (nVar.g(gVar2)) {
                    iVar.C(i4, gVar2, Boolean.valueOf(z5));
                    return true;
                }
            }
        } else if (i6 == 2) {
            if (z4) {
                g gVar3 = g.MOVE_CURSOR_FORWARD_BY_WORD;
                if (nVar.g(gVar3)) {
                    iVar.C(i4, gVar3, Boolean.valueOf(z5));
                    return true;
                }
            }
            if (!z4) {
                g gVar4 = g.MOVE_CURSOR_BACKWARD_BY_WORD;
                if (nVar.g(gVar4)) {
                    iVar.C(i4, gVar4, Boolean.valueOf(z5));
                    return true;
                }
            }
        } else if (i6 == 4 || i6 == 8 || i6 == 16) {
            return true;
        }
        return false;
    }

    public final void h(int i4, int i5) {
        if (this.f6511c.isEnabled()) {
            i(e(i4, i5));
        }
    }

    public final void i(AccessibilityEvent accessibilityEvent) {
        if (this.f6511c.isEnabled()) {
            View view = this.f6509a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void j(int i4, int i5) {
        AccessibilityEvent accessibilityEventE = e(i4, 2048);
        accessibilityEventE.setContentChangeTypes(i5);
        i(accessibilityEventE);
    }

    public final void k(boolean z4) {
        if (this.f6525t == z4) {
            return;
        }
        this.f6525t = z4;
        n(1, z4);
    }

    public final void l() {
        UiModeManager uiModeManager = (UiModeManager) this.f6509a.getContext().getSystemService("uimode");
        if (uiModeManager == null) {
            n(6, false);
        } else {
            n(6, uiModeManager.getContrast() > 0.0f);
        }
    }

    public final boolean m(n nVar) {
        if (nVar.f6493j > 1) {
            n nVar2 = this.f6515i;
            n nVar3 = null;
            if (nVar2 != null) {
                n nVar4 = nVar2.f6475V;
                while (true) {
                    if (nVar4 == null) {
                        nVar4 = null;
                        break;
                    }
                    if (nVar4 == nVar) {
                        break;
                    }
                    nVar4 = nVar4.f6475V;
                }
                if (nVar4 != null) {
                    return true;
                }
            }
            n nVar5 = this.f6515i;
            C0220b c0220b = new C0220b();
            if (nVar5 != null) {
                for (n nVar6 = nVar5.f6475V; nVar6 != null; nVar6 = nVar6.f6475V) {
                    if (c0220b.test(nVar6)) {
                        nVar3 = nVar6;
                        break;
                    }
                }
                if (nVar3 != null) {
                }
            }
            return true;
        }
        return false;
    }

    public final void n(int i4, boolean z4) {
        if (z4) {
            this.f6518l = A2.j.f(i4) | this.f6518l;
        } else {
            this.f6518l = (~A2.j.f(i4)) & this.f6518l;
        }
        ((FlutterJNI) this.f6510b.f206m).setAccessibilityFeatures(this.f6518l);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i4, int i5, Bundle bundle) {
        if (i4 >= 65536) {
            boolean zPerformAction = this.d.performAction(i4, i5, bundle);
            if (zPerformAction && i5 == 128) {
                this.f6516j = null;
            }
            return zPerformAction;
        }
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.g;
        n nVar = (n) map.get(numValueOf);
        if (nVar != null) {
            g gVar = g.INCREASE;
            g gVar2 = g.DECREASE;
            C1.i iVar = this.f6510b;
            switch (i5) {
                case 16:
                    iVar.B(i4, g.TAP);
                    return true;
                case 32:
                    iVar.B(i4, g.LONG_PRESS);
                    return true;
                case 64:
                    if (this.f6515i == null) {
                        this.f6509a.invalidate();
                    }
                    this.f6515i = nVar;
                    iVar.B(i4, g.DID_GAIN_ACCESSIBILITY_FOCUS);
                    HashMap map2 = new HashMap();
                    map2.put("type", "didGainFocus");
                    map2.put("nodeId", Integer.valueOf(nVar.f6482b));
                    ((B2.b) iVar.f205l).n(map2, null);
                    h(i4, 32768);
                    if (!nVar.g(gVar) && !nVar.g(gVar2)) {
                        return true;
                    }
                    h(i4, 4);
                    return true;
                case 128:
                    n nVar2 = this.f6515i;
                    if (nVar2 != null && nVar2.f6482b == i4) {
                        this.f6515i = null;
                    }
                    Integer num = this.f6516j;
                    if (num != null && num.intValue() == i4) {
                        this.f6516j = null;
                    }
                    iVar.B(i4, g.DID_LOSE_ACCESSIBILITY_FOCUS);
                    h(i4, 65536);
                    return true;
                case 256:
                    return g(nVar, i4, bundle, true);
                case 512:
                    return g(nVar, i4, bundle, false);
                case 4096:
                    g gVar3 = g.SCROLL_UP;
                    if (nVar.g(gVar3)) {
                        iVar.B(i4, gVar3);
                        return true;
                    }
                    g gVar4 = g.SCROLL_LEFT;
                    if (nVar.g(gVar4)) {
                        iVar.B(i4, gVar4);
                        return true;
                    }
                    if (nVar.g(gVar)) {
                        nVar.f6500r = nVar.f6502t;
                        nVar.f6501s = nVar.u;
                        h(i4, 4);
                        iVar.B(i4, gVar);
                        return true;
                    }
                    break;
                case 8192:
                    g gVar5 = g.SCROLL_DOWN;
                    if (nVar.g(gVar5)) {
                        iVar.B(i4, gVar5);
                        return true;
                    }
                    g gVar6 = g.SCROLL_RIGHT;
                    if (nVar.g(gVar6)) {
                        iVar.B(i4, gVar6);
                        return true;
                    }
                    if (nVar.g(gVar2)) {
                        nVar.f6500r = nVar.f6503v;
                        nVar.f6501s = nVar.f6504w;
                        h(i4, 4);
                        iVar.B(i4, gVar2);
                        return true;
                    }
                    break;
                case 16384:
                    iVar.B(i4, g.COPY);
                    return true;
                case 32768:
                    iVar.B(i4, g.PASTE);
                    return true;
                case 65536:
                    iVar.B(i4, g.CUT);
                    return true;
                case 131072:
                    HashMap map3 = new HashMap();
                    if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                        map3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                        map3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                    } else {
                        map3.put("base", Integer.valueOf(nVar.f6491h));
                        map3.put("extent", Integer.valueOf(nVar.f6491h));
                    }
                    iVar.C(i4, g.SET_SELECTION, map3);
                    n nVar3 = (n) map.get(Integer.valueOf(i4));
                    nVar3.g = ((Integer) map3.get("base")).intValue();
                    nVar3.f6491h = ((Integer) map3.get("extent")).intValue();
                    return true;
                case 262144:
                    iVar.B(i4, g.EXPAND);
                    return true;
                case 524288:
                    iVar.B(i4, g.COLLAPSE);
                    return true;
                case 1048576:
                    iVar.B(i4, g.DISMISS);
                    return true;
                case 2097152:
                    String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                    iVar.C(i4, g.SET_TEXT, string);
                    nVar.f6500r = string;
                    nVar.f6501s = null;
                    return true;
                case R.id.accessibilityActionShowOnScreen:
                    iVar.B(i4, g.SHOW_ON_SCREEN);
                    return true;
                default:
                    k kVar = (k) this.f6514h.get(Integer.valueOf(i5 - f6506A));
                    if (kVar != null) {
                        iVar.C(i4, g.CUSTOM_ACTION, Integer.valueOf(kVar.f6449b));
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
