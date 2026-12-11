package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class DomainMappingBuilder<V> {
    private final DomainNameMappingBuilder<V> builder;

    public DomainMappingBuilder(V v3) {
        this.builder = new DomainNameMappingBuilder<>(v3);
    }

    public DomainMappingBuilder<V> add(String str, V v3) {
        this.builder.add(str, v3);
        return this;
    }

    public DomainNameMapping<V> build() {
        return this.builder.build();
    }

    public DomainMappingBuilder(int i3, V v3) {
        this.builder = new DomainNameMappingBuilder<>(i3, v3);
    }
}
