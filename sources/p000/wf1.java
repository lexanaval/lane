package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wf1 extends AbstractC0745u1 {
    public static final Parcelable.Creator<wf1> CREATOR = new kz9((byte) 20);

    /* JADX INFO: renamed from: i */
    public final int f38628i;

    /* JADX INFO: renamed from: j */
    public final int f38629j;

    /* JADX INFO: renamed from: k */
    public final int f38630k;

    /* JADX INFO: renamed from: l */
    public final boolean f38631l;

    public wf1(int i, int i2, int i3, boolean z) {
        this.f38628i = i;
        this.f38629j = i2;
        this.f38630k = i3;
        this.f38631l = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wf1)) {
            return false;
        }
        wf1 wf1Var = (wf1) obj;
        return this.f38628i == wf1Var.f38628i && this.f38629j == wf1Var.f38629j && this.f38630k == wf1Var.f38630k && this.f38631l == wf1Var.f38631l;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f38628i), Integer.valueOf(this.f38629j), Integer.valueOf(this.f38630k), Boolean.valueOf(this.f38631l)});
    }

    public final String toString() {
        int i = this.f38628i;
        int length = String.valueOf(i).length();
        int i2 = this.f38629j;
        int length2 = String.valueOf(i2).length();
        int i3 = this.f38630k;
        int length3 = String.valueOf(i3).length();
        boolean z = this.f38631l;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z).length() + 1);
        sb.append("ComplianceOptions{callerProductId=");
        sb.append(i);
        sb.append(", dataOwnerProductId=");
        sb.append(i2);
        sb.append(", processingReason=");
        sb.append(i3);
        sb.append(", isUserData=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f38628i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f38629j);
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(this.f38630k);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f38631l ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
