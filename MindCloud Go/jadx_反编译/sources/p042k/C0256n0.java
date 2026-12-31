package p042k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.mindcloudgo.go.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p011c0.e;
import p057o.g;
import p057o.h;
import p057o.k;
import p062p.a;

/* JADX INFO: renamed from: k.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0256n0 {
    public static C0256n0 g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f7090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f7091b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f7092c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f7093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f7088f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0254m0 f7089h = new C0254m0(6);

    public static synchronized C0256n0 b() {
        try {
            if (g == null) {
                g = new C0256n0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter e(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C0254m0 c0254m0 = f7089h;
        c0254m0.getClass();
        int i5 = (31 + i4) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c0254m0.a(Integer.valueOf(mode.hashCode() + i5));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i4, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i4) {
        Drawable drawableNewDrawable;
        Object obj;
        if (this.f7092c == null) {
            this.f7092c = new TypedValue();
        }
        TypedValue typedValue = this.f7092c;
        context.getResources().getValue(i4, typedValue, true);
        long j4 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            g gVar = (g) this.f7091b.get(context);
            drawableNewDrawable = null;
            if (gVar != null) {
                int iB = a.b(gVar.f7666l, gVar.n, j4);
                if (iB < 0 || (obj = gVar.f7667m[iB]) == h.f7668a) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawableNewDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        int iB2 = a.b(gVar.f7666l, gVar.n, j4);
                        if (iB2 >= 0) {
                            Object[] objArr = gVar.f7667m;
                            Object obj2 = objArr[iB2];
                            Object obj3 = h.f7668a;
                            if (obj2 != obj3) {
                                objArr[iB2] = obj3;
                                gVar.f7665k = true;
                            }
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableE = null;
        if (this.f7093e != null) {
            if (i4 == R.drawable.abc_cab_background_top_material) {
                layerDrawableE = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i4 == R.drawable.abc_ratingbar_material) {
                layerDrawableE = e.e(this, context, R.dimen.abc_star_big);
            } else if (i4 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableE = e.e(this, context, R.dimen.abc_star_medium);
            } else if (i4 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableE = e.e(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableE == null) {
            return layerDrawableE;
        }
        layerDrawableE.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableE.getConstantState();
                if (constantState2 != null) {
                    g gVar2 = (g) this.f7091b.get(context);
                    if (gVar2 == null) {
                        gVar2 = new g();
                        this.f7091b.put(context, gVar2);
                    }
                    gVar2.a(j4, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableE;
    }

    public final synchronized Drawable c(Context context, int i4) {
        return d(context, i4);
    }

    public final synchronized Drawable d(Context context, int i4) {
        Drawable drawableA;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof p073r1.a) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i4);
            if (drawableA == null) {
                drawableA = context.getDrawable(i4);
            }
            if (drawableA != null) {
                drawableA = g(context, i4, drawableA);
            }
            if (drawableA != null) {
                N.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i4) {
        ColorStateList colorStateList;
        int i5;
        k kVar;
        Object obj;
        WeakHashMap weakHashMap = this.f7090a;
        ColorStateList colorStateListF = null;
        if (weakHashMap == null || (kVar = (k) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int iA = a.a(kVar.f7680m, i4, kVar.f7678k);
            if (iA < 0 || (obj = kVar.f7679l[iA]) == h.f7669b) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            e eVar = this.f7093e;
            if (eVar != null) {
                colorStateListF = eVar.f(context, i4);
            }
            if (colorStateListF != null) {
                if (this.f7090a == null) {
                    this.f7090a = new WeakHashMap();
                }
                k kVar2 = (k) this.f7090a.get(context);
                if (kVar2 == null) {
                    kVar2 = new k();
                    int i6 = 4;
                    while (true) {
                        i5 = 40;
                        if (i6 >= 32) {
                            break;
                        }
                        int i7 = (1 << i6) - 12;
                        if (40 <= i7) {
                            i5 = i7;
                            break;
                        }
                        i6++;
                    }
                    int i8 = i5 / 4;
                    kVar2.f7678k = new int[i8];
                    kVar2.f7679l = new Object[i8];
                    this.f7090a.put(context, kVar2);
                }
                kVar2.a(i4, colorStateListF);
            }
            colorStateList = colorStateListF;
        }
        return colorStateList;
    }

    public final Drawable g(Context context, int i4, Drawable drawable) {
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterE;
        ColorStateList colorStateListF = f(context, i4);
        if (colorStateListF != null) {
            int[] iArr = N.f6953a;
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListF);
            PorterDuff.Mode mode = null;
            if (this.f7093e != null && i4 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        e eVar = this.f7093e;
        int i5 = R.attr.colorControlNormal;
        if (eVar != null) {
            if (i4 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = G0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C0255n.f7085b;
                e.h(drawableFindDrawableByLayerId, iC, mode2);
                e.h(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), G0.c(context, R.attr.colorControlNormal), mode2);
                e.h(layerDrawable.findDrawableByLayerId(android.R.id.progress), G0.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i4 == R.drawable.abc_ratingbar_material || i4 == R.drawable.abc_ratingbar_indicator_material || i4 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = G0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C0255n.f7085b;
                e.h(drawableFindDrawableByLayerId2, iB, mode3);
                e.h(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), G0.c(context, R.attr.colorControlActivated), mode3);
                e.h(layerDrawable2.findDrawableByLayerId(android.R.id.progress), G0.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        e eVar2 = this.f7093e;
        if (eVar2 != null) {
            PorterDuff.Mode mode4 = C0255n.f7085b;
            boolean z4 = true;
            if (e.b((int[]) eVar2.f4417a, i4)) {
                iRound = -1;
            } else {
                if (e.b((int[]) eVar2.f4419c, i4)) {
                    i5 = R.attr.colorControlActivated;
                } else {
                    boolean zB = e.b((int[]) eVar2.d, i4);
                    i5 = android.R.attr.colorBackground;
                    if (zB) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i4 == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i5 = android.R.attr.colorForeground;
                    } else if (i4 != R.drawable.abc_dialog_material_background) {
                        i5 = 0;
                        z4 = false;
                    }
                }
                iRound = -1;
            }
            if (z4) {
                int[] iArr2 = N.f6953a;
                Drawable drawableMutate2 = drawable.mutate();
                int iC2 = G0.c(context, i5);
                synchronized (C0255n.class) {
                    porterDuffColorFilterE = e(iC2, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilterE);
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
            }
        }
        return drawable;
    }
}
