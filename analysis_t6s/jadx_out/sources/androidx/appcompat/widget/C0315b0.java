package androidx.appcompat.widget;

/* JADX INFO: renamed from: androidx.appcompat.widget.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C0315b0 extends org.bouncycastle.jcajce.util.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f7792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0315b0(AppCompatTextView appCompatTextView) {
        super(appCompatTextView, 16);
        this.f7792d = appCompatTextView;
    }

    @Override // org.bouncycastle.jcajce.util.a, androidx.appcompat.widget.InterfaceC0312a0
    public final void d(int i3) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i3);
    }

    @Override // org.bouncycastle.jcajce.util.a, androidx.appcompat.widget.InterfaceC0312a0
    public final void u(int i3) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i3);
    }
}
