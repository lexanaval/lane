package p000;

import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gu8 implements jg8, sg8 {

    /* JADX INFO: renamed from: k */
    public zw8 f11836k;

    /* JADX INFO: renamed from: i */
    public final ky5 f11834i = new ky5(null, fu8.f10044f);

    /* JADX INFO: renamed from: j */
    public final ky5 f11835j = new ky5(null, eu8.f8416g);

    /* JADX INFO: renamed from: l */
    public du8 f11837l = new du8();

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f11837l;
    }

    /* JADX INFO: renamed from: e */
    public final sw8 m4300e(fu8 fu8Var, eu8 eu8Var) {
        ArrayList arrayList;
        at4 at4VarM1318a;
        vs8 vs8Var;
        lx8 lx8Var;
        Object objM8399g;
        vs8 vs8VarM8327d = fu8Var.f10045a.m8327d();
        List listM13034m = vs8VarM8327d.f37525i;
        zv8 zv8Var = vs8VarM8327d.f37526j;
        if (zv8Var != null) {
            mx8 mx8Var = zv8Var.f43993a;
            arrayList = new ArrayList();
            k04 k04Var = mx8Var.f22965b;
            if (k04Var.f17108d != k04Var.f17109e) {
                int i = 4;
                while (true) {
                    ge5 ge5Var = k04Var.f17106b;
                    if (i >= ge5Var.f10967b) {
                        break;
                    }
                    if (!C0823w5.m11365a0(ge5Var.m4052d(i)) && (objM8399g = k04Var.f17105a.m8399g(i / 4)) != null) {
                        long jM5927n = k04Var.m5927n(i);
                        int iM11367b0 = C0823w5.m11367b0(jM5927n);
                        if (iM11367b0 > mx8Var.f22966c) {
                            iM11367b0 -= mx8Var.m7361c();
                        }
                        int iM7361c = (int) (jM5927n & 2147483647L);
                        if (iM7361c > mx8Var.f22966c) {
                            iM7361c -= mx8Var.m7361c();
                        }
                        arrayList.add(new C0662rt(iM11367b0, iM7361c, objM8399g));
                    }
                    i += 4;
                }
            }
        } else {
            arrayList = null;
        }
        if ((listM13034m == null || listM13034m.isEmpty()) && (arrayList == null || arrayList.isEmpty())) {
            listM13034m = null;
        } else if (listM13034m == null || listM13034m.isEmpty()) {
            listM13034m = arrayList;
        } else if (arrayList != null && !arrayList.isEmpty()) {
            bp4 bp4VarM13037p = zl5.m13037p();
            bp4VarM13037p.addAll(listM13034m);
            bp4VarM13037p.addAll(arrayList);
            listM13034m = zl5.m13034m(bp4VarM13037p);
        }
        du8 du8Var = (du8) sd8.m9759f(this.f11837l);
        sw8 sw8Var = du8Var.f6725n;
        if (sw8Var != null && (vs8Var = du8Var.f6714c) != null && ul8.m10750N(vs8Var, vs8VarM8327d) && z14.m12812k(du8Var.f6715d, listM13034m) && z14.m12812k(du8Var.f6716e, vs8VarM8327d.f37529m) && du8Var.f6718g == fu8Var.f10047c && du8Var.f6719h == fu8Var.f10048d && du8Var.f6722k == eu8Var.f8418b && du8Var.f6720i == eu8Var.f8417a.mo184b() && du8Var.f6721j == eu8Var.f8417a.mo188k0() && nl1.m7597b(du8Var.f6724m, eu8Var.f8420d) && z14.m12812k(du8Var.f6723l, eu8Var.f8419c) && !sw8Var.f32983b.f9231a.m2319p()) {
            lx8 lx8Var2 = du8Var.f6717f;
            boolean zM7015d = lx8Var2 != null ? lx8Var2.m7015d(fu8Var.f10046b) : false;
            lx8 lx8Var3 = du8Var.f6717f;
            boolean z = lx8Var3 != null && (lx8Var3 == (lx8Var = fu8Var.f10046b) || lx8Var3.f20533a.m3498b(lx8Var.f20533a));
            if (zM7015d) {
                if (z) {
                    return sw8Var;
                }
                rw8 rw8Var = sw8Var.f32982a;
                return new sw8(new rw8(rw8Var.f31251a, fu8Var.f10046b, rw8Var.f31253c, rw8Var.f31254d, rw8Var.f31255e, rw8Var.f31256f, rw8Var.f31257g, rw8Var.f31258h, rw8Var.f31259i, rw8Var.f31260j), sw8Var.f32983b, sw8Var.f32984c);
            }
        }
        zw8 zw8Var = this.f11836k;
        if (zw8Var == null) {
            zw8Var = new zw8(eu8Var.f8419c, eu8Var.f8417a, eu8Var.f8418b, 1);
            this.f11836k = zw8Var;
        }
        zw8 zw8Var2 = zw8Var;
        boolean z2 = fu8Var.f10049e;
        lx8 lx8VarM7016e = fu8Var.f10046b;
        if (z2) {
            bt4 bt4Var = lx8VarM7016e.f20533a.f9326k;
            if (bt4Var == null || (at4VarM1318a = bt4Var.m1318a()) == null) {
                at4VarM1318a = i46.f13744a.m7926y().m1318a();
            }
            byte directionality = Build.VERSION.SDK_INT >= 28 ? Character.getDirectionality(Character.codePointAt(DecimalFormatSymbols.getInstance(at4VarM1318a.f1636a).getDigitStrings()[0], 0)) : Character.getDirectionality(DecimalFormatSymbols.getInstance(at4VarM1318a.f1636a).getZeroDigit());
            lx8VarM7016e = lx8VarM7016e.m7016e(new lx8(0L, 0L, null, null, null, 0L, null, null, 0, (directionality == 1 || directionality == 2) ? 2 : 1, 0L, null, 16711679));
        }
        sw8 sw8VarM13150b = zw8.m13150b(zw8Var2, new C0699st(vs8VarM8327d.f37527k.toString(), listM13034m == null ? wn2.f38991i : listM13034m), lx8VarM7016e, 0, fu8Var.f10048d, fu8Var.f10047c ? 1 : Integer.MAX_VALUE, eu8Var.f8420d, eu8Var.f8418b, eu8Var.f8417a, eu8Var.f8419c, 1060);
        if (!sw8VarM13150b.equals(sw8Var)) {
            nd8 nd8VarM9761h = sd8.m9761h();
            if (!nd8VarM9761h.mo2856f()) {
                du8 du8Var2 = this.f11837l;
                synchronized (sd8.f32154c) {
                    du8 du8Var3 = (du8) sd8.m9776w(du8Var2, this, nd8VarM9761h);
                    du8Var3.f6714c = vs8VarM8327d;
                    du8Var3.f6715d = listM13034m;
                    du8Var3.f6716e = vs8VarM8327d.f37529m;
                    du8Var3.f6718g = fu8Var.f10047c;
                    du8Var3.f6719h = fu8Var.f10048d;
                    du8Var3.f6717f = fu8Var.f10046b;
                    du8Var3.f6722k = eu8Var.f8418b;
                    du8Var3.f6720i = eu8Var.f8421e;
                    du8Var3.f6721j = eu8Var.f8422f;
                    du8Var3.f6724m = eu8Var.f8420d;
                    du8Var3.f6723l = eu8Var.f8419c;
                    du8Var3.f6725n = sw8VarM13150b;
                }
                sd8.m9765l(nd8VarM9761h, this);
                return sw8VarM13150b;
            }
        }
        return sw8VarM13150b;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: f */
    public final void mo2375f(ug8 ug8Var) {
        this.f11837l = (du8) ug8Var;
    }

    @Override // p000.jg8
    public final Object getValue() {
        eu8 eu8Var;
        fu8 fu8Var = (fu8) this.f11834i.getValue();
        if (fu8Var == null || (eu8Var = (eu8) this.f11835j.getValue()) == null) {
            return null;
        }
        return m4300e(fu8Var, eu8Var);
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: c */
    public final ug8 mo4299c(ug8 ug8Var, ug8 ug8Var2, ug8 ug8Var3) {
        return ug8Var3;
    }
}
