package p085g5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.textfield.TextInputLayout;
import com.jieli.jl_rcsp.constant.Command;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p000a.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f30548A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f30549B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30551b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f30552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f30553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f30554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f30555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f30556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f30557i;
    public int j;
    public FrameLayout k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f30558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f30559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f30560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f30561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f30562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f30563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppCompatTextView f30564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f30565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f30566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f30567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f30568v;
    public CharSequence w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AppCompatTextView f30569y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f30570z;

    public r(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f30555g = context;
        this.f30556h = textInputLayout;
        this.f30559m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f30550a = a.o0(context, R.attr.motionDurationShort4, Command.CMD_GET_DEVICE_CONFIG_INFO);
        this.f30551b = a.o0(context, R.attr.motionDurationMedium4, 167);
        this.c = a.o0(context, R.attr.motionDurationShort4, 167);
        this.f30552d = a.p0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, G4.a.f2125d);
        LinearInterpolator linearInterpolator = G4.a.f2123a;
        this.f30553e = a.p0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f30554f = a.p0(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(AppCompatTextView appCompatTextView, int i3) {
        if (this.f30557i == null && this.k == null) {
            Context context = this.f30555g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f30557i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f30557i;
            TextInputLayout textInputLayout = this.f30556h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.k = new FrameLayout(context);
            this.f30557i.addView(this.k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i3 == 0 || i3 == 1) {
            this.k.setVisibility(0);
            this.k.addView(appCompatTextView);
        } else {
            this.f30557i.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f30557i.setVisibility(0);
        this.j++;
    }

    public final void b() {
        if (this.f30557i != null) {
            TextInputLayout textInputLayout = this.f30556h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f30555g;
                boolean zN = com.ugreen.unisdk.h6magic.custom.ota.a.N(context);
                LinearLayout linearLayout = this.f30557i;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                int paddingStart = editText.getPaddingStart();
                if (zN) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zN) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zN) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f30558l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z10, AppCompatTextView appCompatTextView, int i3, int i10, int i11) {
        if (appCompatTextView == null || !z10) {
            return;
        }
        if (i3 == i11 || i3 == i10) {
            boolean z11 = i11 == i3;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
            int i12 = this.c;
            objectAnimatorOfFloat.setDuration(z11 ? this.f30551b : i12);
            objectAnimatorOfFloat.setInterpolator(z11 ? this.f30553e : this.f30554f);
            if (i3 == i11 && i10 != 0) {
                objectAnimatorOfFloat.setStartDelay(i12);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i11 != i3 || i10 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.f30559m, CropImageView.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat2.setDuration(this.f30550a);
            objectAnimatorOfFloat2.setInterpolator(this.f30552d);
            objectAnimatorOfFloat2.setStartDelay(i12);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i3) {
        if (i3 == 1) {
            return this.f30564r;
        }
        if (i3 != 2) {
            return null;
        }
        return this.f30569y;
    }

    public final void f() {
        this.f30562p = null;
        c();
        if (this.f30560n == 1) {
            if (!this.x || TextUtils.isEmpty(this.w)) {
                this.f30561o = 0;
            } else {
                this.f30561o = 2;
            }
        }
        i(this.f30560n, this.f30561o, h(this.f30564r, ""));
    }

    public final void g(AppCompatTextView appCompatTextView, int i3) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f30557i;
        if (linearLayout == null) {
            return;
        }
        if ((i3 == 0 || i3 == 1) && (frameLayout = this.k) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i10 = this.j - 1;
        this.j = i10;
        LinearLayout linearLayout2 = this.f30557i;
        if (i10 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        TextInputLayout textInputLayout = this.f30556h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f30561o == this.f30560n && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void i(int i3, int i10, boolean z10) {
        TextView textViewE;
        TextView textViewE2;
        r rVar = this;
        if (i3 == i10) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            rVar.f30558l = animatorSet;
            ArrayList arrayList = new ArrayList();
            rVar.d(arrayList, rVar.x, rVar.f30569y, 2, i3, i10);
            rVar.d(arrayList, rVar.f30563q, rVar.f30564r, 1, i3, i10);
            int size = arrayList.size();
            long jMax = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Animator animator = (Animator) arrayList.get(i11);
                jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
            valueAnimatorOfInt.setDuration(jMax);
            arrayList.add(0, valueAnimatorOfInt);
            animatorSet.playTogether(arrayList);
            p pVar = new p(this, i10, e(i3), i3, rVar.e(i10));
            rVar = this;
            animatorSet.addListener(pVar);
            animatorSet.start();
        } else if (i3 != i10) {
            if (i10 != 0 && (textViewE2 = rVar.e(i10)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i3 != 0 && (textViewE = e(i3)) != null) {
                textViewE.setVisibility(4);
                if (i3 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            rVar.f30560n = i10;
        }
        TextInputLayout textInputLayout = rVar.f30556h;
        textInputLayout.r();
        textInputLayout.u(z10, false);
        textInputLayout.x();
    }
}
