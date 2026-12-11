package com.baidu.platform.comapi.longlink;

import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.exception.InvalidComException;
import com.baidu.platform.comjni.base.longlink.NALongLink;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LongLinkClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18626b;
    private int c;

    private LongLinkClient(long j, int i3) {
        this.f18626b = j;
        this.f18625a = i3;
    }

    public static LongLinkClient create() throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate);
        }
        throw new ComInitException("LongLink Component created failed!");
    }

    public synchronized int getRequestId() {
        return this.c;
    }

    public boolean init(String str, String str2) throws InvalidComException {
        if (isValid()) {
            return NALongLink.init(this.f18626b, str, str2);
        }
        throw new InvalidComException();
    }

    public boolean isValid() {
        return this.f18626b != 0;
    }

    public synchronized boolean register(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.register(this.f18626b, this.f18625a, longLinkDataCallback);
    }

    public int release() {
        if (!isValid() || NALongLink.release(this.f18626b) > 0) {
            return -1;
        }
        this.f18626b = 0L;
        return -1;
    }

    public synchronized ELongLinkStatus sendData(byte[] bArr) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendData(this.f18626b, this.f18625a, this.c, bArr)];
        eLongLinkStatus.setRequestId(this.c);
        return eLongLinkStatus;
    }

    public synchronized ELongLinkStatus sendFileData(String str, ArrayList<LongLinkFileData> arrayList) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendFileData(this.f18626b, this.f18625a, this.c, str, arrayList)];
        eLongLinkStatus.setRequestId(this.c);
        return eLongLinkStatus;
    }

    public void setModuleId(int i3) {
        this.f18625a = i3;
    }

    public boolean start() throws InvalidComException {
        if (isValid()) {
            return NALongLink.start(this.f18626b);
        }
        throw new InvalidComException();
    }

    public void stop() throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        NALongLink.stop(this.f18626b);
    }

    public synchronized boolean unRegister(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.unRegister(this.f18626b, this.f18625a, longLinkDataCallback);
    }

    private LongLinkClient(long j) {
        this.f18626b = j;
    }

    public static LongLinkClient create(int i3) throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate, i3);
        }
        throw new ComInitException("LongLink Component created failed!");
    }
}
