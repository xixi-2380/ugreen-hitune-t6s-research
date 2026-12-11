package Eb;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1379b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f1381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f1382f;

    public /* synthetic */ f(View view, Object obj, View view2, TextView textView, TextView textView2, int i3) {
        this.f1378a = i3;
        this.f1379b = view;
        this.c = obj;
        this.f1382f = view2;
        this.f1380d = textView;
        this.f1381e = textView2;
    }

    public static f a(View view) {
        int i3 = R.id.errorInclude;
        View viewT = p095h3.d.t(R.id.errorInclude, view);
        if (viewT != null) {
            CardView cardView = (CardView) viewT;
            TextView textView = (TextView) p095h3.d.t(R.id.headerErrorTv, viewT);
            if (textView == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(viewT.getResources().getResourceName(R.id.headerErrorTv)));
            }
            b bVar = new b((ViewGroup) cardView, (View) cardView, textView, 9);
            i3 = R.id.logoIv;
            ImageView imageView = (ImageView) p095h3.d.t(R.id.logoIv, view);
            if (imageView != null) {
                i3 = R.id.subtitleTv;
                TextView textView2 = (TextView) p095h3.d.t(R.id.subtitleTv, view);
                if (textView2 != null) {
                    i3 = R.id.titleTv;
                    TextView textView3 = (TextView) p095h3.d.t(R.id.titleTv, view);
                    if (textView3 != null) {
                        return new f(view, bVar, imageView, textView2, textView3, 11);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1378a) {
            case 0:
                return (ConstraintLayout) this.f1379b;
            case 1:
                return (ConstraintLayout) this.f1379b;
            case 2:
                return (ConstraintLayout) this.f1379b;
            case 3:
                return (ShimmerFrameLayout) this.f1379b;
            case 4:
                return (LinearLayout) this.f1379b;
            case 5:
                return (LinearLayout) this.f1379b;
            case 6:
                return (ConstraintLayout) this.f1379b;
            case 7:
                return (ConstraintLayout) this.f1379b;
            case 8:
                return (ConstraintLayout) this.f1379b;
            case 9:
                return (ConstraintLayout) this.f1379b;
            case 10:
                return (ConstraintLayout) this.f1379b;
            case 11:
                return this.f1379b;
            default:
                return (ConstraintLayout) this.f1379b;
        }
    }

    public /* synthetic */ f(ViewGroup viewGroup, View view, View view2, View view3, View view4, int i3) {
        this.f1378a = i3;
        this.f1379b = viewGroup;
        this.c = view;
        this.f1380d = view2;
        this.f1381e = view3;
        this.f1382f = view4;
    }

    public /* synthetic */ f(ConstraintLayout constraintLayout, TextView textView, View view, TextView textView2, View view2, int i3) {
        this.f1378a = i3;
        this.f1379b = constraintLayout;
        this.c = textView;
        this.f1381e = view;
        this.f1380d = textView2;
        this.f1382f = view2;
    }

    public f(LinearLayout linearLayout, b bVar, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView) {
        this.f1378a = 4;
        this.f1379b = linearLayout;
        this.c = bVar;
        this.f1381e = linearLayout2;
        this.f1382f = linearLayout3;
        this.f1380d = textView;
    }

    public f(ConstraintLayout constraintLayout, TextView textView, e eVar, TextView textView2, TextView textView3) {
        this.f1378a = 2;
        this.f1379b = constraintLayout;
        this.f1380d = textView;
        this.c = eVar;
        this.f1381e = textView2;
        this.f1382f = textView3;
    }

    public f(ConstraintLayout constraintLayout, EditText editText, TextInputLayout textInputLayout, EditText editText2, Button button, TextInputLayout textInputLayout2) {
        this.f1378a = 9;
        this.f1379b = constraintLayout;
        this.c = editText;
        this.f1380d = textInputLayout;
        this.f1381e = editText2;
        this.f1382f = textInputLayout2;
    }
}
