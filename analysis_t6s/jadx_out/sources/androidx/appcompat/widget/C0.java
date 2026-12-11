package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G0 f7614b;

    public /* synthetic */ C0(G0 g3, int i3) {
        this.f7613a = i3;
        this.f7614b = g3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7613a) {
            case 0:
                C0354u0 c0354u0 = this.f7614b.c;
                if (c0354u0 != null) {
                    c0354u0.setListSelectionHidden(true);
                    c0354u0.requestLayout();
                }
                break;
            default:
                G0 g3 = this.f7614b;
                C0354u0 c0354u1 = g3.c;
                if (c0354u1 != null && c0354u1.isAttachedToWindow() && g3.c.getCount() > g3.c.getChildCount() && g3.c.getChildCount() <= g3.f7649m) {
                    g3.f7660z.setInputMethodMode(2);
                    g3.show();
                    break;
                }
                break;
        }
    }
}
