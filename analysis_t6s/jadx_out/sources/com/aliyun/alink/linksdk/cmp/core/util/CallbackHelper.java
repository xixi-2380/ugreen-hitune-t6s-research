package com.aliyun.alink.linksdk.cmp.core.util;

import com.aliyun.alink.linksdk.cmp.core.base.CmpError;
import com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CallbackHelper {
    public static void paramError(IBaseListener iBaseListener, String str) {
        if (iBaseListener == null) {
            return;
        }
        CmpError cmpErrorPARAMS_ERROR = CmpError.PARAMS_ERROR();
        cmpErrorPARAMS_ERROR.setSubMsg(str);
        iBaseListener.onFailure(cmpErrorPARAMS_ERROR);
    }
}
