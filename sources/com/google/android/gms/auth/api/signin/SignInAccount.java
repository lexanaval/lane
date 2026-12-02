package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p000.AbstractC0745u1;
import p000.jt4;
import p000.kz9;
import p000.tt4;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class SignInAccount extends AbstractC0745u1 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new kz9(2);

    /* JADX INFO: renamed from: i */
    public final String f4766i;

    /* JADX INFO: renamed from: j */
    public final GoogleSignInAccount f4767j;

    /* JADX INFO: renamed from: k */
    public final String f4768k;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f4767j = googleSignInAccount;
        tt4.m10386l(str, "8.3 and 8.4 SDKs require non-null email");
        this.f4766i = str;
        tt4.m10386l(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f4768k = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 4, this.f4766i);
        jt4.m5877y(parcel, 7, this.f4767j, i);
        jt4.m5878z(parcel, 8, this.f4768k);
        jt4.m5850F(parcel, iM5849E);
    }
}
