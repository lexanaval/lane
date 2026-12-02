package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ma5 extends AbstractC0745u1 {
    public static final Parcelable.Creator<ma5> CREATOR = new b65(29);

    /* JADX INFO: renamed from: i */
    public final int f21110i;

    /* JADX INFO: renamed from: j */
    public final int f21111j;

    /* JADX INFO: renamed from: k */
    public final int f21112k;

    /* JADX INFO: renamed from: l */
    public final long f21113l;

    /* JADX INFO: renamed from: m */
    public final long f21114m;

    /* JADX INFO: renamed from: n */
    public final String f21115n;

    /* JADX INFO: renamed from: o */
    public final String f21116o;

    /* JADX INFO: renamed from: p */
    public final int f21117p;

    /* JADX INFO: renamed from: q */
    public final int f21118q;

    public ma5(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.f21110i = i;
        this.f21111j = i2;
        this.f21112k = i3;
        this.f21113l = j;
        this.f21114m = j2;
        this.f21115n = str;
        this.f21116o = str2;
        this.f21117p = i4;
        this.f21118q = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f21110i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f21111j);
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(this.f21112k);
        jt4.m5848D(parcel, 4, 8);
        parcel.writeLong(this.f21113l);
        jt4.m5848D(parcel, 5, 8);
        parcel.writeLong(this.f21114m);
        jt4.m5878z(parcel, 6, this.f21115n);
        jt4.m5878z(parcel, 7, this.f21116o);
        jt4.m5848D(parcel, 8, 4);
        parcel.writeInt(this.f21117p);
        jt4.m5848D(parcel, 9, 4);
        parcel.writeInt(this.f21118q);
        jt4.m5850F(parcel, iM5849E);
    }
}
