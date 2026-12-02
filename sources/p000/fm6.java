package p000;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fm6 {

    /* JADX INFO: renamed from: p */
    public static final byte f9600p = jk4.f16349r;

    /* JADX INFO: renamed from: a */
    public final String f9601a;

    /* JADX INFO: renamed from: b */
    public final jk4 f9602b;

    /* JADX INFO: renamed from: c */
    public final String f9603c;

    /* JADX INFO: renamed from: d */
    public final List f9604d;

    /* JADX INFO: renamed from: e */
    public final boolean f9605e;

    /* JADX INFO: renamed from: f */
    public final boolean f9606f;

    /* JADX INFO: renamed from: g */
    public final Set f9607g;

    /* JADX INFO: renamed from: h */
    public final String f9608h;

    /* JADX INFO: renamed from: i */
    public final Map f9609i;

    /* JADX INFO: renamed from: j */
    public final boolean f9610j;

    /* JADX INFO: renamed from: k */
    public final boolean f9611k;

    /* JADX INFO: renamed from: l */
    public final List f9612l;

    /* JADX INFO: renamed from: m */
    public final Set f9613m;

    /* JADX INFO: renamed from: n */
    public final String f9614n;

    /* JADX INFO: renamed from: o */
    public final Map f9615o;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ fm6(int i, String str, String str2) {
        String str3 = (i & 1) != 0 ? "" : str;
        boolean z = (i & 16) != 0;
        String str4 = (i & 128) != 0 ? null : str2;
        boolean z2 = (i & 512) == 0;
        wn2 wn2Var = wn2.f38991i;
        co2 co2Var = co2.f4694i;
        xn2 xn2Var = xn2.f40641i;
        this(str3, null, null, wn2Var, z, false, co2Var, str4, xn2Var, z2, false, wn2Var, co2Var, null, xn2Var);
    }

    /* JADX INFO: renamed from: c */
    public static fm6 m3580c(fm6 fm6Var, jk4 jk4Var, String str, List list, boolean z, boolean z2, LinkedHashSet linkedHashSet, String str2, Map map, boolean z3, List list2, LinkedHashSet linkedHashSet2, String str3, Map map2, int i) {
        String str4 = fm6Var.f9601a;
        jk4 jk4Var2 = (i & 2) != 0 ? fm6Var.f9602b : jk4Var;
        String str5 = (i & 4) != 0 ? fm6Var.f9603c : str;
        List list3 = (i & 8) != 0 ? fm6Var.f9604d : list;
        boolean z4 = (i & 16) != 0 ? fm6Var.f9605e : z;
        boolean z5 = (i & 32) != 0 ? fm6Var.f9606f : z2;
        Set set = (i & 64) != 0 ? fm6Var.f9607g : linkedHashSet;
        String str6 = (i & 128) != 0 ? fm6Var.f9608h : str2;
        Map map3 = (i & 256) != 0 ? fm6Var.f9609i : map;
        boolean z6 = (i & 512) != 0 ? fm6Var.f9610j : false;
        boolean z7 = (i & 1024) != 0 ? fm6Var.f9611k : z3;
        List list4 = (i & 2048) != 0 ? fm6Var.f9612l : list2;
        Set set2 = (i & 4096) != 0 ? fm6Var.f9613m : linkedHashSet2;
        String str7 = (i & 8192) != 0 ? fm6Var.f9614n : str3;
        Map map4 = (i & 16384) != 0 ? fm6Var.f9615o : map2;
        fm6Var.getClass();
        str4.getClass();
        list3.getClass();
        set.getClass();
        map3.getClass();
        list4.getClass();
        set2.getClass();
        map4.getClass();
        return new fm6(str4, jk4Var2, str5, list3, z4, z5, set, str6, map3, z6, z7, list4, set2, str7, map4);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3581a(String str) {
        str.getClass();
        if (this.f9610j || this.f9605e || this.f9611k) {
            return false;
        }
        List<d16> list = this.f9612l;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (d16 d16Var : list) {
            if (z14.m12812k(d16Var.f5358a, str) && (m3586g() || z14.m12812k(d16Var.f5360c.f30389g, this.f9603c))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3582b(String str) {
        str.getClass();
        jk4 jk4Var = this.f9602b;
        if (str.equals(jk4Var != null ? jk4Var.f16357g : null)) {
            return false;
        }
        List list = this.f9604d;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (z14.m12812k(((re9) it.next()).f30389g, str)) {
                boolean z = this.f9605e;
                if (z || m3583d() == null) {
                    return !z && m3585f() && str.equals(this.f9603c);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Boolean m3583d() {
        jk4 jk4Var = this.f9602b;
        if (jk4Var != null) {
            if (this.f9610j || this.f9611k || !m3586g() || jk4Var.f16365o != lk4.f19989j || !jk4Var.f16366p.f11330h) {
                jk4Var = null;
            }
            if (jk4Var != null) {
                return Boolean.valueOf(jk4Var.f16367q);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3584e() {
        if (this.f9610j || this.f9611k) {
            return false;
        }
        jk4 jk4Var = this.f9602b;
        return (jk4Var != null ? jk4Var.f16365o : null) == lk4.f19989j && jk4Var.f16366p.f11331i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm6)) {
            return false;
        }
        fm6 fm6Var = (fm6) obj;
        return z14.m12812k(this.f9601a, fm6Var.f9601a) && z14.m12812k(this.f9602b, fm6Var.f9602b) && z14.m12812k(this.f9603c, fm6Var.f9603c) && z14.m12812k(this.f9604d, fm6Var.f9604d) && this.f9605e == fm6Var.f9605e && this.f9606f == fm6Var.f9606f && z14.m12812k(this.f9607g, fm6Var.f9607g) && z14.m12812k(this.f9608h, fm6Var.f9608h) && z14.m12812k(this.f9609i, fm6Var.f9609i) && this.f9610j == fm6Var.f9610j && this.f9611k == fm6Var.f9611k && z14.m12812k(this.f9612l, fm6Var.f9612l) && z14.m12812k(this.f9613m, fm6Var.f9613m) && z14.m12812k(this.f9614n, fm6Var.f9614n) && z14.m12812k(this.f9615o, fm6Var.f9615o);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3585f() {
        String str;
        if (this.f9610j || this.f9611k || m3586g()) {
            return false;
        }
        jk4 jk4Var = this.f9602b;
        if ((jk4Var != null ? jk4Var.f16365o : null) != lk4.f19989j || (str = this.f9603c) == null) {
            return false;
        }
        List list = this.f9604d;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (z14.m12812k(((re9) it.next()).f30389g, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3586g() {
        String str = this.f9603c;
        if (str == null || nl8.m7654p0(str)) {
            return false;
        }
        jk4 jk4Var = this.f9602b;
        return z14.m12812k(jk4Var != null ? jk4Var.f16357g : null, str);
    }

    public final int hashCode() {
        int iHashCode = this.f9601a.hashCode() * 31;
        jk4 jk4Var = this.f9602b;
        int iHashCode2 = (iHashCode + (jk4Var == null ? 0 : jk4Var.hashCode())) * 31;
        String str = this.f9603c;
        int iM8175c = ov6.m8175c(this.f9607g, wv8.m11683b(wv8.m11683b(wv8.m11682a((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f9604d), 31, this.f9605e), 31, this.f9606f), 31);
        String str2 = this.f9608h;
        int iM8175c2 = ov6.m8175c(this.f9613m, wv8.m11682a(wv8.m11683b(wv8.m11683b(tc5.m10162e(this.f9609i, (iM8175c + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f9610j), 31, this.f9611k), 31, this.f9612l), 31);
        String str3 = this.f9614n;
        return this.f9615o.hashCode() + ((iM8175c2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistParticipantsUiState(playlistId=");
        sb.append(this.f9601a);
        sb.append(", collection=");
        sb.append(this.f9602b);
        sb.append(", viewerId=");
        sb.append(this.f9603c);
        sb.append(", members=");
        sb.append(this.f9604d);
        sb.append(", isLoading=");
        tc5.m10157B(sb, this.f9605e, ", isSavingPolicy=", this.f9606f, ", removingIds=");
        sb.append(this.f9607g);
        sb.append(", errorMessage=");
        sb.append(this.f9608h);
        sb.append(", memberErrors=");
        sb.append(this.f9609i);
        sb.append(", accessRevoked=");
        sb.append(this.f9610j);
        sb.append(", hasLeft=");
        sb.append(this.f9611k);
        sb.append(", pendingInvitations=");
        sb.append(this.f9612l);
        sb.append(", cancellingInvitationIds=");
        sb.append(this.f9613m);
        sb.append(", pendingError=");
        sb.append(this.f9614n);
        sb.append(", cancellationErrors=");
        sb.append(this.f9615o);
        sb.append(")");
        return sb.toString();
    }

    public fm6(String str, jk4 jk4Var, String str2, List list, boolean z, boolean z2, Set set, String str3, Map map, boolean z3, boolean z4, List list2, Set set2, String str4, Map map2) {
        str.getClass();
        this.f9601a = str;
        this.f9602b = jk4Var;
        this.f9603c = str2;
        this.f9604d = list;
        this.f9605e = z;
        this.f9606f = z2;
        this.f9607g = set;
        this.f9608h = str3;
        this.f9609i = map;
        this.f9610j = z3;
        this.f9611k = z4;
        this.f9612l = list2;
        this.f9613m = set2;
        this.f9614n = str4;
        this.f9615o = map2;
    }
}
