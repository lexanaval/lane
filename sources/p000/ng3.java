package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ng3 {

    /* JADX INFO: renamed from: a */
    public final lg3 f23782a;

    /* JADX INFO: renamed from: b */
    public final List f23783b;

    /* JADX INFO: renamed from: c */
    public final vf7 f23784c;

    /* JADX INFO: renamed from: d */
    public final Long f23785d;

    /* JADX INFO: renamed from: e */
    public final gh3 f23786e;

    /* JADX INFO: renamed from: f */
    public final boolean f23787f;

    /* JADX INFO: renamed from: g */
    public final boolean f23788g;

    /* JADX INFO: renamed from: h */
    public final long f23789h;

    /* JADX INFO: renamed from: i */
    public final long f23790i;

    /* JADX INFO: renamed from: j */
    public final Long f23791j;

    /* JADX INFO: renamed from: k */
    public final String f23792k;

    static {
        uf7 uf7Var = vf7.Companion;
    }

    public ng3(lg3 lg3Var, List list, vf7 vf7Var, Long l, gh3 gh3Var, boolean z, boolean z2, long j, long j2, Long l2, String str) {
        this.f23782a = lg3Var;
        this.f23783b = list;
        this.f23784c = vf7Var;
        this.f23785d = l;
        this.f23786e = gh3Var;
        this.f23787f = z;
        this.f23788g = z2;
        this.f23789h = j;
        this.f23790i = j2;
        this.f23791j = l2;
        this.f23792k = str;
    }

    /* JADX INFO: renamed from: a */
    public static ng3 m7495a(ng3 ng3Var, ArrayList arrayList, vf7 vf7Var, Long l, gh3 gh3Var, boolean z, boolean z2, long j, long j2, Long l2, String str, int i) {
        List list = arrayList;
        lg3 lg3Var = ng3Var.f23782a;
        if ((i & 2) != 0) {
            list = ng3Var.f23783b;
        }
        if ((i & 4) != 0) {
            vf7Var = ng3Var.f23784c;
        }
        if ((i & 8) != 0) {
            l = ng3Var.f23785d;
        }
        if ((i & 16) != 0) {
            gh3Var = ng3Var.f23786e;
        }
        if ((i & 32) != 0) {
            z = ng3Var.f23787f;
        }
        if ((i & 64) != 0) {
            z2 = ng3Var.f23788g;
        }
        if ((i & 128) != 0) {
            j = ng3Var.f23789h;
        }
        if ((i & 256) != 0) {
            j2 = ng3Var.f23790i;
        }
        if ((i & 512) != 0) {
            l2 = ng3Var.f23791j;
        }
        if ((i & 1024) != 0) {
            str = ng3Var.f23792k;
        }
        String str2 = str;
        lg3Var.getClass();
        list.getClass();
        gh3Var.getClass();
        long j3 = j;
        boolean z3 = z2;
        boolean z4 = z;
        gh3 gh3Var2 = gh3Var;
        Long l3 = l;
        vf7 vf7Var2 = vf7Var;
        return new ng3(lg3Var, list, vf7Var2, l3, gh3Var2, z4, z3, j3, j2, l2, str2);
    }

    /* JADX INFO: renamed from: b */
    public final og3 m7496b() {
        return (og3) xb1.m12060k0(this.f23783b);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7497c(long j) {
        og3 og3VarM7496b;
        if (this.f23787f || (og3VarM7496b = m7496b()) == null || !z14.m12812k(og3VarM7496b.f25343a.f25267f, "ready")) {
            return false;
        }
        Long l = this.f23791j;
        long jLongValue = l != null ? l.longValue() : og3VarM7496b.f25345c;
        return j >= jLongValue && j - jLongValue < 900000;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX INFO: renamed from: d */
    public final boolean m7498d(long j, String str) {
        qh3 qh3Var;
        List list;
        Object next;
        str.getClass();
        og3 og3VarM7496b = m7496b();
        String str2 = null;
        if (og3VarM7496b == null || (list = og3VarM7496b.f25343a.f25270i) == null) {
            qh3Var = null;
        } else {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!z14.m12812k(((jh3) next).f16241f, "wave_hero"));
            jh3 jh3Var = (jh3) next;
            if (jh3Var != null) {
                qh3Var = jh3Var.f16242g;
            } else {
                qh3Var = null;
            }
        }
        String str3 = this.f23792k;
        if (str3 != null) {
            str2 = str3;
        } else if (qh3Var != null) {
            str2 = qh3Var.f28810c;
        }
        if (str2 == null || str2.equals(str)) {
            return qh3Var == null || j < qh3Var.f28813f;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng3)) {
            return false;
        }
        ng3 ng3Var = (ng3) obj;
        return z14.m12812k(this.f23782a, ng3Var.f23782a) && z14.m12812k(this.f23783b, ng3Var.f23783b) && z14.m12812k(this.f23784c, ng3Var.f23784c) && z14.m12812k(this.f23785d, ng3Var.f23785d) && z14.m12812k(this.f23786e, ng3Var.f23786e) && this.f23787f == ng3Var.f23787f && this.f23788g == ng3Var.f23788g && this.f23789h == ng3Var.f23789h && this.f23790i == ng3Var.f23790i && z14.m12812k(this.f23791j, ng3Var.f23791j) && z14.m12812k(this.f23792k, ng3Var.f23792k);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(this.f23782a.hashCode() * 31, 31, this.f23783b);
        vf7 vf7Var = this.f23784c;
        int iHashCode = (iM11682a + (vf7Var == null ? 0 : vf7Var.f37008a.hashCode())) * 31;
        Long l = this.f23785d;
        int iM10161d = tc5.m10161d(tc5.m10161d(wv8.m11683b(wv8.m11683b((this.f23786e.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31, 31, this.f23787f), 31, this.f23788g), 31, this.f23789h), 31, this.f23790i);
        Long l2 = this.f23791j;
        int iHashCode2 = (iM10161d + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f23792k;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeFeedCacheSnapshot(key=");
        sb.append(this.f23782a);
        sb.append(", pages=");
        sb.append(this.f23783b);
        sb.append(", recent=");
        sb.append(this.f23784c);
        sb.append(", recentReceivedAtMs=");
        sb.append(this.f23785d);
        sb.append(", scrollPosition=");
        sb.append(this.f23786e);
        sb.append(", homeInvalidated=");
        sb.append(this.f23787f);
        sb.append(", recentInvalidated=");
        sb.append(this.f23788g);
        sb.append(", homeInvalidationId=");
        sb.append(this.f23789h);
        tc5.m10182y(sb, ", recentInvalidationId=", this.f23790i, ", catalogReceivedAtMs=");
        sb.append(this.f23791j);
        sb.append(", personalWaveTimezone=");
        sb.append(this.f23792k);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ng3(lg3 lg3Var) {
        this(lg3Var, wn2.f38991i, null, null, new gh3(0, 0), false, false, 0L, 0L, null, null);
    }
}
