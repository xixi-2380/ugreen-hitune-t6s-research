package com.realsil.sdk.bbpro.profile;

import com.realsil.sdk.bbpro.core.transportlayer.Command;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AppReq {
    public abstract Command encode();

    public Command encode(int i3) {
        return encode();
    }

    public abstract int getCommandId();

    public int getEventId() {
        return 0;
    }
}
