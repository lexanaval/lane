package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y58 {

    /* JADX INFO: renamed from: d */
    public static final String f41374d;

    /* JADX INFO: renamed from: e */
    public static final String f41375e;

    /* JADX INFO: renamed from: f */
    public static final String f41376f;

    /* JADX INFO: renamed from: a */
    public final int f41377a;

    /* JADX INFO: renamed from: b */
    public final String f41378b;

    /* JADX INFO: renamed from: c */
    public final Bundle f41379c;

    static {
        String str = fh9.f9454a;
        f41374d = "0";
        f41375e = "1";
        f41376f = "2";
    }

    public y58(String str, int i, Bundle bundle) {
        boolean z = true;
        if (i >= 0 && i != 1) {
            z = false;
        }
        du4.m2555o(z);
        this.f41377a = i;
        this.f41378b = str;
        this.f41379c = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static y58 m12446a(Bundle bundle) {
        int i = bundle.getInt(f41374d, 1000);
        String string = bundle.getString(f41375e, "");
        Bundle bundleM3526a = fh9.m3526a(bundle.getBundle(f41376f));
        if (bundleM3526a == null) {
            bundleM3526a = Bundle.EMPTY;
        }
        return new y58(string, i, bundleM3526a);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m12447b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f41374d, this.f41377a);
        bundle.putString(f41375e, this.f41378b);
        Bundle bundle2 = this.f41379c;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f41376f, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y58)) {
            return false;
        }
        y58 y58Var = (y58) obj;
        return this.f41377a == y58Var.f41377a && Objects.equals(this.f41378b, y58Var.f41378b);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f41377a), this.f41378b);
    }

    public y58(int i) {
        this("no error message provided", i, Bundle.EMPTY);
    }
}
