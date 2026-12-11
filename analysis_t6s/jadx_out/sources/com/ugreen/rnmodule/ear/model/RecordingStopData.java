package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/RecordingStopData;", "", "", "filePath", "", "fileSize", "fileDuration", "<init>", "(Ljava/lang/String;II)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "copy", "(Ljava/lang/String;II)Lcom/ugreen/rnmodule/ear/model/RecordingStopData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFilePath", "I", "getFileSize", "getFileDuration", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecordingStopData {
    private final int fileDuration;
    private final String filePath;
    private final int fileSize;

    public RecordingStopData(String filePath, int i3, int i10) {
        h.g(filePath, "filePath");
        this.filePath = filePath;
        this.fileSize = i3;
        this.fileDuration = i10;
    }

    public static /* synthetic */ RecordingStopData copy$default(RecordingStopData recordingStopData, String str, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = recordingStopData.filePath;
        }
        if ((i11 & 2) != 0) {
            i3 = recordingStopData.fileSize;
        }
        if ((i11 & 4) != 0) {
            i10 = recordingStopData.fileDuration;
        }
        return recordingStopData.copy(str, i3, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFileDuration() {
        return this.fileDuration;
    }

    public final RecordingStopData copy(String filePath, int fileSize, int fileDuration) {
        h.g(filePath, "filePath");
        return new RecordingStopData(filePath, fileSize, fileDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingStopData)) {
            return false;
        }
        RecordingStopData recordingStopData = (RecordingStopData) other;
        return h.b(this.filePath, recordingStopData.filePath) && this.fileSize == recordingStopData.fileSize && this.fileDuration == recordingStopData.fileDuration;
    }

    public final int getFileDuration() {
        return this.fileDuration;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.fileDuration) + o.c(this.fileSize, this.filePath.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.filePath;
        int i3 = this.fileSize;
        return o.p(c.q("RecordingStopData(filePath=", i3, str, ", fileSize=", ", fileDuration="), this.fileDuration, ")");
    }
}
