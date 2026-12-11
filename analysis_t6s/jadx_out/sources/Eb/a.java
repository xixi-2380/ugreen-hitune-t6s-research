package Eb;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UCheckBox;
import com.ugreen.uikit.widget.UTermsView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1354b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f1356e;

    public /* synthetic */ a(View view, Object obj, View view2, View view3, int i3) {
        this.f1353a = i3;
        this.f1354b = view;
        this.c = obj;
        this.f1355d = view2;
        this.f1356e = view3;
    }

    public static a a(View view) {
        int i3 = R.id.activityIndicatorIv;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.activityIndicatorIv, view);
        if (lottieAnimationView != null) {
            i3 = R.id.messageTv;
            TextView textView = (TextView) p095h3.d.t(R.id.messageTv, view);
            if (textView != null) {
                i3 = R.id.titleStartGuide;
                if (((Guideline) p095h3.d.t(R.id.titleStartGuide, view)) != null) {
                    i3 = R.id.titleTv;
                    TextView textView2 = (TextView) p095h3.d.t(R.id.titleTv, view);
                    if (textView2 != null) {
                        return new a(view, lottieAnimationView, textView, textView2, 8);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static a b(View view) {
        int i3 = R.id.iv_image;
        ImageFilterView imageFilterView = (ImageFilterView) p095h3.d.t(R.id.iv_image, view);
        if (imageFilterView != null) {
            i3 = R.id.lav_animation;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.lav_animation, view);
            if (lottieAnimationView != null) {
                ScrollView scrollView = (ScrollView) view;
                i3 = R.id.tv_content;
                TextView textView = (TextView) p095h3.d.t(R.id.tv_content, view);
                if (textView != null) {
                    return new a(scrollView, imageFilterView, lottieAnimationView, textView, 9);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1353a) {
            case 0:
                return (RelativeLayout) this.f1354b;
            case 1:
                return (ConstraintLayout) this.f1354b;
            case 2:
                return (FrameLayout) this.f1355d;
            case 3:
                return (LinearLayout) this.f1354b;
            case 4:
                return (LinearLayout) this.f1354b;
            case 5:
                return (ConstraintLayout) this.f1354b;
            case 6:
                return (ConstraintLayout) this.f1354b;
            case 7:
                return (NestedScrollView) this.f1354b;
            case 8:
                return this.f1354b;
            case 9:
                return (ScrollView) this.f1354b;
            case 10:
                return (LinearLayout) this.f1354b;
            case 11:
                return (LinearLayout) this.f1354b;
            case 12:
                return (UTermsView) this.f1354b;
            case 13:
                return (ConstraintLayout) this.f1354b;
            default:
                return (CardView) this.f1354b;
        }
    }

    public a(FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.f1353a = 2;
        this.f1355d = frameLayout;
        this.f1354b = imageView;
        this.c = textView;
        this.f1356e = textView2;
    }

    public a(UTermsView uTermsView, Button button, UCheckBox uCheckBox, LinearLayout linearLayout, TextView textView) {
        this.f1353a = 12;
        this.f1354b = uTermsView;
        this.c = button;
        this.f1355d = uCheckBox;
        this.f1356e = textView;
    }

    public a(ConstraintLayout constraintLayout, Button button, EditText editText, TextInputLayout textInputLayout, EditText editText2) {
        this.f1353a = 6;
        this.f1354b = constraintLayout;
        this.c = editText;
        this.f1355d = textInputLayout;
        this.f1356e = editText2;
    }
}
