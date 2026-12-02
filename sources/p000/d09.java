package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d09 extends AbstractC0299i {
    public static final Parcelable.Creator<d09> CREATOR = new ce8((byte) 1);

    /* JADX INFO: renamed from: k */
    public int f5330k;

    /* JADX INFO: renamed from: l */
    public boolean f5331l;

    public d09(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5330k = parcel.readInt();
        this.f5331l = parcel.readInt() != 0;
    }

    @Override // p000.AbstractC0299i, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f5330k);
        parcel.writeInt(this.f5331l ? 1 : 0);
    }
}
