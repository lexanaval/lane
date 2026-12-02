package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e2a extends AbstractC0745u1 {
    public static final Parcelable.Creator<e2a> CREATOR = new kz9(25);

    /* JADX INFO: renamed from: i */
    public final q2a f7061i;

    /* JADX INFO: renamed from: j */
    public final q2a f7062j;

    public e2a(q2a q2aVar, q2a q2aVar2) {
        this.f7061i = q2aVar;
        this.f7062j = q2aVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e2a)) {
            return false;
        }
        e2a e2aVar = (e2a) obj;
        return sd5.m9716B(this.f7061i, e2aVar.f7061i) && sd5.m9716B(this.f7062j, e2aVar.f7062j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7061i, this.f7062j});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        q2a q2aVar = this.f7061i;
        jt4.m5876x(parcel, 1, q2aVar == null ? null : q2aVar.m8635k());
        q2a q2aVar2 = this.f7062j;
        jt4.m5876x(parcel, 2, q2aVar2 != null ? q2aVar2.m8635k() : null);
        jt4.m5850F(parcel, iM5849E);
    }
}
