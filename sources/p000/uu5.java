package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uu5 extends qp4 {

    /* JADX INFO: renamed from: f */
    public int f36145f;

    /* JADX INFO: renamed from: h */
    public int f36147h;

    /* JADX INFO: renamed from: j */
    public int f36149j;

    /* JADX INFO: renamed from: e */
    public su5[] f36144e = new su5[16];

    /* JADX INFO: renamed from: g */
    public int[] f36146g = new int[16];

    /* JADX INFO: renamed from: i */
    public Object[] f36148i = new Object[16];

    /* JADX INFO: renamed from: K */
    public final void m10806K() {
        this.f36145f = 0;
        this.f36147h = 0;
        Arrays.fill(this.f36148i, 0, this.f36149j, (Object) null);
        this.f36149j = 0;
    }

    /* JADX INFO: renamed from: L */
    public final void m10807L(InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        if (this.f36145f != 0) {
            ob1 ob1Var = new ob1(this);
            uu5 uu5Var = (uu5) ob1Var.f25134e;
            while (true) {
                su5 su5Var = uu5Var.f36144e[ob1Var.f25131b];
                e93 e93VarMo627b = su5Var.mo627b(ob1Var);
                InterfaceC0445lz interfaceC0445lz2 = interfaceC0445lz;
                jc8 jc8Var2 = jc8Var;
                xl7 xl7Var2 = xl7Var;
                tu5 tu5Var2 = tu5Var;
                try {
                    su5Var.mo626a(ob1Var, interfaceC0445lz2, jc8Var2, xl7Var2, tu5Var2);
                    int i = ob1Var.f25131b;
                    int i2 = uu5Var.f36145f;
                    if (i >= i2) {
                        break;
                    }
                    su5 su5Var2 = uu5Var.f36144e[i];
                    ob1Var.f25132c += su5Var2.f32892a;
                    ob1Var.f25133d += su5Var2.f32893b;
                    int i3 = i + 1;
                    ob1Var.f25131b = i3;
                    if (i3 >= i2) {
                        break;
                    }
                    interfaceC0445lz = interfaceC0445lz2;
                    jc8Var = jc8Var2;
                    xl7Var = xl7Var2;
                    tu5Var = tu5Var2;
                } catch (Throwable th) {
                    if (tu5Var2 == null) {
                        throw th;
                    }
                    r00.m9112s0(th, new qw4((Object) e93VarMo627b, (Object) jc8Var2, (Object) tu5Var2, (byte) 4));
                    throw th;
                }
            }
        }
        m10806K();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m10808M() {
        return this.f36145f == 0;
    }

    /* JADX INFO: renamed from: N */
    public final void m10809N(su5 su5Var) {
        int i = this.f36145f;
        su5[] su5VarArr = this.f36144e;
        if (i == su5VarArr.length) {
            su5[] su5VarArr2 = new su5[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(su5VarArr, 0, su5VarArr2, 0, i);
            this.f36144e = su5VarArr2;
        }
        int i2 = this.f36147h;
        int i3 = su5Var.f32892a;
        int i4 = su5Var.f32893b;
        int i5 = i2 + i3;
        int[] iArr = this.f36146g;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            r00.m9107q(0, 0, length, iArr, iArr2);
            this.f36146g = iArr2;
        }
        int i7 = this.f36149j + i4;
        Object[] objArr = this.f36148i;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f36148i = objArr2;
        }
        su5[] su5VarArr3 = this.f36144e;
        int i9 = this.f36145f;
        this.f36145f = i9 + 1;
        su5VarArr3[i9] = su5Var;
        this.f36147h += su5Var.f32892a;
        this.f36149j += i4;
    }
}
