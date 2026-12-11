package com.joygem.ai.cmd.up;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.facebook.react.uimanager.ViewProps;
import com.joygem.ai.cmd.event.ChatEvent;
import com.quick.qt.analytics.pro.j;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0010\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0010\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse;", "", "()V", "BatteryStatus", "ButtonConfig", "ChatDialogEvent", "ClientId", "CustomEQ", "DeviceDnDs", "EQMode", "HardwareVersion", "MacAddress", "NoiseControl", "PairingStatus", "ParseError", "ProductModel", "RecordingMode", "SoftwareVersion", "VadSwitch", "Lcom/joygem/ai/cmd/up/BleResponse$BatteryStatus;", "Lcom/joygem/ai/cmd/up/BleResponse$ButtonConfig;", "Lcom/joygem/ai/cmd/up/BleResponse$ChatDialogEvent;", "Lcom/joygem/ai/cmd/up/BleResponse$ClientId;", "Lcom/joygem/ai/cmd/up/BleResponse$CustomEQ;", "Lcom/joygem/ai/cmd/up/BleResponse$DeviceDnDs;", "Lcom/joygem/ai/cmd/up/BleResponse$EQMode;", "Lcom/joygem/ai/cmd/up/BleResponse$HardwareVersion;", "Lcom/joygem/ai/cmd/up/BleResponse$MacAddress;", "Lcom/joygem/ai/cmd/up/BleResponse$NoiseControl;", "Lcom/joygem/ai/cmd/up/BleResponse$PairingStatus;", "Lcom/joygem/ai/cmd/up/BleResponse$ParseError;", "Lcom/joygem/ai/cmd/up/BleResponse$ProductModel;", "Lcom/joygem/ai/cmd/up/BleResponse$RecordingMode;", "Lcom/joygem/ai/cmd/up/BleResponse$SoftwareVersion;", "Lcom/joygem/ai/cmd/up/BleResponse$VadSwitch;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class BleResponse {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$BatteryStatus;", "Lcom/joygem/ai/cmd/up/BleResponse;", ViewProps.LEFT, "", ViewProps.RIGHT, "caseBattery", "(III)V", "getCaseBattery", "()I", "getLeft", "getRight", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class BatteryStatus extends BleResponse {
        private final int caseBattery;
        private final int left;
        private final int right;

        public BatteryStatus(int i3, int i10, int i11) {
            super(null);
            this.left = i3;
            this.right = i10;
            this.caseBattery = i11;
        }

        public static /* synthetic */ BatteryStatus copy$default(BatteryStatus batteryStatus, int i3, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i3 = batteryStatus.left;
            }
            if ((i12 & 2) != 0) {
                i10 = batteryStatus.right;
            }
            if ((i12 & 4) != 0) {
                i11 = batteryStatus.caseBattery;
            }
            return batteryStatus.copy(i3, i10, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCaseBattery() {
            return this.caseBattery;
        }

        public final BatteryStatus copy(int left, int right, int caseBattery) {
            return new BatteryStatus(left, right, caseBattery);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BatteryStatus)) {
                return false;
            }
            BatteryStatus batteryStatus = (BatteryStatus) other;
            return this.left == batteryStatus.left && this.right == batteryStatus.right && this.caseBattery == batteryStatus.caseBattery;
        }

        public final int getCaseBattery() {
            return this.caseBattery;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public int hashCode() {
            return Integer.hashCode(this.caseBattery) + o.c(this.right, Integer.hashCode(this.left) * 31, 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BatteryStatus(left=");
            sb2.append(this.left);
            sb2.append(", right=");
            sb2.append(this.right);
            sb2.append(", caseBattery=");
            return c.m(sb2, this.caseBattery, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$ButtonConfig;", "Lcom/joygem/ai/cmd/up/BleResponse;", ViewProps.LEFT, "", "", ViewProps.RIGHT, "(Ljava/util/List;Ljava/util/List;)V", "getLeft", "()Ljava/util/List;", "getRight", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ButtonConfig extends BleResponse {
        private final List<Integer> left;
        private final List<Integer> right;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonConfig(List<Integer> left, List<Integer> right) {
            super(null);
            h.g(left, "left");
            h.g(right, "right");
            this.left = left;
            this.right = right;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ButtonConfig copy$default(ButtonConfig buttonConfig, List list, List list2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = buttonConfig.left;
            }
            if ((i3 & 2) != 0) {
                list2 = buttonConfig.right;
            }
            return buttonConfig.copy(list, list2);
        }

        public final List<Integer> component1() {
            return this.left;
        }

        public final List<Integer> component2() {
            return this.right;
        }

        public final ButtonConfig copy(List<Integer> left, List<Integer> right) {
            h.g(left, "left");
            h.g(right, "right");
            return new ButtonConfig(left, right);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ButtonConfig)) {
                return false;
            }
            ButtonConfig buttonConfig = (ButtonConfig) other;
            return h.b(this.left, buttonConfig.left) && h.b(this.right, buttonConfig.right);
        }

        public final List<Integer> getLeft() {
            return this.left;
        }

        public final List<Integer> getRight() {
            return this.right;
        }

        public int hashCode() {
            return this.right.hashCode() + (this.left.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ButtonConfig(left=");
            sb2.append(this.left);
            sb2.append(", right=");
            return c.o(sb2, this.right, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$ChatDialogEvent;", "Lcom/joygem/ai/cmd/up/BleResponse;", "chatEvent", "Lcom/joygem/ai/cmd/event/ChatEvent;", "(Lcom/joygem/ai/cmd/event/ChatEvent;)V", "getChatEvent", "()Lcom/joygem/ai/cmd/event/ChatEvent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ChatDialogEvent extends BleResponse {
        private final ChatEvent chatEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChatDialogEvent(ChatEvent chatEvent) {
            super(null);
            h.g(chatEvent, "chatEvent");
            this.chatEvent = chatEvent;
        }

        public static /* synthetic */ ChatDialogEvent copy$default(ChatDialogEvent chatDialogEvent, ChatEvent chatEvent, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                chatEvent = chatDialogEvent.chatEvent;
            }
            return chatDialogEvent.copy(chatEvent);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChatEvent getChatEvent() {
            return this.chatEvent;
        }

        public final ChatDialogEvent copy(ChatEvent chatEvent) {
            h.g(chatEvent, "chatEvent");
            return new ChatDialogEvent(chatEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChatDialogEvent) && this.chatEvent == ((ChatDialogEvent) other).chatEvent;
        }

        public final ChatEvent getChatEvent() {
            return this.chatEvent;
        }

        public int hashCode() {
            return this.chatEvent.hashCode();
        }

        public String toString() {
            return "ChatDialogEvent(chatEvent=" + this.chatEvent + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$ClientId;", "Lcom/joygem/ai/cmd/up/BleResponse;", "id", "", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ClientId extends BleResponse {
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClientId(String id2) {
            super(null);
            h.g(id2, "id");
            this.id = id2;
        }

        public static /* synthetic */ ClientId copy$default(ClientId clientId, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = clientId.id;
            }
            return clientId.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final ClientId copy(String id2) {
            h.g(id2, "id");
            return new ClientId(id2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClientId) && h.b(this.id, ((ClientId) other).id);
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return o.t(new StringBuilder("ClientId(id="), this.id, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$CustomEQ;", "Lcom/joygem/ai/cmd/up/BleResponse;", "gains", "", "", "(Ljava/util/List;)V", "getGains", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CustomEQ extends BleResponse {
        private final List<Integer> gains;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomEQ(List<Integer> gains) {
            super(null);
            h.g(gains, "gains");
            this.gains = gains;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CustomEQ copy$default(CustomEQ customEQ, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = customEQ.gains;
            }
            return customEQ.copy(list);
        }

        public final List<Integer> component1() {
            return this.gains;
        }

        public final CustomEQ copy(List<Integer> gains) {
            h.g(gains, "gains");
            return new CustomEQ(gains);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomEQ) && h.b(this.gains, ((CustomEQ) other).gains);
        }

        public final List<Integer> getGains() {
            return this.gains;
        }

        public int hashCode() {
            return this.gains.hashCode();
        }

        public String toString() {
            return c.o(new StringBuilder("CustomEQ(gains="), this.gains, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$DeviceDnDs;", "Lcom/joygem/ai/cmd/up/BleResponse;", "dn", "", j.aK, "ps", "pk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDn", "()Ljava/lang/String;", "getDs", "getPk", "getPs", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DeviceDnDs extends BleResponse {
        private final String dn;
        private final String ds;
        private final String pk;
        private final String ps;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceDnDs(String dn, String ds, String ps, String pk) {
            super(null);
            h.g(dn, "dn");
            h.g(ds, "ds");
            h.g(ps, "ps");
            h.g(pk, "pk");
            this.dn = dn;
            this.ds = ds;
            this.ps = ps;
            this.pk = pk;
        }

        public static /* synthetic */ DeviceDnDs copy$default(DeviceDnDs deviceDnDs, String str, String str2, String str3, String str4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = deviceDnDs.dn;
            }
            if ((i3 & 2) != 0) {
                str2 = deviceDnDs.ds;
            }
            if ((i3 & 4) != 0) {
                str3 = deviceDnDs.ps;
            }
            if ((i3 & 8) != 0) {
                str4 = deviceDnDs.pk;
            }
            return deviceDnDs.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDn() {
            return this.dn;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDs() {
            return this.ds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPs() {
            return this.ps;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPk() {
            return this.pk;
        }

        public final DeviceDnDs copy(String dn, String ds, String ps, String pk) {
            h.g(dn, "dn");
            h.g(ds, "ds");
            h.g(ps, "ps");
            h.g(pk, "pk");
            return new DeviceDnDs(dn, ds, ps, pk);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceDnDs)) {
                return false;
            }
            DeviceDnDs deviceDnDs = (DeviceDnDs) other;
            return h.b(this.dn, deviceDnDs.dn) && h.b(this.ds, deviceDnDs.ds) && h.b(this.ps, deviceDnDs.ps) && h.b(this.pk, deviceDnDs.pk);
        }

        public final String getDn() {
            return this.dn;
        }

        public final String getDs() {
            return this.ds;
        }

        public final String getPk() {
            return this.pk;
        }

        public final String getPs() {
            return this.ps;
        }

        public int hashCode() {
            return this.pk.hashCode() + o.d(o.d(this.dn.hashCode() * 31, 31, this.ds), 31, this.ps);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("DeviceDnDs(dn=");
            sb2.append(this.dn);
            sb2.append(", ds=");
            sb2.append(this.ds);
            sb2.append(", ps=");
            sb2.append(this.ps);
            sb2.append(", pk=");
            return o.t(sb2, this.pk, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$EQMode;", "Lcom/joygem/ai/cmd/up/BleResponse;", RtspHeaders.Values.MODE, "", "(I)V", "getMode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class EQMode extends BleResponse {
        private final int mode;

        public EQMode(int i3) {
            super(null);
            this.mode = i3;
        }

        public static /* synthetic */ EQMode copy$default(EQMode eQMode, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = eQMode.mode;
            }
            return eQMode.copy(i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMode() {
            return this.mode;
        }

        public final EQMode copy(int mode) {
            return new EQMode(mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EQMode) && this.mode == ((EQMode) other).mode;
        }

        public final int getMode() {
            return this.mode;
        }

        public int hashCode() {
            return Integer.hashCode(this.mode);
        }

        public String toString() {
            return c.m(new StringBuilder("EQMode(mode="), this.mode, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$HardwareVersion;", "Lcom/joygem/ai/cmd/up/BleResponse;", "version", "", "(Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class HardwareVersion extends BleResponse {
        private final String version;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HardwareVersion(String version) {
            super(null);
            h.g(version, "version");
            this.version = version;
        }

        public static /* synthetic */ HardwareVersion copy$default(HardwareVersion hardwareVersion, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = hardwareVersion.version;
            }
            return hardwareVersion.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final HardwareVersion copy(String version) {
            h.g(version, "version");
            return new HardwareVersion(version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HardwareVersion) && h.b(this.version, ((HardwareVersion) other).version);
        }

        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            return this.version.hashCode();
        }

        public String toString() {
            return o.t(new StringBuilder("HardwareVersion(version="), this.version, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$MacAddress;", "Lcom/joygem/ai/cmd/up/BleResponse;", "btAddress", "", "bleAddress", "(Ljava/lang/String;Ljava/lang/String;)V", "getBleAddress", "()Ljava/lang/String;", "getBtAddress", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MacAddress extends BleResponse {
        private final String bleAddress;
        private final String btAddress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MacAddress(String btAddress, String bleAddress) {
            super(null);
            h.g(btAddress, "btAddress");
            h.g(bleAddress, "bleAddress");
            this.btAddress = btAddress;
            this.bleAddress = bleAddress;
        }

        public static /* synthetic */ MacAddress copy$default(MacAddress macAddress, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = macAddress.btAddress;
            }
            if ((i3 & 2) != 0) {
                str2 = macAddress.bleAddress;
            }
            return macAddress.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBtAddress() {
            return this.btAddress;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBleAddress() {
            return this.bleAddress;
        }

        public final MacAddress copy(String btAddress, String bleAddress) {
            h.g(btAddress, "btAddress");
            h.g(bleAddress, "bleAddress");
            return new MacAddress(btAddress, bleAddress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MacAddress)) {
                return false;
            }
            MacAddress macAddress = (MacAddress) other;
            return h.b(this.btAddress, macAddress.btAddress) && h.b(this.bleAddress, macAddress.bleAddress);
        }

        public final String getBleAddress() {
            return this.bleAddress;
        }

        public final String getBtAddress() {
            return this.btAddress;
        }

        public int hashCode() {
            return this.bleAddress.hashCode() + (this.btAddress.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("MacAddress(btAddress=");
            sb2.append(this.btAddress);
            sb2.append(", bleAddress=");
            return o.t(sb2, this.bleAddress, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$NoiseControl;", "Lcom/joygem/ai/cmd/up/BleResponse;", RtspHeaders.Values.MODE, "", "(I)V", "getMode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class NoiseControl extends BleResponse {
        private final int mode;

        public NoiseControl(int i3) {
            super(null);
            this.mode = i3;
        }

        public static /* synthetic */ NoiseControl copy$default(NoiseControl noiseControl, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = noiseControl.mode;
            }
            return noiseControl.copy(i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMode() {
            return this.mode;
        }

        public final NoiseControl copy(int mode) {
            return new NoiseControl(mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoiseControl) && this.mode == ((NoiseControl) other).mode;
        }

        public final int getMode() {
            return this.mode;
        }

        public int hashCode() {
            return Integer.hashCode(this.mode);
        }

        public String toString() {
            return c.m(new StringBuilder("NoiseControl(mode="), this.mode, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$PairingStatus;", "Lcom/joygem/ai/cmd/up/BleResponse;", "twsMode", "", "phoneConnected", "", "(IZ)V", "getPhoneConnected", "()Z", "getTwsMode", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PairingStatus extends BleResponse {
        private final boolean phoneConnected;
        private final int twsMode;

        public PairingStatus(int i3, boolean z10) {
            super(null);
            this.twsMode = i3;
            this.phoneConnected = z10;
        }

        public static /* synthetic */ PairingStatus copy$default(PairingStatus pairingStatus, int i3, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = pairingStatus.twsMode;
            }
            if ((i10 & 2) != 0) {
                z10 = pairingStatus.phoneConnected;
            }
            return pairingStatus.copy(i3, z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTwsMode() {
            return this.twsMode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPhoneConnected() {
            return this.phoneConnected;
        }

        public final PairingStatus copy(int twsMode, boolean phoneConnected) {
            return new PairingStatus(twsMode, phoneConnected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairingStatus)) {
                return false;
            }
            PairingStatus pairingStatus = (PairingStatus) other;
            return this.twsMode == pairingStatus.twsMode && this.phoneConnected == pairingStatus.phoneConnected;
        }

        public final boolean getPhoneConnected() {
            return this.phoneConnected;
        }

        public final int getTwsMode() {
            return this.twsMode;
        }

        public int hashCode() {
            return Boolean.hashCode(this.phoneConnected) + (Integer.hashCode(this.twsMode) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("PairingStatus(twsMode=");
            sb2.append(this.twsMode);
            sb2.append(", phoneConnected=");
            return d1.u(sb2, this.phoneConnected, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$ParseError;", "Lcom/joygem/ai/cmd/up/BleResponse;", "commandCode", "", "message", "", "(ILjava/lang/String;)V", "getCommandCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ParseError extends BleResponse {
        private final int commandCode;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParseError(int i3, String message) {
            super(null);
            h.g(message, "message");
            this.commandCode = i3;
            this.message = message;
        }

        public static /* synthetic */ ParseError copy$default(ParseError parseError, int i3, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = parseError.commandCode;
            }
            if ((i10 & 2) != 0) {
                str = parseError.message;
            }
            return parseError.copy(i3, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCommandCode() {
            return this.commandCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final ParseError copy(int commandCode, String message) {
            h.g(message, "message");
            return new ParseError(commandCode, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParseError)) {
                return false;
            }
            ParseError parseError = (ParseError) other;
            return this.commandCode == parseError.commandCode && h.b(this.message, parseError.message);
        }

        public final int getCommandCode() {
            return this.commandCode;
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode() + (Integer.hashCode(this.commandCode) * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ParseError(commandCode=");
            sb2.append(this.commandCode);
            sb2.append(", message=");
            return o.t(sb2, this.message, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$ProductModel;", "Lcom/joygem/ai/cmd/up/BleResponse;", "modelCode", "", "features", "Lcom/joygem/ai/cmd/up/FeatureFlags;", "(Ljava/lang/String;Lcom/joygem/ai/cmd/up/FeatureFlags;)V", "getFeatures", "()Lcom/joygem/ai/cmd/up/FeatureFlags;", "getModelCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ProductModel extends BleResponse {
        private final FeatureFlags features;
        private final String modelCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductModel(String modelCode, FeatureFlags features) {
            super(null);
            h.g(modelCode, "modelCode");
            h.g(features, "features");
            this.modelCode = modelCode;
            this.features = features;
        }

        public static /* synthetic */ ProductModel copy$default(ProductModel productModel, String str, FeatureFlags featureFlags, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = productModel.modelCode;
            }
            if ((i3 & 2) != 0) {
                featureFlags = productModel.features;
            }
            return productModel.copy(str, featureFlags);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModelCode() {
            return this.modelCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FeatureFlags getFeatures() {
            return this.features;
        }

        public final ProductModel copy(String modelCode, FeatureFlags features) {
            h.g(modelCode, "modelCode");
            h.g(features, "features");
            return new ProductModel(modelCode, features);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductModel)) {
                return false;
            }
            ProductModel productModel = (ProductModel) other;
            return h.b(this.modelCode, productModel.modelCode) && h.b(this.features, productModel.features);
        }

        public final FeatureFlags getFeatures() {
            return this.features;
        }

        public final String getModelCode() {
            return this.modelCode;
        }

        public int hashCode() {
            return this.features.hashCode() + (this.modelCode.hashCode() * 31);
        }

        public String toString() {
            return "ProductModel(modelCode=" + this.modelCode + ", features=" + this.features + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$RecordingMode;", "Lcom/joygem/ai/cmd/up/BleResponse;", RtspHeaders.Values.MODE, "", "(I)V", "getMode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RecordingMode extends BleResponse {
        private final int mode;

        public RecordingMode(int i3) {
            super(null);
            this.mode = i3;
        }

        public static /* synthetic */ RecordingMode copy$default(RecordingMode recordingMode, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i3 = recordingMode.mode;
            }
            return recordingMode.copy(i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMode() {
            return this.mode;
        }

        public final RecordingMode copy(int mode) {
            return new RecordingMode(mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecordingMode) && this.mode == ((RecordingMode) other).mode;
        }

        public final int getMode() {
            return this.mode;
        }

        public int hashCode() {
            return Integer.hashCode(this.mode);
        }

        public String toString() {
            return c.m(new StringBuilder("RecordingMode(mode="), this.mode, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$SoftwareVersion;", "Lcom/joygem/ai/cmd/up/BleResponse;", "version", "", "(Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class SoftwareVersion extends BleResponse {
        private final String version;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SoftwareVersion(String version) {
            super(null);
            h.g(version, "version");
            this.version = version;
        }

        public static /* synthetic */ SoftwareVersion copy$default(SoftwareVersion softwareVersion, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = softwareVersion.version;
            }
            return softwareVersion.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final SoftwareVersion copy(String version) {
            h.g(version, "version");
            return new SoftwareVersion(version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SoftwareVersion) && h.b(this.version, ((SoftwareVersion) other).version);
        }

        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            return this.version.hashCode();
        }

        public String toString() {
            return o.t(new StringBuilder("SoftwareVersion(version="), this.version, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/joygem/ai/cmd/up/BleResponse$VadSwitch;", "Lcom/joygem/ai/cmd/up/BleResponse;", "status", "", "(B)V", "getStatus", "()B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class VadSwitch extends BleResponse {
        private final byte status;

        public VadSwitch(byte b10) {
            super(null);
            this.status = b10;
        }

        public static /* synthetic */ VadSwitch copy$default(VadSwitch vadSwitch, byte b10, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                b10 = vadSwitch.status;
            }
            return vadSwitch.copy(b10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte getStatus() {
            return this.status;
        }

        public final VadSwitch copy(byte status) {
            return new VadSwitch(status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VadSwitch) && this.status == ((VadSwitch) other).status;
        }

        public final byte getStatus() {
            return this.status;
        }

        public int hashCode() {
            return Byte.hashCode(this.status);
        }

        public String toString() {
            return c.m(new StringBuilder("VadSwitch(status="), this.status, ')');
        }
    }

    public /* synthetic */ BleResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BleResponse() {
    }
}
