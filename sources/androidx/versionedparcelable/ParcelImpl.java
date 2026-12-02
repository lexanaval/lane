package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000.b65;
import p000.gj9;
import p000.hj9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new b65(2);

    /* JADX INFO: renamed from: i */
    public final hj9 f1366i;

    public ParcelImpl(Parcel parcel) {
        this.f1366i = new gj9(parcel).m3553h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new gj9(parcel).m3557l(this.f1366i);
    }

    public ParcelImpl(hj9 hj9Var) {
        this.f1366i = hj9Var;
    }
}
