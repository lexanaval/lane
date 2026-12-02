package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eh4 {

    /* JADX INFO: renamed from: b */
    public nl1 f7681b;

    /* JADX INFO: renamed from: c */
    public int f7682c;

    /* JADX INFO: renamed from: d */
    public int f7683d;

    /* JADX INFO: renamed from: f */
    public int f7685f;

    /* JADX INFO: renamed from: g */
    public int f7686g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ gh4 f7687h;

    /* JADX INFO: renamed from: a */
    public ch4[] f7680a = e72.f7257j;

    /* JADX INFO: renamed from: e */
    public int f7684e = 1;

    public eh4(gh4 gh4Var) {
        this.f7687h = gh4Var;
    }

    /* JADX INFO: renamed from: b */
    public static void m2895b(eh4 eh4Var, oh4 oh4Var, zo1 zo1Var, ad3 ad3Var, int i, int i2, boolean z) {
        eh4Var.f7687h.getClass();
        long jMo2395g = oh4Var.mo2395g(0);
        eh4Var.m2896a(oh4Var, zo1Var, ad3Var, i, i2, (int) (!z ? jMo2395g & 4294967295L : jMo2395g >> 32));
    }

    /* JADX INFO: renamed from: a */
    public final void m2896a(oh4 oh4Var, zo1 zo1Var, ad3 ad3Var, int i, int i2, int i3) {
        ch4[] ch4VarArr;
        ch4[] ch4VarArr2 = this.f7680a;
        int length = ch4VarArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                this.f7685f = i;
                this.f7686g = i2;
                break;
            } else {
                ch4 ch4Var = ch4VarArr2[i4];
                if (ch4Var != null && ch4Var.f4298g) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        int size = oh4Var.mo2393e().size();
        int length2 = this.f7680a.length;
        while (true) {
            ch4VarArr = this.f7680a;
            if (size >= length2) {
                break;
            }
            ch4 ch4Var2 = ch4VarArr[size];
            if (ch4Var2 != null) {
                ch4Var2.m1733c();
            }
            size++;
        }
        if (ch4VarArr.length != oh4Var.mo2393e().size()) {
            this.f7680a = (ch4[]) Arrays.copyOf(this.f7680a, oh4Var.mo2393e().size());
        }
        this.f7681b = new nl1(oh4Var.mo2392d());
        this.f7682c = i3;
        this.f7683d = oh4Var.mo2396h();
        this.f7684e = oh4Var.mo2390b();
        int size2 = oh4Var.mo2393e().size();
        for (int i5 = 0; i5 < size2; i5++) {
            Object objMo31y = ((l36) oh4Var.mo2393e().get(i5)).mo31y();
            rg4 rg4Var = objMo31y instanceof rg4 ? (rg4) objMo31y : null;
            ch4[] ch4VarArr3 = this.f7680a;
            if (rg4Var == null) {
                ch4 ch4Var3 = ch4VarArr3[i5];
                if (ch4Var3 != null) {
                    ch4Var3.m1733c();
                }
                this.f7680a[i5] = null;
            } else {
                ch4 ch4Var4 = ch4VarArr3[i5];
                if (ch4Var4 == null) {
                    ch4Var4 = new ch4(zo1Var, ad3Var, new xh2(this.f7687h, (byte) 21));
                    this.f7680a[i5] = ch4Var4;
                }
                ch4Var4.f4295d = rg4Var.f30450w;
                ch4Var4.f4296e = rg4Var.f30451x;
                ch4Var4.f4297f = rg4Var.f30452y;
            }
        }
    }
}
