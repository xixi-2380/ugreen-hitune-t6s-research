package com.ugreen.iot.ui.dev;

import F9.C0212o;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.p011lifecycle.C0963v;
import androidx.recyclerview.widget.AbstractC1004s0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.commonui.view.CommonBtnView;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.EarphonesDeviceState;
import com.ugreen.data.ProductsBean;
import com.ugreen.iot.R;
import com.ugreen.iot.base.CommonFragmentActivity;
import com.ugreen.iot.data.ManualScanStatus;
import com.ugreen.iot.device.FirstDeviceAddCoordinator;
import com.ugreen.iot.ui.permission.BleBlockReason;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import com.ugreen.rnmodule.ear.model.DeviceInitInfoData;
import com.ugreen.rnmodule.ear.model.NativeInitialPropsData;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import com.ugreen.rnmodule.rn.ReactNativeEarActivity;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.webview.BuildConfig;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1574m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ManualScanDeviceOldActivity f28550b;

    public /* synthetic */ C1574m(ManualScanDeviceOldActivity manualScanDeviceOldActivity, int i3) {
        this.f28549a = i3;
        this.f28550b = manualScanDeviceOldActivity;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC1004s0 layoutManager;
        View viewFindSnapView;
        final DeviceBean deviceBean;
        int i3 = this.f28549a;
        final int i10 = 0;
        final int i11 = 1;
        kotlin.m mVar = kotlin.m.f33901a;
        final ManualScanDeviceOldActivity manualScanDeviceOldActivity = this.f28550b;
        switch (i3) {
            case 0:
                ManualScanStatus manualScanStatus = (ManualScanStatus) obj;
                if (!manualScanDeviceOldActivity.w) {
                    int i12 = manualScanStatus == null ? -1 : p.f28555a[manualScanStatus.ordinal()];
                    if (i12 == 1) {
                        manualScanDeviceOldActivity.R();
                    } else if (i12 == 2) {
                        com.ugreen.iot.ui.permission.f fVar = manualScanDeviceOldActivity.f28502v;
                        if (fVar == null) {
                            kotlin.jvm.internal.h.n("blePermissionController");
                            throw null;
                        }
                        if (fVar.i().b() == null) {
                            List list = (List) manualScanDeviceOldActivity.K().f29285i.d();
                            if (list == null) {
                                list = EmptyList.INSTANCE;
                            }
                            int size = list.size();
                            if (size == 0) {
                                manualScanDeviceOldActivity.L();
                                ((C0212o) manualScanDeviceOldActivity.B()).c.setVisibility(8);
                                Boolean bool = (Boolean) manualScanDeviceOldActivity.J().f29238b.b("key_is_apply_config");
                                if (bool != null ? bool.booleanValue() : false) {
                                    manualScanDeviceOldActivity.O("");
                                    ((C0212o) manualScanDeviceOldActivity.B()).f1982g.setVisibility(8);
                                    com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).f1985l, false);
                                    ((C0212o) manualScanDeviceOldActivity.B()).f1981f.setVisibility(0);
                                } else {
                                    String string = manualScanDeviceOldActivity.getString(R.string.scan_manual_not_found_device);
                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                    manualScanDeviceOldActivity.O(string);
                                    String string2 = manualScanDeviceOldActivity.getString(R.string.scan_dev_empty_tip_old);
                                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                                    manualScanDeviceOldActivity.P(string2, false, null);
                                    com.ugreen.iot.base.t.d(((C0212o) manualScanDeviceOldActivity.B()).f1985l, true);
                                    ((C0212o) manualScanDeviceOldActivity.B()).f1981f.setVisibility(8);
                                }
                                ((FrameLayout) ((C0212o) manualScanDeviceOldActivity.B()).f1983h.f1384b).setVisibility(8);
                            } else {
                                String string3 = manualScanDeviceOldActivity.getString(R.string.scan_device_found_count, Integer.valueOf(size));
                                kotlin.jvm.internal.h.f(string3, "getString(...)");
                                manualScanDeviceOldActivity.O(string3);
                                String string4 = manualScanDeviceOldActivity.getString(R.string.scan_device_rescan);
                                kotlin.jvm.internal.h.f(string4, "getString(...)");
                                manualScanDeviceOldActivity.P(string4, true, new ManualScanDeviceOldActivity$showScanFinishedState$1(manualScanDeviceOldActivity));
                                manualScanDeviceOldActivity.T(size);
                            }
                        }
                    } else if (i12 == 3) {
                        com.ugreen.iot.ui.permission.f fVar2 = manualScanDeviceOldActivity.f28502v;
                        if (fVar2 == null) {
                            kotlin.jvm.internal.h.n("blePermissionController");
                            throw null;
                        }
                        fVar2.i();
                    } else if (i12 == 4) {
                        com.ugreen.iot.ui.permission.f fVar3 = manualScanDeviceOldActivity.f28502v;
                        if (fVar3 == null) {
                            kotlin.jvm.internal.h.n("blePermissionController");
                            throw null;
                        }
                        fVar3.i();
                    } else {
                        if (i12 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        manualScanDeviceOldActivity.R();
                    }
                }
                return mVar;
            case 1:
                UButton it = (UButton) obj;
                int i13 = ManualScanDeviceOldActivity.f28493A;
                kotlin.jvm.internal.h.g(it, "it");
                if (((C0212o) manualScanDeviceOldActivity.B()).f1984i.getScrollState() == 0 && (layoutManager = ((C0212o) manualScanDeviceOldActivity.B()).f1984i.getLayoutManager()) != null && (viewFindSnapView = ((H9.f) manualScanDeviceOldActivity.f28498r.getValue()).findSnapView(layoutManager)) != null) {
                    int position = layoutManager.getPosition(viewFindSnapView);
                    ArrayList arrayList = (ArrayList) manualScanDeviceOldActivity.K().f29285i.d();
                    if (arrayList != null && (deviceBean = (DeviceBean) kotlin.collections.s.F0(position, arrayList)) != null) {
                        String typeName = deviceBean.getTypeName();
                        ?? r3 = com.ugreen.common.a.f27543d;
                        if (!r3.containsKey(typeName)) {
                            C0963v c0963vH = androidx.p011lifecycle.A.h(manualScanDeviceOldActivity);
                            Zc.e eVar = kotlinx.coroutines.L.f35054a;
                            kotlinx.coroutines.D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new ManualScanDeviceOldActivity$showAppUpgradeDialog$1(manualScanDeviceOldActivity, null), 2);
                        } else if (r3.containsKey(typeName)) {
                            manualScanDeviceOldActivity.K();
                            FirstDeviceAddCoordinator.a(deviceBean, true);
                            if (kotlin.collections.s.x0(deviceBean.getTypeName(), com.ugreen.common.a.f27547h)) {
                                String str = p128ja.k.f33531a;
                                p128ja.k.n(manualScanDeviceOldActivity, deviceBean.getMac(), new Function1() { // from class: com.ugreen.iot.ui.dev.n
                                    /* JADX WARN: Code duplicated, block: B:29:0x00db  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x00f9  */
                                    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
                                    /* JADX WARN: Code duplicated, block: B:42:0x011f  */
                                    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
                                    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
                                    /* JADX WARN: Code duplicated, block: B:48:0x013b  */
                                    /* JADX WARN: Code duplicated, block: B:51:0x0142  */
                                    /* JADX WARN: Code duplicated, block: B:53:0x0147  */
                                    /* JADX WARN: Code duplicated, block: B:55:0x014c  */
                                    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
                                    /* JADX WARN: Code duplicated, block: B:59:0x0156  */
                                    /* JADX WARN: Code duplicated, block: B:63:0x0160  */
                                    /* JADX WARN: Code duplicated, block: B:66:0x0169  */
                                    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
                                    /* JADX WARN: Code duplicated, block: B:71:0x01cc  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x01f2  */
                                    /* JADX WARN: Code duplicated, block: B:78:0x011a A[SYNTHETIC] */
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        Object next;
                                        ProductsBean productsBean;
                                        String str2;
                                        ArrayList arrayList2;
                                        Iterator it2;
                                        Object next2;
                                        DeviceBean deviceBean2;
                                        String name;
                                        NativeInitialPropsData nativeInitialPropsData;
                                        String typeName2;
                                        String str3;
                                        BluetoothConnectionState bluetoothConnectionState;
                                        BluetoothConnectionState bluetoothConnectionState2;
                                        Integer deviceColor;
                                        boolean z10;
                                        String serialNo;
                                        String productName;
                                        String typeName3;
                                        int i14 = i10;
                                        kotlin.m mVar2 = kotlin.m.f33901a;
                                        DeviceBean deviceBean3 = deviceBean;
                                        ManualScanDeviceOldActivity manualScanDeviceOldActivity2 = manualScanDeviceOldActivity;
                                        switch (i14) {
                                            case 0:
                                                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                                int i15 = ManualScanDeviceOldActivity.f28493A;
                                                String mac = deviceBean3.getMac();
                                                boolean zB = com.ugreen.iot.utils.c.b(deviceBean3);
                                                MMKV mmkvI = AbstractC1141j.i(manualScanDeviceOldActivity2.f28352b.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                                                String strJ = mmkvI.j(com.ugreen.common.g.f27659v, "");
                                                Type type = new s().getType();
                                                kotlin.jvm.internal.h.f(type, "getType(...)");
                                                ArrayList arrayList3 = (ArrayList) new Gson().fromJson(strJ, type);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                Iterator it3 = arrayList3.iterator();
                                                do {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        productName = ((ProductsBean) next).getProductName();
                                                        typeName3 = deviceBean3.getTypeName();
                                                        if (typeName3 == null) {
                                                            typeName3 = "";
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
                                                    arrayList2 = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new r().getType());
                                                    if (arrayList2 == null) {
                                                        arrayList2 = new ArrayList();
                                                    }
                                                    it2 = arrayList2.iterator();
                                                    do {
                                                        if (it2.hasNext()) {
                                                            next2 = it2.next();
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
                                                        typeName2 = deviceBean3.getTypeName();
                                                        if (typeName2 == null) {
                                                            str3 = "";
                                                        } else {
                                                            str3 = typeName2;
                                                        }
                                                        String mac2 = deviceBean3.getMac();
                                                        if (zB) {
                                                            bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                        } else {
                                                            bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                        }
                                                        BluetoothConnectionState bluetoothConnectionState3 = bluetoothConnectionState;
                                                        if (zBooleanValue) {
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
                                                            manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                        } else {
                                                            int i16 = ReactNativeEarActivity.f29624e;
                                                            F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                        }
                                                        manualScanDeviceOldActivity2.finish();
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
                                                    typeName2 = deviceBean3.getTypeName();
                                                    if (typeName2 == null) {
                                                        str3 = "";
                                                    } else {
                                                        str3 = typeName2;
                                                    }
                                                    String mac3 = deviceBean3.getMac();
                                                    if (zB) {
                                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                    } else {
                                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                    }
                                                    BluetoothConnectionState bluetoothConnectionState5 = bluetoothConnectionState;
                                                    if (zBooleanValue) {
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
                                                        manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                    } else {
                                                        int i17 = ReactNativeEarActivity.f29624e;
                                                        F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                    }
                                                    manualScanDeviceOldActivity2.finish();
                                                    break;
                                                } while (!kotlin.jvm.internal.h.b(productName, typeName3));
                                                productsBean = (ProductsBean) next;
                                                if (productsBean != null) {
                                                    str2 = "";
                                                } else {
                                                    str2 = "";
                                                }
                                                arrayList2 = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new r().getType());
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                it2 = arrayList2.iterator();
                                                do {
                                                    if (it2.hasNext()) {
                                                        next2 = it2.next();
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
                                                    typeName2 = deviceBean3.getTypeName();
                                                    if (typeName2 == null) {
                                                        str3 = "";
                                                    } else {
                                                        str3 = typeName2;
                                                    }
                                                    String mac4 = deviceBean3.getMac();
                                                    if (zB) {
                                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                    } else {
                                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                    }
                                                    BluetoothConnectionState bluetoothConnectionState7 = bluetoothConnectionState;
                                                    if (zBooleanValue) {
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
                                                        manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                    } else {
                                                        int i18 = ReactNativeEarActivity.f29624e;
                                                        F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                    }
                                                    manualScanDeviceOldActivity2.finish();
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
                                                typeName2 = deviceBean3.getTypeName();
                                                if (typeName2 == null) {
                                                    str3 = "";
                                                } else {
                                                    str3 = typeName2;
                                                }
                                                String mac5 = deviceBean3.getMac();
                                                if (zB) {
                                                    bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                } else {
                                                    bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                }
                                                BluetoothConnectionState bluetoothConnectionState9 = bluetoothConnectionState;
                                                if (zBooleanValue) {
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
                                                    manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                } else {
                                                    int i19 = ReactNativeEarActivity.f29624e;
                                                    F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                }
                                                manualScanDeviceOldActivity2.finish();
                                                break;
                                            default:
                                                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                                                int i20 = ManualScanDeviceOldActivity.f28493A;
                                                Intent intentN = manualScanDeviceOldActivity2.n();
                                                intentN.putExtra("type", deviceBean3.getTypeName());
                                                intentN.putExtra("name", deviceBean3.getName());
                                                intentN.putExtra("address", deviceBean3.getMac());
                                                intentN.putExtra("classicState", zBooleanValue2 ? EarphonesDeviceState.Connected.getValue() : EarphonesDeviceState.Disconnected.getValue());
                                                intentN.putExtra("productType", deviceBean3.getType());
                                                manualScanDeviceOldActivity2.startActivity(intentN);
                                                manualScanDeviceOldActivity2.finish();
                                                break;
                                        }
                                        return mVar2;
                                    }
                                });
                            } else {
                                String str2 = p128ja.k.f33531a;
                                p128ja.k.n(manualScanDeviceOldActivity, deviceBean.getMac(), new Function1() { // from class: com.ugreen.iot.ui.dev.n
                                    /* JADX WARN: Code duplicated, block: B:29:0x00db  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x00f9  */
                                    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
                                    /* JADX WARN: Code duplicated, block: B:42:0x011f  */
                                    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
                                    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
                                    /* JADX WARN: Code duplicated, block: B:48:0x013b  */
                                    /* JADX WARN: Code duplicated, block: B:51:0x0142  */
                                    /* JADX WARN: Code duplicated, block: B:53:0x0147  */
                                    /* JADX WARN: Code duplicated, block: B:55:0x014c  */
                                    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
                                    /* JADX WARN: Code duplicated, block: B:59:0x0156  */
                                    /* JADX WARN: Code duplicated, block: B:63:0x0160  */
                                    /* JADX WARN: Code duplicated, block: B:66:0x0169  */
                                    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
                                    /* JADX WARN: Code duplicated, block: B:71:0x01cc  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x01f2  */
                                    /* JADX WARN: Code duplicated, block: B:78:0x011a A[SYNTHETIC] */
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        Object next;
                                        ProductsBean productsBean;
                                        String str3;
                                        ArrayList arrayList2;
                                        Iterator it2;
                                        Object next2;
                                        DeviceBean deviceBean2;
                                        String name;
                                        NativeInitialPropsData nativeInitialPropsData;
                                        String typeName2;
                                        String str4;
                                        BluetoothConnectionState bluetoothConnectionState;
                                        BluetoothConnectionState bluetoothConnectionState2;
                                        Integer deviceColor;
                                        boolean z10;
                                        String serialNo;
                                        String productName;
                                        String typeName3;
                                        int i14 = i11;
                                        kotlin.m mVar2 = kotlin.m.f33901a;
                                        DeviceBean deviceBean3 = deviceBean;
                                        ManualScanDeviceOldActivity manualScanDeviceOldActivity2 = manualScanDeviceOldActivity;
                                        switch (i14) {
                                            case 0:
                                                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                                int i15 = ManualScanDeviceOldActivity.f28493A;
                                                String mac = deviceBean3.getMac();
                                                boolean zB = com.ugreen.iot.utils.c.b(deviceBean3);
                                                MMKV mmkvI = AbstractC1141j.i(manualScanDeviceOldActivity2.f28352b.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                                                String strJ = mmkvI.j(com.ugreen.common.g.f27659v, "");
                                                Type type = new s().getType();
                                                kotlin.jvm.internal.h.f(type, "getType(...)");
                                                ArrayList arrayList3 = (ArrayList) new Gson().fromJson(strJ, type);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                Iterator it3 = arrayList3.iterator();
                                                do {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        productName = ((ProductsBean) next).getProductName();
                                                        typeName3 = deviceBean3.getTypeName();
                                                        if (typeName3 == null) {
                                                            typeName3 = "";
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
                                                    arrayList2 = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new r().getType());
                                                    if (arrayList2 == null) {
                                                        arrayList2 = new ArrayList();
                                                    }
                                                    it2 = arrayList2.iterator();
                                                    do {
                                                        if (it2.hasNext()) {
                                                            next2 = it2.next();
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
                                                        typeName2 = deviceBean3.getTypeName();
                                                        if (typeName2 == null) {
                                                            str4 = "";
                                                        } else {
                                                            str4 = typeName2;
                                                        }
                                                        String mac5 = deviceBean3.getMac();
                                                        if (zB) {
                                                            bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                        } else {
                                                            bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                        }
                                                        BluetoothConnectionState bluetoothConnectionState9 = bluetoothConnectionState;
                                                        if (zBooleanValue) {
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
                                                            manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                        } else {
                                                            int i19 = ReactNativeEarActivity.f29624e;
                                                            F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                        }
                                                        manualScanDeviceOldActivity2.finish();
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
                                                    typeName2 = deviceBean3.getTypeName();
                                                    if (typeName2 == null) {
                                                        str4 = "";
                                                    } else {
                                                        str4 = typeName2;
                                                    }
                                                    String mac6 = deviceBean3.getMac();
                                                    if (zB) {
                                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                    } else {
                                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                    }
                                                    BluetoothConnectionState bluetoothConnectionState11 = bluetoothConnectionState;
                                                    if (zBooleanValue) {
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
                                                        manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                    } else {
                                                        int i110 = ReactNativeEarActivity.f29624e;
                                                        F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                    }
                                                    manualScanDeviceOldActivity2.finish();
                                                    break;
                                                } while (!kotlin.jvm.internal.h.b(productName, typeName3));
                                                productsBean = (ProductsBean) next;
                                                if (productsBean != null) {
                                                    str3 = "";
                                                } else {
                                                    str3 = "";
                                                }
                                                arrayList2 = (ArrayList) new Gson().fromJson(mmkvI.j(com.ugreen.common.g.f27661z, ""), new r().getType());
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                it2 = arrayList2.iterator();
                                                do {
                                                    if (it2.hasNext()) {
                                                        next2 = it2.next();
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
                                                    typeName2 = deviceBean3.getTypeName();
                                                    if (typeName2 == null) {
                                                        str4 = "";
                                                    } else {
                                                        str4 = typeName2;
                                                    }
                                                    String mac7 = deviceBean3.getMac();
                                                    if (zB) {
                                                        bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                    } else {
                                                        bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                    }
                                                    BluetoothConnectionState bluetoothConnectionState13 = bluetoothConnectionState;
                                                    if (zBooleanValue) {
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
                                                        manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                    } else {
                                                        int i111 = ReactNativeEarActivity.f29624e;
                                                        F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                    }
                                                    manualScanDeviceOldActivity2.finish();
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
                                                typeName2 = deviceBean3.getTypeName();
                                                if (typeName2 == null) {
                                                    str4 = "";
                                                } else {
                                                    str4 = typeName2;
                                                }
                                                String mac8 = deviceBean3.getMac();
                                                if (zB) {
                                                    bluetoothConnectionState = BluetoothConnectionState.CONNECTED;
                                                } else {
                                                    bluetoothConnectionState = BluetoothConnectionState.DISCONNECTED;
                                                }
                                                BluetoothConnectionState bluetoothConnectionState15 = bluetoothConnectionState;
                                                if (zBooleanValue) {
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
                                                    manualScanDeviceOldActivity2.startActivity(new Intent(manualScanDeviceOldActivity2, (Class<?>) CommonFragmentActivity.class).putExtra("bundle", com.bumptech.glide.c.d(new Pair("fragmentClazzName", com.ugreen.iot.ui.fragment.datamanager.p.class.getName()))));
                                                } else {
                                                    int i112 = ReactNativeEarActivity.f29624e;
                                                    F0.a.d0(manualScanDeviceOldActivity2, nativeInitialPropsData, "earbuds");
                                                }
                                                manualScanDeviceOldActivity2.finish();
                                                break;
                                            default:
                                                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                                                int i20 = ManualScanDeviceOldActivity.f28493A;
                                                Intent intentN = manualScanDeviceOldActivity2.n();
                                                intentN.putExtra("type", deviceBean3.getTypeName());
                                                intentN.putExtra("name", deviceBean3.getName());
                                                intentN.putExtra("address", deviceBean3.getMac());
                                                intentN.putExtra("classicState", zBooleanValue2 ? EarphonesDeviceState.Connected.getValue() : EarphonesDeviceState.Disconnected.getValue());
                                                intentN.putExtra("productType", deviceBean3.getType());
                                                manualScanDeviceOldActivity2.startActivity(intentN);
                                                manualScanDeviceOldActivity2.finish();
                                                break;
                                        }
                                        return mVar2;
                                    }
                                });
                            }
                            manualScanDeviceOldActivity.finish();
                        } else {
                            C0963v c0963vH2 = androidx.p011lifecycle.A.h(manualScanDeviceOldActivity);
                            Zc.e eVar2 = kotlinx.coroutines.L.f35054a;
                            kotlinx.coroutines.D.A(c0963vH2, kotlinx.coroutines.internal.m.f35302a, null, new ManualScanDeviceOldActivity$showAppUpgradeDialog$1(manualScanDeviceOldActivity, null), 2);
                        }
                    }
                }
                return mVar;
            case 2:
                return ManualScanDeviceOldActivity$showAppUpgradeDialog$1.invokeSuspend$lambda$1(manualScanDeviceOldActivity, (C1713l) obj);
            case 3:
                ArrayList arrayList2 = (ArrayList) obj;
                manualScanDeviceOldActivity.f28497q.d(arrayList2);
                com.ugreen.iot.ui.permission.g gVar = manualScanDeviceOldActivity.f28501u;
                if (gVar != null && gVar.b() == null && manualScanDeviceOldActivity.K().f29282f.d() == ManualScanStatus.SCANNING) {
                    manualScanDeviceOldActivity.M(arrayList2.size());
                }
                return mVar;
            case 4:
                CommonBtnView it2 = (CommonBtnView) obj;
                int i14 = ManualScanDeviceOldActivity.f28493A;
                kotlin.jvm.internal.h.g(it2, "it");
                Intent intent = new Intent(manualScanDeviceOldActivity, (Class<?>) UserWebViewActivity.class);
                intent.putExtra("type", 11);
                intent.putExtra("countryId", "");
                intent.putExtra("title", "");
                manualScanDeviceOldActivity.startActivity(intent);
                return mVar;
            default:
                BleBlockReason bleBlockReason = (BleBlockReason) obj;
                int i15 = ManualScanDeviceOldActivity.f28493A;
                manualScanDeviceOldActivity.J().f29238b.d(bleBlockReason != null ? bleBlockReason.name() : null, "key_last_dialog_reason");
                return mVar;
        }
    }
}
