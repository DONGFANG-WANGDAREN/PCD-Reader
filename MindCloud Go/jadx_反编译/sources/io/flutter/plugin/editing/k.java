package io.flutter.plugin.editing;

import E.C0013n;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.text.Selection;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import h3.p;
import io.flutter.plugin.platform.r;
import io.flutter.plugin.platform.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p030g3.o;
import p030g3.q;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputMethodManager f6298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f6299c;
    public final p017d2.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0013n f6300e = new C0013n(1, 0, 6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f6301f;
    public SparseArray g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f6302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InputConnection f6304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f6305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f6306l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f6307m;
    public final ImeSyncDeferringInsetsCallback n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q f6308o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6309p;

    public k(View view, p017d2.j jVar, p004a3.b bVar, s sVar, r rVar) {
        this.f6297a = view;
        this.f6302h = new f(null, view);
        this.f6298b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            this.f6299c = i.f(view.getContext().getSystemService(i.l()));
        } else {
            this.f6299c = null;
        }
        if (i4 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new j(this));
        }
        this.d = jVar;
        jVar.f4966m = new j(this);
        ((p) jVar.f4965l).a("TextInputClient.requestExistingInputState", null, null);
        this.f6305k = sVar;
        sVar.f6381q = this;
        this.f6306l = rVar;
        rVar.f6360p = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        if (r7 == r0.f5725e) goto L44;
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // io.flutter.plugin.editing.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z4) {
        AutofillManager autofillManager;
        if (z4) {
            String string = this.f6302h.toString();
            if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.f6299c) != null && this.g != null) {
                autofillManager.notifyValueChanged(this.f6297a, ((String) this.f6301f.f5715j.f162l).hashCode(), AutofillValue.forText(string));
            }
        }
        f fVar = this.f6302h;
        fVar.getClass();
        int selectionStart = Selection.getSelectionStart(fVar);
        f fVar2 = this.f6302h;
        fVar2.getClass();
        int selectionEnd = Selection.getSelectionEnd(fVar2);
        f fVar3 = this.f6302h;
        fVar3.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(fVar3);
        f fVar4 = this.f6302h;
        fVar4.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(fVar4);
        f fVar5 = this.f6302h;
        fVar5.getClass();
        ArrayList arrayList = fVar5.f6280o;
        ArrayList<h> arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        if (this.f6308o != null) {
            if (this.f6302h.toString().equals(this.f6308o.f5722a)) {
                q qVar = this.f6308o;
                if (selectionStart == qVar.f5723b) {
                    if (selectionEnd == qVar.f5724c) {
                        if (composingSpanStart == qVar.d) {
                        }
                    }
                }
            }
            this.f6302h.toString();
            boolean z5 = this.f6301f.f5711e;
            p017d2.j jVar = this.d;
            if (z5) {
                int i4 = this.f6300e.f309c;
                jVar.getClass();
                arrayList2.size();
                HashMap map = new HashMap();
                JSONArray jSONArray = new JSONArray();
                for (h hVar : arrayList2) {
                    hVar.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("oldText", hVar.f6290a.toString());
                        jSONObject.put("deltaText", hVar.f6291b.toString());
                        jSONObject.put("deltaStart", hVar.f6292c);
                        jSONObject.put("deltaEnd", hVar.d);
                        jSONObject.put("selectionBase", hVar.f6293e);
                        jSONObject.put("selectionExtent", hVar.f6294f);
                        jSONObject.put("composingBase", hVar.g);
                        jSONObject.put("composingExtent", hVar.f6295h);
                    } catch (JSONException e5) {
                        Log.e("TextEditingDelta", "unable to create JSONObject: " + e5);
                    }
                    jSONArray.put(jSONObject);
                }
                map.put("deltas", jSONArray);
                ((p) jVar.f4965l).a("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i4), map), null);
                this.f6302h.f6280o.clear();
            } else {
                int i5 = this.f6300e.f309c;
                String string2 = this.f6302h.toString();
                jVar.getClass();
                ((p) jVar.f4965l).a("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i5), p017d2.j.g0(string2, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd)), null);
            }
            this.f6308o = new q(this.f6302h.toString(), selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
            return;
        }
        this.f6302h.f6280o.clear();
    }

    public final void b(int i4) {
        C0013n c0013n = this.f6300e;
        int i5 = c0013n.f308b;
        if ((i5 == 3 || i5 == 4) && c0013n.f309c == i4) {
            this.f6300e = new C0013n(1, 0, 6);
            d();
            View view = this.f6297a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f6298b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f6303i = false;
        }
    }

    public final void c() {
        this.f6305k.f6381q = null;
        this.f6306l.f6360p = null;
        this.d.f4966m = null;
        d();
        this.f6302h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        AutofillManager autofillManager;
        o oVar;
        B2.b bVar;
        if (Build.VERSION.SDK_INT < 26 || (autofillManager = this.f6299c) == null || (oVar = this.f6301f) == null || (bVar = oVar.f5715j) == null || this.g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f6297a, ((String) bVar.f162l).hashCode());
    }

    public final void e(o oVar) {
        B2.b bVar;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (oVar == null || (bVar = oVar.f5715j) == null) {
            this.g = null;
            return;
        }
        o[] oVarArr = oVar.f5717l;
        SparseArray sparseArray = new SparseArray();
        this.g = sparseArray;
        if (oVarArr == null) {
            sparseArray.put(((String) bVar.f162l).hashCode(), oVar);
            return;
        }
        for (o oVar2 : oVarArr) {
            B2.b bVar2 = oVar2.f5715j;
            if (bVar2 != null) {
                String str = (String) bVar2.f162l;
                this.g.put(str.hashCode(), oVar2);
                this.f6299c.notifyValueChanged(this.f6297a, str.hashCode(), AutofillValue.forText(((q) bVar2.n).f5722a));
            }
        }
    }
}
