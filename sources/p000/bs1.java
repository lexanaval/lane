package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bs1 extends AbstractC0745u1 {
    public static final Parcelable.Creator<bs1> CREATOR = new f0a((byte) 11);

    /* JADX INFO: renamed from: i */
    public final Bundle f3192i;

    public bs1(Bundle bundle) {
        bundle.getClass();
        this.f3192i = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5875w(parcel, 1, this.f3192i);
        jt4.m5850F(parcel, iM5849E);
    }
}
