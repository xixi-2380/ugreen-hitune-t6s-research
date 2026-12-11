package p114i7;

import com.realsil.sdk.bbpro.core.peripheral.Peripheral;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends PeripheralCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f31117b;

    public b(c cVar) {
        this.f31117b = cVar;
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
    public final void onAckReceive(Peripheral peripheral, AckPacket ackPacket) {
        super.onAckReceive(peripheral, ackPacket);
        this.f31117b.Y(ackPacket);
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
    public final void onConnectionStateChanged(Peripheral peripheral, int i3) {
        super.onConnectionStateChanged(peripheral, i3);
        F6.b.j(String.format("onConnectionStateChanged: newsTATE=0x%04X", Integer.valueOf(i3)), this.f31117b.f5329b);
        if (i3 == 2) {
            this.f31117b.K(515);
        } else {
            if (i3 != 0) {
                return;
            }
            if (this.f31117b.f5346v == 521) {
                this.f31117b.f5307D = 2048;
                if (this.f31117b.f5328a) {
                    F6.b.d("disconnect in OTA process, mErrorState: " + this.f31117b.f5307D);
                }
            }
            this.f31117b.K(0);
            synchronized (this.f31117b.f5338n) {
                this.f31117b.f5339o = false;
                this.f31117b.f5338n.notifyAll();
            }
        }
        this.f31117b.D();
        this.f31117b.x();
    }

    @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
    public final void onDataReceive(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
        super.onDataReceive(peripheral, transportLayerPacket);
        this.f31117b.Z(transportLayerPacket);
    }
}
