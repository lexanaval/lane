package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: gn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0249gn {

    /* JADX INFO: renamed from: a */
    public final Context f11499a;

    public C0249gn(Context context) {
        this.f11499a = context;
    }

    /* JADX INFO: renamed from: b */
    public static String m4160b() {
        String str = Build.MODEL;
        String string = str != null ? nl8.m7639L0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = Build.MANUFACTURER;
        String string2 = str2 != null ? nl8.m7639L0(str2).toString() : null;
        String string3 = string2 != null ? string2 : "";
        if (nl8.m7654p0(string)) {
            string = nl8.m7654p0(string3) ? "Android" : string3;
        } else if (!nl8.m7654p0(string3) && !ul8.m10761Y(string, string3, true)) {
            if (string3.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(string3.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(string3.substring(1));
                string3 = sb.toString();
            }
            string = ml1.m7224l(string3, " ", string);
        }
        return nl8.m7637J0(128, string);
    }

    /* JADX INFO: renamed from: c */
    public static String m4161c() {
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            if (nl8.m7654p0(str)) {
                str = null;
            }
            if (str != null) {
                return nl8.m7637J0(64, str);
            }
        }
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: e */
    public static String m4162e() {
        String id = TimeZone.getDefault().getID();
        if (z14.m12812k(id, "Europe/Kiev")) {
            return "Europe/Kyiv";
        }
        id.getClass();
        return id;
    }

    /* JADX INFO: renamed from: a */
    public final String m4163a() {
        Context context = this.f11499a;
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str != null ? str : "1.0";
        } catch (PackageManager.NameNotFoundException unused) {
            return "1.0";
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m4164d() {
        return (this.f11499a.getResources().getConfiguration().uiMode & 48) == 32 ? "dark" : "light";
    }
}
