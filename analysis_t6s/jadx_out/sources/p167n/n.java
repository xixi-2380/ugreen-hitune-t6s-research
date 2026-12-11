package p167n;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p154m.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends FrameLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f36075a;

    /* JADX WARN: Multi-variable type inference failed */
    public n(View view) {
        super(view.getContext());
        this.f36075a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // p154m.c
    public final void onActionViewCollapsed() {
        this.f36075a.onActionViewCollapsed();
    }

    @Override // p154m.c
    public final void onActionViewExpanded() {
        this.f36075a.onActionViewExpanded();
    }
}
