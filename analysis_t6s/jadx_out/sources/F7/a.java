package F7;

import com.ReactNativeBlobUtil.ReactNativeBlobUtilPackage;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.github.douglasjunior.reactNativePdfRenderer.PdfRendererPackage;
import com.margelo.nitro.NitroModulesPackage;
import com.margelo.nitro.mmkv.NitroMmkvPackage;
import com.reactnativecommunity.webview.RNCWebViewPackage;
import com.swmansion.gesturehandler.RNGestureHandlerPackage;
import com.swmansion.rnscreens.RNScreensPackage;
import com.ugreen.rnmodule.communication.UgreenCommunicationPackage;
import com.zmxv.RNSound.SoundPackage;
import com.zoontek.rnlocalize.RNLocalizePackage;
import java.util.Map;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ReactModuleInfoProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1719a;

    public /* synthetic */ a(int i3) {
        this.f1719a = i3;
    }

    @Override // com.facebook.react.module.model.ReactModuleInfoProvider
    public final Map getReactModuleInfos() {
        switch (this.f1719a) {
            case 0:
                return RNGestureHandlerPackage.getReactModuleInfoProvider$lambda$3();
            case 1:
                return NitroModulesPackage.getReactModuleInfoProvider$lambda$0();
            case 2:
                return ReactNativeBlobUtilPackage.lambda$getReactModuleInfoProvider$0();
            case 3:
                return E.J();
            case 4:
                return PdfRendererPackage.lambda$getReactModuleInfoProvider$0();
            case 5:
                return NitroMmkvPackage.lambda$getReactModuleInfoProvider$0();
            case 6:
                return RNCWebViewPackage.lambda$getReactModuleInfoProvider$0();
            case 7:
                return RNScreensPackage.getReactModuleInfoProvider$lambda$0();
            case 8:
                return UgreenCommunicationPackage.getReactModuleInfoProvider$lambda$0();
            case 9:
                return SoundPackage.getReactModuleInfoProvider$lambda$0();
            default:
                return RNLocalizePackage.getReactModuleInfoProvider$lambda$0();
        }
    }
}
