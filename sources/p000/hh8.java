package p000;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hh8 {

    /* JADX INFO: renamed from: c */
    public static final ReentrantLock f12821c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static hh8 f12822d;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f12823a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f12824b;

    public hh8(Context context) {
        this.f12824b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public static hh8 m4530a(Context context) {
        tt4.m10387m(context);
        ReentrantLock reentrantLock = f12821c;
        reentrantLock.lock();
        try {
            hh8 hh8Var = f12822d;
            if (hh8Var == null) {
                hh8Var = new hh8(context.getApplicationContext());
                f12822d = hh8Var;
            }
            return hh8Var;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m4531f(String str, String str2) {
        return tc5.m10173p(new StringBuilder(str.length() + 1 + String.valueOf(str2).length()), str, ":", str2);
    }

    /* JADX INFO: renamed from: b */
    public final GoogleSignInAccount m4532b() {
        String strM4535e;
        String strM4535e2 = m4535e("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM4535e2) && (strM4535e = m4535e(m4531f("googleSignInAccount", strM4535e2))) != null) {
            try {
                return GoogleSignInAccount.m1928b(strM4535e);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m4533c(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        tt4.m10387m(googleSignInAccount);
        tt4.m10387m(googleSignInOptions);
        String str = googleSignInAccount.f4746p;
        m4534d("defaultGoogleSignInAccount", str);
        String strM4531f = m4531f("googleSignInAccount", str);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = googleSignInAccount.f4739i;
            if (str2 != null) {
                jSONObject.put("id", str2);
            }
            String str3 = googleSignInAccount.f4740j;
            if (str3 != null) {
                jSONObject.put("tokenId", str3);
            }
            String str4 = googleSignInAccount.f4741k;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
            String str5 = googleSignInAccount.f4742l;
            if (str5 != null) {
                jSONObject.put("displayName", str5);
            }
            String str6 = googleSignInAccount.f4748r;
            if (str6 != null) {
                jSONObject.put("givenName", str6);
            }
            String str7 = googleSignInAccount.f4749s;
            if (str7 != null) {
                jSONObject.put("familyName", str7);
            }
            Uri uri = googleSignInAccount.f4743m;
            if (uri != null) {
                jSONObject.put("photoUrl", uri.toString());
            }
            String str8 = googleSignInAccount.f4744n;
            if (str8 != null) {
                jSONObject.put("serverAuthCode", str8);
            }
            jSONObject.put("expirationTime", googleSignInAccount.f4745o);
            jSONObject.put("obfuscatedIdentifier", str);
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = googleSignInAccount.f4747q;
            Scope[] scopeArr = (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
            Arrays.sort(scopeArr, vk4.f37220j);
            int i = 0;
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.f4785j);
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            m4534d(strM4531f, jSONObject.toString());
            String strM4531f2 = m4531f("googleSignInOptions", str);
            String str9 = googleSignInOptions.f4763p;
            String str10 = googleSignInOptions.f4762o;
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList2 = googleSignInOptions.f4757j;
                Collections.sort(arrayList2, GoogleSignInOptions.f4755w);
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    jSONArray2.put(((Scope) obj).f4785j);
                }
                jSONObject2.put("scopes", jSONArray2);
                Account account = googleSignInOptions.f4758k;
                if (account != null) {
                    jSONObject2.put("accountName", account.name);
                }
                jSONObject2.put("idTokenRequested", googleSignInOptions.f4759l);
                jSONObject2.put("forceCodeForRefreshToken", googleSignInOptions.f4761n);
                jSONObject2.put("serverAuthRequested", googleSignInOptions.f4760m);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("serverClientId", str10);
                }
                if (!TextUtils.isEmpty(str9)) {
                    jSONObject2.put("hostedDomain", str9);
                }
                m4534d(strM4531f2, jSONObject2.toString());
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4534d(String str, String str2) {
        ReentrantLock reentrantLock = this.f12823a;
        reentrantLock.lock();
        try {
            this.f12824b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m4535e(String str) {
        ReentrantLock reentrantLock = this.f12823a;
        reentrantLock.lock();
        try {
            return this.f12824b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
