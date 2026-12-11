package com.baidu.bbalbscesium.c.a;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile byte[] f15846a;

    public static byte[] a() {
        if (f15846a == null) {
            synchronized (g.class) {
                try {
                    if (f15846a == null) {
                        byte[] bArr = new byte[16];
                        System.arraycopy(com.baidu.bbalbscesium.c.c.b.b(), 0, bArr, 0, 16);
                        c cVar = new c();
                        cVar.a(2, bArr, bArr);
                        f15846a = cVar.a(new byte[]{-71, -100, -115, BinaryMemcacheOpcodes.PREPENDQ, 39, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, 14, 14, -31, Mmi.AU_MMI_ANC_CYCLE, -56, 1, BinaryMemcacheOpcodes.APPENDQ, -127, -99, Mmi.AU_MMI_APT_VOLUME_RWS_SYNC, -54, Mmi.AU_MMI_AV_STOP, 46, 14, 68, -68, -19, BinaryMemcacheOpcodes.TOUCH, 66, 19, -113, 5, BinaryMemcacheOpcodes.APPENDQ, -11, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_UP, Mmi.AU_MMI_AV_PLAY_PAUSE});
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15846a;
    }
}
