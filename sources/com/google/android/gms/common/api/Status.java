package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import p000.AbstractC0745u1;
import p000.ep3;
import p000.jt4;
import p000.kz9;
import p000.ok1;
import p000.pv6;
import p000.sd5;
import p000.sq7;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC0745u1 implements sq7, ReflectedParcelable {

    /* JADX INFO: renamed from: i */
    public final int f4791i;

    /* JADX INFO: renamed from: j */
    public final String f4792j;

    /* JADX INFO: renamed from: k */
    public final PendingIntent f4793k;

    /* JADX INFO: renamed from: l */
    public final ok1 f4794l;

    /* JADX INFO: renamed from: m */
    public static final Status f4786m = new Status(0, null, null, null);

    /* JADX INFO: renamed from: n */
    public static final Status f4787n = new Status(14, null, null, null);

    /* JADX INFO: renamed from: o */
    public static final Status f4788o = new Status(8, null, null, null);

    /* JADX INFO: renamed from: p */
    public static final Status f4789p = new Status(15, null, null, null);

    /* JADX INFO: renamed from: q */
    public static final Status f4790q = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new kz9((byte) 23);

    public Status(int i, String str, PendingIntent pendingIntent, ok1 ok1Var) {
        this.f4791i = i;
        this.f4792j = str;
        this.f4793k = pendingIntent;
        this.f4794l = ok1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f4791i == status.f4791i && sd5.m9716B(this.f4792j, status.f4792j) && sd5.m9716B(this.f4793k, status.f4793k) && sd5.m9716B(this.f4794l, status.f4794l);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4791i), this.f4792j, this.f4793k, this.f4794l});
    }

    public final String toString() {
        ep3 ep3Var = new ep3(this);
        String string = this.f4792j;
        if (string == null) {
            int i = this.f4791i;
            switch (i) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    string = "SUCCESS_CACHE";
                    break;
                case 0:
                    string = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
                    sb.append("unknown status code: ");
                    sb.append(i);
                    string = sb.toString();
                    break;
                case 2:
                    string = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    string = "SERVICE_DISABLED";
                    break;
                case 4:
                    string = "SIGN_IN_REQUIRED";
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    string = "INVALID_ACCOUNT";
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    string = "RESOLUTION_REQUIRED";
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    string = "NETWORK_ERROR";
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    string = "INTERNAL_ERROR";
                    break;
                case 10:
                    string = "DEVELOPER_ERROR";
                    break;
                case 13:
                    string = "ERROR";
                    break;
                case 14:
                    string = "INTERRUPTED";
                    break;
                case 15:
                    string = "TIMEOUT";
                    break;
                case 16:
                    string = "CANCELED";
                    break;
                case 17:
                    string = "API_NOT_CONNECTED";
                    break;
                case 18:
                    string = "DEAD_CLIENT";
                    break;
                case 19:
                    string = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    string = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    string = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    string = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        ep3Var.m3121k(string, "statusCode");
        ep3Var.m3121k(this.f4793k, "resolution");
        return ep3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f4791i);
        jt4.m5878z(parcel, 2, this.f4792j);
        jt4.m5877y(parcel, 3, this.f4793k, i);
        jt4.m5877y(parcel, 4, this.f4794l, i);
        jt4.m5850F(parcel, iM5849E);
    }

    @Override // p000.sq7
    /* JADX INFO: renamed from: a */
    public final Status mo1936a() {
        return this;
    }
}
