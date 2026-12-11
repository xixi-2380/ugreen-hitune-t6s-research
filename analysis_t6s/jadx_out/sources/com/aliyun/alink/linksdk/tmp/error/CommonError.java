package com.aliyun.alink.linksdk.tmp.error;

import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CommonError extends AError {
    public CommonError(ErrorInfo errorInfo) {
        setCode(errorInfo == null ? 304 : errorInfo.getErrorCode());
        setMsg(errorInfo == null ? "unknown error" : errorInfo.getErrorMsg());
    }
}
