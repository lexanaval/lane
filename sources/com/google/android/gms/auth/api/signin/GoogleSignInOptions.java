package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC0745u1;
import p000.InterfaceC0921yt;
import p000.b65;
import p000.jt4;
import p000.rc3;
import p000.vk4;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractC0745u1 implements InterfaceC0921yt, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: s */
    public static final GoogleSignInOptions f4751s;

    /* JADX INFO: renamed from: t */
    public static final Scope f4752t;

    /* JADX INFO: renamed from: u */
    public static final Scope f4753u;

    /* JADX INFO: renamed from: v */
    public static final Scope f4754v;

    /* JADX INFO: renamed from: w */
    public static final vk4 f4755w;

    /* JADX INFO: renamed from: i */
    public final int f4756i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f4757j;

    /* JADX INFO: renamed from: k */
    public final Account f4758k;

    /* JADX INFO: renamed from: l */
    public final boolean f4759l;

    /* JADX INFO: renamed from: m */
    public final boolean f4760m;

    /* JADX INFO: renamed from: n */
    public final boolean f4761n;

    /* JADX INFO: renamed from: o */
    public final String f4762o;

    /* JADX INFO: renamed from: p */
    public final String f4763p;

    /* JADX INFO: renamed from: q */
    public final ArrayList f4764q;

    /* JADX INFO: renamed from: r */
    public final String f4765r;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        f4752t = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f4753u = scope3;
        f4754v = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f4754v)) {
            Scope scope4 = f4753u;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f4751s = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f4754v)) {
            Scope scope5 = f4753u;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new b65((byte) 26);
        f4755w = new vk4((byte) 25);
    }

    public GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, HashMap map, String str3) {
        this.f4756i = i;
        this.f4757j = arrayList;
        this.f4758k = account;
        this.f4759l = z;
        this.f4760m = z2;
        this.f4761n = z3;
        this.f4762o = str;
        this.f4763p = str2;
        this.f4764q = new ArrayList(map.values());
        this.f4765r = str3;
    }

    /* JADX INFO: renamed from: b */
    public static GoogleSignInOptions m1929b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    /* JADX INFO: renamed from: c */
    public static HashMap m1930c(ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rc3 rc3Var = (rc3) obj;
                map.put(Integer.valueOf(rc3Var.f30291j), rc3Var);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        String str = this.f4762o;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList = googleSignInOptions.f4757j;
            String str2 = googleSignInOptions.f4762o;
            Account account = googleSignInOptions.f4758k;
            if (!this.f4764q.isEmpty() || !googleSignInOptions.f4764q.isEmpty()) {
                return false;
            }
            ArrayList arrayList2 = this.f4757j;
            if (arrayList2.size() != new ArrayList(arrayList).size() || !arrayList2.containsAll(new ArrayList(arrayList))) {
                return false;
            }
            Account account2 = this.f4758k;
            if (account2 == null) {
                if (account != null) {
                    return false;
                }
            } else if (!account2.equals(account)) {
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            return this.f4761n == googleSignInOptions.f4761n && this.f4759l == googleSignInOptions.f4759l && this.f4760m == googleSignInOptions.f4760m && TextUtils.equals(this.f4765r, googleSignInOptions.f4765r);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4757j;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((Scope) arrayList2.get(i)).f4785j);
        }
        Collections.sort(arrayList);
        int iHashCode = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.f4758k;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.f4762o;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.f4761n ? 1 : 0)) * 31) + (this.f4759l ? 1 : 0)) * 31) + (this.f4760m ? 1 : 0)) * 31;
        String str2 = this.f4765r;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f4756i);
        jt4.m5846B(parcel, 2, new ArrayList(this.f4757j));
        jt4.m5877y(parcel, 3, this.f4758k, i);
        jt4.m5848D(parcel, 4, 4);
        parcel.writeInt(this.f4759l ? 1 : 0);
        jt4.m5848D(parcel, 5, 4);
        parcel.writeInt(this.f4760m ? 1 : 0);
        jt4.m5848D(parcel, 6, 4);
        parcel.writeInt(this.f4761n ? 1 : 0);
        jt4.m5878z(parcel, 7, this.f4762o);
        jt4.m5878z(parcel, 8, this.f4763p);
        jt4.m5846B(parcel, 9, this.f4764q);
        jt4.m5878z(parcel, 10, this.f4765r);
        jt4.m5850F(parcel, iM5849E);
    }
}
