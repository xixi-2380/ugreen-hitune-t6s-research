package io.netty.handler.codec.mqtt;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum MqttMessageType {
    CONNECT(1),
    CONNACK(2),
    PUBLISH(3),
    PUBACK(4),
    PUBREC(5),
    PUBREL(6),
    PUBCOMP(7),
    SUBSCRIBE(8),
    SUBACK(9),
    UNSUBSCRIBE(10),
    UNSUBACK(11),
    PINGREQ(12),
    PINGRESP(13),
    DISCONNECT(14);

    private final int value;

    MqttMessageType(int i3) {
        this.value = i3;
    }

    public int value() {
        return this.value;
    }

    public static MqttMessageType valueOf(int i3) {
        for (MqttMessageType mqttMessageType : values()) {
            if (mqttMessageType.value == i3) {
                return mqttMessageType;
            }
        }
        throw new IllegalArgumentException(B.b(i3, "unknown message type: "));
    }
}
