package p000;

import java.util.Objects;

/* JADX INFO: renamed from: n9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0493n9 {

    /* JADX INFO: renamed from: d */
    public static final String f23437d;

    /* JADX INFO: renamed from: e */
    public static final String f23438e;

    /* JADX INFO: renamed from: f */
    public static final String f23439f;

    /* JADX INFO: renamed from: a */
    public final long f23440a;

    /* JADX INFO: renamed from: b */
    public final long f23441b;

    /* JADX INFO: renamed from: c */
    public final String f23442c;

    static {
        String str = fh9.f9454a;
        f23437d = "0";
        f23438e = "1";
        f23439f = "2";
    }

    public C0493n9(long j, String str, long j2) {
        du4.m2555o((j == -9223372036854775807L && j2 == -9223372036854775807L && str == null) ? false : true);
        this.f23440a = j == -9223372036854775807L ? 0L : j;
        this.f23441b = j2;
        this.f23442c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0493n9.class == obj.getClass()) {
            C0493n9 c0493n9 = (C0493n9) obj;
            if (this.f23440a == c0493n9.f23440a && this.f23441b == c0493n9.f23441b && Objects.equals(this.f23442c, c0493n9.f23442c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f23440a), Long.valueOf(this.f23441b), this.f23442c);
    }
}
