package com.aliyun.alink.linksdk.tmp.data.device;

import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Option {
    protected boolean mNeedRsp = true;
    protected TmpEnum.QoSLevel mQoSLevel;

    public Option(TmpEnum.QoSLevel qoSLevel) {
        this.mQoSLevel = qoSLevel;
    }

    public TmpEnum.QoSLevel getQoSLevel() {
        return this.mQoSLevel;
    }

    public boolean isNeedRsp() {
        return this.mNeedRsp;
    }

    public void setNeedRsp(boolean z10) {
        this.mNeedRsp = z10;
    }

    public void setQoSLevel(TmpEnum.QoSLevel qoSLevel) {
        this.mQoSLevel = qoSLevel;
    }
}
