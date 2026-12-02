package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uk1 extends AbstractC0745u1 {
    public static final Parcelable.Creator<uk1> CREATOR = new m3a((byte) 0);

    /* JADX INFO: renamed from: i */
    public final dt7 f35807i;

    /* JADX INFO: renamed from: j */
    public final boolean f35808j;

    /* JADX INFO: renamed from: k */
    public final boolean f35809k;

    /* JADX INFO: renamed from: l */
    public final int[] f35810l;

    /* JADX INFO: renamed from: m */
    public final int f35811m;

    /* JADX INFO: renamed from: n */
    public final int[] f35812n;

    public uk1(dt7 dt7Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.f35807i = dt7Var;
        this.f35808j = z;
        this.f35809k = z2;
        this.f35810l = iArr;
        this.f35811m = i;
        this.f35812n = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5877y(parcel, 1, this.f35807i, i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f35808j ? 1 : 0);
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(this.f35809k ? 1 : 0);
        int[] iArr = this.f35810l;
        if (iArr != null) {
            int iM5849E2 = jt4.m5849E(parcel, 4);
            parcel.writeIntArray(iArr);
            jt4.m5850F(parcel, iM5849E2);
        }
        jt4.m5848D(parcel, 5, 4);
        parcel.writeInt(this.f35811m);
        int[] iArr2 = this.f35812n;
        if (iArr2 != null) {
            int iM5849E3 = jt4.m5849E(parcel, 6);
            parcel.writeIntArray(iArr2);
            jt4.m5850F(parcel, iM5849E3);
        }
        jt4.m5850F(parcel, iM5849E);
    }
}
