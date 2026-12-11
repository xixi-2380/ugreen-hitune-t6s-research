package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AIChatHandle {
    String abilityId;
    int handleId;
    Object usrContext;
    private int usrContextIndex = 0;

    public AIChatHandle(Object obj, String str, int i3) {
        this.usrContext = obj;
        this.abilityId = str;
        this.handleId = i3;
    }

    public String getAbilityId() {
        return this.abilityId;
    }

    public int getHandleId() {
        return this.handleId;
    }

    public Object getUsrContext() {
        return this.usrContext;
    }

    public int getUsrContextIndex() {
        return this.usrContextIndex;
    }

    public AIChatHandle setUsrContextIndex(int i3) {
        this.usrContextIndex = i3;
        return this;
    }
}
