package com.aliyun.alink.linksdk.tmp.data.script;

import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ScriptGetRequestPayload {
    public List<ScriptRequestItem> params;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public int f15514id = TextHelper.getRandomInt();
    public String version = "1.0";
    public String method = "thing.script.get";

    public ScriptGetRequestPayload(List<ScriptRequestItem> list) {
        this.params = list;
    }
}
