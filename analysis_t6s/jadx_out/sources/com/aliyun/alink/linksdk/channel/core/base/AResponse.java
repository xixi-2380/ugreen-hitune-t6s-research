package com.aliyun.alink.linksdk.channel.core.base;

import androidx.compose.foundation.text.o;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AResponse implements Serializable {
    public Object data;

    public String toString() {
        return o.r(new StringBuilder("AResponse{data="), this.data, '}');
    }
}
