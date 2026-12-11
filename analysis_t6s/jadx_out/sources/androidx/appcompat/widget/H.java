package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends AbstractViewOnTouchListenerC0360x0 {
    public final /* synthetic */ O j;
    public final /* synthetic */ S k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(S s10, S s11, O o3) {
        super(s11);
        this.k = s10;
        this.j = o3;
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0360x0
    public final p167n.z b() {
        return this.j;
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0360x0
    public final boolean c() {
        S s10 = this.k;
        if (s10.getInternalPopup().isShowing()) {
            return true;
        }
        s10.f7717f.h(s10.getTextDirection(), s10.getTextAlignment());
        return true;
    }
}
