package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dx0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<dx0> CREATOR = new kz9((byte) 8);

    /* JADX INFO: renamed from: i */
    public final boolean f6819i;

    /* JADX INFO: renamed from: j */
    public final byte[] f6820j;

    /* JADX INFO: renamed from: k */
    public final String f6821k;

    public dx0(String str, boolean z, byte[] bArr) {
        if (z) {
            tt4.m10387m(bArr);
            tt4.m10387m(str);
        }
        this.f6819i = z;
        this.f6820j = bArr;
        this.f6821k = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx0)) {
            return false;
        }
        dx0 dx0Var = (dx0) obj;
        return this.f6819i == dx0Var.f6819i && Arrays.equals(this.f6820j, dx0Var.f6820j) && Objects.equals(this.f6821k, dx0Var.f6821k);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6820j) + (Objects.hash(Boolean.valueOf(this.f6819i), this.f6821k) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f6819i ? 1 : 0);
        jt4.m5876x(parcel, 2, this.f6820j);
        jt4.m5878z(parcel, 3, this.f6821k);
        jt4.m5850F(parcel, iM5849E);
    }
}
