package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p000.AbstractC0745u1;
import p000.jt4;
import p000.kz9;
import p000.tt4;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC0745u1 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new kz9(10);

    /* JADX INFO: renamed from: i */
    public final String f4769i;

    /* JADX INFO: renamed from: j */
    public final GoogleSignInOptions f4770j;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        tt4.m10385k(str);
        this.f4769i = str;
        this.f4770j = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f4769i.equals(signInConfiguration.f4769i)) {
            GoogleSignInOptions googleSignInOptions = signInConfiguration.f4770j;
            GoogleSignInOptions googleSignInOptions2 = this.f4770j;
            if (googleSignInOptions2 == null) {
                if (googleSignInOptions == null) {
                    return true;
                }
            } else if (googleSignInOptions2.equals(googleSignInOptions)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1 * 31;
        String str = this.f4769i;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        GoogleSignInOptions googleSignInOptions = this.f4770j;
        return iHashCode + (googleSignInOptions != null ? googleSignInOptions.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 2, this.f4769i);
        jt4.m5877y(parcel, 5, this.f4770j, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
