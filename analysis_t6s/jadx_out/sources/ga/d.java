package ga;

import android.view.View;
import com.ugreen.uikit.widget.UBottomNavigationView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UBottomNavigationView f30644b;

    public /* synthetic */ d(UBottomNavigationView uBottomNavigationView, int i3) {
        this.f30643a = i3;
        this.f30644b = uBottomNavigationView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        switch (this.f30643a) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                UBottomNavigationView.c(this.f30644b);
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                UBottomNavigationView uBottomNavigationView = this.f30644b;
                uBottomNavigationView.setupIndicator(uBottomNavigationView.f29799e);
                break;
        }
    }
}
