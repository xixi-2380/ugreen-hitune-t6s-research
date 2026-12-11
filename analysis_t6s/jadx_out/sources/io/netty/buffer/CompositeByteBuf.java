package io.netty.buffer;

import D0.c;
import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class CompositeByteBuf extends AbstractReferenceCountedByteBuf implements Iterable<ByteBuf> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ByteBufAllocator alloc;
    private final ComponentList components;
    private final boolean direct;
    private boolean freed;
    private final int maxNumComponents;
    private static final ByteBuffer EMPTY_NIO_BUFFER = Unpooled.EMPTY_BUFFER.nioBuffer();
    private static final Iterator<ByteBuf> EMPTY_ITERATOR = Collections.EMPTY_LIST.iterator();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Component {
        final ByteBuf buf;
        int endOffset;
        final int length;
        int offset;

        public Component(ByteBuf byteBuf) {
            this.buf = byteBuf;
            this.length = byteBuf.readableBytes();
        }

        public void freeIfNecessary() {
            this.buf.release();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ComponentList extends ArrayList<Component> {
        public ComponentList(int i3) {
            super(i3);
        }

        @Override // java.util.ArrayList, java.util.AbstractList
        public void removeRange(int i3, int i10) {
            super.removeRange(i3, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class CompositeByteBufIterator implements Iterator<ByteBuf> {
        private int index;
        private final int size;

        private CompositeByteBufIterator() {
            this.size = CompositeByteBuf.this.components.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.size > this.index;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-Only");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ByteBuf next() {
            if (this.size != CompositeByteBuf.this.components.size()) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            try {
                ComponentList componentList = CompositeByteBuf.this.components;
                int i3 = this.index;
                this.index = i3 + 1;
                return componentList.get(i3).buf;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i3) {
        super(Integer.MAX_VALUE);
        if (byteBufAllocator == null) {
            throw new NullPointerException("alloc");
        }
        this.alloc = byteBufAllocator;
        this.direct = z10;
        this.maxNumComponents = i3;
        this.components = newList(i3);
    }

    private int addComponent0(boolean z10, int i3, ByteBuf byteBuf) {
        boolean zAdd = false;
        try {
            checkComponentIndex(i3);
            int i10 = byteBuf.readableBytes();
            Component component = new Component(byteBuf.order(ByteOrder.BIG_ENDIAN).slice());
            if (i3 == this.components.size()) {
                zAdd = this.components.add(component);
                if (i3 == 0) {
                    component.endOffset = i10;
                } else {
                    int i11 = this.components.get(i3 - 1).endOffset;
                    component.offset = i11;
                    component.endOffset = i11 + i10;
                }
            } else {
                this.components.add(i3, component);
                zAdd = true;
                if (i10 != 0) {
                    updateComponentOffsets(i3);
                }
            }
            if (z10) {
                writerIndex(writerIndex() + byteBuf.readableBytes());
            }
            return i3;
        } finally {
            if (!zAdd) {
                byteBuf.release();
            }
        }
    }

    private int addComponents0(boolean z10, int i3, ByteBuf[] byteBufArr, int i10, int i11) throws Throwable {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        try {
            checkComponentIndex(i3);
            while (i10 < i11) {
                int i12 = i10 + 1;
                try {
                    ByteBuf byteBuf = byteBufArr[i10];
                    if (byteBuf == null) {
                        i10 = i12;
                        break;
                    }
                    i3 = addComponent0(z10, i3, byteBuf) + 1;
                    int size = this.components.size();
                    if (i3 > size) {
                        i3 = size;
                    }
                    i10 = i12;
                } catch (Throwable th) {
                    th = th;
                    i10 = i12;
                    while (i10 < i11) {
                        ByteBuf byteBuf2 = byteBufArr[i10];
                        if (byteBuf2 != null) {
                            try {
                                byteBuf2.release();
                            } catch (Throwable unused) {
                            }
                        }
                        i10++;
                    }
                    throw th;
                }
            }
            while (i10 < i11) {
                ByteBuf byteBuf3 = byteBufArr[i10];
                if (byteBuf3 != null) {
                    try {
                        byteBuf3.release();
                    } catch (Throwable unused2) {
                    }
                }
                i10++;
            }
            return i3;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private ByteBuf allocBuffer(int i3) {
        return this.direct ? alloc().directBuffer(i3) : alloc().heapBuffer(i3);
    }

    private void checkComponentIndex(int i3) {
        ensureAccessible();
        if (i3 < 0 || i3 > this.components.size()) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d (expected: >= 0 && <= numComponents(%d))", Integer.valueOf(i3), Integer.valueOf(this.components.size())));
        }
    }

    private void consolidateIfNeeded() {
        int size = this.components.size();
        if (size > this.maxNumComponents) {
            ByteBuf byteBufAllocBuffer = allocBuffer(this.components.get(size - 1).endOffset);
            for (int i3 = 0; i3 < size; i3++) {
                Component component = this.components.get(i3);
                byteBufAllocBuffer.writeBytes(component.buf);
                component.freeIfNecessary();
            }
            Component component2 = new Component(byteBufAllocBuffer);
            component2.endOffset = component2.length;
            this.components.clear();
            this.components.add(component2);
        }
    }

    private void copyTo(int i3, int i10, int i11, ByteBuf byteBuf) {
        int i12 = 0;
        while (i10 > 0) {
            Component component = this.components.get(i11);
            ByteBuf byteBuf2 = component.buf;
            int i13 = i3 - component.offset;
            int iMin = Math.min(i10, byteBuf2.capacity() - i13);
            byteBuf2.getBytes(i13, byteBuf, i12, iMin);
            i3 += iMin;
            i12 += iMin;
            i10 -= iMin;
            i11++;
        }
        byteBuf.writerIndex(byteBuf.capacity());
    }

    private Component findComponent(int i3) {
        checkIndex(i3);
        int size = this.components.size();
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            Component component = this.components.get(i11);
            if (i3 >= component.endOffset) {
                i10 = i11 + 1;
            } else {
                if (i3 >= component.offset) {
                    return component;
                }
                size = i11 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private static ComponentList newList(int i3) {
        return new ComponentList(Math.min(16, i3));
    }

    private void updateComponentOffsets(int i3) {
        int size = this.components.size();
        if (size <= i3) {
            return;
        }
        Component component = this.components.get(i3);
        if (i3 == 0) {
            component.offset = 0;
            component.endOffset = component.length;
            i3++;
        }
        while (i3 < size) {
            Component component2 = this.components.get(i3 - 1);
            Component component3 = this.components.get(i3);
            int i10 = component2.endOffset;
            component3.offset = i10;
            component3.endOffset = i10 + component3.length;
            i3++;
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i3) {
        Component componentFindComponent = findComponent(i3);
        return componentFindComponent.buf.getByte(i3 - componentFindComponent.offset);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 4 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getInt(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i3 + 2) & 65535) | ((_getShort(i3) & 65535) << 16);
        }
        return ((_getShort(i3 + 2) & 65535) << 16) | (_getShort(i3) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 4 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getIntLE(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i3 + 2) & 65535) << 16) | (_getShortLE(i3) & 65535);
        }
        return (_getShortLE(i3 + 2) & 65535) | ((_getShortLE(i3) & 65535) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 8 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getLong(i3 - componentFindComponent.offset);
        }
        return order() == ByteOrder.BIG_ENDIAN ? ((((long) _getInt(i3)) & 4294967295L) << 32) | (((long) _getInt(i3 + 4)) & 4294967295L) : (((long) _getInt(i3)) & 4294967295L) | ((4294967295L & ((long) _getInt(i3 + 4))) << 32);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 8 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getLongLE(i3 - componentFindComponent.offset);
        }
        return order() == ByteOrder.BIG_ENDIAN ? (((long) _getIntLE(i3)) & 4294967295L) | ((4294967295L & ((long) _getIntLE(i3 + 4))) << 32) : ((((long) _getIntLE(i3)) & 4294967295L) << 32) | (((long) _getIntLE(i3 + 4)) & 4294967295L);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 2 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getShort(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i3 + 1) & 255) | ((_getByte(i3) & 255) << 8));
        }
        return (short) (((_getByte(i3 + 1) & 255) << 8) | (_getByte(i3) & 255));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 2 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getShortLE(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i3 + 1) & 255) << 8) | (_getByte(i3) & 255));
        }
        return (short) ((_getByte(i3 + 1) & 255) | ((_getByte(i3) & 255) << 8));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 3 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getUnsignedMedium(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i3 + 2) & 255) | ((_getShort(i3) & 65535) << 8);
        }
        return ((_getByte(i3 + 2) & 255) << 16) | (_getShort(i3) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i3) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 3 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getUnsignedMediumLE(i3 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i3 + 2) & 255) << 16) | (_getShortLE(i3) & 65535);
        }
        return (_getByte(i3 + 2) & 255) | ((_getShortLE(i3) & 65535) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i3, int i10) {
        setByte(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i3, int i10) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 4 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setInt(i3 - componentFindComponent.offset, i10);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i3, (short) (i10 >>> 16));
            _setShort(i3 + 2, (short) i10);
        } else {
            _setShort(i3, (short) i10);
            _setShort(i3 + 2, (short) (i10 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i3, int i10) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 4 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setIntLE(i3 - componentFindComponent.offset, i10);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i3, (short) i10);
            _setShortLE(i3 + 2, (short) (i10 >>> 16));
        } else {
            _setShortLE(i3, (short) (i10 >>> 16));
            _setShortLE(i3 + 2, (short) i10);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i3, long j) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 8 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setLong(i3 - componentFindComponent.offset, j);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setInt(i3, (int) (j >>> 32));
            _setInt(i3 + 4, (int) j);
        } else {
            _setInt(i3, (int) j);
            _setInt(i3 + 4, (int) (j >>> 32));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i3, long j) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 8 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setLongLE(i3 - componentFindComponent.offset, j);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setIntLE(i3, (int) j);
            _setIntLE(i3 + 4, (int) (j >>> 32));
        } else {
            _setIntLE(i3, (int) (j >>> 32));
            _setIntLE(i3 + 4, (int) j);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i3, int i10) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 3 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setMedium(i3 - componentFindComponent.offset, i10);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i3, (short) (i10 >> 8));
            _setByte(i3 + 2, (byte) i10);
        } else {
            _setShort(i3, (short) i10);
            _setByte(i3 + 2, (byte) (i10 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i3, int i10) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 3 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setMediumLE(i3 - componentFindComponent.offset, i10);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i3, (short) i10);
            _setByte(i3 + 2, (byte) (i10 >>> 16));
        } else {
            _setShortLE(i3, (short) (i10 >> 8));
            _setByte(i3 + 2, (byte) i10);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i3, int i10) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 2 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setShort(i3 - componentFindComponent.offset, i10);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i3, (byte) (i10 >>> 8));
            _setByte(i3 + 1, (byte) i10);
        } else {
            _setByte(i3, (byte) i10);
            _setByte(i3 + 1, (byte) (i10 >>> 8));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i3, int i10) {
        Component componentFindComponent = findComponent(i3);
        if (i3 + 2 <= componentFindComponent.endOffset) {
            componentFindComponent.buf.setShortLE(i3 - componentFindComponent.offset, i10);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i3, (byte) i10);
            _setByte(i3 + 1, (byte) (i10 >>> 8));
        } else {
            _setByte(i3, (byte) (i10 >>> 8));
            _setByte(i3 + 1, (byte) i10);
        }
    }

    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        return addComponent(false, byteBuf);
    }

    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        return addComponents(false, byteBufArr);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        int size = this.components.size();
        if (size == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (size == 1) {
            return this.components.get(0).buf.array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        int size = this.components.size();
        if (size == 0) {
            return 0;
        }
        if (size == 1) {
            return this.components.get(0).buf.arrayOffset();
        }
        throw new UnsupportedOperationException();
    }

    public ByteBuf component(int i3) {
        return internalComponent(i3).duplicate();
    }

    public ByteBuf componentAtOffset(int i3) {
        return internalComponentAtOffset(i3).duplicate();
    }

    public CompositeByteBuf consolidate() {
        ensureAccessible();
        int iNumComponents = numComponents();
        if (iNumComponents <= 1) {
            return this;
        }
        ByteBuf byteBufAllocBuffer = allocBuffer(this.components.get(iNumComponents - 1).endOffset);
        for (int i3 = 0; i3 < iNumComponents; i3++) {
            Component component = this.components.get(i3);
            byteBufAllocBuffer.writeBytes(component.buf);
            component.freeIfNecessary();
        }
        this.components.clear();
        this.components.add(new Component(byteBufAllocBuffer));
        updateComponentOffsets(0);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i3, int i10) {
        checkIndex(i3, i10);
        ByteBuf byteBufAllocBuffer = allocBuffer(i10);
        if (i10 != 0) {
            copyTo(i3, i10, toComponentIndex(i3), byteBufAllocBuffer);
        }
        return byteBufAllocBuffer;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public void deallocate() {
        if (this.freed) {
            return;
        }
        this.freed = true;
        int size = this.components.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.components.get(i3).freeIfNecessary();
        }
    }

    public List<ByteBuf> decompose(int i3, int i10) {
        checkIndex(i3, i10);
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        int componentIndex = toComponentIndex(i3);
        ArrayList arrayList = new ArrayList(this.components.size());
        Component component = this.components.get(componentIndex);
        ByteBuf byteBufDuplicate = component.buf.duplicate();
        byteBufDuplicate.readerIndex(i3 - component.offset);
        do {
            int i11 = byteBufDuplicate.readableBytes();
            if (i10 <= i11) {
                byteBufDuplicate.writerIndex(byteBufDuplicate.readerIndex() + i10);
                arrayList.add(byteBufDuplicate);
                break;
            }
            arrayList.add(byteBufDuplicate);
            i10 -= i11;
            componentIndex++;
            byteBufDuplicate = this.components.get(componentIndex).buf.duplicate();
        } while (i10 > 0);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList.set(i12, ((ByteBuf) arrayList.get(i12)).slice());
        }
        return arrayList;
    }

    public CompositeByteBuf discardReadComponents() {
        ensureAccessible();
        int i3 = readerIndex();
        if (i3 == 0) {
            return this;
        }
        int iWriterIndex = writerIndex();
        if (i3 == iWriterIndex && iWriterIndex == capacity()) {
            int size = this.components.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.components.get(i10).freeIfNecessary();
            }
            this.components.clear();
            setIndex(0, 0);
            adjustMarkers(i3);
            return this;
        }
        int componentIndex = toComponentIndex(i3);
        for (int i11 = 0; i11 < componentIndex; i11++) {
            this.components.get(i11).freeIfNecessary();
        }
        this.components.removeRange(0, componentIndex);
        int i12 = this.components.get(0).offset;
        updateComponentOffsets(0);
        setIndex(i3 - i12, iWriterIndex - i12);
        adjustMarkers(i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i3) {
        return _getByte(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        int size = this.components.size();
        if (size == 0) {
            return true;
        }
        if (size != 1) {
            return false;
        }
        return this.components.get(0).buf.hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        int size = this.components.size();
        if (size == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (size != 1) {
            return false;
        }
        return this.components.get(0).buf.hasMemoryAddress();
    }

    public ByteBuf internalComponent(int i3) {
        checkComponentIndex(i3);
        return this.components.get(i3).buf;
    }

    public ByteBuf internalComponentAtOffset(int i3) {
        return findComponent(i3).buf;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i3, int i10) {
        int size = this.components.size();
        if (size == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (size == 1) {
            return this.components.get(0).buf.internalNioBuffer(i3, i10);
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        int size = this.components.size();
        if (size == 0) {
            return false;
        }
        for (int i3 = 0; i3 < size; i3++) {
            if (!this.components.get(i3).buf.isDirect()) {
                return false;
            }
        }
        return true;
    }

    public Iterator<ByteBuf> iterator() {
        ensureAccessible();
        return this.components.isEmpty() ? EMPTY_ITERATOR : new CompositeByteBufIterator();
    }

    public int maxNumComponents() {
        return this.maxNumComponents;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        int size = this.components.size();
        if (size == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (size == 1) {
            return this.components.get(0).buf.memoryAddress();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i3, int i10) {
        checkIndex(i3, i10);
        int size = this.components.size();
        if (size == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (size == 1 && this.components.get(0).buf.nioBufferCount() == 1) {
            return this.components.get(0).buf.nioBuffer(i3, i10);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i10).order(order());
        for (ByteBuffer byteBuffer : nioBuffers(i3, i10)) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        int size = this.components.size();
        if (size == 0) {
            return 1;
        }
        if (size == 1) {
            return this.components.get(0).buf.nioBufferCount();
        }
        int size2 = this.components.size();
        int iNioBufferCount = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            iNioBufferCount += this.components.get(i3).buf.nioBufferCount();
        }
        return iNioBufferCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i3, int i10) {
        checkIndex(i3, i10);
        if (i10 == 0) {
            return new ByteBuffer[]{EMPTY_NIO_BUFFER};
        }
        ArrayList arrayList = new ArrayList(this.components.size());
        int componentIndex = toComponentIndex(i3);
        while (i10 > 0) {
            Component component = this.components.get(componentIndex);
            ByteBuf byteBuf = component.buf;
            int i11 = i3 - component.offset;
            int iMin = Math.min(i10, byteBuf.capacity() - i11);
            int iNioBufferCount = byteBuf.nioBufferCount();
            if (iNioBufferCount == 0) {
                throw new UnsupportedOperationException();
            }
            if (iNioBufferCount != 1) {
                Collections.addAll(arrayList, byteBuf.nioBuffers(i11, iMin));
            } else {
                arrayList.add(byteBuf.nioBuffer(i11, iMin));
            }
            i3 += iMin;
            i10 -= iMin;
            componentIndex++;
        }
        return (ByteBuffer[]) arrayList.toArray(new ByteBuffer[arrayList.size()]);
    }

    public int numComponents() {
        return this.components.size();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    public CompositeByteBuf removeComponent(int i3) {
        checkComponentIndex(i3);
        Component componentRemove = this.components.remove(i3);
        componentRemove.freeIfNecessary();
        if (componentRemove.length > 0) {
            updateComponentOffsets(i3);
        }
        return this;
    }

    public CompositeByteBuf removeComponents(int i3, int i10) {
        checkComponentIndex(i3, i10);
        if (i10 != 0) {
            int i11 = i10 + i3;
            boolean z10 = false;
            for (int i12 = i3; i12 < i11; i12++) {
                Component component = this.components.get(i12);
                if (component.length > 0) {
                    z10 = true;
                }
                component.freeIfNecessary();
            }
            this.components.removeRange(i3, i11);
            if (z10) {
                updateComponentOffsets(i3);
            }
        }
        return this;
    }

    public int toByteIndex(int i3) {
        checkComponentIndex(i3);
        return this.components.get(i3).offset;
    }

    public int toComponentIndex(int i3) {
        checkIndex(i3);
        int size = this.components.size();
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            Component component = this.components.get(i11);
            if (i3 >= component.endOffset) {
                i10 = i11 + 1;
            } else {
                if (i3 >= component.offset) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public String toString() {
        StringBuilder sbR = c.r(AbstractC1141j.l(1, 0, super.toString()), ", components=");
        sbR.append(this.components.size());
        sbR.append(')');
        return sbR.toString();
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch() {
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    public CompositeByteBuf addComponent(int i3, ByteBuf byteBuf) {
        return addComponent(false, i3, byteBuf);
    }

    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        return addComponents(false, iterable);
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        int size = this.components.size();
        if (size == 0) {
            return 0;
        }
        return this.components.get(size - 1).endOffset;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf clear() {
        return (CompositeByteBuf) super.clear();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardReadBytes() {
        ensureAccessible();
        int i3 = readerIndex();
        if (i3 == 0) {
            return this;
        }
        int iWriterIndex = writerIndex();
        if (i3 == iWriterIndex && iWriterIndex == capacity()) {
            int size = this.components.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.components.get(i10).freeIfNecessary();
            }
            this.components.clear();
            setIndex(0, 0);
            adjustMarkers(i3);
            return this;
        }
        int componentIndex = toComponentIndex(i3);
        for (int i11 = 0; i11 < componentIndex; i11++) {
            this.components.get(i11).freeIfNecessary();
        }
        Component component = this.components.get(componentIndex);
        int i12 = i3 - component.offset;
        int i13 = component.length;
        if (i12 == i13) {
            componentIndex++;
        } else {
            this.components.set(componentIndex, new Component(component.buf.slice(i12, i13 - i12)));
        }
        this.components.removeRange(0, componentIndex);
        updateComponentOffsets(0);
        setIndex(0, iWriterIndex - i3);
        adjustMarkers(i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardSomeReadBytes() {
        return discardReadComponents();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf ensureWritable(int i3) {
        return (CompositeByteBuf) super.ensureWritable(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markReaderIndex() {
        return (CompositeByteBuf) super.markReaderIndex();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markWriterIndex() {
        return (CompositeByteBuf) super.markWriterIndex();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readerIndex(int i3) {
        return (CompositeByteBuf) super.readerIndex(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetReaderIndex() {
        return (CompositeByteBuf) super.resetReaderIndex();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetWriterIndex() {
        return (CompositeByteBuf) super.resetWriterIndex();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBoolean(int i3, boolean z10) {
        return (CompositeByteBuf) super.setBoolean(i3, z10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setByte(int i3, int i10) {
        Component componentFindComponent = findComponent(i3);
        componentFindComponent.buf.setByte(i3 - componentFindComponent.offset, i10);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setChar(int i3, int i10) {
        return (CompositeByteBuf) super.setChar(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setDouble(int i3, double d10) {
        return (CompositeByteBuf) super.setDouble(i3, d10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setFloat(int i3, float f10) {
        return (CompositeByteBuf) super.setFloat(i3, f10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setIndex(int i3, int i10) {
        return (CompositeByteBuf) super.setIndex(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setInt(int i3, int i10) {
        return (CompositeByteBuf) super.setInt(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setLong(int i3, long j) {
        return (CompositeByteBuf) super.setLong(i3, j);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setMedium(int i3, int i10) {
        return (CompositeByteBuf) super.setMedium(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setShort(int i3, int i10) {
        return (CompositeByteBuf) super.setShort(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setZero(int i3, int i10) {
        return (CompositeByteBuf) super.setZero(i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf skipBytes(int i3) {
        return (CompositeByteBuf) super.skipBytes(i3);
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch(Object obj) {
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBoolean(boolean z10) {
        return (CompositeByteBuf) super.writeBoolean(z10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeByte(int i3) {
        return (CompositeByteBuf) super.writeByte(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeChar(int i3) {
        return (CompositeByteBuf) super.writeChar(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeDouble(double d10) {
        return (CompositeByteBuf) super.writeDouble(d10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeFloat(float f10) {
        return (CompositeByteBuf) super.writeFloat(f10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeInt(int i3) {
        return (CompositeByteBuf) super.writeInt(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeLong(long j) {
        return (CompositeByteBuf) super.writeLong(j);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeMedium(int i3) {
        return (CompositeByteBuf) super.writeMedium(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeShort(int i3) {
        return (CompositeByteBuf) super.writeShort(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeZero(int i3) {
        return (CompositeByteBuf) super.writeZero(i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writerIndex(int i3) {
        return (CompositeByteBuf) super.writerIndex(i3);
    }

    public CompositeByteBuf addComponent(boolean z10, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z10, this.components.size(), byteBuf);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(boolean z10, ByteBuf... byteBufArr) throws Throwable {
        addComponents0(z10, this.components.size(), byteBufArr, 0, byteBufArr.length);
        consolidateIfNeeded();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf capacity(int i3) {
        checkNewCapacity(i3);
        int iCapacity = capacity();
        if (i3 > iCapacity) {
            int i10 = i3 - iCapacity;
            if (this.components.size() < this.maxNumComponents) {
                ByteBuf byteBufAllocBuffer = allocBuffer(i10);
                byteBufAllocBuffer.setIndex(0, i10);
                addComponent0(false, this.components.size(), byteBufAllocBuffer);
                return this;
            }
            ByteBuf byteBufAllocBuffer2 = allocBuffer(i10);
            byteBufAllocBuffer2.setIndex(0, i10);
            addComponent0(false, this.components.size(), byteBufAllocBuffer2);
            consolidateIfNeeded();
            return this;
        }
        if (i3 < iCapacity) {
            int i11 = iCapacity - i3;
            ComponentList componentList = this.components;
            ListIterator<Component> listIterator = componentList.listIterator(componentList.size());
            while (listIterator.hasPrevious()) {
                Component componentPrevious = listIterator.previous();
                int i12 = componentPrevious.length;
                if (i11 >= i12) {
                    i11 -= i12;
                    listIterator.remove();
                } else {
                    Component component = new Component(componentPrevious.buf.slice(0, i12 - i11));
                    int i13 = componentPrevious.offset;
                    component.offset = i13;
                    component.endOffset = i13 + component.length;
                    listIterator.set(component);
                    break;
                }
            }
            if (readerIndex() > i3) {
                setIndex(i3, i3);
                return this;
            }
            if (writerIndex() > i3) {
                writerIndex(i3);
            }
        }
        return this;
    }

    public CompositeByteBuf addComponents(boolean z10, Iterable<ByteBuf> iterable) {
        addComponents0(z10, this.components.size(), iterable);
        consolidateIfNeeded();
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain(int i3) {
        return (CompositeByteBuf) super.retain(i3);
    }

    private void checkComponentIndex(int i3, int i10) {
        ensureAccessible();
        if (i3 < 0 || i3 + i10 > this.components.size()) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d, numComponents: %d (expected: cIndex >= 0 && cIndex + numComponents <= totalNumComponents(%d))", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(this.components.size())));
        }
    }

    public CompositeByteBuf addComponent(boolean z10, int i3, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z10, i3, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain() {
        return (CompositeByteBuf) super.retain();
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i3, ByteBuf... byteBufArr) {
        this(byteBufAllocator, z10, i3, byteBufArr, 0, byteBufArr.length);
    }

    public CompositeByteBuf addComponents(int i3, ByteBuf... byteBufArr) throws Throwable {
        addComponents0(false, i3, byteBufArr, 0, byteBufArr.length);
        consolidateIfNeeded();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i3, byte[] bArr, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, bArr.length);
        if (i11 != 0) {
            int componentIndex = toComponentIndex(i3);
            while (i11 > 0) {
                Component component = this.components.get(componentIndex);
                ByteBuf byteBuf = component.buf;
                int i12 = i3 - component.offset;
                int iMin = Math.min(i11, byteBuf.capacity() - i12);
                byteBuf.setBytes(i12, bArr, i10, iMin);
                i3 += iMin;
                i10 += iMin;
                i11 -= iMin;
                componentIndex++;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf) {
        return (CompositeByteBuf) super.writeBytes(byteBuf);
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i3, ByteBuf[] byteBufArr, int i10, int i11) throws Throwable {
        super(Integer.MAX_VALUE);
        if (byteBufAllocator == null) {
            throw new NullPointerException("alloc");
        }
        if (i3 >= 2) {
            this.alloc = byteBufAllocator;
            this.direct = z10;
            this.maxNumComponents = i3;
            this.components = newList(i3);
            addComponents0(false, 0, byteBufArr, i10, i11);
            consolidateIfNeeded();
            setIndex(0, capacity());
            return;
        }
        throw new IllegalArgumentException(d1.m(i3, "maxNumComponents: ", " (expected: >= 2)"));
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i3, byte[] bArr, int i10, int i11) {
        checkDstIndex(i3, i11, i10, bArr.length);
        if (i11 != 0) {
            int componentIndex = toComponentIndex(i3);
            while (i11 > 0) {
                Component component = this.components.get(componentIndex);
                ByteBuf byteBuf = component.buf;
                int i12 = i3 - component.offset;
                int iMin = Math.min(i11, byteBuf.capacity() - i12);
                byteBuf.getBytes(i12, bArr, i10, iMin);
                i3 += iMin;
                i10 += iMin;
                i11 -= iMin;
                componentIndex++;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf) {
        return (CompositeByteBuf) super.readBytes(byteBuf);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i3) {
        return (CompositeByteBuf) super.writeBytes(byteBuf, i3);
    }

    public CompositeByteBuf addComponents(int i3, Iterable<ByteBuf> iterable) {
        addComponents0(false, i3, iterable);
        consolidateIfNeeded();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i3) {
        return (CompositeByteBuf) super.readBytes(byteBuf, i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i3, int i10) {
        return (CompositeByteBuf) super.writeBytes(byteBuf, i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i3, int i10) {
        return (CompositeByteBuf) super.readBytes(byteBuf, i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr) {
        return (CompositeByteBuf) super.writeBytes(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int addComponents0(boolean z10, int i3, Iterable<ByteBuf> iterable) {
        Object obj;
        if (iterable instanceof ByteBuf) {
            return addComponent0(z10, i3, (ByteBuf) iterable);
        }
        ObjectUtil.checkNotNull(iterable, "buffers");
        if (!(iterable instanceof Collection)) {
            obj = iterable;
            ArrayList arrayList = new ArrayList();
            try {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add((ByteBuf) it.next());
                }
                obj = arrayList;
            } catch (Throwable th) {
                if (iterable != arrayList) {
                    for (ByteBuf byteBuf : iterable) {
                        if (byteBuf != null) {
                            byteBuf.release();
                        }
                    }
                    throw th;
                }
                throw th;
            }
        }
        obj = iterable;
        Collection collection = (Collection) obj;
        return addComponents0(z10, i3, (ByteBuf[]) collection.toArray(new ByteBuf[collection.size()]), 0, collection.size());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr) {
        return (CompositeByteBuf) super.readBytes(bArr);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr, int i3, int i10) {
        return (CompositeByteBuf) super.writeBytes(bArr, i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr, int i3, int i10) {
        return (CompositeByteBuf) super.readBytes(bArr, i3, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuffer byteBuffer) {
        return (CompositeByteBuf) super.writeBytes(byteBuffer);
    }

    public CompositeByteBuf consolidate(int i3, int i10) {
        checkComponentIndex(i3, i10);
        if (i10 <= 1) {
            return this;
        }
        int i11 = i10 + i3;
        ByteBuf byteBufAllocBuffer = allocBuffer(this.components.get(i11 - 1).endOffset - this.components.get(i3).offset);
        for (int i12 = i3; i12 < i11; i12++) {
            Component component = this.components.get(i12);
            byteBufAllocBuffer.writeBytes(component.buf);
            component.freeIfNecessary();
        }
        this.components.removeRange(i3 + 1, i11);
        this.components.set(i3, new Component(byteBufAllocBuffer));
        updateComponentOffsets(i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuffer byteBuffer) {
        return (CompositeByteBuf) super.readBytes(byteBuffer);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers() {
        return nioBuffers(readerIndex(), readableBytes());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(OutputStream outputStream, int i3) throws IOException {
        return (CompositeByteBuf) super.readBytes(outputStream, i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i3, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i3, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex = toComponentIndex(i3);
        while (iRemaining > 0) {
            try {
                Component component = this.components.get(componentIndex);
                ByteBuf byteBuf = component.buf;
                int i10 = i3 - component.offset;
                int iMin = Math.min(iRemaining, byteBuf.capacity() - i10);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuf.setBytes(i10, byteBuffer);
                i3 += iMin;
                iRemaining -= iMin;
                componentIndex++;
            } catch (Throwable th) {
                byteBuffer.limit(iLimit);
                throw th;
            }
        }
        byteBuffer.limit(iLimit);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i3, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i3, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex = toComponentIndex(i3);
        while (iRemaining > 0) {
            try {
                Component component = this.components.get(componentIndex);
                ByteBuf byteBuf = component.buf;
                int i10 = i3 - component.offset;
                int iMin = Math.min(iRemaining, byteBuf.capacity() - i10);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuf.getBytes(i10, byteBuffer);
                i3 += iMin;
                iRemaining -= iMin;
                componentIndex++;
            } catch (Throwable th) {
                byteBuffer.limit(iLimit);
                throw th;
            }
        }
        byteBuffer.limit(iLimit);
        return this;
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z10, int i3, Iterable<ByteBuf> iterable) {
        super(Integer.MAX_VALUE);
        if (byteBufAllocator == null) {
            throw new NullPointerException("alloc");
        }
        if (i3 >= 2) {
            this.alloc = byteBufAllocator;
            this.direct = z10;
            this.maxNumComponents = i3;
            this.components = newList(i3);
            addComponents0(false, 0, iterable);
            consolidateIfNeeded();
            setIndex(0, capacity());
            return;
        }
        throw new IllegalArgumentException(d1.m(i3, "maxNumComponents: ", " (expected: >= 2)"));
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkSrcIndex(i3, i11, i10, byteBuf.capacity());
        if (i11 != 0) {
            int componentIndex = toComponentIndex(i3);
            while (i11 > 0) {
                Component component = this.components.get(componentIndex);
                ByteBuf byteBuf2 = component.buf;
                int i12 = i3 - component.offset;
                int iMin = Math.min(i11, byteBuf2.capacity() - i12);
                byteBuf2.setBytes(i12, byteBuf, i10, iMin);
                i3 += iMin;
                i10 += iMin;
                i11 -= iMin;
                componentIndex++;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i3, ByteBuf byteBuf, int i10, int i11) {
        checkDstIndex(i3, i11, i10, byteBuf.capacity());
        if (i11 != 0) {
            int componentIndex = toComponentIndex(i3);
            while (i11 > 0) {
                Component component = this.components.get(componentIndex);
                ByteBuf byteBuf2 = component.buf;
                int i12 = i3 - component.offset;
                int iMin = Math.min(i11, byteBuf2.capacity() - i12);
                byteBuf2.getBytes(i12, byteBuf, i10, iMin);
                i3 += iMin;
                i10 += iMin;
                i11 -= iMin;
                componentIndex++;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, InputStream inputStream, int i10) throws IOException {
        checkIndex(i3, i10);
        if (i10 == 0) {
            return inputStream.read(EmptyArrays.EMPTY_BYTES);
        }
        int componentIndex = toComponentIndex(i3);
        int i11 = 0;
        do {
            Component component = this.components.get(componentIndex);
            ByteBuf byteBuf = component.buf;
            int i12 = i3 - component.offset;
            int iMin = Math.min(i10, byteBuf.capacity() - i12);
            if (iMin != 0) {
                int bytes = byteBuf.setBytes(i12, inputStream, iMin);
                if (bytes < 0) {
                    if (i11 == 0) {
                        return -1;
                    }
                    return i11;
                }
                if (bytes == iMin) {
                    i3 += iMin;
                    i10 -= iMin;
                    i11 += iMin;
                    componentIndex++;
                } else {
                    i3 += bytes;
                    i10 -= bytes;
                    i11 += bytes;
                }
            } else {
                componentIndex++;
            }
        } while (i10 > 0);
        return i11;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i3, i10));
        }
        long jWrite = gatheringByteChannel.write(nioBuffers(i3, i10));
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i3, i10), j);
        }
        long jWrite = 0;
        for (ByteBuffer byteBuffer : nioBuffers(i3, i10)) {
            jWrite += (long) fileChannel.write(byteBuffer, j + jWrite);
        }
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator) {
        super(Integer.MAX_VALUE);
        this.alloc = byteBufAllocator;
        this.direct = false;
        this.maxNumComponents = 0;
        this.components = null;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i3, OutputStream outputStream, int i10) throws IOException {
        checkIndex(i3, i10);
        if (i10 != 0) {
            int componentIndex = toComponentIndex(i3);
            while (i10 > 0) {
                Component component = this.components.get(componentIndex);
                ByteBuf byteBuf = component.buf;
                int i11 = i3 - component.offset;
                int iMin = Math.min(i10, byteBuf.capacity() - i11);
                byteBuf.getBytes(i11, outputStream, iMin);
                i3 += iMin;
                i10 -= iMin;
                componentIndex++;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, ScatteringByteChannel scatteringByteChannel, int i10) throws IOException {
        checkIndex(i3, i10);
        if (i10 == 0) {
            return scatteringByteChannel.read(EMPTY_NIO_BUFFER);
        }
        int componentIndex = toComponentIndex(i3);
        int i11 = 0;
        do {
            Component component = this.components.get(componentIndex);
            ByteBuf byteBuf = component.buf;
            int i12 = i3 - component.offset;
            int iMin = Math.min(i10, byteBuf.capacity() - i12);
            if (iMin != 0) {
                int bytes = byteBuf.setBytes(i12, scatteringByteChannel, iMin);
                if (bytes != 0) {
                    if (bytes < 0) {
                        if (i11 == 0) {
                            return -1;
                        }
                    } else if (bytes == iMin) {
                        i3 += iMin;
                        i10 -= iMin;
                        i11 += iMin;
                        componentIndex++;
                    } else {
                        i3 += bytes;
                        i10 -= bytes;
                        i11 += bytes;
                    }
                }
                return i11;
            }
            componentIndex++;
        } while (i10 > 0);
        return i11;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i3, ByteBuf byteBuf) {
        return (CompositeByteBuf) super.getBytes(i3, byteBuf);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i3, ByteBuf byteBuf, int i10) {
        return (CompositeByteBuf) super.getBytes(i3, byteBuf, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i3, FileChannel fileChannel, long j, int i10) throws IOException {
        FileChannel fileChannel2;
        checkIndex(i3, i10);
        if (i10 == 0) {
            return fileChannel.read(EMPTY_NIO_BUFFER, j);
        }
        int componentIndex = toComponentIndex(i3);
        int i11 = 0;
        while (true) {
            Component component = this.components.get(componentIndex);
            ByteBuf byteBuf = component.buf;
            int i12 = i3 - component.offset;
            int iMin = Math.min(i10, byteBuf.capacity() - i12);
            if (iMin != 0) {
                fileChannel2 = fileChannel;
                int bytes = byteBuf.setBytes(i12, fileChannel2, j + ((long) i11), iMin);
                if (bytes != 0) {
                    if (bytes < 0) {
                        if (i11 == 0) {
                            return -1;
                        }
                    } else if (bytes == iMin) {
                        i3 += iMin;
                        i10 -= iMin;
                        i11 += iMin;
                        componentIndex++;
                    } else {
                        i3 += bytes;
                        i10 -= bytes;
                        i11 += bytes;
                    }
                }
                return i11;
            }
            componentIndex++;
            fileChannel2 = fileChannel;
            if (i10 <= 0) {
                return i11;
            }
            fileChannel = fileChannel2;
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i3, byte[] bArr) {
        return (CompositeByteBuf) super.getBytes(i3, bArr);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i3, ByteBuf byteBuf) {
        return (CompositeByteBuf) super.setBytes(i3, byteBuf);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i3, ByteBuf byteBuf, int i10) {
        return (CompositeByteBuf) super.setBytes(i3, byteBuf, i10);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i3, byte[] bArr) {
        return (CompositeByteBuf) super.setBytes(i3, bArr);
    }
}
