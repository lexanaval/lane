package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: qw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0627qw extends AbstractC0745u1 {
    public static final Parcelable.Creator<C0627qw> CREATOR = f0a.f8675b;

    /* JADX INFO: renamed from: l */
    public static final C0627qw f29420l;

    /* JADX INFO: renamed from: i */
    public final wf1 f29421i;

    /* JADX INFO: renamed from: j */
    public final boolean f29422j;

    /* JADX INFO: renamed from: k */
    public boolean f29423k;

    static {
        C0627qw c0627qw = new C0627qw(null, false);
        c0627qw.f29423k = false;
        f29420l = c0627qw;
    }

    public C0627qw(wf1 wf1Var, boolean z) {
        this.f29421i = wf1Var;
        this.f29422j = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0627qw)) {
            return false;
        }
        C0627qw c0627qw = (C0627qw) obj;
        return sd5.m9716B(this.f29421i, c0627qw.f29421i) && this.f29423k == c0627qw.f29423k && this.f29422j == c0627qw.f29422j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29421i, Boolean.valueOf(this.f29423k), Boolean.valueOf(this.f29422j)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f29421i);
        return tc5.m10173p(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.f29423k) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5877y(parcel, 1, this.f29421i, i);
        jt4.m5848D(parcel, 2, 4);
        parcel.writeInt(this.f29422j ? 1 : 0);
        jt4.m5850F(parcel, iM5849E);
    }
}
