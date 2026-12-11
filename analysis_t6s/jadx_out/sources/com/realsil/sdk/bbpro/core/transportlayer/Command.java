package com.realsil.sdk.bbpro.core.transportlayer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Command {
    public static final int DUMP_DATA_FORMAT_NORMAL = 0;
    public static final int DUMP_DATA_FORMAT_SEPARATE = 1;
    public static final int INVALID_OPCODE = 0;
    public static final int WRITE_TYPE_DEFAULT = 2;
    public static final int WRITE_TYPE_NO_RESPONSE = 1;
    public static final int WRITE_TYPE_WITH_RESPONSE = 2;
    public static final int WRITE_TYPE_WITH_RESPONSE_ACK = 2;
    public static final int WRITE_TYPE_WITH_RESPONSE_EVENT = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25366b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25367d;
    public boolean dumpDataEnabled;
    public int dumpDataFormat;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f25370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f25372i;
    public long j;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {
        public static final int DUMP_DATA_FORMAT_NORMAL = 0;
        public static final int DUMP_DATA_FORMAT_SEPARATE = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f25373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f25374b;
        public int c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25375d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f25376e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f25377f = true;
        public boolean dumpDataEnabled = true;
        public int dumpDataFormat = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f25378g = 2;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f25379h = 1000;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f25380i = 5000;

        public Command build() {
            return new Command(this.f25373a, this.f25376e, this.f25377f, this.c, this.f25375d, this.f25374b, this.f25378g, this.f25379h, this.dumpDataEnabled, this.dumpDataFormat, this.f25380i);
        }

        public Builder commandId(int i3) {
            this.c = i3;
            return this;
        }

        public Builder dst(String str) {
            this.f25373a = str;
            return this;
        }

        public Builder dump(boolean z10, int i3) {
            this.dumpDataEnabled = z10;
            this.dumpDataFormat = i3;
            return this;
        }

        public Builder eventId(int i3) {
            this.f25375d = i3;
            return this;
        }

        public Builder flush(boolean z10) {
            this.f25377f = z10;
            return this;
        }

        public Builder packet(int i3, byte[] bArr) {
            this.c = i3;
            this.f25374b = TransportLayerPacket.encodePayload(i3, bArr);
            return this;
        }

        public Builder payload(byte[] bArr) {
            this.f25374b = bArr;
            return this;
        }

        @Deprecated
        public Builder retransCount(int i3) {
            this.f25378g = i3;
            return this;
        }

        public Builder retransmitCount(int i3) {
            this.f25378g = i3;
            return this;
        }

        public Builder timeout(long j) {
            this.f25379h = j;
            return this;
        }

        public Builder withEvent(long j) {
            this.f25380i = j;
            return this;
        }

        public Builder writeType(int i3) {
            this.f25376e = i3;
            return this;
        }
    }

    public byte[] encode() {
        return TransportLayerPacket.encode(this.f25366b, this.f25370g);
    }

    public int getCommandId() {
        return this.f25368e;
    }

    public String getDst() {
        return this.f25365a;
    }

    public int getDumpDataFormat() {
        return this.dumpDataFormat;
    }

    public int getEventId() {
        return this.f25369f;
    }

    public byte[] getPayload() {
        return this.f25370g;
    }

    public int getPayloadLength() {
        byte[] bArr = this.f25370g;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public long getResponseTimeout() {
        return this.j;
    }

    public int getRetransmitCount() {
        return this.f25371h;
    }

    public long getTimeout() {
        return this.f25372i;
    }

    public int getWriteType() {
        return this.c;
    }

    public boolean isCommandIdAvailable() {
        return this.f25368e != 0;
    }

    public boolean isDumpDataEnabled() {
        return this.dumpDataEnabled;
    }

    public boolean isFlushEnabled() {
        return this.f25367d;
    }

    public void setSn(int i3) {
        this.f25366b = i3;
    }

    public Command(String str, int i3, boolean z10, int i10, int i11, byte[] bArr, int i12, long j, boolean z11, int i13, long j2) {
        this.f25365a = str;
        this.c = i3;
        this.f25367d = z10;
        this.f25368e = i10;
        this.f25369f = i11;
        this.f25370g = bArr;
        this.f25371h = i12;
        this.f25372i = j;
        this.dumpDataEnabled = z11;
        this.dumpDataFormat = i13;
        this.j = j2;
    }

    public byte[] encode(int i3) {
        return TransportLayerPacket.encode(i3, this.f25370g);
    }
}
