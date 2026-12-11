package io.netty.handler.codec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface ValueConverter<T> {
    T convertBoolean(boolean z10);

    T convertByte(byte b10);

    T convertChar(char c);

    T convertDouble(double d10);

    T convertFloat(float f10);

    T convertInt(int i3);

    T convertLong(long j);

    T convertObject(Object obj);

    T convertShort(short s10);

    T convertTimeMillis(long j);

    boolean convertToBoolean(T t3);

    byte convertToByte(T t3);

    char convertToChar(T t3);

    double convertToDouble(T t3);

    float convertToFloat(T t3);

    int convertToInt(T t3);

    long convertToLong(T t3);

    short convertToShort(T t3);

    long convertToTimeMillis(T t3);
}
