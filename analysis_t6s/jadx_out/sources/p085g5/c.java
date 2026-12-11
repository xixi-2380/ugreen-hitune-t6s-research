package p085g5;

import J7.b;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.swmansion.rnscreens.W;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import p000a.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f30493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f30494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f30495i;
    public final b j;
    public final W k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f30496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f30497m;

    public c(n nVar) {
        super(nVar);
        this.j = new b(this, 16);
        this.k = new W(this, 1);
        this.f30491e = a.o0(nVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f30492f = a.o0(nVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f30493g = a.p0(nVar.getContext(), R.attr.motionEasingLinearInterpolator, G4.a.f2123a);
        this.f30494h = a.p0(nVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, G4.a.f2125d);
    }

    @Override // p085g5.o
    public final void a() {
        if (this.f30541b.f30533p != null) {
            return;
        }
        s(t());
    }

    @Override // p085g5.o
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // p085g5.o
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // p085g5.o
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // p085g5.o
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // p085g5.o
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // p085g5.o
    public final void l(EditText editText) {
        this.f30495i = editText;
        this.f30540a.setEndIconVisible(t());
    }

    @Override // p085g5.o
    public final void o(boolean z10) {
        if (this.f30541b.f30533p == null) {
            return;
        }
        s(z10);
    }

    @Override // p085g5.o
    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f30494h);
        valueAnimatorOfFloat.setDuration(this.f30492f);
        final int i3 = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f30488b;

            {
                this.f30488b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        c cVar = this.f30488b;
                        cVar.getClass();
                        cVar.f30542d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        c cVar2 = this.f30488b;
                        cVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = cVar2.f30542d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        TimeInterpolator timeInterpolator = this.f30493g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i10 = this.f30491e;
        valueAnimatorOfFloat2.setDuration(i10);
        final int i11 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f30488b;

            {
                this.f30488b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i11) {
                    case 0:
                        c cVar = this.f30488b;
                        cVar.getClass();
                        cVar.f30542d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        c cVar2 = this.f30488b;
                        cVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = cVar2.f30542d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f30496l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f30496l.addListener(new b(this, i11));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i10);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: g5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f30488b;

            {
                this.f30488b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i11) {
                    case 0:
                        c cVar = this.f30488b;
                        cVar.getClass();
                        cVar.f30542d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        c cVar2 = this.f30488b;
                        cVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = cVar2.f30542d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.f30497m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new b(this, i3));
    }

    @Override // p085g5.o
    public final void r() {
        EditText editText = this.f30495i;
        if (editText != null) {
            editText.post(new com.facebook.react.packagerconnection.a(this, 26));
        }
    }

    public final void s(boolean z10) {
        boolean z11 = this.f30541b.d() == z10;
        if (z10 && !this.f30496l.isRunning()) {
            this.f30497m.cancel();
            this.f30496l.start();
            if (z11) {
                this.f30496l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f30496l.cancel();
        this.f30497m.start();
        if (z11) {
            this.f30497m.end();
        }
    }

    public final boolean t() {
        EditText editText = this.f30495i;
        if (editText != null) {
            return (editText.hasFocus() || this.f30542d.hasFocus()) && this.f30495i.getText().length() > 0;
        }
        return false;
    }
}
