package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gi0 implements Parcelable {
    public static final Parcelable.Creator<gi0> CREATOR = new f0a((byte) 3);

    /* JADX INFO: renamed from: i */
    public final ArrayList f11130i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f11131j;

    public gi0(Parcel parcel) {
        this.f11130i = parcel.createStringArrayList();
        this.f11131j = parcel.createTypedArrayList(fi0.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f11130i);
        parcel.writeTypedList(this.f11131j);
    }
}
