package com.joygem.ai.cmd.event;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/joygem/ai/cmd/event/JoyGemChatEvent;", "", TmpConstant.PROPERTY_VALUE, "", "description", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getValue", "()I", "IDLE", "DIALOG_BEGIN", "DIALOG_END", "START_WITH_DIALOG_ID", "RECORDING", "RECORD_TIMEOUT", "RSP_WAITING", "RSP_TIMEOUT", "PLAYING", "PLAY_END", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum JoyGemChatEvent {
    IDLE(0, "空闲中"),
    DIALOG_BEGIN(1, "开始对话(单轮对话不产生该事件)"),
    DIALOG_END(2, "结束对话(单轮对话不产生该事件)"),
    START_WITH_DIALOG_ID(3, "开始新一轮对话"),
    RECORDING(4, "录音中"),
    RECORD_TIMEOUT(5, "录音超时"),
    RSP_WAITING(6, "RSP等待中"),
    RSP_TIMEOUT(7, "RSP超时"),
    PLAYING(8, "正在播放声音"),
    PLAY_END(9, "结束播放声音");

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final String description;
    private final int value;

    JoyGemChatEvent(int i3, String str) {
        this.value = i3;
        this.description = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getValue() {
        return this.value;
    }
}
