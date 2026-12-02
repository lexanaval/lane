package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ok1 extends AbstractC0745u1 {

    /* JADX INFO: renamed from: i */
    public final int f25697i;

    /* JADX INFO: renamed from: j */
    public final int f25698j;

    /* JADX INFO: renamed from: k */
    public final PendingIntent f25699k;

    /* JADX INFO: renamed from: l */
    public final String f25700l;

    /* JADX INFO: renamed from: m */
    public final Integer f25701m;

    /* JADX INFO: renamed from: n */
    public static final ok1 f25696n = new ok1(0, null, null);
    public static final Parcelable.Creator<ok1> CREATOR = new kz9((byte) 12);

    public ok1(int i, int i2, PendingIntent pendingIntent, String str, Integer num) {
        this.f25697i = i;
        this.f25698j = i2;
        this.f25699k = pendingIntent;
        this.f25700l = str;
        this.f25701m = num;
    }

    /* JADX INFO: renamed from: b */
    public static String m8063b(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return "INVALID_ACCOUNT";
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RESOLUTION_REQUIRED";
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ok1)) {
            return false;
        }
        ok1 ok1Var = (ok1) obj;
        return this.f25698j == ok1Var.f25698j && sd5.m9716B(this.f25699k, ok1Var.f25699k) && sd5.m9716B(this.f25700l, ok1Var.f25700l) && sd5.m9716B(this.f25701m, ok1Var.f25701m);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f25698j), this.f25699k, this.f25700l, this.f25701m});
    }

    public final String toString() {
        ep3 ep3Var = new ep3(this);
        ep3Var.m3121k(m8063b(this.f25698j), "statusCode");
        ep3Var.m3121k(this.f25699k, "resolution");
        ep3Var.m3121k(this.f25700l, "message");
        ep3Var.m3121k(this.f25701m, "clientMethodKey");
        return ep3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f25697i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f25698j);
        jt4.m5877y(parcel, 3, this.f25699k, i);
        jt4.m5878z(parcel, 4, this.f25700l);
        Integer num = this.f25701m;
        if (num != null) {
            jt4.m5848D(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        jt4.m5850F(parcel, iM5849E);
    }

    public ok1(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str, null);
    }
}
