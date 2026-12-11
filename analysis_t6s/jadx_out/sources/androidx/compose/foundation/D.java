package androidx.compose.foundation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D extends androidx.compose.ui.o {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.foundation.interaction.m f8338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.foundation.interaction.f f8339o;

    public final void M0(androidx.compose.foundation.interaction.m mVar, androidx.compose.foundation.interaction.k kVar) {
        if (this.f11766m) {
            kotlinx.coroutines.D.A(B0(), null, null, new FocusableInteractionNode$emitWithFallback$1(mVar, kVar, null), 3);
        } else {
            ((androidx.compose.foundation.interaction.n) mVar).c(kVar);
        }
    }
}
