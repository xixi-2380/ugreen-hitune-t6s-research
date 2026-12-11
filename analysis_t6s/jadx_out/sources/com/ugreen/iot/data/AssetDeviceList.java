package com.ugreen.iot.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/ugreen/iot/data/AssetDeviceList;", "", "localDevice", "", "Lcom/ugreen/iot/data/LocalDeviceBean;", "<init>", "(Ljava/util/List;)V", "getLocalDevice", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AssetDeviceList {
    public static final int $stable = 8;
    private final List<LocalDeviceBean> localDevice;

    public AssetDeviceList(List<LocalDeviceBean> localDevice) {
        h.g(localDevice, "localDevice");
        this.localDevice = localDevice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssetDeviceList copy$default(AssetDeviceList assetDeviceList, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = assetDeviceList.localDevice;
        }
        return assetDeviceList.copy(list);
    }

    public final List<LocalDeviceBean> component1() {
        return this.localDevice;
    }

    public final AssetDeviceList copy(List<LocalDeviceBean> localDevice) {
        h.g(localDevice, "localDevice");
        return new AssetDeviceList(localDevice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AssetDeviceList) && h.b(this.localDevice, ((AssetDeviceList) other).localDevice);
    }

    public final List<LocalDeviceBean> getLocalDevice() {
        return this.localDevice;
    }

    public int hashCode() {
        return this.localDevice.hashCode();
    }

    public String toString() {
        return "AssetDeviceList(localDevice=" + this.localDevice + ")";
    }
}
