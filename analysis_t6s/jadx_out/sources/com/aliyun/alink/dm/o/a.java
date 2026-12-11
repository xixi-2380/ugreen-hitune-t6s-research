package com.aliyun.alink.dm.o;

import com.aliyun.alink.dm.api.BaseInfo;
import com.aliyun.alink.linksdk.channel.gateway.api.subdevice.SubDeviceInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static List<SubDeviceInfo> a(List<? extends BaseInfo> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            BaseInfo baseInfo = list.get(i3);
            if (baseInfo != null) {
                SubDeviceInfo subDeviceInfo = new SubDeviceInfo();
                subDeviceInfo.productKey = baseInfo.productKey;
                subDeviceInfo.deviceName = baseInfo.deviceName;
                arrayList.add(subDeviceInfo);
            }
        }
        return arrayList;
    }
}
