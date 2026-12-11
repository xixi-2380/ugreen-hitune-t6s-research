package com.aliyun.alink.linksdk.alcs.data.ica;

import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICAUTPointEx {
    private static final String TAG = "[alcs_coap_sdk]ICAUTPointEx";
    public static final int UNKNOWN_ERRORCODE = -1;
    private static final String UTEVENT_ALCSCONNECTED = "alcsConnected";
    private static final String UTKEY_DEVICENAME = "deviceName";
    private static final String UTKEY_PRODUCTKEY = "productKey";
    public static final String UTVALUE_ALCS = "alcs";
    protected Map<String, String> mUtProperties = new HashMap();

    public ICAUTPointEx(String str, String str2) {
        d.z("ICAUTPointEx productKey:", str, " deviceName:", str2, TAG);
        this.mUtProperties.put("productKey", str);
        this.mUtProperties.put("deviceName", str2);
        this.mUtProperties.put("module", "alcs");
    }

    public void trackEnd(int i3) {
        this.mUtProperties.put(AUserTrack.UTKEY_END_TIME, String.valueOf(System.currentTimeMillis()));
        this.mUtProperties.put(AUserTrack.UTKEY_ERROR_CODE, String.valueOf(i3));
        AUserTrack.record(UTEVENT_ALCSCONNECTED, this.mUtProperties);
    }

    public void trackStart() {
        this.mUtProperties.put(AUserTrack.UTKEY_START_TIME, String.valueOf(System.currentTimeMillis()));
    }
}
