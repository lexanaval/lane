package p000;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xm9 {

    /* JADX INFO: renamed from: a */
    public final jn9 f40625a;

    /* JADX INFO: renamed from: b */
    public nz3[] f40626b;

    /* JADX INFO: renamed from: c */
    public final Rect[][] f40627c;

    /* JADX INFO: renamed from: d */
    public final Rect[][] f40628d;

    public xm9(jn9 jn9Var) {
        this.f40627c = new Rect[10][];
        this.f40628d = new Rect[10][];
        this.f40625a = jn9Var;
        mo11091c(jn9Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m12243a() {
        nz3[] nz3VarArr = this.f40626b;
        if (nz3VarArr != null) {
            nz3 nz3VarMo1826i = nz3VarArr[0];
            nz3 nz3VarMo1826i2 = nz3VarArr[1];
            jn9 jn9Var = this.f40625a;
            if (nz3VarMo1826i2 == null) {
                nz3VarMo1826i2 = jn9Var.f16496a.mo1826i(2);
            }
            if (nz3VarMo1826i == null) {
                nz3VarMo1826i = jn9Var.f16496a.mo1826i(1);
            }
            mo8783h(nz3.m7780a(nz3VarMo1826i, nz3VarMo1826i2));
            nz3 nz3Var = this.f40626b[bz4.m1396j(16)];
            if (nz3Var != null) {
                mo9330g(nz3Var);
            }
            nz3 nz3Var2 = this.f40626b[bz4.m1396j(32)];
            if (nz3Var2 != null) {
                mo9329e(nz3Var2);
            }
            nz3 nz3Var3 = this.f40626b[bz4.m1396j(64)];
            if (nz3Var3 != null) {
                mo9331i(nz3Var3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract jn9 mo8781b();

    /* JADX INFO: renamed from: c */
    public void mo11091c(jn9 jn9Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listMo3592f = jn9Var.f16496a.mo3592f(i);
            int iM1396j = bz4.m1396j(i);
            this.f40627c[iM1396j] = (Rect[]) listMo3592f.toArray(new Rect[listMo3592f.size()]);
            if (i != 8) {
                List<Rect> listMo3593g = jn9Var.f16496a.mo3593g(i);
                this.f40628d[iM1396j] = (Rect[]) listMo3593g.toArray(new Rect[listMo3593g.size()]);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo9905d(int i, nz3 nz3Var) {
        if (this.f40626b == null) {
            this.f40626b = new nz3[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.f40626b[bz4.m1396j(i2)] = nz3Var;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo8782f(nz3 nz3Var);

    /* JADX INFO: renamed from: h */
    public abstract void mo8783h(nz3 nz3Var);

    public xm9() {
        this(new jn9((jn9) null));
    }

    /* JADX INFO: renamed from: e */
    public void mo9329e(nz3 nz3Var) {
    }

    /* JADX INFO: renamed from: g */
    public void mo9330g(nz3 nz3Var) {
    }

    /* JADX INFO: renamed from: i */
    public void mo9331i(nz3 nz3Var) {
    }
}
