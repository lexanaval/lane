package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uf0 extends nt4 {

    /* JADX INFO: renamed from: a */
    public final long f35586a;

    /* JADX INFO: renamed from: b */
    public final long f35587b;

    /* JADX INFO: renamed from: c */
    public final ff0 f35588c;

    /* JADX INFO: renamed from: d */
    public final Integer f35589d;

    /* JADX INFO: renamed from: e */
    public final String f35590e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f35591f;

    public uf0(long j, long j2, ff0 ff0Var, Integer num, String str, ArrayList arrayList) {
        od7 od7Var = od7.f25240i;
        this.f35586a = j;
        this.f35587b = j2;
        this.f35588c = ff0Var;
        this.f35589d = num;
        this.f35590e = str;
        this.f35591f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nt4)) {
            return false;
        }
        uf0 uf0Var = (uf0) ((nt4) obj);
        if (this.f35586a != uf0Var.f35586a || this.f35587b != uf0Var.f35587b || !this.f35588c.equals(uf0Var.f35588c)) {
            return false;
        }
        Integer num = uf0Var.f35589d;
        Integer num2 = this.f35589d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = uf0Var.f35590e;
        String str2 = this.f35590e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f35591f.equals(uf0Var.f35591f)) {
            return false;
        }
        Object obj2 = od7.f25240i;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        long j = this.f35586a;
        long j2 = this.f35587b;
        int iHashCode = (((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f35588c.hashCode()) * 1000003;
        Integer num = this.f35589d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f35590e;
        return ((((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f35591f.hashCode()) * 1000003) ^ od7.f25240i.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f35586a + ", requestUptimeMs=" + this.f35587b + ", clientInfo=" + this.f35588c + ", logSource=" + this.f35589d + ", logSourceName=" + this.f35590e + ", logEvents=" + this.f35591f + ", qosTier=" + od7.f25240i + "}";
    }
}
