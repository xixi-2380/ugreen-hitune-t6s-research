package Eb;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.results.ptt.PTTResultsView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f1358b;
    public final View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1359d;

    public /* synthetic */ b(ViewGroup viewGroup, View view, View view2, int i3) {
        this.f1357a = i3;
        this.f1358b = viewGroup;
        this.c = view;
        this.f1359d = view2;
    }

    public static b a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i3 = R.id.subtitleTextView;
        TextView textView = (TextView) p095h3.d.t(R.id.subtitleTextView, view);
        if (textView != null) {
            i3 = R.id.titleTextView;
            TextView textView2 = (TextView) p095h3.d.t(R.id.titleTextView, view);
            if (textView2 != null) {
                return new b((ViewGroup) linearLayout, (View) textView, (View) textView2, 0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static b b(View view) {
        int i3 = R.id.actionButton;
        Button button = (Button) p095h3.d.t(R.id.actionButton, view);
        if (button != null) {
            i3 = R.id.compactActionButton;
            Button button2 = (Button) p095h3.d.t(R.id.compactActionButton, view);
            if (button2 != null) {
                return new b((ViewGroup) view, (View) button, (View) button2, 2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static b c(View view) {
        int i3 = R.id.btnTip;
        if (((AppCompatTextView) p095h3.d.t(R.id.btnTip, view)) != null) {
            i3 = R.id.lottieScanDevice;
            if (((LottieAnimationView) p095h3.d.t(R.id.lottieScanDevice, view)) != null) {
                i3 = R.id.tvTip;
                TextView textView = (TextView) p095h3.d.t(R.id.tvTip, view);
                if (textView != null) {
                    i3 = R.id.viewStatusImg;
                    View viewT = p095h3.d.t(R.id.viewStatusImg, view);
                    if (viewT != null) {
                        return new b((ConstraintLayout) view, textView, viewT, 4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static b d(View view) {
        int i3 = R.id.iv_left;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_left, view);
        if (imageView != null) {
            i3 = R.id.tv_title_name;
            TextView textView = (TextView) p095h3.d.t(R.id.tv_title_name, view);
            if (textView != null) {
                return new b((ViewGroup) view, (View) imageView, textView, 6);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static b e(View view) {
        int i3 = R.id.bottomGuide;
        if (((Guideline) p095h3.d.t(R.id.bottomGuide, view)) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i10 = R.id.ivBack;
            ImageView imageView = (ImageView) p095h3.d.t(R.id.ivBack, view);
            if (imageView != null) {
                i10 = R.id.rightAction;
                ImageView imageView2 = (ImageView) p095h3.d.t(R.id.rightAction, view);
                if (imageView2 != null) {
                    i10 = R.id.topGuide;
                    if (((Guideline) p095h3.d.t(R.id.topGuide, view)) != null) {
                        i10 = R.id.tvTitle;
                        if (((AppCompatTextView) p095h3.d.t(R.id.tvTitle, view)) != null) {
                            return new b(constraintLayout, imageView, imageView2, 8);
                        }
                    }
                }
            }
            i3 = i10;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1357a) {
            case 0:
                return (LinearLayout) this.f1358b;
            case 1:
                return (LinearLayout) this.f1358b;
            case 2:
                return (LinearLayout) this.f1358b;
            case 3:
                return (ConstraintLayout) this.f1358b;
            case 4:
                return (ConstraintLayout) this.f1358b;
            case 5:
                return (ConstraintLayout) this.f1358b;
            case 6:
                return (ConstraintLayout) this.f1358b;
            case 7:
                return (ConstraintLayout) this.f1358b;
            case 8:
                return (ConstraintLayout) this.f1358b;
            case 9:
                return (CardView) this.f1358b;
            case 10:
                return (LinearLayout) this.f1358b;
            case 11:
                return (LinearLayout) this.f1358b;
            default:
                return (ConstraintLayout) this.f1358b;
        }
    }

    public /* synthetic */ b(ViewGroup viewGroup, View view, TextView textView, int i3) {
        this.f1357a = i3;
        this.f1358b = viewGroup;
        this.f1359d = view;
        this.c = textView;
    }

    public b(LinearLayout linearLayout, ImageView imageView, TextView textView, PTTResultsView pTTResultsView) {
        this.f1357a = 11;
        this.f1358b = linearLayout;
        this.c = textView;
        this.f1359d = pTTResultsView;
    }
}
