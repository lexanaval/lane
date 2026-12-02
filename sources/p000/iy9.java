package p000;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iy9 implements xr5 {

    /* JADX INFO: renamed from: i */
    public final ic3 f15382i;

    /* JADX INFO: renamed from: j */
    public final char f15383j;

    /* JADX INFO: renamed from: k */
    public final C0590pw f15384k;

    /* JADX INFO: renamed from: l */
    public final long f15385l;

    /* JADX INFO: renamed from: m */
    public final long f15386m;

    /* JADX WARN: Multi-variable type inference failed */
    public iy9(ic3 ic3Var, int i, C0590pw c0590pw, long j, long j2) {
        this.f15382i = ic3Var;
        this.f15383j = i;
        this.f15384k = c0590pw;
        this.f15385l = j;
        this.f15386m = j2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x002f A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static uk1 m5330a(fy9 fy9Var, AbstractC0102a abstractC0102a, int i) {
        j3a j3aVar = abstractC0102a.f4827v;
        uk1 uk1Var = j3aVar == null ? null : j3aVar.f15667l;
        if (uk1Var != null && uk1Var.f35808j) {
            int[] iArr = uk1Var.f35810l;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = uk1Var.f35812n;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                    if (fy9Var.f10251o < uk1Var.f35811m) {
                        return uk1Var;
                    }
                } else if (fy9Var.f10251o < uk1Var.f35811m) {
                    return uk1Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (fy9Var.f10251o < uk1Var.f35811m) {
                        return uk1Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // p000.xr5
    /* JADX INFO: renamed from: e */
    public final void mo2695e(z3a z3aVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        ic3 ic3Var = this.f15382i;
        if (ic3Var.m4963e()) {
            dt7 dt7Var = (dt7) ct7.m2110o().f5083j;
            if (dt7Var == null || dt7Var.f6682j) {
                fy9 fy9Var = (fy9) ic3Var.f14277j.get(this.f15384k);
                if (fy9Var != null) {
                    AbstractC0102a abstractC0102a = fy9Var.f10241e;
                    if (abstractC0102a instanceof AbstractC0102a) {
                        long j3 = this.f15385l;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = abstractC0102a.f4821p;
                        if (dt7Var != null) {
                            z &= dt7Var.f6683k;
                            i = dt7Var.f6684l;
                            i3 = dt7Var.f6685m;
                            i2 = dt7Var.f6681i;
                            if (abstractC0102a.f4827v != null && !abstractC0102a.m1948m()) {
                                uk1 uk1VarM5330a = m5330a(fy9Var, abstractC0102a, this.f15383j);
                                if (uk1VarM5330a == null) {
                                    return;
                                }
                                boolean z2 = uk1VarM5330a.f35809k && j3 > 0;
                                i3 = uk1VarM5330a.f35811m;
                                z = z2;
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i7 = i;
                        int iElapsedRealtime = -1;
                        if (z3aVar.m12881i()) {
                            i5 = 0;
                        } else if (z3aVar.f42808d) {
                            i6 = -1;
                            i5 = 100;
                        } else {
                            Exception excM12878f = z3aVar.m12878f();
                            if (excM12878f instanceof C0442lw) {
                                Status status = ((C0442lw) excM12878f).f20456i;
                                i4 = status.f4791i;
                                ok1 ok1Var = status.f4794l;
                                if (ok1Var != null) {
                                    i5 = i4;
                                    i6 = ok1Var.f25698j;
                                }
                            } else {
                                i4 = 101;
                            }
                            i5 = i4;
                            i6 = -1;
                        }
                        if (z) {
                            long j4 = this.f15386m;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        jy9 jy9Var = new jy9(new ma5(this.f15383j, i5, i6, j, j2, null, null, s, iElapsedRealtime), i2, i7, i3);
                        gz9 gz9Var = ic3Var.f14280m;
                        gz9Var.sendMessage(gz9Var.obtainMessage(18, jy9Var));
                    }
                }
            }
        }
    }
}
