package com.aliyun.alink.linksdk.tools.log;

import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LogerImpl implements ILogger {
    private String preTag;

    public LogerImpl(String str) {
        this.preTag = str;
    }

    @Override // com.aliyun.alink.linksdk.tools.log.ILogger
    public void d(String str, String str2) {
        ALog.d(this.preTag + str, str2);
    }

    @Override // com.aliyun.alink.linksdk.tools.log.ILogger
    public void e(String str, String str2) {
        ALog.e(this.preTag + str, str2);
    }

    @Override // com.aliyun.alink.linksdk.tools.log.ILogger
    public void i(String str, String str2) {
        ALog.i(this.preTag + str, str2);
    }

    @Override // com.aliyun.alink.linksdk.tools.log.ILogger
    public void w(String str, String str2) {
        ALog.w(this.preTag + str, str2);
    }

    @Override // com.aliyun.alink.linksdk.tools.log.ILogger
    public void e(String str, String str2, Exception exc) {
        ALog.e(this.preTag + str, str2, exc);
    }
}
