package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ta6 implements Parcelable {
    public static final Parcelable.Creator<ta6> CREATOR = new b65(11);

    /* JADX INFO: renamed from: i */
    public final String f33618i;

    /* JADX INFO: renamed from: j */
    public final CharSequence f33619j;

    /* JADX INFO: renamed from: k */
    public final int f33620k;

    /* JADX INFO: renamed from: l */
    public final Bundle f33621l;

    public ta6(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        this.f33618i = string;
        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        charSequence.getClass();
        this.f33619j = charSequence;
        this.f33620k = parcel.readInt();
        this.f33621l = parcel.readBundle(d65.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Action:mName='" + ((Object) this.f33619j) + ", mIcon=" + this.f33620k + ", mExtras=" + this.f33621l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f33618i);
        TextUtils.writeToParcel(this.f33619j, parcel, i);
        parcel.writeInt(this.f33620k);
        parcel.writeBundle(this.f33621l);
    }

    public ta6(String str, CharSequence charSequence, int i, Bundle bundle) {
        this.f33618i = str;
        this.f33619j = charSequence;
        this.f33620k = i;
        this.f33621l = bundle;
    }
}
