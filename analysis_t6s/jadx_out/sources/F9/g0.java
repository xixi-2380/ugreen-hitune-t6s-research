package F9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UPageTitleLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f1920b;
    public final UPageTitleLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UButton f1921d;

    public g0(ConstraintLayout constraintLayout, FrameLayout frameLayout, UPageTitleLayout uPageTitleLayout, UButton uButton) {
        this.f1919a = constraintLayout;
        this.f1920b = frameLayout;
        this.c = uPageTitleLayout;
        this.f1921d = uButton;
    }

    public static g0 a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_common_action_scroll_container, (ViewGroup) null, false);
        int i3 = R.id.container;
        FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.container, viewInflate);
        if (frameLayout != null) {
            i3 = R.id.ptlRoot;
            UPageTitleLayout uPageTitleLayout = (UPageTitleLayout) p095h3.d.t(R.id.ptlRoot, viewInflate);
            if (uPageTitleLayout != null) {
                i3 = R.id.tvBottom;
                UButton uButton = (UButton) p095h3.d.t(R.id.tvBottom, viewInflate);
                if (uButton != null) {
                    return new g0((ConstraintLayout) viewInflate, frameLayout, uPageTitleLayout, uButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1919a;
    }
}
