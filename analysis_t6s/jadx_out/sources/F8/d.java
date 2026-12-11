package F8;

import Nb.AbstractC0241a;
import Nb.y;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.internal.bolts.TaskCompletionSource;
import com.google.android.exoplayer2.N;
import com.google.android.exoplayer2.S;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.tool.BaseCbManager;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.AlarmListInfo;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.DevStorageInfo;
import com.jieli.jl_rcsp.model.device.DynamicLimiterParam;
import com.jieli.jl_rcsp.model.device.EqPresetInfo;
import com.jieli.jl_rcsp.model.device.FmStatusInfo;
import com.jieli.jl_rcsp.model.device.ID3MusicInfo;
import com.jieli.jl_rcsp.model.device.LightControlInfo;
import com.jieli.jl_rcsp.model.device.MusicNameInfo;
import com.jieli.jl_rcsp.model.device.MusicStatusInfo;
import com.jieli.jl_rcsp.model.device.PlayModeInfo;
import com.jieli.jl_rcsp.model.device.ReverberationParam;
import com.jieli.jl_rcsp.model.device.VoiceMode;
import com.jieli.jl_rcsp.model.device.VolumeInfo;
import com.jieli.jl_rcsp.model.device.health.HealthData;
import com.jieli.jl_rcsp.model.device.health.HealthSettingInfo;
import com.jieli.jl_rcsp.model.device.health.SportsInfo;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import io.reactivex.rxjava3.internal.operators.observable.C;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Nb.q, PackagerStatusCallback, androidx.swiperefreshlayout.widget.j, C4.j, BaseCbManager.CallbackImpl, BaseCallbackManager.CallbackImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1727b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(int i3, Object obj, Object obj2) {
        this.f1726a = i3;
        this.f1727b = obj;
        this.c = obj2;
    }

    public void a(Nb.k kVar) {
        BluetoothAdapter adapter = (BluetoothAdapter) this.f1727b;
        Context context = (Context) this.c;
        kotlin.jvm.internal.h.g(adapter, "$adapter");
        kotlin.jvm.internal.h.g(context, "$context");
        if (adapter.getProfileProxy(context, new J5.c(kVar, adapter, 1), 4) || kVar.isDisposed()) {
            return;
        }
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("BondProfileHelper");
        bVar.l("getProfileProxy failed for profile:%d", 4);
        kVar.tryOnError(new RuntimeException("getProfileProxy failed"));
    }

    @Override // C4.j
    public void invoke(Object obj) {
        N n6 = (N) this.f1727b;
        ((S) obj).h(n6.f20679h, (p301z4.m) this.c);
    }

    @Override // Nb.q
    public void o(Nb.p pVar) throws IOException {
        byte[] bArrU;
        AbstractC0241a cVar;
        y yVarA;
        int i3 = this.f1726a;
        Object obj = this.c;
        Object obj2 = this.f1727b;
        int i10 = 2;
        int connectionState = 0;
        switch (i3) {
            case 0:
                h hVar = (h) obj2;
                File file = (File) obj;
                kotlin.jvm.internal.h.g(file, "$file");
                if (hVar.f1737b != null) {
                    io.reactivex.rxjava3.subjects.c cVarV = io.reactivex.rxjava3.subjects.c.v();
                    q.f1771h = cVarV;
                    cVarV.n(new G1.d(pVar, 6), io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
                }
                q qVar = hVar.f1737b;
                if (qVar != null) {
                    c cVar2 = new c(connectionState);
                    com.topstep.fitcloud.sdk.v2.ota.a aVar = com.topstep.fitcloud.sdk.v2.ota.a.OTA_FILE_NONE;
                    Uri uriFromFile = Uri.fromFile(file);
                    kotlin.jvm.internal.h.f(uriFromFile, "fromFile(this)");
                    Context context = hVar.f1736a;
                    kotlin.jvm.internal.h.g(context, "context");
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriFromFile);
                    io.reactivex.rxjava3.internal.operators.completable.h hVarD = null;
                    if (inputStreamOpenInputStream != null) {
                        try {
                            bArrU = Q3.l.U(inputStreamOpenInputStream);
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                R5.a.k(inputStreamOpenInputStream, th);
                                throw th2;
                            }
                        }
                    } else {
                        bArrU = null;
                    }
                    kotlin.jvm.internal.h.d(bArrU);
                    cVar2.f1725b = bArrU;
                    qVar.a();
                    p115i8.b bVar = qVar.c;
                    int i11 = 1;
                    if (bVar == null) {
                        Ne.b bVar2 = Ne.d.f3853a;
                        bVar2.o("Fc#OtaManager===");
                        bVar2.l("connection is null", new Object[0]);
                        cVar = new io.reactivex.rxjava3.internal.operators.completable.c(new BleDisconnectedException(), i10);
                    } else if (qVar.f1774d == null) {
                        Ne.b bVar3 = Ne.d.f3853a;
                        bVar3.o("Fc#OtaManager===");
                        bVar3.l("rxBleConnection is null", new Object[0]);
                        cVar = new io.reactivex.rxjava3.internal.operators.completable.c(new BleDisconnectedException(), i10);
                    } else {
                        x xVar = bVar.f31127a;
                        if (xVar != null && (yVarA = xVar.a()) != null) {
                            hVarD = new C(new io.reactivex.rxjava3.internal.operators.mixed.a(3, new io.reactivex.rxjava3.internal.operators.single.d(yVarA, n.c, connectionState).d(n.f1751d), new p(qVar, i11)), new E8.e(i11, qVar, cVar2)).d(g.f1734f);
                        }
                        cVar = hVarD == null ? new io.reactivex.rxjava3.internal.operators.completable.c(new BleDisconnectedException(), i10) : hVarD;
                    }
                    cVar.e(new f(hVar, pVar, i11)).d(g.f1731b).f();
                    return;
                }
                return;
            default:
                com.google.common.reflect.x this$0 = (com.google.common.reflect.x) obj2;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                Q8.k kVar = new Q8.k(bluetoothDevice, pVar, connectionState);
                ((Context) this$0.f22065b).registerReceiver(kVar, new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"));
                pVar.setCancellable(new Q8.c(connectionState, this$0, kVar));
                BluetoothProfile bluetoothProfile = (BluetoothProfile) this$0.f22066d;
                connectionState = bluetoothProfile != null ? bluetoothProfile.getConnectionState(bluetoothDevice) : 0;
                pVar.onNext(Integer.valueOf(connectionState));
                if (connectionState == 2) {
                    pVar.onComplete();
                    return;
                }
                return;
        }
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        switch (this.f1726a) {
            case 7:
                ((OnBtBleListener) obj).onCharacteristicChanged((BluetoothGatt) this.f1727b, (BluetoothGattCharacteristic) this.c);
                break;
            default:
                ((OnBtDevicePairListener) obj).onPairError((BluetoothDevice) this.f1727b, (ErrorInfo) this.c);
                break;
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.PackagerStatusCallback
    public void onPackagerStatusFetched(boolean z10) {
        ReactHostImpl._get_isMetroRunning_$lambda$44((ReactHostImpl) this.f1727b, "isMetroRunning()", (TaskCompletionSource) this.c, z10);
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        switch (this.f1726a) {
            case 9:
                ((OnRcspCallback) obj).onRcspError((BluetoothDevice) this.f1727b, (BaseError) this.c);
                break;
            case 10:
                ((OnRcspCallback) obj).onPutDataToDataHandler((BluetoothDevice) this.f1727b, (byte[]) this.c);
                break;
            case 11:
                ((OnRcspEventListener) obj).onFileFormatChange((BluetoothDevice) this.f1727b, (String) this.c);
                break;
            case 12:
                ((OnRcspEventListener) obj).onHealthSettingChange((BluetoothDevice) this.f1727b, (HealthSettingInfo) this.c);
                break;
            case 13:
                ((OnRcspEventListener) obj).onEqPresetChange((BluetoothDevice) this.f1727b, (EqPresetInfo) this.c);
                break;
            case 14:
                ((OnRcspEventListener) obj).onHealthDataChange((BluetoothDevice) this.f1727b, (HealthData) this.c);
                break;
            case 15:
                ((OnRcspEventListener) obj).onLightControlInfo((BluetoothDevice) this.f1727b, (LightControlInfo) this.c);
                break;
            case 16:
                ((OnRcspEventListener) obj).onPlayModeChange((BluetoothDevice) this.f1727b, (PlayModeInfo) this.c);
                break;
            case 17:
                ((OnRcspEventListener) obj).onDevStorageInfoChange((BluetoothDevice) this.f1727b, (DevStorageInfo) this.c);
                break;
            case 18:
                ((OnRcspEventListener) obj).onPlatformInterfaceInfoChange((BluetoothDevice) this.f1727b, (Map) this.c);
                break;
            case 19:
                ((OnRcspEventListener) obj).onFmStatusChange((BluetoothDevice) this.f1727b, (FmStatusInfo) this.c);
                break;
            case 20:
                ((OnRcspEventListener) obj).onBatteryChange((BluetoothDevice) this.f1727b, (BatteryInfo) this.c);
                break;
            case 21:
                ((OnRcspEventListener) obj).onDynamicLimiter((BluetoothDevice) this.f1727b, (DynamicLimiterParam) this.c);
                break;
            case 22:
                ((OnRcspEventListener) obj).onVolumeChange((BluetoothDevice) this.f1727b, (VolumeInfo) this.c);
                break;
            case 23:
                ((OnRcspEventListener) obj).onAlarmListChange((BluetoothDevice) this.f1727b, (AlarmListInfo) this.c);
                break;
            case 24:
                ((OnRcspEventListener) obj).onReverberation((BluetoothDevice) this.f1727b, (ReverberationParam) this.c);
                break;
            case 25:
                ((OnRcspEventListener) obj).onMusicStatusChange((BluetoothDevice) this.f1727b, (MusicStatusInfo) this.c);
                break;
            case 26:
                ((OnRcspEventListener) obj).onID3MusicInfo((BluetoothDevice) this.f1727b, (ID3MusicInfo) this.c);
                break;
            case 27:
                ((OnRcspEventListener) obj).onMusicNameChange((BluetoothDevice) this.f1727b, (MusicNameInfo) this.c);
                break;
            case 28:
                ((OnRcspEventListener) obj).onSportInfoChange((BluetoothDevice) this.f1727b, (SportsInfo) this.c);
                break;
            default:
                ((OnRcspEventListener) obj).onCurrentVoiceMode((BluetoothDevice) this.f1727b, (VoiceMode) this.c);
                break;
        }
    }
}
