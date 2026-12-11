package io.netty.handler.codec.mqtt;

import androidx.compose.foundation.text.o;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MqttUnsubscribePayload {
    private final List<String> topics;

    public MqttUnsubscribePayload(List<String> list) {
        this.topics = Collections.unmodifiableList(list);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(StringUtil.simpleClassName(this));
        sb2.append('[');
        for (int i3 = 0; i3 < this.topics.size() - 1; i3++) {
            sb2.append("topicName = ");
            sb2.append(this.topics.get(i3));
            sb2.append(", ");
        }
        sb2.append("topicName = ");
        return o.t(sb2, (String) B.a(1, this.topics), ']');
    }

    public List<String> topics() {
        return this.topics;
    }
}
