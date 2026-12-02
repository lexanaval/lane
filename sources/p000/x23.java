package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x23 implements Parcelable {
    public static final Parcelable.Creator<x23> CREATOR = new f0a((byte) 17);

    /* JADX INFO: renamed from: i */
    public ArrayList f39607i;

    /* JADX INFO: renamed from: j */
    public ArrayList f39608j;

    /* JADX INFO: renamed from: k */
    public fi0[] f39609k;

    /* JADX INFO: renamed from: l */
    public int f39610l;

    /* JADX INFO: renamed from: m */
    public String f39611m;

    /* JADX INFO: renamed from: n */
    public ArrayList f39612n;

    /* JADX INFO: renamed from: o */
    public ArrayList f39613o;

    /* JADX INFO: renamed from: p */
    public ArrayList f39614p;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f39607i);
        parcel.writeStringList(this.f39608j);
        parcel.writeTypedArray(this.f39609k, i);
        parcel.writeInt(this.f39610l);
        parcel.writeString(this.f39611m);
        parcel.writeStringList(this.f39612n);
        parcel.writeTypedList(this.f39613o);
        parcel.writeTypedList(this.f39614p);
    }
}
