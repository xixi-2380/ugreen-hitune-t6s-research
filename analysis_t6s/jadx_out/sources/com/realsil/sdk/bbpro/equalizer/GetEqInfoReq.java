package com.realsil.sdk.bbpro.equalizer;

import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GetEqInfoReq extends AppReq {
    public static final byte QUERY_TYPE_EQ_ENTRY_NUMBER = 1;
    public static final byte QUERY_TYPE_EQ_STATE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25451a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f25452a;

        public Builder(byte b10) {
            this.f25452a = b10;
        }

        public GetEqInfoReq build() {
            return new GetEqInfoReq(this.f25452a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return AbstractC1141j.h(2).packet(getCommandId(), new byte[]{this.f25451a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 512;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 512;
    }

    public byte getQueryType() {
        return this.f25451a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetEqInfoReq {");
        Locale locale = Locale.US;
        sb2.append("\nqueryType=" + ((int) this.f25451a));
        sb2.append("\n}");
        return sb2.toString();
    }

    public GetEqInfoReq(byte b10) {
        this.f25451a = b10;
    }
}
