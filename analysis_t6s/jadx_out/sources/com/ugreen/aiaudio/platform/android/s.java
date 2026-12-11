package com.ugreen.aiaudio.platform.android;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.util.Log;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1465q0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements InterfaceC1465q0, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f27269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f27270b;
    public final r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f27271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f27272e;

    public s(Context context, w wVar) {
        kotlin.jvm.internal.h.g(context, "context");
        this.f27269a = wVar;
        Object systemService = context.getApplicationContext().getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.f27270b = audioManager;
        this.c = new r(audioManager.getMode(), audioManager.isBluetoothScoOn(), Build.VERSION.SDK_INT >= 31 ? audioManager.getCommunicationDevice() : null);
        this.f27271d = new AtomicBoolean(false);
        this.f27272e = new AtomicBoolean(false);
    }

    @Override // com.ugreen.aiaudio.platform.android.B
    public final G a() {
        return c();
    }

    public final G b() {
        Object objM708constructorimpl;
        if (this.f27272e.get()) {
            return new E(new com.ugreen.aiaudio.contract.r("Phone input route is released"));
        }
        AtomicBoolean atomicBoolean = this.f27271d;
        boolean zCompareAndSet = atomicBoolean.compareAndSet(false, true);
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zCompareAndSet) {
            return new F(mVar);
        }
        try {
            int i3 = Build.VERSION.SDK_INT;
            AudioManager audioManager = this.f27270b;
            if (i3 >= 31) {
                audioManager.clearCommunicationDevice();
            }
            audioManager.stopBluetoothSco();
            audioManager.setBluetoothScoOn(false);
            audioManager.setMode(3);
            if (i3 >= 31) {
                AudioDeviceInfo audioDeviceInfoD = d();
                if (audioDeviceInfoD == null) {
                    throw new IllegalStateException("Built-in phone communication device is unavailable");
                }
                boolean communicationDevice = audioManager.setCommunicationDevice(audioDeviceInfoD);
                Log.i("AiPhoneInputRoute", "code=PHONE_INPUT_ROUTE,stage=activate,deviceType=" + audioDeviceInfoD.getType() + ",accepted=" + communicationDevice);
                if (!communicationDevice) {
                    throw new IllegalStateException("Unable to select built-in phone communication device");
                }
            }
            objM708constructorimpl = Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return new F(mVar);
        }
        atomicBoolean.set(false);
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to activate phone input route";
        }
        return new E(new C1456m(message));
    }

    public final G c() {
        Object objM708constructorimpl;
        G e10;
        r rVar = this.c;
        AudioManager audioManager = this.f27270b;
        boolean zCompareAndSet = this.f27272e.compareAndSet(false, true);
        kotlin.m mVar = kotlin.m.f33901a;
        if (!zCompareAndSet) {
            return new F(mVar);
        }
        try {
            int i3 = rVar.f27267a;
            boolean z10 = rVar.f27268b;
            audioManager.setMode(i3);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                AudioDeviceInfo audioDeviceInfo = rVar.c;
                if (audioDeviceInfo != null && i10 >= 31) {
                    List<AudioDeviceInfo> availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                    kotlin.jvm.internal.h.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
                    if (!availableCommunicationDevices.isEmpty()) {
                        Iterator<T> it = availableCommunicationDevices.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((AudioDeviceInfo) it.next()).getId() == audioDeviceInfo.getId()) {
                                    audioManager.setCommunicationDevice(audioDeviceInfo);
                                    break;
                                }
                            }
                        }
                    }
                    audioManager.clearCommunicationDevice();
                    break;
                }
                audioManager.clearCommunicationDevice();
                break;
            }
            if (z10) {
                audioManager.startBluetoothSco();
            } else {
                audioManager.stopBluetoothSco();
            }
            audioManager.setBluetoothScoOn(z10);
            objM708constructorimpl = Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            e10 = new F(mVar);
        } else {
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to restore phone input route";
            }
            e10 = new E(new C1456m(message));
        }
        this.f27269a.invoke(this);
        return e10;
    }

    public final AudioDeviceInfo d() {
        Object next;
        Object obj = null;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        List<AudioDeviceInfo> availableCommunicationDevices = this.f27270b.getAvailableCommunicationDevices();
        kotlin.jvm.internal.h.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        Iterator<T> it = availableCommunicationDevices.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AudioDeviceInfo) next).getType() != 1);
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
        if (audioDeviceInfo != null) {
            return audioDeviceInfo;
        }
        for (Object obj2 : availableCommunicationDevices) {
            if (((AudioDeviceInfo) obj2).getType() == 2) {
                obj = obj2;
                break;
            }
        }
        return (AudioDeviceInfo) obj;
    }
}
