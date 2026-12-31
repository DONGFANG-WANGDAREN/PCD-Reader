package p011c0;

import C1.i;
import U.C0091p;
import U.N;
import U.Q;
import U.T;
import X.G;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.mindcloudgo.go.R;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p006b0.E;
import p042k.C0255n;
import p042k.C0256n0;
import p042k.G0;
import p043k0.n;
import p072r0.B;
import p074r2.a;
import p091v2.I;
import p091v2.a0;
import p091v2.f0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4419c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4421f;

    public e(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f4417a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f4419c = str;
        this.d = str2;
        this.f4420e = a.f8303b;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f4418b = Collections.unmodifiableSet(hashSet);
    }

    public static boolean b(int[] iArr, int i4) {
        for (int i5 : iArr) {
            if (i5 == i4) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList c(Context context, int i4) {
        int iC = G0.c(context, R.attr.colorControlHighlight);
        int iB = G0.b(context, R.attr.colorButtonNormal);
        int[] iArr = G0.f6924b;
        int[] iArr2 = G0.d;
        int iB2 = p093w.a.b(iC, i4);
        return new ColorStateList(new int[][]{iArr, iArr2, G0.f6925c, G0.f6927f}, new int[]{iB, iB2, p093w.a.b(iC, i4), i4});
    }

    public static B d(N n, I i4, B b5, Q q4) {
        E e5 = (E) n;
        T tS = e5.s();
        int iP = e5.p();
        Object objL = tS.p() ? null : tS.l(iP);
        int iB = (e5.y() || tS.p()) ? -1 : tS.f(iP, q4, false).b(G.M(e5.q()) - q4.f2099e);
        for (int i5 = 0; i5 < i4.size(); i5++) {
            B b6 = (B) i4.get(i5);
            if (g(b6, objL, e5.y(), e5.m(), e5.n(), iB)) {
                return b6;
            }
        }
        if (i4.isEmpty() && b5 != null && g(b5, objL, e5.y(), e5.m(), e5.n(), iB)) {
            return b5;
        }
        return null;
    }

    public static LayerDrawable e(C0256n0 c0256n0, Context context, int i4) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i4);
        Drawable drawableC = c0256n0.c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableC2 = c0256n0.c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean g(B b5, Object obj, boolean z4, int i4, int i5, int i6) {
        Object obj2 = b5.f8058a;
        int i7 = b5.f8059b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z4 && i7 == i4 && b5.f8060c == i5) {
            return true;
        }
        return !z4 && i7 == -1 && b5.f8061e == i6;
    }

    public static void h(Drawable drawable, int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterE;
        int[] iArr = p042k.N.f6953a;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = C0255n.f7085b;
        }
        PorterDuff.Mode mode2 = C0255n.f7085b;
        synchronized (C0255n.class) {
            porterDuffColorFilterE = C0256n0.e(i4, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterE);
    }

    public void a(k kVar, B b5, T t4) {
        if (b5 == null) {
            return;
        }
        if (t4.b(b5.f8058a) != -1) {
            kVar.g(b5, t4);
            return;
        }
        T t5 = (T) ((f0) this.f4419c).get(b5);
        if (t5 != null) {
            kVar.g(b5, t5);
        }
    }

    public ColorStateList f(Context context, int i4) {
        if (i4 == R.drawable.abc_edit_text_material) {
            return d4.a.r(context, R.color.abc_tint_edittext);
        }
        if (i4 == R.drawable.abc_switch_track_mtrl_alpha) {
            return d4.a.r(context, R.color.abc_tint_switch_track);
        }
        if (i4 != R.drawable.abc_switch_thumb_material) {
            if (i4 == R.drawable.abc_btn_default_mtrl_shape) {
                return c(context, G0.c(context, R.attr.colorButtonNormal));
            }
            if (i4 == R.drawable.abc_btn_borderless_material) {
                return c(context, 0);
            }
            if (i4 == R.drawable.abc_btn_colored_material) {
                return c(context, G0.c(context, R.attr.colorAccent));
            }
            if (i4 == R.drawable.abc_spinner_mtrl_am_alpha || i4 == R.drawable.abc_spinner_textfield_background_material) {
                return d4.a.r(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.f4418b, i4)) {
                return G0.d(context, R.attr.colorControlNormal);
            }
            if (b((int[]) this.f4420e, i4)) {
                return d4.a.r(context, R.color.abc_tint_default);
            }
            if (b((int[]) this.f4421f, i4)) {
                return d4.a.r(context, R.color.abc_tint_btn_checkable);
            }
            if (i4 == R.drawable.abc_seekbar_thumb_material) {
                return d4.a.r(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = G0.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = G0.f6924b;
            iArr2[0] = G0.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = G0.f6926e;
            iArr2[1] = G0.c(context, R.attr.colorControlActivated);
            iArr[2] = G0.f6927f;
            iArr2[2] = G0.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = G0.f6924b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = G0.f6926e;
            iArr2[1] = G0.c(context, R.attr.colorControlActivated);
            iArr[2] = G0.f6927f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void i(T t4) {
        k kVar = new k(4);
        if (((I) this.f4418b).isEmpty()) {
            a(kVar, (B) this.f4420e, t4);
            if (!Objects.equals((B) this.f4421f, (B) this.f4420e)) {
                a(kVar, (B) this.f4421f, t4);
            }
            if (!Objects.equals((B) this.d, (B) this.f4420e) && !Objects.equals((B) this.d, (B) this.f4421f)) {
                a(kVar, (B) this.d, t4);
            }
        } else {
            for (int i4 = 0; i4 < ((I) this.f4418b).size(); i4++) {
                a(kVar, (B) ((I) this.f4418b).get(i4), t4);
            }
            if (!((I) this.f4418b).contains((B) this.d)) {
                a(kVar, (B) this.d, t4);
            }
        }
        this.f4419c = kVar.b(true);
    }

    public e() {
        this.f4417a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.f4418b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f4419c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f4420e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f4421f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public e(n nVar, MediaFormat mediaFormat, C0091p c0091p, Surface surface, MediaCrypto mediaCrypto, i iVar) {
        this.f4417a = nVar;
        this.f4418b = mediaFormat;
        this.f4419c = c0091p;
        this.d = surface;
        this.f4420e = mediaCrypto;
        this.f4421f = iVar;
    }

    public e(Q q4) {
        this.f4417a = q4;
        p091v2.G g = I.f8912l;
        this.f4418b = a0.f8942o;
        this.f4419c = f0.f8960q;
    }
}
