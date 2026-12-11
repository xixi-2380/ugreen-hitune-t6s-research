package io.netty.channel;

import androidx.appcompat.widget.d1;
import com.iflytek.sparkchain.utils.DataUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultMaxBytesRecvByteBufAllocator implements MaxBytesRecvByteBufAllocator {
    private volatile int maxBytesPerIndividualRead;
    private volatile int maxBytesPerRead;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class HandleImpl implements RecvByteBufAllocator.ExtendedHandle {
        private int attemptBytesRead;
        private int bytesToRead;
        private final UncheckedBooleanSupplier defaultMaybeMoreSupplier;
        private int individualReadMax;
        private int lastBytesRead;

        private HandleImpl() {
            this.defaultMaybeMoreSupplier = new UncheckedBooleanSupplier() { // from class: io.netty.channel.DefaultMaxBytesRecvByteBufAllocator.HandleImpl.1
                @Override // io.netty.util.UncheckedBooleanSupplier, io.netty.util.BooleanSupplier
                public boolean get() {
                    return HandleImpl.this.attemptBytesRead == HandleImpl.this.lastBytesRead;
                }
            };
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
            return byteBufAllocator.ioBuffer(guess());
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public void attemptedBytesRead(int i3) {
            this.attemptBytesRead = i3;
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public boolean continueReading() {
            return continueReading(this.defaultMaybeMoreSupplier);
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public int guess() {
            return Math.min(this.individualReadMax, this.bytesToRead);
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public void lastBytesRead(int i3) {
            this.lastBytesRead = i3;
            this.bytesToRead -= i3;
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public void reset(ChannelConfig channelConfig) {
            this.bytesToRead = DefaultMaxBytesRecvByteBufAllocator.this.maxBytesPerRead();
            this.individualReadMax = DefaultMaxBytesRecvByteBufAllocator.this.maxBytesPerIndividualRead();
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public int attemptedBytesRead() {
            return this.attemptBytesRead;
        }

        @Override // io.netty.channel.RecvByteBufAllocator.ExtendedHandle
        public boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier) {
            return this.bytesToRead > 0 && uncheckedBooleanSupplier.get();
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public int lastBytesRead() {
            return this.lastBytesRead;
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public void readComplete() {
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public void incMessagesRead(int i3) {
        }
    }

    public DefaultMaxBytesRecvByteBufAllocator() {
        this(DataUtil.SIZE_64K, DataUtil.SIZE_64K);
    }

    private static void checkMaxBytesPerReadPair(int i3, int i10) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(d1.m(i3, "maxBytesPerRead: ", " (expected: > 0)"));
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException(d1.m(i10, "maxBytesPerIndividualRead: ", " (expected: > 0)"));
        }
        if (i3 < i10) {
            throw new IllegalArgumentException(d1.k(i10, i3, "maxBytesPerRead cannot be less than maxBytesPerIndividualRead (", "): "));
        }
    }

    @Override // io.netty.channel.RecvByteBufAllocator
    public RecvByteBufAllocator.Handle newHandle() {
        return new HandleImpl();
    }

    public DefaultMaxBytesRecvByteBufAllocator(int i3, int i10) {
        checkMaxBytesPerReadPair(i3, i10);
        this.maxBytesPerRead = i3;
        this.maxBytesPerIndividualRead = i10;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public int maxBytesPerIndividualRead() {
        return this.maxBytesPerIndividualRead;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public int maxBytesPerRead() {
        return this.maxBytesPerRead;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public synchronized Map.Entry<Integer, Integer> maxBytesPerReadPair() {
        return new AbstractMap.SimpleEntry(Integer.valueOf(this.maxBytesPerRead), Integer.valueOf(this.maxBytesPerIndividualRead));
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int i3) {
        if (i3 > 0) {
            synchronized (this) {
                try {
                    int iMaxBytesPerRead = maxBytesPerRead();
                    if (i3 > iMaxBytesPerRead) {
                        throw new IllegalArgumentException("maxBytesPerIndividualRead cannot be greater than maxBytesPerRead (" + iMaxBytesPerRead + "): " + i3);
                    }
                    this.maxBytesPerIndividualRead = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(d1.m(i3, "maxBytesPerIndividualRead: ", " (expected: > 0)"));
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerRead(int i3) {
        if (i3 > 0) {
            synchronized (this) {
                try {
                    int iMaxBytesPerIndividualRead = maxBytesPerIndividualRead();
                    if (i3 < iMaxBytesPerIndividualRead) {
                        throw new IllegalArgumentException("maxBytesPerRead cannot be less than maxBytesPerIndividualRead (" + iMaxBytesPerIndividualRead + "): " + i3);
                    }
                    this.maxBytesPerRead = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(d1.m(i3, "maxBytesPerRead: ", " (expected: > 0)"));
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerReadPair(int i3, int i10) {
        checkMaxBytesPerReadPair(i3, i10);
        synchronized (this) {
            this.maxBytesPerRead = i3;
            this.maxBytesPerIndividualRead = i10;
        }
        return this;
    }
}
