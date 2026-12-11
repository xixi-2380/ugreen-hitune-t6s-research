package ga;

import com.ugreen.uikit.widget.UBottomNavigationView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UBottomNavigationView f30642b;
    public final /* synthetic */ int c;

    public /* synthetic */ c(UBottomNavigationView uBottomNavigationView, int i3, int i10) {
        this.f30641a = i10;
        this.f30642b = uBottomNavigationView;
        this.c = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30641a) {
            case 0:
                UBottomNavigationView.a(this.f30642b, this.c);
                break;
            default:
                UBottomNavigationView.b(this.f30642b, this.c);
                break;
        }
    }
}
