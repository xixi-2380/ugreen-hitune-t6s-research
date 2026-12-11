package io.netty.handler.codec.mqtt;

import androidx.appcompat.widget.d1;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MqttConnAckVariableHeader {
    private final MqttConnectReturnCode connectReturnCode;
    private final boolean sessionPresent;

    public MqttConnAckVariableHeader(MqttConnectReturnCode mqttConnectReturnCode, boolean z10) {
        this.connectReturnCode = mqttConnectReturnCode;
        this.sessionPresent = z10;
    }

    public MqttConnectReturnCode connectReturnCode() {
        return this.connectReturnCode;
    }

    public boolean isSessionPresent() {
        return this.sessionPresent;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(StringUtil.simpleClassName(this));
        sb2.append("[connectReturnCode=");
        sb2.append(this.connectReturnCode);
        sb2.append(", sessionPresent=");
        return d1.u(sb2, this.sessionPresent, ']');
    }
}
