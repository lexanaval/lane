package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: jp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0361jp extends nb5 implements jj1, kd2, zd4 {

    /* JADX INFO: renamed from: A */
    public final v32 f16562A;

    /* JADX INFO: renamed from: B */
    public C0917yp f16563B;

    /* JADX INFO: renamed from: C */
    public float f16564C;

    /* JADX INFO: renamed from: E */
    public boolean f16566E;

    /* JADX INFO: renamed from: G */
    public or7 f16568G;

    /* JADX INFO: renamed from: H */
    public pr7 f16569H;

    /* JADX INFO: renamed from: w */
    public final ee5 f16570w;

    /* JADX INFO: renamed from: x */
    public final boolean f16571x;

    /* JADX INFO: renamed from: y */
    public final float f16572y;

    /* JADX INFO: renamed from: z */
    public final w32 f16573z;

    /* JADX INFO: renamed from: D */
    public long f16565D = 0;

    /* JADX INFO: renamed from: F */
    public final pe5 f16567F = new pe5();

    public C0361jp(ee5 ee5Var, boolean z, float f, w32 w32Var, v32 v32Var) {
        this.f16570w = ee5Var;
        this.f16571x = z;
        this.f16572y = f;
        this.f16573z = w32Var;
        this.f16562A = v32Var;
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) throws IOException {
        a71 a71Var = ve4Var.f36969i;
        ve4Var.m11009a();
        C0917yp c0917yp = this.f16563B;
        if (c0917yp != null) {
            float f = this.f16564C;
            long jMo4293a = this.f16573z.mo4293a();
            float fFloatValue = ((Number) ((C0585pr) c0917yp.f42172c).m8478e()).floatValue();
            if (fFloatValue > 0.0f) {
                long jM1005c = bc1.m1005c(fFloatValue, jMo4293a);
                if (c0917yp.f42170a) {
                    float fM4955d = ib8.m4955d(a71Var.mo7155h());
                    float fM4953b = ib8.m4953b(a71Var.mo7155h());
                    oa1 oa1Var = a71Var.f301j;
                    long jM7889E = oa1Var.m7889E();
                    oa1Var.m7923v().mo9341i();
                    try {
                        ((ct7) oa1Var.f25076j).m2114d(0.0f, 0.0f, fM4955d, fM4953b, 1);
                        md2.m7150h0(ve4Var, jM1005c, f, 0L, 0.0f, null, 124);
                        ov6.m8194v(oa1Var, jM7889E);
                    } catch (Throwable th) {
                        ov6.m8194v(oa1Var, jM7889E);
                        throw th;
                    }
                } else {
                    md2.m7150h0(ve4Var, jM1005c, f, 0L, 0.0f, null, 124);
                }
            }
        }
        x61 x61VarM7923v = a71Var.f301j.m7923v();
        pr7 pr7Var = this.f16569H;
        if (pr7Var != null) {
            long j = this.f16565D;
            int iM5435C = j15.m5435C(this.f16564C);
            long jMo4293a2 = this.f16573z.mo4293a();
            this.f16562A.mo240b();
            pr7Var.m8488e(j, iM5435C, jMo4293a2);
            pr7Var.draw(AbstractC0762ui.m10714b(x61VarM7923v));
        }
    }

    @Override // p000.zd4, p000.x15
    /* JADX INFO: renamed from: a */
    public final void mo3649a(long j) {
        float fMo859r0;
        this.f16566E = true;
        e42 e42Var = C0823w5.m11355R(this).f33821G;
        this.f16565D = x11.m11778O(j);
        float f = this.f16572y;
        if (Float.isNaN(f)) {
            long j2 = this.f16565D;
            float fM4955d = ib8.m4955d(j2);
            float fM4953b = ib8.m4953b(j2);
            fMo859r0 = nq5.m7692d((((long) Float.floatToRawIntBits(fM4955d)) << 32) | (((long) Float.floatToRawIntBits(fM4953b)) & 4294967295L)) / 2.0f;
            if (this.f16571x) {
                fMo859r0 += e42Var.mo859r0(10.0f);
            }
        } else {
            fMo859r0 = e42Var.mo859r0(f);
        }
        this.f16564C = fMo859r0;
        pe5 pe5Var = this.f16567F;
        Object[] objArr = pe5Var.f27193a;
        int i = pe5Var.f27194b;
        for (int i2 = 0; i2 < i; i2++) {
            m5822n1((f37) objArr[i2]);
        }
        pe5Var.m8396d();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        e65.m2776G(m7465b1(), null, null, new h86(this, (nn1) null, (byte) 27), 3);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() throws IOException {
        or7 or7Var = this.f16568G;
        if (or7Var != null) {
            this.f16569H = null;
            x11.m11768C(this);
            ep3 ep3Var = or7Var.f26134l;
            pr7 pr7Var = (pr7) ((LinkedHashMap) ep3Var.f8166j).get(this);
            if (pr7Var != null) {
                pr7Var.m8486c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) ep3Var.f8166j;
                pr7 pr7Var2 = (pr7) linkedHashMap.get(this);
                if (pr7Var2 != null) {
                }
                linkedHashMap.remove(this);
                or7Var.f26133k.add(pr7Var);
            }
        }
    }

    /* JADX INFO: renamed from: n1 */
    public final void m5822n1(f37 f37Var) {
        pr7 pr7Var;
        if (!(f37Var instanceof d37)) {
            if (f37Var instanceof e37) {
                pr7 pr7Var2 = this.f16569H;
                if (pr7Var2 != null) {
                    pr7Var2.m8487d();
                    return;
                }
                return;
            }
            if (!(f37Var instanceof c37) || (pr7Var = this.f16569H) == null) {
                return;
            }
            pr7Var.m8487d();
            return;
        }
        d37 d37Var = (d37) f37Var;
        long j = this.f16565D;
        float f = this.f16564C;
        or7 or7Var = this.f16568G;
        if (or7Var == null) {
            Object obj = (View) z14.m12822v(this, AbstractC0097ck.f4517f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    b85.m950t(obj, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?", "Couldn't find a valid parent for ");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    or7 or7Var2 = new or7(viewGroup.getContext());
                    viewGroup.addView(or7Var2);
                    or7Var = or7Var2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof or7) {
                        or7Var = (or7) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.f16568G = or7Var;
        }
        ArrayList arrayList = or7Var.f26132j;
        ep3 ep3Var = or7Var.f26134l;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ep3Var.f8166j;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) ep3Var.f8166j;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) ep3Var.f8167k;
        pr7 pr7Var3 = (pr7) linkedHashMap.get(this);
        if (pr7Var3 == null) {
            ArrayList arrayList2 = or7Var.f26133k;
            arrayList2.getClass();
            pr7Var3 = (pr7) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (pr7Var3 == null) {
                if (or7Var.f26135m > zl5.m13046y(arrayList)) {
                    pr7Var3 = new pr7(or7Var.getContext());
                    or7Var.addView(pr7Var3);
                    arrayList.add(pr7Var3);
                } else {
                    pr7Var3 = (pr7) arrayList.get(or7Var.f26135m);
                    C0361jp c0361jp = (C0361jp) linkedHashMap3.get(pr7Var3);
                    if (c0361jp != null) {
                        c0361jp.f16569H = null;
                        x11.m11768C(c0361jp);
                        pr7 pr7Var4 = (pr7) linkedHashMap2.get(c0361jp);
                        if (pr7Var4 != null) {
                        }
                        linkedHashMap2.remove(c0361jp);
                        pr7Var3.m8486c();
                    }
                }
                int i2 = or7Var.f26135m;
                if (i2 < or7Var.f26131i - 1) {
                    or7Var.f26135m = i2 + 1;
                } else {
                    or7Var.f26135m = 0;
                }
            }
            linkedHashMap2.put(this, pr7Var3);
            linkedHashMap3.put(pr7Var3, this);
        }
        pr7 pr7Var5 = pr7Var3;
        int iM5435C = j15.m5435C(f);
        long jMo4293a = this.f16573z.mo4293a();
        this.f16562A.mo240b();
        pr7Var5.m8485b(d37Var, this.f16571x, j, iM5435C, jMo4293a, new C0083c6(this, (byte) 7));
        this.f16569H = pr7Var5;
        x11.m11768C(this);
    }
}
