package com.aliyun.alink.linksdk.tmp.service;

import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TmpUTPointEx {
    private static final String TAG = "[Tmp]TmpUTPointEx";
    public static final int UNKNOWN_ERRORCODE = -1;
    private static final String UTEVENT_SETPROP = "setPropties";
    private static final String UTKEY_CHANNEL = "channel";
    public static final String UTVALUE_ALCS = "alcs";
    public static final String UTVALUE_CLOUD = "cloud";
    private static final String UTVALUE_TMP = "tmp";
    protected Map<String, String> mUtProperties = new HashMap();

    public TmpUTPointEx(String str, String str2, String str3) {
        StringBuilder sbO = d.o("TmpUTPointEx iotId:", str, " performanceId:", str2, " channel:");
        sbO.append(str3);
        ALog.w(TAG, sbO.toString());
        this.mUtProperties.put(AUserTrack.UTKEY_PERFORMANCEID, str2);
        this.mUtProperties.put(AUserTrack.UTKEY_DEVICE_IOTID, str);
        this.mUtProperties.put("channel", str3);
        this.mUtProperties.put("module", UTVALUE_TMP);
    }

    public void trackEnd(int i3) {
        this.mUtProperties.put(AUserTrack.UTKEY_END_TIME, String.valueOf(System.currentTimeMillis()));
        this.mUtProperties.put(AUserTrack.UTKEY_ERROR_CODE, String.valueOf(i3));
        AUserTrack.record(UTEVENT_SETPROP, this.mUtProperties);
    }

    public void trackStart() {
        this.mUtProperties.put(AUserTrack.UTKEY_START_TIME, String.valueOf(System.currentTimeMillis()));
    }
}
