package com.joygem.ai.config;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/joygem/ai/config/JoyGemErrorCode;", "", "()V", "ACK", "", "CHANNEL", "NOT_SUPPORT", "NOT_TWS_STATE", "PARSER", "TIME_OUT", "USER_CANCEL", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyGemErrorCode {
    public static final int ACK = 6000;
    public static final int CHANNEL = 6001;
    public static final JoyGemErrorCode INSTANCE = new JoyGemErrorCode();
    public static final int NOT_SUPPORT = 6004;
    public static final int NOT_TWS_STATE = 6100;
    public static final int PARSER = 6005;
    public static final int TIME_OUT = 6002;
    public static final int USER_CANCEL = 6003;

    private JoyGemErrorCode() {
    }
}
