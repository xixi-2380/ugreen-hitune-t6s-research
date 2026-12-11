package com.joygem.opus;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PcmToWavConverter {
    private static final int BITS_PER_SAMPLE = 16;
    private static final int MONO_CHANNELS = 1;
    private static final int SAMPLE_RATE = 16000;
    private static final int STEREO_CHANNELS = 2;

    public static boolean convertPcmToStereoWav(String str, String str2) {
        return convertPcmToWav(str, str2, 2);
    }

    public static boolean convertPcmToWav(String str, String str2) {
        return convertPcmToWav(str, str2, 1);
    }

    private static byte[] createWavHeader(long j, long j2, int i3, int i10, int i11) {
        return new byte[]{82, 73, 70, 70, (byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255), Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, 65, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, 69, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_LED2_SWITCH, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, 32, 16, 0, 0, 0, 1, 0, (byte) i3, 0, -128, Mmi.AU_MMI_DEV_SPK_UNMUTE, 0, 0, (byte) (i11 & 255), (byte) ((i11 >> 8) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 24) & 255), (byte) i10, 0, 16, 0, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, (byte) (j2 & 255), (byte) ((j2 >> 8) & 255), (byte) ((j2 >> 16) & 255), (byte) ((j2 >> 24) & 255)};
    }

    public static boolean convertPcmToWav(String str, String str2, int i3) {
        if (i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException("不支持的声道数，只支持单声道(1)和双声道(2)");
        }
        try {
            File file = new File(str);
            long length = file.length();
            long j = 36 + length;
            byte[] bArrCreateWavHeader = createWavHeader(j, length, i3, i3 * 2, i3 * 32000);
            RandomAccessFile randomAccessFile = new RandomAccessFile(str2, "rw");
            randomAccessFile.write(bArrCreateWavHeader);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[1048576];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        fileInputStream.close();
                        randomAccessFile.setLength(j);
                        randomAccessFile.close();
                        return true;
                    }
                    randomAccessFile.write(bArr, 0, i10);
                    e.printStackTrace();
                    return false;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
