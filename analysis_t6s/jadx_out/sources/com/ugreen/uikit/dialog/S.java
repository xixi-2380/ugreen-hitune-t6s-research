package com.ugreen.uikit.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.C0963v;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UButton;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/uikit/dialog/S;", "Lcom/ugreen/uikit/dialog/BaseDialogFragment;", "Lda/b;", "", "<init>", "()V", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class S extends BaseDialogFragment<p049da.b, Object> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f29686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C f29687m;

    public static void x(TextView textView, CharSequence charSequence) {
        kotlin.jvm.internal.h.g(textView, "textView");
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Object[] spans = spanned.getSpans(0, spanned.length(), ClickableSpan.class);
            kotlin.jvm.internal.h.f(spans, "getSpans(...)");
            if (spans.length == 0) {
                return;
            }
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(0);
        }
    }

    public static void y(S s10, int i3, CharSequence charSequence, int i10, boolean z10, CharSequence charSequence2, int i11, CharSequence charSequence3, int i12, boolean z11, Boolean bool, Integer num, int i13, int i14) {
        int i15 = (i14 & 1) != 0 ? 0 : i3;
        int i16 = (i14 & 4) != 0 ? 0 : i10;
        int i17 = (i14 & 32) != 0 ? 0 : i11;
        CharSequence charSequence4 = (i14 & 64) != 0 ? null : charSequence3;
        int i18 = (i14 & 128) != 0 ? 0 : i12;
        Boolean bool2 = (i14 & 1024) != 0 ? null : bool;
        Integer num2 = (i14 & 2048) == 0 ? num : null;
        int i19 = (i14 & 8192) == 0 ? i13 : 0;
        s10.f29686l = num2;
        Bundle bundleD = com.bumptech.glide.c.d(new Pair("arg_content_layout", Integer.valueOf(i15)), new Pair("arg_title", charSequence), new Pair("arg_title_res", Integer.valueOf(i16)), new Pair("arg_show_close", Boolean.valueOf(z10)), new Pair("arg_positive_text", charSequence2), new Pair("arg_positive_text_res", Integer.valueOf(i17)), new Pair("arg_negative_text", charSequence4), new Pair("arg_negative_text_res", Integer.valueOf(i18)), new Pair("arg_positive_btn_color", Integer.valueOf(i19)), new Pair("arg_positive_btn_solid", 0), new Pair("arg_negative_btn_color", 1), new Pair("arg_negative_btn_solid", 0), new Pair("arg_cancelable", Boolean.valueOf(z11)), new Pair("arg_gravity", 80), new Pair("arg_dim_amount", Float.valueOf(-1.0f)));
        if (bool2 != null) {
            bundleD.putBoolean("arg_button_vertical", bool2.booleanValue());
        }
        s10.setArguments(bundleD);
    }

    public final void A(CharSequence charSequence, boolean z10) {
        FrameLayout frameLayout = ((p049da.b) n()).f30121e;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = -2;
        frameLayout.setLayoutParams(layoutParams);
        ((p049da.b) n()).f30121e.setMinimumHeight(D());
        if ((charSequence == null || charSequence.length() == 0) && !z10) {
            ((p049da.b) n()).j.setVisibility(4);
            ((p049da.b) n()).f30122f.setVisibility(4);
        } else {
            ((p049da.b) n()).j.setText(charSequence == null ? "" : charSequence);
            ((p049da.b) n()).j.setVisibility((charSequence == null || charSequence.length() == 0) ? 8 : 0);
            ((p049da.b) n()).f30122f.setVisibility(z10 ? 0 : 8);
            ((p049da.b) n()).f30122f.setOnClickListener(new Q(this, 0));
        }
    }

    public int B(Bundle bundle) {
        return bundle.getInt("arg_content_layout", 0);
    }

    public int C() {
        return -1;
    }

    public int D() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        return p195p6.a.m(R.dimen.dp_48, contextRequireContext);
    }

    public void E(View view, Bundle bundle) {
        C c = this.f29687m;
        if (c != null) {
            c.invoke(view);
        }
    }

    public final CharSequence F(String str, String str2, Bundle bundle) {
        CharSequence charSequence = bundle.getCharSequence(str);
        if (charSequence != null && charSequence.length() != 0) {
            return charSequence;
        }
        int i3 = bundle.getInt(str2, 0);
        if (i3 != 0) {
            return getText(i3);
        }
        return null;
    }

    public final void G(AbstractC0924k0 abstractC0924k0, String str, androidx.p011lifecycle.C c, C1713l c1713l) {
        C0963v c0963vH = c != null ? androidx.p011lifecycle.A.h(c) : androidx.p011lifecycle.A.h(this);
        kotlin.reflect.full.a.U(c0963vH, new UCustomDialog$showInternal$1(this.f29686l != null ? BaseDialogFragment.w(this, abstractC0924k0, str, c0963vH) : new C1708g(v(abstractC0924k0, str), 0), c1713l, null));
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    public final p015b1.a k(View view) {
        int i3 = R.id.btn_negative;
        UButton uButton = (UButton) p095h3.d.t(R.id.btn_negative, view);
        if (uButton != null) {
            i3 = R.id.btn_positive;
            UButton uButton2 = (UButton) p095h3.d.t(R.id.btn_positive, view);
            if (uButton2 != null) {
                i3 = R.id.fl_custom_content;
                FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.fl_custom_content, view);
                if (frameLayout != null) {
                    i3 = R.id.fl_title;
                    FrameLayout frameLayout2 = (FrameLayout) p095h3.d.t(R.id.fl_title, view);
                    if (frameLayout2 != null) {
                        i3 = R.id.iv_close;
                        ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_close, view);
                        if (imageView != null) {
                            i3 = R.id.ll_buttons;
                            LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.ll_buttons, view);
                            if (linearLayout != null) {
                                i3 = R.id.ll_dialog_container;
                                LinearLayout linearLayout2 = (LinearLayout) p095h3.d.t(R.id.ll_dialog_container, view);
                                if (linearLayout2 != null) {
                                    i3 = R.id.space_button;
                                    Space space = (Space) p095h3.d.t(R.id.space_button, view);
                                    if (space != null) {
                                        i3 = R.id.tv_title;
                                        TextView textView = (TextView) p095h3.d.t(R.id.tv_title, view);
                                        if (textView != null) {
                                            return new p049da.b((FrameLayout) view, uButton, uButton2, frameLayout, frameLayout2, imageView, linearLayout, linearLayout2, space, textView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: o */
    public final boolean getF29659e() {
        return getF29658d();
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        j0 j0Var;
        super.onStart();
        Bundle arguments = getArguments();
        if ((arguments != null ? arguments.getFloat("arg_dim_amount", -1.0f) : -1.0f) >= CropImageView.DEFAULT_ASPECT_RATIO) {
            Bundle arguments2 = getArguments();
            float fO = p000a.a.o(arguments2 != null ? arguments2.getFloat("arg_dim_amount", -1.0f) : -1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            if (!this.f29662h) {
                Window window = dialog.getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.dimAmount = fO;
                    window.setAttributes(attributes);
                    return;
                }
                return;
            }
            h0 h0Var = dialog instanceof h0 ? (h0) dialog : null;
            if (h0Var != null) {
                float fO2 = p000a.a.o(fO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                h0Var.f29751f = fO2;
                if (h0Var.f29753h || (j0Var = h0Var.f29750e) == null) {
                    return;
                }
                j0Var.setScrimAmount(fO2);
            }
        }
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: p */
    public final boolean getF29658d() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("arg_cancelable", true);
        }
        return true;
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: q */
    public final int getC() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("arg_gravity", 80);
        }
        return 80;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    public final void r(View view, Bundle bundle) {
        boolean z10;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        int iB = B(arguments);
        CharSequence charSequenceF = F("arg_title", "arg_title_res", arguments);
        boolean z11 = arguments.getBoolean("arg_show_close", false);
        CharSequence charSequenceF2 = F("arg_positive_text", "arg_positive_text_res", arguments);
        CharSequence charSequenceF3 = F("arg_negative_text", "arg_negative_text_res", arguments);
        if (charSequenceF2 == null || charSequenceF2.length() == 0 || charSequenceF3 == null || charSequenceF3.length() == 0) {
            z10 = false;
        } else if (arguments.containsKey("arg_button_vertical")) {
            z10 = arguments.getBoolean("arg_button_vertical");
        } else if (ve.a.I(charSequenceF2) || ve.a.I(charSequenceF3)) {
            z10 = false;
        } else {
            z10 = true;
        }
        A(charSequenceF, z11);
        if (iB != 0) {
            View viewInflate = LayoutInflater.from(requireContext()).inflate(iB, (ViewGroup) ((p049da.b) n()).f30120d, false);
            ((p049da.b) n()).f30120d.addView(viewInflate);
            kotlin.jvm.internal.h.d(viewInflate);
            E(viewInflate, bundle);
        }
        z(charSequenceF2, charSequenceF3, z10);
        ((p049da.b) n()).f30124h.getViewTreeObserver().addOnPreDrawListener(new p026c0.f(this, 1));
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    public final int s() {
        return R.layout.uikit_dialog_custom;
    }

    public void z(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        boolean z11 = charSequence == null || charSequence.length() == 0;
        boolean z12 = charSequence2 == null || charSequence2.length() == 0;
        boolean z13 = (!z10 || z11 || z12) ? false : true;
        ((p049da.b) n()).c.setVisibility(!z11 ? 0 : 8);
        ((p049da.b) n()).f30119b.setVisibility(!z12 ? 0 : 8);
        ((p049da.b) n()).f30125i.setVisibility((z11 || z12 || z13) ? 8 : 0);
        ((p049da.b) n()).f30123g.setVisibility((z11 && z12) ? 8 : 0);
        Bundle arguments = getArguments();
        ((p049da.b) n()).c.a(arguments != null ? arguments.getInt("arg_positive_btn_color", 0) : 0, arguments != null ? arguments.getInt("arg_positive_btn_solid", 0) : 0, 0);
        ((p049da.b) n()).f30119b.a(arguments != null ? arguments.getInt("arg_negative_btn_color", 1) : 1, arguments != null ? arguments.getInt("arg_negative_btn_solid", 0) : 0, 0);
        if (z13) {
            ((p049da.b) n()).f30123g.setOrientation(1);
            ((p049da.b) n()).f30123g.removeView(((p049da.b) n()).c);
            ((p049da.b) n()).f30123g.addView(((p049da.b) n()).c, 0);
            UButton uButton = ((p049da.b) n()).c;
            ViewGroup.LayoutParams layoutParams = uButton.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            layoutParams2.weight = CropImageView.DEFAULT_ASPECT_RATIO;
            layoutParams2.topMargin = 0;
            uButton.setLayoutParams(layoutParams2);
            UButton uButton2 = ((p049da.b) n()).f30119b;
            ViewGroup.LayoutParams layoutParams3 = uButton2.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.width = -1;
            layoutParams4.weight = CropImageView.DEFAULT_ASPECT_RATIO;
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
            layoutParams4.topMargin = p195p6.a.m(R.dimen.dp_12, contextRequireContext);
            uButton2.setLayoutParams(layoutParams4);
        }
        if (!z11) {
            ((p049da.b) n()).c.setText(charSequence);
            ((p049da.b) n()).c.setOnClickListener(new Q(this, 1));
        }
        if (z12) {
            return;
        }
        ((p049da.b) n()).f30119b.setText(charSequence2);
        ((p049da.b) n()).f30119b.setOnClickListener(new Q(this, 2));
    }
}
