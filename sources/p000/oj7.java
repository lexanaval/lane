package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oj7 extends cj1 {

    /* JADX INFO: renamed from: a */
    public final C0733tq f25570a;

    /* JADX INFO: renamed from: b */
    public final j05 f25571b;

    /* JADX INFO: renamed from: c */
    public final Object f25572c;

    /* JADX INFO: renamed from: d */
    public p34 f25573d;

    /* JADX INFO: renamed from: e */
    public Throwable f25574e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f25575f;

    /* JADX INFO: renamed from: g */
    public List f25576g;

    /* JADX INFO: renamed from: h */
    public ye5 f25577h;

    /* JADX INFO: renamed from: i */
    public final kf5 f25578i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f25579j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f25580k;

    /* JADX INFO: renamed from: l */
    public final xe5 f25581l;

    /* JADX INFO: renamed from: m */
    public final d65 f25582m;

    /* JADX INFO: renamed from: n */
    public final xe5 f25583n;

    /* JADX INFO: renamed from: o */
    public final xe5 f25584o;

    /* JADX INFO: renamed from: p */
    public ArrayList f25585p;

    /* JADX INFO: renamed from: q */
    public ye5 f25586q;

    /* JADX INFO: renamed from: r */
    public t61 f25587r;

    /* JADX INFO: renamed from: s */
    public final mg8 f25588s;

    /* JADX INFO: renamed from: t */
    public boolean f25589t;

    /* JADX INFO: renamed from: u */
    public final mg8 f25590u;

    /* JADX INFO: renamed from: v */
    public final j05 f25591v;

    /* JADX INFO: renamed from: w */
    public final r34 f25592w;

    /* JADX INFO: renamed from: x */
    public final qo1 f25593x;

    /* JADX INFO: renamed from: y */
    public final kj7 f25594y;

    /* JADX INFO: renamed from: z */
    public static final mg8 f25569z = a25.m51e(x16.f39583l);

    /* JADX INFO: renamed from: A */
    public static final AtomicReference f25568A = new AtomicReference(Boolean.FALSE);

    public oj7(qo1 qo1Var) {
        C0733tq c0733tq = new C0733tq(new ij7(this, (byte) 0));
        this.f25570a = c0733tq;
        this.f25571b = new j05(new ij7(this, (byte) 1));
        this.f25572c = new Object();
        this.f25575f = new ArrayList();
        this.f25577h = new ye5();
        this.f25578i = new kf5(0, new hj1[16]);
        this.f25579j = new ArrayList();
        this.f25580k = new ArrayList();
        this.f25581l = new xe5();
        this.f25582m = new d65((byte) 18);
        this.f25583n = new xe5();
        this.f25584o = new xe5();
        this.f25588s = a25.m51e(null);
        this.f25590u = a25.m51e(lj7.f19951k);
        this.f25591v = new j05((byte) 17);
        r34 r34Var = new r34((p34) qo1Var.mo89O(ko3.f18367w));
        r34Var.mo878S(new j17(this, (byte) 10));
        this.f25592w = r34Var;
        this.f25593x = qo1Var.mo88J(c0733tq).mo88J(r34Var);
        this.f25594y = new kj7((byte) 0);
    }

    /* JADX INFO: renamed from: G */
    public static final void m8045G(ArrayList arrayList, oj7 oj7Var, hj1 hj1Var) {
        arrayList.clear();
        synchronized (oj7Var.f25572c) {
            Iterator it = oj7Var.f25580k.iterator();
            if (it.hasNext()) {
                ((ad5) it.next()).getClass();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m8046w(cf5 cf5Var) {
        try {
            if (cf5Var.mo1716w() instanceof od8) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            cf5Var.mo1704c();
        } catch (Throwable th) {
            cf5Var.mo1704c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m8047A() {
        return this.f25578i.f17778k != 0 || m8060z() || m8048B() || this.f25581l.m12119j();
    }

    /* JADX INFO: renamed from: B */
    public final boolean m8048B() {
        return !this.f25589t && (((h90) ((dc1) this.f25571b.f15463k).f5825k).get() & 134217727) > 0;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m8049C() {
        boolean z;
        synchronized (this.f25572c) {
            z = this.f25577h.m12617h() || this.f25578i.f17778k != 0 || m8060z() || m8048B();
        }
        return z;
    }

    /* JADX INFO: renamed from: D */
    public final List m8050D() {
        List list = this.f25576g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f25575f;
        List arrayList2 = arrayList.isEmpty() ? wn2.f38991i : new ArrayList(arrayList);
        this.f25576g = arrayList2;
        return arrayList2;
    }

    /* JADX INFO: renamed from: E */
    public final void m8051E() {
        s61 s61VarM8059y;
        synchronized (this.f25572c) {
            s61VarM8059y = m8059y();
            if (((lj7) this.f25590u.getValue()).compareTo(lj7.f19950j) <= 0) {
                throw e72.m2807a("Recomposer shutdown; frame clock awaiter will never resume", this.f25574e);
            }
        }
        if (s61VarM8059y != null) {
            ((t61) s61VarM8059y).mo913k(dc9.f5870a);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m8052F(hj1 hj1Var) {
        synchronized (this.f25572c) {
            ArrayList arrayList = this.f25580k;
            if (arrayList.size() > 0) {
                ((ad5) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final List m8053H(ArrayList arrayList, ye5 ye5Var) {
        cf5 cf5VarMo1702C;
        ArrayList arrayList2;
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            ((ad5) obj).getClass();
            Object arrayList3 = map.get(null);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                map.put(null, arrayList3);
            }
            ((ArrayList) arrayList3).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            hj1 hj1Var = (hj1) entry.getKey();
            List list = (List) entry.getValue();
            if (hj1Var.f12871D.f17456F) {
                xi1.m12177a("Check failed");
            }
            j17 j17Var = new j17(hj1Var, (byte) 9);
            eg6 eg6Var = new eg6((Object) hj1Var, (Object) ye5Var, (byte) 26);
            nd8 nd8VarM9761h = sd8.m9761h();
            cf5 cf5Var = nd8VarM9761h instanceof cf5 ? (cf5) nd8VarM9761h : null;
            if (cf5Var == null || (cf5VarMo1702C = cf5Var.mo1702C(j17Var, eg6Var)) == null) {
                fr2.m3619r("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                nd8 nd8VarM7469j = cf5VarMo1702C.m7469j();
                try {
                    synchronized (this.f25572c) {
                        arrayList2 = new ArrayList(list.size());
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ad5 ad5Var = (ad5) list.get(i2);
                            xe5 xe5Var = this.f25581l;
                            ad5Var.getClass();
                            Object objM8698a = qd5.m8698a(xe5Var);
                            arrayList2.add(new ox5(ad5Var, objM8698a));
                        }
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            ox5 ox5Var = (ox5) arrayList2.get(i3);
                            if (ox5Var.f26457j == null) {
                                d65 d65Var = this.f25582m;
                                ((ad5) ox5Var.f26456i).getClass();
                                if (((xe5) d65Var.f5580j).m12111b(null)) {
                                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                                    int size4 = arrayList2.size();
                                    for (int i4 = 0; i4 < size4; i4++) {
                                        ox5 ox5Var2 = (ox5) arrayList2.get(i4);
                                        if (ox5Var2.f26457j == null) {
                                            d65 d65Var2 = this.f25582m;
                                            ((ad5) ox5Var2.f26456i).getClass();
                                            xe5 xe5Var2 = (xe5) d65Var2.f5580j;
                                            if (xe5Var2.m12118i()) {
                                                ((xe5) d65Var2.f5581k).m12110a();
                                            }
                                        }
                                        arrayList4.add(ox5Var2);
                                    }
                                    arrayList2 = arrayList4;
                                    break;
                                }
                            }
                        }
                    }
                    int size5 = arrayList2.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((ox5) arrayList2.get(i5)).f26457j != null) {
                            int size6 = arrayList2.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((ox5) arrayList2.get(i6)).f26457j == null) {
                                    ArrayList arrayList5 = new ArrayList(arrayList2.size());
                                    int size7 = arrayList2.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        ox5 ox5Var3 = (ox5) arrayList2.get(i7);
                                        if (ox5Var3.f26457j == null) {
                                        }
                                    }
                                    synchronized (this.f25572c) {
                                        xb1.m12045Y(this.f25580k, arrayList5);
                                    }
                                    ArrayList arrayList6 = new ArrayList(arrayList2.size());
                                    int size8 = arrayList2.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj2 = arrayList2.get(i8);
                                        if (((ox5) obj2).f26457j != null) {
                                            arrayList6.add(obj2);
                                        }
                                    }
                                    arrayList2 = arrayList6;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    hj1Var.m4558r(arrayList2);
                    nd8.m7467q(nd8VarM7469j);
                    m8046w(cf5VarMo1702C);
                } catch (Throwable th) {
                    nd8.m7467q(nd8VarM7469j);
                    throw th;
                }
            } catch (Throwable th2) {
                m8046w(cf5VarMo1702C);
                throw th2;
            }
        }
        return xb1.m12040T0(map.keySet());
    }

    /* JADX INFO: renamed from: I */
    public final hj1 m8054I(hj1 hj1Var, ye5 ye5Var) {
        cf5 cf5VarMo1702C;
        if (hj1Var.f12871D.f17456F || hj1Var.f12872E == 3) {
            return null;
        }
        ye5 ye5Var2 = this.f25586q;
        if (ye5Var2 == null || !ye5Var2.m12612c(hj1Var)) {
            j17 j17Var = new j17(hj1Var, (byte) 9);
            eg6 eg6Var = new eg6((Object) hj1Var, (Object) ye5Var, (byte) 26);
            nd8 nd8VarM9761h = sd8.m9761h();
            cf5 cf5Var = nd8VarM9761h instanceof cf5 ? (cf5) nd8VarM9761h : null;
            if (cf5Var == null || (cf5VarMo1702C = cf5Var.mo1702C(j17Var, eg6Var)) == null) {
                fr2.m3619r("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    nd8 nd8VarM7469j = cf5VarMo1702C.m7469j();
                    if (ye5Var != null) {
                        try {
                            if (ye5Var.m12617h()) {
                                my6 my6Var = new my6((Object) ye5Var, (Object) hj1Var, (byte) 10);
                                k93 k93Var = hj1Var.f12871D;
                                if (k93Var.f17456F) {
                                    xi1.m12177a("Preparing a composition while composing is not supported");
                                }
                                k93Var.f17456F = true;
                                try {
                                    my6Var.mo240b();
                                    k93Var.f17456F = false;
                                } catch (Throwable th) {
                                    k93Var.f17456F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            nd8.m7467q(nd8VarM7469j);
                            throw th2;
                        }
                    }
                    boolean zM4563w = hj1Var.m4563w();
                    nd8.m7467q(nd8VarM7469j);
                    m8046w(cf5VarMo1702C);
                    if (zM4563w) {
                        return hj1Var;
                    }
                } catch (Throwable th3) {
                    m8046w(cf5VarMo1702C);
                    throw th3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public final void m8055J(Throwable th, hj1 hj1Var) throws Throwable {
        if (!((Boolean) f25568A.get()).booleanValue() || (th instanceof fi1)) {
            synchronized (this.f25572c) {
                Log.e("ComposeInternal", "Error was captured in composition.", th);
                jj7 jj7Var = (jj7) this.f25588s.getValue();
                if (jj7Var != null) {
                    throw jj7Var.f16337a;
                }
                mg8 mg8Var = this.f25588s;
                jj7 jj7Var2 = new jj7(th);
                mg8Var.getClass();
                mg8Var.m7181m(null, jj7Var2);
            }
            throw th;
        }
        synchronized (this.f25572c) {
            Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
            this.f25579j.clear();
            this.f25578i.m6253g();
            this.f25577h = new ye5();
            this.f25580k.clear();
            this.f25581l.m12110a();
            this.f25583n.m12110a();
            mg8 mg8Var2 = this.f25588s;
            jj7 jj7Var3 = new jj7(th);
            mg8Var2.getClass();
            mg8Var2.m7181m(null, jj7Var3);
            if (hj1Var != null) {
                m8057L(hj1Var);
            }
            if (m8059y() != null) {
                xi1.m12177a("expected to go to inactive state due to composition error");
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m8056K() {
        boolean zM8047A;
        synchronized (this.f25572c) {
            if (this.f25577h.m12616g()) {
                return m8047A();
            }
            List listM8050D = m8050D();
            ix7 ix7Var = new ix7(this.f25577h);
            this.f25577h = new ye5();
            try {
                int size = listM8050D.size();
                for (int i = 0; i < size; i++) {
                    ((hj1) listM8050D.get(i)).m4564x(ix7Var);
                    if (((lj7) this.f25590u.getValue()).compareTo(lj7.f19950j) <= 0) {
                        break;
                    }
                }
                synchronized (this.f25572c) {
                    if (m8059y() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zM8047A = m8047A();
                }
                return zM8047A;
            } catch (Throwable th) {
                synchronized (this.f25572c) {
                    ye5 ye5Var = this.f25577h;
                    int i2 = ye5Var.f41746d;
                    Iterator<E> it = ix7Var.iterator();
                    while (it.hasNext()) {
                        ye5Var.m12620k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m8057L(hj1 hj1Var) {
        ArrayList arrayList = this.f25585p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f25585p = arrayList;
        }
        if (!arrayList.contains(hj1Var)) {
            arrayList.add(hj1Var);
        }
        if (this.f25575f.remove(hj1Var)) {
            this.f25576g = null;
        }
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: a */
    public final void mo1748a(hj1 hj1Var, m83 m83Var) throws Throwable {
        lj7 lj7Var;
        boolean zContains;
        cf5 cf5VarMo1702C;
        boolean z = hj1Var.f12871D.f17456F;
        synchronized (this.f25572c) {
            lj7 lj7Var2 = (lj7) this.f25590u.getValue();
            lj7Var = lj7.f19950j;
            zContains = lj7Var2.compareTo(lj7Var) > 0 ? true ^ m8050D().contains(hj1Var) : true;
        }
        try {
            j17 j17Var = new j17(hj1Var, (byte) 9);
            eg6 eg6Var = new eg6((Object) hj1Var, (Object) null, (byte) 26);
            nd8 nd8VarM9761h = sd8.m9761h();
            cf5 cf5Var = nd8VarM9761h instanceof cf5 ? (cf5) nd8VarM9761h : null;
            if (cf5Var == null || (cf5VarMo1702C = cf5Var.mo1702C(j17Var, eg6Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                nd8 nd8VarM7469j = cf5VarMo1702C.m7469j();
                try {
                    hj1Var.m4550j(m83Var);
                    nd8.m7467q(nd8VarM7469j);
                    m8046w(cf5VarMo1702C);
                    synchronized (this.f25572c) {
                        if (((lj7) this.f25590u.getValue()).compareTo(lj7Var) > 0 && !m8050D().contains(hj1Var)) {
                            this.f25575f.add(hj1Var);
                            this.f25576g = null;
                        }
                    }
                    if (!z) {
                        sd8.m9761h().mo1710m();
                    }
                    try {
                        m8052F(hj1Var);
                        try {
                            hj1Var.m4544d();
                            hj1Var.m4546f();
                            if (z) {
                                return;
                            }
                            sd8.m9761h().mo1710m();
                        } catch (Throwable th) {
                            m8055J(th, null);
                        }
                    } catch (Throwable th2) {
                        m8055J(th2, hj1Var);
                    }
                } catch (Throwable th3) {
                    nd8.m7467q(nd8VarM7469j);
                    throw th3;
                }
            } catch (Throwable th4) {
                m8046w(cf5VarMo1702C);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.f25572c) {
                }
            }
            m8055J(th5, hj1Var);
        }
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: b */
    public final ye5 mo1749b(hj1 hj1Var, t98 t98Var, m83 m83Var) {
        j05 j05Var = this.f25591v;
        try {
            t98 t98Var2 = hj1Var.f12888x;
            hj1Var.f12888x = t98Var;
            try {
                mo1748a(hj1Var, m83Var);
                ye5 ye5Var = (ye5) j05Var.get();
                if (ye5Var == null) {
                    ye5Var = hx7.f13446a;
                    ye5Var.getClass();
                }
                hj1Var.f12888x = t98Var2;
                j05Var.m5398C(null);
                return ye5Var;
            } catch (Throwable th) {
                hj1Var.f12888x = t98Var2;
                throw th;
            }
        } catch (Throwable th2) {
            j05Var.m5398C(null);
            throw th2;
        }
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: j */
    public final qo1 mo1757j() {
        return this.f25593x;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: l */
    public final void mo1759l(hj1 hj1Var) {
        s61 s61VarM8059y;
        synchronized (this.f25572c) {
            if (this.f25578i.m6254h(hj1Var)) {
                s61VarM8059y = null;
            } else {
                this.f25578i.m6248b(hj1Var);
                s61VarM8059y = m8059y();
            }
        }
        if (s61VarM8059y != null) {
            ((t61) s61VarM8059y).mo913k(dc9.f5870a);
        }
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: m */
    public final zc5 mo1760m(ad5 ad5Var) {
        zc5 zc5Var;
        synchronized (this.f25572c) {
            zc5Var = (zc5) this.f25583n.m12120k(ad5Var);
        }
        return zc5Var;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: n */
    public final ye5 mo1761n(hj1 hj1Var, t98 t98Var, ye5 ye5Var) {
        j05 j05Var = this.f25591v;
        try {
            m8056K();
            hj1Var.m4564x(new ix7(ye5Var));
            t98 t98Var2 = hj1Var.f12888x;
            hj1Var.f12888x = t98Var;
            try {
                hj1 hj1VarM8054I = m8054I(hj1Var, null);
                if (hj1VarM8054I != null) {
                    m8052F(hj1Var);
                    hj1VarM8054I.m4544d();
                    hj1VarM8054I.m4546f();
                }
                ye5 ye5Var2 = (ye5) j05Var.get();
                if (ye5Var2 == null) {
                    ye5Var2 = hx7.f13446a;
                    ye5Var2.getClass();
                }
                hj1Var.f12888x = t98Var2;
                j05Var.m5398C(null);
                return ye5Var2;
            } catch (Throwable th) {
                hj1Var.f12888x = t98Var2;
                throw th;
            }
        } catch (Throwable th2) {
            j05Var.m5398C(null);
            throw th2;
        }
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: q */
    public final void mo1764q(hj7 hj7Var) {
        j05 j05Var = this.f25591v;
        ye5 ye5Var = (ye5) j05Var.get();
        if (ye5Var == null) {
            ye5 ye5Var2 = hx7.f13446a;
            ye5Var = new ye5();
            j05Var.m5398C(ye5Var);
        }
        ye5Var.m12610a(hj7Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: r */
    public final void mo1765r(hj1 hj1Var) {
        synchronized (this.f25572c) {
            ye5 ye5Var = this.f25586q;
            if (ye5Var == null) {
                ye5 ye5Var2 = hx7.f13446a;
                ye5Var = new ye5();
                this.f25586q = ye5Var;
            }
            ye5Var.m12610a(hj1Var);
        }
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: s */
    public final u61 mo1766s(xh2 xh2Var) {
        j05 j05Var = this.f25571b;
        dc1 dc1Var = (dc1) j05Var.f15463k;
        xl5 xl5Var = new xl5();
        xl5Var.f40555a = xh2Var;
        return dc1Var.m2312i(xl5Var, (qh5) j05Var.f15464l);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: v */
    public final void mo1769v(hj1 hj1Var) {
        synchronized (this.f25572c) {
            if (this.f25575f.remove(hj1Var)) {
                this.f25576g = null;
            }
            this.f25578i.m6256j(hj1Var);
            this.f25579j.remove(hj1Var);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m8058x() {
        synchronized (this.f25572c) {
            if (((lj7) this.f25590u.getValue()).compareTo(lj7.f19953m) >= 0) {
                mg8 mg8Var = this.f25590u;
                lj7 lj7Var = lj7.f19950j;
                mg8Var.getClass();
                mg8Var.m7181m(null, lj7Var);
            }
        }
        this.f25592w.mo895i(null);
    }

    /* JADX INFO: renamed from: y */
    public final s61 m8059y() {
        mg8 mg8Var = this.f25590u;
        int iCompareTo = ((lj7) mg8Var.getValue()).compareTo(lj7.f19950j);
        mg8 mg8Var2 = this.f25588s;
        ArrayList arrayList = this.f25580k;
        ArrayList arrayList2 = this.f25579j;
        kf5 kf5Var = this.f25578i;
        if (iCompareTo > 0) {
            Object value = mg8Var2.getValue();
            lj7 lj7Var = lj7.f19954n;
            lj7 lj7Var2 = lj7.f19951k;
            if (value == null) {
                if (this.f25573d == null) {
                    this.f25577h = new ye5();
                    kf5Var.m6253g();
                    if (m8060z() || m8048B()) {
                        lj7Var2 = lj7.f19952l;
                    }
                } else {
                    lj7Var2 = (kf5Var.f17778k != 0 || this.f25577h.m12617h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || m8060z() || m8048B() || this.f25581l.m12119j()) ? lj7Var : lj7.f19953m;
                }
            }
            mg8Var.m7181m(null, lj7Var2);
            if (lj7Var2 != lj7Var) {
                return null;
            }
            t61 t61Var = this.f25587r;
            this.f25587r = null;
            return t61Var;
        }
        List listM8050D = m8050D();
        int size = listM8050D.size();
        for (int i = 0; i < size; i++) {
        }
        this.f25575f.clear();
        this.f25576g = wn2.f38991i;
        this.f25577h = new ye5();
        kf5Var.m6253g();
        arrayList2.clear();
        arrayList.clear();
        this.f25585p = null;
        t61 t61Var2 = this.f25587r;
        if (t61Var2 != null) {
            t61Var2.mo9633a(null);
        }
        this.f25587r = null;
        mg8Var2.m7180l(null);
        return null;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m8060z() {
        return !this.f25589t && (((h90) ((dc1) this.f25570a.f34519k).f5825k).get() & 134217727) > 0;
    }
}
