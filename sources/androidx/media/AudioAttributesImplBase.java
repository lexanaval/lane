package androidx.media;

import java.util.Arrays;
import p000.ov6;
import p000.pv6;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public int f1358a;

    /* JADX INFO: renamed from: b */
    public int f1359b;

    /* JADX INFO: renamed from: c */
    public int f1360c;

    /* JADX INFO: renamed from: d */
    public int f1361d;

    public final boolean equals(Object obj) {
        int i;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f1359b == audioAttributesImplBase.f1359b) {
            int i2 = this.f1360c;
            int i3 = audioAttributesImplBase.f1360c;
            int i4 = audioAttributesImplBase.f1361d;
            if (i4 == -1) {
                int i5 = audioAttributesImplBase.f1358a;
                int i6 = AudioAttributesCompat.f1354b;
                if ((i3 & 1) != 1) {
                    i = 4;
                    if ((i3 & 4) != 4) {
                        switch (i5) {
                            case 2:
                                i = 0;
                                break;
                            case 3:
                                i = 8;
                                break;
                            case 4:
                                break;
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            case 9:
                            case 10:
                                i = 5;
                                break;
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                i = 2;
                                break;
                            case 11:
                                i = 10;
                                break;
                            case 12:
                            default:
                                i = 3;
                                break;
                            case 13:
                                i = 1;
                                break;
                        }
                    } else {
                        i = 6;
                    }
                } else {
                    i = 7;
                }
            } else {
                i = i4;
            }
            if (i == 6) {
                i3 |= 4;
            } else if (i == 7) {
                i3 |= 1;
            }
            if (i2 == (i3 & 273) && this.f1358a == audioAttributesImplBase.f1358a && this.f1361d == i4) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1359b), Integer.valueOf(this.f1360c), Integer.valueOf(this.f1358a), Integer.valueOf(this.f1361d)});
    }

    public final String toString() {
        String strM8185m;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f1361d != -1) {
            sb.append(" stream=");
            sb.append(this.f1361d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i = this.f1358a;
        int i2 = AudioAttributesCompat.f1354b;
        switch (i) {
            case 0:
                strM8185m = "USAGE_UNKNOWN";
                break;
            case 1:
                strM8185m = "USAGE_MEDIA";
                break;
            case 2:
                strM8185m = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strM8185m = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strM8185m = "USAGE_ALARM";
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                strM8185m = "USAGE_NOTIFICATION";
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                strM8185m = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                strM8185m = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                strM8185m = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strM8185m = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strM8185m = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strM8185m = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strM8185m = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strM8185m = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strM8185m = "USAGE_GAME";
                break;
            case 15:
            default:
                strM8185m = ov6.m8185m(i, "unknown usage ");
                break;
            case 16:
                strM8185m = "USAGE_ASSISTANT";
                break;
        }
        sb.append(strM8185m);
        sb.append(" content=");
        sb.append(this.f1359b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f1360c).toUpperCase());
        return sb.toString();
    }
}
