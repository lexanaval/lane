package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import p000.b65;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new b65(6);

    /* JADX INFO: renamed from: i */
    public int f1134i;

    /* JADX INFO: renamed from: j */
    public int f1135j;

    /* JADX INFO: renamed from: k */
    public int f1136k;

    /* JADX INFO: renamed from: l */
    public int f1137l;

    /* JADX INFO: renamed from: m */
    public int f1138m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1134i);
        parcel.writeInt(this.f1136k);
        parcel.writeInt(this.f1137l);
        parcel.writeInt(this.f1138m);
        parcel.writeInt(this.f1135j);
    }
}
