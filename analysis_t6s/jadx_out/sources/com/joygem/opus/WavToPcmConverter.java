package com.joygem.opus;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WavToPcmConverter {
    private static final int WAV_HEADER_SIZE = 44;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class WavFileInfo {
        public int audioFormat;
        public int bitsPerSample;
        public int dataSize;
        public int numChannels;
        public int sampleRate;

        public String toString() {
            return String.format("WAV文件信息: PCM格式=%d, 声道数=%d, 采样率=%dHz, 采样深度=%d位, 数据大小=%d字节", Integer.valueOf(this.audioFormat), Integer.valueOf(this.numChannels), Integer.valueOf(this.sampleRate), Integer.valueOf(this.bitsPerSample), Integer.valueOf(this.dataSize));
        }
    }

    public static boolean convertWavToPcm(String str, String str2) {
        return convertWavToPcm(str, str2, true);
    }

    public static WavFileInfo getWavFileInfo(String str) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            try {
                WavFileInfo wavFileInfo = new WavFileInfo();
                randomAccessFile.skipBytes(8);
                byte[] bArr = new byte[4];
                randomAccessFile.read(bArr);
                if (!"WAVE".equals(new String(bArr))) {
                    randomAccessFile.close();
                    return null;
                }
                while (true) {
                    byte[] bArr2 = new byte[4];
                    randomAccessFile.read(bArr2);
                    String str2 = new String(bArr2);
                    int littleEndianInt = readLittleEndianInt(randomAccessFile);
                    if ("fmt ".equals(str2)) {
                        wavFileInfo.audioFormat = readLittleEndianShort(randomAccessFile);
                        wavFileInfo.numChannels = readLittleEndianShort(randomAccessFile);
                        wavFileInfo.sampleRate = readLittleEndianInt(randomAccessFile);
                        randomAccessFile.skipBytes(6);
                        wavFileInfo.bitsPerSample = readLittleEndianShort(randomAccessFile);
                        break;
                    }
                    if ("data".equals(str2)) {
                        wavFileInfo.dataSize = littleEndianInt;
                        break;
                    }
                    randomAccessFile.skipBytes(littleEndianInt);
                }
                randomAccessFile.close();
                return wavFileInfo;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static boolean isValidWavFile(String str) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            try {
                byte[] bArr = new byte[4];
                randomAccessFile.read(bArr);
                if ("RIFF".equals(new String(bArr))) {
                    randomAccessFile.skipBytes(4);
                    byte[] bArr2 = new byte[4];
                    randomAccessFile.read(bArr2);
                    if ("WAVE".equals(new String(bArr2))) {
                        byte[] bArr3 = new byte[4];
                        randomAccessFile.read(bArr3);
                        if ("fmt ".equals(new String(bArr3))) {
                            randomAccessFile.skipBytes(4);
                            if (readLittleEndianShort(randomAccessFile) == 1) {
                                randomAccessFile.skipBytes(6);
                                if (readLittleEndianShort(randomAccessFile) == 16) {
                                    randomAccessFile.close();
                                    return true;
                                }
                            }
                        }
                    }
                }
                randomAccessFile.close();
                return false;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static void main(String[] strArr) {
        WavFileInfo wavFileInfo = getWavFileInfo("test.wav");
        if (wavFileInfo != null) {
            System.out.println(wavFileInfo.toString());
        }
        if (!convertWavToPcm("test.wav", "test_converted.pcm")) {
            System.out.println("转换失败！");
            return;
        }
        System.out.println("WAV 转 PCM 成功！");
        if (wavFileInfo != null) {
            PcmToWavConverter.convertPcmToWav("test_converted.pcm", "test_back.wav", wavFileInfo.numChannels);
            System.out.println("PCM 转回 WAV 成功！");
        }
    }

    private static int readLittleEndianInt(RandomAccessFile randomAccessFile) throws Exception {
        int i3 = randomAccessFile.read() & 255;
        int i10 = randomAccessFile.read() & 255;
        return ((randomAccessFile.read() & 255) << 24) | ((randomAccessFile.read() & 255) << 16) | (i10 << 8) | i3;
    }

    private static int readLittleEndianShort(RandomAccessFile randomAccessFile) throws Exception {
        return ((randomAccessFile.read() & 255) << 8) | (randomAccessFile.read() & 255);
    }

    public static boolean convertWavToPcm(String str, String str2, boolean z10) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                try {
                    if (new File(str).length() <= 44) {
                        throw new IllegalArgumentException("WAV 文件大小异常，可能不是有效的 WAV 文件");
                    }
                    if (z10 && !isValidWavFile(str)) {
                        throw new IllegalArgumentException("不是有效的 WAV 文件或格式不支持");
                    }
                    fileInputStream.skip(44L);
                    byte[] bArr = new byte[1048576];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 == -1) {
                            fileOutputStream.close();
                            fileInputStream.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i3);
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
