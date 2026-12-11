package com.aliyun.alink.linksdk.tmp.device.payload;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EventNotifyData {
    protected List<KeyValuePair> args;
    protected String name;

    public List<KeyValuePair> getArgs() {
        return this.args;
    }

    public String getName() {
        return this.name;
    }

    public EventNotifyData setArgs(List<KeyValuePair> list) {
        this.args = list;
        return this;
    }

    public EventNotifyData setName(String str) {
        this.name = str;
        return this;
    }
}
