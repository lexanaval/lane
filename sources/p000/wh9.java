package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wh9 extends AbstractC0745u1 {
    public static final Parcelable.Creator<wh9> CREATOR = new kz9(19);

    /* JADX INFO: renamed from: i */
    public final int f38778i;

    /* JADX INFO: renamed from: j */
    public final short f38779j;

    /* JADX INFO: renamed from: k */
    public final short f38780k;

    public wh9(int i, short s, short s2) {
        this.f38778i = i;
        this.f38779j = s;
        this.f38780k = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wh9)) {
            return false;
        }
        wh9 wh9Var = (wh9) obj;
        return this.f38778i == wh9Var.f38778i && this.f38779j == wh9Var.f38779j && this.f38780k == wh9Var.f38780k;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f38778i), Short.valueOf(this.f38779j), Short.valueOf(this.f38780k)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f38778i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f38779j);
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(this.f38780k);
        jt4.m5850F(parcel, iM5849E);
    }
}
