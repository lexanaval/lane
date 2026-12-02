package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ee7 {

    /* JADX INFO: renamed from: a */
    public static final String f7595a;

    static {
        String str = fh9.f9454a;
        f7595a = "0";
    }

    /* JADX INFO: renamed from: a */
    public static ee7 m2887a(Bundle bundle) {
        String str = f7595a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = mf3.f22146d;
            du4.m2555o(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(mf3.f22146d, false) ? new mf3(bundle.getBoolean(mf3.f22147e, false)) : new mf3();
        }
        if (i == 1) {
            String str3 = l16.f18933c;
            du4.m2555o(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(l16.f18933c, -1.0f);
            return f == -1.0f ? new l16() : new l16(f);
        }
        if (i == 2) {
            String str4 = ag8.f748d;
            du4.m2555o(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(ag8.f748d, 5);
            float f2 = bundle.getFloat(ag8.f749e, -1.0f);
            return f2 == -1.0f ? new ag8(i2) : new ag8(i2, f2);
        }
        if (i != 3) {
            fr2.m3618q(ov6.m8185m(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = ny8.f24574d;
        du4.m2555o(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(ny8.f24574d, false) ? new ny8(bundle.getBoolean(ny8.f24575e, false)) : new ny8();
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo295b();

    /* JADX INFO: renamed from: c */
    public abstract Bundle mo296c();
}
