package androidx.core.view;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScrollFeedbackProvider f12700a;

    public E(NestedScrollView nestedScrollView) {
        this.f12700a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // androidx.core.view.F
    public final void onScrollLimit(int i3, int i10, int i11, boolean z10) {
        this.f12700a.onScrollLimit(i3, i10, i11, z10);
    }

    @Override // androidx.core.view.F
    public final void onScrollProgress(int i3, int i10, int i11, int i12) {
        this.f12700a.onScrollProgress(i3, i10, i11, i12);
    }
}
