package p000;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz9 extends AbstractC0745u1 {
    public static final Parcelable.Creator<jz9> CREATOR = new kz9(0);

    /* JADX INFO: renamed from: i */
    public final int f17091i;

    /* JADX INFO: renamed from: j */
    public final Account f17092j;

    /* JADX INFO: renamed from: k */
    public final int f17093k;

    /* JADX INFO: renamed from: l */
    public final GoogleSignInAccount f17094l;

    public jz9(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.f17091i = i;
        this.f17092j = account;
        this.f17093k = i2;
        this.f17094l = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f17091i);
        jt4.m5877y(parcel, 2, this.f17092j, i);
        jt4.m5848D(parcel, 3, 4);
        parcel.writeInt(this.f17093k);
        jt4.m5877y(parcel, 4, this.f17094l, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
