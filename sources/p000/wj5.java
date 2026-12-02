package p000;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wj5 extends cf5 {

    /* JADX INFO: renamed from: o */
    public final cf5 f38844o;

    /* JADX INFO: renamed from: p */
    public boolean f38845p;

    public wj5(long j, rd8 rd8Var, y73 y73Var, y73 y73Var2, cf5 cf5Var) {
        super(j, rd8Var, y73Var, y73Var2);
        this.f38844o = cf5Var;
        cf5Var.mo1708k();
    }

    @Override // p000.cf5, p000.nd8
    /* JADX INFO: renamed from: c */
    public final void mo1704c() {
        if (this.f23699c) {
            return;
        }
        super.mo1704c();
        if (this.f38845p) {
            return;
        }
        this.f38845p = true;
        this.f38844o.mo1709l();
    }

    @Override // p000.cf5
    /* JADX INFO: renamed from: w */
    public final yy4 mo1716w() {
        wj5 wj5Var;
        cf5 cf5Var = this.f38844o;
        if (cf5Var.f4182m || cf5Var.f23699c) {
            return new od8(this);
        }
        ye5 ye5Var = this.f4177h;
        long j = this.f23698b;
        HashMap mapM9766m = ye5Var != null ? sd8.m9766m(cf5Var.mo2857g(), this, this.f38844o.mo2855d()) : null;
        Object obj = sd8.f32154c;
        synchronized (obj) {
            sd8.m9775v(this);
            if (ye5Var == null || ye5Var.f41746d == 0) {
                wj5Var = this;
                wj5Var.m7468a();
            } else {
                wj5Var = this;
                yy4 yy4VarM1719z = wj5Var.m1719z(this.f38844o.mo2857g(), ye5Var, mapM9766m, this.f38844o.mo2855d());
                if (!yy4VarM1719z.equals(pd8.f27161d)) {
                    return yy4VarM1719z;
                }
                ye5 ye5VarMo1717x = wj5Var.f38844o.mo1717x();
                if (ye5VarMo1717x != null) {
                    ye5VarMo1717x.m12619j(ye5Var);
                } else {
                    wj5Var.f38844o.mo1701B(ye5Var);
                    wj5Var.f4177h = null;
                }
            }
            if (z14.m12821u(wj5Var.f38844o.mo2857g(), j) < 0) {
                wj5Var.f38844o.m1715v();
            }
            cf5 cf5Var2 = wj5Var.f38844o;
            cf5Var2.mo2858r(cf5Var2.mo2855d().m9251c(j).m9250a(wj5Var.f4179j));
            wj5Var.f38844o.m1700A(j);
            cf5 cf5Var3 = wj5Var.f38844o;
            int i = wj5Var.f23700d;
            wj5Var.f23700d = -1;
            if (i >= 0) {
                int[] iArr = cf5Var3.f4180k;
                iArr.getClass();
                int length = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                iArrCopyOf[length] = i;
                cf5Var3.f4180k = iArrCopyOf;
            } else {
                cf5Var3.getClass();
            }
            cf5 cf5Var4 = wj5Var.f38844o;
            rd8 rd8Var = wj5Var.f4179j;
            cf5Var4.getClass();
            synchronized (obj) {
                cf5Var4.f4179j = cf5Var4.f4179j.m9253g(rd8Var);
                cf5 cf5Var5 = wj5Var.f38844o;
                int[] iArr2 = wj5Var.f4180k;
                cf5Var5.getClass();
                if (iArr2.length != 0) {
                    int[] iArr3 = cf5Var5.f4180k;
                    if (iArr3.length != 0) {
                        int length2 = iArr3.length;
                        int length3 = iArr2.length;
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                        System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                        iArr2 = iArrCopyOf2;
                    }
                    cf5Var5.f4180k = iArr2;
                }
            }
            wj5Var.f4182m = true;
            if (!wj5Var.f38845p) {
                wj5Var.f38845p = true;
                wj5Var.f38844o.mo1709l();
            }
            return pd8.f27161d;
        }
    }
}
