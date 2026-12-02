package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xq2 {

    /* JADX INFO: renamed from: e */
    public static final fv6 f40763e = new fv6("playback_equalizer_presets");

    /* JADX INFO: renamed from: f */
    public static final fv6 f40764f = new fv6("playback_equalizer_selection");

    /* JADX INFO: renamed from: a */
    public final gv1 f40765a;

    /* JADX INFO: renamed from: b */
    public final xf5 f40766b = new xf5();

    /* JADX INFO: renamed from: c */
    public final mg8 f40767c;

    /* JADX INFO: renamed from: d */
    public final se7 f40768d;

    public xq2(gv1 gv1Var) {
        this.f40765a = gv1Var;
        mg8 mg8VarM51e = a25.m51e(r86.f30131e);
        this.f40767c = mg8VarM51e;
        this.f40768d = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12298c(String str) {
        List list = r86.f30131e;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (ul8.m10755S(((r86) it.next()).f30132a, str, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static List m12299g(te5 te5Var) {
        String str = (String) te5Var.m10259c(f40763e);
        if (str != null) {
            try {
                d44 d44Var = e44.f7100d;
                d44Var.getClass();
                return (List) d44Var.m2762b(new h00(pq2.Companion.serializer(), (byte) 0), str);
            } catch (m48 unused) {
            }
        }
        return wn2.f38991i;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b2 A[PHI: r4
  0x00b2: PHI (r4v10 xf5) = (r4v4 xf5), (r4v8 xf5), (r4v11 xf5) binds: [B:40:0x00b1, B:48:0x00b2, B:36:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: a */
    public final Object m12300a(String str, s86 s86Var, pn1 pn1Var) {
        tq2 tq2Var;
        s86 s86Var2;
        String str2;
        xf5 xf5Var;
        xf5 xf5Var2;
        r86 r86Var;
        xj7 xj7Var;
        r86 r86Var2;
        xj7 xj7Var2;
        if (pn1Var instanceof tq2) {
            tq2Var = (tq2) pn1Var;
            int i = tq2Var.f34530s;
            if ((i & Integer.MIN_VALUE) != 0) {
                tq2Var.f34530s = i - Integer.MIN_VALUE;
            } else {
                tq2Var = new tq2(this, pn1Var);
            }
        } else {
            tq2Var = new tq2(this, pn1Var);
        }
        tq2 tq2Var2 = tq2Var;
        Object objM3733T = tq2Var2.f34528q;
        int i2 = tq2Var2.f34530s;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (i2 == 0) {
                    yy4.m12769w(objM3733T);
                    String string = nl8.m7639L0(str).toString();
                    if (string.length() == 0 || string.length() > 40 || m12298c(string)) {
                        return null;
                    }
                    tq2Var2.f34523l = s86Var;
                    tq2Var2.f34524m = string;
                    xf5 xf5Var3 = this.f40766b;
                    tq2Var2.f34525n = xf5Var3;
                    tq2Var2.f34530s = 1;
                    if (xf5Var3.mo11012f(tq2Var2) != ap1Var) {
                        s86Var2 = s86Var;
                        str2 = string;
                        xf5Var = xf5Var3;
                    }
                    return ap1Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xj7Var2 = tq2Var2.f34527p;
                    r86Var2 = tq2Var2.f34526o;
                    xf5Var2 = tq2Var2.f34525n;
                    try {
                        try {
                            yy4.m12769w(objM3733T);
                            m12303e((te5) objM3733T);
                            if (!xj7Var2.f40405i) {
                                r86Var2 = null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            xf5Var2.mo11013g(null);
                            throw th;
                        }
                    } catch (IOException unused) {
                    }
                    xf5Var2.mo11013g(null);
                    return r86Var2;
                }
                xf5 xf5Var4 = tq2Var2.f34525n;
                String str3 = tq2Var2.f34524m;
                s86 s86Var3 = tq2Var2.f34523l;
                yy4.m12769w(objM3733T);
                xf5Var = xf5Var4;
                str2 = str3;
                s86Var2 = s86Var3;
                gv1 gv1Var = this.f40765a;
                ix1 ix1Var = new ix1(this, r86Var, s86Var2, xj7Var, str2, (nn1) null);
                tq2Var2.f34523l = null;
                tq2Var2.f34524m = null;
                tq2Var2.f34525n = xf5Var;
                tq2Var2.f34526o = r86Var;
                tq2Var2.f34527p = xj7Var;
                tq2Var2.f34530s = 2;
                objM3733T = fy4.m3733T(gv1Var, ix1Var, tq2Var2);
                if (objM3733T != ap1Var) {
                    r86Var2 = r86Var;
                    xj7Var2 = xj7Var;
                    xf5Var2 = xf5Var;
                    m12303e((te5) objM3733T);
                    if (!xj7Var2.f40405i) {
                        r86Var2 = null;
                    }
                    xf5Var2.mo11013g(null);
                    return r86Var2;
                }
                return ap1Var;
            } catch (IOException unused2) {
                xf5Var2 = xf5Var;
            }
            r86Var = new r86(str2, s86Var2);
            xj7Var = new xj7();
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX INFO: renamed from: b */
    public final Object m12301b(r86 r86Var, pn1 pn1Var) {
        uq2 uq2Var;
        boolean z;
        r86 r86Var2;
        xf5 xf5Var;
        xq2 xq2Var;
        xj7 xj7Var;
        if (pn1Var instanceof uq2) {
            uq2Var = (uq2) pn1Var;
            int i = uq2Var.f36011q;
            if ((i & Integer.MIN_VALUE) != 0) {
                uq2Var.f36011q = i - Integer.MIN_VALUE;
            } else {
                uq2Var = new uq2(this, pn1Var);
            }
        } else {
            uq2Var = new uq2(this, pn1Var);
        }
        Object objM3733T = uq2Var.f36009o;
        ?? r1 = uq2Var.f36011q;
        nn1 nn1Var = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (r1 == 0) {
                    yy4.m12769w(objM3733T);
                    if (m12298c(r86Var.f30132a)) {
                        return Boolean.FALSE;
                    }
                    uq2Var.f36006l = r86Var;
                    xf5 xf5Var2 = this.f40766b;
                    uq2Var.f36007m = xf5Var2;
                    uq2Var.f36011q = 1;
                    if (xf5Var2.mo11012f(uq2Var) != ap1Var) {
                        r86Var2 = r86Var;
                        xf5Var = xf5Var2;
                    }
                    return ap1Var;
                }
                if (r1 == 1) {
                    xf5 xf5Var3 = uq2Var.f36007m;
                    r86 r86Var3 = uq2Var.f36006l;
                    yy4.m12769w(objM3733T);
                    r86Var2 = r86Var3;
                    xf5Var = xf5Var3;
                } else {
                    if (r1 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xj7Var = uq2Var.f36008n;
                    xf5 xf5Var4 = uq2Var.f36007m;
                    yy4.m12769w(objM3733T);
                    xq2Var = this;
                    r1 = xf5Var4;
                }
                xq2Var.m12303e((te5) objM3733T);
                z = xj7Var.f40405i;
                r1 = r1;
                Boolean boolValueOf = Boolean.valueOf(z);
                r1.mo11013g(null);
                return boolValueOf;
                xj7 xj7Var2 = new xj7();
                gv1 gv1Var = this.f40765a;
                xq2Var = this;
                C0240ge c0240ge = new C0240ge((Object) xq2Var, (Object) xj7Var2, (Object) r86Var2, nn1Var, (byte) 4);
                uq2Var.f36006l = null;
                uq2Var.f36007m = xf5Var;
                uq2Var.f36008n = xj7Var2;
                uq2Var.f36011q = 2;
                objM3733T = fy4.m3733T(gv1Var, c0240ge, uq2Var);
                if (objM3733T != ap1Var) {
                    xj7Var = xj7Var2;
                    r1 = xf5Var;
                    xq2Var.m12303e((te5) objM3733T);
                    z = xj7Var.f40405i;
                    r1 = r1;
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    r1.mo11013g(null);
                    return boolValueOf2;
                }
                return ap1Var;
            } catch (Throwable th) {
                r1.mo11013g(null);
                throw th;
            }
        } catch (IOException unused) {
            z = false;
            r1 = r1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083 A[Catch: all -> 0x00c1, TRY_ENTER, TryCatch #2 {all -> 0x00c1, blocks: (B:13:0x0029, B:24:0x005d, B:25:0x005f, B:27:0x006c, B:31:0x0083, B:32:0x0098, B:34:0x009e, B:36:0x00af, B:40:0x00b9), top: B:53:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009e A[Catch: all -> 0x00c1, TryCatch #2 {all -> 0x00c1, blocks: (B:13:0x0029, B:24:0x005d, B:25:0x005f, B:27:0x006c, B:31:0x0083, B:32:0x0098, B:34:0x009e, B:36:0x00af, B:40:0x00b9), top: B:53:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca A[PHI: r0
  0x00ca: PHI (r0v11 xf5) = (r0v4 xf5), (r0v9 xf5), (r0v12 xf5), (r0v12 xf5) binds: [B:48:0x00c9, B:52:0x00ca, B:26:0x006a, B:30:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m12302d(pn1 pn1Var) {
        vq2 vq2Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        mq2 mq2Var;
        String str;
        sq2 sq2Var;
        Iterator it;
        Object next;
        r86 r86Var;
        if (pn1Var instanceof vq2) {
            vq2Var = (vq2) pn1Var;
            int i = vq2Var.f37440o;
            if ((i & Integer.MIN_VALUE) != 0) {
                vq2Var.f37440o = i - Integer.MIN_VALUE;
            } else {
                vq2Var = new vq2(this, pn1Var);
            }
        } else {
            vq2Var = new vq2(this, pn1Var);
        }
        Object obj = vq2Var.f37438m;
        int i2 = vq2Var.f37440o;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f40766b;
                vq2Var.f37437l = xf5Var;
                vq2Var.f37440o = 1;
                if (xf5Var.mo11012f(vq2Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = vq2Var.f37437l;
                try {
                    try {
                        yy4.m12769w(obj);
                        te5 te5Var = (te5) obj;
                        m12303e(te5Var);
                        str = (String) te5Var.m10259c(f40764f);
                        if (str != null) {
                            try {
                                d44 d44Var = e44.f7100d;
                                d44Var.getClass();
                                sq2Var = (sq2) d44Var.m2762b(sq2.Companion.serializer(), str);
                            } catch (m48 unused) {
                                sq2Var = null;
                            }
                            if (sq2Var != null) {
                                s86 s86Var = new s86(sq2Var.f32729b);
                                it = ((Iterable) this.f40768d.f32186i.getValue()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    r86Var = (r86) next;
                                    if (!z14.m12812k(r86Var.f30132a, sq2Var.f32728a) && z14.m12812k(r86Var.f30133b, s86Var)) {
                                        break;
                                    }
                                }
                                mq2Var = new mq2(s86Var, (r86) next);
                            } else {
                                mq2Var = null;
                            }
                        } else {
                            mq2Var = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                } catch (IOException unused2) {
                }
                xf5Var2.mo11013g(null);
                return mq2Var;
            }
            xf5 xf5Var3 = vq2Var.f37437l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            ex2 data = this.f40765a.getData();
            vq2Var.f37437l = xf5Var;
            vq2Var.f37440o = 2;
            Object objM6767t = ld0.m6767t(data, vq2Var);
            if (objM6767t != ap1Var) {
                xf5Var2 = xf5Var;
                obj = objM6767t;
                te5 te5Var2 = (te5) obj;
                m12303e(te5Var2);
                str = (String) te5Var2.m10259c(f40764f);
                if (str != null) {
                    d44 d44Var2 = e44.f7100d;
                    d44Var2.getClass();
                    sq2Var = (sq2) d44Var2.m2762b(sq2.Companion.serializer(), str);
                    if (sq2Var != null) {
                        s86 s86Var2 = new s86(sq2Var.f32729b);
                        it = ((Iterable) this.f40768d.f32186i.getValue()).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            r86Var = (r86) next;
                            if (!z14.m12812k(r86Var.f30132a, sq2Var.f32728a)) {
                            }
                        }
                        mq2Var = new mq2(s86Var2, (r86) next);
                    } else {
                        mq2Var = null;
                    }
                } else {
                    mq2Var = null;
                }
                xf5Var2.mo11013g(null);
                return mq2Var;
            }
            return ap1Var;
        } catch (IOException unused3) {
            xf5Var2 = xf5Var;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12303e(te5 te5Var) {
        List list = r86.f30131e;
        List<pq2> listM12299g = m12299g(te5Var);
        ArrayList arrayList = new ArrayList(yb1.m12566V(listM12299g, 10));
        for (pq2 pq2Var : listM12299g) {
            pq2Var.getClass();
            arrayList.add(new r86(pq2Var.f27671a, new s86(pq2Var.f27672b)));
        }
        this.f40767c.m7181m(null, xb1.m12073x0(list, arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [xq2] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [vf5] */
    /* JADX INFO: renamed from: f */
    public final Object m12304f(s86 s86Var, r86 r86Var, pn1 pn1Var) throws Throwable {
        wq2 wq2Var;
        s86 s86Var2;
        xf5 xf5Var;
        xf5 xf5Var2;
        if (pn1Var instanceof wq2) {
            wq2Var = (wq2) pn1Var;
            int i = wq2Var.f39137q;
            if ((i & Integer.MIN_VALUE) != 0) {
                wq2Var.f39137q = i - Integer.MIN_VALUE;
            } else {
                wq2Var = new wq2(this, pn1Var);
            }
        } else {
            wq2Var = new wq2(this, pn1Var);
        }
        Object objM3733T = wq2Var.f39135o;
        int i2 = wq2Var.f39137q;
        nn1 nn1Var = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (i2 == 0) {
                    yy4.m12769w(objM3733T);
                    wq2Var.f39132l = s86Var;
                    wq2Var.f39133m = r86Var;
                    xf5 xf5Var3 = this.f40766b;
                    wq2Var.f39134n = xf5Var3;
                    wq2Var.f39137q = 1;
                    if (xf5Var3.mo11012f(wq2Var) != ap1Var) {
                        s86Var2 = s86Var;
                        xf5Var = xf5Var3;
                    }
                    return ap1Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xf5Var2 = wq2Var.f39134n;
                    try {
                        yy4.m12769w(objM3733T);
                        this = xf5Var2;
                    } catch (IOException unused) {
                        objM3733T = dc9.f5870a;
                        this = xf5Var2;
                    }
                    this.mo11013g(null);
                    return objM3733T;
                }
                xf5Var = wq2Var.f39134n;
                r86Var = wq2Var.f39133m;
                s86Var2 = wq2Var.f39132l;
                yy4.m12769w(objM3733T);
                objM3733T = dc9.f5870a;
                this = xf5Var2;
                this.mo11013g(null);
                return objM3733T;
                gv1 gv1Var = this.f40765a;
                C0872xh c0872xh = new C0872xh((Object) r86Var, (Object) s86Var2, nn1Var, (byte) 11);
                wq2Var.f39132l = null;
                wq2Var.f39133m = null;
                wq2Var.f39134n = xf5Var;
                wq2Var.f39137q = 2;
                objM3733T = fy4.m3733T(gv1Var, c0872xh, wq2Var);
                if (objM3733T != ap1Var) {
                    this = xf5Var;
                    this.mo11013g(null);
                    return objM3733T;
                }
                return ap1Var;
            } catch (IOException unused2) {
                xf5Var2 = xf5Var;
                objM3733T = dc9.f5870a;
                this = xf5Var2;
            } catch (Throwable th) {
                xf5 xf5Var4 = xf5Var;
                th = th;
                this = xf5Var4;
                this.mo11013g(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
