package p000;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tv2 implements uv2 {

    /* JADX INFO: renamed from: l */
    public static final Object f34721l = new Object();

    /* JADX INFO: renamed from: a */
    public final iv2 f34722a;

    /* JADX INFO: renamed from: b */
    public final rv2 f34723b;

    /* JADX INFO: renamed from: c */
    public final dz3 f34724c;

    /* JADX INFO: renamed from: d */
    public final gh9 f34725d;

    /* JADX INFO: renamed from: e */
    public final lf4 f34726e;

    /* JADX INFO: renamed from: f */
    public final Object f34727f;

    /* JADX INFO: renamed from: g */
    public final ExecutorService f34728g;

    /* JADX INFO: renamed from: h */
    public final f48 f34729h;

    /* JADX INFO: renamed from: i */
    public String f34730i;

    /* JADX INFO: renamed from: j */
    public final HashSet f34731j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f34732k;

    static {
        new AtomicInteger(1);
    }

    public tv2(iv2 iv2Var, gb7 gb7Var, ExecutorService executorService, f48 f48Var) {
        iv2Var.m5318a();
        rv2 rv2Var = new rv2(iv2Var.f15253a, gb7Var);
        dz3 dz3Var = new dz3(iv2Var);
        de7 de7Var = de7.f6018j;
        if (de7Var == null) {
            de7Var = new de7((byte) 7);
            de7.f6018j = de7Var;
        }
        gh9 gh9Var = gh9.f11126c;
        if (gh9Var == null) {
            gh9Var = new gh9(de7Var);
            gh9.f11126c = gh9Var;
        }
        lf4 lf4Var = new lf4(new pg1(iv2Var, (byte) 2));
        this.f34727f = new Object();
        this.f34731j = new HashSet();
        this.f34732k = new ArrayList();
        this.f34722a = iv2Var;
        this.f34723b = rv2Var;
        this.f34724c = dz3Var;
        this.f34725d = gh9Var;
        this.f34726e = lf4Var;
        this.f34728g = executorService;
        this.f34729h = f48Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m10412a() {
        zf0 zf0VarM2684A;
        synchronized (f34721l) {
            iv2 iv2Var = this.f34722a;
            iv2Var.m5318a();
            ep3 ep3VarM3083h = ep3.m3083h(iv2Var.f15253a);
            try {
                zf0VarM2684A = this.f34724c.m2684A();
                int i = zf0VarM2684A.f43270b;
                if (i == 2 || i == 1) {
                    String strM10417f = m10417f(zf0VarM2684A);
                    dz3 dz3Var = this.f34724c;
                    yf0 yf0VarM12925a = zf0VarM2684A.m12925a();
                    yf0VarM12925a.f41783a = strM10417f;
                    yf0VarM12925a.f41784b = 3;
                    zf0VarM2684A = yf0VarM12925a.m12631a();
                    dz3Var.m2706s(zf0VarM2684A);
                }
                if (ep3VarM3083h != null) {
                    ep3VarM3083h.m3110X();
                }
            } catch (Throwable th) {
                if (ep3VarM3083h != null) {
                    ep3VarM3083h.m3110X();
                }
                throw th;
            }
        }
        m10420i(zf0VarM2684A);
        this.f34729h.execute(new sv2(this, (byte) 1));
    }

    /* JADX INFO: renamed from: b */
    public final zf0 m10413b(zf0 zf0Var) throws vv2 {
        int i;
        eg0 eg0Var;
        eg0 eg0VarM9425f;
        rv2 rv2Var = this.f34723b;
        iv2 iv2Var = this.f34722a;
        iv2Var.m5318a();
        String str = iv2Var.f15255c.f3330a;
        String str2 = zf0Var.f43269a;
        iv2 iv2Var2 = this.f34722a;
        iv2Var2.m5318a();
        String str3 = iv2Var2.f15255c.f3337h;
        String str4 = zf0Var.f43272d;
        wn7 wn7Var = rv2Var.f31187c;
        if (!wn7Var.m11592a()) {
            throw new vv2("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM9421a = rv2.m9421a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i2 = 0;
        while (true) {
            if (i2 > 1) {
                throw new vv2("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM9429c = rv2Var.m9429c(urlM9421a, str);
            try {
                try {
                    httpURLConnectionM9429c.setRequestMethod("POST");
                    httpURLConnectionM9429c.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM9429c.setDoOutput(true);
                    rv2.m9427h(httpURLConnectionM9429c);
                    int responseCode = httpURLConnectionM9429c.getResponseCode();
                    wn7Var.m11593b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        eg0VarM9425f = rv2.m9425f(httpURLConnectionM9429c);
                        httpURLConnectionM9429c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    rv2.m9422b(httpURLConnectionM9429c, null, str, str3);
                    i = i2;
                    try {
                        if (responseCode == 401 || responseCode == 404) {
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            eg0Var = new eg0(0L, 3, null);
                        } else {
                            if (responseCode == 429) {
                                throw new vv2("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                if (((byte) (0 | 1)) != 1) {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                                eg0Var = new eg0(0L, 2, null);
                            } else {
                                httpURLConnectionM9429c.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                i2 = i + 1;
                            }
                        }
                        httpURLConnectionM9429c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        eg0VarM9425f = eg0Var;
                        break;
                    } catch (IOException | AssertionError unused) {
                        continue;
                    }
                } catch (IOException | AssertionError unused2) {
                    i = i2;
                }
            } catch (Throwable th) {
                httpURLConnectionM9429c.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        int iM8171B = ov6.m8171B(eg0VarM9425f.f7634c);
        if (iM8171B == 0) {
            String str5 = eg0VarM9425f.f7632a;
            long j = eg0VarM9425f.f7633b;
            this.f34725d.f11127a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            yf0 yf0VarM12925a = zf0Var.m12925a();
            yf0VarM12925a.f41785c = str5;
            yf0VarM12925a.f41787e = j;
            byte b = (byte) (yf0VarM12925a.f41790h | 1);
            yf0VarM12925a.f41788f = jCurrentTimeMillis;
            yf0VarM12925a.f41790h = (byte) (b | 2);
            return yf0VarM12925a.m12631a();
        }
        if (iM8171B == 1) {
            yf0 yf0VarM12925a2 = zf0Var.m12925a();
            yf0VarM12925a2.f41789g = "BAD CONFIG";
            yf0VarM12925a2.f41784b = 5;
            return yf0VarM12925a2.m12631a();
        }
        if (iM8171B != 2) {
            throw new vv2("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.f34730i = null;
        }
        yf0 yf0VarM12925a3 = zf0Var.m12925a();
        yf0VarM12925a3.f41784b = 2;
        return yf0VarM12925a3.m12631a();
    }

    /* JADX INFO: renamed from: c */
    public final z3a m10414c() {
        String str;
        m10416e();
        synchronized (this) {
            str = this.f34730i;
        }
        if (str != null) {
            return du4.m2562v(str);
        }
        vq8 vq8Var = new vq8();
        ja3 ja3Var = new ja3(vq8Var);
        synchronized (this.f34727f) {
            this.f34732k.add(ja3Var);
        }
        z3a z3aVar = vq8Var.f37466a;
        this.f34728g.execute(new sv2(this, (byte) 0));
        return z3aVar;
    }

    /* JADX INFO: renamed from: d */
    public final z3a m10415d() {
        m10416e();
        vq8 vq8Var = new vq8();
        aa3 aa3Var = new aa3(this.f34725d, vq8Var);
        synchronized (this.f34727f) {
            this.f34732k.add(aa3Var);
        }
        z3a z3aVar = vq8Var.f37466a;
        this.f34728g.execute(new sv2(this, (byte) 2));
        return z3aVar;
    }

    /* JADX INFO: renamed from: e */
    public final void m10416e() {
        iv2 iv2Var = this.f34722a;
        iv2Var.m5318a();
        tt4.m10386l(iv2Var.f15255c.f3331b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        iv2Var.m5318a();
        tt4.m10386l(iv2Var.f15255c.f3337h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        iv2Var.m5318a();
        tt4.m10386l(iv2Var.f15255c.f3330a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        iv2Var.m5318a();
        String str = iv2Var.f15255c.f3331b;
        Pattern pattern = gh9.f11125b;
        tt4.m10382h("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        iv2Var.m5318a();
        tt4.m10382h("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", gh9.f11125b.matcher(iv2Var.f15255c.f3330a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX INFO: renamed from: f */
    public final String m10417f(zf0 zf0Var) {
        l34 l34Var;
        String strEncodeToString;
        String str;
        String str2;
        PublicKey publicKeyGeneratePublic;
        iv2 iv2Var = this.f34722a;
        iv2Var.m5318a();
        String str3 = iv2Var.f15254b;
        if (!str3.equals("CHIME_ANDROID_SDK")) {
            iv2Var.m5318a();
            if ("[DEFAULT]".equals(str3)) {
                if (zf0Var.f43270b == 1) {
                    l34Var = ((nq3) this.f34726e.get()).f24224a;
                    strEncodeToString = null;
                    str = (String) l34Var.m6524b(nq3.f24222d, null);
                    if (str != null) {
                        strEncodeToString = str;
                    } else {
                        str2 = (String) l34Var.m6524b(nq3.f24221c, null);
                        if (str2 != null) {
                            try {
                                publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                                Log.w("ContentValues", "Invalid key stored " + e);
                                publicKeyGeneratePublic = null;
                            }
                            if (publicKeyGeneratePublic != null) {
                                try {
                                    byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                                    bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
                                    strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
                                } catch (NoSuchAlgorithmException unused) {
                                    Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                                }
                            }
                        }
                    }
                    if (TextUtils.isEmpty(strEncodeToString)) {
                        return de7.m2371c();
                    }
                    return strEncodeToString;
                }
            }
        } else if (zf0Var.f43270b == 1) {
            l34Var = ((nq3) this.f34726e.get()).f24224a;
            strEncodeToString = null;
            str = (String) l34Var.m6524b(nq3.f24222d, null);
            if (str != null) {
                strEncodeToString = str;
            } else {
                str2 = (String) l34Var.m6524b(nq3.f24221c, null);
                if (str2 != null) {
                    publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                    if (publicKeyGeneratePublic != null) {
                        byte[] bArrDigest2 = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                        bArrDigest2[0] = (byte) (((bArrDigest2[0] & 15) + 112) & 255);
                        strEncodeToString = Base64.encodeToString(bArrDigest2, 0, 8, 11);
                    }
                }
            }
            if (TextUtils.isEmpty(strEncodeToString)) {
                return de7.m2371c();
            }
            return strEncodeToString;
        }
        return de7.m2371c();
    }

    /* JADX INFO: renamed from: g */
    public final zf0 m10418g(zf0 zf0Var) throws vv2 {
        pf0 pf0VarM9424e;
        String str = zf0Var.f43269a;
        String string = null;
        if (str != null && str.length() == 11) {
            nq3 nq3Var = (nq3) this.f34726e.get();
            nq3Var.getClass();
            for (String str2 : nq3.f24223e) {
                String str3 = (String) nq3Var.f24224a.m6524b(new fv6(wv8.m11687f("|T|", nq3Var.f24225b, "|", str2)), null);
                if (str3 != null && !str3.isEmpty()) {
                    if (!str3.startsWith("{")) {
                        string = str3;
                        break;
                    }
                    try {
                        string = new JSONObject(str3).getString("token");
                        break;
                    } catch (JSONException unused) {
                        break;
                    }
                }
            }
        }
        iv2 iv2Var = this.f34722a;
        iv2Var.m5318a();
        String str4 = iv2Var.f15255c.f3330a;
        iv2Var.m5318a();
        String str5 = iv2Var.f15255c.f3337h;
        iv2Var.m5318a();
        String str6 = iv2Var.f15255c.f3331b;
        rv2 rv2Var = this.f34723b;
        wn7 wn7Var = rv2Var.f31187c;
        if (!wn7Var.m11592a()) {
            throw new vv2("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM9421a = rv2.m9421a("projects/" + str5 + "/installations");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new vv2("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM9429c = rv2Var.m9429c(urlM9421a, str4);
            try {
                try {
                    httpURLConnectionM9429c.setRequestMethod("POST");
                    httpURLConnectionM9429c.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionM9429c.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    rv2.m9426g(httpURLConnectionM9429c, str, str6);
                    int responseCode = httpURLConnectionM9429c.getResponseCode();
                    wn7Var.m11593b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        pf0VarM9424e = rv2.m9424e(httpURLConnectionM9429c);
                        httpURLConnectionM9429c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    rv2.m9422b(httpURLConnectionM9429c, str6, str4, str5);
                    if (responseCode == 429) {
                        throw new vv2("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        pf0 pf0Var = new pf0(null, null, null, null, 2);
                        httpURLConnectionM9429c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        pf0VarM9424e = pf0Var;
                        break;
                    }
                    httpURLConnectionM9429c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (IOException | AssertionError unused2) {
                }
            } catch (Throwable th) {
                httpURLConnectionM9429c.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        int iM8171B = ov6.m8171B(pf0VarM9424e.f27214e);
        if (iM8171B != 0) {
            if (iM8171B != 1) {
                throw new vv2("Firebase Installations Service is unavailable. Please try again later.");
            }
            yf0 yf0VarM12925a = zf0Var.m12925a();
            yf0VarM12925a.f41789g = "BAD CONFIG";
            yf0VarM12925a.f41784b = 5;
            return yf0VarM12925a.m12631a();
        }
        String str7 = pf0VarM9424e.f27211b;
        String str8 = pf0VarM9424e.f27212c;
        this.f34725d.f11127a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        eg0 eg0Var = pf0VarM9424e.f27213d;
        String str9 = eg0Var.f7632a;
        long j = eg0Var.f7633b;
        yf0 yf0VarM12925a2 = zf0Var.m12925a();
        yf0VarM12925a2.f41783a = str7;
        yf0VarM12925a2.f41784b = 4;
        yf0VarM12925a2.f41785c = str9;
        yf0VarM12925a2.f41786d = str8;
        yf0VarM12925a2.f41787e = j;
        byte b = (byte) (yf0VarM12925a2.f41790h | 1);
        yf0VarM12925a2.f41788f = jCurrentTimeMillis;
        yf0VarM12925a2.f41790h = (byte) (b | 2);
        return yf0VarM12925a2.m12631a();
    }

    /* JADX INFO: renamed from: h */
    public final void m10419h(Exception exc) {
        synchronized (this.f34727f) {
            Iterator it = this.f34732k.iterator();
            while (it.hasNext()) {
                if (((qg8) it.next()).mo209a(exc)) {
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m10420i(zf0 zf0Var) {
        synchronized (this.f34727f) {
            Iterator it = this.f34732k.iterator();
            while (it.hasNext()) {
                if (((qg8) it.next()).mo210b(zf0Var)) {
                    it.remove();
                }
            }
        }
    }
}
