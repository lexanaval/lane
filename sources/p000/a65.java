package p000;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a65 implements Parcelable {
    public static final Parcelable.Creator<a65> CREATOR = new f0a((byte) 27);

    /* JADX INFO: renamed from: i */
    public final e45 f252i;

    /* JADX INFO: renamed from: j */
    public final long f253j;

    /* JADX INFO: renamed from: k */
    public MediaSession.QueueItem f254k;

    public a65(MediaSession.QueueItem queueItem, e45 e45Var, long j) {
        if (j == -1) {
            fr2.m3618q("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.f252i = e45Var;
        this.f253j = j;
        this.f254k = queueItem;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.f252i);
        sb.append(", Id=");
        return ml1.m7223k(this.f253j, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.f252i.writeToParcel(parcel, i);
        parcel.writeLong(this.f253j);
    }

    public a65(Parcel parcel) {
        this.f252i = e45.CREATOR.createFromParcel(parcel);
        this.f253j = parcel.readLong();
    }
}
