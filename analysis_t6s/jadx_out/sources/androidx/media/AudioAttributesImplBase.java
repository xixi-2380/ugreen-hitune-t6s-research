package androidx.media;

import java.util.Arrays;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13232a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13233b = 0;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13234d = -1;

    public final boolean equals(Object obj) {
        int i3;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f13233b == audioAttributesImplBase.f13233b) {
            int i10 = this.c;
            int i11 = audioAttributesImplBase.c;
            int i12 = audioAttributesImplBase.f13234d;
            if (i12 == -1) {
                int i13 = audioAttributesImplBase.f13232a;
                int i14 = AudioAttributesCompat.f13228b;
                if ((i11 & 1) != 1) {
                    i3 = 4;
                    if ((i11 & 4) != 4) {
                        switch (i13) {
                            case 2:
                                i3 = 0;
                                break;
                            case 3:
                                i3 = 8;
                                break;
                            case 4:
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i3 = 5;
                                break;
                            case 6:
                                i3 = 2;
                                break;
                            case 11:
                                i3 = 10;
                                break;
                            case 12:
                            default:
                                i3 = 3;
                                break;
                            case 13:
                                i3 = 1;
                                break;
                        }
                    } else {
                        i3 = 6;
                    }
                } else {
                    i3 = 7;
                }
            } else {
                i3 = i12;
            }
            if (i3 == 6) {
                i11 |= 4;
            } else if (i3 == 7) {
                i11 |= 1;
            }
            if (i10 == (i11 & 273) && this.f13232a == audioAttributesImplBase.f13232a && this.f13234d == i12) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f13233b), Integer.valueOf(this.c), Integer.valueOf(this.f13232a), Integer.valueOf(this.f13234d)});
    }

    public final String toString() {
        String strB;
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f13234d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f13234d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        int i3 = this.f13232a;
        int i10 = AudioAttributesCompat.f13228b;
        switch (i3) {
            case 0:
                strB = "USAGE_UNKNOWN";
                break;
            case 1:
                strB = "USAGE_MEDIA";
                break;
            case 2:
                strB = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strB = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strB = "USAGE_ALARM";
                break;
            case 5:
                strB = "USAGE_NOTIFICATION";
                break;
            case 6:
                strB = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strB = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strB = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strB = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strB = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strB = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strB = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strB = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strB = "USAGE_GAME";
                break;
            case 15:
            default:
                strB = B.b(i3, "unknown usage ");
                break;
            case 16:
                strB = "USAGE_ASSISTANT";
                break;
        }
        sb2.append(strB);
        sb2.append(" content=");
        sb2.append(this.f13233b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.c).toUpperCase());
        return sb2.toString();
    }
}
