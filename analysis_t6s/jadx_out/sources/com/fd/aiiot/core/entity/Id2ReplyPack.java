package com.fd.aiiot.core.entity;

import Ub.a;
import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.JSON;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Id2ReplyPack {
    private int code;
    private String data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f20455id;

    public static String addData(Id2ReplyPack id2ReplyPack) {
        return addData(id2ReplyPack, "{\"Result\":0}");
    }

    public static Id2ReplyPack getInstance() {
        Id2ReplyPack id2ReplyPack = new Id2ReplyPack();
        id2ReplyPack.setId(String.valueOf(a.f5269a.incrementAndGet()));
        id2ReplyPack.setCode(200);
        return id2ReplyPack;
    }

    public int getCode() {
        return this.code;
    }

    public String getData() {
        return this.data;
    }

    public String getId() {
        return this.f20455id;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setId(String str) {
        this.f20455id = str;
    }

    public static String addData(Id2ReplyPack id2ReplyPack, String str) {
        id2ReplyPack.setData("");
        String[] strArrSplit = JSON.toJSONString(id2ReplyPack).split("\"data\":\"\"");
        StringBuilder sb2 = new StringBuilder();
        o.B(sb2, strArrSplit[0], "\"data\":", str);
        sb2.append(strArrSplit[1]);
        return sb2.toString();
    }
}
