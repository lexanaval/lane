package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w91 extends AbstractC0745u1 {
    public static final Parcelable.Creator<w91> CREATOR = new f0a((byte) 4);

    /* JADX INFO: renamed from: i */
    public final boolean f38384i;

    public w91(boolean z) {
        this.f38384i = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f38384i ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
