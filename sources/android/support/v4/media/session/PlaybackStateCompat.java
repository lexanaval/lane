package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import p000.b65;
import p000.e65;
import p000.ml1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new b65(10);

    /* JADX INFO: renamed from: i */
    public final int f1139i;

    /* JADX INFO: renamed from: j */
    public final long f1140j;

    /* JADX INFO: renamed from: k */
    public final long f1141k;

    /* JADX INFO: renamed from: l */
    public final float f1142l;

    /* JADX INFO: renamed from: m */
    public final long f1143m;

    /* JADX INFO: renamed from: n */
    public final int f1144n;

    /* JADX INFO: renamed from: o */
    public final CharSequence f1145o;

    /* JADX INFO: renamed from: p */
    public final long f1146p;

    /* JADX INFO: renamed from: q */
    public final ArrayList f1147q;

    /* JADX INFO: renamed from: r */
    public final long f1148r;

    /* JADX INFO: renamed from: s */
    public final Bundle f1149s;

    /* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C0027b();

        /* JADX INFO: renamed from: i */
        public final String f1150i;

        /* JADX INFO: renamed from: j */
        public final CharSequence f1151j;

        /* JADX INFO: renamed from: k */
        public final int f1152k;

        /* JADX INFO: renamed from: l */
        public final Bundle f1153l;

        public CustomAction(Parcel parcel) {
            this.f1150i = parcel.readString();
            this.f1151j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f1152k = parcel.readInt();
            this.f1153l = parcel.readBundle(e65.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f1151j) + ", mIcon=" + this.f1152k + ", mExtras=" + this.f1153l;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f1150i);
            TextUtils.writeToParcel(this.f1151j, parcel, i);
            parcel.writeInt(this.f1152k);
            parcel.writeBundle(this.f1153l);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f1139i = parcel.readInt();
        this.f1140j = parcel.readLong();
        this.f1142l = parcel.readFloat();
        this.f1146p = parcel.readLong();
        this.f1141k = parcel.readLong();
        this.f1143m = parcel.readLong();
        this.f1145o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1147q = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f1148r = parcel.readLong();
        this.f1149s = parcel.readBundle(e65.class.getClassLoader());
        this.f1144n = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f1139i);
        sb.append(", position=");
        sb.append(this.f1140j);
        sb.append(", buffered position=");
        sb.append(this.f1141k);
        sb.append(", speed=");
        sb.append(this.f1142l);
        sb.append(", updated=");
        sb.append(this.f1146p);
        sb.append(", actions=");
        sb.append(this.f1143m);
        sb.append(", error code=");
        sb.append(this.f1144n);
        sb.append(", error message=");
        sb.append(this.f1145o);
        sb.append(", custom actions=");
        sb.append(this.f1147q);
        sb.append(", active item id=");
        return ml1.m7223k(this.f1148r, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1139i);
        parcel.writeLong(this.f1140j);
        parcel.writeFloat(this.f1142l);
        parcel.writeLong(this.f1146p);
        parcel.writeLong(this.f1141k);
        parcel.writeLong(this.f1143m);
        TextUtils.writeToParcel(this.f1145o, parcel, i);
        parcel.writeTypedList(this.f1147q);
        parcel.writeLong(this.f1148r);
        parcel.writeBundle(this.f1149s);
        parcel.writeInt(this.f1144n);
    }
}
