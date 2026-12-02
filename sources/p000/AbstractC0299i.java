package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: i */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0299i implements Parcelable {

    /* JADX INFO: renamed from: i */
    public final Parcelable f13563i;

    /* JADX INFO: renamed from: j */
    public static final C0262h f13562j = new C0262h();
    public static final Parcelable.Creator<AbstractC0299i> CREATOR = new jy5(1);

    public AbstractC0299i(Parcelable parcelable) {
        if (parcelable != null) {
            this.f13563i = parcelable == f13562j ? null : parcelable;
        } else {
            fr2.m3618q("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f13563i, i);
    }

    public AbstractC0299i() {
        this.f13563i = null;
    }

    public AbstractC0299i(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f13563i = parcelable == null ? f13562j : parcelable;
    }
}
