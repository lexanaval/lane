package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qi0 extends nb5 implements ke4, kd2, f38, qt6, qb5, my5, zd4, sb3, bz2, pz2, sz2, aw5, n11 {

    /* JADX INFO: renamed from: w */
    public mb5 f28843w;

    /* JADX INFO: renamed from: x */
    public pi0 f28844x;

    /* JADX INFO: renamed from: y */
    public HashSet f28845y;

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        ve4Var.m11009a();
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        s58 s58Var = ((tt6) mb5Var).f34655l;
        tt6 tt6Var = (tt6) s58Var.f31638m;
        List list = ft6Var.f9983a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            nt6 nt6Var = (nt6) list.get(i);
            if (cp4.m2037t(nt6Var) || cp4.m2039v(nt6Var)) {
                z = false;
                break;
            }
            i++;
        }
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                z2 = true;
                break;
            } else {
                if (((nt6) list.get(i2)).m7709c()) {
                    z2 = false;
                    break;
                }
                i2++;
            }
        }
        if (tt6Var.f34654k) {
            z3 = true;
            break;
        }
        int size3 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 < size3) {
                nt6 nt6Var2 = (nt6) list.get(i3);
                if (!cp4.m2037t(nt6Var2) && !cp4.m2039v(nt6Var2)) {
                    i3++;
                }
            } else if (!z2) {
                z3 = false;
                break;
            }
            z3 = true;
            break;
        }
        st6 st6Var = (st6) s58Var.f31636k;
        st6 st6Var2 = st6.f32853k;
        gt6 gt6Var2 = gt6.f11792k;
        if (st6Var != st6Var2) {
            if (gt6Var == gt6.f11790i && z3) {
                s58Var.f31637l = ft6Var;
                s58Var.m9632z(ft6Var, !z || tt6Var.f34654k);
            }
            if (gt6Var == gt6.f11791j && z && ft6Var == ((ft6) s58Var.f31637l) && tt6Var.f34654k) {
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((nt6) list.get(i4)).m7707a();
                }
            }
            if (gt6Var == gt6Var2 && !z3 && ft6Var != ((ft6) s58Var.f31637l)) {
                s58Var.m9632z(ft6Var, true);
            }
        }
        if (gt6Var == gt6Var2) {
            int size5 = list.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    s58Var.f31636k = st6.f32851i;
                    ((tt6) s58Var.f31638m).f34654k = false;
                    s58Var.f31637l = null;
                    break;
                } else if (!cp4.m2039v((nt6) list.get(i5))) {
                    break;
                } else {
                    i5++;
                }
            }
            if (ft6Var == ((ft6) s58Var.f31637l) && z) {
                int size6 = list.size();
                for (int i6 = 0; i6 < size6; i6++) {
                    if (((nt6) list.get(i6)).m7709c()) {
                        if (tt6Var.f34654k) {
                            break;
                        }
                        s58Var.m9617a0(ft6Var);
                        return;
                    }
                }
                int size7 = list.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    ((nt6) list.get(i7)).m7707a();
                }
            }
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        return ((ie4) mb5Var).mo5043e(new g24(xu4Var, xu4Var.getLayoutDirection()), new a12(o15Var, y15.f41174i, z15.f42706i, (byte) 1), ol1.m8072b(0, 0, 0, i, 7)).mo277b();
    }

    @Override // p000.pz2
    /* JADX INFO: renamed from: M */
    public final void mo736M(nz2 nz2Var) {
        mb5 mb5Var = this.f28843w;
        sy3.m9965b("applyFocusProperties called on wrong node");
        mb5Var.getClass();
        throw new ClassCastException();
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: M0 */
    public final boolean mo5244M0() {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        ((tt6) mb5Var).f34655l.getClass();
        return true;
    }

    @Override // p000.bz2
    /* JADX INFO: renamed from: P */
    public final void mo1384P(uz2 uz2Var) {
        mb5 mb5Var = this.f28843w;
        sy3.m9965b("onFocusEvent called on wrong node");
        mb5Var.getClass();
        throw new ClassCastException();
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        s58 s58Var = ((tt6) mb5Var).f34655l;
        st6 st6Var = (st6) s58Var.f31636k;
        tt6 tt6Var = (tt6) s58Var.f31638m;
        if (st6Var == st6.f32852j) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            ((C0955zq) tt6Var.m10401a()).mo37c(motionEventObtain);
            motionEventObtain.recycle();
            s58Var.f31636k = st6.f32851i;
            tt6Var.f34654k = false;
            s58Var.f31637l = null;
        }
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        c38 c38VarMo2213V0 = ((d38) mb5Var).mo2213V0();
        o38Var.getClass();
        c38 c38Var = (c38) o38Var;
        xe5 xe5Var = c38Var.f3627i;
        if (c38VarMo2213V0.f3629k) {
            c38Var.f3629k = true;
        }
        if (c38VarMo2213V0.f3630l) {
            c38Var.f3630l = true;
        }
        xe5 xe5Var2 = c38VarMo2213V0.f3627i;
        Object[] objArr = xe5Var2.f40201b;
        Object[] objArr2 = xe5Var2.f40202c;
        long[] jArr = xe5Var2.f40200a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        n38 n38Var = (n38) obj;
                        if (!xe5Var.m12111b(n38Var)) {
                            xe5Var.m12122m(n38Var, obj2);
                        } else if (obj2 instanceof C0191f2) {
                            Object objM12116g = xe5Var.m12116g(n38Var);
                            objM12116g.getClass();
                            C0191f2 c0191f2 = (C0191f2) objM12116g;
                            String str = c0191f2.f8731a;
                            if (str == null) {
                                str = ((C0191f2) obj2).f8731a;
                            }
                            i83 i83Var = c0191f2.f8732b;
                            if (i83Var == null) {
                                i83Var = ((C0191f2) obj2).f8732b;
                            }
                            xe5Var.m12122m(n38Var, new C0191f2(str, i83Var));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: X */
    public final void mo6188X() {
        x11.m11768C(this);
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: Z */
    public final void mo8719Z() {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        ((tt6) mb5Var).f34655l.getClass();
    }

    @Override // p000.n11
    /* JADX INFO: renamed from: b */
    public final e42 mo4497b() {
        return C0823w5.m11355R(this).f33821G;
    }

    @Override // p000.my5
    /* JADX INFO: renamed from: c */
    public final Object mo4048c(e42 e42Var, Object obj) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        return ((ly5) mb5Var).mo3204c(e42Var, obj);
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        return ((ie4) mb5Var).mo5043e(u15Var, o15Var, j);
    }

    @Override // p000.j32, p000.qt6
    /* JADX INFO: renamed from: f */
    public final void mo3601f() {
        if (this.f28843w instanceof tt6) {
            mo3599R();
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        m8720n1(true);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        m8721o1();
    }

    @Override // p000.n11
    public final ce4 getLayoutDirection() {
        return C0823w5.m11355R(this).f33822H;
    }

    @Override // p000.n11
    /* JADX INFO: renamed from: h */
    public final long mo4499h() {
        return x11.m11778O(C0823w5.m11352O(this, 128).f19045k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [nb5] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // p000.qb5
    /* JADX INFO: renamed from: i */
    public final Object mo8691i() {
        C0288hp c0288hp;
        db7 db7Var = a25.f72h;
        this.f28845y.add(db7Var);
        if (!this.f23501i.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var = this.f23501i.f23505m;
        te4 te4VarM11355R = C0823w5.m11355R(this);
        while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 32) != 0) {
                while (nb5Var != null) {
                    if ((nb5Var.f23503k & 32) != 0) {
                        ?? M11348K = nb5Var;
                        ?? kf5Var = 0;
                        while (M11348K != 0) {
                            if (M11348K instanceof qb5) {
                                qb5 qb5Var = (qb5) M11348K;
                                if (qb5Var.mo8692i0().mo6966i(db7Var)) {
                                    return qb5Var.mo8692i0().mo6967l(db7Var);
                                }
                            } else if ((M11348K.f23503k & 32) != 0 && (M11348K instanceof k32)) {
                                nb5 nb5Var2 = ((k32) M11348K).f17225x;
                                int i = 0;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                                while (nb5Var2 != null) {
                                    if ((nb5Var2.f23503k & 32) != 0) {
                                        i++;
                                        kf5Var = kf5Var;
                                        if (i == 1) {
                                            M11348K = nb5Var2;
                                        } else {
                                            if (kf5Var == 0) {
                                                kf5Var = new kf5(0, new nb5[16]);
                                            }
                                            if (M11348K != 0) {
                                                kf5Var.m6248b(M11348K);
                                                M11348K = 0;
                                            }
                                            kf5Var.m6248b(nb5Var2);
                                        }
                                    }
                                    nb5Var2 = nb5Var2.f23506n;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                }
                                if (i != 1) {
                                }
                            }
                            M11348K = C0823w5.m11348K(kf5Var);
                        }
                    }
                    nb5Var = nb5Var.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
        return db7Var.f5818a.mo240b();
    }

    @Override // p000.qb5
    /* JADX INFO: renamed from: i0 */
    public final lq4 mo8692i0() {
        pi0 pi0Var = this.f28844x;
        return pi0Var != null ? pi0Var : yn2.f42092d;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        return ((ie4) mb5Var).mo5043e(new g24(xu4Var, xu4Var.getLayoutDirection()), new a12(o15Var, y15.f41175j, z15.f42706i, (byte) 1), ol1.m8072b(0, 0, 0, i, 7)).mo277b();
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        return ((ie4) mb5Var).mo5043e(new g24(xu4Var, xu4Var.getLayoutDirection()), new a12(o15Var, y15.f41175j, z15.f42707j, (byte) 1), ol1.m8072b(0, i, 0, 0, 13)).mo276a();
    }

    /* JADX INFO: renamed from: n1 */
    public final void m8720n1(boolean z) {
        if (!this.f23514v) {
            sy3.m9965b("initializeModifier called on unattached node");
        }
        mb5 mb5Var = this.f28843w;
        if ((this.f23503k & 32) != 0 && (mb5Var instanceof rb5)) {
            rb5 rb5Var = (rb5) mb5Var;
            db7 db7Var = d32.f5424a;
            pi0 pi0Var = this.f28844x;
            if (pi0Var == null || !pi0Var.mo6966i(db7Var)) {
                pi0 pi0Var2 = new pi0();
                pi0Var2.f27311d = rb5Var;
                this.f28844x = pi0Var2;
                dq8 dq8Var = (dq8) C0823w5.m11355R(this).f33828N.f13143f;
                dq8Var.getClass();
                if (dq8Var.f6536w) {
                    pb5 modifierLocalManager = C0823w5.m11356S(this).getModifierLocalManager();
                    pe5 pe5Var = modifierLocalManager.f27077b;
                    if (pe5Var == null) {
                        pe5Var = new pe5();
                        modifierLocalManager.f27077b = pe5Var;
                    }
                    pe5Var.m8393a(this);
                    pe5 pe5Var2 = modifierLocalManager.f27078c;
                    if (pe5Var2 == null) {
                        pe5Var2 = new pe5();
                        modifierLocalManager.f27078c = pe5Var2;
                    }
                    pe5Var2.m8393a(db7Var);
                    modifierLocalManager.m8378a();
                }
            } else {
                pi0Var.f27311d = rb5Var;
                pb5 modifierLocalManager2 = C0823w5.m11356S(this).getModifierLocalManager();
                pe5 pe5Var3 = modifierLocalManager2.f27077b;
                if (pe5Var3 == null) {
                    pe5Var3 = new pe5();
                    modifierLocalManager2.f27077b = pe5Var3;
                }
                pe5Var3.m8393a(this);
                pe5 pe5Var4 = modifierLocalManager2.f27078c;
                if (pe5Var4 == null) {
                    pe5Var4 = new pe5();
                    modifierLocalManager2.f27078c = pe5Var4;
                }
                pe5Var4.m8393a(db7Var);
                modifierLocalManager2.m8378a();
            }
        }
        if ((this.f23503k & 4) != 0 && !z) {
            yb4.m12593w(this);
        }
        if ((this.f23503k & 2) != 0) {
            dq8 dq8Var2 = (dq8) C0823w5.m11355R(this).f33828N.f13143f;
            dq8Var2.getClass();
            if (dq8Var2.f6536w) {
                im5 im5Var = this.f23508p;
                im5Var.getClass();
                ((me4) im5Var).m7168N1(this);
                zv5 zv5Var = im5Var.f14812b0;
                if (zv5Var != null) {
                    ((gd3) zv5Var).m4032c();
                }
            }
            if (!z) {
                yb4.m12593w(this);
                C0823w5.m11355R(this).m10210H();
            }
        }
        if (mb5Var instanceof jg4) {
            jg4 jg4Var = (jg4) mb5Var;
            te4 te4VarM11355R = C0823w5.m11355R(this);
            switch (jg4Var.f16200i) {
                case 0:
                    ((mg4) jg4Var.f16201j).f22188j = te4VarM11355R;
                    break;
                case 1:
                    ((yi4) jg4Var.f16201j).f41923l = te4VarM11355R;
                    break;
                default:
                    ((dx5) jg4Var.f16201j).f6860x.setValue(te4VarM11355R);
                    break;
            }
        }
        if ((this.f23503k & 256) != 0 && (mb5Var instanceof ku8)) {
            dq8 dq8Var3 = (dq8) C0823w5.m11355R(this).f33828N.f13143f;
            dq8Var3.getClass();
            if (dq8Var3.f6536w) {
                C0823w5.m11355R(this).m10210H();
            }
        }
        int i = this.f23503k;
        if ((i & 16) != 0 && (mb5Var instanceof tt6)) {
            ((tt6) mb5Var).f34655l.f31635j = this.f23508p;
        }
        if ((i & 8) != 0) {
            C0823w5.m11356S(this).m6834C();
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m8721o1() {
        if (!this.f23514v) {
            sy3.m9965b("unInitializeModifier called on unattached node");
        }
        mb5 mb5Var = this.f28843w;
        if ((this.f23503k & 32) != 0 && (mb5Var instanceof rb5)) {
            pb5 modifierLocalManager = C0823w5.m11356S(this).getModifierLocalManager();
            db7 db7Var = d32.f5424a;
            pe5 pe5Var = modifierLocalManager.f27079d;
            if (pe5Var == null) {
                pe5Var = new pe5();
                modifierLocalManager.f27079d = pe5Var;
            }
            pe5Var.m8393a(C0823w5.m11355R(this));
            pe5 pe5Var2 = modifierLocalManager.f27080e;
            if (pe5Var2 == null) {
                pe5Var2 = new pe5();
                modifierLocalManager.f27080e = pe5Var2;
            }
            pe5Var2.m8393a(db7Var);
            modifierLocalManager.m8378a();
        }
        if ((this.f23503k & 8) != 0) {
            C0823w5.m11356S(this).m6834C();
        }
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        ((ku8) mb5Var).mo6398p0(im5Var);
    }

    /* JADX INFO: renamed from: p1 */
    public final void m8722p1() {
        if (this.f23514v) {
            this.f28845y.clear();
            bw5 snapshotObserver = C0823w5.m11356S(this).getSnapshotObserver();
            x50 x50Var = z14.f42691a;
            snapshotObserver.f3348a.m4495d(new C0083c6(this, (byte) 12), x50Var, this);
        }
    }

    public final String toString() {
        return this.f28843w.toString();
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        mb5 mb5Var = this.f28843w;
        mb5Var.getClass();
        return ((ie4) mb5Var).mo5043e(new g24(xu4Var, xu4Var.getLayoutDirection()), new a12(o15Var, y15.f41174i, z15.f42707j, (byte) 1), ol1.m8072b(0, i, 0, 0, 13)).mo276a();
    }

    @Override // p000.aw5
    /* JADX INFO: renamed from: z */
    public final boolean mo669z() {
        return this.f23514v;
    }

    @Override // p000.zd4, p000.x15
    /* JADX INFO: renamed from: a */
    public final void mo3649a(long j) {
    }

    @Override // p000.zd4
    /* JADX INFO: renamed from: r */
    public final void mo2458r(be4 be4Var) {
    }
}
