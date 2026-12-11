package com.bumptech.glide.load.resource.bitmap;

import C4.C0172g;
import android.bluetooth.BluetoothDevice;
import android.graphics.BlendMode;
import android.graphics.ImageDecoder;
import com.doubaosdk.doubaoagentsdk.callback.OnLogPrintListener;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.InterfaceC1136e;
import com.google.android.exoplayer2.S;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.horcrux.svg.InterfaceC1340d;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback;
import com.jieli.jl_bt_ota.interfaces.JieLiLibLoader;
import com.jieli.jl_rcsp.interfaces.listener.LibLoader;
import com.joygem.ai.utils.LogUtil;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1041c implements UIManagerProvider, UIConstantsProviderBinding.DefaultEventTypesProvider, InterfaceC1136e, C4.j, C4.k, com.google.common.base.p, ObjectConstructor, InterfaceC1340d, OnWriteDataCallback, JieLiLibLoader, LibLoader, OnLogPrintListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19521a;

    public /* synthetic */ C1041c(int i3) {
        this.f19521a = i3;
    }

    public static /* bridge */ /* synthetic */ BlendMode b(Object obj) {
        return (BlendMode) obj;
    }

    public static /* bridge */ /* synthetic */ ImageDecoder.Source d(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    @Override // C4.k
    public void a(Object obj, C0172g c0172g) {
        ((S) obj).getClass();
    }

    @Override // com.google.common.base.p
    public Object apply(Object obj) {
        switch (this.f19521a) {
            case 12:
                return Boolean.valueOf(((List) obj).contains(String.class));
            case 13:
                return Boolean.valueOf(((List) obj).contains(Throwable.class));
            default:
                return Arrays.asList(((Constructor) obj).getParameterTypes());
        }
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f19521a) {
            case 15:
                return ConstructorConstructor.lambda$newMapConstructor$14();
            case 16:
                return ConstructorConstructor.lambda$newMapConstructor$15();
            case 17:
                return ConstructorConstructor.lambda$newMapConstructor$16();
            case 18:
                return ConstructorConstructor.lambda$newMapConstructor$17();
            case 19:
                return ConstructorConstructor.lambda$newMapConstructor$18();
            case 20:
                return ConstructorConstructor.lambda$newCollectionConstructor$10();
            case 21:
                return ConstructorConstructor.lambda$newCollectionConstructor$11();
            case 22:
                return ConstructorConstructor.lambda$newCollectionConstructor$12();
            default:
                return ConstructorConstructor.lambda$newCollectionConstructor$13();
        }
    }

    @Override // com.facebook.react.bridge.UIManagerProvider
    public UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
        return ReactNativeHost.lambda$getUIManagerProvider$0(reactApplicationContext);
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.DefaultEventTypesProvider
    public NativeMap getDefaultEventTypes() {
        return ReactInstance._init_$lambda$0();
    }

    @Override // C4.j
    public void invoke(Object obj) {
        S s10 = (S) obj;
        switch (this.f19521a) {
            case 9:
                s10.w(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
                break;
            default:
                s10.m();
                break;
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.JieLiLibLoader, com.jieli.jl_rcsp.interfaces.listener.LibLoader
    public void loadLibrary(String str) {
        int i3 = this.f19521a;
        System.loadLibrary(str);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback
    public void onBleResult(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10, byte[] bArr) {
        BluetoothManager.lambda$writeDataToBLEDevice$1(bluetoothDevice, uuid, uuid2, z10, bArr);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.OnLogPrintListener
    public void onPrint(String str, String str2) throws IOException {
        LogUtil.onLogPrintListener$lambda$1(str, str2);
    }

    public /* synthetic */ C1041c(Ac.c cVar) {
        this.f19521a = 10;
    }
}
