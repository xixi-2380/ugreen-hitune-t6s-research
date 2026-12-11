package com.realsil.sdk.bbpro.core.peripheral;

import android.os.ParcelUuid;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PeripheralParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25336b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public UUID f25340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25341h;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f25342a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f25343b = false;
        public boolean c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25344d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f25345e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f25346f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public UUID f25347g = SppTransportConnParams.VENDOR_SPP_UUID;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f25348h = 0;

        public Builder bindHfpDisconnection(boolean z10) {
            this.f25346f = z10;
            return this;
        }

        public PeripheralParameters build() {
            return new PeripheralParameters(this.f25342a, this.f25343b, this.c, this.f25344d, this.f25345e, this.f25346f, this.f25347g, this.f25348h);
        }

        public Builder connectA2dp(boolean z10) {
            this.f25344d = z10;
            return this;
        }

        public Builder listenA2dp(boolean z10) {
            this.f25343b = z10;
            return this;
        }

        public Builder listenHfp(boolean z10) {
            this.c = z10;
            return this;
        }

        public Builder serverEnabled(boolean z10) {
            this.f25342a = z10;
            return this;
        }

        public Builder syncDataWhenConnected(boolean z10) {
            this.f25345e = z10;
            return this;
        }

        public Builder transport(int i3) {
            this.f25348h = i3;
            return this;
        }

        public Builder uuid(UUID uuid) {
            this.f25347g = uuid;
            return this;
        }
    }

    public PeripheralParameters(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, UUID uuid, int i3) {
        this.f25335a = false;
        this.f25336b = false;
        this.c = false;
        this.f25337d = false;
        this.f25338e = true;
        this.f25339f = false;
        ParcelUuid parcelUuid = SppTransportConnParams.WELL_KNOWN_SPP_UUID;
        this.f25335a = z10;
        this.f25336b = z11;
        this.c = z12;
        this.f25337d = z13;
        this.f25338e = z14;
        this.f25339f = z15;
        this.f25340g = uuid;
        this.f25341h = i3;
    }

    public int getTransport() {
        return this.f25341h;
    }

    public UUID getUuid() {
        return this.f25340g;
    }

    public boolean isBindHfpDisconnection() {
        return this.f25339f;
    }

    public boolean isConnectA2dp() {
        return this.f25337d;
    }

    public boolean isListenA2dp() {
        return this.f25336b;
    }

    public boolean isListenHfp() {
        return this.c;
    }

    public boolean isServerEnabled() {
        return this.f25335a;
    }

    public boolean isSyncDataWhenConnected() {
        return this.f25338e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PeripheralParameters {");
        Locale locale = Locale.US;
        sb2.append("\n\ttransport=" + this.f25341h + ", serverEnabled=" + this.f25335a + ",");
        boolean z10 = this.f25337d;
        StringBuilder sb3 = new StringBuilder("\n\tconnectA2dp=");
        sb3.append(z10);
        sb3.append(",");
        sb2.append(sb3.toString());
        sb2.append("\n\tlistenA2dp=" + this.f25336b + ", listenHfp=" + this.c + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        boolean z11 = this.f25338e;
        StringBuilder sb4 = new StringBuilder("\n\tsyncDataWhenConnected=");
        sb4.append(z11);
        sb4.append(",");
        sb2.append(sb4.toString());
        sb2.append("\n}");
        return sb2.toString();
    }
}
