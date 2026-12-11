package Eb;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Button f1386b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f1388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Button f1389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1390g;

    public h(LinearLayout linearLayout, Button button, ImageView imageView, TextView textView, LinearLayout linearLayout2, Button button2, TextView textView2) {
        this.f1385a = linearLayout;
        this.f1386b = button;
        this.c = imageView;
        this.f1387d = textView;
        this.f1388e = linearLayout2;
        this.f1389f = button2;
        this.f1390g = textView2;
    }

    public static h a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.mimi_dialog_interruption, (ViewGroup) null, false);
        int i3 = R.id.actionBtn;
        Button button = (Button) p095h3.d.t(R.id.actionBtn, viewInflate);
        if (button != null) {
            i3 = R.id.connectivitySection;
            ImageView imageView = (ImageView) p095h3.d.t(R.id.connectivitySection, viewInflate);
            if (imageView != null) {
                i3 = R.id.descriptionTv;
                TextView textView = (TextView) p095h3.d.t(R.id.descriptionTv, viewInflate);
                if (textView != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    i3 = R.id.secondaryActionBtn;
                    Button button2 = (Button) p095h3.d.t(R.id.secondaryActionBtn, viewInflate);
                    if (button2 != null) {
                        i3 = R.id.titleTv;
                        TextView textView2 = (TextView) p095h3.d.t(R.id.titleTv, viewInflate);
                        if (textView2 != null) {
                            return new h(linearLayout, button, imageView, textView, linearLayout, button2, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1385a;
    }
}
