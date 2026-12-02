package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import p000.b65;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new b65(13);

    /* JADX INFO: renamed from: i */
    public final int f1127i;

    /* JADX INFO: renamed from: j */
    public final float f1128j;

    public RatingCompat(int i, float f) {
        this.f1127i = i;
        this.f1128j = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f1127i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f1127i);
        sb.append(" rating=");
        float f = this.f1128j;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1127i);
        parcel.writeFloat(this.f1128j);
    }
}
