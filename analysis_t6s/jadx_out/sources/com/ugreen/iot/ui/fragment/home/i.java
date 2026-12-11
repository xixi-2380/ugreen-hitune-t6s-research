package com.ugreen.iot.ui.fragment.home;

import F9.F;
import android.os.Bundle;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.GetUserInfo;
import com.ugreen.data.HttpResult;
import com.ugreen.data.UserInfo;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1547k;
import com.ugreen.iot.device.FirstDeviceAddCoordinator;
import com.ugreen.iot.viewModel.B;
import com.ugreen.iot.viewModel.T;
import com.ugreen.uikit.dialog.C1713l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28761b;

    public /* synthetic */ i(Object obj, int i3) {
        this.f28760a = i3;
        this.f28761b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set setS;
        UserInfo userExtDto;
        UserInfo userExtDto2;
        int i3 = this.f28760a;
        int i10 = 2;
        int i11 = 1;
        String pic = null;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj2 = this.f28761b;
        switch (i3) {
            case 0:
                DevicesFragment devicesFragment = (DevicesFragment) obj2;
                DeviceBean deviceBean = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(deviceBean, "deviceBean");
                if (devicesFragment.w().i()) {
                    devicesFragment.H(deviceBean);
                } else {
                    MMKV mmkv = com.ugreen.common.utils.n.f27696a;
                    M mRequireActivity = devicesFragment.requireActivity();
                    kotlin.jvm.internal.h.f(mRequireActivity, "requireActivity(...)");
                    if (!com.ugreen.common.utils.n.d(mRequireActivity)) {
                        D.A(A.h(devicesFragment), null, null, new DevicesFragment$showRequestBluetoothPermission$1(devicesFragment, 0, deviceBean, null), 3);
                    } else if (kotlin.collections.s.x0(deviceBean.getTypeName(), com.ugreen.common.a.f27547h)) {
                        devicesFragment.C(deviceBean);
                    } else {
                        devicesFragment.A(deviceBean);
                    }
                }
                return mVar;
            case 1:
                DevicesFragment devicesFragment2 = (DevicesFragment) obj2;
                DeviceBean deviceBean2 = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(deviceBean2, "deviceBean");
                MMKV mmkv2 = com.ugreen.common.utils.n.f27696a;
                M mRequireActivity2 = devicesFragment2.requireActivity();
                kotlin.jvm.internal.h.f(mRequireActivity2, "requireActivity(...)");
                if (com.ugreen.common.utils.n.d(mRequireActivity2)) {
                    String name = deviceBean2.getName();
                    Integer state = kotlin.jvm.internal.h.b(deviceBean2.getConnectState(), Boolean.TRUE) ? deviceBean2.getState() : 0;
                    com.ugreen.iot.ui.dialog.q qVar = new com.ugreen.iot.ui.dialog.q();
                    Bundle bundle = new Bundle();
                    bundle.putString("name", name);
                    bundle.putInt("state", state != null ? state.intValue() : 0);
                    qVar.setArguments(bundle);
                    qVar.f28640f = new h(devicesFragment2, deviceBean2, i11);
                    qVar.f28639e = new h(devicesFragment2, deviceBean2);
                    qVar.f28638d = new h(devicesFragment2, deviceBean2, 6);
                    qVar.show(devicesFragment2.requireActivity().getSupportFragmentManager(), "DealDevDialog");
                } else {
                    D.A(A.h(devicesFragment2), null, null, new DevicesFragment$showRequestBluetoothPermission$1(devicesFragment2, 1, deviceBean2, null), 3);
                }
                return Boolean.TRUE;
            case 2:
                DevicesFragment devicesFragment3 = (DevicesFragment) obj2;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) obj;
                p015b1.a aVar = devicesFragment3.f28679b;
                kotlin.jvm.internal.h.d(aVar);
                ((F) aVar).f1806i.setText(devicesFragment3.getString(R.string.devices_name, Integer.valueOf(copyOnWriteArrayList != null ? copyOnWriteArrayList.size() : 0)));
                com.ugreen.iot.viewModel.F fV = devicesFragment3.v();
                List devices = copyOnWriteArrayList != null ? kotlin.collections.s.e1(copyOnWriteArrayList) : null;
                if (devices == null) {
                    devices = EmptyList.INSTANCE;
                }
                kotlin.jvm.internal.h.g(devices, "devices");
                kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.m.W(kotlin.collections.s.u0(devices), new B(i10)));
                if (fVar.hasNext()) {
                    Object next = fVar.next();
                    if (fVar.hasNext()) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        linkedHashSet.add(next);
                        while (fVar.hasNext()) {
                            linkedHashSet.add(fVar.next());
                        }
                        setS = linkedHashSet;
                    } else {
                        setS = ve.a.S(next);
                    }
                } else {
                    setS = EmptySet.INSTANCE;
                }
                fV.j = setS;
                fV.k = true;
                fV.k();
                devicesFragment3.M();
                D.A(A.h(devicesFragment3), null, null, new DevicesFragment$initObserver$6$1(copyOnWriteArrayList, devicesFragment3, null), 3);
                return mVar;
            case 3:
                DevicesFragment devicesFragment4 = (DevicesFragment) obj2;
                DeviceBean device = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(device, "device");
                devicesFragment4.f28740r = false;
                devicesFragment4.v().l();
                if (com.ugreen.common.a.f27543d.containsKey(device.getTypeName())) {
                    FirstDeviceAddCoordinator.a(device, false);
                    if (kotlin.collections.s.x0(device.getTypeName(), com.ugreen.common.a.f27547h)) {
                        devicesFragment4.C(device);
                    } else {
                        devicesFragment4.A(device);
                    }
                } else {
                    C0963v c0963vH = A.h(devicesFragment4);
                    Zc.e eVar = L.f35054a;
                    D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new DevicesFragment$showNearbyDeviceAppUpgradeDialog$1(devicesFragment4, null), 2);
                }
                return mVar;
            case 4:
                return DevicesFragment$showNearbyDeviceAppUpgradeDialog$1.invokeSuspend$lambda$2((DevicesFragment) obj2, (C1713l) obj);
            case 5:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((DevicesFragment) obj2).x().f29159C.i(bool);
                return mVar;
            case 6:
                DeviceBean it = (DeviceBean) obj;
                kotlin.jvm.internal.h.g(it, "it");
                ((DevicesFragment) obj2).o("功能开发中...");
                return mVar;
            case 7:
                DevicesFragment devicesFragment5 = (DevicesFragment) obj2;
                if (((Integer) obj).intValue() == 0) {
                    T tX = devicesFragment5.x();
                    CopyOnWriteArrayList copyOnWriteArrayList2 = tX.k;
                    Iterator it2 = copyOnWriteArrayList2.iterator();
                    kotlin.jvm.internal.h.f(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        DeviceBean deviceBean3 = (DeviceBean) it2.next();
                        deviceBean3.setState(0);
                        deviceBean3.setConnectState(Boolean.FALSE);
                    }
                    tX.f29167i.h(copyOnWriteArrayList2);
                }
                devicesFragment5.M();
                return mVar;
            case 8:
                C1547k action = (C1547k) obj;
                kotlin.jvm.internal.h.g(action, "action");
                action.f28304d.invoke();
                ((DevicesFragment) obj2).D();
                return mVar;
            case 9:
                DevicesFragment devicesFragment6 = (DevicesFragment) obj2;
                List items = (List) obj;
                kotlin.jvm.internal.h.g(items, "items");
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : items) {
                    if (obj3 instanceof DeviceBean) {
                        arrayList.add(obj3);
                    }
                }
                devicesFragment6.x().G(arrayList);
                return mVar;
            case 10:
                DevicesFragment devicesFragment7 = (DevicesFragment) obj2;
                com.ugreen.iot.ui.map.a aVar2 = (com.ugreen.iot.ui.map.a) obj;
                if (devicesFragment7.isAdded() && aVar2 != null) {
                    String str = aVar2.f28802f;
                    if (str == null || kotlin.text.q.N0(str)) {
                        str = null;
                    }
                    String str2 = aVar2.f28803g;
                    if (str2 == null || kotlin.text.q.N0(str2)) {
                        str2 = null;
                    }
                    String str3 = aVar2.f28804h;
                    if (str3 == null || kotlin.text.q.N0(str3)) {
                        str3 = null;
                    }
                    String strI0 = kotlin.collections.s.I0(kotlin.collections.p.t0(new String[]{str, str2, str3}), " ", null, null, null, 62);
                    pic = kotlin.text.q.N0(strI0) ? null : strI0;
                    if (pic == null) {
                        pic = "";
                    }
                    devicesFragment7.J("addr:".concat(pic));
                }
                return mVar;
            case 11:
                DevicesFragment devicesFragment8 = (DevicesFragment) obj2;
                HttpResult httpResult = (HttpResult) obj;
                if (httpResult instanceof HttpResult.Success) {
                    HttpResult.Success success = (HttpResult.Success) httpResult;
                    if (((BaseResponse) success.getData()).getData() != null && ((BaseResponse) success.getData()).getCode() == 100000) {
                        MMKV mmkv3 = devicesFragment8.c;
                        GetUserInfo getUserInfo = (GetUserInfo) ((BaseResponse) success.getData()).getData();
                        if (getUserInfo != null && (userExtDto2 = getUserInfo.getUserExtDto()) != null) {
                            pic = userExtDto2.getPic();
                        }
                        mmkv3.m("pic", pic);
                        GetUserInfo getUserInfo2 = (GetUserInfo) ((BaseResponse) success.getData()).getData();
                        if (getUserInfo2 != null && (userExtDto = getUserInfo2.getUserExtDto()) != null) {
                            userExtDto.getPic();
                        }
                    }
                } else if (!(httpResult instanceof HttpResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                return mVar;
            default:
                return DevicesFragment$showMobileNetworkDownloadDialog$1.invokeSuspend$lambda$1((String) obj2, (C1713l) obj);
        }
    }
}
