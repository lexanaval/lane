package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cl7 extends AbstractC0745u1 {
    public static final Parcelable.Creator<cl7> CREATOR = new m3a((byte) 4);

    /* JADX INFO: renamed from: i */
    public final String f4624i;

    /* JADX INFO: renamed from: j */
    public final String f4625j;

    /* JADX INFO: renamed from: k */
    public final String f4626k;

    /* JADX INFO: renamed from: l */
    public final String f4627l;

    /* JADX INFO: renamed from: m */
    public final String f4628m;

    /* JADX INFO: renamed from: n */
    public int f4629n;

    /* JADX INFO: renamed from: o */
    public final String f4630o;

    public cl7(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f4624i = str;
        this.f4625j = str2;
        this.f4626k = str3;
        this.f4627l = str4;
        this.f4628m = str5;
        this.f4629n = i;
        this.f4630o = str6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 1, this.f4624i);
        jt4.m5878z(parcel, 2, this.f4625j);
        jt4.m5878z(parcel, 3, this.f4626k);
        jt4.m5878z(parcel, 4, this.f4627l);
        jt4.m5878z(parcel, 5, this.f4628m);
        int i2 = this.f4629n;
        jt4.m5848D(parcel, 6, 4);
        parcel.writeInt(i2);
        jt4.m5878z(parcel, 7, this.f4630o);
        jt4.m5850F(parcel, iM5849E);
    }

    public cl7(String str, String str2, String str3, String str4, String str5) {
        this.f4624i = str;
        this.f4625j = str2;
        this.f4626k = str3;
        this.f4627l = str4;
        this.f4628m = str5;
        this.f4630o = "fcm-26.0.2";
    }
}
