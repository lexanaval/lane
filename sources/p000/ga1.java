package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ga1 extends AbstractC0817w {

    /* JADX INFO: renamed from: S */
    public nt6 f10754S;

    /* JADX INFO: renamed from: T */
    public px3 f10755T;

    @Override // p000.xx3
    /* JADX INFO: renamed from: B */
    public final void mo3986B(C0950zl c0950zl, gt6 gt6Var) {
        ArrayList arrayList = (ArrayList) c0950zl.f43517k;
        m11228y1();
        if (this.f37866D && this.f37870H == null) {
            z93 z93Var = new z93(this);
            m5993n1(z93Var);
            this.f37870H = z93Var;
        }
        if (gt6Var != gt6.f11791j) {
            if (gt6Var == gt6.f11792k) {
                if (this.f10755T != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        px3 px3Var = (px3) arrayList.get(i);
                        if (px3Var.f28060i && px3Var != this.f10755T) {
                            m3987E1(true);
                            break;
                        }
                    }
                }
                if (z14.m12812k(this.f37871I, "recognized")) {
                    this.f37871I = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.f10755T == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (vv6.m11123i((px3) arrayList.get(i2))) {
                    px3 px3Var2 = (px3) arrayList.get(0);
                    px3Var2.f28060i = true;
                    this.f10755T = px3Var2;
                    if (this.f37866D) {
                        this.f37871I = "waiting";
                        m11226w1(px3Var2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            px3 px3Var3 = (px3) arrayList.get(i3);
            if (px3Var3.f28060i || !px3Var3.f28059h || px3Var3.f28055d) {
                float fMo7996f = ((zj9) z14.m12822v(this, oj1.f25537t)).mo7996f();
                int size4 = arrayList.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    px3 px3Var4 = (px3) arrayList.get(i4);
                    long j = px3Var4.f28054c;
                    px3 px3Var5 = this.f10755T;
                    px3Var5.getClass();
                    boolean z = Math.abs(nq5.m7692d(nq5.m7694f(j, px3Var5.f28054c))) > fMo7996f;
                    if (px3Var4.f28060i || z) {
                        m3987E1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((px3) arrayList.get(0)).f28060i = true;
        if (this.f37866D) {
            this.f37871I = "recognized";
            px3 px3Var6 = this.f10755T;
            px3Var6.getClass();
            m11225v1(px3Var6.f28054c, true);
            m11219C1();
        }
        this.f10755T = null;
    }

    /* JADX INFO: renamed from: E1 */
    public final void m3987E1(boolean z) {
        if (z) {
            this.f10755T = null;
        } else {
            this.f10754S = null;
        }
        m11224u1(z);
        this.f37871I = "idle";
    }

    @Override // p000.AbstractC0817w, p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        super.mo3598F(ft6Var, gt6Var, j);
        if (gt6Var != gt6.f11791j) {
            if (gt6Var == gt6.f11792k) {
                if (this.f10754S != null) {
                    List list = ft6Var.f9983a;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        nt6 nt6Var = (nt6) list.get(i);
                        if (nt6Var.m7709c() && nt6Var != this.f10754S) {
                            m3987E1(false);
                            break;
                        }
                    }
                }
                if (z14.m12812k(this.f37871I, "recognized")) {
                    this.f37871I = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.f10754S == null) {
            if (pq8.m8469e(ft6Var, true)) {
                nt6 nt6Var2 = (nt6) ft6Var.f9983a.get(0);
                nt6Var2.m7707a();
                this.f10754S = nt6Var2;
                if (this.f37866D) {
                    this.f37871I = "waiting";
                    m11227x1(nt6Var2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = ft6Var.f9983a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!cp4.m2038u((nt6) list2.get(i2))) {
                long jM11223t1 = m11223t1(j);
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    nt6 nt6Var3 = (nt6) list2.get(i3);
                    if (nt6Var3.m7709c() || cp4.m2001H(nt6Var3, j, jM11223t1)) {
                        m3987E1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((nt6) list2.get(0)).m7707a();
        if (this.f37866D) {
            this.f37871I = "recognized";
            nt6 nt6Var4 = this.f10754S;
            nt6Var4.getClass();
            m11225v1(nt6Var4.f24345c, false);
            m11219C1();
        }
        this.f10754S = null;
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        sk3 sk3Var;
        ee5 ee5Var = this.f37881y;
        if (ee5Var != null && (sk3Var = this.f37874L) != null) {
            ee5Var.m2886b(new tk3(sk3Var));
        }
        this.f37874L = null;
        m3987E1(false);
    }

    @Override // p000.xx3
    /* JADX INFO: renamed from: w0 */
    public final void mo3988w0() {
        m3987E1(true);
    }
}
