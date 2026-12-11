package io.netty.channel.pool;

import io.netty.channel.pool.ChannelPool;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReadOnlyIterator;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractChannelPoolMap<K, P extends ChannelPool> implements ChannelPoolMap<K, P>, Iterable<Map.Entry<K, P>>, Closeable {
    private final ConcurrentMap<K, P> map = PlatformDependent.newConcurrentHashMap();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator<K> it = this.map.keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // io.netty.channel.pool.ChannelPoolMap
    public final boolean contains(K k) {
        return this.map.containsKey(ObjectUtil.checkNotNull(k, "key"));
    }

    @Override // io.netty.channel.pool.ChannelPoolMap
    public final P get(K k) {
        P p3 = this.map.get(ObjectUtil.checkNotNull(k, "key"));
        if (p3 == null) {
            p3 = (P) newPool(k);
            P pPutIfAbsent = this.map.putIfAbsent(k, p3);
            if (pPutIfAbsent != null) {
                p3.close();
                return pPutIfAbsent;
            }
        }
        return p3;
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, P>> iterator() {
        return new ReadOnlyIterator(this.map.entrySet().iterator());
    }

    public abstract P newPool(K k);

    public final boolean remove(K k) {
        P pRemove = this.map.remove(ObjectUtil.checkNotNull(k, "key"));
        if (pRemove == null) {
            return false;
        }
        pRemove.close();
        return true;
    }

    public final int size() {
        return this.map.size();
    }
}
