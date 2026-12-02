package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i48 implements g48, i51 {

    /* JADX INFO: renamed from: a */
    public final String f13755a;

    /* JADX INFO: renamed from: b */
    public final yy4 f13756b;

    /* JADX INFO: renamed from: c */
    public final int f13757c;

    /* JADX INFO: renamed from: d */
    public final List f13758d;

    /* JADX INFO: renamed from: e */
    public final HashSet f13759e;

    /* JADX INFO: renamed from: f */
    public final String[] f13760f;

    /* JADX INFO: renamed from: g */
    public final g48[] f13761g;

    /* JADX INFO: renamed from: h */
    public final List[] f13762h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f13763i;

    /* JADX INFO: renamed from: j */
    public final Map f13764j;

    /* JADX INFO: renamed from: k */
    public final g48[] f13765k;

    /* JADX INFO: renamed from: l */
    public final rp8 f13766l;

    public i48(String str, yy4 yy4Var, int i, List list, q91 q91Var) {
        this.f13755a = str;
        this.f13756b = yy4Var;
        this.f13757c = i;
        this.f13758d = q91Var.f28532b;
        ArrayList arrayList = q91Var.f28533c;
        HashSet hashSet = new HashSet(s05.m9521t(yb1.m12566V(arrayList, 12)));
        xb1.m12036P0(arrayList, hashSet);
        this.f13759e = hashSet;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f13760f = strArr;
        this.f13761g = iz1.m5368r(q91Var.f28535e);
        this.f13762h = (List[]) q91Var.f28536f.toArray(new List[0]);
        this.f13763i = xb1.m12035O0(q91Var.f28537g);
        strArr.getClass();
        jx3 jx3Var = new jx3(new C0083c6(strArr, (byte) 10), (byte) 0);
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(jx3Var, 10));
        Iterator it = jx3Var.iterator();
        while (true) {
            ke2 ke2Var = (ke2) it;
            if (!ke2Var.f17718j.hasNext()) {
                this.f13764j = s05.m9496K(arrayList2);
                this.f13765k = iz1.m5368r(list);
                this.f13766l = new rp8(new mw7(this, (byte) 4));
                return;
            }
            ix3 ix3Var = (ix3) ke2Var.next();
            arrayList2.add(new ox5(ix3Var.f15338b, Integer.valueOf(ix3Var.f15337a)));
        }
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        return this.f13755a;
    }

    @Override // p000.i51
    /* JADX INFO: renamed from: b */
    public final Set mo4380b() {
        return this.f13759e;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        Integer num = (Integer) this.f13764j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return this.f13756b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i48) {
            g48 g48Var = (g48) obj;
            if (this.f13755a.equals(g48Var.mo3220a()) && Arrays.equals(this.f13765k, ((i48) obj).f13765k)) {
                int iMo3927f = g48Var.mo3927f();
                int i = this.f13757c;
                if (i == iMo3927f) {
                    for (int i2 = 0; i2 < i; i2++) {
                        g48[] g48VarArr = this.f13761g;
                        if (z14.m12812k(g48VarArr[i2].mo3220a(), g48Var.mo537j(i2).mo3220a()) && z14.m12812k(g48VarArr[i2].mo536e(), g48Var.mo537j(i2).mo536e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return this.f13757c;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        return this.f13760f[i];
    }

    @Override // p000.g48
    public final List getAnnotations() {
        return this.f13758d;
    }

    public final int hashCode() {
        return ((Number) this.f13766l.getValue()).intValue();
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        return this.f13762h[i];
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        return this.f13761g[i];
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        return this.f13763i[i];
    }

    public final String toString() {
        return f95.m3331C(this);
    }
}
