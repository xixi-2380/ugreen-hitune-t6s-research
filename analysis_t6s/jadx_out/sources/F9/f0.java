package F9;

import android.view.View;
import android.widget.FrameLayout;
import com.ugreen.uikit.widget.UPageTitleLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UPageTitleLayout f1909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f1910b;
    public final UPageTitleLayout c;

    public f0(UPageTitleLayout uPageTitleLayout, FrameLayout frameLayout, UPageTitleLayout uPageTitleLayout2) {
        this.f1909a = uPageTitleLayout;
        this.f1910b = frameLayout;
        this.c = uPageTitleLayout2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1909a;
    }
}
