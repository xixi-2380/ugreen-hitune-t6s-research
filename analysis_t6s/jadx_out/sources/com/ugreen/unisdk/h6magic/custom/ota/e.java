package com.ugreen.unisdk.h6magic.custom.ota;

import F8.m;
import Nb.r;
import Nb.s;
import Ob.i;
import Z5.p;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.MenuItem;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.foundation.lazy.staggeredgrid.n;
import com.google.zxing.ChecksumException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.dfu.DfuException;
import com.startburst.sdk.api.IAsrCallback;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.api.personalization.PersonalizationMode;
import io.mimi.sdk.core.model.MimiPersonalizationRoute;
import io.reactivex.rxjava3.internal.observers.EmptyCompletableObserver;
import io.reactivex.rxjava3.internal.operators.observable.B;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.x;
import kotlinx.coroutines.flow.C2074e;
import p045d6.C;
import p074f6.o;
import p107i.H;
import p167n.h;
import p191p1.j;
import p235s8.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p212qa.d, Ob.g, p070f1.a, s, h, i, p191p1.i, p182o4.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29885b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f29884a = i3;
        this.f29885b = obj;
    }

    public static e n(int i3, int i10, int i11, boolean z10) {
        return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i3, i10, z10, i11), 18);
    }

    @Override // Ob.g
    public void accept(Object obj) {
        switch (this.f29884a) {
            case 2:
                io.reactivex.rxjava3.subjects.h hVar = ((C) this.f29885b).f30037e;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                hVar.onNext(new o(20L, io.reactivex.rxjava3.schedulers.e.f33111b));
                break;
            case 4:
                int i3 = ((p) obj).f6644a;
                p074f6.b bVar = (p074f6.b) this.f29885b;
                bVar.f30341d.position(i3 * bVar.c);
                break;
            case 20:
                kotlin.jvm.internal.h.g((Throwable) obj, "it");
                ((p210q8.i) this.f29885b).f37451f.onNext(new p210q8.b(FcDfuManager$DfuState.DFU_FAIL, -1));
                break;
            default:
                ConnectorState it = (ConnectorState) obj;
                n nVar = (n) this.f29885b;
                p034c8.e eVar = (p034c8.e) nVar.f9045b;
                kotlin.jvm.internal.h.g(it, "it");
                if (it != ConnectorState.CONNECTED) {
                    EmptyCompletableObserver emptyCompletableObserver = (EmptyCompletableObserver) nVar.f9050h;
                    if (emptyCompletableObserver != null) {
                        emptyCompletableObserver.dispose();
                    }
                } else {
                    eVar.f14163f.g();
                    BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) nVar.f9047e;
                    k kVar = (k) nVar.c;
                    if (kVar.f37667d.c(DfuException.ERROR_READ_APP_INFO_ERROR) || kVar.f37667d.c(581)) {
                        BluetoothDevice bluetoothDeviceG = eVar.f14163f.g();
                        if (bluetoothDeviceG == null) {
                            Ne.b bVar2 = Ne.d.f3853a;
                            bVar2.o("Fc#AudioDevice");
                            bVar2.e("requestAddress:bleDevice is null", new Object[0]);
                        } else if (bluetoothAdapter != null) {
                            Context context = (Context) nVar.f9046d;
                            kotlin.jvm.internal.h.g(context, "context");
                            if (Build.VERSION.SDK_INT >= 31 && T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                Ne.b bVar3 = Ne.d.f3853a;
                                bVar3.o("Fc#AudioDevice");
                                bVar3.e("requestAddress:no permission", new Object[0]);
                            } else {
                                String address = bluetoothDeviceG.getAddress();
                                kotlin.jvm.internal.h.f(address, "bleDevice.address");
                                String string = ((SharedPreferences) nVar.f9048f).getString("ad2_".concat(x.s0(address, ":", "")), null);
                                if (!BluetoothAdapter.checkBluetoothAddress(string)) {
                                    string = null;
                                }
                                Ne.b bVar4 = Ne.d.f3853a;
                                bVar4.o("Fc#AudioDevice");
                                bVar4.e("address:%s", string);
                                if (string != null) {
                                    if (!nVar.f9044a) {
                                        bVar4.o("Fc#AudioDevice");
                                        bVar4.e("requestAddress:autoBond false", new Object[0]);
                                        break;
                                    } else {
                                        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(string);
                                        int bondState = remoteDevice.getBondState();
                                        bVar4.o("Fc#AudioDevice");
                                        bVar4.e("address:%s bondState:%d", string, Integer.valueOf(bondState));
                                        if (bondState == 12) {
                                            com.google.common.reflect.x xVar = (com.google.common.reflect.x) nVar.f9049g;
                                            xVar.getClass();
                                            BluetoothProfile bluetoothProfile = (BluetoothProfile) xVar.f22066d;
                                            if (bluetoothProfile != null && bluetoothProfile.getConnectionState(remoteDevice) == 2) {
                                            }
                                        }
                                    }
                                }
                                new io.reactivex.rxjava3.internal.operators.completable.a(R5.a.b(eVar, new p149l8.a((byte) 2, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, null)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
                            }
                        } else {
                            Ne.b bVar5 = Ne.d.f3853a;
                            bVar5.o("Fc#AudioDevice");
                            bVar5.e("requestAddress:adapter is null", new Object[0]);
                        }
                    } else {
                        Ne.b bVar6 = Ne.d.f3853a;
                        bVar6.o("Fc#AudioDevice");
                        bVar6.e("requestAddress:unsupport", new Object[0]);
                    }
                }
                break;
        }
    }

    @Override // p070f1.a
    public void c() {
        if (Ee.a.a() != null) {
            Ee.a.a().e();
        }
        IAsrCallback iAsrCallback = (IAsrCallback) this.f29885b;
        if (iAsrCallback != null) {
            iAsrCallback.onStop("");
        }
    }

    @Override // p191p1.i
    public p191p1.c d(p191p1.b bVar) {
        return null;
    }

    @Override // p182o4.e
    public int e(long j) {
        return -1;
    }

    public int f(int i3, int i10, int i11, int i12, byte[] bArr) throws ChecksumException {
        int i13 = i10 + i11;
        int i14 = i12 == 0 ? 1 : 2;
        int[] iArr = new int[i13 / i14];
        for (int i15 = 0; i15 < i13; i15++) {
            if (i12 == 0 || i15 % 2 == i12 - 1) {
                iArr[i15 / i14] = bArr[i15 + i3] & 255;
            }
        }
        try {
            int iG = ((com.ugreen.unisdk.h6magic.utlis.f) this.f29885b).g(i11 / i14, iArr);
            for (int i16 = 0; i16 < i10; i16++) {
                if (i12 == 0 || i16 % 2 == i12 - 1) {
                    bArr[i16 + i3] = (byte) iArr[i16 / i14];
                }
            }
            return iG;
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    @Override // p191p1.i
    public void g(p191p1.b bVar, Bitmap bitmap, Map map) {
        ((j) this.f29885b).m(bVar, bitmap, map, coil.util.a.a(bitmap));
    }

    @Override // p182o4.e
    public List h(long j) {
        return (List) this.f29885b;
    }

    @Override // p167n.h
    public boolean i(p167n.j jVar, MenuItem menuItem) {
        return false;
    }

    public Object j(MimiPersonalizationRoute.Profile profile, ContinuationImpl continuationImpl) {
        return ((PersonalizationApiClient) this.f29885b).load(PersonalizationMode.PROFILE, null, profile.getSex(), profile.getAge(), continuationImpl);
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ((g) this.f29885b).getClass();
        g.c("stopOTA success......");
    }

    @Override // Nb.s
    public r l(Nb.o oVar) {
        return new B(oVar, new m(this, 12), 1);
    }

    @Override // p182o4.e
    public long m(int i3) {
        return 0L;
    }

    public void o(Exception exc) {
        p132k1.f fVar = (p132k1.f) this.f29885b;
        synchronized (fVar.f33727a) {
            try {
                if (fVar.f33728b) {
                    throw new IllegalStateException("Cannot set the error on a completed task.");
                }
                fVar.f33728b = true;
                fVar.f33730e = exc;
                fVar.f33727a.notifyAll();
                fVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        g gVar = (g) this.f29885b;
        String str = "stopOTA 失败：" + (baseError != null ? baseError.getMessage() : null);
        gVar.getClass();
        g.c(str);
    }

    @Override // p070f1.a
    public void onFileSaved(String str) {
        p169n2.a.a("onFileSaved ==> " + str);
        IAsrCallback iAsrCallback = (IAsrCallback) this.f29885b;
        if (iAsrCallback != null) {
            iAsrCallback.onFileSaved(str);
        }
    }

    @Override // p070f1.a
    public void onVoiceRecord(byte[] bArr) {
        IAsrCallback iAsrCallback = (IAsrCallback) this.f29885b;
        if (iAsrCallback != null) {
            iAsrCallback.onVoiceRecord(bArr);
        }
        if (Ee.a.a() != null) {
            p169n2.a.a("send data..." + bArr.length);
            Ee.a.a().d(bArr);
        }
        int length = bArr.length;
        if (bArr.length < 2) {
            return;
        }
        int length2 = bArr.length / 2;
        float[] fArr = new float[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            int i10 = i3 * 2;
            fArr[i3] = Math.abs((int) ((short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8)))) / 32768.0f;
        }
        iAsrCallback.onIntensityData(1, new float[][]{p289y3.a.e(fArr, length)});
    }

    @Override // p182o4.e
    public int p() {
        return 1;
    }

    @Override // p167n.h
    public void s(p167n.j jVar) {
        H h10 = (H) this.f29885b;
        Window.Callback callback = h10.f30869b;
        if (h10.f30868a.f7967a.p()) {
            callback.onPanelClosed(GifError.ERR_D_DATA_TOO_BIG, jVar);
        } else if (callback.onPreparePanel(0, null, jVar)) {
            callback.onMenuOpened(GifError.ERR_D_DATA_TOO_BIG, jVar);
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return ((BluetoothGattDescriptor) ((p113i6.c) obj).f31080a).equals((BluetoothGattDescriptor) this.f29885b);
    }

    public String toString() {
        switch (this.f29884a) {
            case 17:
                return androidx.compose.foundation.text.o.t(new StringBuilder("<"), (String) this.f29885b, '>');
            default:
                return super.toString();
        }
    }

    public e(Sa.e testsController) {
        this.f29884a = 13;
        kotlin.jvm.internal.h.g(testsController, "testsController");
        this.f29885b = testsController;
    }

    public e(PersonalizationApiClient personalizationApiClient) {
        this.f29884a = 11;
        kotlin.jvm.internal.h.g(personalizationApiClient, "personalizationApiClient");
        this.f29885b = personalizationApiClient;
    }

    public e(C2074e c2074e) {
        this.f29884a = 10;
        this.f29885b = io.mimi.sdk.core.internal.processing.recommendation.detection.h.f31482d;
    }

    public e(int i3) {
        this.f29884a = i3;
        switch (i3) {
            case 15:
                this.f29885b = new p132k1.f();
                break;
            case 23:
                this.f29885b = new com.ugreen.unisdk.h6magic.utlis.f(p232s5.a.f37598o, 20);
                break;
        }
    }

    public e(C c) {
        this.f29884a = 2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f29885b = c;
    }

    @Override // p191p1.i
    public void b() {
    }

    @Override // p191p1.i
    public void a(int i3) {
    }
}
