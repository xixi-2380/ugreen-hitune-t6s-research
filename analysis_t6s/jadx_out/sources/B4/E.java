package B4;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DatagramPacket f216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DatagramSocket f218i;
    public MulticastSocket j;
    public InetAddress k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InetSocketAddress f219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f221n;

    public E() {
        super(true);
        this.f214e = 8000;
        byte[] bArr = new byte[2000];
        this.f215f = bArr;
        this.f216g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // B4.l
    public final void close() {
        this.f217h = null;
        MulticastSocket multicastSocket = this.j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.k);
            } catch (IOException unused) {
            }
            this.j = null;
        }
        DatagramSocket datagramSocket = this.f218i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f218i = null;
        }
        this.k = null;
        this.f219l = null;
        this.f221n = 0;
        if (this.f220m) {
            this.f220m = false;
            l();
        }
    }

    @Override // B4.l
    public final Uri getUri() {
        return this.f217h;
    }

    @Override // B4.l
    public final long h(m mVar) throws UdpDataSource$UdpDataSourceException {
        Uri uri = mVar.f247a;
        this.f217h = uri;
        String host = uri.getHost();
        int port = this.f217h.getPort();
        n();
        try {
            this.k = InetAddress.getByName(host);
            this.f219l = new InetSocketAddress(this.k, port);
            if (this.k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(this.f219l);
                this.j = multicastSocket;
                multicastSocket.joinGroup(this.k);
                this.f218i = this.j;
            } else {
                this.f218i = new DatagramSocket(this.f219l);
            }
            this.f218i.setSoTimeout(this.f214e);
            this.f220m = true;
            p(mVar);
            return -1L;
        } catch (IOException e10) {
            throw new UdpDataSource$UdpDataSourceException(e10, 2001);
        } catch (SecurityException e11) {
            throw new UdpDataSource$UdpDataSourceException(e11, 2006);
        }
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) throws UdpDataSource$UdpDataSourceException {
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.f221n;
        DatagramPacket datagramPacket = this.f216g;
        if (i11 == 0) {
            try {
                this.f218i.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f221n = length;
                k(length);
            } catch (SocketTimeoutException e10) {
                throw new UdpDataSource$UdpDataSourceException(e10, 2002);
            } catch (IOException e11) {
                throw new UdpDataSource$UdpDataSourceException(e11, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i12 = this.f221n;
        int iMin = Math.min(i12, i10);
        System.arraycopy(this.f215f, length2 - i12, bArr, i3, iMin);
        this.f221n -= iMin;
        return iMin;
    }
}
