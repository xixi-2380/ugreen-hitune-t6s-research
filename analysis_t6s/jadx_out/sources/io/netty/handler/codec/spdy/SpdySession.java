package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelPromise;
import io.netty.util.internal.PlatformDependent;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SpdySession {
    private final AtomicInteger receiveWindowSize;
    private final AtomicInteger sendWindowSize;
    private final AtomicInteger activeLocalStreams = new AtomicInteger();
    private final AtomicInteger activeRemoteStreams = new AtomicInteger();
    private final Map<Integer, StreamState> activeStreams = PlatformDependent.newConcurrentHashMap();
    private final StreamComparator streamComparator = new StreamComparator();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class PendingWrite {
        final ChannelPromise promise;
        final SpdyDataFrame spdyDataFrame;

        public PendingWrite(SpdyDataFrame spdyDataFrame, ChannelPromise channelPromise) {
            this.spdyDataFrame = spdyDataFrame;
            this.promise = channelPromise;
        }

        public void fail(Throwable th) {
            this.spdyDataFrame.release();
            this.promise.setFailure(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class StreamComparator implements Comparator<Integer> {
        public StreamComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            int priority = ((StreamState) SpdySession.this.activeStreams.get(num)).getPriority() - ((StreamState) SpdySession.this.activeStreams.get(num2)).getPriority();
            return priority != 0 ? priority : num.intValue() - num2.intValue();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class StreamState {
        private boolean localSideClosed;
        private final Queue<PendingWrite> pendingWriteQueue = new ConcurrentLinkedQueue();
        private final byte priority;
        private final AtomicInteger receiveWindowSize;
        private int receiveWindowSizeLowerBound;
        private boolean receivedReply;
        private boolean remoteSideClosed;
        private final AtomicInteger sendWindowSize;

        public StreamState(byte b10, boolean z10, boolean z11, int i3, int i10) {
            this.priority = b10;
            this.remoteSideClosed = z10;
            this.localSideClosed = z11;
            this.sendWindowSize = new AtomicInteger(i3);
            this.receiveWindowSize = new AtomicInteger(i10);
        }

        public void clearPendingWrites(Throwable th) {
            while (true) {
                PendingWrite pendingWritePoll = this.pendingWriteQueue.poll();
                if (pendingWritePoll == null) {
                    return;
                } else {
                    pendingWritePoll.fail(th);
                }
            }
        }

        public void closeLocalSide() {
            this.localSideClosed = true;
        }

        public void closeRemoteSide() {
            this.remoteSideClosed = true;
        }

        public PendingWrite getPendingWrite() {
            return this.pendingWriteQueue.peek();
        }

        public byte getPriority() {
            return this.priority;
        }

        public int getReceiveWindowSizeLowerBound() {
            return this.receiveWindowSizeLowerBound;
        }

        public int getSendWindowSize() {
            return this.sendWindowSize.get();
        }

        public boolean hasReceivedReply() {
            return this.receivedReply;
        }

        public boolean isLocalSideClosed() {
            return this.localSideClosed;
        }

        public boolean isRemoteSideClosed() {
            return this.remoteSideClosed;
        }

        public boolean putPendingWrite(PendingWrite pendingWrite) {
            return this.pendingWriteQueue.offer(pendingWrite);
        }

        public void receivedReply() {
            this.receivedReply = true;
        }

        public PendingWrite removePendingWrite() {
            return this.pendingWriteQueue.poll();
        }

        public void setReceiveWindowSizeLowerBound(int i3) {
            this.receiveWindowSizeLowerBound = i3;
        }

        public int updateReceiveWindowSize(int i3) {
            return this.receiveWindowSize.addAndGet(i3);
        }

        public int updateSendWindowSize(int i3) {
            return this.sendWindowSize.addAndGet(i3);
        }
    }

    public SpdySession(int i3, int i10) {
        this.sendWindowSize = new AtomicInteger(i3);
        this.receiveWindowSize = new AtomicInteger(i10);
    }

    private StreamState removeActiveStream(int i3, boolean z10) {
        StreamState streamStateRemove = this.activeStreams.remove(Integer.valueOf(i3));
        if (streamStateRemove != null) {
            if (z10) {
                this.activeRemoteStreams.decrementAndGet();
                return streamStateRemove;
            }
            this.activeLocalStreams.decrementAndGet();
        }
        return streamStateRemove;
    }

    public void acceptStream(int i3, byte b10, boolean z10, boolean z11, int i10, int i11, boolean z12) {
        if (!(z10 && z11) && this.activeStreams.put(Integer.valueOf(i3), new StreamState(b10, z10, z11, i10, i11)) == null) {
            if (z12) {
                this.activeRemoteStreams.incrementAndGet();
            } else {
                this.activeLocalStreams.incrementAndGet();
            }
        }
    }

    public Map<Integer, StreamState> activeStreams() {
        TreeMap treeMap = new TreeMap(this.streamComparator);
        treeMap.putAll(this.activeStreams);
        return treeMap;
    }

    public void closeLocalSide(int i3, boolean z10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        if (streamState != null) {
            streamState.closeLocalSide();
            if (streamState.isRemoteSideClosed()) {
                removeActiveStream(i3, z10);
            }
        }
    }

    public void closeRemoteSide(int i3, boolean z10) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        if (streamState != null) {
            streamState.closeRemoteSide();
            if (streamState.isLocalSideClosed()) {
                removeActiveStream(i3, z10);
            }
        }
    }

    public PendingWrite getPendingWrite(int i3) {
        PendingWrite pendingWrite;
        if (i3 != 0) {
            StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
            if (streamState != null) {
                return streamState.getPendingWrite();
            }
            return null;
        }
        Iterator<Map.Entry<Integer, StreamState>> it = activeStreams().entrySet().iterator();
        while (it.hasNext()) {
            StreamState value = it.next().getValue();
            if (value.getSendWindowSize() > 0 && (pendingWrite = value.getPendingWrite()) != null) {
                return pendingWrite;
            }
        }
        return null;
    }

    public int getReceiveWindowSizeLowerBound(int i3) {
        StreamState streamState;
        if (i3 == 0 || (streamState = this.activeStreams.get(Integer.valueOf(i3))) == null) {
            return 0;
        }
        return streamState.getReceiveWindowSizeLowerBound();
    }

    public int getSendWindowSize(int i3) {
        if (i3 == 0) {
            return this.sendWindowSize.get();
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        if (streamState != null) {
            return streamState.getSendWindowSize();
        }
        return -1;
    }

    public boolean hasReceivedReply(int i3) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        return streamState != null && streamState.hasReceivedReply();
    }

    public boolean isActiveStream(int i3) {
        return this.activeStreams.containsKey(Integer.valueOf(i3));
    }

    public boolean isLocalSideClosed(int i3) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        return streamState == null || streamState.isLocalSideClosed();
    }

    public boolean isRemoteSideClosed(int i3) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        return streamState == null || streamState.isRemoteSideClosed();
    }

    public boolean noActiveStreams() {
        return this.activeStreams.isEmpty();
    }

    public int numActiveStreams(boolean z10) {
        return z10 ? this.activeRemoteStreams.get() : this.activeLocalStreams.get();
    }

    public boolean putPendingWrite(int i3, PendingWrite pendingWrite) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        return streamState != null && streamState.putPendingWrite(pendingWrite);
    }

    public void receivedReply(int i3) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        if (streamState != null) {
            streamState.receivedReply();
        }
    }

    public PendingWrite removePendingWrite(int i3) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        if (streamState != null) {
            return streamState.removePendingWrite();
        }
        return null;
    }

    public void removeStream(int i3, Throwable th, boolean z10) {
        StreamState streamStateRemoveActiveStream = removeActiveStream(i3, z10);
        if (streamStateRemoveActiveStream != null) {
            streamStateRemoveActiveStream.clearPendingWrites(th);
        }
    }

    public void updateAllReceiveWindowSizes(int i3) {
        for (StreamState streamState : this.activeStreams.values()) {
            streamState.updateReceiveWindowSize(i3);
            if (i3 < 0) {
                streamState.setReceiveWindowSizeLowerBound(i3);
            }
        }
    }

    public void updateAllSendWindowSizes(int i3) {
        Iterator<StreamState> it = this.activeStreams.values().iterator();
        while (it.hasNext()) {
            it.next().updateSendWindowSize(i3);
        }
    }

    public int updateReceiveWindowSize(int i3, int i10) {
        if (i3 == 0) {
            return this.receiveWindowSize.addAndGet(i10);
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        if (streamState == null) {
            return -1;
        }
        if (i10 > 0) {
            streamState.setReceiveWindowSizeLowerBound(0);
        }
        return streamState.updateReceiveWindowSize(i10);
    }

    public int updateSendWindowSize(int i3, int i10) {
        if (i3 == 0) {
            return this.sendWindowSize.addAndGet(i10);
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i3));
        if (streamState != null) {
            return streamState.updateSendWindowSize(i10);
        }
        return -1;
    }
}
