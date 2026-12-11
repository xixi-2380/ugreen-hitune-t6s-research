package com.jieli.jl_rcsp.tool.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.device.AlarmBean;
import com.jieli.jl_rcsp.model.device.AlarmListInfo;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.ChannelInfo;
import com.jieli.jl_rcsp.model.device.DefaultAlarmBell;
import com.jieli.jl_rcsp.model.device.DevStorageInfo;
import com.jieli.jl_rcsp.model.device.DynamicLimiterParam;
import com.jieli.jl_rcsp.model.device.EqInfo;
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
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RcspEventListenerManager extends BaseCallbackManager<OnRcspEventListener> {
    public void onAlarmDefaultBellListChange(BluetoothDevice bluetoothDevice, List<DefaultAlarmBell> list) {
        callbackEvent(new e(bluetoothDevice, 0, list));
    }

    public void onAlarmListChange(BluetoothDevice bluetoothDevice, AlarmListInfo alarmListInfo) {
        callbackEvent(new F8.d(23, bluetoothDevice, alarmListInfo));
    }

    public void onAlarmNotify(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
        callbackEvent(new i(bluetoothDevice, alarmBean, 1));
    }

    public void onAlarmStop(BluetoothDevice bluetoothDevice, AlarmBean alarmBean) {
        callbackEvent(new i(bluetoothDevice, alarmBean, 0));
    }

    public void onAuxStatusChange(BluetoothDevice bluetoothDevice, boolean z10) {
        callbackEvent(new b(bluetoothDevice, z10, 1));
    }

    public void onBatteryChange(BluetoothDevice bluetoothDevice, BatteryInfo batteryInfo) {
        callbackEvent(new F8.d(20, bluetoothDevice, batteryInfo));
    }

    public void onCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode) {
        callbackEvent(new F8.d(29, bluetoothDevice, voiceMode));
    }

    public void onDevStorageInfoChange(BluetoothDevice bluetoothDevice, DevStorageInfo devStorageInfo) {
        callbackEvent(new F8.d(17, bluetoothDevice, devStorageInfo));
    }

    public void onDeviceModeChange(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.d(bluetoothDevice, i3, 14));
    }

    public void onDynamicLimiter(BluetoothDevice bluetoothDevice, DynamicLimiterParam dynamicLimiterParam) {
        callbackEvent(new F8.d(21, bluetoothDevice, dynamicLimiterParam));
    }

    public void onEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
        callbackEvent(new c(bluetoothDevice, eqInfo, 1));
    }

    public void onEqPresetChange(BluetoothDevice bluetoothDevice, EqPresetInfo eqPresetInfo) {
        callbackEvent(new F8.d(13, bluetoothDevice, eqPresetInfo));
    }

    public void onExpandFunction(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        callbackEvent(new d(bluetoothDevice, i3, 0, bArr));
    }

    public void onFileFormatChange(BluetoothDevice bluetoothDevice, String str) {
        callbackEvent(new F8.d(11, bluetoothDevice, str));
    }

    public void onFmChannelsChange(BluetoothDevice bluetoothDevice, List<ChannelInfo> list) {
        callbackEvent(new e(bluetoothDevice, 2, list));
    }

    public void onFmStatusChange(BluetoothDevice bluetoothDevice, FmStatusInfo fmStatusInfo) {
        callbackEvent(new F8.d(19, bluetoothDevice, fmStatusInfo));
    }

    public void onFrequencyTx(final BluetoothDevice bluetoothDevice, final float f10) {
        callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.tool.callback.h
            @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
            public final void onPost(Object obj) {
                ((OnRcspEventListener) obj).onFrequencyTx(bluetoothDevice, f10);
            }
        });
    }

    public void onHealthDataChange(BluetoothDevice bluetoothDevice, HealthData healthData) {
        callbackEvent(new F8.d(14, bluetoothDevice, healthData));
    }

    public void onHealthSettingChange(BluetoothDevice bluetoothDevice, HealthSettingInfo healthSettingInfo) {
        callbackEvent(new F8.d(12, bluetoothDevice, healthSettingInfo));
    }

    public void onHighAndBassChange(BluetoothDevice bluetoothDevice, int i3, int i10) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.h(bluetoothDevice, i3, i10, 2));
    }

    public void onID3MusicInfo(BluetoothDevice bluetoothDevice, ID3MusicInfo iD3MusicInfo) {
        callbackEvent(new F8.d(26, bluetoothDevice, iD3MusicInfo));
    }

    public void onLightControlInfo(BluetoothDevice bluetoothDevice, LightControlInfo lightControlInfo) {
        callbackEvent(new F8.d(15, bluetoothDevice, lightControlInfo));
    }

    public void onMusicNameChange(BluetoothDevice bluetoothDevice, MusicNameInfo musicNameInfo) {
        callbackEvent(new F8.d(27, bluetoothDevice, musicNameInfo));
    }

    public void onMusicStatusChange(BluetoothDevice bluetoothDevice, MusicStatusInfo musicStatusInfo) {
        callbackEvent(new F8.d(25, bluetoothDevice, musicStatusInfo));
    }

    public void onPeripheralsConnectStatusChange(final BluetoothDevice bluetoothDevice, final boolean z10, final String str) {
        callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.tool.callback.g
            @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
            public final void onPost(Object obj) {
                ((OnRcspEventListener) obj).onPeripheralsConnectStatusChange(bluetoothDevice, z10, str);
            }
        });
    }

    public void onPeripheralsModeChange(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.d(bluetoothDevice, i3, 16));
    }

    public void onPhoneCallStatusChange(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.d(bluetoothDevice, i3, 15));
    }

    public void onPlatformInterfaceInfoChange(BluetoothDevice bluetoothDevice, Map<Integer, List<LtvBean>> map) {
        callbackEvent(new F8.d(18, bluetoothDevice, map));
    }

    public void onPlayModeChange(BluetoothDevice bluetoothDevice, PlayModeInfo playModeInfo) {
        callbackEvent(new F8.d(16, bluetoothDevice, playModeInfo));
    }

    public void onReverberation(BluetoothDevice bluetoothDevice, ReverberationParam reverberationParam) {
        callbackEvent(new F8.d(24, bluetoothDevice, reverberationParam));
    }

    public void onSensorLogDataChange(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        callbackEvent(new d(bluetoothDevice, i3, 1, bArr));
    }

    public void onSoundCardEqChange(BluetoothDevice bluetoothDevice, EqInfo eqInfo) {
        callbackEvent(new c(bluetoothDevice, eqInfo, 0));
    }

    public void onSoundCardStatusChange(final BluetoothDevice bluetoothDevice, final long j, final byte[] bArr) {
        callbackEvent(new BaseCallbackManager.CallbackImpl() { // from class: com.jieli.jl_rcsp.tool.callback.f
            @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
            public final void onPost(Object obj) {
                ((OnRcspEventListener) obj).onSoundCardStatusChange(bluetoothDevice, j, bArr);
            }
        });
    }

    public void onSportInfoChange(BluetoothDevice bluetoothDevice, SportsInfo sportsInfo) {
        callbackEvent(new F8.d(28, bluetoothDevice, sportsInfo));
    }

    public void onSportsState(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new com.jieli.bluetooth_connect.tool.d(bluetoothDevice, i3, 17));
    }

    public void onVoiceModeList(BluetoothDevice bluetoothDevice, List<VoiceMode> list) {
        callbackEvent(new e(bluetoothDevice, 1, list));
    }

    public void onVolumeChange(BluetoothDevice bluetoothDevice, VolumeInfo volumeInfo) {
        callbackEvent(new F8.d(22, bluetoothDevice, volumeInfo));
    }
}
