package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ma3 extends AbstractC0745u1 {
    public static final Parcelable.Creator<ma3> CREATOR = new kz9((byte) 5);

    /* JADX INFO: renamed from: i */
    public final String f21101i;

    /* JADX INFO: renamed from: j */
    public final String f21102j;

    /* JADX INFO: renamed from: k */
    public final String f21103k;

    /* JADX INFO: renamed from: l */
    public final String f21104l;

    /* JADX INFO: renamed from: m */
    public final boolean f21105m;

    /* JADX INFO: renamed from: n */
    public final int f21106n;

    public ma3(String str, String str2, String str3, String str4, boolean z, int i) {
        tt4.m10387m(str);
        this.f21101i = str;
        this.f21102j = str2;
        this.f21103k = str3;
        this.f21104l = str4;
        this.f21105m = z;
        this.f21106n = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ma3)) {
            return false;
        }
        ma3 ma3Var = (ma3) obj;
        return sd5.m9716B(this.f21101i, ma3Var.f21101i) && sd5.m9716B(this.f21104l, ma3Var.f21104l) && sd5.m9716B(this.f21102j, ma3Var.f21102j) && sd5.m9716B(Boolean.valueOf(this.f21105m), Boolean.valueOf(ma3Var.f21105m)) && this.f21106n == ma3Var.f21106n;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21101i, this.f21102j, this.f21104l, Boolean.valueOf(this.f21105m), Integer.valueOf(this.f21106n)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 1, this.f21101i);
        jt4.m5878z(parcel, 2, this.f21102j);
        jt4.m5878z(parcel, 3, this.f21103k);
        jt4.m5878z(parcel, 4, this.f21104l);
        jt4.m5848D(parcel, 5, 4);
        parcel.writeInt(this.f21105m ? 1 : 0);
        jt4.m5848D(parcel, 6, 4);
        parcel.writeInt(this.f21106n);
        jt4.m5850F(parcel, iM5849E);
    }
}
