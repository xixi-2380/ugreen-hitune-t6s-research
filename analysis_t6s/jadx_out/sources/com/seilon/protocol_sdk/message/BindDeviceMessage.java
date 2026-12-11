package com.seilon.protocol_sdk.message;

import com.seilon.protocol_sdk.LockControlMessage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BindDeviceMessage extends LockControlMessage {
    public BindDeviceMessage(String str) {
        setCmdCategory((byte) 2);
        setCmd((byte) 7);
        setData(str.getBytes());
    }

    public BindDeviceMessage(LockControlMessage lockControlMessage) {
        setLength(lockControlMessage.getLength());
        setCmdCategory(lockControlMessage.getCmdCategory());
        setCmd(lockControlMessage.getCmd());
        setData(lockControlMessage.getData());
        setNeedUpdateDefaultKey(lockControlMessage.isNeedUpdateDefaultKey());
    }
}
