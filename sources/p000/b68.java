package p000;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b68 {

    /* JADX INFO: renamed from: e */
    public static final String f2178e;

    /* JADX INFO: renamed from: f */
    public static final String f2179f;

    /* JADX INFO: renamed from: g */
    public static final String f2180g;

    /* JADX INFO: renamed from: h */
    public static final String f2181h;

    /* JADX INFO: renamed from: a */
    public final int f2182a;

    /* JADX INFO: renamed from: b */
    public final Bundle f2183b;

    /* JADX INFO: renamed from: c */
    public final long f2184c;

    /* JADX INFO: renamed from: d */
    public final y58 f2185d;

    static {
        String str = fh9.f9454a;
        f2178e = "0";
        f2179f = "1";
        f2180g = "2";
        f2181h = "3";
    }

    public b68(int i, Bundle bundle, long j, y58 y58Var) {
        boolean z = true;
        if (y58Var != null && i >= 0 && i != 1) {
            z = false;
        }
        du4.m2555o(z);
        this.f2182a = i;
        this.f2183b = new Bundle(bundle);
        this.f2184c = j;
        if (y58Var == null && i < 0) {
            y58Var = new y58(i);
        }
        this.f2185d = y58Var;
    }

    /* JADX INFO: renamed from: a */
    public static b68 m923a(Bundle bundle) {
        y58 y58Var;
        int i = bundle.getInt(f2178e, -1);
        Bundle bundleM3526a = fh9.m3526a(bundle.getBundle(f2179f));
        long j = bundle.getLong(f2180g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(f2181h);
        if (bundle2 != null) {
            y58Var = y58.m12446a(bundle2);
        } else {
            y58Var = i != 0 ? new y58(i) : null;
        }
        y58 y58Var2 = y58Var;
        if (bundleM3526a == null) {
            bundleM3526a = Bundle.EMPTY;
        }
        return new b68(i, bundleM3526a, j, y58Var2);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m924b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f2178e, this.f2182a);
        bundle.putBundle(f2179f, this.f2183b);
        bundle.putLong(f2180g, this.f2184c);
        y58 y58Var = this.f2185d;
        if (y58Var != null) {
            bundle.putBundle(f2181h, y58Var.m12447b());
        }
        return bundle;
    }

    public b68(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
