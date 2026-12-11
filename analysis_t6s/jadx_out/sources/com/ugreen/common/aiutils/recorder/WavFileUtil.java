package com.ugreen.common.aiutils.recorder;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ugreen/common/aiutils/recorder/WavFileUtil;", "", "<init>", "()V", "Ljava/io/OutputStream;", "outputStream", "", "sampleRate", "channels", "bitsPerSample", "Lkotlin/m;", "writeEmptyHeader", "(Ljava/io/OutputStream;III)V", "Ljava/io/File;", "file", "updateWavHeader", "(Ljava/io/File;)V", "WAV_HEADER_SIZE", "I", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WavFileUtil {
    public static final WavFileUtil INSTANCE = new WavFileUtil();
    public static final int WAV_HEADER_SIZE = 44;

    private WavFileUtil() {
    }

    private static final void writeEmptyHeader$putBytes(byte[] bArr, Ref$IntRef ref$IntRef, byte[] bArr2) {
        System.arraycopy(bArr2, 0, bArr, ref$IntRef.element, bArr2.length);
        ref$IntRef.element += bArr2.length;
    }

    public final void updateWavHeader(File file) throws IOException {
        h.g(file, "file");
        if (file.exists()) {
            int length = (int) file.length();
            int i3 = length - 44;
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(4L);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                randomAccessFile.write(byteBufferAllocate.order(byteOrder).putInt(length - 8).array());
                randomAccessFile.seek(40L);
                randomAccessFile.write(ByteBuffer.allocate(4).order(byteOrder).putInt(i3).array());
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(randomAccessFile, th);
                    throw th2;
                }
            }
        }
    }

    public final void writeEmptyHeader(OutputStream outputStream, int sampleRate, int channels, int bitsPerSample) throws IOException {
        h.g(outputStream, "outputStream");
        byte[] bArr = new byte[44];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Charset charset = c.f35000a;
        byte[] bytes = "RIFF".getBytes(charset);
        h.f(bytes, "getBytes(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bytes);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byte[] bArrArray = byteBufferAllocate.order(byteOrder).putInt(0).array();
        h.f(bArrArray, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray);
        byte[] bytes2 = "WAVE".getBytes(charset);
        h.f(bytes2, "getBytes(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bytes2);
        byte[] bytes3 = "fmt ".getBytes(charset);
        h.f(bytes3, "getBytes(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bytes3);
        byte[] bArrArray2 = ByteBuffer.allocate(4).order(byteOrder).putInt(16).array();
        h.f(bArrArray2, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray2);
        byte[] bArrArray3 = ByteBuffer.allocate(2).order(byteOrder).putShort((short) 1).array();
        h.f(bArrArray3, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray3);
        byte[] bArrArray4 = ByteBuffer.allocate(2).order(byteOrder).putShort((short) channels).array();
        h.f(bArrArray4, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray4);
        byte[] bArrArray5 = ByteBuffer.allocate(4).order(byteOrder).putInt(sampleRate).array();
        h.f(bArrArray5, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray5);
        byte[] bArrArray6 = ByteBuffer.allocate(4).order(byteOrder).putInt(((sampleRate * channels) * bitsPerSample) / 8).array();
        h.f(bArrArray6, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray6);
        byte[] bArrArray7 = ByteBuffer.allocate(2).order(byteOrder).putShort((short) ((channels * bitsPerSample) / 8)).array();
        h.f(bArrArray7, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray7);
        byte[] bArrArray8 = ByteBuffer.allocate(2).order(byteOrder).putShort((short) bitsPerSample).array();
        h.f(bArrArray8, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray8);
        byte[] bytes4 = "data".getBytes(charset);
        h.f(bytes4, "getBytes(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bytes4);
        byte[] bArrArray9 = ByteBuffer.allocate(4).order(byteOrder).putInt(0).array();
        h.f(bArrArray9, "array(...)");
        writeEmptyHeader$putBytes(bArr, ref$IntRef, bArrArray9);
        outputStream.write(bArr);
    }
}
