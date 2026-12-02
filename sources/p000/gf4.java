package p000;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gf4 implements bi1 {

    /* JADX INFO: renamed from: i */
    public final te4 f11008i;

    /* JADX INFO: renamed from: j */
    public cj1 f11009j;

    /* JADX INFO: renamed from: k */
    public ym8 f11010k;

    /* JADX INFO: renamed from: l */
    public int f11011l;

    /* JADX INFO: renamed from: m */
    public int f11012m;

    /* JADX INFO: renamed from: n */
    public final xe5 f11013n;

    /* JADX INFO: renamed from: o */
    public final xe5 f11014o;

    /* JADX INFO: renamed from: p */
    public final bf4 f11015p;

    /* JADX INFO: renamed from: q */
    public final ye4 f11016q;

    /* JADX INFO: renamed from: r */
    public final xe5 f11017r;

    /* JADX INFO: renamed from: s */
    public final xm8 f11018s;

    /* JADX INFO: renamed from: t */
    public final xe5 f11019t;

    /* JADX INFO: renamed from: u */
    public final kf5 f11020u;

    /* JADX INFO: renamed from: v */
    public int f11021v;

    /* JADX INFO: renamed from: w */
    public int f11022w;

    /* JADX INFO: renamed from: x */
    public final String f11023x;

    public gf4(te4 te4Var, ym8 ym8Var) {
        this.f11008i = te4Var;
        this.f11010k = ym8Var;
        long[] jArr = gx7.f11914a;
        this.f11013n = new xe5();
        this.f11014o = new xe5();
        this.f11015p = new bf4(this);
        this.f11016q = new ye4(this);
        this.f11017r = new xe5();
        this.f11018s = new xm8();
        this.f11019t = new xe5();
        this.f11020u = new kf5(0, new Object[16]);
        this.f11023x = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    /* JADX INFO: renamed from: d */
    public static void m4073d(ze4 ze4Var) {
        ye5 ye5Var;
        e06 e06Var = ze4Var.f43230f;
        if (e06Var != null) {
            e06Var.f6979h.set(g06.f10318j);
            xl7 xl7Var = e06Var.f6982k;
            if (xl7Var.f40560d.m12617h()) {
                ye5Var = xl7Var.f40560d;
                ye5 ye5Var2 = hx7.f13446a;
                xl7Var.f40560d = new ye5();
                xl7Var.f40559c.m6253g();
            } else {
                ye5Var = null;
            }
            xl7Var.m12234b();
            hj1 hj1Var = e06Var.f6972a;
            hj1Var.f12889y = null;
            if (ye5Var != null) {
                hj1Var.f12870C.f40567k = ye5Var;
                hj1Var.f12872E = (byte) 2;
            }
            ze4Var.f43230f = null;
            hj1 hj1Var2 = ze4Var.f43227c;
            if (hj1Var2 != null) {
                hj1Var2.m4553m();
            }
            ze4Var.f43227c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4074a(ze4 ze4Var, boolean z) {
        e06 e06Var = ze4Var.f43230f;
        if (e06Var != null) {
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                te4 te4Var = this.f11008i;
                te4Var.f33856y = true;
                if (z) {
                    while (!e06Var.m2721c()) {
                        e06Var.m2723e(new bf2((byte) 24));
                    }
                }
                e06Var.m2719a();
                ze4Var.f43230f = null;
                te4Var.f33856y = false;
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            } catch (Throwable th) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // p000.bi1
    /* JADX INFO: renamed from: b */
    public final void mo1173b() {
        hj1 hj1Var;
        te4 te4Var = this.f11008i;
        te4Var.f33856y = true;
        xe5 xe5Var = this.f11013n;
        Object[] objArr = xe5Var.f40202c;
        long[] jArr = xe5Var.f40200a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (hj1Var = ((ze4) objArr[(i << 3) + i3]).f43227c) != null) {
                            hj1Var.m4553m();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        te4Var.m10221S();
        te4Var.f33856y = false;
        xe5Var.m12110a();
        this.f11014o.m12110a();
        this.f11022w = 0;
        this.f11021v = 0;
        this.f11017r.m12110a();
        m4078h();
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: c */
    public final void mo1174c() {
        m4079i(true);
    }

    /* JADX INFO: renamed from: e */
    public final um8 m4075e(Object obj) {
        return !this.f11008i.m10213K() ? new ef4() : new ff4(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m4076f(int i) {
        boolean z;
        boolean z2 = false;
        this.f11021v = 0;
        List listM10246o = this.f11008i.m10246o();
        ne5 ne5Var = (ne5) listM10246o;
        int i2 = (((kf5) ne5Var.f23723j).f17778k - this.f11022w) - 1;
        if (i <= i2) {
            this.f11018s.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objM12116g = this.f11013n.m12116g((te4) ne5Var.get(i3));
                    objM12116g.getClass();
                    ((qe5) this.f11018s.f40624j).m8702a(((ze4) objM12116g).f43225a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f11010k.mo3114c(this.f11018s);
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            z = false;
            while (i2 >= i) {
                try {
                    te4 te4Var = (te4) ((ne5) listM10246o).get(i2);
                    Object objM12116g2 = this.f11013n.m12116g(te4Var);
                    objM12116g2.getClass();
                    ze4 ze4Var = (ze4) objM12116g2;
                    Object obj = ze4Var.f43225a;
                    if (((qe5) this.f11018s.f40624j).m8704c(obj)) {
                        this.f11021v++;
                        if (((Boolean) ze4Var.f43231g.getValue()).booleanValue()) {
                            xe4 xe4Var = te4Var.f33829O;
                            r15 r15Var = xe4Var.f40198p;
                            re4 re4Var = re4.f30361k;
                            r15Var.f29757t = re4Var;
                            ev4 ev4Var = xe4Var.f40199q;
                            if (ev4Var != null) {
                                ev4Var.f8459r = re4Var;
                            }
                            m4082l(ze4Var, false);
                            if (ze4Var.f43232h) {
                                z = true;
                            }
                        }
                    } else {
                        te4 te4Var2 = this.f11008i;
                        te4Var2.f33856y = true;
                        this.f11013n.m12120k(te4Var);
                        hj1 hj1Var = ze4Var.f43227c;
                        if (hj1Var != null) {
                            hj1Var.m4553m();
                        }
                        this.f11008i.m10222T(i2, 1);
                        te4Var2.f33856y = false;
                    }
                    this.f11014o.m12120k(obj);
                    i2--;
                } catch (Throwable th) {
                    gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                    throw th;
                }
            }
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
        } else {
            z = false;
        }
        if (z) {
            synchronized (sd8.f32154c) {
                ye5 ye5Var = sd8.f32161j.f4177h;
                if (ye5Var != null && ye5Var.m12617h()) {
                    z2 = true;
                }
            }
            if (z2) {
                sd8.m9756c();
            }
        }
        m4078h();
    }

    /* JADX INFO: renamed from: g */
    public final void m4077g(Object obj) {
        m4078h();
        te4 te4Var = (te4) this.f11017r.m12120k(obj);
        te4 te4Var2 = this.f11008i;
        if (te4Var != null) {
            if (this.f11022w <= 0) {
                sy3.m9965b("No pre-composed items to dispose");
            }
            int iM6255i = ((kf5) ((ne5) te4Var2.m10246o()).f23723j).m6255i(te4Var);
            if (iM6255i < ((kf5) ((ne5) te4Var2.m10246o()).f23723j).f17778k - this.f11022w) {
                sy3.m9965b("Item is not in pre-composed item range");
            }
            this.f11021v++;
            this.f11022w--;
            ze4 ze4Var = (ze4) this.f11013n.m12116g(te4Var);
            if (ze4Var != null) {
                m4073d(ze4Var);
            }
            int i = (((kf5) ((ne5) te4Var2.m10246o()).f23723j).f17778k - this.f11022w) - this.f11021v;
            m4080j(iM6255i, i);
            m4076f(i);
        }
        if (this.f11020u.m6254h(obj)) {
            te4.m10200Y(te4Var2, true, 6);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4078h() {
        int i = ((kf5) ((ne5) this.f11008i.m10246o()).f23723j).f17778k;
        int i2 = this.f11013n.f40204e;
        if (i2 != i) {
            sy3.m9964a("Inconsistency between the count of nodes tracked by the state (" + i2 + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        int i3 = this.f11021v;
        int i4 = this.f11022w;
        if ((i - i3) - i4 < 0) {
            StringBuilder sbM10178u = tc5.m10178u("Incorrect state. Total children ", i, ". Reusable children ", i3, ". Precomposed children ");
            sbM10178u.append(i4);
            sy3.m9964a(sbM10178u.toString());
        }
        int i5 = this.f11017r.f40204e;
        int i6 = this.f11022w;
        if (i5 == i6) {
            return;
        }
        sy3.m9964a("Incorrect state. Precomposed children " + i6 + ". Map size " + i5);
    }

    /* JADX INFO: renamed from: i */
    public final void m4079i(boolean z) {
        this.f11022w = 0;
        this.f11017r.m12110a();
        List listM10246o = this.f11008i.m10246o();
        int i = ((kf5) ((ne5) listM10246o).f23723j).f17778k;
        if (this.f11021v != i) {
            this.f11021v = i;
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    te4 te4Var = (te4) ((ne5) listM10246o).get(i2);
                    ze4 ze4Var = (ze4) this.f11013n.m12116g(te4Var);
                    if (ze4Var != null && ((Boolean) ze4Var.f43231g.getValue()).booleanValue()) {
                        xe4 xe4Var = te4Var.f33829O;
                        r15 r15Var = xe4Var.f40198p;
                        re4 re4Var = re4.f30361k;
                        r15Var.f29757t = re4Var;
                        ev4 ev4Var = xe4Var.f40199q;
                        if (ev4Var != null) {
                            ev4Var.f8459r = re4Var;
                        }
                        m4082l(ze4Var, z);
                        ze4Var.f43225a = zl5.f43562w;
                    }
                } catch (Throwable th) {
                    gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                    throw th;
                }
            }
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            this.f11014o.m12110a();
        }
        m4078h();
    }

    /* JADX INFO: renamed from: j */
    public final void m4080j(int i, int i2) {
        te4 te4Var = this.f11008i;
        te4Var.f33856y = true;
        te4Var.m10217O(i, i2, 1);
        te4Var.f33856y = false;
    }

    /* JADX INFO: renamed from: k */
    public final void m4081k(Object obj, m83 m83Var, boolean z) {
        te4 te4Var = this.f11008i;
        if (te4Var.m10213K()) {
            m4078h();
            if (this.f11014o.m12112c(obj)) {
                return;
            }
            this.f11019t.m12120k(obj);
            xe5 xe5Var = this.f11017r;
            Object objM12116g = xe5Var.m12116g(obj);
            if (objM12116g == null) {
                objM12116g = m4084n(obj);
                if (objM12116g != null) {
                    m4080j(((kf5) ((ne5) te4Var.m10246o()).f23723j).m6255i(objM12116g), ((kf5) ((ne5) te4Var.m10246o()).f23723j).f17778k);
                    this.f11022w++;
                } else {
                    int i = ((kf5) ((ne5) te4Var.m10246o()).f23723j).f17778k;
                    te4 te4Var2 = new te4(2);
                    te4Var.f33856y = true;
                    te4Var.m10205C(i, te4Var2);
                    te4Var.f33856y = false;
                    this.f11022w++;
                    objM12116g = te4Var2;
                }
                xe5Var.m12122m(obj, objM12116g);
            }
            m4083m((te4) objM12116g, obj, z, m83Var);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4082l(ze4 ze4Var, boolean z) {
        hj1 hj1Var;
        if (z || !ze4Var.f43232h) {
            ze4Var.f43231g = i15.m4847q(Boolean.FALSE);
        } else {
            ze4Var.f43231g.setValue(Boolean.FALSE);
        }
        if (ze4Var.f43230f != null) {
            m4073d(ze4Var);
            return;
        }
        if (z) {
            hj1 hj1Var2 = ze4Var.f43227c;
            if (hj1Var2 != null) {
                hj1Var2.m4552l();
                return;
            }
            return;
        }
        cv5 outOfFrameExecutor = we4.m11489a(this.f11008i).getOutOfFrameExecutor();
        if (outOfFrameExecutor != null) {
            ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) outOfFrameExecutor).m6840I(new xh2(ze4Var, (byte) 20));
        } else {
            if (ze4Var.f43232h || (hj1Var = ze4Var.f43227c) == null) {
                return;
            }
            hj1Var.m4552l();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008b A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:41:0x0073, B:44:0x007f, B:53:0x00a5, B:55:0x00b5, B:58:0x00ca, B:60:0x00ce, B:71:0x0111, B:61:0x00db, B:62:0x00e6, B:64:0x00ea, B:66:0x00ff, B:69:0x0108, B:68:0x0103, B:70:0x010e, B:56:0x00b8, B:50:0x008b, B:51:0x0098, B:74:0x011b, B:75:0x0125), top: B:79:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0098 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:41:0x0073, B:44:0x007f, B:53:0x00a5, B:55:0x00b5, B:58:0x00ca, B:60:0x00ce, B:71:0x0111, B:61:0x00db, B:62:0x00e6, B:64:0x00ea, B:66:0x00ff, B:69:0x0108, B:68:0x0103, B:70:0x010e, B:56:0x00b8, B:50:0x008b, B:51:0x0098, B:74:0x011b, B:75:0x0125), top: B:79:0x0073 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: m */
    public final void m4083m(te4 te4Var, Object obj, boolean z, m83 m83Var) {
        boolean z2;
        hj1 hj1Var;
        xe5 xe5Var = this.f11013n;
        Object objM12116g = xe5Var.m12116g(te4Var);
        Object obj2 = objM12116g;
        if (objM12116g == null) {
            bh1 bh1Var = C0823w5.f38212g;
            ze4 ze4Var = new ze4();
            ze4Var.f43225a = obj;
            ze4Var.f43226b = bh1Var;
            ze4Var.f43227c = null;
            ze4Var.f43231g = i15.m4847q(Boolean.TRUE);
            xe5Var.m12122m(te4Var, ze4Var);
            obj2 = ze4Var;
        }
        ze4 ze4Var2 = (ze4) obj2;
        boolean z3 = ze4Var2.f43226b != m83Var;
        if (ze4Var2.f43230f != null) {
            if (z3) {
                m4073d(ze4Var2);
            } else if (z) {
                return;
            } else {
                m4074a(ze4Var2, true);
            }
        }
        hj1 hj1Var2 = ze4Var2.f43227c;
        if (hj1Var2 != null) {
            synchronized (hj1Var2.f12876l) {
                z2 = hj1Var2.f12886v.f40204e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || ze4Var2.f43228d) {
            ze4Var2.f43226b = m83Var;
            if (ze4Var2.f43230f != null) {
                sy3.m9964a("new subcompose call while paused composition is still active");
            }
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                te4 te4Var2 = this.f11008i;
                te4Var2.f33856y = true;
                hj1 hj1Var3 = ze4Var2.f43227c;
                cj1 cj1Var = this.f11009j;
                if (cj1Var == null) {
                    sy3.m9966c("parent composition reference not set");
                    throw new sf1();
                }
                if (hj1Var3 == null) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = kq9.f18501a;
                        hj1Var = new hj1(cj1Var, new lb9(te4Var));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = kq9.f18501a;
                        hj1Var = new hj1(cj1Var, new lb9(te4Var));
                    }
                    hj1Var3 = hj1Var;
                } else {
                    if (hj1Var3.f12872E == 3) {
                        if (z) {
                            ViewGroup.LayoutParams layoutParams3 = kq9.f18501a;
                            hj1Var = new hj1(cj1Var, new lb9(te4Var));
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = kq9.f18501a;
                            hj1Var = new hj1(cj1Var, new lb9(te4Var));
                        }
                        hj1Var3 = hj1Var;
                    }
                }
                ze4Var2.f43227c = hj1Var3;
                m83 bh1Var2 = ze4Var2.f43226b;
                if (we4.m11489a(this.f11008i).getOutOfFrameExecutor() != null) {
                    ze4Var2.f43232h = false;
                } else {
                    ze4Var2.f43232h = true;
                    bh1Var2 = new bh1(1524156494, true, new iw3((Object) ze4Var2, (Object) bh1Var2, (byte) 2));
                }
                if (z) {
                    if (ze4Var2.f43229e) {
                        hj1Var3.m4549i();
                        hj1Var3.m4557q();
                        ze4Var2.f43230f = hj1Var3.m4551k(true, bh1Var2);
                    } else {
                        ze4Var2.f43230f = hj1Var3.m4551k(hj1Var3.m4549i(), bh1Var2);
                    }
                } else if (ze4Var2.f43229e) {
                    hj1Var3.m4549i();
                    hj1Var3.m4557q();
                    k93 k93Var = hj1Var3.f12871D;
                    k93Var.f17497z = 0;
                    k93Var.f17496y = true;
                    hj1Var3.f12873i.mo1748a(hj1Var3, bh1Var2);
                    if (k93Var.f17456F || k93Var.f17497z != 0) {
                        yu6.m12719a("Cannot disable reuse from root if it was caused by other groups");
                    }
                    k93Var.f17497z = -1;
                    k93Var.f17496y = false;
                } else {
                    hj1Var3.m4540A(bh1Var2);
                }
                ze4Var2.f43229e = false;
                te4Var2.f33856y = false;
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                ze4Var2.f43228d = false;
            } catch (Throwable th) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final te4 m4084n(Object obj) {
        xe5 xe5Var;
        int i;
        if (this.f11021v == 0) {
            return null;
        }
        ne5 ne5Var = (ne5) this.f11008i.m10246o();
        int i2 = ((kf5) ne5Var.f23723j).f17778k - this.f11022w;
        int i3 = i2 - this.f11021v;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            xe5Var = this.f11013n;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objM12116g = xe5Var.m12116g((te4) ne5Var.get(i5));
            objM12116g.getClass();
            if (z14.m12812k(((ze4) objM12116g).f43225a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objM12116g2 = xe5Var.m12116g((te4) ne5Var.get(i4));
                objM12116g2.getClass();
                ze4 ze4Var = (ze4) objM12116g2;
                Object obj2 = ze4Var.f43225a;
                if (obj2 == zl5.f43562w || this.f11010k.mo3119g(obj, obj2)) {
                    ze4Var.f43225a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            m4080j(i5, i3);
        }
        this.f11021v--;
        te4 te4Var = (te4) ne5Var.get(i3);
        Object objM12116g3 = xe5Var.m12116g(te4Var);
        objM12116g3.getClass();
        ze4 ze4Var2 = (ze4) objM12116g3;
        ze4Var2.f43231g = i15.m4847q(Boolean.TRUE);
        ze4Var2.f43229e = true;
        ze4Var2.f43228d = true;
        return te4Var;
    }
}
