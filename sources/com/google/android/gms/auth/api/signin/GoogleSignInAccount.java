package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0745u1;
import p000.b65;
import p000.jt4;
import p000.tt4;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC0745u1 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new b65((byte) 24);

    /* JADX INFO: renamed from: i */
    public final String f4739i;

    /* JADX INFO: renamed from: j */
    public final String f4740j;

    /* JADX INFO: renamed from: k */
    public final String f4741k;

    /* JADX INFO: renamed from: l */
    public final String f4742l;

    /* JADX INFO: renamed from: m */
    public final Uri f4743m;

    /* JADX INFO: renamed from: n */
    public String f4744n;

    /* JADX INFO: renamed from: o */
    public final long f4745o;

    /* JADX INFO: renamed from: p */
    public final String f4746p;

    /* JADX INFO: renamed from: q */
    public final ArrayList f4747q;

    /* JADX INFO: renamed from: r */
    public final String f4748r;

    /* JADX INFO: renamed from: s */
    public final String f4749s;

    /* JADX INFO: renamed from: t */
    public final HashSet f4750t = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.f4739i = str;
        this.f4740j = str2;
        this.f4741k = str3;
        this.f4742l = str4;
        this.f4743m = uri;
        this.f4744n = str5;
        this.f4745o = j;
        this.f4746p = str6;
        this.f4747q = arrayList;
        this.f4748r = str7;
        this.f4749s = str8;
    }

    /* JADX INFO: renamed from: b */
    public static GoogleSignInAccount m1928b(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        tt4.m10385k(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f4744n = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f4746p.equals(this.f4746p)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f4747q);
        hashSet.addAll(googleSignInAccount.f4750t);
        HashSet hashSet2 = new HashSet(this.f4747q);
        hashSet2.addAll(this.f4750t);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.f4746p.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f4747q);
        hashSet.addAll(this.f4750t);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5878z(parcel, 2, this.f4739i);
        jt4.m5878z(parcel, 3, this.f4740j);
        jt4.m5878z(parcel, 4, this.f4741k);
        jt4.m5878z(parcel, 5, this.f4742l);
        jt4.m5877y(parcel, 6, this.f4743m, i);
        jt4.m5878z(parcel, 7, this.f4744n);
        jt4.m5848D(parcel, 8, 8);
        parcel.writeLong(this.f4745o);
        jt4.m5878z(parcel, 9, this.f4746p);
        jt4.m5846B(parcel, 10, this.f4747q);
        jt4.m5878z(parcel, 11, this.f4748r);
        jt4.m5878z(parcel, 12, this.f4749s);
        jt4.m5850F(parcel, iM5849E);
    }
}
