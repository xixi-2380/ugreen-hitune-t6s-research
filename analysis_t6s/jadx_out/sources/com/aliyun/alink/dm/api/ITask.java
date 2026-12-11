package com.aliyun.alink.dm.api;

import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectSendListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface ITask {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum TASK_STATUS {
        QUEUED,
        SENT,
        IN_PROGRESS,
        SUCCEEDED,
        FAILED,
        REJECTED,
        CANCELLED,
        REMOVED,
        TIMED_OUT,
        NOT_FOUND
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class TaskDesc {
        String docFileUrl;
        String jobDocument;
        Integer progress;
        String sign;
        String signMethod;
        TASK_STATUS status;
        JSONObject statusDetail;
        String taskId;

        public String getDocFileUrl() {
            return this.docFileUrl;
        }

        public String getJobDocument() {
            return this.jobDocument;
        }

        public Integer getProgress() {
            return this.progress;
        }

        public String getSign() {
            return this.sign;
        }

        public String getSignMethod() {
            return this.signMethod;
        }

        public TASK_STATUS getStatus() {
            return this.status;
        }

        public JSONObject getStatusDetail() {
            return this.statusDetail;
        }

        public String getTaskId() {
            return this.taskId;
        }

        public void setDocFileUrl(String str) {
            this.docFileUrl = str;
        }

        public void setJobDocument(String str) {
            this.jobDocument = str;
        }

        public void setProgress(Integer num) {
            this.progress = num;
        }

        public void setSign(String str) {
            this.sign = str;
        }

        public void setSignMethod(String str) {
            this.signMethod = str;
        }

        public void setStatus(TASK_STATUS task_status) {
            this.status = task_status;
        }

        public void setStatusDetail(JSONObject jSONObject) {
            this.statusDetail = jSONObject;
        }

        public void setTaskId(String str) {
            this.taskId = str;
        }
    }

    Boolean TaskBootsUp();

    void TaskGetDetail(String str, IConnectSendListener iConnectSendListener);

    void TaskGetList(IConnectSendListener iConnectSendListener);

    void TaskGetNext(IConnectSendListener iConnectSendListener);

    void TaskUpdateProgress(TaskDesc taskDesc);
}
