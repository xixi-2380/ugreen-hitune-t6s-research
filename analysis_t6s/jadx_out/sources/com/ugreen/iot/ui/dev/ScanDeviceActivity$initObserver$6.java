package com.ugreen.iot.ui.dev;

import android.content.Intent;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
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
@Wb.c(c = "com.ugreen.iot.ui.dev.ScanDeviceActivity$initObserver$6", f = "ScanDeviceActivity.kt", l = {}, m = "invokeSuspend")
final class ScanDeviceActivity$initObserver$6 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScanDeviceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceActivity$initObserver$6(ScanDeviceActivity scanDeviceActivity, Continuation<? super ScanDeviceActivity$initObserver$6> continuation) {
        super(2, continuation);
        this.this$0 = scanDeviceActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScanDeviceActivity$initObserver$6 scanDeviceActivity$initObserver$6 = new ScanDeviceActivity$initObserver$6(this.this$0, continuation);
        scanDeviceActivity$initObserver$6.L$0 = obj;
        return scanDeviceActivity$initObserver$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B0 b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceActivity$initObserver$6) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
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
                final ScanDeviceActivity scanDeviceActivity = this.this$0;
                int i3 = ScanDeviceActivity.w;
                scanDeviceActivity.getClass();
                String str = p128ja.k.f33531a;
                final int i10 = 1;
                p128ja.k.n(scanDeviceActivity, deviceBean.getMac(), new Function1() { // from class: com.ugreen.iot.ui.dev.w
                    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
                    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
                    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
                    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
                    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
                    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
                    /* JADX WARN: Code duplicated, block: B:39:0x013c  */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Object next;
                        ProductsBean productsBean;
                        String str2;
                        NativeInitialPropsData nativeInitialPropsData;
                        String typeName;
                        String str3;
                        BluetoothConnectionState bluetoothConnectionState;
                        BluetoothConnectionState bluetoothConnectionState2;
                        String serialNo;
                        String productName;
                        String typeName2;
                        int i11 = i10;
                        kotlin.m mVar = kotlin.m.f33901a;
                        DeviceBean deviceBean2 = deviceBean;
                        ScanDeviceActivity scanDeviceActivity2 = scanDeviceActivity;
                        switch (i11) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                int i12 = ScanDeviceActivity.w;
                                Intent intentN = scanDeviceActivity2.n();
                                intentN.putExtra("type", deviceBean2.getTypeName());
                                intentN.putExtra("name", deviceBean2.getName());
                                intentN.putExtra("address", deviceBean2.getMac());
                                intentN.putExtra("classicState", zBooleanValue ? EarphonesDeviceState.Connected.getValue() : EarphonesDeviceState.Disconnected.getValue());
                                intentN.putExtra("productType", deviceBean2.getType());
                                scanDeviceActivity2.startActivity(intentN);
                                scanDeviceActivity2.finish();
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                                int i13 = ScanDeviceActivity.w;
                                scanDeviceActivity2.getClass();
                                boolean zB = com.ugreen.iot.utils.c.b(deviceBean2);
                                String strJ = AbstractC1141j.i(scanDeviceActivity2.f28352b.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27659v, "");
                                Type type = new z().getType();
                                kotlin.jvm.internal.h.f(type, "getType(...)");
                                ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Iterator it = arrayList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        productName = ((ProductsBean) next).getProductName();
                                        typeName2 = deviceBean2.getTypeName();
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
                                    boolean requiresEncryption = deviceBean2.getRequiresEncryption();
                                    typeName = deviceBean2.getTypeName();
                                    if (typeName == null) {
                                        str3 = "";
                                    } else {
                                        str3 = typeName;
                                    }
                                    String mac = deviceBean2.getMac();
                                    if (zB) {
                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    if (zBooleanValue2) {
                                        bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption, str3, mac, str2, null, null, bluetoothConnectionState, bluetoothConnectionState2, deviceBean2.getName(), deviceBean2.getDeviceColor(), false, 1072, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                    we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                    if (p162m9.k.f35923d.a().a()) {
                                        scanDeviceActivity2.startActivity(new Intent(scanDeviceActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                    } else {
                                        int i14 = ReactNativeEarActivity.f29624e;
                                        F0.a.d0(scanDeviceActivity2, nativeInitialPropsData, "earbuds");
                                    }
                                    scanDeviceActivity2.finish();
                                    break;
                                } while (!kotlin.jvm.internal.h.b(productName, typeName2));
                                productsBean = (ProductsBean) next;
                                if (productsBean != null) {
                                    str2 = "";
                                } else {
                                    str2 = "";
                                }
                                boolean requiresEncryption2 = deviceBean2.getRequiresEncryption();
                                typeName = deviceBean2.getTypeName();
                                if (typeName == null) {
                                    str3 = "";
                                } else {
                                    str3 = typeName;
                                }
                                String mac2 = deviceBean2.getMac();
                                if (zB) {
                                    bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                }
                                if (zBooleanValue2) {
                                    bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                }
                                nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption2, str3, mac2, str2, null, null, bluetoothConnectionState, bluetoothConnectionState2, deviceBean2.getName(), deviceBean2.getDeviceColor(), false, 1072, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                if (p162m9.k.f35923d.a().a()) {
                                    scanDeviceActivity2.startActivity(new Intent(scanDeviceActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                } else {
                                    int i15 = ReactNativeEarActivity.f29624e;
                                    F0.a.d0(scanDeviceActivity2, nativeInitialPropsData, "earbuds");
                                }
                                scanDeviceActivity2.finish();
                                break;
                        }
                        return mVar;
                    }
                });
            } else {
                final ScanDeviceActivity scanDeviceActivity2 = this.this$0;
                int i11 = ScanDeviceActivity.w;
                scanDeviceActivity2.getClass();
                String str2 = p128ja.k.f33531a;
                final int i12 = 0;
                p128ja.k.n(scanDeviceActivity2, deviceBean.getMac(), new Function1() { // from class: com.ugreen.iot.ui.dev.w
                    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
                    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
                    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
                    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
                    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
                    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
                    /* JADX WARN: Code duplicated, block: B:39:0x013c  */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Object next;
                        ProductsBean productsBean;
                        String str3;
                        NativeInitialPropsData nativeInitialPropsData;
                        String typeName;
                        String str4;
                        BluetoothConnectionState bluetoothConnectionState;
                        BluetoothConnectionState bluetoothConnectionState2;
                        String serialNo;
                        String productName;
                        String typeName2;
                        int i13 = i12;
                        kotlin.m mVar = kotlin.m.f33901a;
                        DeviceBean deviceBean2 = deviceBean;
                        ScanDeviceActivity scanDeviceActivity3 = scanDeviceActivity2;
                        switch (i13) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                int i14 = ScanDeviceActivity.w;
                                Intent intentN = scanDeviceActivity3.n();
                                intentN.putExtra("type", deviceBean2.getTypeName());
                                intentN.putExtra("name", deviceBean2.getName());
                                intentN.putExtra("address", deviceBean2.getMac());
                                intentN.putExtra("classicState", zBooleanValue ? EarphonesDeviceState.Connected.getValue() : EarphonesDeviceState.Disconnected.getValue());
                                intentN.putExtra("productType", deviceBean2.getType());
                                scanDeviceActivity3.startActivity(intentN);
                                scanDeviceActivity3.finish();
                                break;
                            default:
                                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                                int i15 = ScanDeviceActivity.w;
                                scanDeviceActivity3.getClass();
                                boolean zB = com.ugreen.iot.utils.c.b(deviceBean2);
                                String strJ = AbstractC1141j.i(scanDeviceActivity3.f28352b.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27659v, "");
                                Type type = new z().getType();
                                kotlin.jvm.internal.h.f(type, "getType(...)");
                                ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Iterator it = arrayList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        productName = ((ProductsBean) next).getProductName();
                                        typeName2 = deviceBean2.getTypeName();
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
                                    boolean requiresEncryption2 = deviceBean2.getRequiresEncryption();
                                    typeName = deviceBean2.getTypeName();
                                    if (typeName == null) {
                                        str4 = "";
                                    } else {
                                        str4 = typeName;
                                    }
                                    String mac2 = deviceBean2.getMac();
                                    if (zB) {
                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    if (zBooleanValue2) {
                                        bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                    } else {
                                        bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                    }
                                    nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption2, str4, mac2, str3, null, null, bluetoothConnectionState, bluetoothConnectionState2, deviceBean2.getName(), deviceBean2.getDeviceColor(), false, 1072, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                    we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                    if (p162m9.k.f35923d.a().a()) {
                                        scanDeviceActivity3.startActivity(new Intent(scanDeviceActivity3, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                    } else {
                                        int i16 = ReactNativeEarActivity.f29624e;
                                        F0.a.d0(scanDeviceActivity3, nativeInitialPropsData, "earbuds");
                                    }
                                    scanDeviceActivity3.finish();
                                    break;
                                } while (!kotlin.jvm.internal.h.b(productName, typeName2));
                                productsBean = (ProductsBean) next;
                                if (productsBean != null) {
                                    str3 = "";
                                } else {
                                    str3 = "";
                                }
                                boolean requiresEncryption3 = deviceBean2.getRequiresEncryption();
                                typeName = deviceBean2.getTypeName();
                                if (typeName == null) {
                                    str4 = "";
                                } else {
                                    str4 = typeName;
                                }
                                String mac3 = deviceBean2.getMac();
                                if (zB) {
                                    bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                }
                                if (zBooleanValue2) {
                                    bluetoothConnectionState2 = BluetoothConnectionState.CONNECTED;
                                } else {
                                    bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
                                }
                                nativeInitialPropsData = new NativeInitialPropsData(null, new DeviceInitInfoData(requiresEncryption3, str4, mac3, str3, null, null, bluetoothConnectionState, bluetoothConnectionState2, deviceBean2.getName(), deviceBean2.getDeviceColor(), false, 1072, null), new UserInitInfoData(false, !Q3.l.H(), !kotlin.text.q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "auto"), null, 9, null);
                                we.d.b().e(new com.ugreen.common.c("GO_TO_RN_ACTIVITY", null, 6));
                                if (p162m9.k.f35923d.a().a()) {
                                    scanDeviceActivity3.startActivity(new Intent(scanDeviceActivity3, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                } else {
                                    int i17 = ReactNativeEarActivity.f29624e;
                                    F0.a.d0(scanDeviceActivity3, nativeInitialPropsData, "earbuds");
                                }
                                scanDeviceActivity3.finish();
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
