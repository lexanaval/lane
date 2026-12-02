package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n03 implements j03 {

    /* JADX INFO: renamed from: a */
    public final C0356jl f23075a;

    /* JADX INFO: renamed from: b */
    public final C0394kl f23076b;

    /* JADX INFO: renamed from: c */
    public final dz3 f23077c;

    /* JADX INFO: renamed from: d */
    public final r03 f23078d;

    /* JADX INFO: renamed from: e */
    public final jl9 f23079e;

    /* JADX INFO: renamed from: f */
    public final l03 f23080f;

    public n03(C0356jl c0356jl, C0394kl c0394kl) {
        dz3 dz3Var = o03.f24621a;
        r03 r03Var = new r03(o03.f24622b);
        jl9 jl9Var = new jl9((byte) 18);
        this.f23075a = c0356jl;
        this.f23076b = c0394kl;
        this.f23077c = dz3Var;
        this.f23078d = r03Var;
        this.f23079e = jl9Var;
        this.f23080f = new l03(this, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: a */
    public final Object m7392a(k03 k03Var, pn1 pn1Var) {
        m03 m03Var;
        da9 da9Var;
        k03 k03Var2 = k03Var;
        if (pn1Var instanceof m03) {
            m03Var = (m03) pn1Var;
            int i = m03Var.f20636o;
            if ((i & Integer.MIN_VALUE) != 0) {
                m03Var.f20636o = i - Integer.MIN_VALUE;
            } else {
                m03Var = new m03(this, pn1Var);
            }
        } else {
            m03Var = new m03(this, pn1Var);
        }
        Object obj = m03Var.f20634m;
        ap1 ap1Var = ap1.f1423i;
        int i2 = m03Var.f20636o;
        int i3 = 65535;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (!(k03Var2 instanceof q03)) {
                return dc9.f5870a;
            }
            r03 r03Var = this.f23078d;
            C0356jl c0356jl = this.f23075a;
            q03 q03Var = (q03) k03Var2;
            m03Var.f20633l = q03Var;
            m03Var.f20636o = 1;
            Object obj2 = dc9.f5870a;
            List list = q03Var.f28184n;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((C0206fh) list.get(i4)).getClass();
            }
            ye5 ye5Var = new ye5(arrayList.size());
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                Object obj3 = arrayList.get(i5);
                if (ye5Var.m12610a((ox5) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size3 = arrayList2.size();
            int i6 = 0;
            while (i6 < size3) {
                ox5 ox5Var = (ox5) arrayList2.get(i6);
                p13 p13Var = (p13) ox5Var.f26456i;
                int i7 = ((j13) ox5Var.f26457j).f15492a;
                ep1 ep1Var = r03.f29672c;
                List list2 = list;
                List list3 = (List) e72.m2819m(kf2.m6243w(list, p13Var, i7), new aa9(k03Var2, p13Var, i7, i3), r03Var.f29673a, c0356jl, new iq2((byte) 15)).f26456i;
                if (list3 != null) {
                    arrayList3.add(xb1.m12058i0(list3));
                }
                i6++;
                list = list2;
                i3 = 65535;
            }
            Object objM5370t = iz1.m5370t(new C0314ie((Object) arrayList3, (Object) r03Var, (Object) c0356jl, (nn1) null, (byte) 15), m03Var);
            if (objM5370t == ap1.f1423i) {
                obj2 = objM5370t;
            }
            if (obj2 == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k03Var2 = m03Var.f20633l;
            yy4.m12769w(obj);
        }
        List list4 = ((q03) k03Var2).f28184n;
        ArrayList arrayList4 = new ArrayList(list4.size());
        int size4 = list4.size();
        for (int i8 = 0; i8 < size4; i8++) {
            arrayList4.add(new aa9(k03Var2, this.f23076b.m6325a(((C0206fh) list4.get(i8)).f9411b), 0, 65535));
        }
        dz3 dz3Var = this.f23077c;
        l03 l03Var = new l03(this, (byte) 0);
        dz3Var.getClass();
        int size5 = arrayList4.size();
        for (int i9 = 0; i9 < size5; i9++) {
            aa9 aa9Var = (aa9) arrayList4.get(i9);
            synchronized (((gm7) dz3Var.f6937j)) {
                da9Var = (da9) ((fv4) dz3Var.f6938k).m3681c(aa9Var);
            }
            if (da9Var == null) {
                try {
                    da9 da9Var2 = (da9) l03Var.mo37c(aa9Var);
                    if (da9Var2 instanceof ba9) {
                        continue;
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Could not load font", e);
                }
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: b */
    public final da9 m7393b(aa9 aa9Var) {
        dz3 dz3Var = this.f23077c;
        C0483n c0483n = new C0483n(this, aa9Var, (byte) 27);
        synchronized (((gm7) dz3Var.f6937j)) {
            da9 da9Var = (da9) ((fv4) dz3Var.f6938k).m3681c(aa9Var);
            if (da9Var != null) {
                if (da9Var.mo997b()) {
                    return da9Var;
                }
            }
            try {
                da9 da9Var2 = (da9) c0483n.mo37c(new xw7((Object) dz3Var, (Object) aa9Var, (byte) 24));
                synchronized (((gm7) dz3Var.f6937j)) {
                    if (((fv4) dz3Var.f6938k).m3681c(aa9Var) == null && da9Var2.mo997b()) {
                        ((fv4) dz3Var.f6938k).m3682d(aa9Var, da9Var2);
                    }
                }
                return da9Var2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final da9 m7394c(k03 k03Var, p13 p13Var, int i, int i2) {
        return m7393b(new aa9(k03Var, this.f23076b.m6325a(p13Var), i, i2));
    }
}
