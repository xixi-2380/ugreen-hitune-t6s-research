package androidx.fragment.app;

import android.view.View;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f13093a;

    public r0(View view) {
        this.f13093a = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        View view2 = this.f13093a;
        view2.removeOnAttachStateChangeListener(this);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        androidx.core.view.U.c(view2);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
