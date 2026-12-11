package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiChatParams;", "", "onceChat", "", "<init>", "(Z)V", "getOnceChat", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiChatParams {
    private final boolean onceChat;

    public AiChatParams(boolean z10) {
        this.onceChat = z10;
    }

    public static /* synthetic */ AiChatParams copy$default(AiChatParams aiChatParams, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = aiChatParams.onceChat;
        }
        return aiChatParams.copy(z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOnceChat() {
        return this.onceChat;
    }

    public final AiChatParams copy(boolean onceChat) {
        return new AiChatParams(onceChat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AiChatParams) && this.onceChat == ((AiChatParams) other).onceChat;
    }

    public final boolean getOnceChat() {
        return this.onceChat;
    }

    public int hashCode() {
        return Boolean.hashCode(this.onceChat);
    }

    public String toString() {
        return "AiChatParams(onceChat=" + this.onceChat + ")";
    }
}
