package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class y96 {
    public static final x96 Companion = new x96();

    /* JADX INFO: renamed from: p */
    public static final kf4[] f41551p;

    /* JADX INFO: renamed from: a */
    public final String f41552a;

    /* JADX INFO: renamed from: b */
    public final List f41553b;

    /* JADX INFO: renamed from: c */
    public final List f41554c;

    /* JADX INFO: renamed from: d */
    public final int f41555d;

    /* JADX INFO: renamed from: e */
    public final long f41556e;

    /* JADX INFO: renamed from: f */
    public final long f41557f;

    /* JADX INFO: renamed from: g */
    public final boolean f41558g;

    /* JADX INFO: renamed from: h */
    public final String f41559h;

    /* JADX INFO: renamed from: i */
    public final boolean f41560i;

    /* JADX INFO: renamed from: j */
    public final s96 f41561j;

    /* JADX INFO: renamed from: k */
    public final kb6 f41562k;

    /* JADX INFO: renamed from: l */
    public final boolean f41563l;

    /* JADX INFO: renamed from: m */
    public final List f41564m;

    /* JADX INFO: renamed from: n */
    public final r26 f41565n;

    /* JADX INFO: renamed from: o */
    public final g96 f41566o;

    static {
        q26 q26Var = r26.Companion;
        jb6 jb6Var = kb6.Companion;
        ci5 ci5Var = new ci5((byte) 29);
        hj4 hj4Var = hj4.f12910j;
        f41551p = new kf4[]{null, o99.m7840K(hj4Var, ci5Var), o99.m7840K(hj4Var, new v96((byte) 0)), null, null, null, null, null, null, o99.m7840K(hj4Var, new v96((byte) 1)), null, null, o99.m7840K(hj4Var, new v96((byte) 2)), null, o99.m7840K(hj4Var, new v96((byte) 3))};
    }

    public /* synthetic */ y96(int i, String str, List list, List list2, int i2, long j, long j2, boolean z, String str2, boolean z2, s96 s96Var, kb6 kb6Var, boolean z3, List list3, r26 r26Var, g96 g96Var) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, w96.f38405a.mo24e());
            throw null;
        }
        this.f41552a = str;
        this.f41553b = list;
        this.f41554c = list2;
        this.f41555d = i2;
        if ((i & 16) == 0) {
            this.f41556e = 0L;
        } else {
            this.f41556e = j;
        }
        if ((i & 32) == 0) {
            this.f41557f = 0L;
        } else {
            this.f41557f = j2;
        }
        if ((i & 64) == 0) {
            this.f41558g = false;
        } else {
            this.f41558g = z;
        }
        if ((i & 128) == 0) {
            this.f41559h = "Off";
        } else {
            this.f41559h = str2;
        }
        if ((i & 256) == 0) {
            this.f41560i = false;
        } else {
            this.f41560i = z2;
        }
        if ((i & 512) == 0) {
            this.f41561j = null;
        } else {
            this.f41561j = s96Var;
        }
        if ((i & 1024) == 0) {
            this.f41562k = null;
        } else {
            this.f41562k = kb6Var;
        }
        if ((i & 2048) == 0) {
            this.f41563l = false;
        } else {
            this.f41563l = z3;
        }
        this.f41564m = (i & 4096) == 0 ? wn2.f38991i : list3;
        if ((i & 8192) == 0) {
            this.f41565n = null;
        } else {
            this.f41565n = r26Var;
        }
        if ((i & 16384) == 0) {
            this.f41566o = null;
        } else {
            this.f41566o = g96Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public static y96 m12548a(y96 y96Var, int i, long j, long j2, boolean z, kb6 kb6Var, r26 r26Var, int i2) {
        String str = y96Var.f41552a;
        List list = y96Var.f41553b;
        List list2 = y96Var.f41554c;
        int i3 = (i2 & 8) != 0 ? y96Var.f41555d : i;
        long j3 = (i2 & 16) != 0 ? y96Var.f41556e : j;
        long j4 = (i2 & 32) != 0 ? y96Var.f41557f : j2;
        boolean z2 = y96Var.f41558g;
        int i4 = i3;
        long j5 = j3;
        long j6 = j4;
        String str2 = y96Var.f41559h;
        boolean z3 = (i2 & 256) != 0 ? y96Var.f41560i : z;
        s96 s96Var = y96Var.f41561j;
        kb6 kb6Var2 = (i2 & 1024) != 0 ? y96Var.f41562k : kb6Var;
        boolean z4 = y96Var.f41563l;
        boolean z5 = z3;
        kb6 kb6Var3 = kb6Var2;
        List list3 = y96Var.f41564m;
        r26 r26Var2 = (i2 & 8192) != 0 ? y96Var.f41565n : r26Var;
        g96 g96Var = y96Var.f41566o;
        y96Var.getClass();
        str.getClass();
        list.getClass();
        list2.getClass();
        str2.getClass();
        list3.getClass();
        return new y96(str, list, list2, i4, j5, j6, z2, str2, z5, s96Var, kb6Var3, z4, list3, r26Var2, g96Var);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bc A[EDGE_INSN: B:120:0x01bc->B:121:0x01bf BREAK  A[LOOP:1: B:32:0x007c->B:128:?]] */
    /* JADX WARN: Code duplicated, block: B:127:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[LOOP:1: B:32:0x007c->B:128:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01bf A[ADDED_TO_REGION, EDGE_INSN: B:138:0x01bf->B:121:0x01bf BREAK  A[LOOP:1: B:32:0x007c->B:128:?], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0115  */
    /* JADX WARN: Code duplicated, block: B:71:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x012d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0131  */
    /* JADX WARN: Code duplicated, block: B:80:0x013b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0143  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:86:0x014d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0157  */
    /* JADX WARN: Code duplicated, block: B:91:0x0165  */
    /* JADX WARN: Code duplicated, block: B:96:0x0172  */
    /* JADX INFO: renamed from: b */
    public final boolean m12549b() {
        int i;
        cq2 cq2Var;
        C0002a1 c0002a1;
        kb6 kb6Var;
        List<f26> list;
        r26 r26Var;
        g96 g96Var;
        Long l;
        vb6 vb6Var;
        ob6 ob6Var;
        ub6 ub6Var;
        if (!nl8.m7654p0(this.f41552a)) {
            List<da6> list2 = this.f41553b;
            if (!list2.isEmpty()) {
                List list3 = this.f41554c;
                if (list3.size() == list2.size() && xb1.m12040T0(xb1.m12044X0(list3)).size() == list2.size()) {
                    if (list3.isEmpty()) {
                        int size = list3.size();
                        i = this.f41555d;
                        if (i >= 0) {
                            cq2Var.getClass();
                            c0002a1 = new C0002a1(cq2Var, (byte) 0);
                            while (c0002a1.hasNext()) {
                                if (z14.m12812k(((t96) c0002a1.next()).name(), this.f41559h)) {
                                    if (qr4.m8920w(this.f41561j)) {
                                        break;
                                    }
                                    if (list2.isEmpty()) {
                                        for (da6 da6Var : list2) {
                                            if (!nl8.m7654p0(da6Var.f5773a.f15651a)) {
                                                break;
                                            }
                                            break;
                                        }
                                        kb6Var = this.f41562k;
                                        if (kb6Var == null) {
                                            if (!nl8.m7654p0(kb6Var.f17566a)) {
                                                vb6Var = kb6Var.f17567b;
                                                if (vb6Var instanceof ub6) {
                                                    if (vb6Var instanceof rb6) {
                                                        if (vb6Var instanceof ob6) {
                                                            fr2.m3615n();
                                                            break;
                                                        }
                                                        ob6Var = (ob6) vb6Var;
                                                        if (!nl8.m7654p0(ob6Var.f25142a)) {
                                                            break;
                                                        }
                                                        list = this.f41564m;
                                                        if (list == null) {
                                                            for (f26 f26Var : list) {
                                                                if (nl8.m7654p0(f26Var.f8753a)) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                            r26Var = this.f41565n;
                                                            if (r26Var != null) {
                                                            }
                                                        }
                                                        while (r0.hasNext()) {
                                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        r26Var = this.f41565n;
                                                        if (r26Var != null) {
                                                        }
                                                    }
                                                    if (!nl8.m7654p0(((rb6) vb6Var).f30270a)) {
                                                        break;
                                                    }
                                                    list = this.f41564m;
                                                    if (list == null) {
                                                        while (r0.hasNext()) {
                                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        r26Var = this.f41565n;
                                                        if (r26Var != null) {
                                                        }
                                                    }
                                                    while (r0.hasNext()) {
                                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    r26Var = this.f41565n;
                                                    if (r26Var != null) {
                                                    }
                                                }
                                                ub6Var = (ub6) vb6Var;
                                                if (!nl8.m7654p0(ub6Var.f35387a)) {
                                                    break;
                                                }
                                                list = this.f41564m;
                                                if (list == null) {
                                                    while (r0.hasNext()) {
                                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    r26Var = this.f41565n;
                                                    if (r26Var != null) {
                                                    }
                                                }
                                                while (r0.hasNext()) {
                                                    if (nl8.m7654p0(f26Var.f8753a)) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                r26Var = this.f41565n;
                                                if (r26Var != null) {
                                                }
                                            }
                                            break;
                                        }
                                        list = this.f41564m;
                                        if (list == null) {
                                            while (r0.hasNext()) {
                                                if (nl8.m7654p0(f26Var.f8753a)) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            r26Var = this.f41565n;
                                            if (r26Var != null) {
                                            }
                                        }
                                        while (r0.hasNext()) {
                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                        r26Var = this.f41565n;
                                        if (r26Var != null) {
                                        }
                                    }
                                    kb6Var = this.f41562k;
                                    if (kb6Var == null) {
                                        if (!nl8.m7654p0(kb6Var.f17566a)) {
                                            break;
                                        }
                                        vb6Var = kb6Var.f17567b;
                                        if (vb6Var instanceof ub6) {
                                            if (vb6Var instanceof rb6) {
                                                if (vb6Var instanceof ob6) {
                                                    fr2.m3615n();
                                                    break;
                                                }
                                                ob6Var = (ob6) vb6Var;
                                                if (!nl8.m7654p0(ob6Var.f25142a)) {
                                                    break;
                                                }
                                                list = this.f41564m;
                                                if (list == null) {
                                                    while (r0.hasNext()) {
                                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    r26Var = this.f41565n;
                                                    if (r26Var != null) {
                                                    }
                                                }
                                                while (r0.hasNext()) {
                                                    if (nl8.m7654p0(f26Var.f8753a)) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                r26Var = this.f41565n;
                                                if (r26Var != null) {
                                                }
                                            }
                                            if (!nl8.m7654p0(((rb6) vb6Var).f30270a)) {
                                                break;
                                            }
                                            list = this.f41564m;
                                            if (list == null) {
                                                while (r0.hasNext()) {
                                                    if (nl8.m7654p0(f26Var.f8753a)) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                r26Var = this.f41565n;
                                                if (r26Var != null) {
                                                }
                                            }
                                            while (r0.hasNext()) {
                                                if (nl8.m7654p0(f26Var.f8753a)) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            r26Var = this.f41565n;
                                            if (r26Var != null) {
                                            }
                                        }
                                        ub6Var = (ub6) vb6Var;
                                        if (!nl8.m7654p0(ub6Var.f35387a)) {
                                            break;
                                        }
                                        list = this.f41564m;
                                        if (list == null) {
                                            while (r0.hasNext()) {
                                                if (nl8.m7654p0(f26Var.f8753a)) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            r26Var = this.f41565n;
                                            if (r26Var != null) {
                                            }
                                        }
                                        while (r0.hasNext()) {
                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                        r26Var = this.f41565n;
                                        if (r26Var != null) {
                                        }
                                    }
                                    list = this.f41564m;
                                    if (list == null) {
                                        while (r0.hasNext()) {
                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                        r26Var = this.f41565n;
                                        if (r26Var != null) {
                                        }
                                    }
                                    while (r0.hasNext()) {
                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                            break;
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    r26Var = this.f41565n;
                                    if (r26Var != null) {
                                    }
                                }
                            }
                        }
                    } else {
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            if (iIntValue < 0 || iIntValue >= list2.size()) {
                            }
                        }
                        int size2 = list3.size();
                        i = this.f41555d;
                        if (i >= 0 && i < size2 && this.f41556e >= 0 && this.f41557f >= 0 && ((cq2Var = t96.f33586m) == null || !cq2Var.isEmpty())) {
                            cq2Var.getClass();
                            c0002a1 = new C0002a1(cq2Var, (byte) 0);
                            while (c0002a1.hasNext()) {
                                if (z14.m12812k(((t96) c0002a1.next()).name(), this.f41559h)) {
                                    if (qr4.m8920w(this.f41561j)) {
                                        break;
                                    }
                                    if (list2.isEmpty()) {
                                        kb6Var = this.f41562k;
                                        if (kb6Var == null) {
                                            if (!nl8.m7654p0(kb6Var.f17566a)) {
                                                break;
                                            }
                                            vb6Var = kb6Var.f17567b;
                                            if (vb6Var instanceof ub6) {
                                                if (vb6Var instanceof rb6) {
                                                    if (vb6Var instanceof ob6) {
                                                        fr2.m3615n();
                                                        break;
                                                    }
                                                    ob6Var = (ob6) vb6Var;
                                                    if (!nl8.m7654p0(ob6Var.f25142a)) {
                                                        break;
                                                    }
                                                    list = this.f41564m;
                                                    if (list == null) {
                                                        while (r0.hasNext()) {
                                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        r26Var = this.f41565n;
                                                        if (r26Var != null) {
                                                        }
                                                    }
                                                    while (r0.hasNext()) {
                                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    r26Var = this.f41565n;
                                                    if (r26Var != null) {
                                                    }
                                                }
                                                if (!nl8.m7654p0(((rb6) vb6Var).f30270a)) {
                                                    break;
                                                }
                                                list = this.f41564m;
                                                if (list == null) {
                                                    while (r0.hasNext()) {
                                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    r26Var = this.f41565n;
                                                    if (r26Var != null) {
                                                    }
                                                }
                                                while (r0.hasNext()) {
                                                    if (nl8.m7654p0(f26Var.f8753a)) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                r26Var = this.f41565n;
                                                if (r26Var != null) {
                                                }
                                            }
                                            ub6Var = (ub6) vb6Var;
                                            if (!nl8.m7654p0(ub6Var.f35387a)) {
                                                break;
                                            }
                                            list = this.f41564m;
                                            if (list == null) {
                                                while (r0.hasNext()) {
                                                    if (nl8.m7654p0(f26Var.f8753a)) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                r26Var = this.f41565n;
                                                if (r26Var != null) {
                                                }
                                            }
                                            while (r0.hasNext()) {
                                                if (nl8.m7654p0(f26Var.f8753a)) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            r26Var = this.f41565n;
                                            if (r26Var != null) {
                                            }
                                        }
                                        list = this.f41564m;
                                        if (list == null) {
                                            while (r0.hasNext()) {
                                                if (nl8.m7654p0(f26Var.f8753a)) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            r26Var = this.f41565n;
                                            if (r26Var != null) {
                                            }
                                        }
                                        while (r0.hasNext()) {
                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                        r26Var = this.f41565n;
                                        if (r26Var != null) {
                                        }
                                    }
                                    while (r0.hasNext()) {
                                        if (!nl8.m7654p0(da6Var.f5773a.f15651a) || nl8.m7654p0(da6Var.f5773a.f15652b) || !qr4.m8919v(da6Var.f5774b) || !qr4.m8919v(da6Var.f5775c.f26820b) || !qr4.m8920w(da6Var.f5777e) || !qr4.m8919v(da6Var.f5778f)) {
                                            break;
                                        }
                                    }
                                    kb6Var = this.f41562k;
                                    if (kb6Var == null) {
                                        if (!nl8.m7654p0(kb6Var.f17566a) && qr4.m8919v(kb6Var.f17568c) && !nl8.m7654p0(kb6Var.f17569d)) {
                                            vb6Var = kb6Var.f17567b;
                                            if (vb6Var instanceof ub6) {
                                                if (vb6Var instanceof rb6) {
                                                    if (vb6Var instanceof ob6) {
                                                        fr2.m3615n();
                                                        break;
                                                    }
                                                    ob6Var = (ob6) vb6Var;
                                                    if (!nl8.m7654p0(ob6Var.f25142a) || nl8.m7654p0(ob6Var.f25143b)) {
                                                        break;
                                                        break;
                                                    }
                                                    list = this.f41564m;
                                                    if (list == null) {
                                                        while (r0.hasNext()) {
                                                            if (nl8.m7654p0(f26Var.f8753a)) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        r26Var = this.f41565n;
                                                        if (r26Var != null) {
                                                        }
                                                    }
                                                    while (r0.hasNext()) {
                                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    r26Var = this.f41565n;
                                                    if (r26Var != null) {
                                                    }
                                                }
                                                if (!nl8.m7654p0(((rb6) vb6Var).f30270a)) {
                                                    break;
                                                }
                                                list = this.f41564m;
                                                if (list == null) {
                                                    while (r0.hasNext()) {
                                                        if (nl8.m7654p0(f26Var.f8753a)) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    r26Var = this.f41565n;
                                                    if (r26Var != null) {
                                                    }
                                                }
                                                while (r0.hasNext()) {
                                                    if (nl8.m7654p0(f26Var.f8753a)) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                r26Var = this.f41565n;
                                                if (r26Var != null) {
                                                }
                                            }
                                            ub6Var = (ub6) vb6Var;
                                            if (!nl8.m7654p0(ub6Var.f35387a) || nl8.m7654p0(ub6Var.f35388b)) {
                                                break;
                                                break;
                                            }
                                            list = this.f41564m;
                                            if (list == null) {
                                                while (r0.hasNext()) {
                                                    if (nl8.m7654p0(f26Var.f8753a)) {
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                r26Var = this.f41565n;
                                                if (r26Var != null) {
                                                }
                                            }
                                            while (r0.hasNext()) {
                                                if (nl8.m7654p0(f26Var.f8753a)) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            r26Var = this.f41565n;
                                            if (r26Var != null) {
                                            }
                                        }
                                        break;
                                        break;
                                        break;
                                    }
                                    list = this.f41564m;
                                    if (list == null && list.isEmpty()) {
                                        r26Var = this.f41565n;
                                        return r26Var != null ? true : true;
                                    }
                                    while (r0.hasNext()) {
                                        if (nl8.m7654p0(f26Var.f8753a) || nl8.m7654p0(f26Var.f8754b)) {
                                            break;
                                        }
                                    }
                                    r26Var = this.f41565n;
                                    if ((r26Var != null || (!nl8.m7654p0(r26Var.f29805a) && !nl8.m7654p0(r26Var.f29806b) && !nl8.m7654p0(r26Var.f29808d) && qr4.m8919v(r26Var.f29809e) && r26Var.f29811g >= 0 && (((l = r26Var.f29810f) == null || l.longValue() >= 0) && r26Var.f29817m >= 0 && r26Var.f29818n >= 0))) && ((g96Var = this.f41566o) == null || g96Var.isValid())) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y96)) {
            return false;
        }
        y96 y96Var = (y96) obj;
        return z14.m12812k(this.f41552a, y96Var.f41552a) && z14.m12812k(this.f41553b, y96Var.f41553b) && z14.m12812k(this.f41554c, y96Var.f41554c) && this.f41555d == y96Var.f41555d && this.f41556e == y96Var.f41556e && this.f41557f == y96Var.f41557f && this.f41558g == y96Var.f41558g && z14.m12812k(this.f41559h, y96Var.f41559h) && this.f41560i == y96Var.f41560i && z14.m12812k(this.f41561j, y96Var.f41561j) && z14.m12812k(this.f41562k, y96Var.f41562k) && this.f41563l == y96Var.f41563l && z14.m12812k(this.f41564m, y96Var.f41564m) && z14.m12812k(this.f41565n, y96Var.f41565n) && z14.m12812k(this.f41566o, y96Var.f41566o);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11684c(wv8.m11683b(tc5.m10161d(tc5.m10161d(tc5.m10160c(this.f41555d, wv8.m11682a(wv8.m11682a(this.f41552a.hashCode() * 31, 31, this.f41553b), 31, this.f41554c), 31), 31, this.f41556e), 31, this.f41557f), 31, this.f41558g), this.f41559h, 31), 31, this.f41560i);
        s96 s96Var = this.f41561j;
        int iHashCode = (iM11683b + (s96Var == null ? 0 : s96Var.hashCode())) * 31;
        kb6 kb6Var = this.f41562k;
        int iM11682a = wv8.m11682a(wv8.m11683b((iHashCode + (kb6Var == null ? 0 : kb6Var.hashCode())) * 31, 31, this.f41563l), 31, this.f41564m);
        r26 r26Var = this.f41565n;
        int iHashCode2 = (iM11682a + (r26Var == null ? 0 : r26Var.hashCode())) * 31;
        g96 g96Var = this.f41566o;
        return iHashCode2 + (g96Var != null ? g96Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackSession(queueId=");
        sb.append(this.f41552a);
        sb.append(", items=");
        sb.append(this.f41553b);
        sb.append(", queueOrder=");
        sb.append(this.f41554c);
        sb.append(", currentIndex=");
        sb.append(this.f41555d);
        sb.append(", positionMs=");
        sb.append(this.f41556e);
        tc5.m10182y(sb, ", durationMs=", this.f41557f, ", shuffleEnabled=");
        tc5.m10156A(sb, this.f41558g, ", repeatMode=", this.f41559h, ", ended=");
        sb.append(this.f41560i);
        sb.append(", originalSource=");
        sb.append(this.f41561j);
        sb.append(", waveRequest=");
        sb.append(this.f41562k);
        sb.append(", waveExhausted=");
        sb.append(this.f41563l);
        sb.append(", batches=");
        sb.append(this.f41564m);
        sb.append(", personalWave=");
        sb.append(this.f41565n);
        sb.append(", continuation=");
        sb.append(this.f41566o);
        sb.append(")");
        return sb.toString();
    }

    public y96(String str, List list, List list2, int i, long j, long j2, boolean z, String str2, boolean z2, s96 s96Var, kb6 kb6Var, boolean z3, List list3, r26 r26Var, g96 g96Var) {
        str.getClass();
        list2.getClass();
        str2.getClass();
        this.f41552a = str;
        this.f41553b = list;
        this.f41554c = list2;
        this.f41555d = i;
        this.f41556e = j;
        this.f41557f = j2;
        this.f41558g = z;
        this.f41559h = str2;
        this.f41560i = z2;
        this.f41561j = s96Var;
        this.f41562k = kb6Var;
        this.f41563l = z3;
        this.f41564m = list3;
        this.f41565n = r26Var;
        this.f41566o = g96Var;
    }
}
