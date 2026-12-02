package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ni7 {

    /* JADX INFO: renamed from: k */
    public static final byte f23884k;

    /* JADX INFO: renamed from: a */
    public final boolean f23885a;

    /* JADX INFO: renamed from: b */
    public final boolean f23886b;

    /* JADX INFO: renamed from: c */
    public final ai7 f23887c;

    /* JADX INFO: renamed from: d */
    public final ci7 f23888d;

    /* JADX INFO: renamed from: e */
    public final List f23889e;

    /* JADX INFO: renamed from: f */
    public final boolean f23890f;

    /* JADX INFO: renamed from: g */
    public final String f23891g;

    /* JADX INFO: renamed from: h */
    public final String f23892h;

    /* JADX INFO: renamed from: i */
    public final String f23893i;

    /* JADX INFO: renamed from: j */
    public final boolean f23894j;

    static {
        zh7 zh7Var = ai7.Companion;
        f23884k = (byte) 8;
    }

    public /* synthetic */ ni7(int i, String str) {
        this((i & 1) != 0, false, null, new ci7(true, co2.f4694i, "", "", xf7.f40251k), wn2.f38991i, (i & 32) == 0, null, (i & 128) != 0 ? null : str, null, false);
    }

    /* JADX INFO: renamed from: a */
    public static ni7 m7579a(ni7 ni7Var, boolean z, ai7 ai7Var, ci7 ci7Var, List list, boolean z2, String str, String str2, String str3, boolean z3, int i) {
        boolean z4 = (i & 1) != 0 ? ni7Var.f23885a : false;
        if ((i & 2) != 0) {
            z = ni7Var.f23886b;
        }
        if ((i & 4) != 0) {
            ai7Var = ni7Var.f23887c;
        }
        if ((i & 8) != 0) {
            ci7Var = ni7Var.f23888d;
        }
        if ((i & 16) != 0) {
            list = ni7Var.f23889e;
        }
        if ((i & 32) != 0) {
            z2 = ni7Var.f23890f;
        }
        if ((i & 64) != 0) {
            str = ni7Var.f23891g;
        }
        if ((i & 128) != 0) {
            str2 = ni7Var.f23892h;
        }
        if ((i & 256) != 0) {
            str3 = ni7Var.f23893i;
        }
        if ((i & 512) != 0) {
            z3 = ni7Var.f23894j;
        }
        boolean z5 = z3;
        ni7Var.getClass();
        ci7Var.getClass();
        list.getClass();
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        boolean z6 = z2;
        List list2 = list;
        ci7 ci7Var2 = ci7Var;
        return new ni7(z4, z, ai7Var, ci7Var2, list2, z6, str6, str5, str4, z5);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7580b() {
        ai7 ai7Var;
        return (this.f23885a || this.f23886b || m7582d() != null || (ai7Var = this.f23887c) == null || !(this.f23888d.m1747a(ai7Var).equals(new nd9(null, 31)) ^ true)) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m7581c() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f23889e) {
            if (hashSet.add(((ei7) obj).f7783a)) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            linkedHashSet.add(((ei7) obj2).f7783a);
        }
        ai7 ai7Var = this.f23887c;
        List list = ai7Var != null ? ai7Var.f866b : null;
        if (list == null) {
            list = wn2.f38991i;
        }
        List listM12040T0 = xb1.m12040T0(xb1.m12044X0(xb1.m12073x0(list, this.f23888d.f4369b)));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : listM12040T0) {
            if (!linkedHashSet.contains((String) obj3)) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj4 = arrayList2.get(i2);
            i2++;
            arrayList3.add(new ei7((String) obj4, jd4.m5641b(mc4.f21423O9, new Object[0])));
        }
        return xb1.m12073x0(arrayList, arrayList3);
    }

    /* JADX INFO: renamed from: d */
    public final String m7582d() {
        ci7 ci7Var = this.f23888d;
        String str = ci7Var.f4371d;
        String str2 = ci7Var.f4370c;
        Set set = ci7Var.f4369b;
        if (set.size() > 1000) {
            return jd4.m5641b(mc4.f21532Vd, new Object[0]);
        }
        Set set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (!di7.m2408b(512, (String) it.next())) {
                    return jd4.m5641b(mc4.f21685g2, new Object[0]);
                }
            }
        }
        if (di7.m2407a(str2).size() > 20) {
            return jd4.m5641b(mc4.f21459R0, new Object[0]);
        }
        List<String> listM2407a = di7.m2407a(str2);
        if (!listM2407a.isEmpty()) {
            for (String str3 : listM2407a) {
                if (str3.length() > 32 || !di7.f6222a.m12222d(str3)) {
                    return jd4.m5641b(mc4.f21643d5, new Object[0]);
                }
            }
        }
        if (di7.m2407a(str).size() > 50) {
            return jd4.m5641b(mc4.f21658e5, new Object[0]);
        }
        List listM2407a2 = di7.m2407a(str);
        if (listM2407a2.isEmpty()) {
            return null;
        }
        Iterator it2 = listM2407a2.iterator();
        while (it2.hasNext()) {
            if (!di7.m2408b(64, (String) it2.next())) {
                return jd4.m5641b(mc4.f21758l, new Object[0]);
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni7)) {
            return false;
        }
        ni7 ni7Var = (ni7) obj;
        return this.f23885a == ni7Var.f23885a && this.f23886b == ni7Var.f23886b && z14.m12812k(this.f23887c, ni7Var.f23887c) && z14.m12812k(this.f23888d, ni7Var.f23888d) && z14.m12812k(this.f23889e, ni7Var.f23889e) && this.f23890f == ni7Var.f23890f && z14.m12812k(this.f23891g, ni7Var.f23891g) && z14.m12812k(this.f23892h, ni7Var.f23892h) && z14.m12812k(this.f23893i, ni7Var.f23893i) && this.f23894j == ni7Var.f23894j;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(Boolean.hashCode(this.f23885a) * 31, 31, this.f23886b);
        ai7 ai7Var = this.f23887c;
        int iM11683b2 = wv8.m11683b(wv8.m11682a((this.f23888d.hashCode() + ((iM11683b + (ai7Var == null ? 0 : ai7Var.hashCode())) * 31)) * 31, 31, this.f23889e), 31, this.f23890f);
        String str = this.f23891g;
        int iHashCode = (iM11683b2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f23892h;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f23893i;
        return Boolean.hashCode(this.f23894j) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationSettingsUiState(isLoading=");
        sb.append(this.f23885a);
        sb.append(", isSaving=");
        sb.append(this.f23886b);
        sb.append(", savedSettings=");
        sb.append(this.f23887c);
        sb.append(", draft=");
        sb.append(this.f23888d);
        sb.append(", playlists=");
        sb.append(this.f23889e);
        sb.append(", playlistsLoading=");
        sb.append(this.f23890f);
        sb.append(", playlistsError=");
        ml1.m7235w(sb, this.f23891g, ", loadError=", this.f23892h, ", saveError=");
        sb.append(this.f23893i);
        sb.append(", savedSuccessfully=");
        sb.append(this.f23894j);
        sb.append(")");
        return sb.toString();
    }

    public ni7(boolean z, boolean z2, ai7 ai7Var, ci7 ci7Var, List list, boolean z3, String str, String str2, String str3, boolean z4) {
        this.f23885a = z;
        this.f23886b = z2;
        this.f23887c = ai7Var;
        this.f23888d = ci7Var;
        this.f23889e = list;
        this.f23890f = z3;
        this.f23891g = str;
        this.f23892h = str2;
        this.f23893i = str3;
        this.f23894j = z4;
    }
}
