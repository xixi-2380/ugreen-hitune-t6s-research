package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/NativeDownloadTaskData;", "", "", "filePath", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/ugreen/rnmodule/ear/model/NativeDownloadTaskData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFilePath", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativeDownloadTaskData {
    private final String filePath;

    public NativeDownloadTaskData(String filePath) {
        h.g(filePath, "filePath");
        this.filePath = filePath;
    }

    public static /* synthetic */ NativeDownloadTaskData copy$default(NativeDownloadTaskData nativeDownloadTaskData, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = nativeDownloadTaskData.filePath;
        }
        return nativeDownloadTaskData.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    public final NativeDownloadTaskData copy(String filePath) {
        h.g(filePath, "filePath");
        return new NativeDownloadTaskData(filePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NativeDownloadTaskData) && h.b(this.filePath, ((NativeDownloadTaskData) other).filePath);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public int hashCode() {
        return this.filePath.hashCode();
    }

    public String toString() {
        return o.C("NativeDownloadTaskData(filePath=", this.filePath, ")");
    }
}
