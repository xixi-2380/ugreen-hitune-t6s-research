package androidx.activity;

import android.webkit.WebView;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0920i0;
import com.swmansion.rnscreens.C1382a;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity;
import com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment;
import com.ugreen.iot.ui.fragment.datamanager.LanguagePackFragment;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import com.ugreen.iot.viewModel.MainTab;
import com.ugreen.mimi.presentation.MimiProfileActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7434b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(Object obj, int i3) {
        super(true);
        this.f7433a = i3;
        this.f7434b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.activity.A
    public final void handleOnBackPressed() {
        boolean zOnBackPressed;
        androidx.fragment.app.M activity;
        int i3 = this.f7433a;
        Object obj = this.f7434b;
        switch (i3) {
            case 0:
                ((Lambda) obj).invoke(this);
                return;
            case 1:
                ((C1382a) obj).setIconified(true);
                return;
            case 2:
                MainActivity mainActivity = (MainActivity) obj;
                if (!mainActivity.f28448o) {
                    Object value = mainActivity.G().j.getValue();
                    MainTab mainTab = MainTab.WhiteNoise;
                    if (value != mainTab) {
                        zOnBackPressed = false;
                    } else {
                        androidx.fragment.app.H hE = mainActivity.getSupportFragmentManager().E(MainActivity.I(mainTab));
                        com.ugreen.iot.ui.fragment.home.s sVar = hE instanceof com.ugreen.iot.ui.fragment.home.s ? (com.ugreen.iot.ui.fragment.home.s) hE : null;
                        if (sVar == null) {
                            zOnBackPressed = false;
                        } else {
                            zOnBackPressed = sVar.onBackPressed();
                        }
                    }
                    if (zOnBackPressed) {
                        return;
                    }
                }
                setEnabled(false);
                mainActivity.getOnBackPressedDispatcher().c();
                setEnabled(true);
                return;
            case 3:
                ManualScanDeviceOldActivity manualScanDeviceOldActivity = (ManualScanDeviceOldActivity) obj;
                int i10 = ManualScanDeviceOldActivity.f28493A;
                manualScanDeviceOldActivity.w = true;
                manualScanDeviceOldActivity.K().l();
                manualScanDeviceOldActivity.finish();
                return;
            case 4:
                ((DataManagerFragment) obj).t();
                return;
            case 5:
                ((LanguagePackFragment) obj).s();
                return;
            case 6:
                p162m9.j jVarA = p162m9.k.f35923d.a();
                jVarA.getClass();
                if ((jVarA instanceof p162m9.g) || (activity = ((com.ugreen.iot.ui.fragment.datamanager.p) obj).getActivity()) == null) {
                    return;
                }
                activity.finish();
                return;
            case 7:
                UserWebViewActivity userWebViewActivity = (UserWebViewActivity) obj;
                Eb.f fVar = userWebViewActivity.f28958i;
                if (fVar == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                if (!((WebView) fVar.f1382f).canGoBack()) {
                    userWebViewActivity.z();
                    return;
                }
                Eb.f fVar2 = userWebViewActivity.f28958i;
                if (fVar2 != null) {
                    ((WebView) fVar2.f1382f).goBack();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            default:
                MimiProfileActivity mimiProfileActivity = (MimiProfileActivity) obj;
                if (mimiProfileActivity.getSupportFragmentManager().I() <= 0) {
                    mimiProfileActivity.finish();
                    return;
                }
                AbstractC0924k0 supportFragmentManager = mimiProfileActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                supportFragmentManager.x(new C0920i0(supportFragmentManager, null, -1, 0), false);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public G(Function1 function1) {
        super(true);
        this.f7433a = 0;
        this.f7434b = (Lambda) function1;
    }
}
