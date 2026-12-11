package androidx.appcompat.widget;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends p268w0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f7872a;

    public h1(SwitchCompat switchCompat) {
        this.f7872a = new WeakReference(switchCompat);
    }

    @Override // p268w0.g
    public final void a() {
        SwitchCompat switchCompat = (SwitchCompat) this.f7872a.get();
        if (switchCompat != null) {
            switchCompat.onEmojiCompatInitializedForSwitchText();
        }
    }

    @Override // p268w0.g
    public final void b() {
        SwitchCompat switchCompat = (SwitchCompat) this.f7872a.get();
        if (switchCompat != null) {
            switchCompat.onEmojiCompatInitializedForSwitchText();
        }
    }
}
