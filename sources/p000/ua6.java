package p000;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ua6 implements Parcelable {
    public static final Parcelable.Creator<ua6> CREATOR = new b65((byte) 9);

    /* JADX INFO: renamed from: i */
    public final int f35346i;

    /* JADX INFO: renamed from: j */
    public final long f35347j;

    /* JADX INFO: renamed from: k */
    public final long f35348k;

    /* JADX INFO: renamed from: l */
    public final float f35349l;

    /* JADX INFO: renamed from: m */
    public final long f35350m;

    /* JADX INFO: renamed from: n */
    public final int f35351n;

    /* JADX INFO: renamed from: o */
    public final CharSequence f35352o;

    /* JADX INFO: renamed from: p */
    public final long f35353p;

    /* JADX INFO: renamed from: q */
    public final List f35354q;

    /* JADX INFO: renamed from: r */
    public final long f35355r;

    /* JADX INFO: renamed from: s */
    public final Bundle f35356s;

    /* JADX INFO: renamed from: t */
    public PlaybackState f35357t;

    public ua6(Parcel parcel) {
        this.f35346i = parcel.readInt();
        this.f35347j = parcel.readLong();
        this.f35349l = parcel.readFloat();
        this.f35353p = parcel.readLong();
        this.f35348k = parcel.readLong();
        this.f35350m = parcel.readLong();
        this.f35352o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        List listCreateTypedArrayList = parcel.createTypedArrayList(ta6.CREATOR);
        if (listCreateTypedArrayList == null) {
            js3 js3Var = ms3.f22705j;
            listCreateTypedArrayList = fl7.f9570m;
        }
        this.f35354q = listCreateTypedArrayList;
        this.f35355r = parcel.readLong();
        this.f35356s = parcel.readBundle(d65.class.getClassLoader());
        this.f35351n = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f35346i);
        sb.append(", position=");
        sb.append(this.f35347j);
        sb.append(", buffered position=");
        sb.append(this.f35348k);
        sb.append(", speed=");
        sb.append(this.f35349l);
        sb.append(", updated=");
        sb.append(this.f35353p);
        sb.append(", actions=");
        sb.append(this.f35350m);
        sb.append(", error code=");
        sb.append(this.f35351n);
        sb.append(", error message=");
        sb.append(this.f35352o);
        sb.append(", custom actions=");
        sb.append(this.f35354q);
        sb.append(", active item id=");
        return ml1.m7223k(this.f35355r, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f35346i);
        parcel.writeLong(this.f35347j);
        parcel.writeFloat(this.f35349l);
        parcel.writeLong(this.f35353p);
        parcel.writeLong(this.f35348k);
        parcel.writeLong(this.f35350m);
        TextUtils.writeToParcel(this.f35352o, parcel, i);
        parcel.writeTypedList(this.f35354q);
        parcel.writeLong(this.f35355r);
        parcel.writeBundle(this.f35356s);
        parcel.writeInt(this.f35351n);
    }

    public ua6(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, ArrayList arrayList, long j5, Bundle bundle) {
        List arrayList2;
        this.f35346i = i;
        this.f35347j = j;
        this.f35348k = j2;
        this.f35349l = f;
        this.f35350m = j3;
        this.f35351n = i2;
        this.f35352o = charSequence;
        this.f35353p = j4;
        if (arrayList == null) {
            js3 js3Var = ms3.f22705j;
            arrayList2 = fl7.f9570m;
        } else {
            arrayList2 = new ArrayList(arrayList);
        }
        this.f35354q = arrayList2;
        this.f35355r = j5;
        this.f35356s = bundle;
    }
}
