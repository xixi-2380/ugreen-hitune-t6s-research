package com.aliyun.alink.linksdk.tmp.error;

import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AuthSignIllegalError extends AError {
    public AuthSignIllegalError() {
        setCode(4106);
        setMsg(ErrorCode.AUGHSIGN_ILLEGAL_MSG);
    }
}
