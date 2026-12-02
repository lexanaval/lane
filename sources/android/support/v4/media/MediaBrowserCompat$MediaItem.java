package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import p000.f0a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new f0a((byte) 22);

    /* JADX INFO: renamed from: i */
    public final int f1115i;

    /* JADX INFO: renamed from: j */
    public final MediaDescriptionCompat f1116j;

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f1115i = parcel.readInt();
        this.f1116j = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f1115i + ", mDescription=" + this.f1116j + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1115i);
        this.f1116j.writeToParcel(parcel, i);
    }
}
