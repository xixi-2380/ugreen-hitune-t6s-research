package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@CheckReturnValue
interface Schema<T> {
    boolean equals(T t3, T t8);

    int getSerializedSize(T t3);

    int hashCode(T t3);

    boolean isInitialized(T t3);

    void makeImmutable(T t3);

    void mergeFrom(T t3, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void mergeFrom(T t3, T t8);

    void mergeFrom(T t3, byte[] bArr, int i3, int i10, ArrayDecoders.Registers registers) throws IOException;

    T newInstance();

    void writeTo(T t3, Writer writer) throws IOException;
}
