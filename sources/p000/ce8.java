package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ce8 implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f4137a;

    /* JADX INFO: renamed from: a */
    public static de8 m1688a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = ce8.class.getClassLoader();
        }
        int i = parcel.readInt();
        if (i == 0) {
            return new de8();
        }
        z16 z16VarMo5424h = kc8.f17611j.mo5424h();
        for (int i2 = 0; i2 < i; i2++) {
            z16VarMo5424h.add(parcel.readValue(classLoader));
        }
        return new de8(z16VarMo5424h.m12836f());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4137a) {
            case 0:
                return m1688a(parcel, null);
            default:
                return new d09(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f4137a) {
            case 0:
                return new de8[i];
            default:
                return new d09[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f4137a) {
            case 0:
                return m1688a(parcel, classLoader);
            default:
                return new d09(parcel, classLoader);
        }
    }
}
