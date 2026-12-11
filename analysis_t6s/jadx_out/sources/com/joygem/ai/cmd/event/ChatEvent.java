package com.joygem.ai.cmd.event;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001!B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006\""}, d2 = {"Lcom/joygem/ai/cmd/event/ChatEvent;", "", TmpConstant.PROPERTY_VALUE, "", "description", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getValue", "()I", "STB_DIALOG_EVENT_NULL", "STB_DIALOG_EVENT_SERVICE_AUTH_BEGIN", "STB_DIALOG_EVENT_SERVICE_AUTH_SUCCESS", "STB_DIALOG_EVENT_SERVICE_AUTH_FAILED", "STB_DIALOG_EVENT_SERVICE_AUTH_TIMEOUT", "STB_DIALOG_EVENT_SERVICE_CONNECT_BEGIN", "STB_DIALOG_EVENT_SERVICE_CONNECT_SUCCESS", "STB_DIALOG_EVENT_SERVICE_CONNECT_FAIL", "STB_DIALOG_EVENT_SERVICE_CONNECT_TIMEOUT", "STB_DIALOG_EVENT_SERVICE_DISCONNECTED", "STB_DIALOG_EVENT_IDLE", "STB_DIALOG_EVENT_DIALOG_BEGIN", "STB_DIALOG_EVENT_DIALOG_END", "STB_DIALOG_EVENT_START_WITH_DIALOG_ID", "STB_DIALOG_EVENT_RECORDING", "STB_DIALOG_EVENT_RECORD_TIMEOUT", "STB_DIALOG_EVENT_RSP_WAITING", "STB_DIALOG_EVENT_RSP_TIMEOUT", "STB_DIALOG_EVENT_PLAYING", "STB_DIALOG_EVENT_PLAY_END", "STB_DIALOG_EVENT_ANSWER_TIME", "STB_DIALOG_EVENT_ASK_FAIL", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum ChatEvent {
    STB_DIALOG_EVENT_NULL(0, "无效事件"),
    STB_DIALOG_EVENT_SERVICE_AUTH_BEGIN(1, "服务认证开始"),
    STB_DIALOG_EVENT_SERVICE_AUTH_SUCCESS(2, "服务认证成功"),
    STB_DIALOG_EVENT_SERVICE_AUTH_FAILED(3, "服务认证失败"),
    STB_DIALOG_EVENT_SERVICE_AUTH_TIMEOUT(4, "服务认证超时"),
    STB_DIALOG_EVENT_SERVICE_CONNECT_BEGIN(5, "服务连接开始"),
    STB_DIALOG_EVENT_SERVICE_CONNECT_SUCCESS(6, "服务连接成功"),
    STB_DIALOG_EVENT_SERVICE_CONNECT_FAIL(7, "服务连接失败"),
    STB_DIALOG_EVENT_SERVICE_CONNECT_TIMEOUT(8, "服务连接超时"),
    STB_DIALOG_EVENT_SERVICE_DISCONNECTED(9, "服务已断开"),
    STB_DIALOG_EVENT_IDLE(10, "空闲状态"),
    STB_DIALOG_EVENT_DIALOG_BEGIN(11, "对话开始"),
    STB_DIALOG_EVENT_DIALOG_END(12, "对话结束"),
    STB_DIALOG_EVENT_START_WITH_DIALOG_ID(13, "使用对话 ID 开始对话"),
    STB_DIALOG_EVENT_RECORDING(14, "正在录音"),
    STB_DIALOG_EVENT_RECORD_TIMEOUT(15, "录音超时"),
    STB_DIALOG_EVENT_RSP_WAITING(16, "等待响应"),
    STB_DIALOG_EVENT_RSP_TIMEOUT(17, "响应超时"),
    STB_DIALOG_EVENT_PLAYING(18, "正在播放"),
    STB_DIALOG_EVENT_PLAY_END(19, "播放结束"),
    STB_DIALOG_EVENT_ANSWER_TIME(20, "回答时间"),
    STB_DIALOG_EVENT_ASK_FAIL(21, "ack失败");

    private final String description;
    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/event/ChatEvent$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/event/ChatEvent;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x0018  */
        public final ChatEvent fromValue(int value) {
            for (ChatEvent chatEvent : ChatEvent.values()) {
                if (chatEvent.getValue() == value) {
                    if (chatEvent != null) {
                        return chatEvent;
                    }
                    throw new IllegalArgumentException(B.b(value, "未知的对话事件值: "));
                }
            }
            chatEvent = null;
            if (chatEvent != null) {
                return chatEvent;
            }
            throw new IllegalArgumentException(B.b(value, "未知的对话事件值: "));
        }

        private Companion() {
        }
    }

    ChatEvent(int i3, String str) {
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
