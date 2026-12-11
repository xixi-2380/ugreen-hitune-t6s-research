package N;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.view.autofill.AutofillId;
import androidx.appcompat.widget.d1;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.platform.android.u;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.m;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3506a;

    public static final G a(a aVar, p051dc.a aVar2) {
        Object objM708constructorimpl;
        aVar.getClass();
        try {
            objM708constructorimpl = Result.m708constructorimpl(aVar2.invoke());
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return ((Number) objM708constructorimpl).intValue() == 1 ? new F(m.f33901a) : new E(new C1456m("Recording audio focus abandon was rejected"));
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to abandon recording audio focus";
        }
        return new E(new C1456m(message));
    }

    public String b(String privateKeyPEM, String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        kotlin.jvm.internal.h.g(privateKeyPEM, "privateKeyPEM");
        this.f3506a = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(x.s0(x.s0(x.s0(x.s0(privateKeyPEM, "-----BEGIN PRIVATE KEY-----", ""), "-----END PRIVATE KEY-----", ""), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, ""), "\r", ""))));
        byte[] bArrDecode = Base64.getDecoder().decode(str);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        PrivateKey privateKey = (PrivateKey) this.f3506a;
        if (privateKey == null) {
            kotlin.jvm.internal.h.n("privateKey");
            throw null;
        }
        cipher.init(2, privateKey);
        int blockSize = cipher.getBlockSize();
        ArrayList arrayList = new ArrayList();
        int length = bArrDecode.length - 1;
        if (blockSize <= 0) {
            throw new IllegalArgumentException(d1.m(blockSize, "Step must be positive, was: ", "."));
        }
        int i3 = 0;
        int I10 = com.ugreen.unisdk.h6magic.custom.ota.a.I(0, length, blockSize);
        if (I10 >= 0) {
            while (true) {
                int i10 = i3 + blockSize;
                byte[] bArrDoFinal = cipher.doFinal(p.m0(i3, i10, bArrDecode));
                kotlin.jvm.internal.h.d(bArrDoFinal);
                y.l0(bArrDoFinal.length == 0 ? EmptyList.INSTANCE : new r(bArrDoFinal, 1), arrayList);
                if (i3 == I10) {
                    break;
                }
                i3 = i10;
            }
        }
        return new String(s.a1(arrayList), kotlin.text.c.f35000a);
    }

    public G c(u uVar, com.ugreen.aiaudio.platform.android.e eVar) {
        if (!uVar.f27276b || !uVar.c) {
            throw new IllegalStateException("Check failed.");
        }
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(4).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAcceptsDelayedFocusGain(false).setOnAudioFocusChangeListener(eVar).build();
        return ((AudioManager) this.f3506a).requestAudioFocus(audioFocusRequestBuild) != 1 ? new E(new C1456m("Recording audio focus request was denied")) : new F(new com.ugreen.aiaudio.platform.android.y(this, audioFocusRequestBuild));
    }

    public AutofillId d() {
        return M3.a.d(this.f3506a);
    }
}
