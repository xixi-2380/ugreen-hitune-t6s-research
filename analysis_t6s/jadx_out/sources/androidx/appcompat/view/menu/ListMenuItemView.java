package androidx.appcompat.view.menu;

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
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.ugreen.unisdk.h6magic.jl.operate.c;
import p092h.a;
import p167n.j;
import p167n.l;
import p167n.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements w, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f7524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f7525b;
    public RadioButton c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f7526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f7527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f7528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f7529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f7530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f7531i;
    public final Drawable j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f7532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7533m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f7534n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f7535o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f7536p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7537q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c cVarT = c.t(getContext(), attributeSet, a.f30705r, R.attr.listMenuViewStyle);
        this.j = cVarT.p(5);
        TypedArray typedArray = (TypedArray) cVarT.c;
        this.k = typedArray.getResourceId(1, -1);
        this.f7533m = typedArray.getBoolean(7, false);
        this.f7532l = context;
        this.f7534n = cVarT.p(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f7535o = typedArrayObtainStyledAttributes.hasValue(0);
        cVarT.v();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f7536p == null) {
            this.f7536p = LayoutInflater.from(getContext());
        }
        return this.f7536p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f7529g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f7530h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f7530h.getLayoutParams();
        rect.top = this.f7530h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    @Override // p167n.w
    public final void c(l lVar) {
        boolean z10;
        int i3;
        String string;
        boolean z11;
        this.f7524a = lVar;
        boolean zIsVisible = lVar.isVisible();
        j jVar = lVar.f36062n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(lVar.f36055e);
        setCheckable(lVar.isCheckable());
        if (jVar.o()) {
            if ((jVar.n() ? lVar.j : lVar.f36058h) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        jVar.n();
        if (z10) {
            l lVar2 = this.f7524a;
            j jVar2 = lVar2.f36062n;
            if (jVar2.o()) {
                if ((jVar2.n() ? lVar2.j : lVar2.f36058h) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            i3 = z11 ? 0 : 8;
        }
        if (i3 == 0) {
            TextView textView = this.f7528f;
            l lVar3 = this.f7524a;
            j jVar3 = lVar3.f36062n;
            Context context = jVar3.f36028a;
            char c = jVar3.n() ? lVar3.j : lVar3.f36058h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb2 = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i10 = jVar3.n() ? lVar3.k : lVar3.f36059i;
                l.c(i10, DataUtil.SIZE_64K, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                l.c(i10, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                l.c(i10, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                l.c(i10, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                l.c(i10, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                l.c(i10, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                if (c == '\b') {
                    sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb2.append(c);
                } else {
                    sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb2.toString();
            }
            textView.setText(string);
        }
        if (this.f7528f.getVisibility() != i3) {
            this.f7528f.setVisibility(i3);
        }
        setIcon(lVar.getIcon());
        setEnabled(lVar.isEnabled());
        setSubMenuArrowVisible(lVar.hasSubMenu());
        setContentDescription(lVar.f36065q);
    }

    @Override // p167n.w
    public l getItemData() {
        return this.f7524a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f7526d = textView;
        int i3 = this.k;
        if (i3 != -1) {
            textView.setTextAppearance(this.f7532l, i3);
        }
        this.f7528f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f7529g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f7534n);
        }
        this.f7530h = (ImageView) findViewById(R.id.group_divider);
        this.f7531i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        if (this.f7525b != null && this.f7533m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f7525b.getLayoutParams();
            int i11 = layoutParams.height;
            if (i11 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i11;
            }
        }
        super.onMeasure(i3, i10);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.c == null && this.f7527e == null) {
            return;
        }
        if ((this.f7524a.x & 4) != 0) {
            if (this.c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.c = radioButton;
                LinearLayout linearLayout = this.f7531i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.c;
            view = this.f7527e;
        } else {
            if (this.f7527e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f7527e = checkBox;
                LinearLayout linearLayout2 = this.f7531i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f7527e;
            view = this.c;
        }
        if (z10) {
            compoundButton.setChecked(this.f7524a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f7527e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if ((this.f7524a.x & 4) != 0) {
            if (this.c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.c = radioButton;
                LinearLayout linearLayout = this.f7531i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.c;
        } else {
            if (this.f7527e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f7527e = checkBox;
                LinearLayout linearLayout2 = this.f7531i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f7527e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f7537q = z10;
        this.f7533m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f7530h;
        if (imageView != null) {
            imageView.setVisibility((this.f7535o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        j jVar = this.f7524a.f36062n;
        boolean z10 = this.f7537q;
        if (z10 || this.f7533m) {
            ImageView imageView = this.f7525b;
            if (imageView == null && drawable == null && !this.f7533m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f7525b = imageView2;
                LinearLayout linearLayout = this.f7531i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f7533m) {
                this.f7525b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f7525b;
            if (!z10) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f7525b.getVisibility() != 0) {
                this.f7525b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f7526d.getVisibility() != 8) {
                this.f7526d.setVisibility(8);
            }
        } else {
            this.f7526d.setText(charSequence);
            if (this.f7526d.getVisibility() != 0) {
                this.f7526d.setVisibility(0);
            }
        }
    }
}
