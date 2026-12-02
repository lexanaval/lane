package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cx0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<cx0> CREATOR = new kz9((byte) 7);

    /* JADX INFO: renamed from: i */
    public final boolean f5229i;

    /* JADX INFO: renamed from: j */
    public final String f5230j;

    public cx0(boolean z, String str) {
        if (z) {
            tt4.m10387m(str);
        }
        this.f5229i = z;
        this.f5230j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx0)) {
            return false;
        }
        cx0 cx0Var = (cx0) obj;
        return this.f5229i == cx0Var.f5229i && sd5.m9716B(this.f5230j, cx0Var.f5230j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5229i), this.f5230j});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f5229i ? 1 : 0);
        jt4.m5878z(parcel, 2, this.f5230j);
        jt4.m5850F(parcel, iM5849E);
    }
}
