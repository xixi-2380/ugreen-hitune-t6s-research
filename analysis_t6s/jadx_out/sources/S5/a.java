package S5;

import android.hardware.HardwareBuffer;
import com.margelo.nitro.utils.HardwareBufferUtils;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static HardwareBuffer a(HardwareBuffer hardwareBuffer) {
        Object objCopyHardwareBuffer = HardwareBufferUtils.copyHardwareBuffer(hardwareBuffer);
        h.e(objCopyHardwareBuffer, "null cannot be cast to non-null type android.hardware.HardwareBuffer");
        return (HardwareBuffer) objCopyHardwareBuffer;
    }
}
