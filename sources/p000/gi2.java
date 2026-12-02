package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gi2 {

    /* JADX INFO: renamed from: a */
    public final dj2 f11137a;

    /* JADX INFO: renamed from: b */
    public final wh2 f11138b;

    /* JADX INFO: renamed from: c */
    public final t07 f11139c;

    /* JADX INFO: renamed from: d */
    public final j07 f11140d;

    /* JADX INFO: renamed from: e */
    public final ci2 f11141e;

    /* JADX INFO: renamed from: f */
    public final List f11142f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f11143g;

    /* JADX INFO: renamed from: h */
    public final LinkedHashMap f11144h;

    /* JADX INFO: renamed from: i */
    public bh2 f11145i;

    /* JADX INFO: renamed from: j */
    public Long f11146j;

    /* JADX INFO: renamed from: k */
    public boolean f11147k;

    /* JADX INFO: renamed from: l */
    public boolean f11148l;

    /* JADX INFO: renamed from: m */
    public float f11149m;

    /* JADX INFO: renamed from: n */
    public float f11150n;

    /* JADX INFO: renamed from: o */
    public long f11151o;

    /* JADX INFO: renamed from: p */
    public long f11152p;

    /* JADX INFO: renamed from: q */
    public float f11153q;

    /* JADX INFO: renamed from: r */
    public boolean f11154r;

    /* JADX INFO: renamed from: s */
    public boolean f11155s;

    /* JADX WARN: Code duplicated, block: B:113:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
    public gi2(dj2 dj2Var, wh2 wh2Var, t07 t07Var, j07 j07Var) {
        Iterator it;
        v86 v86Var;
        w69 w69Var;
        Iterator it2;
        Object next;
        vh2 vh2Var;
        Object next2;
        ng2 ng2Var;
        String str;
        dj2Var.getClass();
        wh2Var.getClass();
        this.f11137a = dj2Var;
        this.f11138b = wh2Var;
        this.f11139c = t07Var;
        this.f11140d = j07Var;
        this.f11141e = j07Var.f15470d;
        this.f11142f = j07Var.f15474h;
        List list = j07Var.f15471e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String str2 = ((vh2) obj).f37080b;
            Object arrayList = linkedHashMap.get(str2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str2, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f11143g = linkedHashMap;
        List list2 = this.f11142f;
        int iM9521t = s05.m9521t(yb1.m12566V(list2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM9521t < 16 ? 16 : iM9521t);
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            bh2 bh2Var = (bh2) next3;
            ci2 ci2Var = this.f11141e;
            String str3 = bh2Var.f2641a;
            if (str3 == null || (w69Var = (w69) this.f11140d.f15472f.get(str3)) == null) {
                it = it3;
                v86Var = null;
            } else {
                vh2 vh2Var2 = bh2Var.f2644d;
                if (vh2Var2 == null || ((str = vh2Var2.f37083e) != null && !str.equals(w69Var.f38311g))) {
                    vh2Var2 = null;
                }
                List list3 = wn2.f38991i;
                if (vh2Var2 == null) {
                    List list4 = (List) this.f11143g.get(str3);
                    it2 = (list4 == null ? list3 : list4).iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!m4100a(w69Var, (vh2) next));
                    vh2Var = (vh2) next;
                } else {
                    vh2Var = m4100a(w69Var, vh2Var2) ? vh2Var2 : null;
                    if (vh2Var == null) {
                        List list5 = (List) this.f11143g.get(str3);
                        it2 = (list5 == null ? list3 : list5).iterator();
                        do {
                            if (it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!m4100a(w69Var, (vh2) next));
                        vh2Var = (vh2) next;
                    }
                }
                vh2Var2 = vh2Var != null ? vh2Var : vh2Var2;
                long jLongValue = 0;
                if (vh2Var2 != null && (l = vh2Var2.f37082d) != null) {
                    Long l = l.longValue() <= 0 ? null : l;
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                }
                long j = jLongValue;
                Iterator it4 = ci2Var.f4333a.f16292a.f32282l.iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!z14.m12812k(((vk2) next2).f37210a, str3));
                vk2 vk2Var = (vk2) next2;
                String str4 = w69Var.f38305a;
                q90 q90Var = w69Var.f38312h;
                u86 u86Var = new u86(vh2Var != null ? vh2Var.f37081c : null, bh2Var.f2643c - bh2Var.f2642b, 4);
                String str5 = w69Var.f38311g;
                Double d = w69Var.f38309e;
                Double d2 = w69Var.f38310f;
                String str6 = vk2Var != null ? vk2Var.f37211b : null;
                String str7 = str6 == null ? "" : str6;
                List list6 = vk2Var != null ? vk2Var.f37212c : null;
                list3 = list6 != null ? list6 : list3;
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    Iterator it6 = it3;
                    if2 if2Var = (if2) ci2Var.f4333a.f16297f.get((String) it5.next());
                    String str8 = if2Var != null ? if2Var.f14472b : null;
                    if (str8 != null) {
                        arrayList2.add(str8);
                    }
                    it3 = it6;
                }
                it = it3;
                v86Var = new v86(str4, str3, str7, xb1.m12066q0(arrayList2, ", ", null, null, null, 62), (vk2Var == null || (ng2Var = vk2Var.f37213d) == null) ? null : ng2Var.f23781b, null, j, d, d2, str5, q90Var, null, null, false, u86Var, 63520);
            }
            linkedHashMap2.put(next3, v86Var);
            it3 = it;
        }
        this.f11144h = linkedHashMap2;
        this.f11147k = true;
        this.f11150n = -1.0f;
        this.f11153q = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m4100a(w69 w69Var, vh2 vh2Var) {
        Long l = vh2Var.f37081c;
        String str = vh2Var.f37083e;
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        if (str == null || nl8.m7654p0(str) || !str.equals(w69Var.f38311g)) {
            return false;
        }
        if (0 > jLongValue) {
            return false;
        }
        Long l2 = vh2Var.f37082d;
        return jLongValue < (l2 != null ? l2.longValue() : 0L);
    }

    /* JADX INFO: renamed from: b */
    public final void m4101b() {
        if (!this.f11148l && !this.f11147k) {
            ai2 ai2Var = (ai2) this.f11138b;
            if (!ai2Var.f834d && ai2Var.f837g) {
                ai2Var.f837g = false;
                p86 p86Var = ai2Var.f835e;
                if (p86Var != null) {
                    ((wh5) p86Var).m11521f();
                }
            }
        }
        this.f11147k = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m4102c(iw1 iw1Var, pn1 pn1Var) throws Throwable {
        fi2 fi2Var;
        Throwable th;
        ck7 ck7Var;
        if (pn1Var instanceof fi2) {
            fi2Var = (fi2) pn1Var;
            int i = fi2Var.f9477o;
            if ((i & Integer.MIN_VALUE) != 0) {
                fi2Var.f9477o = i - Integer.MIN_VALUE;
            } else {
                fi2Var = new fi2(this, pn1Var);
            }
        } else {
            fi2Var = new fi2(this, pn1Var);
        }
        Object obj = fi2Var.f9475m;
        int i2 = fi2Var.f9477o;
        dc9 dc9Var = dc9.f5870a;
        wh2 wh2Var = this.f11138b;
        wn2 wn2Var = wn2.f38991i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (!this.f11148l && ((Boolean) this.f11137a.f6240b.mo37c(this.f11139c)).booleanValue()) {
                ck7 ck7Var2 = new ck7();
                ck7Var2.f4584i = wn2Var;
                ak7 ak7Var = new ak7();
                ak7Var.f987i = -1;
                try {
                    ex2 ex2VarM5373w = iz1.m5373w(iw1Var);
                    C0166ee c0166ee = new C0166ee((Object) this, (Object) ak7Var, (Object) ck7Var2, (byte) 6);
                    fi2Var.f9474l = ck7Var2;
                    fi2Var.f9477o = 1;
                    Object objMo418a = ex2VarM5373w.mo418a(c0166ee, fi2Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo418a == ap1Var) {
                        return ap1Var;
                    }
                    ck7Var = ck7Var2;
                    m4101b();
                    if (!this.f11148l) {
                        ((ai2) wh2Var).m315g(wn2Var);
                        return dc9Var;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ck7Var = ck7Var2;
                    m4101b();
                    if (!this.f11148l && !((Collection) ck7Var.f4584i).isEmpty()) {
                        ((ai2) wh2Var).m315g(wn2Var);
                    }
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var = fi2Var.f9474l;
            try {
                yy4.m12769w(obj);
                m4101b();
                if (!this.f11148l && !((Collection) ck7Var.f4584i).isEmpty()) {
                    ((ai2) wh2Var).m315g(wn2Var);
                    return dc9Var;
                }
            } catch (Throwable th3) {
                th = th3;
                m4101b();
                if (!this.f11148l) {
                    ((ai2) wh2Var).m315g(wn2Var);
                }
                throw th;
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m4103d(float f, boolean z) {
        this.f11149m = f;
        if (z) {
            f = 0.0f;
        }
        if (this.f11150n == f) {
            return;
        }
        ai2 ai2Var = (ai2) this.f11138b;
        if (!ai2Var.f834d && ai2Var.m313e() && Math.abs(f) <= Float.MAX_VALUE) {
            float fM7751j = nv4.m7751j(f, 0.0f, 1.0f);
            if (ai2Var.f839i != fM7751j) {
                ai2Var.f839i = fM7751j;
                p86 p86Var = ai2Var.f835e;
                if (p86Var != null) {
                    ((wh5) p86Var).m11525j(fM7751j);
                }
            }
        }
        this.f11150n = f;
    }

    /* JADX INFO: renamed from: e */
    public final void m4104e() {
        ai2 ai2Var = (ai2) this.f11138b;
        if (!ai2Var.f834d) {
            ai2Var.f837g = false;
            ai2Var.f836f = null;
            ai2Var.f840j = null;
            p86 p86Var = ai2Var.f835e;
            if (p86Var != null) {
                ((wh5) p86Var).m11526k(wn2.f38991i);
            }
            p86 p86Var2 = ai2Var.f835e;
            if (p86Var2 != null) {
                ((wh5) p86Var2).m11527l();
            }
        }
        this.f11145i = null;
        this.f11147k = true;
    }
}
