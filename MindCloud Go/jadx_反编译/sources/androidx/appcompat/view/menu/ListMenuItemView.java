package androidx.appcompat.view.menu;

import C1.i;
import E.H;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.mindcloudgo.go.R;
import java.lang.reflect.Field;
import p023f.a;
import p038j.j;
import p038j.q;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements q, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f3393A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f3394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f3395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public RadioButton f3396m;
    public TextView n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CheckBox f3397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f3398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f3399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ImageView f3400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinearLayout f3401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Drawable f3402t;
    public final int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Context f3403v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3404w;
    public final Drawable x;
    public final boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public LayoutInflater f3405z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i iVarR = i.R(getContext(), attributeSet, a.n, R.attr.listMenuViewStyle);
        this.f3402t = iVarR.H(5);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        this.u = typedArray.getResourceId(1, -1);
        this.f3404w = typedArray.getBoolean(7, false);
        this.f3403v = context;
        this.x = iVarR.H(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.y = typedArrayObtainStyledAttributes.hasValue(0);
        iVarR.V();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f3405z == null) {
            this.f3405z = LayoutInflater.from(getContext());
        }
        return this.f3405z;
    }

    private void setSubMenuArrowVisible(boolean z4) {
        ImageView imageView = this.f3399q;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // p038j.q
    public final void a(j jVar) {
        boolean z4;
        int i4;
        String string;
        boolean z5;
        this.f3394k = jVar;
        setVisibility(jVar.isVisible() ? 0 : 8);
        setTitle(jVar.f6817e);
        setCheckable(jVar.isCheckable());
        if (jVar.n.n()) {
            if ((jVar.n.m() ? jVar.f6821j : jVar.f6819h) != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        jVar.n.m();
        if (z4) {
            j jVar2 = this.f3394k;
            if (jVar2.n.n()) {
                if ((jVar2.n.m() ? jVar2.f6821j : jVar2.f6819h) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            i4 = z5 ? 0 : 8;
        }
        if (i4 == 0) {
            TextView textView = this.f3398p;
            j jVar3 = this.f3394k;
            p038j.i iVar = jVar3.n;
            Context context = iVar.f6795a;
            char c5 = iVar.m() ? jVar3.f6821j : jVar3.f6819h;
            if (c5 == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i5 = iVar.m() ? jVar3.f6822k : jVar3.f6820i;
                j.a(sb, i5, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                j.a(sb, i5, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                j.a(sb, i5, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                j.a(sb, i5, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                j.a(sb, i5, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                j.a(sb, i5, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c5 == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c5 == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c5 != ' ') {
                    sb.append(c5);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f3398p.getVisibility() != i4) {
            this.f3398p.setVisibility(i4);
        }
        setIcon(jVar.getIcon());
        setEnabled(jVar.isEnabled());
        setSubMenuArrowVisible(jVar.hasSubMenu());
        setContentDescription(jVar.f6827q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f3400r;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f3400r.getLayoutParams();
        rect.top = this.f3400r.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // p038j.q
    public j getItemData() {
        return this.f3394k;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Field field = H.f249a;
        setBackground(this.f3402t);
        TextView textView = (TextView) findViewById(R.id.title);
        this.n = textView;
        int i4 = this.u;
        if (i4 != -1) {
            textView.setTextAppearance(this.f3403v, i4);
        }
        this.f3398p = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f3399q = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.x);
        }
        this.f3400r = (ImageView) findViewById(R.id.group_divider);
        this.f3401s = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        if (this.f3395l != null && this.f3404w) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f3395l.getLayoutParams();
            int i6 = layoutParams.height;
            if (i6 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i6;
            }
        }
        super.onMeasure(i4, i5);
    }

    public void setCheckable(boolean z4) {
        CompoundButton compoundButton;
        View view;
        if (!z4 && this.f3396m == null && this.f3397o == null) {
            return;
        }
        if ((this.f3394k.x & 4) != 0) {
            if (this.f3396m == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f3396m = radioButton;
                LinearLayout linearLayout = this.f3401s;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f3396m;
            view = this.f3397o;
        } else {
            if (this.f3397o == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f3397o = checkBox;
                LinearLayout linearLayout2 = this.f3401s;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f3397o;
            view = this.f3396m;
        }
        if (z4) {
            compoundButton.setChecked(this.f3394k.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f3397o;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f3396m;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z4) {
        CompoundButton compoundButton;
        if ((this.f3394k.x & 4) != 0) {
            if (this.f3396m == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f3396m = radioButton;
                LinearLayout linearLayout = this.f3401s;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f3396m;
        } else {
            if (this.f3397o == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f3397o = checkBox;
                LinearLayout linearLayout2 = this.f3401s;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f3397o;
        }
        compoundButton.setChecked(z4);
    }

    public void setForceShowIcon(boolean z4) {
        this.f3393A = z4;
        this.f3404w = z4;
    }

    public void setGroupDividerEnabled(boolean z4) {
        ImageView imageView = this.f3400r;
        if (imageView != null) {
            imageView.setVisibility((this.y || !z4) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        p038j.i iVar = this.f3394k.n;
        boolean z4 = this.f3393A;
        if (z4 || this.f3404w) {
            ImageView imageView = this.f3395l;
            if (imageView == null && drawable == null && !this.f3404w) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f3395l = imageView2;
                LinearLayout linearLayout = this.f3401s;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f3404w) {
                this.f3395l.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f3395l;
            if (!z4) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f3395l.getVisibility() != 0) {
                this.f3395l.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.n.getVisibility() != 8) {
                this.n.setVisibility(8);
            }
        } else {
            this.n.setText(charSequence);
            if (this.n.getVisibility() != 0) {
                this.n.setVisibility(0);
            }
        }
    }
}
