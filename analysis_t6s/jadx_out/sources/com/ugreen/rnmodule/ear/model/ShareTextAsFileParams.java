package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/ShareTextAsFileParams;", "", "fileName", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareTextAsFileParams {
    private final String fileName;
    private final String text;

    public ShareTextAsFileParams(String fileName, String text) {
        h.g(fileName, "fileName");
        h.g(text, "text");
        this.fileName = fileName;
        this.text = text;
    }

    public static /* synthetic */ ShareTextAsFileParams copy$default(ShareTextAsFileParams shareTextAsFileParams, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = shareTextAsFileParams.fileName;
        }
        if ((i3 & 2) != 0) {
            str2 = shareTextAsFileParams.text;
        }
        return shareTextAsFileParams.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final ShareTextAsFileParams copy(String fileName, String text) {
        h.g(fileName, "fileName");
        h.g(text, "text");
        return new ShareTextAsFileParams(fileName, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareTextAsFileParams)) {
            return false;
        }
        ShareTextAsFileParams shareTextAsFileParams = (ShareTextAsFileParams) other;
        return h.b(this.fileName, shareTextAsFileParams.fileName) && h.b(this.text, shareTextAsFileParams.text);
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode() + (this.fileName.hashCode() * 31);
    }

    public String toString() {
        return d.i("ShareTextAsFileParams(fileName=", this.fileName, ", text=", this.text, ")");
    }
}
