package com.aliyun.alink.linksdk.alcs.coap;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.coap.option.BlockOption;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionSet;
import com.aliyun.alink.linksdk.tools.ALog;
import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AlcsCoAPMessage {
    public static final int MAX_MID = 65535;
    public static final int NONE = -1;
    private static final String TAG = "AlcsCoAPMessage";
    private volatile boolean acknowledged;
    private volatile byte[] bytes;
    private volatile boolean canceled;
    private InetAddress destination;
    private int destinationPort;
    private volatile boolean duplicate;
    private int multicast;
    private OptionSet options;
    private byte[] payload;
    private volatile boolean rejected;
    private volatile Throwable sendError;
    private volatile boolean sent;
    private InetAddress source;
    private int sourcePort;
    private volatile boolean timedOut;
    private volatile long timestamp;
    private AlcsCoAPConstant.Type type;
    private volatile int mid = -1;
    private volatile byte[] token = null;

    public AlcsCoAPMessage() {
    }

    public void cancel() {
        setCanceled(true);
    }

    public byte[] getBytes() {
        return this.bytes;
    }

    public InetAddress getDestination() {
        return this.destination;
    }

    public int getDestinationPort() {
        return this.destinationPort;
    }

    public int getMID() {
        return this.mid;
    }

    public OptionSet getOptions() {
        if (this.options == null) {
            this.options = new OptionSet();
        }
        return this.options;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public int getPayloadSize() {
        byte[] bArr = this.payload;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public String getPayloadString() {
        byte[] bArr = this.payload;
        return bArr == null ? "" : new String(bArr, AlcsCoAPConstant.UTF8_CHARSET);
    }

    public abstract int getRawCode();

    public int getRawType() {
        AlcsCoAPConstant.Type type = this.type;
        if (type != null) {
            return type.value;
        }
        return 0;
    }

    public Throwable getSendError() {
        return this.sendError;
    }

    public InetAddress getSource() {
        return this.source;
    }

    public int getSourcePort() {
        return this.sourcePort;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public byte[] getToken() {
        return this.token;
    }

    public String getTokenString() {
        return Utils.toHexString(getToken());
    }

    public AlcsCoAPConstant.Type getType() {
        return this.type;
    }

    public boolean hasBlock(BlockOption blockOption) {
        return getPayloadSize() > 0 && blockOption.getOffset() < getPayloadSize();
    }

    public boolean hasEmptyToken() {
        return this.token == null || this.token.length == 0;
    }

    public boolean hasMID() {
        return this.mid != -1;
    }

    public boolean isAcknowledged() {
        return this.acknowledged;
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean isConfirmable() {
        return getType() == AlcsCoAPConstant.Type.CON;
    }

    public boolean isDuplicate() {
        return this.duplicate;
    }

    public int isMulticast() {
        return this.multicast;
    }

    public boolean isRejected() {
        return this.rejected;
    }

    public boolean isSent() {
        return this.sent;
    }

    public boolean isTimedOut() {
        return this.timedOut;
    }

    public void removeMID() {
        setMID(-1);
    }

    public void setAcknowledged(boolean z10) {
        this.acknowledged = z10;
    }

    public void setBytes(byte[] bArr) {
        this.bytes = bArr;
    }

    public void setCanceled(boolean z10) {
        this.canceled = z10;
    }

    public AlcsCoAPMessage setConfirmable(boolean z10) {
        setType(z10 ? AlcsCoAPConstant.Type.CON : AlcsCoAPConstant.Type.NON);
        return this;
    }

    public AlcsCoAPMessage setDestination(InetAddress inetAddress) {
        this.destination = inetAddress;
        return this;
    }

    public AlcsCoAPMessage setDestinationPort(int i3) {
        this.destinationPort = i3;
        return this;
    }

    public void setDuplicate(boolean z10) {
        this.duplicate = z10;
    }

    public AlcsCoAPMessage setMID(int i3) {
        if (i3 <= 65535 && i3 >= -1) {
            this.mid = i3;
            return this;
        }
        ALog.e(TAG, "The MID must be an unsigned 16-bit number but was " + i3);
        return this;
    }

    public void setMulticast(int i3) {
        this.multicast = i3;
    }

    public AlcsCoAPMessage setOptions(OptionSet optionSet) {
        this.options = new OptionSet(optionSet);
        return this;
    }

    public AlcsCoAPMessage setPayload(String str) {
        if (str == null) {
            this.payload = null;
            return this;
        }
        setPayload(str.getBytes(AlcsCoAPConstant.UTF8_CHARSET));
        return this;
    }

    public void setRejected(boolean z10) {
        this.rejected = z10;
    }

    public void setSendError(Throwable th) {
        this.sendError = th;
    }

    public void setSent(boolean z10) {
        this.sent = z10;
    }

    public void setSource(InetAddress inetAddress) {
        this.source = inetAddress;
    }

    public void setSourcePort(int i3) {
        this.sourcePort = i3;
    }

    public void setTimedOut(boolean z10) {
        this.timedOut = z10;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setToken(byte[] bArr) {
        if (bArr == null || bArr.length <= 8) {
            this.token = bArr;
        } else {
            ALog.e(TAG, "Token length must be between 0 and 8 inclusive");
        }
    }

    public AlcsCoAPMessage setType(AlcsCoAPConstant.Type type) {
        this.type = type;
        return this;
    }

    public void setType(int i3) {
        this.type = AlcsCoAPConstant.Type.valueOf(i3);
    }

    public void setPayload(byte[] bArr) {
        this.payload = bArr;
    }

    public AlcsCoAPMessage(AlcsCoAPConstant.Type type) {
        this.type = type;
    }

    public void setToken(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 8) {
            return;
        }
        this.token = str.getBytes();
    }
}
