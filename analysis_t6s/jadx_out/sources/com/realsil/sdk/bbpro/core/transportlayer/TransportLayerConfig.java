package com.realsil.sdk.bbpro.core.transportlayer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class TransportLayerConfig {
    public boolean ackRequired;
    public DataParser dataParser;
    public boolean flushEnabled;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f25404a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f25405b = true;
        public DataParser dataParser = null;

        public Builder ackRequired(boolean z10) {
            this.f25404a = z10;
            return this;
        }

        public TransportLayerConfig build() {
            return new TransportLayerConfig(this.f25404a, this.f25405b, this.dataParser);
        }

        public Builder dataParser(DataParser dataParser) {
            this.dataParser = dataParser;
            return this;
        }

        public Builder output(boolean z10) {
            this.f25405b = z10;
            return this;
        }
    }

    public TransportLayerConfig(boolean z10, boolean z11, DataParser dataParser) {
        this.ackRequired = z10;
        this.flushEnabled = z11;
        this.dataParser = dataParser;
    }
}
