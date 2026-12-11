package com.ugreen.aiaudio.platform.android;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.ugreen.aiaudio.contract.AiAudioRoute;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f27264b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f27266e;

    public o(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f27263a = applicationContext;
        Object systemService = applicationContext.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f27264b = (AudioManager) systemService;
        this.c = Build.VERSION.SDK_INT < 31 || T4.c.a(applicationContext, "android.permission.BLUETOOTH_CONNECT") == 0;
    }

    public final G a(AiAudioRoute route) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(route, "route");
        m mVar = this.f27266e;
        kotlin.m mVar2 = kotlin.m.f33901a;
        if (mVar != null || route == AiAudioRoute.DEFAULT || route == AiAudioRoute.BLUETOOTH_OUTPUT_ONLY) {
            return new F(mVar2);
        }
        AudioManager audioManager = this.f27264b;
        int mode = audioManager.getMode();
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int i3 = Build.VERSION.SDK_INT;
        Object obj = null;
        this.f27266e = new m(mode, zIsSpeakerphoneOn, i3 >= 31 ? audioManager.getCommunicationDevice() : null);
        try {
            int i10 = n.f27262a[route.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    audioManager.setMode(0);
                    if (i3 >= 31) {
                        audioManager.clearCommunicationDevice();
                    }
                    if (i3 < 31) {
                        audioManager.stopBluetoothSco();
                        audioManager.setBluetoothScoOn(false);
                    }
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (!this.c) {
                        throw new IllegalStateException("BLUETOOTH_CONNECT permission is required");
                    }
                    if (!b()) {
                        throw new IllegalStateException("No Bluetooth headset is connected");
                    }
                    audioManager.setMode(3);
                    if (i3 >= 31) {
                        List<AudioDeviceInfo> availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                        kotlin.jvm.internal.h.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
                        for (Object obj2 : availableCommunicationDevices) {
                            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj2;
                            if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) {
                                obj = obj2;
                                break;
                            }
                        }
                        AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) obj;
                        if (audioDeviceInfo2 == null || !audioManager.setCommunicationDevice(audioDeviceInfo2)) {
                            audioManager.stopBluetoothSco();
                            audioManager.startBluetoothSco();
                            audioManager.setBluetoothScoOn(true);
                            this.f27265d = true;
                        }
                    } else {
                        audioManager.stopBluetoothSco();
                        audioManager.startBluetoothSco();
                        audioManager.setBluetoothScoOn(true);
                        this.f27265d = true;
                    }
                    audioManager.setSpeakerphoneOn(false);
                }
            }
            objM708constructorimpl = Result.m708constructorimpl(mVar2);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return new F(mVar2);
        }
        c();
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to apply audio route";
        }
        return new E(new C1456m(message));
    }

    public final boolean b() {
        BluetoothAdapter adapter;
        AudioManager audioManager = this.f27264b;
        boolean zIsBluetoothScoOn = audioManager.isBluetoothScoOn();
        boolean zIsBluetoothA2dpOn = audioManager.isBluetoothA2dpOn();
        if (!zIsBluetoothScoOn && !zIsBluetoothA2dpOn) {
            int i3 = Build.VERSION.SDK_INT;
            Context context = this.f27263a;
            if (i3 < 31 || T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
                Object systemService = context.getSystemService("bluetooth");
                BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
                if (bluetoothManager != null && (adapter = bluetoothManager.getAdapter()) != null) {
                    boolean z10 = adapter.getProfileConnectionState(1) == 2;
                    boolean z11 = adapter.getProfileConnectionState(2) == 2;
                    if (!zIsBluetoothScoOn && !zIsBluetoothA2dpOn && !z10 && !z11) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final G c() {
        Object objM708constructorimpl;
        m mVar = this.f27266e;
        kotlin.m mVar2 = kotlin.m.f33901a;
        if (mVar == null) {
            return new F(mVar2);
        }
        this.f27266e = null;
        try {
            boolean z10 = this.f27265d;
            AudioManager audioManager = this.f27264b;
            if (z10) {
                audioManager.stopBluetoothSco();
                audioManager.setBluetoothScoOn(false);
                this.f27265d = false;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                AudioDeviceInfo audioDeviceInfo = mVar.c;
                if (audioDeviceInfo != null) {
                    audioManager.setCommunicationDevice(audioDeviceInfo);
                } else {
                    audioManager.clearCommunicationDevice();
                }
            } else if (!z10) {
                audioManager.stopBluetoothSco();
                audioManager.setBluetoothScoOn(false);
            }
            audioManager.setSpeakerphoneOn(mVar.f27261b);
            audioManager.setMode(mVar.f27260a);
            objM708constructorimpl = Result.m708constructorimpl(mVar2);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return new F(mVar2);
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to restore audio route";
        }
        return new E(new C1456m(message));
    }
}
