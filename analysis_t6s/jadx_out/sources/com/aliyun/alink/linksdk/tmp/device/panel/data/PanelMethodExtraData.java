package com.aliyun.alink.linksdk.tmp.device.panel.data;

import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PanelMethodExtraData {
    private static final String TAG = "[Tmp]PanelMethodExtraData";
    public TmpEnum.ChannelStrategy channelStrategy;
    public boolean mNeedRsp;
    public TmpEnum.QoSLevel mQoSLevel;
    public String performanceId;

    public PanelMethodExtraData(TmpEnum.ChannelStrategy channelStrategy) {
        this(channelStrategy, TmpEnum.QoSLevel.QoS_CON);
    }

    public void build(Map<String, Object> map) {
        if (map != null && map.containsKey(TmpConstant.KEY_IOT_PERFORMANCE_ID)) {
            try {
                this.performanceId = map.get(TmpConstant.KEY_IOT_PERFORMANCE_ID).toString();
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("KEY_IOT_PERFORMANCE_ID error e:"), TAG);
            }
        }
        if (map != null && map.containsKey(TmpConstant.KEY_IOT_QOS)) {
            try {
                this.mQoSLevel = TmpEnum.QoSLevel.getQoSLevel(String.valueOf(map.get(TmpConstant.KEY_IOT_QOS)));
            } catch (Exception e11) {
                d.w(e11, new StringBuilder("KEY_IOT_QOS error e:"), TAG);
            }
        }
        if (map == null || !map.containsKey(TmpConstant.KEY_IOT_NeedRsp)) {
            return;
        }
        try {
            this.mNeedRsp = Boolean.valueOf(String.valueOf(map.get(TmpConstant.KEY_IOT_NeedRsp))).booleanValue();
        } catch (Exception e12) {
            d.w(e12, new StringBuilder("KEY_IOT_NeedRsp error e:"), TAG);
        }
    }

    public String toString() {
        return String.valueOf(this.channelStrategy);
    }

    public PanelMethodExtraData(TmpEnum.ChannelStrategy channelStrategy, TmpEnum.QoSLevel qoSLevel) {
        this.channelStrategy = channelStrategy;
        this.mQoSLevel = qoSLevel;
        this.mNeedRsp = true;
        this.performanceId = null;
    }
}
