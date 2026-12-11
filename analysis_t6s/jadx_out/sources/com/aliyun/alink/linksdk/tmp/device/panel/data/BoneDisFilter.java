package com.aliyun.alink.linksdk.tmp.device.panel.data;

import D0.c;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BoneDisFilter {
    private static final String TAG = "BoneDisFilter";
    public List<String> deviceType;
    public String gatewayIotId;
    public String groupId;
    public String productKey;

    public boolean doFilter(DeviceBasicData deviceBasicData) {
        if (deviceBasicData == null) {
            ALog.d(TAG, "basicData empty");
            return false;
        }
        List<String> list = this.deviceType;
        if ((list == null || list.isEmpty()) && TextUtils.isEmpty(this.productKey)) {
            ALog.d(TAG, "doFilter deviceType productKey empty");
            return true;
        }
        String modelType = deviceBasicData.getModelType();
        if ("2".equalsIgnoreCase(deviceBasicData.getModelType())) {
            modelType = TmpConstant.TMP_MODEL_TYPE_ALI_BREEZE;
        } else if ("1".equalsIgnoreCase(deviceBasicData.getModelType())) {
            modelType = TmpConstant.TMP_MODEL_TYPE_ALI_WIFI;
        } else if ("3".equalsIgnoreCase(deviceBasicData.getModelType())) {
            modelType = TmpConstant.TMP_MODEL_TYPE_ALI_THIRD_PART;
        } else if ("4".equalsIgnoreCase(deviceBasicData.getModelType())) {
            modelType = TmpConstant.TMP_MODEL_TYPE_ALI_LCA_CLOUD;
        }
        StringBuilder sbS = c.s("doFilter strModelType:", modelType, " modelType:");
        sbS.append(deviceBasicData.getModelType());
        sbS.append(" productKey:");
        sbS.append(this.productKey);
        sbS.append(" deviceType:");
        sbS.append(this.deviceType);
        ALog.d(TAG, sbS.toString());
        if (!TextUtils.isEmpty(this.productKey) && this.productKey.equalsIgnoreCase(deviceBasicData.getProductKey())) {
            return true;
        }
        List<String> list2 = this.deviceType;
        return list2 != null && list2.contains(modelType);
    }
}
