package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ex0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<ex0> CREATOR = new kz9((byte) 9);

    /* JADX INFO: renamed from: i */
    public final boolean f8521i;

    public ex0(boolean z) {
        this.f8521i = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ex0) && this.f8521i == ((ex0) obj).f8521i;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f8521i)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f8521i ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
