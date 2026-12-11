package J7;

import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements ReactPointerEventsView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2948b;

    public f(int i3) {
        this.f2947a = i3;
        switch (i3) {
            case 2:
                this.f2948b = PointerEvents.BOX_NONE;
                break;
        }
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public final PointerEvents getPointerEvents() {
        PointerEvents pointerEvents;
        switch (this.f2947a) {
            case 0:
                return ((a) this.f2948b).getBlockGestures$react_native_screens_release() ? PointerEvents.AUTO : PointerEvents.NONE;
            case 1:
                f fVar = (f) this.f2948b;
                return (fVar == null || (pointerEvents = fVar.getPointerEvents()) == null) ? PointerEvents.NONE : pointerEvents;
            default:
                return (PointerEvents) this.f2948b;
        }
    }

    public f(a aVar) {
        this.f2947a = 0;
        this.f2948b = aVar;
    }
}
