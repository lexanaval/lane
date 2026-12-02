package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vm6 {

    /* JADX INFO: renamed from: a */
    public final db1 f37286a;

    /* JADX INFO: renamed from: b */
    public final rm6 f37287b;

    /* JADX INFO: renamed from: c */
    public final C0389kg f37288c;

    /* JADX INFO: renamed from: d */
    public final uh6 f37289d;

    /* JADX INFO: renamed from: e */
    public final mg8 f37290e;

    /* JADX INFO: renamed from: f */
    public final se7 f37291f;

    /* JADX INFO: renamed from: g */
    public sm6 f37292g;

    /* JADX INFO: renamed from: h */
    public boolean f37293h;

    /* JADX INFO: renamed from: i */
    public Set f37294i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashSet f37295j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashSet f37296k;

    /* JADX INFO: renamed from: l */
    public final g00 f37297l;

    /* JADX INFO: renamed from: m */
    public List f37298m;

    /* JADX INFO: renamed from: n */
    public boolean f37299n;

    /* JADX INFO: renamed from: o */
    public xf8 f37300o;

    /* JADX INFO: renamed from: p */
    public xf8 f37301p;

    public vm6(db1 db1Var, rm6 rm6Var, C0389kg c0389kg, uh6 uh6Var) {
        this.f37286a = db1Var;
        this.f37287b = rm6Var;
        this.f37288c = c0389kg;
        this.f37289d = uh6Var;
        mg8 mg8VarM51e = a25.m51e(new xm6(255, null));
        this.f37290e = mg8VarM51e;
        this.f37291f = ni0.m7572t(mg8VarM51e);
        this.f37294i = co2.f4694i;
        this.f37295j = new LinkedHashSet();
        this.f37296k = new LinkedHashSet();
        this.f37297l = new g00();
        this.f37298m = wn2.f38991i;
    }

    /* JADX INFO: renamed from: a */
    public final void m11078a() {
        int size = 4 - this.f37298m.size();
        g00 g00Var = this.f37297l;
        int i = g00Var.f10289k;
        if (size > i) {
            size = i;
        }
        List list = this.f37298m;
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add((hm6) g00Var.removeFirst());
        }
        this.f37298m = xb1.m12073x0(list, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11079b(String str) {
        return this.f37294i.contains(str) || this.f37295j.contains(str);
    }

    /* JADX INFO: renamed from: c */
    public final sm6 m11080c(String str) {
        sm6 sm6Var = this.f37292g;
        if (sm6Var != null && this.f37293h && sm6Var.f32566a.equals(str)) {
            return sm6Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final hm6 m11081d(String str, String str2) {
        str.getClass();
        Object obj = null;
        if (m11080c(str) == null) {
            return null;
        }
        for (Object obj2 : this.f37298m) {
            if (z14.m12812k(((hm6) obj2).f13012a.f15651a, str2)) {
                obj = obj2;
                break;
            }
        }
        return (hm6) obj;
    }

    /* JADX INFO: renamed from: e */
    public final void m11082e(boolean z) {
        mg8 mg8Var;
        Object value;
        xm6 xm6Var;
        ArrayList arrayList;
        boolean z2 = !this.f37297l.isEmpty() || this.f37299n;
        do {
            mg8Var = this.f37290e;
            value = mg8Var.getValue();
            xm6Var = (xm6) value;
            List list = this.f37298m;
            arrayList = new ArrayList(yb1.m12566V(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((hm6) it.next()).f13012a);
            }
        } while (!mg8Var.m7179k(value, xm6.m12239a(xm6Var, arrayList, xm6Var.f40603c && !z, false, null, false, z2, this.f37298m.isEmpty() && !z2, 57)));
    }

    /* JADX INFO: renamed from: f */
    public final void m11083f(sm6 sm6Var, boolean z) {
        Object value;
        Object value2;
        boolean zIsEmpty = this.f37297l.isEmpty();
        mg8 mg8Var = this.f37290e;
        if (zIsEmpty) {
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, xm6.m12239a((xm6) value, null, true, false, null, false, false, false, 211)));
            this.f37300o = e65.m2776G(this.f37286a, null, null, new w60(this, sm6Var, z, (nn1) null, (byte) 4), 3);
            return;
        }
        this.f37298m = wn2.f38991i;
        m11078a();
        do {
            value2 = mg8Var.getValue();
        } while (!mg8Var.m7179k(value2, xm6.m12239a((xm6) value2, null, false, false, null, false, false, false, 215)));
        m11082e(false);
    }

    /* JADX INFO: renamed from: g */
    public final void m11084g(sm6 sm6Var, Set set, boolean z) {
        Object value;
        boolean zM12812k = z14.m12812k(this.f37292g, sm6Var);
        g00 g00Var = this.f37297l;
        mg8 mg8Var = this.f37290e;
        if (!zM12812k) {
            xf8 xf8Var = this.f37300o;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            xf8 xf8Var2 = this.f37301p;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            this.f37292g = sm6Var;
            this.f37299n = false;
            this.f37294i = co2.f4694i;
            this.f37295j.clear();
            this.f37296k.clear();
            g00Var.clear();
            this.f37298m = wn2.f38991i;
            mg8Var.m7181m(null, new xm6(254, sm6Var != null ? sm6Var.f32566a : null));
        }
        boolean z2 = z && sm6Var != null;
        this.f37293h = z2;
        if (!z2 && ((xm6) mg8Var.getValue()).f40603c) {
            xf8 xf8Var3 = this.f37300o;
            if (xf8Var3 != null) {
                xf8Var3.mo895i(null);
            }
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, xm6.m12239a((xm6) value, null, false, false, null, false, false, false, 251)));
        }
        if (set.equals(this.f37294i)) {
            return;
        }
        this.f37294i = set;
        boolean zM12022B0 = xb1.m12022B0(g00Var, new oy4(this, (byte) 22));
        List list = this.f37298m;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (m11079b(((hm6) it.next()).f13012a.f15651a)) {
                    List list2 = this.f37298m;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (!m11079b(((hm6) obj).f13012a.f15651a)) {
                            arrayList.add(obj);
                        }
                    }
                    this.f37298m = arrayList;
                    m11078a();
                    m11082e(false);
                    return;
                }
            }
        }
        if (zM12022B0) {
            m11082e(false);
        }
    }
}
