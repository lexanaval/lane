package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class be0 extends ce0 {
    public static final Parcelable.Creator<be0> CREATOR = new m3a((byte) 1);

    /* JADX INFO: renamed from: i */
    public final ar2 f2544i;

    /* JADX INFO: renamed from: j */
    public final String f2545j;

    /* JADX INFO: renamed from: k */
    public final int f2546k;

    public be0(int i, String str, int i2) {
        try {
            this.f2544i = ar2.m549a(i);
            this.f2545j = str;
            this.f2546k = i2;
        } catch (yq2 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof be0)) {
            return false;
        }
        be0 be0Var = (be0) obj;
        return sd5.m9716B(this.f2544i, be0Var.f2544i) && sd5.m9716B(this.f2545j, be0Var.f2545j) && sd5.m9716B(Integer.valueOf(this.f2546k), Integer.valueOf(be0Var.f2546k));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2544i, this.f2545j, Integer.valueOf(this.f2546k)});
    }

    public final String toString() {
        j05 j05Var = new j05(getClass().getSimpleName(), (byte) 27);
        String strValueOf = String.valueOf((int) this.f2544i.f1522i);
        u0a u0aVar = new u0a((byte) 26, false);
        ((j05) j05Var.f15464l).f15464l = u0aVar;
        j05Var.f15464l = u0aVar;
        u0aVar.f15463k = strValueOf;
        u0aVar.f15462j = "errorCode";
        String str = this.f2545j;
        if (str != null) {
            j05Var.m5400E(str, "errorMessage");
        }
        return j05Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        byte b = this.f2544i.f1522i;
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(b);
        jt4.m5878z(parcel, 3, this.f2545j);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f2546k);
        jt4.m5850F(parcel, iM5849E);
    }
}
