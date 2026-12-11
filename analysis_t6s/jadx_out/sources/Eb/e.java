package Eb;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UTitleBar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1370a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f1371b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f1373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f1375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f1376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f1377i;

    public e(UTitleBar uTitleBar, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f1371b = uTitleBar;
        this.f1372d = imageView;
        this.f1375g = imageView2;
        this.f1376h = imageView3;
        this.f1377i = linearLayout;
        this.c = textView;
        this.f1373e = textView2;
        this.f1374f = textView3;
    }

    public static e a(View view) {
        int i3 = R.id.ambientNoiseIndicator;
        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) p095h3.d.t(R.id.ambientNoiseIndicator, view);
        if (linearProgressIndicator != null) {
            i3 = R.id.descriptionTv;
            TextView textView = (TextView) p095h3.d.t(R.id.descriptionTv, view);
            if (textView != null) {
                i3 = R.id.groupMicPermission;
                Group group = (Group) p095h3.d.t(R.id.groupMicPermission, view);
                if (group != null) {
                    i3 = R.id.groupNoiseMeter;
                    Group group2 = (Group) p095h3.d.t(R.id.groupNoiseMeter, view);
                    if (group2 != null) {
                        i3 = R.id.micImg;
                        if (((ImageView) p095h3.d.t(R.id.micImg, view)) != null) {
                            i3 = R.id.tvLevelLoud;
                            TextView textView2 = (TextView) p095h3.d.t(R.id.tvLevelLoud, view);
                            if (textView2 != null) {
                                i3 = R.id.tvLevelOk;
                                TextView textView3 = (TextView) p095h3.d.t(R.id.tvLevelOk, view);
                                if (textView3 != null) {
                                    i3 = R.id.tvLevelQuiet;
                                    TextView textView4 = (TextView) p095h3.d.t(R.id.tvLevelQuiet, view);
                                    if (textView4 != null) {
                                        return new e((ConstraintLayout) view, linearProgressIndicator, textView, group, group2, textView2, textView3, textView4);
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

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1370a) {
            case 0:
                return this.f1371b;
            case 1:
                return this.f1371b;
            default:
                return (UTitleBar) this.f1371b;
        }
    }

    public e(ConstraintLayout constraintLayout, LinearProgressIndicator linearProgressIndicator, TextView textView, Group group, Group group2, TextView textView2, TextView textView3, TextView textView4) {
        this.f1371b = constraintLayout;
        this.f1372d = linearProgressIndicator;
        this.c = textView;
        this.f1376h = group;
        this.f1377i = group2;
        this.f1373e = textView2;
        this.f1374f = textView3;
        this.f1375g = textView4;
    }

    public e(ConstraintLayout constraintLayout, TextInputEditText textInputEditText, RadioGroup radioGroup, AppCompatCheckBox appCompatCheckBox, TextInputEditText textInputEditText2, TextView textView, TextInputEditText textInputEditText3, AppCompatButton appCompatButton) {
        this.f1371b = constraintLayout;
        this.f1372d = textInputEditText;
        this.f1373e = radioGroup;
        this.f1374f = appCompatCheckBox;
        this.f1375g = textInputEditText2;
        this.c = textView;
        this.f1376h = textInputEditText3;
        this.f1377i = appCompatButton;
    }
}
