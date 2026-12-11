package androidx.compose.foundation.text.selection;

import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.uimanager.ViewGroupDrawingOrderHelper;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9385b;

    public /* synthetic */ F(Object obj, int i3) {
        this.f9384a = i3;
        this.f9385b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f9384a) {
            case 0:
                return ((Number) ((Function2) this.f9385b).invoke(obj, obj2)).intValue();
            case 1:
                p030c4.i iVar = (p030c4.i) this.f9385b;
                return iVar.d(obj2) - iVar.d(obj);
            case 2:
                return JavaTimerManager.timers$lambda$1((com.facebook.react.modules.core.a) this.f9385b, obj, obj2);
            case 3:
                return ViewGroupDrawingOrderHelper.getChildDrawingOrder$lambda$1((com.facebook.react.bridge.b) this.f9385b, obj, obj2);
            case 4:
                return ((Number) ((com.facebook.react.bridge.b) this.f9385b).invoke(obj, obj2)).intValue();
            default:
                return ((Number) ((com.facebook.react.bridge.b) this.f9385b).invoke(obj, obj2)).intValue();
        }
    }
}
