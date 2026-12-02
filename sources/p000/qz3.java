package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qz3 extends nb1 implements Runnable, mr5, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k */
    public boolean f29587k;

    /* JADX INFO: renamed from: l */
    public int f29588l;

    /* JADX INFO: renamed from: m */
    public jn9 f29589m;

    /* JADX INFO: renamed from: n */
    public final xe5 f29590n;

    /* JADX INFO: renamed from: o */
    public final hy5 f29591o;

    /* JADX INFO: renamed from: p */
    public final pe5 f29592p;

    /* JADX INFO: renamed from: q */
    public final de8 f29593q;

    public qz3() {
        super(1);
        xe5 xe5Var = new xe5(9);
        pn9.f27563a.getClass();
        xe5Var.m12122m(on9.f25962b, new do9("caption bar"));
        xe5Var.m12122m(on9.f25963c, new do9("display cutout"));
        xe5Var.m12122m(on9.f25964d, new do9("ime"));
        xe5Var.m12122m(on9.f25965e, new do9("mandatory system gestures"));
        xe5Var.m12122m(on9.f25966f, new do9("navigation bars"));
        xe5Var.m12122m(on9.f25967g, new do9("status bars"));
        xe5Var.m12122m(on9.f25968h, new do9("system gestures"));
        xe5Var.m12122m(on9.f25969i, new do9("tappable element"));
        xe5Var.m12122m(on9.f25970j, new do9("waterfall"));
        this.f29590n = xe5Var;
        this.f29591o = new hy5(0);
        this.f29592p = new pe5(4);
        this.f29593q = new de8();
    }

    /* JADX INFO: renamed from: E */
    public final void m9039E(jn9 jn9Var) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i;
        ce5 ce5Var = rn9.f30842a;
        int[] iArr2 = ce5Var.f23082b;
        Object[] objArr3 = ce5Var.f23083c;
        long[] jArr2 = ce5Var.f23081a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j2 = jArr2[i2];
                z = true;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            pn9 pn9Var = (pn9) objArr3[i6];
                            nz3 nz3VarMo1826i = jn9Var.f16496a.mo1826i(i7);
                            long j3 = (((long) nz3VarMo1826i.f24592a) << 48) | (((long) nz3VarMo1826i.f24593b) << 32) | (((long) nz3VarMo1826i.f24594c) << 16) | ((long) nz3VarMo1826i.f24595d);
                            Object objM12116g = this.f29590n.m12116g(pn9Var);
                            objM12116g.getClass();
                            do9 do9Var = (do9) objM12116g;
                            if (!y95.m12546x(j3, do9Var.f6467h)) {
                                do9Var.f6467h = j3;
                                z2 = true;
                                if (!y95.m12546x(j3, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                nz3 nz3VarMo1827j = jn9Var.f16496a.mo1827j(i7);
                                objArr2 = objArr3;
                                long j4 = (((long) nz3VarMo1827j.f24592a) << 48) | (((long) nz3VarMo1827j.f24593b) << 32) | (((long) nz3VarMo1827j.f24594c) << 16) | ((long) nz3VarMo1827j.f24595d);
                                if (!y95.m12546x(do9Var.f6468i, j4)) {
                                    do9Var.f6468i = j4;
                                    z2 = true;
                                    if (!y95.m12546x(j4, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            do9Var.f6460a.setValue(Boolean.valueOf(jn9Var.f16496a.mo1828u(i7)));
                            i = 8;
                        } else {
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j2 >>= i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        q92 q92VarMo431h = jn9Var.f16496a.mo431h();
        if (q92VarMo431h == null) {
            j = 0;
        } else {
            nz3 nz3VarM8687a = q92VarMo431h.m8687a();
            j = (((long) nz3VarM8687a.f24592a) << c3) | (((long) nz3VarM8687a.f24593b) << c2) | (((long) nz3VarM8687a.f24594c) << c) | ((long) nz3VarM8687a.f24595d);
        }
        xe5 xe5Var = this.f29590n;
        pn9.f27563a.getClass();
        Object objM12116g2 = xe5Var.m12116g(on9.f25970j);
        objM12116g2.getClass();
        do9 do9Var2 = (do9) objM12116g2;
        do9Var2.f6460a.setValue(Boolean.valueOf(!y95.m12546x(j, 0L)));
        if (!y95.m12546x(do9Var2.f6467h, j)) {
            do9Var2.f6467h = j;
            do9Var2.f6468i = j;
            z2 = z;
            if (!y95.m12546x(j, 0L)) {
                z3 = z2;
            }
        }
        if (q92VarMo431h == null) {
            pe5 pe5Var = this.f29592p;
            if (pe5Var.f27194b > 0) {
                pe5Var.m8396d();
                this.f29593q.clear();
                z2 = z;
            }
        } else {
            List listM4181e = Build.VERSION.SDK_INT >= 28 ? gn1.m4181e(q92VarMo431h.f28538a) : Collections.EMPTY_LIST;
            int size = listM4181e.size();
            pe5 pe5Var2 = this.f29592p;
            if (size < pe5Var2.f27194b) {
                pe5Var2.m8405m(listM4181e.size(), this.f29592p.f27194b);
                this.f29593q.m2376g(listM4181e.size(), this.f29593q.size());
                z2 = z;
            } else {
                int size2 = listM4181e.size() - this.f29592p.f27194b;
                int i8 = 0;
                while (i8 < size2) {
                    pe5 pe5Var3 = this.f29592p;
                    pe5Var3.m8393a(i15.m4847q(listM4181e.get(pe5Var3.f27194b)));
                    this.f29593q.add(new zy3(ov6.m8185m(this.f29592p.f27194b, "display cutout rect ")));
                    i8++;
                    z2 = z;
                }
            }
            int size3 = listM4181e.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = (Rect) listM4181e.get(i9);
                ef5 ef5Var = (ef5) this.f29592p.m8399g(i9);
                if (!z14.m12812k(ef5Var.getValue(), rect)) {
                    ef5Var.setValue(rect);
                    z2 = z;
                }
            }
            if (!listM4181e.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.f29591o.m4727h() != 0) && z2) {
            hy5 hy5Var = this.f29591o;
            hy5Var.m4728i(hy5Var.m4727h() + 1);
            synchronized (sd8.f32154c) {
                ye5 ye5Var = sd8.f32161j.f4177h;
                z4 = (ye5Var == null || ye5Var.m12617h() != (z5 = z)) ? false : z5;
            }
            if (z4) {
                sd8.m9756c();
            }
        }
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: d */
    public final void mo7463d(pm9 pm9Var) {
        boolean z = false;
        this.f29587k = false;
        int iMo7673d = pm9Var.f27526a.mo7673d();
        this.f29588l &= ~iMo7673d;
        this.f29589m = null;
        pn9 pn9Var = (pn9) rn9.f30842a.m7396b(iMo7673d);
        if (pn9Var != null) {
            Object objM12116g = this.f29590n.m12116g(pn9Var);
            objM12116g.getClass();
            do9 do9Var = (do9) objM12116g;
            do9Var.f6462c.m4325i(0.0f);
            do9Var.f6464e.m4325i(1.0f);
            do9Var.f6463d.m5329i(0L);
            do9Var.f6462c.m4325i(0.0f);
            do9Var.f6461b.setValue(Boolean.FALSE);
            do9Var.f6469j = -1L;
            do9Var.f6470k = -1L;
            hy5 hy5Var = this.f29591o;
            hy5Var.m4728i(hy5Var.m4727h() + 1);
            synchronized (sd8.f32154c) {
                ye5 ye5Var = sd8.f32161j.f4177h;
                if (ye5Var != null && ye5Var.m12617h()) {
                    z = true;
                }
            }
            if (z) {
                sd8.m9756c();
            }
        }
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: e */
    public final void mo7464e(pm9 pm9Var) {
        this.f29587k = true;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: f */
    public final jn9 mo1308f(jn9 jn9Var, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pm9 pm9Var = (pm9) list.get(i);
            pn9 pn9Var = (pn9) rn9.f30842a.m7396b(pm9Var.f27526a.mo7673d());
            if (pn9Var != null) {
                Object objM12116g = this.f29590n.m12116g(pn9Var);
                objM12116g.getClass();
                do9 do9Var = (do9) objM12116g;
                if (((Boolean) do9Var.f6461b.getValue()).booleanValue()) {
                    om9 om9Var = pm9Var.f27526a;
                    do9Var.f6462c.m4325i(om9Var.mo7672c());
                    do9Var.f6464e.m4325i(om9Var.mo7670a());
                    do9Var.f6463d.m5329i(om9Var.mo7671b());
                }
            }
        }
        m9039E(jn9Var);
        return jn9Var;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: g */
    public final gm9 mo1309g(pm9 pm9Var, gm9 gm9Var) {
        jn9 jn9Var = this.f29589m;
        boolean z = false;
        this.f29587k = false;
        this.f29589m = null;
        if (pm9Var.f27526a.mo7671b() > 0 && jn9Var != null) {
            int iMo7673d = pm9Var.f27526a.mo7673d();
            this.f29588l |= iMo7673d;
            pn9 pn9Var = (pn9) rn9.f30842a.m7396b(iMo7673d);
            if (pn9Var != null) {
                Object objM12116g = this.f29590n.m12116g(pn9Var);
                objM12116g.getClass();
                do9 do9Var = (do9) objM12116g;
                nz3 nz3VarMo1826i = jn9Var.f16496a.mo1826i(iMo7673d);
                long j = (((long) nz3VarMo1826i.f24592a) << 48) | (((long) nz3VarMo1826i.f24593b) << 32) | (((long) nz3VarMo1826i.f24594c) << 16) | ((long) nz3VarMo1826i.f24595d);
                long j2 = do9Var.f6467h;
                if (!y95.m12546x(j, j2)) {
                    do9Var.f6469j = j2;
                    do9Var.f6470k = j;
                    do9Var.f6461b.setValue(Boolean.TRUE);
                    om9 om9Var = pm9Var.f27526a;
                    do9Var.f6462c.m4325i(om9Var.mo7672c());
                    do9Var.f6464e.m4325i(om9Var.mo7670a());
                    do9Var.f6463d.m5329i(om9Var.mo7671b());
                    hy5 hy5Var = this.f29591o;
                    hy5Var.m4728i(hy5Var.m4727h() + 1);
                    synchronized (sd8.f32154c) {
                        ye5 ye5Var = sd8.f32161j.f4177h;
                        if (ye5Var != null && ye5Var.m12617h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        sd8.m9756c();
                        return gm9Var;
                    }
                }
            }
        }
        return gm9Var;
    }

    @Override // p000.mr5
    /* JADX INFO: renamed from: i */
    public final jn9 mo3145i(View view, jn9 jn9Var) {
        if (this.f29587k) {
            this.f29589m = jn9Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return jn9Var;
            }
        } else if (this.f29588l == 0) {
            m9039E(jn9Var);
        }
        return jn9Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        Field field = xj9.f40499a;
        rj9.m9303c(view, this);
        pm9.m8453a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        Field field = xj9.f40499a;
        rj9.m9303c(view, null);
        pm9.m8453a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f29587k) {
            this.f29588l = 0;
            this.f29587k = false;
            jn9 jn9Var = this.f29589m;
            if (jn9Var != null) {
                m9039E(jn9Var);
                this.f29589m = null;
            }
        }
    }
}
