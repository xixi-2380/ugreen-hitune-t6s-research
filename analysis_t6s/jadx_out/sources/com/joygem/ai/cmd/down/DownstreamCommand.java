package com.joygem.ai.cmd.down;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\n6789:;<=>?B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\n\u0010\u0013\u001a\u00020\u0011\"\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0014J\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"J\u001f\u0010#\u001a\u00020\u00112\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0%\"\u00020&¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011J\u001e\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020,J\u0016\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004J\u000e\u00100\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u000201J\u000e\u00102\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u000203J\u000e\u00104\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u000205R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand;", "", "()V", "CMD_AI_DIALOG_CONTROL", "", "CMD_AI_TRANSLATION_CONTROL", "CMD_AI_TRANSLATION_OPUS", "CMD_FIND_HEADSET", "CMD_GET_DEVICE_INFO", "CMD_QUERY_SETTINGS", "CMD_RESET_SETTINGS", "CMD_SET_CUSTOM_BUTTON", "CMD_SET_CUSTOM_EQ", "CMD_SET_EQ_MODE", "CMD_SET_NOISE_CANCELLATION", "CMD_SET_VAD_SWITCH", "buildCommandPacket", "", "command", "data", "", "controlAIChat", "action", "Lcom/joygem/ai/cmd/down/DownstreamCommand$AIChat;", "controlAITranslation", "control", "Lcom/joygem/ai/cmd/down/DownstreamCommand$AITranslationControl;", "findHeadset", RtspHeaders.Values.MODE, "getDeviceInfo", "infoType", "Lcom/joygem/ai/cmd/down/DownstreamCommand$DeviceInfoType;", "querySettings", "settingsType", "Lcom/joygem/ai/cmd/down/DownstreamCommand$SettingsType;", "resetSettings", "flags", "", "Lcom/joygem/ai/cmd/down/DownstreamCommand$ResetFlag;", "([Lcom/joygem/ai/cmd/down/DownstreamCommand$ResetFlag;)[B", "sendAITranslationOpusData", "setCustomButton", "ear", "pressType", "Lcom/joygem/ai/cmd/down/DownstreamCommand$ButtonAction;", "setCustomEq", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "gain", "setEqMode", "Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode;", "setNoiseMode", "Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;", "setVadModel", "Lcom/joygem/ai/cmd/down/DownstreamCommand$VadMode;", "AIChat", "AITranslationControl", "ButtonAction", "DeviceInfoType", "EqMode", "FindHeadSetMode", "NoiseMode", "ResetFlag", "SettingsType", "VadMode", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DownstreamCommand {
    private static final int CMD_AI_DIALOG_CONTROL = 43529;
    private static final int CMD_AI_TRANSLATION_CONTROL = 43553;
    private static final int CMD_AI_TRANSLATION_OPUS = 43552;
    private static final int CMD_FIND_HEADSET = 43526;
    private static final int CMD_GET_DEVICE_INFO = 43521;
    private static final int CMD_QUERY_SETTINGS = 43522;
    private static final int CMD_RESET_SETTINGS = 43528;
    private static final int CMD_SET_CUSTOM_BUTTON = 43527;
    private static final int CMD_SET_CUSTOM_EQ = 43524;
    private static final int CMD_SET_EQ_MODE = 43523;
    private static final int CMD_SET_NOISE_CANCELLATION = 43525;
    private static final int CMD_SET_VAD_SWITCH = 43530;
    public static final DownstreamCommand INSTANCE = new DownstreamCommand();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$AIChat;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "OPEN_ONCE", "CLOSE_ONCE", "OPEN_REPEAT", "CLOSE_REPEAT", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum AIChat {
        OPEN_ONCE((byte) 1),
        CLOSE_ONCE((byte) 2),
        OPEN_REPEAT((byte) 4),
        CLOSE_REPEAT((byte) 8);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$AIChat$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$AIChat;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AIChat fromValue(byte value) {
                for (AIChat aIChat : AIChat.getEntries()) {
                    if (aIChat.getValue() == value) {
                        return aIChat;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        AIChat(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$AITranslationControl;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "START", "STOP", "PHONE_PLAYBACK_START", "PHONE_PLAYBACK_STOP", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum AITranslationControl {
        START((byte) 1),
        STOP((byte) 2),
        PHONE_PLAYBACK_START((byte) 3),
        PHONE_PLAYBACK_STOP((byte) 4);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$AITranslationControl$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$AITranslationControl;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AITranslationControl fromValue(byte value) {
                for (AITranslationControl aITranslationControl : AITranslationControl.getEntries()) {
                    if (aITranslationControl.getValue() == value) {
                        return aITranslationControl;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        AITranslationControl(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$ButtonAction;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "NOISE_TOGGLE", "PLAY_PAUSE", "PREV_TRACK", "NEXT_TRACK", "VOLUME_UP", "VOLUME_DOWN", "LIVE_RECORDING", "CALL_RECORDING", "TRANSLATION", "EQ_SWITCH", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum ButtonAction {
        NOISE_TOGGLE((byte) 0),
        PLAY_PAUSE((byte) 1),
        PREV_TRACK((byte) 2),
        NEXT_TRACK((byte) 3),
        VOLUME_UP((byte) 4),
        VOLUME_DOWN((byte) 5),
        LIVE_RECORDING((byte) 6),
        CALL_RECORDING((byte) 7),
        TRANSLATION((byte) 8),
        EQ_SWITCH((byte) 9);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final byte value;

        ButtonAction(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$DeviceInfoType;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "MAC_ADDRESS", "CLIENT_ID", "PRODUCT_MODEL", "HARDWARE_REVISION", "SOFTWARE_VERSION", "DS_AND_DN", "TWS_STATUS", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum DeviceInfoType {
        MAC_ADDRESS((byte) 0),
        CLIENT_ID((byte) 1),
        PRODUCT_MODEL((byte) 2),
        HARDWARE_REVISION((byte) 3),
        SOFTWARE_VERSION((byte) 4),
        DS_AND_DN((byte) 5),
        TWS_STATUS((byte) 6);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$DeviceInfoType$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$DeviceInfoType;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final DeviceInfoType fromValue(byte value) {
                for (DeviceInfoType deviceInfoType : DeviceInfoType.getEntries()) {
                    if (deviceInfoType.getValue() == value) {
                        return deviceInfoType;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        DeviceInfoType(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "NORMAL", "ROCK", "POP", "CLASSIC", "JAZZ", "CUSTOM", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum EqMode {
        NORMAL((byte) 0),
        ROCK((byte) 1),
        POP((byte) 2),
        CLASSIC((byte) 3),
        JAZZ((byte) 4),
        CUSTOM((byte) 5);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final EqMode fromValue(byte value) {
                for (EqMode eqMode : EqMode.getEntries()) {
                    if (eqMode.getValue() == value) {
                        return eqMode;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        EqMode(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$FindHeadSetMode;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "CLOSE", "LEFT", "RIGHT", "BOTH", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum FindHeadSetMode {
        CLOSE((byte) 0),
        LEFT((byte) 1),
        RIGHT((byte) 2),
        BOTH((byte) 3);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$FindHeadSetMode$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$FindHeadSetMode;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final FindHeadSetMode fromValue(byte value) {
                for (FindHeadSetMode findHeadSetMode : FindHeadSetMode.getEntries()) {
                    if (findHeadSetMode.getValue() == value) {
                        return findHeadSetMode;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        FindHeadSetMode(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "OFF", "ACTIVE", "TRANSPARENCY", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum NoiseMode {
        OFF((byte) 1),
        ACTIVE((byte) 2),
        TRANSPARENCY((byte) 3);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final NoiseMode fromValue(byte value) {
                for (NoiseMode noiseMode : NoiseMode.getEntries()) {
                    if (noiseMode.getValue() == value) {
                        return noiseMode;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        NoiseMode(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$ResetFlag;", "", "mask", "", "(Ljava/lang/String;II)V", "getMask", "()I", "DEFAULT_EQ", "CUSTOM_EQ", "NOISE_CANCELLATION", "CUSTOM_BUTTON", Rule.ALL, "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum ResetFlag {
        DEFAULT_EQ(1),
        CUSTOM_EQ(2),
        NOISE_CANCELLATION(4),
        CUSTOM_BUTTON(8),
        ALL(15);

        private final int mask;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$ResetFlag$Companion;", "", "()V", "combine", "", "flags", "", "Lcom/joygem/ai/cmd/down/DownstreamCommand$ResetFlag;", "([Lcom/joygem/ai/cmd/down/DownstreamCommand$ResetFlag;)B", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final byte combine(ResetFlag... flags) {
                h.g(flags, "flags");
                int mask = 0;
                for (ResetFlag resetFlag : flags) {
                    mask |= resetFlag.getMask();
                }
                return (byte) mask;
            }

            private Companion() {
            }
        }

        ResetFlag(int i3) {
            this.mask = i3;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getMask() {
            return this.mask;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$SettingsType;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "BATTERY_LEVEL", "EQ_MODE", "CUSTOM_EQ_DATA", "NOISE_CANCELLATION_SETTING", "CUSTOM_BUTTON_SETTINGS", "PAIRING_MODE", "VAD_MODE", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum SettingsType {
        BATTERY_LEVEL((byte) 0),
        EQ_MODE((byte) 1),
        CUSTOM_EQ_DATA((byte) 2),
        NOISE_CANCELLATION_SETTING((byte) 3),
        CUSTOM_BUTTON_SETTINGS((byte) 4),
        PAIRING_MODE((byte) 5),
        VAD_MODE((byte) 6);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$SettingsType$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$SettingsType;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final SettingsType fromValue(byte value) {
                for (SettingsType settingsType : SettingsType.getEntries()) {
                    if (settingsType.getValue() == value) {
                        return settingsType;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        SettingsType(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$VadMode;", "", TmpConstant.PROPERTY_VALUE, "", "(Ljava/lang/String;IB)V", "getValue", "()B", "OFF", "ON", "Companion", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum VadMode {
        OFF((byte) 0),
        ON((byte) 1);

        private final byte value;
        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/joygem/ai/cmd/down/DownstreamCommand$VadMode$Companion;", "", "()V", "fromValue", "Lcom/joygem/ai/cmd/down/DownstreamCommand$VadMode;", TmpConstant.PROPERTY_VALUE, "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final VadMode fromValue(byte value) {
                for (VadMode vadMode : VadMode.getEntries()) {
                    if (vadMode.getValue() == value) {
                        return vadMode;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        VadMode(byte b10) {
            this.value = b10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final byte getValue() {
            return this.value;
        }
    }

    private DownstreamCommand() {
    }

    private final byte[] buildCommandPacket(int command, byte... data) {
        return p.H0(new byte[]{(byte) (command >>> 8), (byte) command, (byte) (data.length >>> 8), (byte) data.length}, data);
    }

    public final byte[] controlAIChat(AIChat action) {
        h.g(action, "action");
        byte value = action.getValue();
        if (1 > value || value >= 9) {
            throw new IllegalArgumentException("Invalid AI action");
        }
        return buildCommandPacket(CMD_AI_DIALOG_CONTROL, action.getValue());
    }

    public final byte[] controlAITranslation(AITranslationControl control) {
        h.g(control, "control");
        return buildCommandPacket(CMD_AI_TRANSLATION_CONTROL, control.getValue());
    }

    public final byte[] findHeadset(byte mode) {
        if (mode < 0 || mode >= 4) {
            throw new IllegalArgumentException("Invalid find mode");
        }
        return buildCommandPacket(CMD_FIND_HEADSET, mode);
    }

    public final byte[] getDeviceInfo(DeviceInfoType infoType) {
        h.g(infoType, "infoType");
        return buildCommandPacket(CMD_GET_DEVICE_INFO, infoType.getValue());
    }

    public final byte[] querySettings(SettingsType settingsType) {
        h.g(settingsType, "settingsType");
        return buildCommandPacket(CMD_QUERY_SETTINGS, settingsType.getValue());
    }

    public final byte[] resetSettings(ResetFlag... flags) {
        h.g(flags, "flags");
        if (flags.length == 0) {
            throw new IllegalArgumentException("At least one reset flag must be provided");
        }
        return buildCommandPacket(CMD_RESET_SETTINGS, ResetFlag.INSTANCE.combine((ResetFlag[]) Arrays.copyOf(flags, flags.length)));
    }

    public final byte[] sendAITranslationOpusData(byte[] data) {
        h.g(data, "data");
        return buildCommandPacket(CMD_AI_TRANSLATION_OPUS, Arrays.copyOf(data, data.length));
    }

    public final byte[] setCustomButton(byte ear, byte pressType, ButtonAction action) {
        h.g(action, "action");
        if (ear < 0 || ear >= 2) {
            throw new IllegalArgumentException("Ear must be 0 or 1");
        }
        if (pressType < 0 || pressType >= 4) {
            throw new IllegalArgumentException("Press type must be 0-3");
        }
        return buildCommandPacket(CMD_SET_CUSTOM_BUTTON, ear, pressType, action.getValue());
    }

    public final byte[] setCustomEq(int index, int gain) {
        if (index < 0 || index >= 11) {
            throw new IllegalArgumentException("EQ index must be 0-10");
        }
        if (-12 > gain || gain >= 13) {
            throw new IllegalArgumentException("Gain must be between -12 and 12");
        }
        return buildCommandPacket(CMD_SET_CUSTOM_EQ, (byte) index, index == 10 ? (byte) 0 : (byte) gain);
    }

    public final byte[] setEqMode(EqMode mode) {
        h.g(mode, "mode");
        return buildCommandPacket(CMD_SET_EQ_MODE, mode.getValue());
    }

    public final byte[] setNoiseMode(NoiseMode mode) {
        h.g(mode, "mode");
        return buildCommandPacket(CMD_SET_NOISE_CANCELLATION, mode.getValue());
    }

    public final byte[] setVadModel(VadMode mode) {
        h.g(mode, "mode");
        return buildCommandPacket(CMD_SET_VAD_SWITCH, mode.getValue());
    }
}
