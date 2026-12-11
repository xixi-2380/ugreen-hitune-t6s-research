package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/StreamUpdate;", "", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "text", "", "isComplete", "<init>", "(ILjava/lang/String;Z)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(ILjava/lang/String;Z)Lcom/ugreen/rnmodule/ear/model/StreamUpdate;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getIndex", "Ljava/lang/String;", "getText", "Z", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StreamUpdate {
    private final int index;
    private final boolean isComplete;
    private final String text;

    public StreamUpdate(int i3, String text, boolean z10) {
        h.g(text, "text");
        this.index = i3;
        this.text = text;
        this.isComplete = z10;
    }

    public static /* synthetic */ StreamUpdate copy$default(StreamUpdate streamUpdate, int i3, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = streamUpdate.index;
        }
        if ((i10 & 2) != 0) {
            str = streamUpdate.text;
        }
        if ((i10 & 4) != 0) {
            z10 = streamUpdate.isComplete;
        }
        return streamUpdate.copy(i3, str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    public final StreamUpdate copy(int index, String text, boolean isComplete) {
        h.g(text, "text");
        return new StreamUpdate(index, text, isComplete);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StreamUpdate)) {
            return false;
        }
        StreamUpdate streamUpdate = (StreamUpdate) other;
        return this.index == streamUpdate.index && h.b(this.text, streamUpdate.text) && this.isComplete == streamUpdate.isComplete;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isComplete) + o.d(Integer.hashCode(this.index) * 31, 31, this.text);
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public String toString() {
        int i3 = this.index;
        String str = this.text;
        return AbstractC1141j.q(d.n("StreamUpdate(index=", i3, ", text=", str, ", isComplete="), this.isComplete, ")");
    }
}
