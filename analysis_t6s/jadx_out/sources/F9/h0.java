package F9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1925b;
    public final FrameLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1926d;

    public h0(LinearLayout linearLayout, View view, FrameLayout frameLayout, View view2) {
        this.f1924a = linearLayout;
        this.f1925b = view;
        this.c = frameLayout;
        this.f1926d = view2;
    }

    public static h0 a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_common_container, viewGroup, false);
        int i3 = R.id.bottomView;
        View viewT = p095h3.d.t(R.id.bottomView, viewInflate);
        if (viewT != null) {
            i3 = R.id.container;
            FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.container, viewInflate);
            if (frameLayout != null) {
                i3 = R.id.topView;
                View viewT2 = p095h3.d.t(R.id.topView, viewInflate);
                if (viewT2 != null) {
                    return new h0((LinearLayout) viewInflate, viewT, frameLayout, viewT2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1924a;
    }
}
