package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a68 {

    /* JADX INFO: renamed from: k */
    public static final ac6 f263k;

    /* JADX INFO: renamed from: l */
    public static final a68 f264l;

    /* JADX INFO: renamed from: m */
    public static final String f265m;

    /* JADX INFO: renamed from: n */
    public static final String f266n;

    /* JADX INFO: renamed from: o */
    public static final String f267o;

    /* JADX INFO: renamed from: p */
    public static final String f268p;

    /* JADX INFO: renamed from: q */
    public static final String f269q;

    /* JADX INFO: renamed from: r */
    public static final String f270r;

    /* JADX INFO: renamed from: s */
    public static final String f271s;

    /* JADX INFO: renamed from: t */
    public static final String f272t;

    /* JADX INFO: renamed from: u */
    public static final String f273u;

    /* JADX INFO: renamed from: v */
    public static final String f274v;

    /* JADX INFO: renamed from: a */
    public final ac6 f275a;

    /* JADX INFO: renamed from: b */
    public final boolean f276b;

    /* JADX INFO: renamed from: c */
    public final long f277c;

    /* JADX INFO: renamed from: d */
    public final long f278d;

    /* JADX INFO: renamed from: e */
    public final long f279e;

    /* JADX INFO: renamed from: f */
    public final int f280f;

    /* JADX INFO: renamed from: g */
    public final long f281g;

    /* JADX INFO: renamed from: h */
    public final long f282h;

    /* JADX INFO: renamed from: i */
    public final long f283i;

    /* JADX INFO: renamed from: j */
    public final long f284j;

    static {
        ac6 ac6Var = new ac6(null, 0, null, null, 0, 0L, 0L, -1, -1);
        f263k = ac6Var;
        f264l = new a68(ac6Var, false, -9223372036854775807L, -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
        String str = fh9.f9454a;
        f265m = "0";
        f266n = "1";
        f267o = "2";
        f268p = "3";
        f269q = "4";
        f270r = "5";
        f271s = "6";
        f272t = "7";
        f273u = "8";
        f274v = "9";
    }

    public a68(ac6 ac6Var, boolean z, long j, long j2, long j3, int i, long j4, long j5, long j6, long j7) {
        du4.m2555o(z == (ac6Var.f525h != -1));
        this.f275a = ac6Var;
        this.f276b = z;
        this.f277c = j;
        this.f278d = j2;
        this.f279e = j3;
        this.f280f = i;
        this.f281g = j4;
        this.f282h = j5;
        this.f283i = j6;
        this.f284j = j7;
    }

    /* JADX INFO: renamed from: b */
    public static a68 m172b(int i, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f265m);
        return new a68(bundle2 == null ? f263k : ac6.m228c(i, bundle2), bundle.getBoolean(f266n, false), bundle.getLong(f267o, -9223372036854775807L), bundle.getLong(f268p, -9223372036854775807L), bundle.getLong(f269q, 0L), bundle.getInt(f270r, 0), bundle.getLong(f271s, 0L), bundle.getLong(f272t, -9223372036854775807L), bundle.getLong(f273u, -9223372036854775807L), bundle.getLong(f274v, 0L));
    }

    /* JADX INFO: renamed from: a */
    public final a68 m173a(boolean z, boolean z2) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        if (z && z2) {
            return this;
        }
        ac6 ac6VarM230b = this.f275a.m230b(z, z2);
        int i = 0;
        boolean z3 = z && this.f276b;
        if (z) {
            j = this.f278d;
            long j7 = this.f279e;
            i = this.f280f;
            j4 = this.f281g;
            j2 = this.f282h;
            j3 = this.f283i;
            j5 = this.f284j;
            j6 = j7;
        } else {
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
            j3 = -9223372036854775807L;
            j4 = 0;
            j5 = 0;
            j6 = 0;
        }
        return new a68(ac6VarM230b, z3, this.f277c, j, j6, i, j4, j2, j3, j5);
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m174c(int i) {
        Bundle bundle = new Bundle();
        ac6 ac6Var = this.f275a;
        if (i < 3 || !f263k.m229a(ac6Var)) {
            bundle.putBundle(f265m, ac6Var.m231d(i));
        }
        boolean z = this.f276b;
        if (z) {
            bundle.putBoolean(f266n, z);
        }
        long j = this.f277c;
        if (j != -9223372036854775807L) {
            bundle.putLong(f267o, j);
        }
        long j2 = this.f278d;
        if (j2 != -9223372036854775807L) {
            bundle.putLong(f268p, j2);
        }
        long j3 = this.f279e;
        if (i < 3 || j3 != 0) {
            bundle.putLong(f269q, j3);
        }
        int i2 = this.f280f;
        if (i2 != 0) {
            bundle.putInt(f270r, i2);
        }
        long j4 = this.f281g;
        if (j4 != 0) {
            bundle.putLong(f271s, j4);
        }
        long j5 = this.f282h;
        if (j5 != -9223372036854775807L) {
            bundle.putLong(f272t, j5);
        }
        long j6 = this.f283i;
        if (j6 != -9223372036854775807L) {
            bundle.putLong(f273u, j6);
        }
        long j7 = this.f284j;
        if (i >= 3 && j7 == 0) {
            return bundle;
        }
        bundle.putLong(f274v, j7);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a68.class == obj.getClass()) {
            a68 a68Var = (a68) obj;
            if (this.f277c == a68Var.f277c && this.f275a.equals(a68Var.f275a) && this.f276b == a68Var.f276b && this.f278d == a68Var.f278d && this.f279e == a68Var.f279e && this.f280f == a68Var.f280f && this.f281g == a68Var.f281g && this.f282h == a68Var.f282h && this.f283i == a68Var.f283i && this.f284j == a68Var.f284j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f275a, Boolean.valueOf(this.f276b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        ac6 ac6Var = this.f275a;
        sb.append(ac6Var.f519b);
        sb.append(", periodIndex=");
        sb.append(ac6Var.f522e);
        sb.append(", positionMs=");
        sb.append(ac6Var.f523f);
        sb.append(", contentPositionMs=");
        sb.append(ac6Var.f524g);
        sb.append(", adGroupIndex=");
        sb.append(ac6Var.f525h);
        sb.append(", adIndexInAdGroup=");
        sb.append(ac6Var.f526i);
        sb.append("}, isPlayingAd=");
        sb.append(this.f276b);
        sb.append(", eventTimeMs=");
        sb.append(this.f277c);
        sb.append(", durationMs=");
        sb.append(this.f278d);
        sb.append(", bufferedPositionMs=");
        sb.append(this.f279e);
        sb.append(", bufferedPercentage=");
        sb.append(this.f280f);
        sb.append(", totalBufferedDurationMs=");
        sb.append(this.f281g);
        sb.append(", currentLiveOffsetMs=");
        sb.append(this.f282h);
        sb.append(", contentDurationMs=");
        sb.append(this.f283i);
        sb.append(", contentBufferedPositionMs=");
        return ml1.m7223k(this.f284j, "}", sb);
    }
}
