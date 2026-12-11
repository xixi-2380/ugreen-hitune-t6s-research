package io.netty.handler.codec.mqtt;

import D0.c;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MqttConnectVariableHeader {
    private final boolean hasPassword;
    private final boolean hasUserName;
    private final boolean isCleanSession;
    private final boolean isWillFlag;
    private final boolean isWillRetain;
    private final int keepAliveTimeSeconds;
    private final String name;
    private final int version;
    private final int willQos;

    public MqttConnectVariableHeader(String str, int i3, boolean z10, boolean z11, boolean z12, int i10, boolean z13, boolean z14, int i11) {
        this.name = str;
        this.version = i3;
        this.hasUserName = z10;
        this.hasPassword = z11;
        this.isWillRetain = z12;
        this.willQos = i10;
        this.isWillFlag = z13;
        this.isCleanSession = z14;
        this.keepAliveTimeSeconds = i11;
    }

    public boolean hasPassword() {
        return this.hasPassword;
    }

    public boolean hasUserName() {
        return this.hasUserName;
    }

    public boolean isCleanSession() {
        return this.isCleanSession;
    }

    public boolean isWillFlag() {
        return this.isWillFlag;
    }

    public boolean isWillRetain() {
        return this.isWillRetain;
    }

    public int keepAliveTimeSeconds() {
        return this.keepAliveTimeSeconds;
    }

    public String name() {
        return this.name;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(StringUtil.simpleClassName(this));
        sb2.append("[name=");
        sb2.append(this.name);
        sb2.append(", version=");
        sb2.append(this.version);
        sb2.append(", hasUserName=");
        sb2.append(this.hasUserName);
        sb2.append(", hasPassword=");
        sb2.append(this.hasPassword);
        sb2.append(", isWillRetain=");
        sb2.append(this.isWillRetain);
        sb2.append(", isWillFlag=");
        sb2.append(this.isWillFlag);
        sb2.append(", isCleanSession=");
        sb2.append(this.isCleanSession);
        sb2.append(", keepAliveTimeSeconds=");
        return c.m(sb2, this.keepAliveTimeSeconds, ']');
    }

    public int version() {
        return this.version;
    }

    public int willQos() {
        return this.willQos;
    }
}
