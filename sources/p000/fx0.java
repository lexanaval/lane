package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fx0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<fx0> CREATOR = new kz9((byte) 3);

    /* JADX INFO: renamed from: i */
    public final ex0 f10173i;

    /* JADX INFO: renamed from: j */
    public final bx0 f10174j;

    /* JADX INFO: renamed from: k */
    public final String f10175k;

    /* JADX INFO: renamed from: l */
    public final boolean f10176l;

    /* JADX INFO: renamed from: m */
    public final int f10177m;

    /* JADX INFO: renamed from: n */
    public final dx0 f10178n;

    /* JADX INFO: renamed from: o */
    public final cx0 f10179o;

    /* JADX INFO: renamed from: p */
    public final boolean f10180p;

    public fx0(ex0 ex0Var, bx0 bx0Var, String str, boolean z, int i, dx0 dx0Var, cx0 cx0Var, boolean z2) {
        tt4.m10387m(ex0Var);
        this.f10173i = ex0Var;
        tt4.m10387m(bx0Var);
        this.f10174j = bx0Var;
        this.f10175k = str;
        this.f10176l = z;
        this.f10177m = i;
        this.f10178n = dx0Var == null ? new dx0(null, false, null) : dx0Var;
        this.f10179o = cx0Var == null ? new cx0(false, null) : cx0Var;
        this.f10180p = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fx0)) {
            return false;
        }
        fx0 fx0Var = (fx0) obj;
        return sd5.m9716B(this.f10173i, fx0Var.f10173i) && sd5.m9716B(this.f10174j, fx0Var.f10174j) && sd5.m9716B(this.f10178n, fx0Var.f10178n) && sd5.m9716B(this.f10179o, fx0Var.f10179o) && sd5.m9716B(this.f10175k, fx0Var.f10175k) && this.f10176l == fx0Var.f10176l && this.f10177m == fx0Var.f10177m && this.f10180p == fx0Var.f10180p;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10173i, this.f10174j, this.f10178n, this.f10179o, this.f10175k, Boolean.valueOf(this.f10176l), Integer.valueOf(this.f10177m), Boolean.valueOf(this.f10180p)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5877y(parcel, 1, this.f10173i, i);
        jt4.m5877y(parcel, 2, this.f10174j, i);
        jt4.m5878z(parcel, 3, this.f10175k);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f10176l ? 1 : 0);
        jt4.m5848D(parcel, 5, 4);
        parcel.writeInt(this.f10177m);
        jt4.m5877y(parcel, 6, this.f10178n, i);
        jt4.m5877y(parcel, 7, this.f10179o, i);
        jt4.m5848D(parcel, 8, 4);
        parcel.writeInt(this.f10180p ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
