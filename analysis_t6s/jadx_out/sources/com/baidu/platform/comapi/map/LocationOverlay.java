package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.platform.comjni.tools.ParcelItem;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LocationOverlay extends InnerOverlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppBaseMap f18643a;

    public LocationOverlay() {
        super(7);
    }

    public void beginLocationLayerAnimation() {
        this.f18643a.BeginLocationLayerAnimation();
    }

    public void clearLocationLayerData(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("locationaddr", this.mLayerID);
        this.f18643a.ClearLocationLayerData(bundle);
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public boolean getDefaultShowStatus() {
        return true;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getLayerTag() {
        return "location";
    }

    public void setLocationLayerData(List<OverlayLocationData> list) {
        if (list == null || list.size() <= 0 || this.mLayerID == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("locationaddr", this.mLayerID);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            OverlayLocationData overlayLocationData = list.get(i3);
            if (overlayLocationData.getImage() == null) {
                return;
            }
            ParcelItem parcelItem = new ParcelItem();
            Bitmap image = overlayLocationData.getImage();
            Bundle bundle2 = new Bundle();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(image.getHeight() * image.getWidth() * 4);
            image.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            bundle2.putByteArray("imgbin", bArrArray);
            bundle2.putInt("w", overlayLocationData.getImgWidth());
            bundle2.putInt(LinkFormat.HOST, overlayLocationData.getImgHeight());
            bundle2.putInt("rotation", overlayLocationData.isRotation());
            bundle2.putString("name", overlayLocationData.getImgName() + "_" + Arrays.hashCode(bArrArray));
            parcelItem.setBundle(bundle2);
            arrayList.add(parcelItem);
        }
        if (arrayList.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                parcelItemArr[i10] = (ParcelItem) arrayList.get(i10);
            }
            bundle.putParcelableArray("imagedata", parcelItemArr);
        }
        this.f18643a.SetLocationLayerData(bundle);
    }

    public LocationOverlay(AppBaseMap appBaseMap) {
        super(7, appBaseMap);
        this.f18643a = appBaseMap;
    }
}
