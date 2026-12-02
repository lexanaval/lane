package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pj5 {

    /* JADX INFO: renamed from: a */
    public final mg8 f27373a = a25.m51e(qj5.f28895b);

    /* JADX INFO: renamed from: b */
    public final mg8 f27374b;

    /* JADX INFO: renamed from: c */
    public final se7 f27375c;

    /* JADX INFO: renamed from: d */
    public final g00 f27376d;

    /* JADX INFO: renamed from: e */
    public final g00 f27377e;

    /* JADX INFO: renamed from: f */
    public mj5 f27378f;

    /* JADX INFO: renamed from: g */
    public int f27379g;

    /* JADX INFO: renamed from: h */
    public oj5 f27380h;

    /* JADX INFO: renamed from: i */
    public final LinkedHashSet f27381i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashSet f27382j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashSet f27383k;

    /* JADX INFO: renamed from: l */
    public boolean f27384l;

    /* JADX INFO: renamed from: m */
    public boolean f27385m;

    /* JADX INFO: renamed from: n */
    public boolean f27386n;

    public pj5() {
        mg8 mg8VarM51e = a25.m51e(new nj5());
        this.f27374b = mg8VarM51e;
        this.f27375c = ni0.m7572t(mg8VarM51e);
        this.f27376d = new g00();
        this.f27377e = new g00();
        this.f27381i = new LinkedHashSet();
        this.f27382j = new LinkedHashSet();
        this.f27383k = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public final void m8436a(s58 s58Var, oj5 oj5Var, int i) {
        LinkedHashSet linkedHashSet;
        boolean z;
        s58Var.getClass();
        if (oj5Var.f25557a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(oj5Var);
            s58 s58Var2 = oj5Var.f25557a;
            sb.append("' is already added to dispatcher ");
            sb.append(s58Var2);
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i != 0) {
            linkedHashSet = i != 1 ? this.f27381i : this.f27382j;
        } else {
            linkedHashSet = this.f27383k;
        }
        linkedHashSet.add(oj5Var);
        oj5Var.f25557a = s58Var;
        ((nj5) this.f27375c.f32186i.getValue()).getClass();
        if (i != 0) {
            z = i != 1 ? this.f27386n : this.f27384l;
        } else {
            z = this.f27385m;
        }
        oj5Var.mo7698b(z);
    }

    /* JADX INFO: renamed from: b */
    public final void m8437b() {
        boolean z;
        boolean z2;
        nj5 nj5Var;
        g00 g00Var = this.f27376d;
        if (!g00Var.isEmpty()) {
            Iterator it = g00Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((mj5) it.next()).f22317b) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        g00 g00Var2 = this.f27377e;
        if (!g00Var2.isEmpty()) {
            Iterator it2 = g00Var2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                } else if (((mj5) it2.next()).f22317b) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = z || z2;
        boolean z4 = this.f27385m != z;
        boolean z5 = this.f27384l != z2;
        boolean z6 = this.f27386n != z3;
        LinkedHashSet linkedHashSet = this.f27383k;
        if (z4) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((oj5) it3.next()).mo7698b(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.f27382j;
        if (z5) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((oj5) it4.next()).mo7698b(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.f27381i;
        if (z6) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((oj5) it5.next()).mo7698b(z3);
            }
        }
        this.f27385m = z;
        this.f27384l = z2;
        this.f27386n = z3;
        mj5 mj5VarM8438c = this.f27378f;
        if (mj5VarM8438c == null) {
            mj5VarM8438c = m8438c(0);
        }
        mj5 mj5VarM8438c2 = this.f27378f;
        if (mj5VarM8438c2 == null) {
            mj5VarM8438c2 = m8438c(0);
        }
        if (z14.m12812k(mj5VarM8438c2, mj5VarM8438c)) {
            if (mj5VarM8438c2 == null) {
                nj5Var = new nj5();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = g00Var.iterator();
                while (it6.hasNext()) {
                    boolean z7 = ((mj5) it6.next()).f22317b;
                }
                Iterator<E> it7 = g00Var2.iterator();
                while (it7.hasNext()) {
                    boolean z8 = ((mj5) it7.next()).f22317b;
                }
                cr4 cr4Var = mj5VarM8438c2.f22316a;
                bp4 bp4VarM13037p = zl5.m13037p();
                xb1.m12045Y(bp4VarM13037p, arrayList);
                bp4VarM13037p.add(cr4Var);
                xb1.m12045Y(bp4VarM13037p, wn2.f38991i);
                nj5Var = new nj5(arrayList.size(), zl5.m13034m(bp4VarM13037p));
            }
            mg8 mg8Var = this.f27374b;
            if (z14.m12812k((nj5) mg8Var.getValue(), nj5Var)) {
                return;
            }
            mg8Var.m7181m(null, nj5Var);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((oj5) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((oj5) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((oj5) it10.next()).getClass();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final mj5 m8438c(int i) {
        Object next;
        Object next2;
        g00 g00Var = this.f27377e;
        g00 g00Var2 = this.f27376d;
        Object obj = null;
        if (i == -1) {
            Iterator it = g00Var2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((mj5) next).f22317b);
            mj5 mj5Var = (mj5) next;
            if (mj5Var != null) {
                return mj5Var;
            }
            for (Object obj2 : g00Var) {
                if (((mj5) obj2).f22317b) {
                    obj = obj2;
                    break;
                }
            }
            return (mj5) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = g00Var2.iterator();
            while (it2.hasNext()) {
                ((mj5) it2.next()).getClass();
            }
            Iterator it3 = g00Var.iterator();
            while (it3.hasNext()) {
                ((mj5) it3.next()).getClass();
            }
            return null;
        }
        Iterator it4 = g00Var2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!((mj5) next2).f22317b);
        mj5 mj5Var2 = (mj5) next2;
        if (mj5Var2 != null) {
            return mj5Var2;
        }
        for (Object obj3 : g00Var) {
            if (((mj5) obj3).f22317b) {
                obj = obj3;
                break;
            }
        }
        return (mj5) obj;
    }
}
