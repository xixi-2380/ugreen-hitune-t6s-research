package com.ugreen.iot.ui.dev;

import android.content.Intent;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.EarphonesDeviceState;
import com.ugreen.data.ProductsBean;
import com.ugreen.iot.base.CommonFragmentActivity;
import com.ugreen.iot.viewModel.A0;
import com.ugreen.iot.viewModel.B0;
import com.ugreen.iot.viewModel.z0;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import com.ugreen.rnmodule.ear.model.DeviceInitInfoData;
import com.ugreen.rnmodule.ear.model.NativeInitialPropsData;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import com.ugreen.rnmodule.rn.ReactNativeEarActivity;
import com.ugreen.webview.BuildConfig;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/B0;", "it", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/B0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dev.ScanDeviceOldActivity$initObserver$9", f = "ScanDeviceOldActivity.kt", l = {}, m = "invokeSuspend")
final class ScanDeviceOldActivity$initObserver$9 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScanDeviceOldActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceOldActivity$initObserver$9(ScanDeviceOldActivity scanDeviceOldActivity, Continuation<? super ScanDeviceOldActivity$initObserver$9> continuation) {
        super(2, continuation);
        this.this$0 = scanDeviceOldActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScanDeviceOldActivity$initObserver$9 scanDeviceOldActivity$initObserver$9 = new ScanDeviceOldActivity$initObserver$9(this.this$0, continuation);
        scanDeviceOldActivity$initObserver$9.L$0 = obj;
        return scanDeviceOldActivity$initObserver$9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B0 b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceOldActivity$initObserver$9) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        B0 b10 = (B0) this.L$0;
        if (b10 instanceof z0) {
            this.this$0.finish();
        } else {
            if (!(b10 instanceof A0)) {
                throw new NoWhenBranchMatchedException();
            }
            final DeviceBean deviceBean = ((A0) b10).f29100a;
            if (kotlin.collections.s.x0(deviceBean.getTypeName(), com.ugreen.common.a.f27547h)) {
                final ScanDeviceOldActivity scanDeviceOldActivity = this.this$0;
                int i3 = ScanDeviceOldActivity.w;
                scanDeviceOldActivity.getClass();
                String str = p128ja.k.f33531a;
                final int i10 = 1;
                p128ja.k.n(scanDeviceOldActivity, deviceBean.getMac(), new Function1() { // from class: com.ugreen.iot.ui.dev.D
                    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
                    /* JADX WARN: Code duplicated, block: B:26:0x00af  */
                    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
                    /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
                    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
                    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
                    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
                    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
                    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
                    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
                    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
                    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
                    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
                    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
                    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
                    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
                    /* JADX WARN: Code duplicated, block: B:66:0x01a8  */
                    /* JADX WARN: Code duplicated, block: B:78:0x00d0 A[SYNTHETIC] */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Object next;
                        ProductsBean productsBean;
                        String str2;
                        ArrayList arrayList;
                        Iterator it;
                        Object next2;
                        DeviceBean deviceBean2;
                        String name;
                        NativeInitialPropsData nativeInitialPropsData;
                        String typeName;
                        String str3;
                        BluetoothConnectionState bluetoothConnectionState;
                        BluetoothConnectionState bluetoothConnectionState2;
                        Integer deviceColor;
                        boolean z10;
                        String serialNo;
                        String productName;
                        String typeName2;
                        int i11 = i10;
                        kotlin.m mVar = kotlin.m.f33901a;
                        DeviceBean deviceBean3 = deviceBean;
                        ScanDeviceOldActivity scanDeviceOldActivity2 = scanDeviceOldActivity;
                        switch (i11) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                int i12 = ScanDeviceOldActivity.w;
                                Intent intentN = scanDeviceOldActivity2.n();
                                intentN.putExtra("type", deviceBean3.getTypeName());
                                intentN.putExtra("name", deviceBean3.getName());
                                intentN.putExtra("address", deviceBean3.getMac());
                                intentN.putExtra("classicState", zBooleanValue ? EarphonesDeviceState.Connected.getValue() : EarphonesDeviceState.Disconnected.getValue());
                                intentN.putExtra("productType", deviceBean3.getType());
                                scanDeviceOldActivity2.startActivity(intentN);
                                scanDeviceOldActivity2.finish();
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                                int i13 = ScanDeviceOldActivity.w;
                                scanDeviceOldActivity2.getClass();
                                String mac = deviceBean3.getMac();
                                boolean zB = com.ugreen.iot.utils.c.b(deviceBean3);
                                MMKV mmkvI = AbstractC1141j.i(scanDeviceOldActivity2.f28352b.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                                String strJ = mmkvI.j(com.ugreen.common.g.f27659v, "");
                                Type type = new H().getType();
                                kotlin.jvm.internal.h.f(type, "getType(...)");
                                ArrayList arrayList2 = (ArrayList) new Gson().fromJson(strJ, type);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                Iterator it2 = arrayList2.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        productName = ((ProductsBean) next).getProductName();
                                        typeName2 = deviceBean3.getTypeName();
                                        if (typeName2 == null) {
                                            typeName2 = "";
                                        }
                                    } else {
                                        next = null;
                                    }
                                    productsBean = (ProductsBean) next;
                                    if (productsBean != null || (serialNo = productsBean.getSerialNo()) == null) {
                                        str2 = "";
                                    } else {
                                        str2 = serialNo;
                                    }
                                    arrayList = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new G().getType());
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    it = arrayList.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next2 = it.next();
                                        } else {
                                            next2 = null;
                                        }
                                        deviceBean2 = (DeviceBean) next2;
                                        if (deviceBean2 != null) {
                                            name = deviceBean2.getName();
                                        } else {
                                            name = deviceBean3.getName();
                                        }
                                        String str4 = name;
                                        boolean requiresEncryption = deviceBean3.getRequiresEncryption();
                                        typeName = deviceBean3.getTypeName();
                                        if (typeName == null) {
                                            str3 = "";
                                        } else {
                                            str3 = typeName;
                                        }
                                        String mac2 = deviceBean3.getMac();
                                        if (zB) {
                                            bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                        } else {
                                            bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                        }
                                        BluetoothConnectionState bluetoothConnectionState3 = bluetoothConnectionState;
                                        if (zBooleanValue2) {
                                            bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                        } else {
                                            bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                        }
                                        BluetoothConnectionState bluetoothConnectionState4 = bluetoothConnectionState2;
                                        if (deviceBean2 != null || (deviceColor = deviceBean2.getDeviceColor()) == null) {
                                            deviceColor = deviceBean3.getDeviceColor();
                                        }
                                        Integer num = deviceColor;
                                        if (deviceBean2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption, str3, mac2, str2, null, null, bluetoothConnectionState3, bluetoothConnectionState4, str4, num, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                        we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                        if (p162m9.k.f35923d.a().a()) {
                                            scanDeviceOldActivity2.startActivity(new Intent(scanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                        } else {
                                            int i14 = ReactNativeEarActivity.f29624e;
                                            F0.a.d0(scanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                        }
                                        scanDeviceOldActivity2.finish();
                                        break;
                                    } while (!kotlin.jvm.internal.h.b(((DeviceBean) next2).getMac(), mac));
                                    deviceBean2 = (DeviceBean) next2;
                                    if (deviceBean2 != null) {
                                        name = deviceBean2.getName();
                                    } else {
                                        name = deviceBean3.getName();
                                    }
                                    String str5 = name;
                                    boolean requiresEncryption2 = deviceBean3.getRequiresEncryption();
                                    typeName = deviceBean3.getTypeName();
                                    if (typeName == null) {
                                        str3 = "";
                                    } else {
                                        str3 = typeName;
                                    }
                                    String mac3 = deviceBean3.getMac();
                                    if (zB) {
                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState5 = bluetoothConnectionState;
                                    if (zBooleanValue2) {
                                        bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState6 = bluetoothConnectionState2;
                                    if (deviceBean2 != null) {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    } else {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    }
                                    Integer num2 = deviceColor;
                                    if (deviceBean2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption2, str3, mac3, str2, null, null, bluetoothConnectionState5, bluetoothConnectionState6, str5, num2, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                    we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                    if (p162m9.k.f35923d.a().a()) {
                                        scanDeviceOldActivity2.startActivity(new Intent(scanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                    } else {
                                        int i15 = ReactNativeEarActivity.f29624e;
                                        F0.a.d0(scanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                    }
                                    scanDeviceOldActivity2.finish();
                                    break;
                                } while (!kotlin.jvm.internal.h.b(productName, typeName2));
                                productsBean = (ProductsBean) next;
                                if (productsBean != null) {
                                    str2 = "";
                                } else {
                                    str2 = "";
                                }
                                arrayList = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new G().getType());
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                it = arrayList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                    } else {
                                        next2 = null;
                                    }
                                    deviceBean2 = (DeviceBean) next2;
                                    if (deviceBean2 != null) {
                                        name = deviceBean2.getName();
                                    } else {
                                        name = deviceBean3.getName();
                                    }
                                    String str6 = name;
                                    boolean requiresEncryption3 = deviceBean3.getRequiresEncryption();
                                    typeName = deviceBean3.getTypeName();
                                    if (typeName == null) {
                                        str3 = "";
                                    } else {
                                        str3 = typeName;
                                    }
                                    String mac4 = deviceBean3.getMac();
                                    if (zB) {
                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState7 = bluetoothConnectionState;
                                    if (zBooleanValue2) {
                                        bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState8 = bluetoothConnectionState2;
                                    if (deviceBean2 != null) {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    } else {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    }
                                    Integer num3 = deviceColor;
                                    if (deviceBean2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption3, str3, mac4, str2, null, null, bluetoothConnectionState7, bluetoothConnectionState8, str6, num3, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                    we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                    if (p162m9.k.f35923d.a().a()) {
                                        scanDeviceOldActivity2.startActivity(new Intent(scanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                    } else {
                                        int i16 = ReactNativeEarActivity.f29624e;
                                        F0.a.d0(scanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                    }
                                    scanDeviceOldActivity2.finish();
                                    break;
                                } while (!kotlin.jvm.internal.h.b(((DeviceBean) next2).getMac(), mac));
                                deviceBean2 = (DeviceBean) next2;
                                if (deviceBean2 != null) {
                                    name = deviceBean2.getName();
                                } else {
                                    name = deviceBean3.getName();
                                }
                                String str7 = name;
                                boolean requiresEncryption4 = deviceBean3.getRequiresEncryption();
                                typeName = deviceBean3.getTypeName();
                                if (typeName == null) {
                                    str3 = "";
                                } else {
                                    str3 = typeName;
                                }
                                String mac5 = deviceBean3.getMac();
                                if (zB) {
                                    bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                }
                                BluetoothConnectionState bluetoothConnectionState9 = bluetoothConnectionState;
                                if (zBooleanValue2) {
                                    bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                }
                                BluetoothConnectionState bluetoothConnectionState10 = bluetoothConnectionState2;
                                if (deviceBean2 != null) {
                                    deviceColor = deviceBean3.getDeviceColor();
                                } else {
                                    deviceColor = deviceBean3.getDeviceColor();
                                }
                                Integer num4 = deviceColor;
                                if (deviceBean2 != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption4, str3, mac5, str2, null, null, bluetoothConnectionState9, bluetoothConnectionState10, str7, num4, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                if (p162m9.k.f35923d.a().a()) {
                                    scanDeviceOldActivity2.startActivity(new Intent(scanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                } else {
                                    int i17 = ReactNativeEarActivity.f29624e;
                                    F0.a.d0(scanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                }
                                scanDeviceOldActivity2.finish();
                                break;
                        }
                        return mVar;
                    }
                });
            } else {
                final ScanDeviceOldActivity scanDeviceOldActivity2 = this.this$0;
                int i11 = ScanDeviceOldActivity.w;
                scanDeviceOldActivity2.getClass();
                String str2 = p128ja.k.f33531a;
                final int i12 = 0;
                p128ja.k.n(scanDeviceOldActivity2, deviceBean.getMac(), new Function1() { // from class: com.ugreen.iot.ui.dev.D
                    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
                    /* JADX WARN: Code duplicated, block: B:26:0x00af  */
                    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
                    /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
                    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
                    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
                    /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
                    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
                    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
                    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
                    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
                    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
                    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
                    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
                    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
                    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
                    /* JADX WARN: Code duplicated, block: B:66:0x01a8  */
                    /* JADX WARN: Code duplicated, block: B:78:0x00d0 A[SYNTHETIC] */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Object next;
                        ProductsBean productsBean;
                        String str3;
                        ArrayList arrayList;
                        Iterator it;
                        Object next2;
                        DeviceBean deviceBean2;
                        String name;
                        NativeInitialPropsData nativeInitialPropsData;
                        String typeName;
                        String str4;
                        BluetoothConnectionState bluetoothConnectionState;
                        BluetoothConnectionState bluetoothConnectionState2;
                        Integer deviceColor;
                        boolean z10;
                        String serialNo;
                        String productName;
                        String typeName2;
                        int i13 = i12;
                        kotlin.m mVar = kotlin.m.f33901a;
                        DeviceBean deviceBean3 = deviceBean;
                        ScanDeviceOldActivity scanDeviceOldActivity3 = scanDeviceOldActivity2;
                        switch (i13) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                int i14 = ScanDeviceOldActivity.w;
                                Intent intentN = scanDeviceOldActivity3.n();
                                intentN.putExtra("type", deviceBean3.getTypeName());
                                intentN.putExtra("name", deviceBean3.getName());
                                intentN.putExtra("address", deviceBean3.getMac());
                                intentN.putExtra("classicState", zBooleanValue ? EarphonesDeviceState.Connected.getValue() : EarphonesDeviceState.Disconnected.getValue());
                                intentN.putExtra("productType", deviceBean3.getType());
                                scanDeviceOldActivity3.startActivity(intentN);
                                scanDeviceOldActivity3.finish();
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                                int i15 = ScanDeviceOldActivity.w;
                                scanDeviceOldActivity3.getClass();
                                String mac = deviceBean3.getMac();
                                boolean zB = com.ugreen.iot.utils.c.b(deviceBean3);
                                MMKV mmkvI = AbstractC1141j.i(scanDeviceOldActivity3.f28352b.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                                String strJ = mmkvI.j(com.ugreen.common.g.f27659v, "");
                                Type type = new H().getType();
                                kotlin.jvm.internal.h.f(type, "getType(...)");
                                ArrayList arrayList2 = (ArrayList) new Gson().fromJson(strJ, type);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                Iterator it2 = arrayList2.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        productName = ((ProductsBean) next).getProductName();
                                        typeName2 = deviceBean3.getTypeName();
                                        if (typeName2 == null) {
                                            typeName2 = "";
                                        }
                                    } else {
                                        next = null;
                                    }
                                    productsBean = (ProductsBean) next;
                                    if (productsBean != null || (serialNo = productsBean.getSerialNo()) == null) {
                                        str3 = "";
                                    } else {
                                        str3 = serialNo;
                                    }
                                    arrayList = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new G().getType());
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    it = arrayList.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next2 = it.next();
                                        } else {
                                            next2 = null;
                                        }
                                        deviceBean2 = (DeviceBean) next2;
                                        if (deviceBean2 != null) {
                                            name = deviceBean2.getName();
                                        } else {
                                            name = deviceBean3.getName();
                                        }
                                        String str7 = name;
                                        boolean requiresEncryption4 = deviceBean3.getRequiresEncryption();
                                        typeName = deviceBean3.getTypeName();
                                        if (typeName == null) {
                                            str4 = "";
                                        } else {
                                            str4 = typeName;
                                        }
                                        String mac5 = deviceBean3.getMac();
                                        if (zB) {
                                            bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                        } else {
                                            bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                        }
                                        BluetoothConnectionState bluetoothConnectionState9 = bluetoothConnectionState;
                                        if (zBooleanValue2) {
                                            bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                        } else {
                                            bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                        }
                                        BluetoothConnectionState bluetoothConnectionState10 = bluetoothConnectionState2;
                                        if (deviceBean2 != null || (deviceColor = deviceBean2.getDeviceColor()) == null) {
                                            deviceColor = deviceBean3.getDeviceColor();
                                        }
                                        Integer num4 = deviceColor;
                                        if (deviceBean2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption4, str4, mac5, str3, null, null, bluetoothConnectionState9, bluetoothConnectionState10, str7, num4, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                        we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                        if (p162m9.k.f35923d.a().a()) {
                                            scanDeviceOldActivity3.startActivity(new Intent(scanDeviceOldActivity3, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                        } else {
                                            int i17 = ReactNativeEarActivity.f29624e;
                                            F0.a.d0(scanDeviceOldActivity3, nativeInitialPropsData, "earbuds");
                                        }
                                        scanDeviceOldActivity3.finish();
                                        break;
                                    } while (!kotlin.jvm.internal.h.b(((DeviceBean) next2).getMac(), mac));
                                    deviceBean2 = (DeviceBean) next2;
                                    if (deviceBean2 != null) {
                                        name = deviceBean2.getName();
                                    } else {
                                        name = deviceBean3.getName();
                                    }
                                    String str8 = name;
                                    boolean requiresEncryption5 = deviceBean3.getRequiresEncryption();
                                    typeName = deviceBean3.getTypeName();
                                    if (typeName == null) {
                                        str4 = "";
                                    } else {
                                        str4 = typeName;
                                    }
                                    String mac6 = deviceBean3.getMac();
                                    if (zB) {
                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState11 = bluetoothConnectionState;
                                    if (zBooleanValue2) {
                                        bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState12 = bluetoothConnectionState2;
                                    if (deviceBean2 != null) {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    } else {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    }
                                    Integer num5 = deviceColor;
                                    if (deviceBean2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption5, str4, mac6, str3, null, null, bluetoothConnectionState11, bluetoothConnectionState12, str8, num5, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                    we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                    if (p162m9.k.f35923d.a().a()) {
                                        scanDeviceOldActivity3.startActivity(new Intent(scanDeviceOldActivity3, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                    } else {
                                        int i18 = ReactNativeEarActivity.f29624e;
                                        F0.a.d0(scanDeviceOldActivity3, nativeInitialPropsData, "earbuds");
                                    }
                                    scanDeviceOldActivity3.finish();
                                    break;
                                } while (!kotlin.jvm.internal.h.b(productName, typeName2));
                                productsBean = (ProductsBean) next;
                                if (productsBean != null) {
                                    str3 = "";
                                } else {
                                    str3 = "";
                                }
                                arrayList = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new G().getType());
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                it = arrayList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                    } else {
                                        next2 = null;
                                    }
                                    deviceBean2 = (DeviceBean) next2;
                                    if (deviceBean2 != null) {
                                        name = deviceBean2.getName();
                                    } else {
                                        name = deviceBean3.getName();
                                    }
                                    String str9 = name;
                                    boolean requiresEncryption6 = deviceBean3.getRequiresEncryption();
                                    typeName = deviceBean3.getTypeName();
                                    if (typeName == null) {
                                        str4 = "";
                                    } else {
                                        str4 = typeName;
                                    }
                                    String mac7 = deviceBean3.getMac();
                                    if (zB) {
                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState13 = bluetoothConnectionState;
                                    if (zBooleanValue2) {
                                        bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    BluetoothConnectionState bluetoothConnectionState14 = bluetoothConnectionState2;
                                    if (deviceBean2 != null) {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    } else {
                                        deviceColor = deviceBean3.getDeviceColor();
                                    }
                                    Integer num6 = deviceColor;
                                    if (deviceBean2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption6, str4, mac7, str3, null, null, bluetoothConnectionState13, bluetoothConnectionState14, str9, num6, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                    we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                    if (p162m9.k.f35923d.a().a()) {
                                        scanDeviceOldActivity3.startActivity(new Intent(scanDeviceOldActivity3, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                    } else {
                                        int i19 = ReactNativeEarActivity.f29624e;
                                        F0.a.d0(scanDeviceOldActivity3, nativeInitialPropsData, "earbuds");
                                    }
                                    scanDeviceOldActivity3.finish();
                                    break;
                                } while (!kotlin.jvm.internal.h.b(((DeviceBean) next2).getMac(), mac));
                                deviceBean2 = (DeviceBean) next2;
                                if (deviceBean2 != null) {
                                    name = deviceBean2.getName();
                                } else {
                                    name = deviceBean3.getName();
                                }
                                String str10 = name;
                                boolean requiresEncryption7 = deviceBean3.getRequiresEncryption();
                                typeName = deviceBean3.getTypeName();
                                if (typeName == null) {
                                    str4 = "";
                                } else {
                                    str4 = typeName;
                                }
                                String mac8 = deviceBean3.getMac();
                                if (zB) {
                                    bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                }
                                BluetoothConnectionState bluetoothConnectionState15 = bluetoothConnectionState;
                                if (zBooleanValue2) {
                                    bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                }
                                BluetoothConnectionState bluetoothConnectionState16 = bluetoothConnectionState2;
                                if (deviceBean2 != null) {
                                    deviceColor = deviceBean3.getDeviceColor();
                                } else {
                                    deviceColor = deviceBean3.getDeviceColor();
                                }
                                Integer num7 = deviceColor;
                                if (deviceBean2 != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption7, str4, mac8, str3, null, null, bluetoothConnectionState15, bluetoothConnectionState16, str10, num7, z10, 48, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                if (p162m9.k.f35923d.a().a()) {
                                    scanDeviceOldActivity3.startActivity(new Intent(scanDeviceOldActivity3, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                } else {
                                    int i110 = ReactNativeEarActivity.f29624e;
                                    F0.a.d0(scanDeviceOldActivity3, nativeInitialPropsData, "earbuds");
                                }
                                scanDeviceOldActivity3.finish();
                                break;
                        }
                        return mVar;
                    }
                });
            }
        }
        return kotlin.m.f33901a;
    }
}
