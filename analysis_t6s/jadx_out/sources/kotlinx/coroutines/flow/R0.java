package kotlinx.coroutines.flow;

import com.ugreen.uikit.dialog.C1708g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class R0 implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35191a;

    @Override // kotlinx.coroutines.flow.P0
    public final InterfaceC2082i a(kotlinx.coroutines.flow.internal.w wVar) {
        switch (this.f35191a) {
            case 0:
                return new H0(new StartedLazily$command$1(wVar, null));
            default:
                return new C1708g(SharingCommand.START, 10);
        }
    }

    public final String toString() {
        switch (this.f35191a) {
            case 0:
                return "SharingStarted.Lazily";
            default:
                return "SharingStarted.Eagerly";
        }
    }
}
