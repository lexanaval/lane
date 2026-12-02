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
public final class ch5 {

    /* JADX INFO: renamed from: a */
    public long f4310a;

    /* JADX INFO: renamed from: b */
    public Object f4311b;

    /* JADX INFO: renamed from: c */
    public Object f4312c;

    /* JADX INFO: renamed from: d */
    public Object f4313d;

    /* JADX INFO: renamed from: e */
    public Object f4314e;

    /* JADX INFO: renamed from: f */
    public Object f4315f;

    /* JADX INFO: renamed from: g */
    public Object f4316g;

    /* JADX INFO: renamed from: e */
    public static bh5 m1735e(v86 v86Var) {
        ox5 ox5Var;
        String str = v86Var.f36765n;
        u86 u86Var = v86Var.f36768q;
        String str2 = str == null ? "" : str;
        if (v86Var.f36766o) {
            String str3 = v86Var.f36753b;
            String str4 = v86Var.f36761j;
            ox5Var = new ox5(str3, str4 != null ? str4 : "");
        } else {
            ox5Var = null;
        }
        q90 q90Var = ul8.m10761Y(v86Var.f36752a, "lane-echo-cache:", false) ? null : v86Var.f36762k;
        if (q90Var == null) {
            return new bh5(v86Var.f36752a, 0, "", str2, ox5Var, v86Var.m10977b(), u86Var != null ? u86Var.f35280b : 0L);
        }
        q90 q90Var2 = q90Var;
        return new bh5("", q90Var2.f28529a, nl8.m7637J0(172, q90Var2.f28530b), str2, ox5Var, v86Var.m10977b(), u86Var != null ? u86Var.f35280b : 0L);
    }

    /* JADX INFO: renamed from: g */
    public static void m1736g(ch5 ch5Var, ce4 ce4Var, e42 e42Var, lx8 lx8Var, int i) {
        if ((i & 1) != 0) {
            ce4Var = (ce4) ch5Var.f4311b;
        }
        if ((i & 2) != 0) {
            e42Var = (e42) ch5Var.f4312c;
        }
        j03 j03Var = (j03) ch5Var.f4313d;
        if ((i & 8) != 0) {
            lx8Var = (lx8) ch5Var.f4314e;
        }
        Object obj = ch5Var.f4315f;
        ce4 ce4Var2 = (ce4) ch5Var.f4311b;
        ky5 ky5Var = (ky5) ch5Var.f4316g;
        if (ce4Var == ce4Var2 && z14.m12812k(e42Var, (e42) ch5Var.f4312c) && z14.m12812k(j03Var, (j03) ch5Var.f4313d) && lx8Var.equals((lx8) ch5Var.f4314e)) {
            if (z14.m12812k(obj, ch5Var.f4315f)) {
                return;
            }
            ch5Var.f4315f = obj;
            ky5Var.setValue(Boolean.TRUE);
            return;
        }
        ch5Var.f4311b = ce4Var;
        ch5Var.f4312c = e42Var;
        ch5Var.f4313d = j03Var;
        ch5Var.f4314e = lx8Var;
        ky5Var.setValue(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1737a(v86 v86Var) {
        v86Var.getClass();
        t07 t07Var = v86Var.f36767p;
        if (t07Var == null) {
            return true;
        }
        ah5 ah5Var = (ah5) this.f4314e;
        return ah5Var != null && z14.m12812k(ah5Var.f784c, t07Var.f33184a) && ah5Var.f785d == t07Var.f33185b;
    }

    /* JADX INFO: renamed from: b */
    public final void m1738b(v86 v86Var) {
        bh5 bh5VarM1735e = m1735e(v86Var);
        this.f4313d = i15.m4845o((Set) this.f4313d, bh5VarM1735e);
        List list = (List) this.f4315f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!m1735e((v86) obj).equals(bh5VarM1735e)) {
                arrayList.add(obj);
            }
        }
        this.f4315f = arrayList;
        List list2 = (List) this.f4316g;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!m1735e((v86) obj2).equals(bh5VarM1735e)) {
                arrayList2.add(obj2);
            }
        }
        this.f4316g = arrayList2;
    }

    /* JADX INFO: renamed from: c */
    public final void m1739c() {
        ArrayList arrayListM12073x0 = xb1.m12073x0((List) this.f4316g, (List) this.f4315f);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size = arrayListM12073x0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM12073x0.get(i);
            i++;
            if (hashSet.add(m1735e((v86) obj))) {
                arrayList.add(obj);
            }
        }
        List<v86> listM12033M0 = xb1.m12033M0(arrayList, 3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM12033M0.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(m1735e((v86) it.next()));
        }
        Set set = (Set) this.f4313d;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (!linkedHashSet.contains((bh5) it2.next())) {
                    ((C0083c6) this.f4311b).mo240b();
                    this.f4313d = co2.f4694i;
                    break;
                }
            }
        }
        for (v86 v86Var : listM12033M0) {
            bh5 bh5VarM1735e = m1735e(v86Var);
            if (!((Set) this.f4313d).contains(bh5VarM1735e) && ((Boolean) ((m41) this.f4312c).mo37c(v86Var)).booleanValue()) {
                this.f4313d = i15.m4849s((Set) this.f4313d, bh5VarM1735e);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1740d() {
        this.f4313d = co2.f4694i;
        wn2 wn2Var = wn2.f38991i;
        this.f4315f = wn2Var;
        this.f4316g = wn2Var;
        this.f4314e = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m1741f(String str, boolean z) {
        h16 h16Var;
        mg8 mg8Var = (mg8) this.f4314e;
        if (z || !z14.m12812k(str, ((i16) mg8Var.getValue()).f13609a)) {
            String string = nl8.m7639L0(nl8.m7661w0(nl8.m7639L0(str).toString(), "@")).toString();
            if (!z && z14.m12812k(string, nl8.m7639L0(nl8.m7661w0(nl8.m7639L0(((i16) mg8Var.getValue()).f13609a).toString(), "@")).toString())) {
                mg8Var.m7181m(null, i16.m4857a((i16) mg8Var.getValue(), str, null, null, null, 14));
                return;
            }
            long j = 1 + this.f4310a;
            this.f4310a = j;
            xf8 xf8Var = (xf8) this.f4316g;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f4316g = null;
            if (string.length() == 0) {
                h16Var = h16.f12044i;
            } else {
                h16Var = string.length() < 2 ? h16.f12045j : h16.f12046k;
            }
            mg8Var.m7181m(null, new i16(str, h16Var, 12));
            if (string.length() < 2) {
                return;
            }
            this.f4316g = e65.m2776G((db1) this.f4311b, null, null, new t60(z, this, j, string, (nn1) null), 3);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1742h(long j, List list) {
        if (j >= this.f4310a) {
            if (!list.isEmpty()) {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!m1737a((v86) it.next())) {
                            return;
                        }
                    }
                }
                this.f4310a = j;
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (hashSet.add(m1735e((v86) obj))) {
                        arrayList.add(obj);
                    }
                }
                this.f4316g = xb1.m12033M0(arrayList, 2);
            } else if (this.f4310a != j) {
                return;
            } else {
                this.f4316g = wn2.f38991i;
            }
            m1739c();
        }
    }
}
