package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ig4 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f14531a;

    /* JADX INFO: renamed from: b */
    public int f14532b;

    /* JADX INFO: renamed from: c */
    public int f14533c;

    /* JADX INFO: renamed from: d */
    public int f14534d;

    /* JADX INFO: renamed from: e */
    public int f14535e;

    /* JADX INFO: renamed from: f */
    public int f14536f;

    /* JADX INFO: renamed from: g */
    public final Object f14537g;

    /* JADX INFO: renamed from: h */
    public final Object f14538h;

    /* JADX INFO: renamed from: i */
    public Object f14539i;

    public ig4(sf4 sf4Var) {
        this.f14537g = sf4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gg4(0, 0));
        this.f14531a = arrayList;
        this.f14535e = -1;
        this.f14538h = new ArrayList();
        this.f14539i = wn2.f38991i;
    }

    /* JADX INFO: renamed from: a */
    public static ig4 m5063a(ig4 ig4Var, int i, qr2 qr2Var, C0953zo c0953zo, int i2) {
        if ((i2 & 1) != 0) {
            i = ig4Var.f14532b;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            qr2Var = (qr2) ig4Var.f14538h;
        }
        qr2 qr2Var2 = qr2Var;
        if ((i2 & 4) != 0) {
            c0953zo = (C0953zo) ig4Var.f14539i;
        }
        C0953zo c0953zo2 = c0953zo;
        int i4 = ig4Var.f14533c;
        int i5 = ig4Var.f14534d;
        int i6 = ig4Var.f14535e;
        c0953zo2.getClass();
        return new ig4((ye7) ig4Var.f14537g, ig4Var.f14531a, i3, qr2Var2, c0953zo2, i4, i5, i6);
    }

    /* JADX INFO: renamed from: b */
    public final int m5064b() {
        return ((int) Math.sqrt((((double) m5067e()) * 1.0d) / ((double) this.f14536f))) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX INFO: renamed from: c */
    public final tf1 m5065c(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        List list;
        ArrayList arrayList = (ArrayList) this.f14538h;
        if (!((sf4) this.f14537g).f32203V) {
            int i5 = this.f14536f;
            int i6 = i * i5;
            int iM5067e = m5067e() - i6;
            if (i5 > iM5067e) {
                i5 = iM5067e;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            if (i5 == ((List) this.f14539i).size()) {
                list = (List) this.f14539i;
            } else {
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i7 = 0; i7 < i5; i7++) {
                    arrayList2.add(new pd3(ds7.m2487f(1)));
                }
                this.f14539i = arrayList2;
                list = arrayList2;
            }
            return new tf1(i6, list);
        }
        int iM5064b = i / m5064b();
        ArrayList arrayList3 = this.f14531a;
        int iMin = Math.min(iM5064b, arrayList3.size() - 1);
        int iM5064b2 = m5064b() * iMin;
        int iIntValue = ((gg4) arrayList3.get(iMin)).f11050a;
        int iM5069g = ((gg4) arrayList3.get(iMin)).f11051b;
        int i8 = this.f14532b;
        if (iM5064b2 <= i8 && i8 <= i) {
            iIntValue = this.f14533c;
            iM5069g = this.f14534d;
            iM5064b2 = i8;
        } else if (iMin == this.f14535e && (i2 = i - iM5064b2) < arrayList.size()) {
            iIntValue = ((Number) arrayList.get(i2)).intValue();
            iM5064b2 = i;
            iM5069g = 0;
        }
        if (iM5064b2 % m5064b() == 0) {
            int i9 = i - iM5064b2;
            z = 2 <= i9 && i9 < m5064b();
        }
        if (z) {
            this.f14535e = iMin;
            arrayList.clear();
        }
        if (iM5064b2 > i) {
            vy3.m11159c("currentLine (" + iM5064b2 + ") > lineIndex (" + i + ")");
        }
        while (iM5064b2 < i && iIntValue < m5067e()) {
            if (z) {
                arrayList.add(Integer.valueOf(iIntValue));
            }
            int i10 = 0;
            while (i10 < this.f14536f && iIntValue < m5067e()) {
                if (iM5069g == 0) {
                    i4 = iM5069g;
                    iM5069g = m5069g(iIntValue);
                } else {
                    i4 = 0;
                }
                i10 += iM5069g;
                if (i10 > this.f14536f) {
                    break;
                }
                iIntValue++;
                iM5069g = i4;
            }
            iM5064b2++;
            if (iM5064b2 % m5064b() == 0 && iIntValue < m5067e()) {
                if (arrayList3.size() != iM5064b2 / m5064b()) {
                    vy3.m11159c("invalid starting point");
                }
                arrayList3.add(new gg4(iIntValue, iM5069g));
            }
        }
        this.f14532b = i;
        this.f14533c = iIntValue;
        this.f14534d = iM5069g;
        ArrayList arrayList4 = new ArrayList();
        int i11 = 0;
        int i12 = iIntValue;
        while (i11 < this.f14536f && i12 < m5067e()) {
            if (iM5069g == 0) {
                int i13 = iM5069g;
                iM5069g = m5069g(i12);
                i3 = i13;
            } else {
                i3 = 0;
            }
            i11 += iM5069g;
            if (i11 > this.f14536f) {
                break;
            }
            i12++;
            arrayList4.add(new pd3(ds7.m2487f(iM5069g)));
            iM5069g = i3;
        }
        return new tf1(iIntValue, arrayList4);
    }

    /* JADX INFO: renamed from: d */
    public final int m5066d(int i) {
        int i2;
        if (m5067e() <= 0) {
            return 0;
        }
        if (i >= m5067e()) {
            vy3.m11157a("ItemIndex > total count");
        }
        if (!((sf4) this.f14537g).f32203V) {
            return i / this.f14536f;
        }
        ArrayList arrayList = this.f14531a;
        int size = arrayList.size();
        zl5.m13015O(arrayList.size(), size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int i5 = ((gg4) arrayList.get(i2)).f11050a - i;
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int iM5064b = m5064b() * i2;
        int i6 = ((gg4) arrayList.get(i2)).f11050a;
        if (i6 > i) {
            vy3.m11157a("currentItemIndex > itemIndex");
        }
        int i7 = 0;
        while (i6 < i) {
            int i8 = i6 + 1;
            int iM5069g = m5069g(i6);
            i7 += iM5069g;
            int i9 = this.f14536f;
            if (i7 >= i9) {
                iM5064b++;
                i7 = i7 == i9 ? 0 : iM5069g;
            }
            if (iM5064b % m5064b() == 0 && iM5064b / m5064b() >= arrayList.size()) {
                arrayList.add(new gg4(i8 - (i7 > 0 ? 1 : 0), 0));
            }
            i6 = i8;
        }
        return m5069g(i) + i7 > this.f14536f ? iM5064b + 1 : iM5064b;
    }

    /* JADX INFO: renamed from: e */
    public final int m5067e() {
        return ((sf4) this.f14537g).f32202U.f43516j;
    }

    /* JADX INFO: renamed from: f */
    public final dq7 m5068f(C0953zo c0953zo) {
        qr2 qr2Var = (qr2) this.f14538h;
        c0953zo.getClass();
        int i = this.f14532b;
        ArrayList arrayList = this.f14531a;
        if (i >= arrayList.size()) {
            fr2.m3619r("Check failed.");
            return null;
        }
        this.f14536f++;
        if (qr2Var != null) {
            lf7 lf7VarMo2118h = qr2Var.f29253b.mo2118h();
            mp3 mp3Var = (mp3) c0953zo.f43661b;
            lf7VarMo2118h.getClass();
            mp3Var.getClass();
            mp3 mp3Var2 = lf7VarMo2118h.f19693i.f15950h;
            if (mp3Var.f22591e != mp3Var2.f22591e || !z14.m12812k(mp3Var.f22590d, mp3Var2.f22590d)) {
                fr2.m3612k(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.f14536f != 1) {
                fr2.m3612k(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        ig4 ig4VarM5063a = m5063a(this, i2, null, c0953zo, 58);
        f14 f14Var = (f14) arrayList.get(i);
        dq7 dq7VarMo3275a = f14Var.mo3275a(ig4VarM5063a);
        if (dq7VarMo3275a == null) {
            throw new NullPointerException("interceptor " + f14Var + " returned null");
        }
        if (qr2Var == null || i2 >= arrayList.size() || ig4VarM5063a.f14536f == 1) {
            return dq7VarMo3275a;
        }
        fr2.m3612k(f14Var, " must call proceed() exactly once", "network interceptor ");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final int m5069g(int i) {
        hg4.f12764b = this.f14536f;
        s14 s14VarM12994e = ((sf4) this.f14537g).f32202U.m12994e(i);
        int i2 = i - s14VarM12994e.f31423a;
        return (int) ((pd3) ((pf4) s14VarM12994e.f31425c).f27228b.mo5o(hg4.f12763a, Integer.valueOf(i2))).f27136a;
    }

    public ig4(ye7 ye7Var, ArrayList arrayList, int i, qr2 qr2Var, C0953zo c0953zo, int i2, int i3, int i4) {
        c0953zo.getClass();
        this.f14537g = ye7Var;
        this.f14531a = arrayList;
        this.f14532b = i;
        this.f14538h = qr2Var;
        this.f14539i = c0953zo;
        this.f14533c = i2;
        this.f14534d = i3;
        this.f14535e = i4;
    }
}
