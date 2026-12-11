package com.jieli.bluetooth_connect.tool;

import Nb.s;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.polidea.rxandroidble3.NotificationSetupMode;
import io.reactivex.rxjava3.internal.operators.observable.C1870d;
import io.reactivex.rxjava3.internal.operators.observable.J;
import io.reactivex.rxjava3.internal.operators.observable.N;
import io.reactivex.rxjava3.internal.operators.observable.S;
import java.util.UUID;
import p045d6.t;
import p045d6.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements BaseCbManager.CallbackImpl, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22655b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f22657e;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, byte[] bArr, int i3) {
        this.f22654a = i3;
        this.f22655b = obj;
        this.c = obj2;
        this.f22656d = obj3;
        this.f22657e = bArr;
    }

    @Override // Nb.s
    public Nb.r l(Nb.o oVar) {
        NotificationSetupMode notificationSetupMode = (NotificationSetupMode) this.f22655b;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) this.c;
        p045d6.e eVar = (p045d6.e) this.f22656d;
        int i3 = t.f30079a[notificationSetupMode.ordinal()];
        if (i3 == 1) {
            return oVar;
        }
        byte[] bArr = this.f22657e;
        if (i3 != 2) {
            return new io.reactivex.rxjava3.internal.operators.mixed.a(0, u.a(bluetoothGattCharacteristic, eVar, bArr), oVar);
        }
        Object objA = u.a(bluetoothGattCharacteristic, eVar, bArr);
        J j = new J(new C1870d(new S(objA instanceof Qb.a ? ((Qb.a) objA).a() : new O8.d(objA, 2)), 2));
        return new N(oVar, j).k(new p045d6.q(j, 1));
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        switch (this.f22654a) {
            case 0:
                ((OnBtBleListener) obj).onBleDataNotify((BluetoothDevice) this.f22655b, (UUID) this.c, (UUID) this.f22656d, this.f22657e);
                break;
            default:
                ((IBluetoothEventCallback) obj).onBleDataNotification((BluetoothDevice) this.f22655b, (UUID) this.c, (UUID) this.f22656d, this.f22657e);
                break;
        }
    }
}
