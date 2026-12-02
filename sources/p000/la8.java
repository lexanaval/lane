package p000;

import android.util.Pair;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class la8 extends kz8 {

    /* JADX INFO: renamed from: e */
    public final ms3 f19470e;

    /* JADX INFO: renamed from: f */
    public final int[] f19471f;

    /* JADX INFO: renamed from: g */
    public final int[] f19472g;

    /* JADX INFO: renamed from: h */
    public final HashMap f19473h;

    public la8(List list) {
        int size = list.size();
        this.f19470e = ms3.m7321k(list);
        this.f19471f = new int[size];
        int i = 0;
        int i2 = 0;
        while (true) {
            int size2 = 1;
            if (i >= size) {
                break;
            }
            ia8 ia8Var = (ia8) list.get(i);
            this.f19471f[i] = i2;
            if (!ia8Var.f14159o.isEmpty()) {
                size2 = ia8Var.f14159o.size();
            }
            i2 += size2;
            i++;
        }
        this.f19472g = new int[i2];
        this.f19473h = new HashMap();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            ia8 ia8Var2 = (ia8) list.get(i4);
            int i5 = 0;
            while (true) {
                if (i5 < (ia8Var2.f14159o.isEmpty() ? 1 : ia8Var2.f14159o.size())) {
                    this.f19473h.put(ia8Var2.m4923a(i5), Integer.valueOf(i3));
                    this.f19472g[i3] = i4;
                    i3++;
                    i5++;
                }
            }
        }
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: b */
    public final int mo4333b(Object obj) {
        Integer num = (Integer) this.f19473h.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: e */
    public final hz8 mo5387e(int i, hz8 hz8Var, boolean z) {
        int i2 = this.f19472g[i];
        int i3 = i - this.f19471f[i2];
        ia8 ia8Var = (ia8) this.f19470e.get(i2);
        ms3 ms3Var = ia8Var.f14159o;
        if (!ms3Var.isEmpty()) {
            ((ja8) ms3Var.get(i3)).getClass();
            hz8Var.m4806a(null, Pair.create(ia8Var.f14145a, null), i2, 0L, ia8Var.f14160p[i3], null, false);
            return hz8Var;
        }
        Object obj = ia8Var.f14145a;
        long j = ia8Var.f14157m;
        hz8Var.m4806a(obj, obj, i2, ia8Var.f14156l + j, -j, C0530o9.f25002f, ia8Var.f14158n);
        return hz8Var;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: f */
    public final hz8 mo6431f(Object obj, hz8 hz8Var) {
        Integer num = (Integer) this.f19473h.get(obj);
        num.getClass();
        mo5387e(num.intValue(), hz8Var, true);
        return hz8Var;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: g */
    public final int mo4334g() {
        return this.f19472g.length;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: i */
    public final Object mo4335i(int i) {
        int i2 = this.f19472g[i];
        return ((ia8) this.f19470e.get(i2)).m4923a(i - this.f19471f[i2]);
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: j */
    public final jz8 mo5389j(int i, jz8 jz8Var) {
        ia8 ia8Var = (ia8) this.f19470e.get(i);
        int i2 = this.f19471f[i];
        ms3 ms3Var = ia8Var.f14159o;
        jz8Var.m5908a(ia8Var.f14145a, ia8Var.f14147c, ia8Var.f14150f, ia8Var.f14151g, ia8Var.f14152h, ia8Var.f14153i, ia8Var.f14154j, ia8Var.f14149e, ia8Var.f14155k, ia8Var.f14156l, i2, (i2 + (ms3Var.isEmpty() ? 1 : ms3Var.size())) - 1, ia8Var.f14157m);
        jz8Var.f17085i = ia8Var.f14158n;
        return jz8Var;
    }

    @Override // p000.kz8
    /* JADX INFO: renamed from: k */
    public final int mo4336k() {
        return this.f19470e.size();
    }
}
