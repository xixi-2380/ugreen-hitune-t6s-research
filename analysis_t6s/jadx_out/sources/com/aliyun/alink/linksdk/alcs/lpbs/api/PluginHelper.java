package com.aliyun.alink.linksdk.alcs.lpbs.api;

import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.lpbs.data.group.PalGroupReqMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;
import com.aliyun.alink.linksdk.alcs.lpbs.plugin.IPlugin;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PluginHelper {
    private static final String TAG = "[AlcsLPBS]PluginHelper";

    public static boolean asyncGroupSendRequest(PalGroupReqMessage palGroupReqMessage, PalMsgListener palMsgListener) {
        IPlugin pluginByPluginId = PluginMgr.getInstance().getPluginByPluginId("iot_ica");
        if (pluginByPluginId == null) {
            ALog.e(TAG, "asyncGroupSendRequest plugin empty");
            return false;
        }
        try {
            return pluginByPluginId.getPalBridge().getGroupConnect(palGroupReqMessage.groupInfo).asyncSendRequest(palGroupReqMessage, palMsgListener);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("asyncGroupSendRequest exception:"), TAG);
            return false;
        } catch (Throwable th) {
            ALog.e(TAG, "asyncGroupSendRequest Throwable:" + th.toString());
            return false;
        }
    }
}
