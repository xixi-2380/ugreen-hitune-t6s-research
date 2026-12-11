package F9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UButton;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f1998b;
    public final UButton c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageFilterView f1999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f2000e;

    public /* synthetic */ p0(LinearLayout linearLayout, UButton uButton, ImageFilterView imageFilterView, TextView textView, int i3) {
        this.f1997a = i3;
        this.f1998b = linearLayout;
        this.c = uButton;
        this.f1999d = imageFilterView;
        this.f2000e = textView;
    }

    public static p0 a(View view) {
        int i3 = R.id.btnState;
        UButton uButton = (UButton) p095h3.d.t(R.id.btnState, view);
        if (uButton != null) {
            i3 = R.id.ivState;
            ImageFilterView imageFilterView = (ImageFilterView) p095h3.d.t(R.id.ivState, view);
            if (imageFilterView != null) {
                i3 = R.id.tvState;
                TextView textView = (TextView) p095h3.d.t(R.id.tvState, view);
                if (textView != null) {
                    return new p0((LinearLayout) view, uButton, imageFilterView, textView, 0);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static p0 b(View view) {
        int i3 = R.id.btnPermission;
        UButton uButton = (UButton) p095h3.d.t(R.id.btnPermission, view);
        if (uButton != null) {
            i3 = R.id.ivPermission;
            ImageFilterView imageFilterView = (ImageFilterView) p095h3.d.t(R.id.ivPermission, view);
            if (imageFilterView != null) {
                i3 = R.id.tvDesc;
                TextView textView = (TextView) p095h3.d.t(R.id.tvDesc, view);
                if (textView != null) {
                    return new p0((LinearLayout) view, uButton, imageFilterView, textView, 1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        switch (this.f1997a) {
            case 0:
                break;
        }
        return this.f1998b;
    }
}
