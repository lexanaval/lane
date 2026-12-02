package p000;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ii5 {

    /* JADX INFO: renamed from: A */
    public final e88 f14635A;

    /* JADX INFO: renamed from: a */
    public final xi5 f14636a;

    /* JADX INFO: renamed from: b */
    public final cx4 f14637b;

    /* JADX INFO: renamed from: c */
    public ti5 f14638c;

    /* JADX INFO: renamed from: d */
    public Bundle f14639d;

    /* JADX INFO: renamed from: e */
    public Bundle[] f14640e;

    /* JADX INFO: renamed from: f */
    public final g00 f14641f = new g00();

    /* JADX INFO: renamed from: g */
    public final mg8 f14642g;

    /* JADX INFO: renamed from: h */
    public final se7 f14643h;

    /* JADX INFO: renamed from: i */
    public final mg8 f14644i;

    /* JADX INFO: renamed from: j */
    public final se7 f14645j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f14646k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f14647l;

    /* JADX INFO: renamed from: m */
    public final LinkedHashMap f14648m;

    /* JADX INFO: renamed from: n */
    public final LinkedHashMap f14649n;

    /* JADX INFO: renamed from: o */
    public mn4 f14650o;

    /* JADX INFO: renamed from: p */
    public ji5 f14651p;

    /* JADX INFO: renamed from: q */
    public final ArrayList f14652q;

    /* JADX INFO: renamed from: r */
    public en4 f14653r;

    /* JADX INFO: renamed from: s */
    public final vs3 f14654s;

    /* JADX INFO: renamed from: t */
    public final uj5 f14655t;

    /* JADX INFO: renamed from: u */
    public final LinkedHashMap f14656u;

    /* JADX INFO: renamed from: v */
    public y73 f14657v;

    /* JADX INFO: renamed from: w */
    public h43 f14658w;

    /* JADX INFO: renamed from: x */
    public final LinkedHashMap f14659x;

    /* JADX INFO: renamed from: y */
    public int f14660y;

    /* JADX INFO: renamed from: z */
    public final ArrayList f14661z;

    public ii5(xi5 xi5Var, cx4 cx4Var) {
        this.f14636a = xi5Var;
        this.f14637b = cx4Var;
        wn2 wn2Var = wn2.f38991i;
        mg8 mg8VarM51e = a25.m51e(wn2Var);
        this.f14642g = mg8VarM51e;
        this.f14643h = ni0.m7572t(mg8VarM51e);
        mg8 mg8VarM51e2 = a25.m51e(wn2Var);
        this.f14644i = mg8VarM51e2;
        this.f14645j = ni0.m7572t(mg8VarM51e2);
        this.f14646k = new LinkedHashMap();
        this.f14647l = new LinkedHashMap();
        this.f14648m = new LinkedHashMap();
        this.f14649n = new LinkedHashMap();
        this.f14652q = new ArrayList();
        this.f14653r = en4.f8024j;
        this.f14654s = new vs3(this, (byte) 1);
        this.f14655t = new uj5();
        this.f14656u = new LinkedHashMap();
        this.f14659x = new LinkedHashMap();
        this.f14661z = new ArrayList();
        this.f14635A = iz1.m5364k(0, 2, v01.f36343j);
    }

    /* JADX INFO: renamed from: d */
    public static qi5 m5107d(int i, qi5 qi5Var, qi5 qi5Var2, boolean z) {
        qi5Var.getClass();
        if (qi5Var.f28868j.f29492a == i && (qi5Var2 == null || (qi5Var.equals(qi5Var2) && z14.m12812k(qi5Var.f28869k, qi5Var2.f28869k)))) {
            return qi5Var;
        }
        ti5 ti5Var = qi5Var instanceof ti5 ? (ti5) qi5Var : null;
        if (ti5Var == null) {
            ti5Var = qi5Var.f28869k;
            ti5Var.getClass();
        }
        return ti5Var.f33996n.m8752c(i, ti5Var, qi5Var2, z);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m5108q(ii5 ii5Var, bi5 bi5Var) {
        ii5Var.m5123p(bi5Var, false, new g00());
    }

    /* JADX INFO: renamed from: a */
    public final void m5109a(qi5 qi5Var, Bundle bundle, bi5 bi5Var, List list) {
        Object objPrevious;
        Object objPrevious2;
        uu1 uu1Var = this.f14636a.f40372c;
        qi5 qi5Var2 = bi5Var.f2691j;
        boolean z = qi5Var2 instanceof m82;
        g00 g00Var = this.f14641f;
        if (!z) {
            while (!g00Var.isEmpty() && (((bi5) g00Var.last()).f2691j instanceof m82) && m5122o(((bi5) g00Var.last()).f2691j.f28868j.f29492a, true, false)) {
            }
        }
        g00<bi5> g00Var2 = new g00();
        Object obj = null;
        if (qi5Var instanceof ti5) {
            qi5 qi5Var3 = qi5Var2;
            do {
                qi5Var3.getClass();
                qi5Var3 = qi5Var3.f28869k;
                if (qi5Var3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!z14.m12812k(((bi5) objPrevious2).f2691j, qi5Var3));
                    bi5 bi5VarM10775n = (bi5) objPrevious2;
                    if (bi5VarM10775n == null) {
                        bi5VarM10775n = C0769up.m10775n(uu1Var, qi5Var3, bundle, m5116i(), this.f14651p);
                    }
                    g00Var2.addFirst(bi5VarM10775n);
                    if (!g00Var.isEmpty() && ((bi5) g00Var.last()).f2691j == qi5Var3) {
                        m5108q(this, (bi5) g00Var.last());
                    }
                }
                if (qi5Var3 == null) {
                    break;
                }
            } while (qi5Var3 != qi5Var);
        }
        qi5 qi5Var4 = g00Var2.isEmpty() ? qi5Var2 : ((bi5) g00Var2.first()).f2691j;
        while (qi5Var4 != null && m5111c(qi5Var4.f28868j.f29492a, qi5Var4) != qi5Var4) {
            qi5Var4 = qi5Var4.f28869k;
            if (qi5Var4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!z14.m12812k(((bi5) objPrevious).f2691j, qi5Var4));
                bi5 bi5VarM10775n2 = (bi5) objPrevious;
                if (bi5VarM10775n2 == null) {
                    bi5VarM10775n2 = C0769up.m10775n(uu1Var, qi5Var4, qi5Var4.m8723a(bundle2), m5116i(), this.f14651p);
                }
                g00Var2.addFirst(bi5VarM10775n2);
            }
        }
        if (!g00Var2.isEmpty()) {
            qi5Var2 = ((bi5) g00Var2.first()).f2691j;
        }
        while (!g00Var.isEmpty() && (((bi5) g00Var.last()).f2691j instanceof ti5)) {
            qi5 qi5Var5 = ((bi5) g00Var.last()).f2691j;
            qi5Var5.getClass();
            if (j15.m5455k((jf8) ((ti5) qi5Var5).f33996n.f28971c, qi5Var2.f28868j.f29492a) != null) {
                break;
            } else {
                m5108q(this, (bi5) g00Var.last());
            }
        }
        bi5 bi5Var2 = (bi5) g00Var.m3878h();
        if (bi5Var2 == null) {
            bi5Var2 = (bi5) g00Var2.m3878h();
        }
        if (!z14.m12812k(bi5Var2 != null ? bi5Var2.f2691j : null, this.f14638c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                qi5 qi5Var6 = ((bi5) objPrevious3).f2691j;
                ti5 ti5Var = this.f14638c;
                ti5Var.getClass();
                if (z14.m12812k(qi5Var6, ti5Var)) {
                    obj = objPrevious3;
                    break;
                }
            }
            bi5 bi5VarM10775n3 = (bi5) obj;
            if (bi5VarM10775n3 == null) {
                ti5 ti5Var2 = this.f14638c;
                ti5Var2.getClass();
                ti5 ti5Var3 = this.f14638c;
                ti5Var3.getClass();
                bi5VarM10775n3 = C0769up.m10775n(uu1Var, ti5Var2, ti5Var3.m8723a(bundle), m5116i(), this.f14651p);
            }
            g00Var2.addFirst(bi5VarM10775n3);
        }
        for (bi5 bi5Var3 : g00Var2) {
            Object obj2 = this.f14656u.get(this.f14655t.m10724b(bi5Var3.f2691j.f28867i));
            if (obj2 == null) {
                b85.m935d(ov6.m8187o(new StringBuilder("NavigatorBackStack for "), qi5Var.f28867i, " should already be created"));
                return;
            }
            ((gi5) obj2).m4105a(bi5Var3);
        }
        g00Var.addAll(g00Var2);
        g00Var.addLast(bi5Var);
        ArrayList arrayListM12074y0 = xb1.m12074y0(g00Var2, bi5Var);
        int size = arrayListM12074y0.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListM12074y0.get(i);
            i++;
            bi5 bi5Var4 = (bi5) obj3;
            ti5 ti5Var4 = bi5Var4.f2691j.f28869k;
            if (ti5Var4 != null) {
                m5118k(bi5Var4, m5112e(ti5Var4.f28868j.f29492a));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5110b() {
        g00 g00Var;
        while (true) {
            g00Var = this.f14641f;
            if (g00Var.isEmpty() || !(((bi5) g00Var.last()).f2691j instanceof ti5)) {
                break;
            }
            m5108q(this, (bi5) g00Var.last());
        }
        bi5 bi5Var = (bi5) g00Var.m3880j();
        ArrayList arrayList = this.f14661z;
        if (bi5Var != null) {
            arrayList.add(bi5Var);
        }
        this.f14660y++;
        m5127u();
        int i = this.f14660y - 1;
        this.f14660y = i;
        if (i == 0) {
            ArrayList arrayListM12042V0 = xb1.m12042V0(arrayList);
            arrayList.clear();
            int size = arrayListM12042V0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM12042V0.get(i2);
                i2++;
                bi5 bi5Var2 = (bi5) obj;
                Iterator it = xb1.m12040T0(this.f14652q).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        px7.m8567c();
                        return false;
                    }
                    qi5 qi5Var = bi5Var2.f2691j;
                    bi5Var2.f2697p.m2931a();
                    throw null;
                }
                this.f14635A.mo1154i(bi5Var2);
            }
            ArrayList arrayList2 = new ArrayList(g00Var);
            mg8 mg8Var = this.f14642g;
            mg8Var.getClass();
            mg8Var.m7181m(null, arrayList2);
            ArrayList arrayListM5124r = m5124r();
            mg8 mg8Var2 = this.f14644i;
            mg8Var2.getClass();
            mg8Var2.m7181m(null, arrayListM5124r);
        }
        return bi5Var != null;
    }

    /* JADX INFO: renamed from: c */
    public final qi5 m5111c(int i, qi5 qi5Var) {
        qi5 qi5Var2;
        ti5 ti5Var = this.f14638c;
        if (ti5Var == null) {
            return null;
        }
        if (ti5Var.f28868j.f29492a == i) {
            if (qi5Var == null) {
                return ti5Var;
            }
            if (z14.m12812k(ti5Var, qi5Var) && qi5Var.f28869k == null) {
                return this.f14638c;
            }
        }
        bi5 bi5Var = (bi5) this.f14641f.m3880j();
        if (bi5Var == null || (qi5Var2 = bi5Var.f2691j) == null) {
            qi5Var2 = this.f14638c;
            qi5Var2.getClass();
        }
        return m5107d(i, qi5Var2, qi5Var, false);
    }

    /* JADX INFO: renamed from: e */
    public final bi5 m5112e(int i) {
        Object objPrevious;
        g00 g00Var = this.f14641f;
        ListIterator<E> listIterator = g00Var.listIterator(g00Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((bi5) objPrevious).f2691j.f28868j.f29492a != i);
        bi5 bi5Var = (bi5) objPrevious;
        if (bi5Var != null) {
            return bi5Var;
        }
        StringBuilder sbM10175r = tc5.m10175r(i, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        sbM10175r.append(m5114g());
        throw new IllegalArgumentException(sbM10175r.toString().toString());
    }

    /* JADX INFO: renamed from: f */
    public final bi5 m5113f() {
        return (bi5) this.f14641f.m3880j();
    }

    /* JADX INFO: renamed from: g */
    public final qi5 m5114g() {
        bi5 bi5VarM5113f = m5113f();
        if (bi5VarM5113f != null) {
            return bi5VarM5113f.f2691j;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final ti5 m5115h() {
        ti5 ti5Var = this.f14638c;
        if (ti5Var != null) {
            ti5Var.getClass();
            return ti5Var;
        }
        fr2.m3619r("You must call setGraph() before calling getGraph()");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final en4 m5116i() {
        return this.f14650o == null ? en4.f8025k : this.f14653r;
    }

    /* JADX INFO: renamed from: j */
    public final ti5 m5117j() {
        qi5 qi5Var;
        bi5 bi5Var = (bi5) this.f14641f.m3880j();
        if (bi5Var == null || (qi5Var = bi5Var.f2691j) == null) {
            qi5Var = this.f14638c;
            qi5Var.getClass();
        }
        ti5 ti5Var = qi5Var instanceof ti5 ? (ti5) qi5Var : null;
        if (ti5Var != null) {
            return ti5Var;
        }
        ti5 ti5Var2 = qi5Var.f28869k;
        ti5Var2.getClass();
        return ti5Var2;
    }

    /* JADX INFO: renamed from: k */
    public final void m5118k(bi5 bi5Var, bi5 bi5Var2) {
        this.f14646k.put(bi5Var, bi5Var2);
        LinkedHashMap linkedHashMap = this.f14647l;
        if (linkedHashMap.get(bi5Var2) == null) {
            linkedHashMap.put(bi5Var2, new g90());
        }
        Object obj = linkedHashMap.get(bi5Var2);
        obj.getClass();
        ((g90) obj).f10722a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[LOOP:7: B:70:0x01e1->B:117:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128 A[LOOP:4: B:50:0x0120->B:52:0x0128, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0179  */
    /* JADX WARN: Code duplicated, block: B:58:0x0185  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e7 A[Catch: all -> 0x0208, TryCatch #0 {, blocks: (B:69:0x01cb, B:70:0x01e1, B:72:0x01e7, B:74:0x01f7, B:76:0x01fd), top: B:98:0x01cb }] */
    /* JADX WARN: Code duplicated, block: B:83:0x020d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    public final void m5119l(qi5 qi5Var, Bundle bundle, ej5 ej5Var) {
        boolean zM5122o;
        boolean z;
        int iNextIndex;
        qi5 qi5Var2;
        g00<bi5> g00Var;
        tj5 tj5VarM10724b;
        qi5 qi5Var3;
        gi5 gi5VarM10322b;
        ListIterator listIterator;
        int iNextIndex2;
        ti5 ti5Var;
        qi5Var.getClass();
        Iterator it = this.f14656u.values().iterator();
        while (it.hasNext()) {
            ((gi5) it.next()).f11176d = true;
        }
        xj7 xj7Var = new xj7();
        if (ej5Var == null) {
            zM5122o = false;
        } else {
            p91 p91Var = ej5Var.f7845h;
            if (p91Var != null) {
                zM5122o = m5122o(ka5.m6143q(vz4.m11164A(p91Var)), ej5Var.f7841d, ej5Var.f7842e);
            } else {
                int i = ej5Var.f7840c;
                if (i != -1) {
                    zM5122o = m5122o(i, ej5Var.f7841d, ej5Var.f7842e);
                } else {
                    zM5122o = false;
                }
            }
        }
        Bundle bundleM8723a = qi5Var.m8723a(bundle);
        if (ej5Var != null && ej5Var.f7839b && this.f14648m.containsKey(Integer.valueOf(qi5Var.f28868j.f29492a))) {
            xj7Var.f40405i = m5125s(qi5Var.f28868j.f29492a, bundleM8723a, ej5Var);
            z = false;
        } else {
            if (ej5Var == null || !ej5Var.f7838a) {
                z = false;
            } else {
                bi5 bi5VarM5113f = m5113f();
                g00 g00Var2 = this.f14641f;
                ListIterator listIterator2 = g00Var2.listIterator(g00Var2.mo526a());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (((bi5) listIterator2.previous()).f2691j == qi5Var) {
                            iNextIndex = listIterator2.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    z = false;
                } else if (qi5Var instanceof ti5) {
                    int i2 = ti5.f33995o;
                    List listM2229J0 = d48.m2229J0(new r79(d48.m2224E0(new yx4((byte) 23), (ti5) qi5Var), new yx4((byte) 17)));
                    if (this.f14641f.f10289k - iNextIndex == listM2229J0.size()) {
                        g00 g00Var3 = this.f14641f;
                        List listSubList = g00Var3.subList(iNextIndex, g00Var3.f10289k);
                        ArrayList arrayList = new ArrayList(yb1.m12566V(listSubList, 10));
                        Iterator it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((bi5) it2.next()).f2691j.f28868j.f29492a));
                        }
                        if (arrayList.equals(listM2229J0)) {
                            g00Var = new g00();
                            while (zl5.m13046y(this.f14641f) >= iNextIndex) {
                                bi5 bi5Var = (bi5) xb1.m12024D0(this.f14641f);
                                m5126t(bi5Var);
                                bi5 bi5Var2 = new bi5(bi5Var.f2690i, bi5Var.f2691j, bi5Var.f2691j.m8723a(bundle), bi5Var.f2693l, bi5Var.f2694m, bi5Var.f2695n, bi5Var.f2696o);
                                ei5 ei5Var = bi5Var2.f2697p;
                                en4 en4Var = bi5Var.f2693l;
                                ei5Var.getClass();
                                en4Var.getClass();
                                ei5Var.f7756d = en4Var;
                                ei5 ei5Var2 = bi5Var2.f2697p;
                                ei5Var2.f7763k = bi5Var.f2697p.f7763k;
                                ei5Var2.m2932b();
                                g00Var.addFirst(bi5Var2);
                            }
                            for (bi5 bi5Var3 : g00Var) {
                                ti5Var = bi5Var3.f2691j.f28869k;
                                if (ti5Var != null) {
                                    m5118k(bi5Var3, m5112e(ti5Var.f28868j.f29492a));
                                }
                                this.f14641f.addLast(bi5Var3);
                            }
                            for (bi5 bi5Var4 : g00Var) {
                                tj5VarM10724b = this.f14655t.m10724b(bi5Var4.f2691j.f28867i);
                                qi5Var3 = bi5Var4.f2691j;
                                if (qi5Var3 == null) {
                                    qi5Var3 = null;
                                }
                                if (qi5Var3 != null) {
                                    gp4.m4252u(new yx4((byte) 28));
                                    tj5VarM10724b.mo10323c(qi5Var3);
                                    gi5VarM10322b = tj5VarM10724b.m10322b();
                                    synchronized (gi5VarM10322b.f11173a) {
                                        ArrayList arrayListM12042V0 = xb1.m12042V0((Collection) gi5VarM10322b.f11177e.f32186i.getValue());
                                        listIterator = arrayListM12042V0.listIterator(arrayListM12042V0.size());
                                        while (true) {
                                            if (listIterator.hasPrevious()) {
                                                if (((bi5) listIterator.previous()).f2695n.equals(bi5Var4.f2695n)) {
                                                    iNextIndex2 = listIterator.nextIndex();
                                                    break;
                                                }
                                            } else {
                                                iNextIndex2 = -1;
                                                break;
                                            }
                                        }
                                        arrayListM12042V0.set(iNextIndex2, bi5Var4);
                                        gi5VarM10322b.f11174b.m7181m(null, arrayListM12042V0);
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                    z = false;
                } else if (bi5VarM5113f == null || (qi5Var2 = bi5VarM5113f.f2691j) == null || qi5Var.f28868j.f29492a != qi5Var2.f28868j.f29492a) {
                    z = false;
                } else {
                    g00Var = new g00();
                    while (zl5.m13046y(this.f14641f) >= iNextIndex) {
                        bi5 bi5Var5 = (bi5) xb1.m12024D0(this.f14641f);
                        m5126t(bi5Var5);
                        bi5 bi5Var6 = new bi5(bi5Var5.f2690i, bi5Var5.f2691j, bi5Var5.f2691j.m8723a(bundle), bi5Var5.f2693l, bi5Var5.f2694m, bi5Var5.f2695n, bi5Var5.f2696o);
                        ei5 ei5Var3 = bi5Var6.f2697p;
                        en4 en4Var2 = bi5Var5.f2693l;
                        ei5Var3.getClass();
                        en4Var2.getClass();
                        ei5Var3.f7756d = en4Var2;
                        ei5 ei5Var4 = bi5Var6.f2697p;
                        ei5Var4.f7763k = bi5Var5.f2697p.f7763k;
                        ei5Var4.m2932b();
                        g00Var.addFirst(bi5Var6);
                    }
                    while (r4.hasNext()) {
                        ti5Var = bi5Var3.f2691j.f28869k;
                        if (ti5Var != null) {
                            m5118k(bi5Var3, m5112e(ti5Var.f28868j.f29492a));
                        }
                        this.f14641f.addLast(bi5Var3);
                    }
                    while (r4.hasNext()) {
                        tj5VarM10724b = this.f14655t.m10724b(bi5Var4.f2691j.f28867i);
                        qi5Var3 = bi5Var4.f2691j;
                        if (qi5Var3 == null) {
                            qi5Var3 = null;
                        }
                        if (qi5Var3 != null) {
                            gp4.m4252u(new yx4((byte) 28));
                            tj5VarM10724b.mo10323c(qi5Var3);
                            gi5VarM10322b = tj5VarM10724b.m10322b();
                            synchronized (gi5VarM10322b.f11173a) {
                                ArrayList arrayListM12042V1 = xb1.m12042V0((Collection) gi5VarM10322b.f11177e.f32186i.getValue());
                                listIterator = arrayListM12042V1.listIterator(arrayListM12042V1.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        if (((bi5) listIterator.previous()).f2695n.equals(bi5Var4.f2695n)) {
                                            iNextIndex2 = listIterator.nextIndex();
                                            break;
                                        }
                                    } else {
                                        iNextIndex2 = -1;
                                        break;
                                    }
                                }
                                arrayListM12042V1.set(iNextIndex2, bi5Var4);
                                gi5VarM10322b.f11174b.m7181m(null, arrayListM12042V1);
                            }
                        }
                    }
                    z = true;
                }
            }
            if (!z) {
                bi5 bi5VarM10775n = C0769up.m10775n(this.f14636a.f40372c, qi5Var, bundleM8723a, m5116i(), this.f14651p);
                tj5 tj5VarM10724b2 = this.f14655t.m10724b(qi5Var.f28867i);
                List listM13004D = zl5.m13004D(bi5VarM10775n);
                this.f14657v = new C0437lr(xj7Var, this, qi5Var, bundleM8723a);
                tj5VarM10724b2.mo7448d(listM13004D, ej5Var);
                this.f14657v = null;
            }
        }
        this.f14637b.mo240b();
        Iterator it3 = this.f14656u.values().iterator();
        while (it3.hasNext()) {
            ((gi5) it3.next()).f11176d = false;
        }
        if (zM5122o || xj7Var.f40405i || z) {
            m5110b();
        } else {
            m5127u();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5120m(Object obj, ej5 ej5Var) {
        String strM6144r;
        obj.getClass();
        obj.getClass();
        qi5 qi5VarM5107d = m5107d(ka5.m6143q(vz4.m11164A(fk7.m3566a(obj.getClass()))), m5115h(), null, true);
        if (qi5VarM5107d != null) {
            Map mapM8724c = qi5VarM5107d.m8724c();
            LinkedHashMap linkedHashMap = new LinkedHashMap(s05.m9521t(mapM8724c.size()));
            for (Map.Entry entry : mapM8724c.entrySet()) {
                linkedHashMap.put(entry.getKey(), ((ai5) entry.getValue()).f856a);
            }
            strM6144r = ka5.m6144r(obj, linkedHashMap);
        } else {
            b85.m948r("Destination with route ", fk7.m3566a(obj.getClass()).m8338d(), " cannot be found in navigation graph ", this.f14638c);
            strM6144r = null;
        }
        if (this.f14638c == null) {
            b85.m940i("Cannot navigate to ", strM6144r, ". Navigation graph has not been set for NavController ", this, 46);
            return;
        }
        ti5 ti5VarM5117j = m5117j();
        pi5 pi5VarM10320i = ti5VarM5117j.m10320i(strM6144r, true, ti5VarM5117j);
        if (pi5VarM10320i == null) {
            StringBuilder sbM8188p = ov6.m8188p("Navigation destination that matches route ", strM6144r, " cannot be found in the navigation graph ");
            sbM8188p.append(this.f14638c);
            throw new IllegalArgumentException(sbM8188p.toString());
        }
        qi5 qi5Var = pi5VarM10320i.f27343i;
        Bundle bundleM8723a = qi5Var.m8723a(pi5VarM10320i.f27344j);
        if (bundleM8723a == null) {
            bundleM8723a = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        }
        int i = qi5.f28866m;
        String str = (String) qi5Var.f28868j.f29496e;
        Uri uri = Uri.parse(str != null ? "android-app://androidx.navigation/".concat(str) : "");
        uri.getClass();
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleM8723a.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        m5119l(qi5Var, bundleM8723a, ej5Var);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5121n(int i, boolean z) {
        return m5122o(i, z, false) && m5110b();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m5122o(int i, boolean z, boolean z2) {
        qi5 qi5Var;
        boolean z3;
        g00 g00Var = this.f14641f;
        final byte b = 0;
        if (g00Var.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = xb1.m12028H0(g00Var).iterator();
        while (true) {
            if (!it.hasNext()) {
                qi5Var = null;
                break;
            }
            qi5 qi5Var2 = ((bi5) it.next()).f2691j;
            String str = qi5Var2.f28867i;
            C0628qx c0628qx = qi5Var2.f28868j;
            tj5 tj5VarM10724b = this.f14655t.m10724b(str);
            if (z || c0628qx.f29492a != i) {
                arrayList.add(tj5VarM10724b);
            }
            if (c0628qx.f29492a == i) {
                qi5Var = qi5Var2;
                break;
            }
        }
        if (qi5Var == null) {
            int i2 = qi5.f28866m;
            Log.i("NavController", "Ignoring popBackStack to destination " + s85.m9668o(this.f14636a.f40372c, i) + " as it was not found on the current back stack");
            return false;
        }
        xj7 xj7Var = new xj7();
        g00 g00Var2 = new g00();
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z3 = z2;
                break;
            }
            int i4 = i3 + 1;
            tj5 tj5Var = (tj5) arrayList.get(i3);
            xj7 xj7Var2 = new xj7();
            bi5 bi5Var = (bi5) g00Var.last();
            z3 = z2;
            h43 h43Var = new h43(xj7Var2, xj7Var, this, z3, g00Var2);
            tj5Var.getClass();
            bi5Var.getClass();
            this.f14658w = h43Var;
            tj5Var.mo7449e(bi5Var, z3);
            this.f14658w = null;
            if (!xj7Var2.f40405i) {
                break;
            }
            i3 = i4;
        }
        if (z3) {
            final byte b2 = 1;
            LinkedHashMap linkedHashMap = this.f14648m;
            if (!z) {
                yu2 yu2Var = new yu2(new fa2(d48.m2224E0(new yx4((byte) 19), qi5Var), new y73(this) { // from class: hi5

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ii5 f12849j;

                    {
                        this.f12849j = this;
                    }

                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        boolean zContainsKey;
                        byte b3 = b2;
                        ii5 ii5Var = this.f12849j;
                        qi5 qi5Var3 = (qi5) obj;
                        switch (b3) {
                            case 0:
                                qi5Var3.getClass();
                                zContainsKey = ii5Var.f14648m.containsKey(Integer.valueOf(qi5Var3.f28868j.f29492a));
                                break;
                            default:
                                qi5Var3.getClass();
                                zContainsKey = ii5Var.f14648m.containsKey(Integer.valueOf(qi5Var3.f28868j.f29492a));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }, (byte) 1));
                while (yu2Var.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((qi5) yu2Var.next()).f28868j.f29492a);
                    fi5 fi5Var = (fi5) g00Var2.m3878h();
                    linkedHashMap.put(numValueOf, fi5Var != null ? (String) fi5Var.f9482a.f41259c : null);
                }
            }
            if (!g00Var2.isEmpty()) {
                y3a y3aVar = ((fi5) g00Var2.first()).f9482a;
                String str2 = (String) y3aVar.f41259c;
                yu2 yu2Var2 = new yu2(new fa2(d48.m2224E0(new yx4((byte) 20), m5111c(y3aVar.f41258b, null)), new y73(this) { // from class: hi5

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ii5 f12849j;

                    {
                        this.f12849j = this;
                    }

                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        boolean zContainsKey;
                        byte b3 = b;
                        ii5 ii5Var = this.f12849j;
                        qi5 qi5Var3 = (qi5) obj;
                        switch (b3) {
                            case 0:
                                qi5Var3.getClass();
                                zContainsKey = ii5Var.f14648m.containsKey(Integer.valueOf(qi5Var3.f28868j.f29492a));
                                break;
                            default:
                                qi5Var3.getClass();
                                zContainsKey = ii5Var.f14648m.containsKey(Integer.valueOf(qi5Var3.f28868j.f29492a));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }, (byte) 1));
                while (yu2Var2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((qi5) yu2Var2.next()).f28868j.f29492a), str2);
                }
                if (linkedHashMap.values().contains(str2)) {
                    this.f14649n.put(str2, g00Var2);
                }
            }
        }
        this.f14637b.mo240b();
        return xj7Var.f40405i;
    }

    /* JADX INFO: renamed from: p */
    public final void m5123p(bi5 bi5Var, boolean z, g00 g00Var) {
        ji5 ji5Var;
        Set set;
        bi5Var.getClass();
        g00 g00Var2 = this.f14641f;
        bi5 bi5Var2 = (bi5) g00Var2.last();
        if (!z14.m12812k(bi5Var2, bi5Var)) {
            StringBuilder sb = new StringBuilder("Attempted to pop ");
            sb.append(bi5Var.f2691j);
            qi5 qi5Var = bi5Var2.f2691j;
            sb.append(", which is not the top of the back stack (");
            sb.append(qi5Var);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        xb1.m12024D0(g00Var2);
        gi5 gi5Var = (gi5) this.f14656u.get(this.f14655t.m10724b(bi5Var2.f2691j.f28867i));
        boolean z2 = true;
        if ((gi5Var == null || (set = (Set) gi5Var.f11178f.f32186i.getValue()) == null || !set.contains(bi5Var2)) && !this.f14647l.containsKey(bi5Var2)) {
            z2 = false;
        }
        en4 en4Var = bi5Var2.f2697p.f7762j.f29073h;
        en4 en4Var2 = en4.f8025k;
        if (en4Var.compareTo(en4Var2) >= 0) {
            if (z) {
                bi5Var2.m1181a(en4Var2);
                g00Var.addFirst(new fi5(bi5Var2));
            }
            if (z2) {
                bi5Var2.m1181a(en4Var2);
            } else {
                bi5Var2.m1181a(en4.f8023i);
                m5126t(bi5Var2);
            }
        }
        if (z || z2 || (ji5Var = this.f14651p) == null) {
            return;
        }
        ok9 ok9Var = (ok9) ji5Var.f16275b.remove(bi5Var2.f2695n);
        if (ok9Var != null) {
            ok9Var.m8070a();
        }
    }

    /* JADX INFO: renamed from: r */
    public final ArrayList m5124r() {
        en4 en4Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f14656u.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            en4Var = en4.f8026l;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((gi5) it.next()).f11178f.f32186i.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                bi5 bi5Var = (bi5) obj;
                if (!arrayList.contains(bi5Var) && bi5Var.f2697p.f7763k.compareTo(en4Var) < 0) {
                    arrayList2.add(obj);
                }
            }
            xb1.m12045Y(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f14641f) {
            bi5 bi5Var2 = (bi5) obj2;
            if (!arrayList.contains(bi5Var2) && bi5Var2.f2697p.f7763k.compareTo(en4Var) >= 0) {
                arrayList3.add(obj2);
            }
        }
        xb1.m12045Y(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (!(((bi5) obj3).f2691j instanceof ti5)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m5125s(int i, Bundle bundle, ej5 ej5Var) {
        qi5 qi5VarM5115h;
        bi5 bi5Var;
        qi5 qi5Var;
        Bundle bundle2;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.f14648m;
        int i2 = 0;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        xb1.m12075z0(linkedHashMap.values(), new li4(str, (byte) 6));
        g00<fi5> g00Var = (g00) o99.m7876v(this.f14649n).remove(str);
        uu1 uu1Var = this.f14636a.f40372c;
        ArrayList arrayList = new ArrayList();
        bi5 bi5Var2 = (bi5) this.f14641f.m3880j();
        if (bi5Var2 == null || (qi5VarM5115h = bi5Var2.f2691j) == null) {
            qi5VarM5115h = m5115h();
        }
        if (g00Var != null) {
            for (fi5 fi5Var : g00Var) {
                y3a y3aVar = fi5Var.f9482a;
                y3a y3aVar2 = fi5Var.f9482a;
                qi5 qi5VarM5107d = m5107d(y3aVar.f41258b, qi5VarM5115h, null, true);
                if (qi5VarM5107d == null) {
                    int i3 = qi5.f28866m;
                    b85.m939h("Restore State failed: destination ", s85.m9668o(uu1Var, y3aVar2.f41258b), " cannot be found from the current destination ", qi5VarM5115h);
                    return false;
                }
                en4 en4VarM5116i = m5116i();
                ji5 ji5Var = this.f14651p;
                uu1Var.getClass();
                en4VarM5116i.getClass();
                Bundle bundle3 = (Bundle) y3aVar2.f41260d;
                if (bundle3 != null) {
                    Context context = uu1Var.f36134a;
                    bundle3.setClassLoader(context != null ? context.getClassLoader() : null);
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                arrayList.add(new bi5(uu1Var, qi5VarM5107d, bundle2, en4VarM5116i, ji5Var, (String) y3aVar2.f41259c, (Bundle) y3aVar2.f41261e));
                qi5VarM5115h = qi5VarM5107d;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (!(((bi5) obj).f2691j instanceof ti5)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            bi5 bi5Var3 = (bi5) obj2;
            List list = (List) xb1.m12068s0(arrayList2);
            if (z14.m12812k((list == null || (bi5Var = (bi5) xb1.m12067r0(list)) == null || (qi5Var = bi5Var.f2691j) == null) ? null : qi5Var.f28867i, bi5Var3.f2691j.f28867i)) {
                list.add(bi5Var3);
            } else {
                arrayList2.add(zl5.m13010J(bi5Var3));
            }
        }
        xj7 xj7Var = new xj7();
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            List list2 = (List) obj3;
            tj5 tj5VarM10724b = this.f14655t.m10724b(((bi5) xb1.m12058i0(list2)).f2691j.f28867i);
            ArrayList arrayList4 = arrayList;
            this.f14657v = new C0125d9(xj7Var, arrayList4, new ak7(), this, bundle, (byte) 11);
            tj5VarM10724b.mo7448d(list2, ej5Var);
            this.f14657v = null;
            arrayList = arrayList4;
        }
        return xj7Var.f40405i;
    }

    /* JADX INFO: renamed from: t */
    public final void m5126t(bi5 bi5Var) {
        bi5Var.getClass();
        bi5 bi5Var2 = (bi5) this.f14646k.remove(bi5Var);
        if (bi5Var2 != null) {
            LinkedHashMap linkedHashMap = this.f14647l;
            g90 g90Var = (g90) linkedHashMap.get(bi5Var2);
            Integer numValueOf = g90Var != null ? Integer.valueOf(g90Var.f10722a.decrementAndGet()) : null;
            if (numValueOf == null || numValueOf.intValue() != 0) {
                return;
            }
            gi5 gi5Var = (gi5) this.f14656u.get(this.f14655t.m10724b(bi5Var2.f2691j.f28867i));
            if (gi5Var != null) {
                gi5Var.m4107c(bi5Var2);
            }
            linkedHashMap.remove(bi5Var2);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m5127u() {
        g90 g90Var;
        Set set;
        ArrayList arrayListM12042V0 = xb1.m12042V0(this.f14641f);
        if (arrayListM12042V0.isEmpty()) {
            return;
        }
        ArrayList arrayListM13010J = zl5.m13010J(((bi5) xb1.m12067r0(arrayListM12042V0)).f2691j);
        ArrayList arrayList = new ArrayList();
        if (xb1.m12067r0(arrayListM13010J) instanceof m82) {
            Iterator it = xb1.m12028H0(arrayListM12042V0).iterator();
            while (it.hasNext()) {
                qi5 qi5Var = ((bi5) it.next()).f2691j;
                arrayList.add(qi5Var);
                if (!(qi5Var instanceof m82) && !(qi5Var instanceof ti5)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (bi5 bi5Var : xb1.m12028H0(arrayListM12042V0)) {
            en4 en4Var = bi5Var.f2697p.f7763k;
            qi5 qi5Var2 = bi5Var.f2691j;
            qi5 qi5Var3 = (qi5) xb1.m12060k0(arrayListM13010J);
            en4 en4Var2 = en4.f8026l;
            en4 en4Var3 = en4.f8027m;
            if (qi5Var3 != null && qi5Var3.f28868j.f29492a == qi5Var2.f28868j.f29492a) {
                if (en4Var != en4Var3) {
                    gi5 gi5Var = (gi5) this.f14656u.get(this.f14655t.m10724b(bi5Var.f2691j.f28867i));
                    if (z14.m12812k((gi5Var == null || (set = (Set) gi5Var.f11178f.f32186i.getValue()) == null) ? null : Boolean.valueOf(set.contains(bi5Var)), Boolean.TRUE) || ((g90Var = (g90) this.f14647l.get(bi5Var)) != null && g90Var.f10722a.get() == 0)) {
                        map.put(bi5Var, en4Var2);
                    } else {
                        map.put(bi5Var, en4Var3);
                    }
                }
                qi5 qi5Var4 = (qi5) xb1.m12060k0(arrayList);
                if (qi5Var4 != null && qi5Var4.f28868j.f29492a == qi5Var2.f28868j.f29492a) {
                    xb1.m12023C0(arrayList);
                }
                xb1.m12023C0(arrayListM13010J);
                ti5 ti5Var = qi5Var2.f28869k;
                if (ti5Var != null) {
                    arrayListM13010J.add(ti5Var);
                }
            } else if (arrayList.isEmpty() || qi5Var2.f28868j.f29492a != ((qi5) xb1.m12058i0(arrayList)).f28868j.f29492a) {
                bi5Var.m1181a(en4.f8025k);
            } else {
                qi5 qi5Var5 = (qi5) xb1.m12023C0(arrayList);
                if (en4Var == en4Var3) {
                    bi5Var.m1181a(en4Var2);
                } else if (en4Var != en4Var2) {
                    map.put(bi5Var, en4Var2);
                }
                ti5 ti5Var2 = qi5Var5.f28869k;
                if (ti5Var2 != null && !arrayList.contains(ti5Var2)) {
                    arrayList.add(ti5Var2);
                }
            }
        }
        int size = arrayListM12042V0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM12042V0.get(i);
            i++;
            bi5 bi5Var2 = (bi5) obj;
            en4 en4Var4 = (en4) map.get(bi5Var2);
            if (en4Var4 != null) {
                bi5Var2.m1181a(en4Var4);
            } else {
                bi5Var2.f2697p.m2932b();
            }
        }
    }
}
