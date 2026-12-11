package io.netty.handler.codec;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class CodecOutputList extends AbstractList<Object> implements RandomAccess {
    private Object[] array;
    private boolean insertSinceRecycled;
    private final CodecOutputListRecycler recycler;
    private int size;
    private static final CodecOutputListRecycler NOOP_RECYCLER = new CodecOutputListRecycler() { // from class: io.netty.handler.codec.CodecOutputList.1
        @Override // io.netty.handler.codec.CodecOutputList.CodecOutputListRecycler
        public void recycle(CodecOutputList codecOutputList) {
        }
    };
    private static final FastThreadLocal<CodecOutputLists> CODEC_OUTPUT_LISTS_POOL = new FastThreadLocal<CodecOutputLists>() { // from class: io.netty.handler.codec.CodecOutputList.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.netty.util.concurrent.FastThreadLocal
        public CodecOutputLists initialValue() throws Exception {
            return new CodecOutputLists(16);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface CodecOutputListRecycler {
        void recycle(CodecOutputList codecOutputList);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class CodecOutputLists implements CodecOutputListRecycler {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int count;
        private int currentIdx;
        private final CodecOutputList[] elements;
        private final int mask;

        public CodecOutputLists(int i3) {
            this.elements = new CodecOutputList[MathUtil.safeFindNextPositivePowerOfTwo(i3)];
            int i10 = 0;
            while (true) {
                CodecOutputList[] codecOutputListArr = this.elements;
                if (i10 >= codecOutputListArr.length) {
                    this.count = codecOutputListArr.length;
                    this.currentIdx = codecOutputListArr.length;
                    this.mask = codecOutputListArr.length - 1;
                    return;
                }
                codecOutputListArr[i10] = new CodecOutputList(this, 16);
                i10++;
            }
        }

        public CodecOutputList getOrCreate() {
            int i3 = this.count;
            if (i3 == 0) {
                return new CodecOutputList(CodecOutputList.NOOP_RECYCLER, 4);
            }
            this.count = i3 - 1;
            int i10 = (this.currentIdx - 1) & this.mask;
            CodecOutputList codecOutputList = this.elements[i10];
            this.currentIdx = i10;
            return codecOutputList;
        }

        @Override // io.netty.handler.codec.CodecOutputList.CodecOutputListRecycler
        public void recycle(CodecOutputList codecOutputList) {
            int i3 = this.currentIdx;
            this.elements[i3] = codecOutputList;
            this.currentIdx = this.mask & (i3 + 1);
            this.count++;
        }
    }

    private void checkIndex(int i3) {
        if (i3 >= this.size) {
            throw new IndexOutOfBoundsException();
        }
    }

    private void expandArray() {
        Object[] objArr = this.array;
        int length = objArr.length << 1;
        if (length < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        this.array = objArr2;
    }

    private void insert(int i3, Object obj) {
        this.array[i3] = obj;
        this.insertSinceRecycled = true;
    }

    public static CodecOutputList newInstance() {
        return CODEC_OUTPUT_LISTS_POOL.get().getOrCreate();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        try {
            insert(this.size, obj);
        } catch (IndexOutOfBoundsException unused) {
            expandArray();
            insert(this.size, obj);
        }
        this.size++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.size = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i3) {
        checkIndex(i3);
        return this.array[i3];
    }

    public Object getUnsafe(int i3) {
        return this.array[i3];
    }

    public boolean insertSinceRecycled() {
        return this.insertSinceRecycled;
    }

    public void recycle() {
        for (int i3 = 0; i3 < this.size; i3++) {
            this.array[i3] = null;
        }
        this.size = 0;
        this.insertSinceRecycled = false;
        this.recycler.recycle(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i3) {
        checkIndex(i3);
        Object[] objArr = this.array;
        Object obj = objArr[i3];
        int i10 = (this.size - i3) - 1;
        if (i10 > 0) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, i10);
        }
        Object[] objArr2 = this.array;
        int i11 = this.size - 1;
        this.size = i11;
        objArr2[i11] = null;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i3, Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        checkIndex(i3);
        Object obj2 = this.array[i3];
        insert(i3, obj);
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private CodecOutputList(CodecOutputListRecycler codecOutputListRecycler, int i3) {
        this.recycler = codecOutputListRecycler;
        this.array = new Object[i3];
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i3, Object obj) {
        ObjectUtil.checkNotNull(obj, "element");
        checkIndex(i3);
        if (this.size == this.array.length) {
            expandArray();
        }
        int i10 = this.size;
        if (i3 != i10 - 1) {
            Object[] objArr = this.array;
            System.arraycopy(objArr, i3, objArr, i3 + 1, i10 - i3);
        }
        insert(i3, obj);
        this.size++;
    }
}
