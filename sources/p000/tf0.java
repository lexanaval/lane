package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tf0 extends kt4 {

    /* JADX INFO: renamed from: a */
    public final long f33870a;

    /* JADX INFO: renamed from: b */
    public final Integer f33871b;

    /* JADX INFO: renamed from: c */
    public final gf0 f33872c;

    /* JADX INFO: renamed from: d */
    public final long f33873d;

    /* JADX INFO: renamed from: e */
    public final byte[] f33874e;

    /* JADX INFO: renamed from: f */
    public final String f33875f;

    /* JADX INFO: renamed from: g */
    public final long f33876g;

    /* JADX INFO: renamed from: h */
    public final wf0 f33877h;

    /* JADX INFO: renamed from: i */
    public final lf0 f33878i;

    public tf0(long j, Integer num, gf0 gf0Var, long j2, byte[] bArr, String str, long j3, wf0 wf0Var, lf0 lf0Var) {
        this.f33870a = j;
        this.f33871b = num;
        this.f33872c = gf0Var;
        this.f33873d = j2;
        this.f33874e = bArr;
        this.f33875f = str;
        this.f33876g = j3;
        this.f33877h = wf0Var;
        this.f33878i = lf0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kt4)) {
            return false;
        }
        kt4 kt4Var = (kt4) obj;
        tf0 tf0Var = (tf0) kt4Var;
        if (this.f33870a != tf0Var.f33870a) {
            return false;
        }
        Integer num = tf0Var.f33871b;
        Integer num2 = this.f33871b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        gf0 gf0Var = tf0Var.f33872c;
        gf0 gf0Var2 = this.f33872c;
        if (gf0Var2 == null) {
            if (gf0Var != null) {
                return false;
            }
        } else if (!gf0Var2.equals(gf0Var)) {
            return false;
        }
        if (this.f33873d != tf0Var.f33873d) {
            return false;
        }
        if (!Arrays.equals(this.f33874e, (kt4Var instanceof tf0 ? (tf0) kt4Var : tf0Var).f33874e)) {
            return false;
        }
        String str = tf0Var.f33875f;
        String str2 = this.f33875f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f33876g != tf0Var.f33876g) {
            return false;
        }
        wf0 wf0Var = tf0Var.f33877h;
        wf0 wf0Var2 = this.f33877h;
        if (wf0Var2 == null) {
            if (wf0Var != null) {
                return false;
            }
        } else if (!wf0Var2.equals(wf0Var)) {
            return false;
        }
        lf0 lf0Var = tf0Var.f33878i;
        lf0 lf0Var2 = this.f33878i;
        if (lf0Var2 == null) {
            return lf0Var == null;
        }
        return lf0Var2.equals(lf0Var);
    }

    public final int hashCode() {
        long j = this.f33870a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.f33871b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        gf0 gf0Var = this.f33872c;
        int iHashCode2 = (iHashCode ^ (gf0Var == null ? 0 : gf0Var.hashCode())) * 1000003;
        long j2 = this.f33873d;
        int iHashCode3 = (((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.f33874e)) * 1000003;
        String str = this.f33875f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f33876g;
        int i2 = (iHashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        wf0 wf0Var = this.f33877h;
        int iHashCode5 = (i2 ^ (wf0Var == null ? 0 : wf0Var.hashCode())) * 1000003;
        lf0 lf0Var = this.f33878i;
        return iHashCode5 ^ (lf0Var != null ? lf0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f33870a + ", eventCode=" + this.f33871b + ", complianceData=" + this.f33872c + ", eventUptimeMs=" + this.f33873d + ", sourceExtension=" + Arrays.toString(this.f33874e) + ", sourceExtensionJsonProto3=" + this.f33875f + ", timezoneOffsetSeconds=" + this.f33876g + ", networkConnectionInfo=" + this.f33877h + ", experimentIds=" + this.f33878i + "}";
    }
}
