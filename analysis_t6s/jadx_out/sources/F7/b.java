package F7;

import com.facebook.react.DebugCorePackage;
import com.facebook.react.shell.MainReactPackage;
import com.swmansion.gesturehandler.RNGestureHandlerPackage;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1720a;

    public /* synthetic */ b(int i3) {
        this.f1720a = i3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        switch (this.f1720a) {
            case 0:
                return RNGestureHandlerPackage.viewManagers_delegate$lambda$2$lambda$0();
            case 1:
                return RNGestureHandlerPackage.viewManagers_delegate$lambda$2$lambda$1();
            case 2:
                return DebugCorePackage.viewManagersMap_delegate$lambda$1$lambda$0();
            case 3:
                return MainReactPackage.viewManagersMap$lambda$2();
            case 4:
                return MainReactPackage.viewManagersMap$lambda$3();
            case 5:
                return MainReactPackage.viewManagersMap$lambda$4();
            case 6:
                return MainReactPackage.viewManagersMap$lambda$5();
            case 7:
                return MainReactPackage.viewManagersMap$lambda$6();
            case 8:
                return MainReactPackage.viewManagersMap$lambda$7();
            case 9:
                return MainReactPackage.viewManagersMap$lambda$8();
            case 10:
                return MainReactPackage.viewManagersMap$lambda$9();
            case 11:
                return MainReactPackage.viewManagersMap$lambda$0();
            case 12:
                return MainReactPackage.viewManagersMap$lambda$10();
            case 13:
                return MainReactPackage.viewManagersMap$lambda$11();
            case 14:
                return MainReactPackage.viewManagersMap$lambda$12();
            case 15:
                return MainReactPackage.viewManagersMap$lambda$13();
            case 16:
                return MainReactPackage.viewManagersMap$lambda$14();
            case 17:
                return MainReactPackage.viewManagersMap$lambda$15();
            case 18:
                return MainReactPackage.viewManagersMap$lambda$16();
            default:
                return MainReactPackage.viewManagersMap$lambda$1();
        }
    }
}
