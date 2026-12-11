package com.aliyun.alink.linksdk.tmp.device.payload.permission;

import com.aliyun.alink.linksdk.tmp.device.payload.CommonRequestPayload;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GroupAuthRequestPayload extends CommonRequestPayload<GroupAuthParam> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GroupAuthParam {
        public String datatype;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f15702id;
        public String op;
        public String param1;
        public String param2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.aliyun.alink.linksdk.tmp.device.payload.permission.GroupAuthRequestPayload$GroupAuthParam] */
    public GroupAuthRequestPayload(String str, String str2) {
        super(str, str2);
        this.params = new GroupAuthParam();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDataType(String str) {
        ((GroupAuthParam) this.params).datatype = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGroupId(String str) {
        ((GroupAuthParam) this.params).f15702id = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOp(String str) {
        ((GroupAuthParam) this.params).op = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setParam1(String str) {
        ((GroupAuthParam) this.params).param1 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setParam2(String str) {
        ((GroupAuthParam) this.params).param2 = str;
    }
}
