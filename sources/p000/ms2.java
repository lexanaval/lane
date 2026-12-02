package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ms2 extends AbstractC0745u1 {
    public static final Parcelable.Creator<ms2> CREATOR = new f0a((byte) 15);

    /* JADX INFO: renamed from: i */
    public final Bundle f22704i;

    public ms2(Bundle bundle) {
        bundle.getClass();
        this.f22704i = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5875w(parcel, 1, this.f22704i);
        jt4.m5850F(parcel, iM5849E);
    }
}
