package com.ugreen.iot.ui.fragment.home;

import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C0963v;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.T;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements p051dc.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DevicesFragment f28755b;

    public /* synthetic */ f(DevicesFragment devicesFragment, int i3) {
        this.f28754a = i3;
        this.f28755b = devicesFragment;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x006a, please report this as an issue */
    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceBean deviceBean;
        String typeName;
        String strU;
        String strF;
        int i3 = this.f28754a;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj4 = null;
        DevicesFragment devicesFragment = this.f28755b;
        String softwarePackageSerialNo = (String) obj;
        switch (i3) {
            case 0:
                String name = (String) obj2;
                String remainingSizeStr = (String) obj3;
                kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
                kotlin.jvm.internal.h.g(name, "name");
                kotlin.jvm.internal.h.g(remainingSizeStr, "remainingSizeStr");
                M mA = com.ugreen.iot.base.d.c.a();
                if (mA != null && !mA.isFinishing() && !mA.isDestroyed()) {
                    String string = mA.getString(R.string.mobile_network_download_tip, remainingSizeStr);
                    kotlin.jvm.internal.h.f(string, "getString(...)");
                    C0963v c0963vH = A.h(devicesFragment);
                    Zc.e eVar = L.f35054a;
                    D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new DevicesFragment$showMobileNetworkDownloadDialog$1(mA, string, softwarePackageSerialNo, null), 2);
                }
                break;
            default:
                int iIntValue = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                kotlin.jvm.internal.h.g(softwarePackageSerialNo, "mac");
                devicesFragment.x().p(iIntValue, softwarePackageSerialNo);
                T tX = devicesFragment.x();
                tX.getClass();
                for (Object obj5 : tX.k) {
                    if (kotlin.jvm.internal.h.b(((DeviceBean) obj5).getMac(), softwarePackageSerialNo)) {
                        obj4 = obj5;
                        deviceBean = (DeviceBean) obj4;
                        if (deviceBean != null || (typeName = deviceBean.getTypeName()) == null) {
                            typeName = "";
                        }
                        if (typeName.length() > 0) {
                            com.ugreen.iot.ui.map.d.f(devicesFragment, typeName, softwarePackageSerialNo, new i(devicesFragment, 10));
                        }
                        if (!zBooleanValue) {
                            if (iIntValue == 0) {
                                strU = devicesFragment.u(softwarePackageSerialNo);
                                devicesFragment.J("btDisconnect mac: " + softwarePackageSerialNo + ", name: " + strU);
                                if (strU.length() != 0) {
                                    if (!com.ugreen.common.a.f27545f.contains(strU)) {
                                        p102ha.a.a(softwarePackageSerialNo);
                                    } else {
                                        strF = devicesFragment.F(strU);
                                        if (strF != null || strF.length() == 0) {
                                            devicesFragment.J("btDisconnect uuid is null or empty, skip spp disconnect. name: ".concat(strU));
                                        } else {
                                            J.c.s(softwarePackageSerialNo, strF);
                                        }
                                    }
                                    devicesFragment.x().r(softwarePackageSerialNo);
                                }
                            } else {
                                devicesFragment.y(softwarePackageSerialNo);
                            }
                        }
                        break;
                    }
                }
                deviceBean = (DeviceBean) obj4;
                if (deviceBean != null) {
                    typeName = "";
                } else {
                    typeName = "";
                }
                if (typeName.length() > 0) {
                    com.ugreen.iot.ui.map.d.f(devicesFragment, typeName, softwarePackageSerialNo, new i(devicesFragment, 10));
                }
                if (!zBooleanValue) {
                    if (iIntValue == 0) {
                        strU = devicesFragment.u(softwarePackageSerialNo);
                        devicesFragment.J("btDisconnect mac: " + softwarePackageSerialNo + ", name: " + strU);
                        if (strU.length() != 0) {
                            if (!com.ugreen.common.a.f27545f.contains(strU)) {
                                strF = devicesFragment.F(strU);
                                if (strF != null) {
                                }
                                devicesFragment.J("btDisconnect uuid is null or empty, skip spp disconnect. name: ".concat(strU));
                            } else {
                                p102ha.a.a(softwarePackageSerialNo);
                            }
                            devicesFragment.x().r(softwarePackageSerialNo);
                        }
                    } else {
                        devicesFragment.y(softwarePackageSerialNo);
                    }
                }
                break;
        }
        return mVar;
    }
}
