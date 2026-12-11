package com.realsil.sdk.bbpro;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class BeeProParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25206a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25207b = false;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25208d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25209e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25210f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public UUID f25211g = SppTransportConnParams.VENDOR_SPP_UUID;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25212h = 0;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BeeProParams f25213a = new BeeProParams();

        public Builder bindHfpDisconnection(boolean z10) {
            this.f25213a.setBindHfpDisconnection(z10);
            return this;
        }

        public BeeProParams build() {
            return this.f25213a;
        }

        public Builder connectA2dp(boolean z10) {
            this.f25213a.setConnectA2dp(z10);
            return this;
        }

        public Builder listenA2dp(boolean z10) {
            this.f25213a.a(z10);
            return this;
        }

        public Builder listenHfp(boolean z10) {
            this.f25213a.setListenHfp(z10);
            return this;
        }

        public Builder serverEnabled(boolean z10) {
            this.f25213a.b(z10);
            return this;
        }

        public Builder syncDataWhenConnected(boolean z10) {
            this.f25213a.c(z10);
            return this;
        }

        public Builder transport(int i3) {
            this.f25213a.setTransport(i3);
            return this;
        }

        public Builder uuid(UUID uuid) {
            this.f25213a.a(uuid);
            return this;
        }
    }

    public int getTransport() {
        return this.f25212h;
    }

    public UUID getUuid() {
        return this.f25211g;
    }

    public boolean isBindHfpDisconnection() {
        return this.f25210f;
    }

    public boolean isConnectA2dp() {
        return this.f25208d;
    }

    public boolean isListenA2dp() {
        return this.f25207b;
    }

    public boolean isListenHfp() {
        return this.c;
    }

    public boolean isServerEnabled() {
        return this.f25206a;
    }

    public boolean isSyncDataWhenConnected() {
        return this.f25209e;
    }

    public void setBindHfpDisconnection(boolean z10) {
        this.f25210f = z10;
    }

    public void setConnectA2dp(boolean z10) {
        this.f25208d = z10;
    }

    public void setListenHfp(boolean z10) {
        this.c = z10;
    }

    public void setTransport(int i3) {
        this.f25212h = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BeeProParameters{");
        sb2.append("\n\tserverEnabled=" + this.f25206a + ",");
        sb2.append("\n\tconnectA2dp=" + this.f25208d + ",");
        sb2.append("\n\tlistenA2dp=" + this.f25207b + ", listenHfp=" + this.c + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        boolean z10 = this.f25209e;
        StringBuilder sb3 = new StringBuilder("\n\tsyncDataWhenConnected=");
        sb3.append(z10);
        sb3.append(",");
        sb2.append(sb3.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public final void b(boolean z10) {
        this.f25206a = z10;
    }

    public final void c(boolean z10) {
        this.f25209e = z10;
    }

    public final void a(boolean z10) {
        this.f25207b = z10;
    }

    public final void a(UUID uuid) {
        this.f25211g = uuid;
    }
}
