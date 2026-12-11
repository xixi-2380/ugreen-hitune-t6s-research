package com.realsil.sdk.bbpro.core.gatt;

import com.realsil.sdk.core.bluetooth.connection.le.g;
import java.util.UUID;
import p058e3.a;
import p254u6.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GattTransportConnParams {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final UUID f25284f = UUID.fromString("000002FD-3C17-D293-8E48-14FE2E4DA212");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final UUID f25285g = b.b(64771);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final UUID f25286h = b.b(64772);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UUID f25288b;
    public UUID c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UUID f25289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f25290e;

    public g getConnParams() {
        return this.f25290e;
    }

    public String getDeviceAddress() {
        return this.f25287a;
    }

    public UUID getRxUuid() {
        return this.f25289d;
    }

    public UUID getServiceUuid() {
        return this.f25288b;
    }

    public UUID getTxUuid() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GattTransportConnParams {\n\n\tdevice:");
        sb2.append(a.j(this.f25287a));
        sb2.append("\n\tserviceUuid=" + this.f25288b);
        sb2.append("\n\ttxUuid=" + this.c + ", rxUuid=" + this.f25289d);
        g gVar = this.f25290e;
        if (gVar != null) {
            sb2.append(gVar.toString());
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public GattTransportConnParams(String str, UUID uuid, UUID uuid2, UUID uuid3, g gVar) {
        this.f25287a = str;
        this.f25288b = uuid;
        this.c = uuid2;
        this.f25289d = uuid3;
        this.f25290e = gVar;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f25291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public UUID f25292b;
        public UUID c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public UUID f25293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g f25294e;

        public Builder() {
            this.f25291a = "";
            this.f25292b = GattTransportConnParams.f25284f;
            this.c = GattTransportConnParams.f25285g;
            this.f25293d = GattTransportConnParams.f25286h;
        }

        public GattTransportConnParams build() {
            if (this.f25294e == null) {
                this.f25294e = new g(this.f25291a);
            }
            return new GattTransportConnParams(this.f25291a, this.f25292b, this.c, this.f25293d, this.f25294e);
        }

        public Builder connParams(g gVar) {
            this.f25294e = gVar;
            return this;
        }

        public Builder rxUuid(UUID uuid) {
            this.f25293d = uuid;
            return this;
        }

        public Builder serviceUuid(UUID uuid) {
            this.f25292b = uuid;
            return this;
        }

        public Builder txUuid(UUID uuid) {
            this.c = uuid;
            return this;
        }

        public Builder(String str) {
            this.f25291a = "";
            this.f25292b = GattTransportConnParams.f25284f;
            this.c = GattTransportConnParams.f25285g;
            this.f25293d = GattTransportConnParams.f25286h;
            this.f25291a = str;
        }
    }
}
