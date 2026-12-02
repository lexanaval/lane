package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u45 {

    /* JADX INFO: renamed from: e */
    public static final String f35084e;

    /* JADX INFO: renamed from: f */
    public static final String f35085f;

    /* JADX INFO: renamed from: g */
    public static final String f35086g;

    /* JADX INFO: renamed from: h */
    public static final String f35087h;

    /* JADX INFO: renamed from: a */
    public final Bundle f35088a;

    /* JADX INFO: renamed from: b */
    public final boolean f35089b;

    /* JADX INFO: renamed from: c */
    public final boolean f35090c;

    /* JADX INFO: renamed from: d */
    public final boolean f35091d;

    static {
        String str = fh9.f9454a;
        f35084e = "0";
        f35085f = "1";
        f35086g = "2";
        f35087h = "3";
    }

    public u45(Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.f35088a = new Bundle(bundle);
        this.f35089b = z;
        this.f35090c = z2;
        this.f35091d = z3;
    }

    /* JADX INFO: renamed from: a */
    public static u45 m10606a(Bundle bundle) {
        Bundle bundleM3526a = fh9.m3526a(bundle.getBundle(f35084e));
        boolean z = bundle.getBoolean(f35085f, false);
        boolean z2 = bundle.getBoolean(f35086g, false);
        boolean z3 = bundle.getBoolean(f35087h, false);
        if (bundleM3526a == null) {
            bundleM3526a = Bundle.EMPTY;
        }
        return new u45(bundleM3526a, z, z2, z3);
    }
}
