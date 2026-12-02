package p000;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w58 {

    /* JADX INFO: renamed from: d */
    public static final fl7 f38254d;

    /* JADX INFO: renamed from: e */
    public static final fl7 f38255e;

    /* JADX INFO: renamed from: f */
    public static final fl7 f38256f;

    /* JADX INFO: renamed from: g */
    public static final fl7 f38257g;

    /* JADX INFO: renamed from: h */
    public static final String f38258h;

    /* JADX INFO: renamed from: i */
    public static final String f38259i;

    /* JADX INFO: renamed from: j */
    public static final String f38260j;

    /* JADX INFO: renamed from: a */
    public final int f38261a;

    /* JADX INFO: renamed from: b */
    public final String f38262b;

    /* JADX INFO: renamed from: c */
    public final Bundle f38263c;

    static {
        js3 js3Var = ms3.f22705j;
        fl7 fl7Var = fl7.f9570m;
        f38254d = fl7Var;
        f38255e = ms3.m7323n(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        fy4.m3731Q(objArr);
        f38256f = ms3.m7320j(7, objArr);
        f38257g = fl7Var;
        String str = fh9.f9454a;
        f38258h = "0";
        f38259i = "1";
        f38260j = "2";
    }

    public w58(int i) {
        du4.m2554n("commandCode shouldn't be COMMAND_CODE_CUSTOM", i != 0);
        this.f38261a = i;
        this.f38262b = "";
        this.f38263c = Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: a */
    public static w58 m11395a(Bundle bundle) {
        int i = bundle.getInt(f38258h, 0);
        if (i != 0) {
            return new w58(i);
        }
        String string = bundle.getString(f38259i);
        string.getClass();
        Bundle bundleM3526a = fh9.m3526a(bundle.getBundle(f38260j));
        if (bundleM3526a == null) {
            bundleM3526a = Bundle.EMPTY;
        }
        return new w58(string, bundleM3526a);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m11396b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f38258h, this.f38261a);
        bundle.putString(f38259i, this.f38262b);
        bundle.putBundle(f38260j, this.f38263c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w58)) {
            return false;
        }
        w58 w58Var = (w58) obj;
        return this.f38261a == w58Var.f38261a && TextUtils.equals(this.f38262b, w58Var.f38262b);
    }

    public final int hashCode() {
        return Objects.hash(this.f38262b, Integer.valueOf(this.f38261a));
    }

    public w58(String str, Bundle bundle) {
        this.f38261a = 0;
        str.getClass();
        this.f38262b = str;
        bundle.getClass();
        this.f38263c = new Bundle(bundle);
    }
}
