package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mm7 {

    /* JADX INFO: renamed from: a */
    public final yi4 f22476a;

    /* JADX INFO: renamed from: b */
    public final zo1 f22477b;

    /* JADX INFO: renamed from: c */
    public final float f22478c;

    /* JADX INFO: renamed from: d */
    public final float f22479d;

    /* JADX INFO: renamed from: e */
    public final float f22480e;

    /* JADX INFO: renamed from: f */
    public final float f22481f;

    /* JADX INFO: renamed from: g */
    public final j05 f22482g;

    /* JADX INFO: renamed from: h */
    public final ky5 f22483h;

    /* JADX INFO: renamed from: i */
    public final C0585pr f22484i;

    /* JADX INFO: renamed from: j */
    public final gy5 f22485j;

    /* JADX INFO: renamed from: k */
    public final hy5 f22486k;

    /* JADX INFO: renamed from: l */
    public xf8 f22487l;

    /* JADX INFO: renamed from: m */
    public xf8 f22488m;

    public mm7(List list, yi4 yi4Var, zo1 zo1Var, float f, float f2, float f3, float f4) {
        list.getClass();
        yi4Var.getClass();
        zo1Var.getClass();
        this.f22476a = yi4Var;
        this.f22477b = zo1Var;
        this.f22478c = f;
        this.f22479d = f2;
        this.f22480e = f3;
        this.f22481f = f4;
        this.f22482g = new j05(list);
        this.f22483h = i15.m4847q(null);
        this.f22484i = l14.m6454a(0.0f);
        this.f22485j = new gy5(0.0f);
        this.f22486k = new hy5(0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7239a(String str) {
        Object next;
        str.getClass();
        Iterator it = this.f22476a.m12646j().f30566l.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((si4) next).f32354k.equals(str));
        si4 si4Var = (si4) next;
        if (si4Var == null) {
            return false;
        }
        j05 j05Var = this.f22482g;
        if (j05Var.m5402g() != null || !j05Var.m5413s().contains(str)) {
            return false;
        }
        j05Var.f15464l = j05Var.m5413s();
        ((ky5) j05Var.f15463k).setValue(str);
        xf8 xf8Var = this.f22488m;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f22483h.setValue(null);
        this.f22485j.m4325i(si4Var.f32358o);
        this.f22486k.m4728i(si4Var.f32359p);
        this.f22487l = e65.m2776G(this.f22477b, null, null, new C0631r(this, str, null), 3);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m7240b() {
        xf8 xf8Var = this.f22487l;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        j05 j05Var = this.f22482g;
        if (j05Var.m5402g() == null) {
            return;
        }
        ((ky5) j05Var.f15462j).setValue((List) j05Var.f15464l);
        ((ky5) j05Var.f15463k).setValue(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX INFO: renamed from: c */
    public final wm7 m7241c() {
        wm7 wm7Var;
        j05 j05Var = this.f22482g;
        String strM5402g = j05Var.m5402g();
        if (strM5402g == null) {
            return null;
        }
        float fM7242d = m7242d(strM5402g);
        xf8 xf8Var = this.f22487l;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        String strM5402g2 = j05Var.m5402g();
        if (strM5402g2 != null) {
            int iIndexOf = j05Var.m5413s().indexOf(strM5402g2);
            int iIndexOf2 = ((List) j05Var.f15464l).indexOf(strM5402g2);
            ((ky5) j05Var.f15463k).setValue(null);
            j05Var.f15464l = j05Var.m5413s();
            if (iIndexOf < 0 || iIndexOf == iIndexOf2) {
                wm7Var = null;
            } else {
                wm7Var = new wm7(iIndexOf, strM5402g2);
            }
        } else {
            wm7Var = null;
        }
        this.f22488m = e65.m2776G(this.f22477b, null, cp1.f4897l, new cj5(this, fM7242d, strM5402g, (nn1) null), 1);
        return wm7Var;
    }

    /* JADX INFO: renamed from: d */
    public final float m7242d(String str) {
        Object next;
        str.getClass();
        if (!str.equals(this.f22482g.m5402g())) {
            if (str.equals((String) this.f22483h.getValue())) {
                return ((Number) this.f22484i.m8478e()).floatValue();
            }
            return 0.0f;
        }
        Iterator it = this.f22476a.m12646j().f30566l.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((si4) next).f32354k.equals(str));
        si4 si4Var = (si4) next;
        if (si4Var != null) {
            return this.f22485j.m4324h() - si4Var.f32358o;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: e */
    public final void m7243e() {
        Object next;
        int iIndexOf;
        si4 si4Var;
        j05 j05Var = this.f22482g;
        String strM5402g = j05Var.m5402g();
        if (strM5402g != null) {
            yi4 yi4Var = this.f22476a;
            ri4 ri4VarM12646j = yi4Var.m12646j();
            float f = ri4VarM12646j.f30567m + this.f22481f;
            float fM4727h = (this.f22486k.m4727h() / 2.0f) + this.f22485j.m4324h();
            if (fM4727h >= f) {
                f = fM4727h;
            }
            Iterator it = ri4VarM12646j.f30566l.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    si4Var = (si4) next;
                }
            } while (f >= si4Var.f32358o + si4Var.f32359p);
            si4 si4Var2 = (si4) next;
            if (si4Var2 != null) {
                int i = si4Var2.f32344a;
                Object obj = si4Var2.f32354k;
                if (obj.equals(strM5402g) || !z14.m12812k(xb1.m12061l0(i, j05Var.m5413s()), obj)) {
                    return;
                }
                int iM12644h = yi4Var.m12644h();
                int iM12645i = yi4Var.m12645i();
                String strM5402g2 = j05Var.m5402g();
                if (strM5402g2 == null || (iIndexOf = j05Var.m5413s().indexOf(strM5402g2)) < 0 || i < 0 || i >= j05Var.m5413s().size() || i == iIndexOf) {
                    return;
                }
                ArrayList arrayListM12042V0 = xb1.m12042V0(j05Var.m5413s());
                arrayListM12042V0.remove(iIndexOf);
                arrayListM12042V0.add(i, strM5402g2);
                ((ky5) j05Var.f15462j).setValue(arrayListM12042V0);
                yi4Var.m12648l(iM12644h, iM12645i);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7244f(List list) {
        xf8 xf8Var;
        list.getClass();
        j05 j05Var = this.f22482g;
        String strM5402g = j05Var.m5402g();
        if ((j05Var.m5402g() == null || !list.equals((List) j05Var.f15464l)) && !list.equals(j05Var.m5413s())) {
            ((ky5) j05Var.f15463k).setValue(null);
            j05Var.f15464l = list;
            ((ky5) j05Var.f15462j).setValue(list);
        }
        if (strM5402g == null || j05Var.m5402g() != null || (xf8Var = this.f22487l) == null) {
            return;
        }
        xf8Var.mo895i(null);
    }
}
