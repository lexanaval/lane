package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class er8 extends AbstractC0745u1 {
    public static final Parcelable.Creator<er8> CREATOR = new b65(22);

    /* JADX INFO: renamed from: i */
    public final int f8321i;

    /* JADX INFO: renamed from: j */
    public List f8322j;

    public er8(int i, List list) {
        this.f8321i = i;
        this.f8322j = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f8321i);
        jt4.m5846B(parcel, 2, this.f8322j);
        jt4.m5850F(parcel, iM5849E);
    }
}
