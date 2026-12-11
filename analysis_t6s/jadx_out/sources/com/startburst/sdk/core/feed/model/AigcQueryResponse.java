package com.startburst.sdk.core.feed.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AigcQueryResponse {

    @SerializedName("count")
    private int count;

    @SerializedName("imageList")
    private List<String> imageList;

    @SerializedName("prompt")
    private String prompt;

    @SerializedName("statusCode")
    private int statusCode;

    @SerializedName("statusDesc")
    private String statusDesc;

    @SerializedName("style")
    private String style;

    @SerializedName("taskId")
    private String taskId;

    @SerializedName("width")
    private int width;

    public int getCount() {
        return this.count;
    }

    public List<String> getImageList() {
        return this.imageList;
    }

    public String getPrompt() {
        return this.prompt;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusDesc() {
        return this.statusDesc;
    }

    public String getStyle() {
        return this.style;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isProcessing() {
        String str = this.taskId;
        if (str != null && !str.isEmpty()) {
            return false;
        }
        List<String> list = this.imageList;
        return list == null || list.isEmpty();
    }

    public boolean isSuccess() {
        List<String> list;
        return (this.statusCode != 200 || (list = this.imageList) == null || list.isEmpty()) ? false : true;
    }

    public void setCount(int i3) {
        this.count = i3;
    }

    public void setImageList(List<String> list) {
        this.imageList = list;
    }

    public void setPrompt(String str) {
        this.prompt = str;
    }

    public void setStatusCode(int i3) {
        this.statusCode = i3;
    }

    public void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public void setStyle(String str) {
        this.style = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setWidth(int i3) {
        this.width = i3;
    }
}
