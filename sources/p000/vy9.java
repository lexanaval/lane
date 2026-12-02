package p000;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vy9 extends AbstractC0745u1 implements sq7 {
    public static final Parcelable.Creator<vy9> CREATOR = new b65(27);

    /* JADX INFO: renamed from: i */
    public final ArrayList f37833i;

    /* JADX INFO: renamed from: j */
    public final String f37834j;

    public vy9(String str, ArrayList arrayList) {
        this.f37833i = arrayList;
        this.f37834j = str;
    }

    @Override // p000.sq7
    /* JADX INFO: renamed from: a */
    public final Status mo1936a() {
        return this.f37834j != null ? Status.f4786m : Status.f4790q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        ArrayList arrayList = this.f37833i;
        if (arrayList != null) {
            int iM5849E2 = jt4.m5849E(parcel, 1);
            parcel.writeStringList(arrayList);
            jt4.m5850F(parcel, iM5849E2);
        }
        jt4.m5878z(parcel, 2, this.f37834j);
        jt4.m5850F(parcel, iM5849E);
    }
}
