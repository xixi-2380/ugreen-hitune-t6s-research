package com.iflytek.sparkchain.core;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Embedding {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class EmbeddingOutputImpl implements EmbeddingOutput {
        int errCode;
        String errMsg;
        String raw;
        ArrayList<Float> resultArray;
        String sid;

        public EmbeddingOutputImpl() {
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public int getErrCode() {
            return this.errCode;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public String getErrMsg() {
            return this.errMsg;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public String getRaw() {
            return this.raw;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public ArrayList<Float> getResultArray() {
            return this.resultArray;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public String getSid() {
            return this.sid;
        }

        public void setErrCode(int i3) {
            this.errCode = i3;
        }

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setRaw(String str) {
            this.raw = str;
        }

        public void setResultArray(ArrayList<Float> arrayList) {
            this.resultArray = arrayList;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Embedding f22554a = new Embedding();
    }

    private Embedding() {
    }

    public static Embedding getInst() {
        return b.f22554a;
    }

    public EmbeddingOutput embedding(String str, String str2) {
        return embedding(str, str2, null);
    }

    public native EmbeddingOutput runEmbedding(String str, String str2, String str3);

    public EmbeddingOutput embedding(String str, String str2, String str3) {
        if (str == null) {
            EmbeddingOutputImpl embeddingOutputImpl = new EmbeddingOutputImpl();
            embeddingOutputImpl.setErrCode(18501);
            embeddingOutputImpl.setErrMsg("input is null object");
        }
        return runEmbedding(str, str2, str3);
    }
}
