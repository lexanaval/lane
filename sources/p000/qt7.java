package p000;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qt7 {

    /* JADX INFO: renamed from: a */
    public final AbstractList f29327a;

    /* JADX INFO: renamed from: b */
    public final long f29328b;

    /* JADX INFO: renamed from: c */
    public final bp4 f29329c;

    /* JADX WARN: Code duplicated, block: B:24:0x0164  */
    /* JADX WARN: Code duplicated, block: B:26:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0172  */
    /* JADX WARN: Code duplicated, block: B:30:0x017b  */
    /* JADX WARN: Code duplicated, block: B:31:0x017f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0182  */
    /* JADX WARN: Code duplicated, block: B:34:0x0186  */
    /* JADX WARN: Code duplicated, block: B:35:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b3 A[LOOP:0: B:11:0x0132->B:39:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x01c9 A[EDGE_INSN: B:56:0x01c9->B:41:0x01c9 BREAK  A[LOOP:0: B:11:0x0132->B:39:0x01b3], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public qt7(AbstractList abstractList, long j) {
        ArrayList arrayListM13010J;
        ArrayList arrayListM13010J2;
        char c;
        char c2;
        char c3;
        char c4;
        nt1 nt1Var;
        nt1 nt1Var2;
        List list;
        int size;
        int i;
        nt1 nt1Var3;
        char c5;
        char c6;
        abstractList.getClass();
        this.f29327a = abstractList;
        this.f29328b = j;
        bp4 bp4VarM13037p = zl5.m13037p();
        char c7 = 5;
        char c8 = 4;
        char c9 = 3;
        char c10 = 2;
        if (abstractList.size() <= 0 || ((lt2) abstractList.get(0)).f20364a.size() != 3) {
            arrayListM13010J = null;
            arrayListM13010J2 = null;
        } else {
            nt1 nt1Var4 = (nt1) ((lt2) abstractList.get(0)).f20364a.get(1);
            float[] fArr = nt1Var4.f24338a;
            long jM12326a = xw2.m12326a((nt1Var4.m7703a() * 0.125f) + (fArr[4] * 0.375f) + (fArr[2] * 0.375f) + (fArr[0] * 0.125f), (nt1Var4.m7704b() * 0.125f) + (fArr[5] * 0.375f) + (fArr[3] * 0.375f) + (fArr[1] * 0.125f));
            float[] fArr2 = nt1Var4.f24338a;
            float f = fArr2[0];
            float f2 = fArr2[1];
            float f3 = fArr2[2] * 0.5f;
            float f4 = fArr2[3] * 0.5f;
            nt1 nt1VarM49c = a25.m49c(f, f2, f3 + (f * 0.5f), f4 + (f2 * 0.5f), (fArr2[4] * 0.25f) + (f * 0.25f) + f3, (fArr2[5] * 0.25f) + (f2 * 0.25f) + f4, xo4.m12284s(jM12326a), xo4.m12285t(jM12326a));
            nt1 nt1VarM49c2 = a25.m49c(xo4.m12284s(jM12326a), xo4.m12285t(jM12326a), (nt1Var4.m7703a() * 0.25f) + (fArr2[4] * 0.5f) + (fArr2[2] * 0.25f), (nt1Var4.m7704b() * 0.25f) + (fArr2[5] * 0.5f) + (fArr2[3] * 0.25f), (nt1Var4.m7703a() * 0.5f) + (fArr2[4] * 0.5f), (nt1Var4.m7704b() * 0.5f) + (fArr2[5] * 0.5f), nt1Var4.m7703a(), nt1Var4.m7704b());
            arrayListM13010J2 = zl5.m13010J(((lt2) abstractList.get(0)).f20364a.get(0), nt1VarM49c);
            arrayListM13010J = zl5.m13010J(nt1VarM49c2, ((lt2) abstractList.get(0)).f20364a.get(2));
        }
        int size2 = abstractList.size();
        if (size2 >= 0) {
            int i2 = 0;
            nt1Var = null;
            nt1Var2 = null;
            while (true) {
                if (i2 == 0 && arrayListM13010J != null) {
                    list = arrayListM13010J;
                } else if (i2 == this.f29327a.size()) {
                    c = c7;
                    if (arrayListM13010J2 != null) {
                        list = arrayListM13010J2;
                        size = list.size();
                        c2 = c8;
                        i = 0;
                        while (i < size) {
                            nt1Var3 = (nt1) list.get(i);
                            if (nt1Var3.m7706d()) {
                                c5 = c9;
                                if (nt1Var2 != null) {
                                    float[] fArr3 = nt1Var2.f24338a;
                                    c6 = c10;
                                    float[] fArrCopyOf = Arrays.copyOf(fArr3, fArr3.length);
                                    nt1 nt1Var5 = new nt1(fArrCopyOf);
                                    fArrCopyOf[6] = nt1Var3.m7703a();
                                    fArrCopyOf[7] = nt1Var3.m7704b();
                                    nt1Var2 = nt1Var5;
                                } else {
                                    c6 = c10;
                                }
                            } else {
                                if (nt1Var2 != null) {
                                    bp4VarM13037p.add(nt1Var2);
                                }
                                c5 = c9;
                                c6 = c10;
                                if (nt1Var == null) {
                                    nt1Var = nt1Var3;
                                    nt1Var2 = nt1Var;
                                } else {
                                    nt1Var2 = nt1Var3;
                                }
                            }
                            i++;
                            c9 = c5;
                            c10 = c6;
                        }
                        c3 = c9;
                        c4 = c10;
                        if (i2 != size2) {
                            break;
                        }
                        i2++;
                        c7 = c;
                        c8 = c2;
                        c9 = c3;
                        c10 = c4;
                    } else {
                        c2 = c8;
                        c3 = c9;
                        c4 = c10;
                        break;
                    }
                } else {
                    list = ((lt2) this.f29327a.get(i2)).f20364a;
                }
                c = c7;
                size = list.size();
                c2 = c8;
                i = 0;
                while (i < size) {
                    nt1Var3 = (nt1) list.get(i);
                    if (nt1Var3.m7706d()) {
                        if (nt1Var2 != null) {
                            bp4VarM13037p.add(nt1Var2);
                        }
                        c5 = c9;
                        c6 = c10;
                        if (nt1Var == null) {
                            nt1Var = nt1Var3;
                            nt1Var2 = nt1Var;
                        } else {
                            nt1Var2 = nt1Var3;
                        }
                    } else {
                        c5 = c9;
                        if (nt1Var2 != null) {
                            float[] fArr4 = nt1Var2.f24338a;
                            c6 = c10;
                            float[] fArrCopyOf2 = Arrays.copyOf(fArr4, fArr4.length);
                            nt1 nt1Var6 = new nt1(fArrCopyOf2);
                            fArrCopyOf2[6] = nt1Var3.m7703a();
                            fArrCopyOf2[7] = nt1Var3.m7704b();
                            nt1Var2 = nt1Var6;
                        } else {
                            c6 = c10;
                        }
                    }
                    i++;
                    c9 = c5;
                    c10 = c6;
                }
                c3 = c9;
                c4 = c10;
                if (i2 != size2) {
                    break;
                    break;
                }
                i2++;
                c7 = c;
                c8 = c2;
                c9 = c3;
                c10 = c4;
            }
        } else {
            c = 5;
            c2 = 4;
            c3 = 3;
            c4 = 2;
            nt1Var = null;
            nt1Var2 = null;
        }
        if (nt1Var2 == null || nt1Var == null) {
            bp4VarM13037p.add(a25.m49c(xo4.m12284s(this.f29328b), xo4.m12285t(this.f29328b), xo4.m12284s(this.f29328b), xo4.m12285t(this.f29328b), xo4.m12284s(this.f29328b), xo4.m12285t(this.f29328b), xo4.m12284s(this.f29328b), xo4.m12285t(this.f29328b)));
        } else {
            float[] fArr5 = nt1Var2.f24338a;
            float f5 = fArr5[0];
            float f6 = fArr5[1];
            float f7 = fArr5[c4];
            float f8 = fArr5[c3];
            float f9 = fArr5[c2];
            float f10 = fArr5[c];
            float[] fArr6 = nt1Var.f24338a;
            bp4VarM13037p.add(a25.m49c(f5, f6, f7, f8, f9, f10, fArr6[0], fArr6[1]));
        }
        bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
        this.f29329c = bp4VarM13034m;
        Object obj = bp4VarM13034m.get(bp4VarM13034m.mo526a() - 1);
        int iMo526a = bp4VarM13034m.mo526a();
        int i3 = 0;
        while (i3 < iMo526a) {
            nt1 nt1Var7 = (nt1) this.f29329c.get(i3);
            nt1 nt1Var8 = (nt1) obj;
            if (Math.abs(nt1Var7.f24338a[0] - nt1Var8.m7703a()) > 1.0E-4f || Math.abs(nt1Var7.f24338a[1] - nt1Var8.m7704b()) > 1.0E-4f) {
                fr2.m3618q("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
                throw null;
            }
            i3++;
            obj = nt1Var7;
        }
    }

    /* JADX INFO: renamed from: a */
    public final qt7 m8935a() {
        char c;
        char c2;
        char c3;
        char c4;
        char c5 = 4;
        float[] fArr = new float[4];
        bp4 bp4Var = this.f29329c;
        int iMo526a = bp4Var.mo526a();
        float fMax = Float.MIN_VALUE;
        char c6 = 0;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        int i = 0;
        float fMax2 = Float.MIN_VALUE;
        while (i < iMo526a) {
            nt1 nt1Var = (nt1) bp4Var.get(i);
            nt1Var.getClass();
            boolean zM7706d = nt1Var.m7706d();
            char c7 = c5;
            float[] fArr2 = nt1Var.f24338a;
            if (zM7706d) {
                fArr[c6] = fArr2[c6];
                fArr[1] = fArr2[1];
                fArr[2] = fArr2[c6];
                fArr[3] = fArr2[1];
                c = c6;
                c2 = 2;
                c3 = 1;
                c4 = 3;
            } else {
                c = c6;
                float fMin3 = Math.min(fArr2[c6], nt1Var.m7703a());
                c2 = 2;
                float fMin4 = Math.min(fArr2[1], nt1Var.m7704b());
                c3 = 1;
                float fMax3 = Math.max(fArr2[c], nt1Var.m7703a());
                float fMax4 = Math.max(fArr2[1], nt1Var.m7704b());
                c4 = 3;
                fArr[c] = Math.min(fMin3, Math.min(fArr2[2], fArr2[c7]));
                fArr[1] = Math.min(fMin4, Math.min(fArr2[3], fArr2[5]));
                fArr[2] = Math.max(fMax3, Math.max(fArr2[2], fArr2[c7]));
                fArr[3] = Math.max(fMax4, Math.max(fArr2[3], fArr2[5]));
            }
            fMin = Math.min(fMin, fArr[c]);
            fMin2 = Math.min(fMin2, fArr[c3]);
            fMax = Math.max(fMax, fArr[c2]);
            fMax2 = Math.max(fMax2, fArr[c4]);
            i++;
            c5 = c7;
            c6 = c;
        }
        char c8 = c6;
        fArr[c8] = fMin;
        fArr[1] = fMin2;
        fArr[2] = fMax;
        fArr[3] = fMax2;
        float f = fMax - fMin;
        float f2 = fMax2 - fMin2;
        float fMax5 = Math.max(f, f2);
        return m8936b(new pt7(((fMax5 - f) / 2.0f) - fArr[c8], fMax5, ((fMax5 - f2) / 2.0f) - fArr[1]));
    }

    /* JADX INFO: renamed from: b */
    public final qt7 m8936b(et6 et6Var) {
        long j = this.f29328b;
        long jMo3165c = et6Var.mo3165c(xo4.m12284s(j), xo4.m12285t(j));
        long jM12326a = xw2.m12326a(Float.intBitsToFloat((int) (jMo3165c >> 32)), Float.intBitsToFloat((int) (jMo3165c & 4294967295L)));
        bp4 bp4VarM13037p = zl5.m13037p();
        AbstractList abstractList = this.f29327a;
        int size = abstractList.size();
        for (int i = 0; i < size; i++) {
            bp4VarM13037p.add(((lt2) abstractList.get(i)).mo5269a(et6Var));
        }
        return new qt7(zl5.m13034m(bp4VarM13037p), jM12326a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt7)) {
            return false;
        }
        return this.f29327a.equals(((qt7) obj).f29327a);
    }

    public final int hashCode() {
        return this.f29327a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[RoundedPolygon. Cubics = ");
        sb.append(xb1.m12066q0(this.f29329c, null, null, null, null, 63));
        sb.append(" || Features = ");
        sb.append(xb1.m12066q0(this.f29327a, null, null, null, null, 63));
        sb.append(" || Center = (");
        long j = this.f29328b;
        sb.append(xo4.m12284s(j));
        sb.append(", ");
        sb.append(xo4.m12285t(j));
        sb.append(")]");
        return sb.toString();
    }
}
