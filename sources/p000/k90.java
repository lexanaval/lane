package p000;

import android.media.AudioAttributes;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k90 {

    /* JADX INFO: renamed from: i */
    public static final k90 f17433i = new k90(0, 0, 1, 1, 0, false, true);

    /* JADX INFO: renamed from: j */
    public static final String f17434j;

    /* JADX INFO: renamed from: k */
    public static final String f17435k;

    /* JADX INFO: renamed from: l */
    public static final String f17436l;

    /* JADX INFO: renamed from: m */
    public static final String f17437m;

    /* JADX INFO: renamed from: n */
    public static final String f17438n;

    /* JADX INFO: renamed from: o */
    public static final String f17439o;

    /* JADX INFO: renamed from: p */
    public static final String f17440p;

    /* JADX INFO: renamed from: a */
    public final int f17441a;

    /* JADX INFO: renamed from: b */
    public final int f17442b;

    /* JADX INFO: renamed from: c */
    public final int f17443c;

    /* JADX INFO: renamed from: d */
    public final int f17444d;

    /* JADX INFO: renamed from: e */
    public final int f17445e;

    /* JADX INFO: renamed from: f */
    public final boolean f17446f;

    /* JADX INFO: renamed from: g */
    public final boolean f17447g;

    /* JADX INFO: renamed from: h */
    public AudioAttributes f17448h;

    static {
        String str = fh9.f9454a;
        f17434j = "0";
        f17435k = "1";
        f17436l = "2";
        f17437m = "3";
        f17438n = "4";
        f17439o = "5";
        f17440p = "6";
    }

    public k90(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        this.f17441a = i;
        this.f17442b = i2;
        this.f17443c = i3;
        this.f17444d = i4;
        this.f17445e = i5;
        this.f17446f = z;
        this.f17447g = z2;
    }

    /* JADX INFO: renamed from: a */
    public static k90 m6032a(Bundle bundle) {
        String str = f17434j;
        int i = bundle.containsKey(str) ? bundle.getInt(str) : 0;
        String str2 = f17435k;
        int i2 = bundle.containsKey(str2) ? bundle.getInt(str2) : 0;
        String str3 = f17436l;
        int i3 = bundle.containsKey(str3) ? bundle.getInt(str3) : 1;
        String str4 = f17437m;
        int i4 = bundle.containsKey(str4) ? bundle.getInt(str4) : 1;
        String str5 = f17438n;
        int i5 = bundle.containsKey(str5) ? bundle.getInt(str5) : 0;
        String str6 = f17439o;
        boolean z = bundle.containsKey(str6) ? bundle.getBoolean(str6) : false;
        String str7 = f17440p;
        return new k90(i, i2, i3, i4, i5, z, bundle.containsKey(str7) ? bundle.getBoolean(str7) : true);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m6033b() {
        Bundle bundle = new Bundle();
        int i = this.f17441a;
        if (i != 0) {
            bundle.putInt(f17434j, i);
        }
        int i2 = this.f17442b;
        if (i2 != 0) {
            bundle.putInt(f17435k, i2);
        }
        int i3 = this.f17443c;
        if (i3 != 1) {
            bundle.putInt(f17436l, i3);
        }
        int i4 = this.f17444d;
        if (i4 != 1) {
            bundle.putInt(f17437m, i4);
        }
        int i5 = this.f17445e;
        if (i5 != 0) {
            bundle.putInt(f17438n, i5);
        }
        boolean z = this.f17446f;
        if (z) {
            bundle.putBoolean(f17439o, z);
        }
        boolean z2 = this.f17447g;
        if (!z2) {
            bundle.putBoolean(f17440p, z2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k90.class == obj.getClass()) {
            k90 k90Var = (k90) obj;
            if (this.f17441a == k90Var.f17441a && this.f17442b == k90Var.f17442b && this.f17443c == k90Var.f17443c && this.f17444d == k90Var.f17444d && this.f17445e == k90Var.f17445e && this.f17446f == k90Var.f17446f && this.f17447g == k90Var.f17447g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((527 + this.f17441a) * 31) + this.f17442b) * 31) + this.f17443c) * 31) + this.f17444d) * 31) + this.f17445e) * 31) + (this.f17446f ? 1 : 0)) * 31) + (this.f17447g ? 1 : 0);
    }
}
