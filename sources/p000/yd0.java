package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yd0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<yd0> CREATOR = new kz9(24);

    /* JADX INFO: renamed from: i */
    public final boolean f41698i;

    public yd0(boolean z) {
        this.f41698i = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yd0) && this.f41698i == ((yd0) obj).f41698i;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f41698i)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f41698i ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
