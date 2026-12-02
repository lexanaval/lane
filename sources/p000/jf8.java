package p000;

import android.content.res.ColorStateList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jf8 implements Cloneable {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ boolean f16167i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ int[] f16168j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object[] f16169k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ int f16170l;

    public jf8(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.f16168j = new int[i5];
        this.f16169k = new Object[i5];
    }

    /* JADX INFO: renamed from: a */
    public final void m5690a(int i, ColorStateList colorStateList) {
        int i2 = this.f16170l;
        if (i2 != 0 && i <= this.f16168j[i2 - 1]) {
            m5693d(i, colorStateList);
            return;
        }
        if (this.f16167i && i2 >= this.f16168j.length) {
            j15.m5456l(this);
        }
        int i3 = this.f16170l;
        if (i3 >= this.f16168j.length) {
            int i4 = (i3 + 1) << 2;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            this.f16168j = Arrays.copyOf(this.f16168j, i7);
            this.f16169k = Arrays.copyOf(this.f16169k, i7);
        }
        this.f16168j[i3] = i;
        this.f16169k[i3] = colorStateList;
        this.f16170l = i3 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final jf8 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        jf8 jf8Var = (jf8) objClone;
        jf8Var.f16168j = (int[]) this.f16168j.clone();
        jf8Var.f16169k = (Object[]) this.f16169k.clone();
        return jf8Var;
    }

    /* JADX INFO: renamed from: c */
    public final int m5692c(int i) {
        if (this.f16167i) {
            j15.m5456l(this);
        }
        return this.f16168j[i];
    }

    /* JADX INFO: renamed from: d */
    public final void m5693d(int i, Object obj) {
        int iM5451g = j15.m5451g(this.f16170l, i, this.f16168j);
        if (iM5451g >= 0) {
            this.f16169k[iM5451g] = obj;
            return;
        }
        int i2 = ~iM5451g;
        int i3 = this.f16170l;
        if (i2 < i3) {
            Object[] objArr = this.f16169k;
            if (objArr[i2] == j15.f15530y) {
                this.f16168j[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f16167i && i3 >= this.f16168j.length) {
            j15.m5456l(this);
            i2 = ~j15.m5451g(this.f16170l, i, this.f16168j);
        }
        int i4 = this.f16170l;
        if (i4 >= this.f16168j.length) {
            int i5 = (i4 + 1) << 2;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.f16168j = Arrays.copyOf(this.f16168j, i8);
            this.f16169k = Arrays.copyOf(this.f16169k, i8);
        }
        int i9 = this.f16170l;
        if (i9 - i2 != 0) {
            int[] iArr = this.f16168j;
            int i10 = i2 + 1;
            r00.m9107q(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.f16169k;
            r00.m9109r(i10, i2, this.f16170l, objArr2, objArr2);
        }
        this.f16168j[i2] = i;
        this.f16169k[i2] = obj;
        this.f16170l++;
    }

    /* JADX INFO: renamed from: e */
    public final int m5694e() {
        if (this.f16167i) {
            j15.m5456l(this);
        }
        return this.f16170l;
    }

    /* JADX INFO: renamed from: f */
    public final Object m5695f(int i) {
        if (this.f16167i) {
            j15.m5456l(this);
        }
        Object[] objArr = this.f16169k;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (m5694e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f16170l * 28);
        sb.append('{');
        int i = this.f16170l;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(m5692c(i2));
            sb.append('=');
            Object objM5695f = m5695f(i2);
            if (objM5695f != this) {
                sb.append(objM5695f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
