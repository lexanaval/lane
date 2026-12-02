package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jy5 implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f17006a;

    public /* synthetic */ jy5(byte b) {
        this.f17006a = b;
    }

    /* JADX INFO: renamed from: a */
    public static ky5 m5898a(Parcel parcel, ClassLoader classLoader) {
        zd8 zd8Var;
        if (classLoader == null) {
            classLoader = jy5.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            zd8Var = ko3.f18341A;
        } else if (i == 1) {
            zd8Var = fv7.f10100e0;
        } else {
            if (i != 2) {
                fr2.m3619r(tc5.m10168k(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            zd8Var = fv7.f10092W;
        }
        return new ky5(value, zd8Var);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f17006a) {
            case 0:
                return m5898a(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0299i.f13562j;
                }
                fr2.m3619r("superState must be null");
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f17006a) {
            case 0:
                return new ky5[i];
            default:
                return new AbstractC0299i[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f17006a) {
            case 0:
                return m5898a(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0299i.f13562j;
                }
                fr2.m3619r("superState must be null");
                return null;
        }
    }
}
