package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kp1 extends AbstractC0745u1 {
    public static final Parcelable.Creator<kp1> CREATOR = new f0a((byte) 8);

    /* JADX INFO: renamed from: i */
    public final PendingIntent f18400i;

    /* JADX INFO: renamed from: j */
    public final np1 f18401j;

    public kp1(PendingIntent pendingIntent, np1 np1Var) {
        this.f18400i = pendingIntent;
        this.f18401j = np1Var;
        if (pendingIntent == null && np1Var == null) {
            fr2.m3618q("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5877y(parcel, 1, this.f18400i, i);
        jt4.m5877y(parcel, 2, this.f18401j, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
