package E9;

import Q2.d;
import android.view.animation.AnimationUtils;
import androidx.p011lifecycle.g0;
import com.facebook.react.DebugCorePackage;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.YogaNodePool;
import com.google.gson.GsonBuilder;
import com.swmansion.gesturehandler.RNGestureHandlerPackage;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import com.ugreen.care.repo.download.b;
import com.ugreen.care.repo.local.g;
import com.ugreen.common.h;
import com.ugreen.common.session.c;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.e;
import com.ugreen.iot.adapter.C1555t;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.base.f;
import com.ugreen.iot.repository.p;
import com.ugreen.iot.repository.q;
import com.ugreen.iot.repository.r;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.iot.ui.SplashActivity;
import com.ugreen.iot.ui.WelcomeActivity;
import com.ugreen.iot.ui.dev.C1567f;
import com.ugreen.iot.ui.dev.ConnectHelpActivity;
import com.ugreen.iot.ui.dev.ManualScanDeviceActivity;
import com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity;
import com.ugreen.iot.ui.dev.ScanDeviceActivity;
import com.ugreen.iot.ui.dev.ScanDeviceOldActivity;
import com.ugreen.iot.ui.dev.ScanPairingModeActivity;
import com.ugreen.iot.ui.user.LoginActivity;
import com.ugreen.iot.ui.user.O;
import com.ugreen.iot.viewModel.E0;
import com.ugreen.iot.viewModel.M;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.m;
import kotlinx.coroutines.flow.AbstractC2086k;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1346a;

    public /* synthetic */ a(int i3) {
        this.f1346a = i3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f1346a;
        int i10 = 1;
        int i11 = 0;
        m mVar = m.f33901a;
        switch (i3) {
            case 0:
                return m.f33901a;
            case 1:
                return RNGestureHandlerPackage.viewManagers_delegate$lambda$2();
            case 2:
                return new d();
            case 3:
                return Long.valueOf(AnimationUtils.currentAnimationTimeMillis());
            case 4:
                return Pattern.compile("[-/ ]");
            case 5:
                return E.J();
            case 6:
                V7.d dVar = ScreenDummyLayoutHelper.j;
                return "[RNScreens] Context was null-ed before dummy layout was initialized";
            case 7:
                V7.d dVar2 = ScreenDummyLayoutHelper.j;
                return "[RNScreens] ReactContext missing in onHostResume! This should not happen.";
            case 8:
                V7.d dVar3 = ScreenDummyLayoutHelper.j;
                return "[RNScreens] Attempt to require missing react context";
            case 9:
                return DebugCorePackage.viewManagersMap_delegate$lambda$1();
            case 10:
                return UiThreadUtil.mainHandler_delegate$lambda$0();
            case 11:
                return YogaNodePool.pool_delegate$lambda$0();
            case 12:
                return new b();
            case 13:
                return e.f(AppDatabase.Companion);
            case 14:
                com.ugreen.common.dbmigr.m mVar2 = com.ugreen.common.dbmigr.m.f27606a;
                return AbstractC2086k.c(Integer.valueOf(h.b(h.f27662b.q(), "cur_info").g("wrong_db_repair_v1_status")));
            case 15:
                return new c();
            case 16:
                return new GsonBuilder().create();
            case 17:
                Retrofit.Builder builderBaseUrl = new Retrofit.Builder().baseUrl("http://localhost/");
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return builderBaseUrl.client(builder.connectTimeout(30L, timeUnit).readTimeout(90L, timeUnit).writeTimeout(30L, timeUnit).build()).build();
            case 18:
                int i12 = MyApplication.f28339d;
                WeakReference weakReference = (WeakReference) s.M0(com.ugreen.iot.base.d.c.f28347a);
                f fVar = weakReference != null ? (f) weakReference.get() : null;
                if (fVar != null && !(fVar instanceof LoginActivity) && !(fVar instanceof WelcomeActivity)) {
                    fVar.p();
                }
                return mVar;
            case 19:
                return mVar;
            case 20:
                int i13 = MainActivity.f28444t;
                return new M(new p(), p087g9.h.f30633a.f(), new com.ugreen.care.repo.a(new g(), new com.ugreen.care.repo.local.f()));
            case 21:
                int i14 = SplashActivity.k;
                return new O(new r(), i10);
            case 22:
                int i15 = ConnectHelpActivity.f28472o;
                return new C1555t();
            case 23:
                int i16 = ManualScanDeviceActivity.f28486q;
                return new C1567f(new q(), p087g9.h.f30633a.f(), i11);
            case 24:
                int i17 = ManualScanDeviceOldActivity.f28493A;
                return new C1567f(new q(), p087g9.h.f30633a.f(), i10);
            case 25:
                int i18 = ScanDeviceActivity.w;
                return E0.f29116n;
            case 26:
                int i19 = ScanDeviceOldActivity.w;
                return E0.f29116n;
            case 27:
                int i20 = ScanDeviceOldActivity.w;
                return mVar;
            case 28:
                int i21 = ScanPairingModeActivity.f28527m;
                return new C1567f(new q(), p087g9.h.f30633a.f(), i11);
            default:
                return new g0();
        }
    }
}
