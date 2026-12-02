package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o71 implements h89 {

    /* JADX INFO: renamed from: a */
    public final jl9 f24897a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f24898b;

    /* JADX INFO: renamed from: c */
    public final Context f24899c;

    /* JADX INFO: renamed from: d */
    public final URL f24900d;

    /* JADX INFO: renamed from: e */
    public final ab1 f24901e;

    /* JADX INFO: renamed from: f */
    public final ab1 f24902f;

    public o71(Context context, ab1 ab1Var, ab1 ab1Var2) {
        r44 r44Var = new r44();
        fe0 fe0Var = fe0.f9260a;
        r44Var.m9201a(zw0.class, fe0Var);
        r44Var.m9201a(ef0.class, fe0Var);
        me0 me0Var = me0.f22096a;
        r44Var.m9201a(nt4.class, me0Var);
        r44Var.m9201a(uf0.class, me0Var);
        ge0 ge0Var = ge0.f10958a;
        r44Var.m9201a(la1.class, ge0Var);
        r44Var.m9201a(ff0.class, ge0Var);
        ee0 ee0Var = ee0.f7568a;
        r44Var.m9201a(AbstractC0836wi.class, ee0Var);
        r44Var.m9201a(cf0.class, ee0Var);
        le0 le0Var = le0.f19623a;
        r44Var.m9201a(kt4.class, le0Var);
        r44Var.m9201a(tf0.class, le0Var);
        he0 he0Var = he0.f12600a;
        r44Var.m9201a(vf1.class, he0Var);
        r44Var.m9201a(gf0.class, he0Var);
        ke0 ke0Var = ke0.f17712a;
        r44Var.m9201a(us2.class, ke0Var);
        r44Var.m9201a(nf0.class, ke0Var);
        je0 je0Var = je0.f16092a;
        r44Var.m9201a(ts2.class, je0Var);
        r44Var.m9201a(mf0.class, je0Var);
        ne0 ne0Var = ne0.f23710a;
        r44Var.m9201a(ok5.class, ne0Var);
        r44Var.m9201a(wf0.class, ne0Var);
        ie0 ie0Var = ie0.f14416a;
        r44Var.m9201a(ls2.class, ie0Var);
        r44Var.m9201a(lf0.class, ie0Var);
        r44Var.f29977d = true;
        this.f24897a = new jl9((Object) r44Var, (byte) 13);
        this.f24899c = context;
        this.f24898b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f24900d = m7812b(p41.f26790c);
        this.f24901e = ab1Var2;
        this.f24902f = ab1Var;
    }

    /* JADX INFO: renamed from: b */
    public static URL m7812b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(wv8.m11686e("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:33:0x010c  */
    /* JADX INFO: renamed from: a */
    public final jf0 m7813a(jf0 jf0Var) {
        int type;
        int subtype;
        HashMap map;
        String simOperator;
        NetworkInfo activeNetworkInfo = this.f24898b.getActiveNetworkInfo();
        C0194f5 c0194f5M5685c = jf0Var.m5685c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) c0194f5M5685c.f8823f;
        if (map2 == null) {
            fr2.m3619r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("sdk-version", String.valueOf(i));
        c0194f5M5685c.m3303a("model", Build.MODEL);
        c0194f5M5685c.m3303a("hardware", Build.HARDWARE);
        c0194f5M5685c.m3303a("device", Build.DEVICE);
        c0194f5M5685c.m3303a("product", Build.PRODUCT);
        c0194f5M5685c.m3303a("os-uild", Build.ID);
        c0194f5M5685c.m3303a("manufacturer", Build.MANUFACTURER);
        c0194f5M5685c.m3303a("fingerprint", Build.FINGERPRINT);
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) c0194f5M5685c.f8823f;
        if (map3 == null) {
            fr2.m3619r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = nk5.f23995i;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) c0194f5M5685c.f8823f;
        if (map4 == null) {
            fr2.m3619r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = mk5.f22377i;
                subtype = 100;
            } else if (((mk5) mk5.f22377i.get(subtype)) == null) {
            }
            map = (HashMap) c0194f5M5685c.f8823f;
            if (map != null) {
                fr2.m3619r("Property \"autoMetadata\" has not been set");
                return null;
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            c0194f5M5685c.m3303a("country", Locale.getDefault().getCountry());
            c0194f5M5685c.m3303a("locale", Locale.getDefault().getLanguage());
            Context context = this.f24899c;
            simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            c0194f5M5685c.m3303a("mcc_mnc", simOperator);
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                tt4.m10393s("CctTransportBackend", "Unable to find version code for package", e);
            }
            c0194f5M5685c.m3303a("application_build", Integer.toString(i2));
            return c0194f5M5685c.m3304b();
        }
        SparseArray sparseArray3 = mk5.f22377i;
        subtype = 0;
        map = (HashMap) c0194f5M5685c.f8823f;
        if (map != null) {
            fr2.m3619r("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        c0194f5M5685c.m3303a("country", Locale.getDefault().getCountry());
        c0194f5M5685c.m3303a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.f24899c;
        simOperator = ((TelephonyManager) context2.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        c0194f5M5685c.m3303a("mcc_mnc", simOperator);
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        c0194f5M5685c.m3303a("application_build", Integer.toString(i2));
        return c0194f5M5685c.m3304b();
    }
}
