package com.iflytek.sparkchain.core;

import android.util.Log;
import com.iflytek.sparkchain.core.a;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AiDataHolder<T, O extends a> {
    protected ByteBuffer buffer;
    protected int handle;
    private final String key;
    protected O object;
    protected b from = b.MEM;
    private AiStatus status = AiStatus.BEGIN;
    private boolean updated = false;
    protected boolean isData = false;

    public AiDataHolder(O o3, String str) {
        this.key = str;
        this.object = o3;
        o3.ref(this);
        this.handle = AiBuilder.getAtomicHandle();
    }

    private void sync(int i3) {
        if (this.isData) {
            sync(this.handle, "status", Integer.valueOf(this.status.getValue()));
        }
        paramSync(this.handle);
        if (this.buffer != null) {
            int value = type().getValue();
            Log.i("DataHolder", "type=" + value);
            AiHelper.getInst().newDirectBuffer((long) i3, this.key, this.buffer, this.from.getValue(), value, this.status.getValue(), this.buffer.capacity());
        }
    }

    public T begin() {
        this.status = (AiStatus) update(this.status, AiStatus.BEGIN);
        return response();
    }

    public T cont() {
        this.status = (AiStatus) update(this.status, AiStatus.CONTINUE);
        return response();
    }

    public T data(String str) {
        return data(str.getBytes());
    }

    public T end() {
        this.status = (AiStatus) update(this.status, AiStatus.END);
        return response();
    }

    public T file(String str) {
        this.from = b.FILE;
        return data(str);
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        AiHelper.getInst().delBuilder(this.handle);
    }

    public T once() {
        this.status = (AiStatus) update(this.status, AiStatus.ONCE);
        return response();
    }

    public abstract void paramSync(int i3);

    public T status(AiStatus aiStatus) {
        this.status = (AiStatus) update(this.status, aiStatus);
        return response();
    }

    public void syncCtrl(int i3) {
        sync(i3);
        AiHelper.getInst().newBuilder(i3, this.key, this.handle);
    }

    public void syncDesc(int i3) {
        sync(i3);
        AiHelper.getInst().newDesc(i3, this.key, this.handle);
    }

    public abstract c type();

    public <P> P update(P p3, P p10) {
        if (p3 != p10) {
            this.updated = true;
        }
        return p10;
    }

    public O valid() {
        if (this.isData && this.buffer == null) {
            throw new InvalidParameterException();
        }
        return this.object;
    }

    public T data(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.buffer;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.buffer = byteBuffer;
        this.isData = true;
        return response();
    }

    public T file(ByteBuffer byteBuffer) {
        this.from = b.FILE;
        return data(byteBuffer);
    }

    public void sync(int i3, String str, Boolean bool) {
        AiHelper.getInst().newBoolean(i3, str, bool.booleanValue());
    }

    public T data(byte[] bArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        return data(byteBufferAllocateDirect);
    }

    public T file(byte[] bArr) {
        this.from = b.FILE;
        return data(bArr);
    }

    public void sync(int i3, String str, Double d10) {
        AiHelper.getInst().newDouble(i3, str, d10.doubleValue());
    }

    public void sync(int i3, String str, Integer num) {
        AiHelper.getInst().newInteger(i3, str, num.intValue());
    }

    public void sync(int i3, String str, byte[] bArr) {
        AiHelper.getInst().newBuffer(i3, str, bArr, b.MEM.getValue(), c.OTHER.getValue(), AiStatus.ONCE.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private T response() {
        return this;
    }
}
