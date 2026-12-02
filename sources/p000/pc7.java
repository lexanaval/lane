package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pc7 {

    /* JADX INFO: renamed from: a */
    public final long f27118a;

    /* JADX INFO: renamed from: b */
    public final Map f27119b;

    /* JADX INFO: renamed from: c */
    public final oc7 f27120c;

    /* JADX INFO: renamed from: d */
    public final String f27121d;

    /* JADX INFO: renamed from: e */
    public final String f27122e;

    /* JADX INFO: renamed from: f */
    public final Long f27123f;

    public pc7(long j, Map map, oc7 oc7Var, String str, String str2, Long l) {
        this.f27118a = j;
        this.f27119b = map;
        this.f27120c = oc7Var;
        this.f27121d = str;
        this.f27122e = str2;
        this.f27123f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc7)) {
            return false;
        }
        pc7 pc7Var = (pc7) obj;
        return this.f27118a == pc7Var.f27118a && this.f27119b.equals(pc7Var.f27119b) && this.f27120c.equals(pc7Var.f27120c) && z14.m12812k(this.f27121d, pc7Var.f27121d) && z14.m12812k(this.f27122e, pc7Var.f27122e) && z14.m12812k(this.f27123f, pc7Var.f27123f);
    }

    public final int hashCode() {
        int iHashCode = (this.f27120c.hashCode() + tc5.m10162e(this.f27119b, Long.hashCode(this.f27118a) * 31, 31)) * 31;
        String str = this.f27121d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27122e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f27123f;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "PushNotificationEvent(sequence=" + this.f27118a + ", data=" + this.f27119b + ", envelope=" + this.f27120c + ", ownerKey=" + this.f27121d + ", sessionKey=" + this.f27122e + ", sessionRevision=" + this.f27123f + ")";
    }
}
