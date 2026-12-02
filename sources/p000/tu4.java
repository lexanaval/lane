package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tu4 implements Cloneable {

    /* JADX INFO: renamed from: i */
    public /* synthetic */ boolean f34691i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ long[] f34692j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object[] f34693k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ int f34694l;

    public tu4(int i) {
        if (i == 0) {
            this.f34692j = j15.f15521p;
            this.f34693k = j15.f15522q;
            return;
        }
        int i2 = i << 3;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.f34692j = new long[i5];
        this.f34693k = new Object[i5];
    }

    /* JADX INFO: renamed from: a */
    public final Object m10406a(long j) {
        Object obj;
        int iM5452h = j15.m5452h(this.f34692j, this.f34694l, j);
        if (iM5452h < 0 || (obj = this.f34693k[iM5452h]) == z14.f42698h) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public final long m10407b(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f34694l)) {
            fr2.m3618q(ov6.m8185m(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.f34691i) {
            long[] jArr = this.f34692j;
            Object[] objArr = this.f34693k;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != z14.f42698h) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f34691i = false;
            this.f34694l = i3;
        }
        return this.f34692j[i];
    }

    /* JADX INFO: renamed from: c */
    public final void m10408c(long j, Object obj) {
        Object obj2 = z14.f42698h;
        int iM5452h = j15.m5452h(this.f34692j, this.f34694l, j);
        if (iM5452h >= 0) {
            this.f34693k[iM5452h] = obj;
            return;
        }
        int i = ~iM5452h;
        int i2 = this.f34694l;
        if (i < i2) {
            Object[] objArr = this.f34693k;
            if (objArr[i] == obj2) {
                this.f34692j[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.f34691i) {
            long[] jArr = this.f34692j;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.f34693k;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.f34691i = false;
                this.f34694l = i3;
                i = ~j15.m5452h(this.f34692j, i3, j);
            }
        }
        int i5 = this.f34694l;
        if (i5 >= this.f34692j.length) {
            int i6 = (i5 + 1) << 3;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.f34692j = Arrays.copyOf(this.f34692j, i9);
            this.f34693k = Arrays.copyOf(this.f34693k, i9);
        }
        int i10 = this.f34694l;
        if (i10 - i != 0) {
            long[] jArr2 = this.f34692j;
            int i11 = i + 1;
            r00.m9115u(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.f34693k;
            r00.m9109r(i11, i, this.f34694l, objArr3, objArr3);
        }
        this.f34692j[i] = j;
        this.f34693k[i] = obj;
        this.f34694l++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        tu4 tu4Var = (tu4) objClone;
        tu4Var.f34692j = (long[]) this.f34692j.clone();
        tu4Var.f34693k = (Object[]) this.f34693k.clone();
        return tu4Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m10409d(long j) {
        int iM5452h = j15.m5452h(this.f34692j, this.f34694l, j);
        if (iM5452h >= 0) {
            Object[] objArr = this.f34693k;
            Object obj = objArr[iM5452h];
            Object obj2 = z14.f42698h;
            if (obj != obj2) {
                objArr[iM5452h] = obj2;
                this.f34691i = true;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m10410e() {
        if (this.f34691i) {
            int i = this.f34694l;
            long[] jArr = this.f34692j;
            Object[] objArr = this.f34693k;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != z14.f42698h) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.f34691i = false;
            this.f34694l = i2;
        }
        return this.f34694l;
    }

    /* JADX INFO: renamed from: f */
    public final Object m10411f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f34694l)) {
            fr2.m3618q(ov6.m8185m(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.f34691i) {
            long[] jArr = this.f34692j;
            Object[] objArr = this.f34693k;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != z14.f42698h) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f34691i = false;
            this.f34694l = i3;
        }
        return this.f34693k[i];
    }

    public final String toString() {
        if (m10410e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f34694l * 28);
        sb.append('{');
        int i = this.f34694l;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(m10407b(i2));
            sb.append('=');
            Object objM10411f = m10411f(i2);
            if (objM10411f != sb) {
                sb.append(objM10411f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ tu4() {
        this(10);
    }
}
