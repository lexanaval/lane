package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fe7 implements Parcelable {
    public static final Parcelable.Creator<fe7> CREATOR = new b65(12);

    /* JADX INFO: renamed from: i */
    public final int f9285i;

    /* JADX INFO: renamed from: j */
    public final float f9286j;

    /* JADX INFO: renamed from: k */
    public Parcelable f9287k;

    public fe7(int i, float f) {
        this.f9285i = i;
        this.f9286j = f;
    }

    /* JADX INFO: renamed from: c */
    public static fe7 m3479c(float f) {
        if (f >= 0.0f && f <= 100.0f) {
            return new fe7(6, f);
        }
        C0863x8.m11926A("Rating", "Invalid percentage-based rating value");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static fe7 m3480d(int i, float f) {
        float f2;
        if (i == 3) {
            f2 = 3.0f;
        } else if (i == 4) {
            f2 = 4.0f;
        } else {
            if (i != 5) {
                C0863x8.m11926A("Rating", "Invalid rating style (" + i + ") for a star rating");
                return null;
            }
            f2 = 5.0f;
        }
        if (f >= 0.0f && f <= f2) {
            return new fe7(i, f);
        }
        C0863x8.m11926A("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final float m3481a() {
        int i = this.f9285i;
        if ((i == 3 || i == 4 || i == 5) && m3482b()) {
            return this.f9286j;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3482b() {
        return this.f9286j >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f9285i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f9285i);
        sb.append(" rating=");
        float f = this.f9286j;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9285i);
        parcel.writeFloat(this.f9286j);
    }
}
