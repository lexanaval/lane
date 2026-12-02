package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nk1 {

    /* JADX INFO: renamed from: g */
    public static final String f23969g;

    /* JADX INFO: renamed from: h */
    public static final String f23970h;

    /* JADX INFO: renamed from: i */
    public static final String f23971i;

    /* JADX INFO: renamed from: j */
    public static final String f23972j;

    /* JADX INFO: renamed from: k */
    public static final String f23973k;

    /* JADX INFO: renamed from: l */
    public static final String f23974l;

    /* JADX INFO: renamed from: a */
    public final int f23975a;

    /* JADX INFO: renamed from: b */
    public final int f23976b;

    /* JADX INFO: renamed from: c */
    public final String f23977c;

    /* JADX INFO: renamed from: d */
    public final int f23978d;

    /* JADX INFO: renamed from: e */
    public final Bundle f23979e;

    /* JADX INFO: renamed from: f */
    public final int f23980f;

    static {
        String str = fh9.f9454a;
        f23969g = "0";
        f23970h = "1";
        f23971i = "2";
        f23972j = "3";
        f23973k = "4";
        f23974l = "5";
    }

    public nk1(int i, int i2, String str, int i3, Bundle bundle, int i4) {
        this.f23975a = i;
        this.f23976b = i2;
        this.f23977c = str;
        this.f23978d = i3;
        this.f23979e = bundle;
        this.f23980f = i4;
    }

    /* JADX INFO: renamed from: a */
    public static nk1 m7594a(Bundle bundle) {
        int i = bundle.getInt(f23969g, 0);
        int i2 = bundle.getInt(f23973k, 0);
        String string = bundle.getString(f23970h);
        string.getClass();
        String str = f23971i;
        du4.m2555o(bundle.containsKey(str));
        int i3 = bundle.getInt(str);
        Bundle bundle2 = bundle.getBundle(f23972j);
        int i4 = bundle.getInt(f23974l, 0);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new nk1(i, i2, string, i3, bundle2, i4);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m7595b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f23969g, this.f23975a);
        bundle.putString(f23970h, this.f23977c);
        bundle.putInt(f23971i, this.f23978d);
        bundle.putBundle(f23972j, this.f23979e);
        bundle.putInt(f23973k, this.f23976b);
        bundle.putInt(f23974l, this.f23980f);
        return bundle;
    }
}
