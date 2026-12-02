package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gx0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<gx0> CREATOR = new kz9((byte) 4);

    /* JADX INFO: renamed from: i */
    public final PendingIntent f11895i;

    public gx0(PendingIntent pendingIntent) {
        tt4.m10387m(pendingIntent);
        this.f11895i = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5877y(parcel, 1, this.f11895i, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
