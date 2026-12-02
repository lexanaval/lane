package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public enum ar2 implements Parcelable {
    f1509j(9),
    f1510k(11),
    f1511l(18),
    f1512m(19),
    f1513n(20),
    f1514o(23),
    f1515p(27),
    f1516q(28),
    f1517r(29),
    f1518s(30),
    f1519t(35),
    f1520u(36);

    public static final Parcelable.Creator<ar2> CREATOR = new m3a((byte) 3);

    /* JADX INFO: renamed from: i */
    public final byte f1522i;

    /* JADX WARN: Multi-variable type inference failed */
    ar2(int i) {
        this.f1522i = i;
    }

    /* JADX INFO: renamed from: a */
    public static ar2 m549a(int i) throws yq2 {
        for (ar2 ar2Var : values()) {
            if (i == ar2Var.f1522i) {
                return ar2Var;
            }
        }
        Locale locale = Locale.US;
        throw new yq2(tc5.m10168k(i, "Error code ", " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1522i);
    }
}
