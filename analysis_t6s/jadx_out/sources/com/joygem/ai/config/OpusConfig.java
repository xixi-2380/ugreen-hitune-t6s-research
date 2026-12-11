package com.joygem.ai.config;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/joygem/ai/config/OpusConfig;", "", "channel", "", "hasHead", "", "packetSize", "sampleRate", "(IZII)V", "getChannel", "()I", "setChannel", "(I)V", "getHasHead", "()Z", "setHasHead", "(Z)V", "getPacketSize", "setPacketSize", "getSampleRate", "setSampleRate", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class OpusConfig {
    private int channel;
    private boolean hasHead;
    private int packetSize;
    private int sampleRate;

    public OpusConfig() {
        this(0, false, 0, 0, 15, null);
    }

    public static /* synthetic */ OpusConfig copy$default(OpusConfig opusConfig, int i3, boolean z10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i3 = opusConfig.channel;
        }
        if ((i12 & 2) != 0) {
            z10 = opusConfig.hasHead;
        }
        if ((i12 & 4) != 0) {
            i10 = opusConfig.packetSize;
        }
        if ((i12 & 8) != 0) {
            i11 = opusConfig.sampleRate;
        }
        return opusConfig.copy(i3, z10, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasHead() {
        return this.hasHead;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPacketSize() {
        return this.packetSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final OpusConfig copy(int channel, boolean hasHead, int packetSize, int sampleRate) {
        return new OpusConfig(channel, hasHead, packetSize, sampleRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpusConfig)) {
            return false;
        }
        OpusConfig opusConfig = (OpusConfig) other;
        return this.channel == opusConfig.channel && this.hasHead == opusConfig.hasHead && this.packetSize == opusConfig.packetSize && this.sampleRate == opusConfig.sampleRate;
    }

    public final int getChannel() {
        return this.channel;
    }

    public final boolean getHasHead() {
        return this.hasHead;
    }

    public final int getPacketSize() {
        return this.packetSize;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        return Integer.hashCode(this.sampleRate) + o.c(this.packetSize, d1.e(Integer.hashCode(this.channel) * 31, 31, this.hasHead), 31);
    }

    public final void setChannel(int i3) {
        this.channel = i3;
    }

    public final void setHasHead(boolean z10) {
        this.hasHead = z10;
    }

    public final void setPacketSize(int i3) {
        this.packetSize = i3;
    }

    public final void setSampleRate(int i3) {
        this.sampleRate = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OpusConfig(channel=");
        sb2.append(this.channel);
        sb2.append(", hasHead=");
        sb2.append(this.hasHead);
        sb2.append(", packetSize=");
        sb2.append(this.packetSize);
        sb2.append(", sampleRate=");
        return c.m(sb2, this.sampleRate, ')');
    }

    public OpusConfig(int i3, boolean z10, int i10, int i11) {
        this.channel = i3;
        this.hasHead = z10;
        this.packetSize = i10;
        this.sampleRate = i11;
    }

    public /* synthetic */ OpusConfig(int i3, boolean z10, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 2 : i3, (i12 & 2) != 0 ? false : z10, (i12 & 4) != 0 ? 80 : i10, (i12 & 8) != 0 ? 16000 : i11);
    }
}
