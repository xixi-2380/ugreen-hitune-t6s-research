package io.netty.handler.codec.mqtt;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum MqttQoS {
    AT_MOST_ONCE(0),
    AT_LEAST_ONCE(1),
    EXACTLY_ONCE(2),
    FAILURE(128);

    private final int value;

    MqttQoS(int i3) {
        this.value = i3;
    }

    public int value() {
        return this.value;
    }

    public static MqttQoS valueOf(int i3) {
        for (MqttQoS mqttQoS : values()) {
            if (mqttQoS.value == i3) {
                return mqttQoS;
            }
        }
        throw new IllegalArgumentException(B.b(i3, "invalid QoS: "));
    }
}
