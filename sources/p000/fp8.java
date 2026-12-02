package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fp8 extends nb5 implements rt6, e42, qt6 {

    /* JADX INFO: renamed from: A */
    public xf8 f9777A;

    /* JADX INFO: renamed from: B */
    public ft6 f9778B = bp8.f3110a;

    /* JADX INFO: renamed from: C */
    public final kf5 f9779C;

    /* JADX INFO: renamed from: D */
    public final kf5 f9780D;

    /* JADX INFO: renamed from: E */
    public final kf5 f9781E;

    /* JADX INFO: renamed from: F */
    public ft6 f9782F;

    /* JADX INFO: renamed from: G */
    public long f9783G;

    /* JADX INFO: renamed from: w */
    public Object f9784w;

    /* JADX INFO: renamed from: x */
    public Object f9785x;

    /* JADX INFO: renamed from: y */
    public Object[] f9786y;

    /* JADX INFO: renamed from: z */
    public PointerInputEventHandler f9787z;

    public fp8(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.f9784w = obj;
        this.f9785x = obj2;
        this.f9786y = objArr;
        this.f9787z = pointerInputEventHandler;
        kf5 kf5Var = new kf5(0, new ep8[16]);
        this.f9779C = kf5Var;
        this.f9780D = kf5Var;
        this.f9781E = new kf5(0, new ep8[16]);
        this.f9783G = 0L;
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        this.f9783G = j;
        if (gt6Var == gt6.f11790i) {
            this.f9778B = ft6Var;
        }
        if (this.f9777A == null) {
            this.f9777A = e65.m2776G(m7465b1(), null, cp1.f4897l, new uc0(this, null, (byte) 10), 1);
        }
        m3603o1(ft6Var, gt6Var);
        List list = ft6Var.f9983a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!cp4.m2039v((nt6) list.get(i))) {
                this.f9782F = ft6Var;
            }
        }
        ft6Var = null;
        this.f9782F = ft6Var;
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        ft6 ft6Var = this.f9782F;
        if (ft6Var != null) {
            List list = ft6Var.f9983a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((nt6) list.get(i)).f24346d) {
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        nt6 nt6Var = (nt6) list.get(i2);
                        long j = nt6Var.f24343a;
                        long j2 = nt6Var.f24345c;
                        long j3 = nt6Var.f24344b;
                        float f = nt6Var.f24347e;
                        boolean z = nt6Var.f24346d;
                        arrayList.add(new nt6(j, j3, j2, false, f, j3, j2, z, z, nt6Var.f24351i, 0L, 1.0f, 0L));
                    }
                    ft6 ft6Var2 = new ft6(arrayList, null);
                    this.f9778B = ft6Var2;
                    m3603o1(ft6Var2, gt6.f11790i);
                    m3603o1(ft6Var2, gt6.f11791j);
                    m3603o1(ft6Var2, gt6.f11792k);
                    this.f9782F = null;
                    return;
                }
            }
        }
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R0 */
    public final void mo3600R0() {
        m3604p1();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return C0823w5.m11355R(this).f33821G.mo184b();
    }

    @Override // p000.j32, p000.qt6
    /* JADX INFO: renamed from: f */
    public final void mo3601f() {
        m3604p1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        m3604p1();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return C0823w5.m11355R(this).f33821G.mo188k0();
    }

    /* JADX INFO: renamed from: n1 */
    public final Object m3602n1(m83 m83Var, nn1 nn1Var) {
        t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
        t61Var.m10088v();
        ep8 ep8Var = new ep8(this, t61Var);
        synchronized (this.f9780D) {
            this.f9779C.m6248b(ep8Var);
            new vu7(iz1.m5335C(iz1.m5371u(ep8Var, ep8Var, m83Var)), ap1.f1423i).mo913k(dc9.f5870a);
        }
        t61Var.m10090x(new C0804vn(ep8Var, (byte) 6));
        return t61Var.m10086t();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:6:0x000d, B:12:0x001a, B:13:0x001f, B:14:0x0020, B:17:0x002c, B:19:0x0034, B:21:0x0038, B:22:0x003d, B:23:0x0040, B:25:0x0049, B:27:0x0051, B:29:0x0055), top: B:39:0x000d }] */
    /* JADX INFO: renamed from: o1 */
    public final void m3603o1(ft6 ft6Var, gt6 gt6Var) {
        Object[] objArr;
        int i;
        int i2;
        ep8 ep8Var;
        t61 t61Var;
        t61 t61Var2;
        synchronized (this.f9780D) {
            kf5 kf5Var = this.f9781E;
            kf5Var.m6249c(kf5Var.f17778k, this.f9779C);
        }
        try {
            int iOrdinal = gt6Var.ordinal();
            if (iOrdinal == 0) {
                kf5 kf5Var2 = this.f9781E;
                objArr = kf5Var2.f17776i;
                i = kf5Var2.f17778k;
                for (i2 = 0; i2 < i; i2++) {
                    ep8Var = (ep8) objArr[i2];
                    if (gt6Var != ep8Var.f8175l && (t61Var = ep8Var.f8174k) != null) {
                        ep8Var.f8174k = null;
                        t61Var.mo913k(ft6Var);
                    }
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new sf1();
                }
                kf5 kf5Var3 = this.f9781E;
                objArr = kf5Var3.f17776i;
                i = kf5Var3.f17778k;
                while (i2 < i) {
                    ep8Var = (ep8) objArr[i2];
                    if (gt6Var != ep8Var.f8175l) {
                    }
                }
            } else {
                kf5 kf5Var4 = this.f9781E;
                int i3 = kf5Var4.f17778k - 1;
                Object[] objArr2 = kf5Var4.f17776i;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        ep8 ep8Var2 = (ep8) objArr2[i3];
                        if (gt6Var == ep8Var2.f8175l && (t61Var2 = ep8Var2.f8174k) != null) {
                            ep8Var2.f8174k = null;
                            t61Var2.mo913k(ft6Var);
                        }
                        i3--;
                    }
                }
            }
            this.f9781E.m6253g();
        } catch (Throwable th) {
            this.f9781E.m6253g();
            throw th;
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m3604p1() {
        xf8 xf8Var = this.f9777A;
        if (xf8Var != null) {
            xf8Var.mo868E(new sb5("Pointer input was reset", (byte) 2));
            this.f9777A = null;
        }
    }
}
