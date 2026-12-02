package p000;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yx9 extends AbstractC0745u1 implements sq7 {
    public static final Parcelable.Creator<yx9> CREATOR = new b65(23);

    /* JADX INFO: renamed from: i */
    public final int f42506i;

    /* JADX INFO: renamed from: j */
    public final int f42507j;

    /* JADX INFO: renamed from: k */
    public final Intent f42508k;

    public yx9(int i, int i2, Intent intent) {
        this.f42506i = i;
        this.f42507j = i2;
        this.f42508k = intent;
    }

    @Override // p000.sq7
    /* JADX INFO: renamed from: a */
    public final Status mo1936a() {
        return this.f42507j == 0 ? Status.f4786m : Status.f4790q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f42506i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f42507j);
        jt4.m5877y(parcel, 3, this.f42508k, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
