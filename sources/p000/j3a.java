package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j3a extends AbstractC0745u1 {
    public static final Parcelable.Creator<j3a> CREATOR = new kz9((byte) 28);

    /* JADX INFO: renamed from: i */
    public Bundle f15664i;

    /* JADX INFO: renamed from: j */
    public kt2[] f15665j;

    /* JADX INFO: renamed from: k */
    public int f15666k;

    /* JADX INFO: renamed from: l */
    public uk1 f15667l;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5875w(parcel, 1, this.f15664i);
        jt4.m5845A(parcel, 2, this.f15665j, i);
        int i2 = this.f15666k;
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(i2);
        jt4.m5877y(parcel, 4, this.f15667l, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
