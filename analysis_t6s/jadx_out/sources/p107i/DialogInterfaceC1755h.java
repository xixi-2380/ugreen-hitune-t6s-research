package p107i;

import A4.m;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.C0362y0;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.X;
import androidx.core.widget.NestedScrollView;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: i.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC1755h extends A implements DialogInterface {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f30959g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1753f f30960f;

    public DialogInterfaceC1755h(ContextThemeWrapper contextThemeWrapper, int i3) {
        super(contextThemeWrapper, f(i3, contextThemeWrapper));
        this.f30960f = new C1753f(getContext(), this, getWindow());
    }

    public static int f(int i3, Context context) {
        if (((i3 >>> 24) & 255) >= 1) {
            return i3;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p107i.A, androidx.activity.p, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i3;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        C1753f c1753f = this.f30960f;
        c1753f.f30937b.setContentView(c1753f.f30956z);
        Context context = c1753f.f30936a;
        Window window = c1753f.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = c1753f.f30941g;
        if (view == null) {
            view = null;
        }
        boolean z10 = view != null;
        if (!z10 || !C1753f.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c1753f.f30942h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c1753f.f30940f != null) {
                ((LinearLayout.LayoutParams) ((C0362y0) viewGroup.getLayoutParams())).weight = CropImageView.DEFAULT_ASPECT_RATIO;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupB = C1753f.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = C1753f.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = C1753f.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c1753f.f30950r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c1753f.f30950r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(android.R.id.message);
        c1753f.f30954v = textView;
        if (textView != null) {
            CharSequence charSequence = c1753f.f30939e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                c1753f.f30950r.removeView(c1753f.f30954v);
                if (c1753f.f30940f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c1753f.f30950r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(c1753f.f30950r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(c1753f.f30940f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(android.R.id.button1);
        c1753f.f30943i = button;
        m mVar = c1753f.f30935F;
        button.setOnClickListener(mVar);
        if (TextUtils.isEmpty(c1753f.j)) {
            c1753f.f30943i.setVisibility(8);
            i3 = 0;
        } else {
            c1753f.f30943i.setText(c1753f.j);
            c1753f.f30943i.setVisibility(0);
            i3 = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(android.R.id.button2);
        c1753f.f30944l = button2;
        button2.setOnClickListener(mVar);
        if (TextUtils.isEmpty(c1753f.f30945m)) {
            c1753f.f30944l.setVisibility(8);
        } else {
            c1753f.f30944l.setText(c1753f.f30945m);
            c1753f.f30944l.setVisibility(0);
            i3 |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(android.R.id.button3);
        c1753f.f30947o = button3;
        button3.setOnClickListener(mVar);
        if (TextUtils.isEmpty(c1753f.f30948p)) {
            c1753f.f30947o.setVisibility(8);
        } else {
            c1753f.f30947o.setText(c1753f.f30948p);
            c1753f.f30947o.setVisibility(0);
            i3 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i3 == 1) {
                Button button4 = c1753f.f30943i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i3 == 2) {
                Button button5 = c1753f.f30944l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i3 == 4) {
                Button button6 = c1753f.f30947o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i3 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (c1753f.w != null) {
            viewGroupB.addView(c1753f.w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c1753f.f30952t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c1753f.f30938d) || !c1753f.f30933D) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c1753f.f30952t.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c1753f.f30953u = textView2;
                textView2.setText(c1753f.f30938d);
                Drawable drawable = c1753f.f30951s;
                if (drawable != null) {
                    c1753f.f30952t.setImageDrawable(drawable);
                } else {
                    c1753f.f30953u.setPadding(c1753f.f30952t.getPaddingLeft(), c1753f.f30952t.getPaddingTop(), c1753f.f30952t.getPaddingRight(), c1753f.f30952t.getPaddingBottom());
                    c1753f.f30952t.setVisibility(8);
                }
            }
        }
        boolean z11 = viewGroup.getVisibility() != 8;
        int i10 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z12 = viewGroupB3.getVisibility() != 8;
        if (!z12 && (viewFindViewById = viewGroupB2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i10 != 0) {
            NestedScrollView nestedScrollView2 = c1753f.f30950r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (c1753f.f30939e == null && c1753f.f30940f == null) ? null : viewGroupB.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c1753f.f30940f;
        if (alertController$RecycleListView != null && (!z12 || i10 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i10 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f7512a, alertController$RecycleListView.getPaddingRight(), z12 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f7513b);
        }
        if (!z11) {
            View view2 = c1753f.f30940f;
            if (view2 == null) {
                view2 = c1753f.f30950r;
            }
            if (view2 != null) {
                int i11 = z12 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                X.b(view2, i10 | i11, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c1753f.f30940f;
        if (alertController$RecycleListView2 == null || (listAdapter = c1753f.x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i12 = c1753f.f30955y;
        if (i12 > -1) {
            alertController$RecycleListView2.setItemChecked(i12, true);
            alertController$RecycleListView2.setSelection(i12);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f30960f.f30950r;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyDown(i3, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f30960f.f30950r;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyUp(i3, keyEvent);
        }
        return true;
    }

    @Override // p107i.A, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C1753f c1753f = this.f30960f;
        c1753f.f30938d = charSequence;
        TextView textView = c1753f.f30953u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
