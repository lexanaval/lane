package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ez9 extends AbstractC0745u1 {
    public static final Parcelable.Creator<ez9> CREATOR = new b65(28);

    /* JADX INFO: renamed from: i */
    public final int f8634i;

    /* JADX INFO: renamed from: j */
    public final ok1 f8635j;

    /* JADX INFO: renamed from: k */
    public final lz9 f8636k;

    public ez9(int i, ok1 ok1Var, lz9 lz9Var) {
        this.f8634i = i;
        this.f8635j = ok1Var;
        this.f8636k = lz9Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f8634i);
        jt4.m5877y(parcel, 2, this.f8635j, i);
        jt4.m5877y(parcel, 3, this.f8636k, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
