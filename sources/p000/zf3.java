package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zf3 {

    /* JADX INFO: renamed from: a */
    public final be4 f43284a;

    /* JADX INFO: renamed from: b */
    public boolean f43285b;

    /* JADX INFO: renamed from: c */
    public boolean f43286c;

    /* JADX INFO: renamed from: d */
    public boolean f43287d;

    /* JADX INFO: renamed from: e */
    public boolean f43288e;

    /* JADX INFO: renamed from: f */
    public final pe5 f43289f = new pe5();

    /* JADX INFO: renamed from: g */
    public final nm5 f43290g = new nm5();

    /* JADX INFO: renamed from: h */
    public final he5 f43291h = new he5(10);

    public zf3(be4 be4Var) {
        this.f43284a = be4Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX INFO: renamed from: a */
    public final void m12928a(long j, List list, boolean z) {
        he5 he5Var;
        long[] jArr;
        dm5 dm5Var;
        Object objM4487d;
        Object obj;
        int size = list.size();
        nm5 nm5Var = this.f43290g;
        nm5 nm5Var2 = nm5Var;
        boolean z2 = true;
        int i = 0;
        while (true) {
            he5Var = this.f43291h;
            if (i >= size) {
                break;
            }
            nb5 nb5Var = (nb5) list.get(i);
            if (nb5Var.f23514v) {
                nb5Var.f23513u = new ee1(this, nb5Var, (byte) 19);
                if (z2) {
                    kf5 kf5Var = nm5Var2.f24065a;
                    Object[] objArr = kf5Var.f17776i;
                    int i2 = kf5Var.f17778k;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i3];
                        if (((dm5) obj).f6372c.equals(nb5Var)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    dm5Var = (dm5) obj;
                    if (dm5Var != null) {
                        dm5Var.f6378i = true;
                        dm5Var.f6373d.m10275a(j);
                        if (z) {
                            Object objM4487d2 = he5Var.m4487d(j);
                            if (objM4487d2 == null) {
                                objM4487d2 = new pe5();
                                he5Var.m4490g(j, objM4487d2);
                            }
                            ((pe5) objM4487d2).m8393a(dm5Var);
                        }
                    } else {
                        z2 = false;
                        dm5Var = new dm5(nb5Var);
                        dm5Var.f6373d.m10275a(j);
                        if (z) {
                            objM4487d = he5Var.m4487d(j);
                            if (objM4487d == null) {
                                objM4487d = new pe5();
                                he5Var.m4490g(j, objM4487d);
                            }
                            ((pe5) objM4487d).m8393a(dm5Var);
                        }
                        nm5Var2.f24065a.m6248b(dm5Var);
                    }
                } else {
                    dm5Var = new dm5(nb5Var);
                    dm5Var.f6373d.m10275a(j);
                    if (z) {
                        objM4487d = he5Var.m4487d(j);
                        if (objM4487d == null) {
                            objM4487d = new pe5();
                            he5Var.m4490g(j, objM4487d);
                        }
                        ((pe5) objM4487d).m8393a(dm5Var);
                    }
                    nm5Var2.f24065a.m6248b(dm5Var);
                }
                nm5Var2 = dm5Var;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = he5Var.f12618b;
            Object[] objArr2 = he5Var.f12619c;
            long[] jArr3 = he5Var.f12617a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                pe5 pe5Var = (pe5) objArr2[i8];
                                kf5 kf5Var2 = nm5Var.f24065a;
                                Object[] objArr3 = kf5Var2.f17776i;
                                int i9 = kf5Var2.f17778k;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((dm5) objArr3[i10]).m2425f(j3, pe5Var);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        he5Var.m4484a();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12929b(h12 h12Var, boolean z) {
        nm5 nm5Var = this.f43290g;
        kf5 kf5Var = nm5Var.f24065a;
        if (!nm5Var.mo2420a((tu4) h12Var.f12038k, this.f43284a, h12Var, z)) {
            return false;
        }
        boolean z2 = true;
        this.f43285b = true;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((dm5) objArr[i2]).m2424e(h12Var, z) || z3;
        }
        Object[] objArr2 = kf5Var.f17776i;
        int i3 = kf5Var.f17778k;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((dm5) objArr2[i4]).m2423d(h12Var) || z4;
        }
        nm5Var.mo2421b(h12Var);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.f43285b = false;
        if (this.f43288e) {
            this.f43288e = false;
            pe5 pe5Var = this.f43289f;
            int i5 = pe5Var.f27194b;
            for (int i6 = 0; i6 < i5; i6++) {
                m12931d((nb5) pe5Var.m8399g(i6));
            }
            pe5Var.m8396d();
        }
        if (this.f43286c) {
            this.f43286c = false;
            m12930c();
        }
        if (this.f43287d) {
            this.f43287d = false;
            nm5Var.f24065a.m6253g();
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    public final void m12930c() {
        if (this.f43285b) {
            this.f43286c = true;
            return;
        }
        nm5 nm5Var = this.f43290g;
        kf5 kf5Var = nm5Var.f24065a;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((dm5) objArr[i2]).m2422c();
        }
        if (this.f43287d) {
            this.f43287d = true;
        } else {
            nm5Var.f24065a.m6253g();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public final void m12931d(nb5 nb5Var) {
        if (this.f43285b) {
            this.f43288e = true;
            this.f43289f.m8393a(nb5Var);
            return;
        }
        nm5 nm5Var = this.f43290g;
        pe5 pe5Var = nm5Var.f24066b;
        pe5Var.m8396d();
        pe5Var.m8393a(nm5Var);
        while (pe5Var.m8402j()) {
            nm5 nm5Var2 = (nm5) pe5Var.m8404l(pe5Var.f27194b - 1);
            int i = 0;
            while (true) {
                kf5 kf5Var = nm5Var2.f24065a;
                if (i < kf5Var.f17778k) {
                    dm5 dm5Var = (dm5) kf5Var.f17776i[i];
                    if (dm5Var.f6372c.equals(nb5Var)) {
                        nm5Var2.f24065a.m6256j(dm5Var);
                        dm5Var.m2422c();
                    } else {
                        pe5Var.m8393a(dm5Var);
                        i++;
                    }
                }
            }
        }
    }
}
