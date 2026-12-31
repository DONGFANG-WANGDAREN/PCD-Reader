package androidx.appcompat.widget;

import B3.f;
import C1.i;
import E.H;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.mindcloudgo.go.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p042k.A0;
import p042k.AbstractC0253m;
import p042k.B0;
import p042k.C0263r0;
import p042k.C0271v0;
import p042k.C0273w0;
import p042k.D0;
import p042k.InterfaceC0275x0;
import p042k.InterfaceC0277y0;
import p042k.InterfaceC0279z0;
import p042k.RunnableC0265s0;
import p042k.ViewOnFocusChangeListenerC0267t0;
import p042k.ViewOnLayoutChangeListenerC0269u0;
import p042k.Y;
import p042k.Z;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends Y implements p034i.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final f f3465q0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final View f3466A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final View f3467B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final View f3468C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ImageView f3469D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ImageView f3470E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final ImageView f3471F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ImageView f3472G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final View f3473H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public B0 f3474I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Rect f3475J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final Rect f3476K;
    public final int[] L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int[] f3477M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final ImageView f3478N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final Drawable f3479O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final int f3480P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f3481Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final Intent f3482R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final Intent f3483S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final CharSequence f3484T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public View.OnFocusChangeListener f3485U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public View.OnClickListener f3486V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f3487W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3488a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public I.c f3489b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f3490c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CharSequence f3491d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f3492e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3493f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f3494g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f3495h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public CharSequence f3496i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f3497j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3498k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public SearchableInfo f3499l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Bundle f3500m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final RunnableC0265s0 f3501n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final RunnableC0265s0 f3502o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final WeakHashMap f3503p0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SearchAutoComplete f3504z;

    public static class SearchAutoComplete extends AbstractC0253m {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f3505o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public SearchView f3506p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f3507q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final d f3508r;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3508r = new d(this);
            this.f3505o = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i4 = configuration.screenWidthDp;
            int i5 = configuration.screenHeightDp;
            if (i4 >= 960 && i5 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i4 < 600) {
                return (i4 < 640 || i5 < 480) ? 160 : 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            f fVar = SearchView.f3465q0;
            fVar.getClass();
            f.a();
            Method method = fVar.f188c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f3505o <= 0 || super.enoughToFilter();
        }

        @Override // p042k.AbstractC0253m, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f3507q) {
                d dVar = this.f3508r;
                removeCallbacks(dVar);
                post(dVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z4, int i4, Rect rect) {
            super.onFocusChanged(z4, i4, rect);
            SearchView searchView = this.f3506p;
            searchView.u(searchView.f3488a0);
            searchView.post(searchView.f3501n0);
            if (searchView.f3504z.hasFocus()) {
                searchView.j();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i4, KeyEvent keyEvent) {
            if (i4 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f3506p.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i4, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z4) {
            super.onWindowFocusChanged(z4);
            if (z4 && this.f3506p.hasFocus() && getVisibility() == 0) {
                this.f3507q = true;
                Context context = getContext();
                f fVar = SearchView.f3465q0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z4) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.f3508r;
            if (!z4) {
                this.f3507q = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f3507q = true;
                    return;
                }
                this.f3507q = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f3506p = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i4) {
            super.setThreshold(i4);
            this.f3505o = i4;
        }
    }

    static {
        f fVar = null;
        if (Build.VERSION.SDK_INT < 29) {
            f fVar2 = new f();
            fVar2.f186a = null;
            fVar2.f187b = null;
            fVar2.f188c = null;
            f.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                fVar2.f186a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                fVar2.f187b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                fVar2.f188c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            fVar = fVar2;
        }
        f3465q0 = fVar;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f3504z;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f3493f0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f3504z;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f3493f0 = false;
    }

    public int getImeOptions() {
        return this.f3504z.getImeOptions();
    }

    public int getInputType() {
        return this.f3504z.getInputType();
    }

    public int getMaxWidth() {
        return this.f3494g0;
    }

    public CharSequence getQuery() {
        return this.f3504z.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f3491d0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f3499l0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f3484T : getContext().getText(this.f3499l0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f3481Q;
    }

    public int getSuggestionRowLayout() {
        return this.f3480P;
    }

    public I.c getSuggestionsAdapter() {
        return this.f3489b0;
    }

    public final Intent h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f3496i0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f3500m0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f3499l0.getSearchActivity());
        return intent;
    }

    public final Intent i(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3500m0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void j() {
        int i4 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f3504z;
        if (i4 >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        f fVar = f3465q0;
        fVar.getClass();
        f.a();
        Method method = fVar.f186a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        fVar.getClass();
        f.a();
        Method method2 = fVar.f187b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void k() {
        SearchAutoComplete searchAutoComplete = this.f3504z;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f3487W) {
            clearFocus();
            u(true);
        }
    }

    public final void l(int i4) {
        int position;
        String strH;
        Cursor cursor = this.f3489b0.f555m;
        if (cursor != null && cursor.moveToPosition(i4)) {
            Intent intentH = null;
            try {
                int i5 = D0.f6909H;
                String strH2 = D0.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f3499l0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = D0.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f3499l0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = D0.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentH = h(strH2, strH3 == null ? null : Uri.parse(strH3), D0.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), D0.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e5) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e5);
            }
            if (intentH != null) {
                try {
                    getContext().startActivity(intentH);
                } catch (RuntimeException e6) {
                    Log.e("SearchView", "Failed launch activity: " + intentH, e6);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f3504z;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void m(int i4) {
        Editable text = this.f3504z.getText();
        Cursor cursor = this.f3489b0.f555m;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i4)) {
            setQuery(text);
            return;
        }
        String strC = this.f3489b0.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    public final void n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f3504z;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f3499l0 != null) {
            getContext().startActivity(h("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f3501n0);
        post(this.f3502o0);
        super.onDetachedFromWindow();
    }

    @Override // p042k.Y, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        if (z4) {
            SearchAutoComplete searchAutoComplete = this.f3504z;
            int[] iArr = this.L;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f3477M;
            getLocationInWindow(iArr2);
            int i8 = iArr[1] - iArr2[1];
            int i9 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i9;
            int height = searchAutoComplete.getHeight() + i8;
            Rect rect = this.f3475J;
            rect.set(i9, i8, width, height);
            int i10 = rect.left;
            int i11 = rect.right;
            int i12 = i7 - i5;
            Rect rect2 = this.f3476K;
            rect2.set(i10, 0, i11, i12);
            B0 b5 = this.f3474I;
            if (b5 == null) {
                B0 b6 = new B0(rect2, rect, searchAutoComplete);
                this.f3474I = b6;
                setTouchDelegate(b6);
            } else {
                b5.f6901b.set(rect2);
                Rect rect3 = b5.d;
                rect3.set(rect2);
                int i13 = -b5.f6903e;
                rect3.inset(i13, i13);
                b5.f6902c.set(rect);
            }
        }
    }

    @Override // p042k.Y, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        if (this.f3488a0) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            int i7 = this.f3494g0;
            size = i7 > 0 ? Math.min(i7, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f3494g0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i6 = this.f3494g0) > 0) {
            size = Math.min(i6, size);
        }
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof A0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        A0 a4 = (A0) parcelable;
        super.onRestoreInstanceState(a4.f631k);
        u(a4.f6893m);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        A0 a4 = new A0(super.onSaveInstanceState());
        a4.f6893m = this.f3488a0;
        return a4;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        post(this.f3501n0);
    }

    public final void p() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f3504z.getText());
        int i4 = (!zIsEmpty || (this.f3487W && !this.f3497j0)) ? 0 : 8;
        ImageView imageView = this.f3471F;
        imageView.setVisibility(i4);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void q() {
        int[] iArr = this.f3504z.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f3467B.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f3468C.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z4 = this.f3487W;
        SearchAutoComplete searchAutoComplete = this.f3504z;
        CharSequence charSequence2 = charSequence;
        if (z4) {
            Drawable drawable = this.f3479O;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i4, Rect rect) {
        if (this.f3493f0 || !isFocusable()) {
            return false;
        }
        if (this.f3488a0) {
            return super.requestFocus(i4, rect);
        }
        boolean zRequestFocus = this.f3504z.requestFocus(i4, rect);
        if (zRequestFocus) {
            u(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        this.f3468C.setVisibility(((this.f3490c0 || this.f3495h0) && !this.f3488a0 && (this.f3470E.getVisibility() == 0 || this.f3472G.getVisibility() == 0)) ? 0 : 8);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f3500m0 = bundle;
    }

    public void setIconified(boolean z4) {
        if (z4) {
            k();
            return;
        }
        u(false);
        SearchAutoComplete searchAutoComplete = this.f3504z;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f3486V;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z4) {
        if (this.f3487W == z4) {
            return;
        }
        this.f3487W = z4;
        u(z4);
        r();
    }

    public void setImeOptions(int i4) {
        this.f3504z.setImeOptions(i4);
    }

    public void setInputType(int i4) {
        this.f3504z.setInputType(i4);
    }

    public void setMaxWidth(int i4) {
        this.f3494g0 = i4;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f3485U = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f3486V = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f3491d0 = charSequence;
        r();
    }

    public void setQueryRefinementEnabled(boolean z4) {
        this.f3492e0 = z4;
        I.c cVar = this.f3489b0;
        if (cVar instanceof D0) {
            ((D0) cVar).f6922z = z4 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z4;
        this.f3499l0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f3504z;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f3499l0.getImeOptions());
            int inputType = this.f3499l0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f3499l0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            I.c cVar = this.f3489b0;
            if (cVar != null) {
                cVar.b(null);
            }
            if (this.f3499l0.getSuggestAuthority() != null) {
                D0 d5 = new D0(getContext(), this, this.f3499l0, this.f3503p0);
                this.f3489b0 = d5;
                searchAutoComplete.setAdapter(d5);
                ((D0) this.f3489b0).f6922z = this.f3492e0 ? 2 : 1;
            }
            r();
        }
        SearchableInfo searchableInfo2 = this.f3499l0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f3499l0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f3482R;
            } else if (this.f3499l0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f3483S;
            }
            z4 = (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        this.f3495h0 = z4;
        if (z4) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        u(this.f3488a0);
    }

    public void setSubmitButtonEnabled(boolean z4) {
        this.f3490c0 = z4;
        u(this.f3488a0);
    }

    public void setSuggestionsAdapter(I.c cVar) {
        this.f3489b0 = cVar;
        this.f3504z.setAdapter(cVar);
    }

    public final void t(boolean z4) {
        boolean z5 = this.f3490c0;
        this.f3470E.setVisibility((!z5 || !(z5 || this.f3495h0) || this.f3488a0 || !hasFocus() || (!z4 && this.f3495h0)) ? 8 : 0);
    }

    public final void u(boolean z4) {
        this.f3488a0 = z4;
        int i4 = 8;
        int i5 = z4 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f3504z.getText());
        this.f3469D.setVisibility(i5);
        t(!zIsEmpty);
        this.f3466A.setVisibility(z4 ? 8 : 0);
        ImageView imageView = this.f3478N;
        imageView.setVisibility((imageView.getDrawable() == null || this.f3487W) ? 8 : 0);
        p();
        if (this.f3495h0 && !this.f3488a0 && zIsEmpty) {
            this.f3470E.setVisibility(8);
            i4 = 0;
        }
        this.f3472G.setVisibility(i4);
        s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f3475J = new Rect();
        this.f3476K = new Rect();
        this.L = new int[2];
        this.f3477M = new int[2];
        this.f3501n0 = new RunnableC0265s0(this, 0);
        this.f3502o0 = new RunnableC0265s0(this, 1);
        this.f3503p0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        C0271v0 c0271v0 = new C0271v0(this);
        C0273w0 c0273w0 = new C0273w0(this);
        Z z4 = new Z(1, this);
        C0263r0 c0263r0 = new C0263r0(this);
        int[] iArr = p023f.a.f5240q;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        i iVar = new i(context, typedArrayObtainStyledAttributes);
        H.c(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i4);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f3504z = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f3466A = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f3467B = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f3468C = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f3469D = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f3470E = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f3471F = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f3472G = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f3478N = imageView5;
        viewFindViewById.setBackground(iVar.H(10));
        viewFindViewById2.setBackground(iVar.H(14));
        imageView.setImageDrawable(iVar.H(13));
        imageView2.setImageDrawable(iVar.H(7));
        imageView3.setImageDrawable(iVar.H(4));
        imageView4.setImageDrawable(iVar.H(16));
        imageView5.setImageDrawable(iVar.H(13));
        this.f3479O = iVar.H(12);
        V.i.F(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f3480P = typedArrayObtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.f3481Q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(c0263r0);
        searchAutoComplete.setOnEditorActionListener(c0271v0);
        searchAutoComplete.setOnItemClickListener(c0273w0);
        searchAutoComplete.setOnItemSelectedListener(z4);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0267t0(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f3484T = typedArrayObtainStyledAttributes.getText(6);
        this.f3491d0 = typedArrayObtainStyledAttributes.getText(11);
        int i5 = typedArrayObtainStyledAttributes.getInt(3, -1);
        if (i5 != -1) {
            setImeOptions(i5);
        }
        int i6 = typedArrayObtainStyledAttributes.getInt(2, -1);
        if (i6 != -1) {
            setInputType(i6);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(0, true));
        iVar.V();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f3482R = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f3483S = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f3473H = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0269u0(this));
        }
        u(this.f3487W);
        r();
    }

    public void setOnCloseListener(InterfaceC0275x0 interfaceC0275x0) {
    }

    public void setOnQueryTextListener(InterfaceC0277y0 interfaceC0277y0) {
    }

    public void setOnSuggestionListener(InterfaceC0279z0 interfaceC0279z0) {
    }
}
