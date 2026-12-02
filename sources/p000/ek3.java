package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ek3 {

    /* JADX INFO: renamed from: a */
    public final Object f7868a;

    /* JADX INFO: renamed from: b */
    public final Object f7869b;

    /* JADX INFO: renamed from: c */
    public final Object f7870c;

    /* JADX INFO: renamed from: d */
    public final Object f7871d;

    /* JADX INFO: renamed from: e */
    public final Object f7872e;

    /* JADX INFO: renamed from: f */
    public final Object f7873f;

    /* JADX INFO: renamed from: g */
    public Object f7874g;

    /* JADX INFO: renamed from: h */
    public Object f7875h;

    public ek3() {
        Boolean bool = Boolean.FALSE;
        this.f7870c = i15.m4847q(bool);
        this.f7869b = new gy5(1.0f);
        this.f7871d = i15.m4847q(bool);
        this.f7872e = new gy5(1.0f);
        this.f7873f = i15.m4847q(bool);
        this.f7868a = i15.m4847q(new j79(j79.f15875b));
        this.f7874g = i15.m4847q(bool);
        this.f7875h = i15.m4847q(new bc1(bc1.f2454h));
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m2960r(ek3 ek3Var, String str, long j) {
        return z14.m12812k(((gf9) ek3Var.f7870c).mo240b(), str) && ((Number) ((gf9) ek3Var.f7871d).mo240b()).longValue() == j;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m2961t(ek3 ek3Var, String str, long j) {
        return z14.m12812k(((gf9) ek3Var.f7870c).mo240b(), str) && ((Number) ((gf9) ek3Var.f7871d).mo240b()).longValue() == j;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m2962v(ek3 ek3Var, String str, long j) {
        return z14.m12812k(((gf9) ek3Var.f7870c).mo240b(), str) && ((Number) ((gf9) ek3Var.f7871d).mo240b()).longValue() == j;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023f A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:102:0x024c A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:105:0x025d A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:112:0x029f A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02cc A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9 A[Catch: all -> 0x02eb, TryCatch #7 {all -> 0x02eb, blocks: (B:122:0x02d3, B:124:0x02d9, B:125:0x02df), top: B:154:0x02d3 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02df A[Catch: all -> 0x02eb, TRY_LEAVE, TryCatch #7 {all -> 0x02eb, blocks: (B:122:0x02d3, B:124:0x02d9, B:125:0x02df), top: B:154:0x02d3 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1 A[Catch: all -> 0x00fa, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00fa, blocks: (B:39:0x00c1, B:43:0x00e6), top: B:148:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8 A[Catch: all -> 0x02f4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x02f4, blocks: (B:37:0x00b4, B:41:0x00c8, B:47:0x00fe), top: B:142:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6 A[Catch: all -> 0x00fa, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00fa, blocks: (B:39:0x00c1, B:43:0x00e6), top: B:148:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe A[Catch: all -> 0x02f4, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x02f4, blocks: (B:37:0x00b4, B:41:0x00c8, B:47:0x00fe), top: B:142:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:53:0x0123 A[Catch: all -> 0x0139, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0139, blocks: (B:32:0x0086, B:53:0x0123, B:57:0x0131), top: B:145:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0131 A[Catch: all -> 0x0139, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0139, blocks: (B:32:0x0086, B:53:0x0123, B:57:0x0131), top: B:145:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x013d A[Catch: all -> 0x02f2, TRY_ENTER, TryCatch #0 {all -> 0x02f2, blocks: (B:50:0x011e, B:55:0x0129, B:61:0x013d, B:63:0x014c, B:69:0x0169, B:70:0x016c, B:72:0x0178, B:73:0x0181, B:66:0x0161), top: B:140:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014c A[Catch: all -> 0x02f2, TryCatch #0 {all -> 0x02f2, blocks: (B:50:0x011e, B:55:0x0129, B:61:0x013d, B:63:0x014c, B:69:0x0169, B:70:0x016c, B:72:0x0178, B:73:0x0181, B:66:0x0161), top: B:140:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0161 A[Catch: all -> 0x02f2, LOOP:2: B:62:0x014a->B:66:0x0161, LOOP_END, TryCatch #0 {all -> 0x02f2, blocks: (B:50:0x011e, B:55:0x0129, B:61:0x013d, B:63:0x014c, B:69:0x0169, B:70:0x016c, B:72:0x0178, B:73:0x0181, B:66:0x0161), top: B:140:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0169 A[Catch: all -> 0x02f2, TryCatch #0 {all -> 0x02f2, blocks: (B:50:0x011e, B:55:0x0129, B:61:0x013d, B:63:0x014c, B:69:0x0169, B:70:0x016c, B:72:0x0178, B:73:0x0181, B:66:0x0161), top: B:140:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0178 A[Catch: all -> 0x02f2, TryCatch #0 {all -> 0x02f2, blocks: (B:50:0x011e, B:55:0x0129, B:61:0x013d, B:63:0x014c, B:69:0x0169, B:70:0x016c, B:72:0x0178, B:73:0x0181, B:66:0x0161), top: B:140:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b4 A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01bc A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01d8 A[Catch: all -> 0x02ee, PHI: r0 r1 r2 r4 r10 r11 r12 r13 r14
  0x01d8: PHI (r0v23 ek3) = (r0v19 ek3), (r0v0 ek3) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r1v23 java.lang.Object) = (r1v21 java.lang.Object), (r1v1 java.lang.Object) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r2v21 long) = (r2v18 long), (r2v23 long) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r4v18 e08) = (r4v16 e08), (r4v25 e08) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r10v9 e08) = (r10v7 e08), (r10v18 e08) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r11v8 java.util.List) = (r11v6 java.util.List), (r11v9 java.util.List) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r12v6 java.lang.String) = (r12v4 java.lang.String), (r12v7 java.lang.String) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r13v11 java.lang.String) = (r13v9 java.lang.String), (r13v12 java.lang.String) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r14v6 xf5) = (r14v3 xf5), (r14v7 xf5) binds: [B:81:0x01d6, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e1 A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ea A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ff A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0238  */
    /* JADX WARN: Code duplicated, block: B:98:0x023a A[Catch: all -> 0x02ee, TryCatch #8 {all -> 0x02ee, blocks: (B:82:0x01d8, B:84:0x01e1, B:87:0x01ea, B:89:0x01ee, B:90:0x01f9, B:92:0x01ff, B:94:0x0210, B:95:0x0214, B:98:0x023a, B:100:0x023f, B:102:0x024c, B:103:0x0257, B:105:0x025d, B:107:0x026e, B:108:0x0272, B:112:0x029f, B:119:0x02cc, B:120:0x02d1, B:76:0x01ae, B:78:0x01b4, B:80:0x01bc), top: B:155:0x01ae }] */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0295, code lost:
    
        if (m2974l(r1, r2, r4, r5) != r9) goto L110;
     */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0077: MOVE (r2 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:120), block:B:30:0x0077 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2963a(p000.wb4 r22, p000.jc0 r23, p000.pn1 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ek3.m2963a(wb4, jc0, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: b */
    public final Object m2964b(nn1 nn1Var) {
        tt1 tt1Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        String str;
        long j;
        C0561p3 c0561p3;
        st1 st1Var;
        gf9 gf9Var = (gf9) this.f7871d;
        gf9 gf9Var2 = (gf9) this.f7870c;
        if (nn1Var instanceof tt1) {
            tt1Var = (tt1) nn1Var;
            int i = tt1Var.f34645q;
            if ((i & Integer.MIN_VALUE) != 0) {
                tt1Var.f34645q = i - Integer.MIN_VALUE;
            } else {
                tt1Var = new tt1(this, nn1Var);
            }
        } else {
            tt1Var = new tt1(this, nn1Var);
        }
        Object obj = tt1Var.f34643o;
        int i2 = tt1Var.f34645q;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f7874g;
                tt1Var.f34640l = xf5Var;
                tt1Var.f34645q = 1;
                if (xf5Var.mo11012f(tt1Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = tt1Var.f34642n;
                str = tt1Var.f34641m;
                xf5Var2 = tt1Var.f34640l;
                try {
                    yy4.m12769w(obj);
                    C0561p3 c0561p4 = (C0561p3) obj;
                    if (z14.m12812k(gf9Var2.mo240b(), str) || ((Number) gf9Var.mo240b()).longValue() != j || c0561p4 == null) {
                        xf5Var = xf5Var2;
                        c0561p3 = null;
                    } else {
                        m2975m(new st1(str, j, c0561p4));
                        c0561p3 = c0561p4;
                        xf5Var = xf5Var2;
                    }
                    xf5Var.mo11013g(null);
                    return c0561p3;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = tt1Var.f34640l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            str = (String) gf9Var2.mo240b();
            if (str == null) {
                c0561p3 = null;
            } else {
                long jLongValue = ((Number) gf9Var.mo240b()).longValue();
                st1 st1Var2 = (st1) this.f7875h;
                if (!z14.m12812k(st1Var2 != null ? st1Var2.f32835a : null, str) || (st1Var = (st1) this.f7875h) == null || st1Var.f32836b != jLongValue) {
                    m2975m(null);
                }
                st1 st1Var3 = (st1) this.f7875h;
                if (st1Var3 == null || (c0561p3 = st1Var3.f32837c) == null) {
                    aw1 aw1Var = (aw1) this.f7873f;
                    tt1Var.f34640l = xf5Var;
                    tt1Var.f34641m = str;
                    tt1Var.f34642n = jLongValue;
                    tt1Var.f34645q = 2;
                    Object objM649b = aw1Var.m649b(str, tt1Var);
                    if (objM649b != ap1Var) {
                        xf5Var2 = xf5Var;
                        obj = objM649b;
                        j = jLongValue;
                        C0561p3 c0561p5 = (C0561p3) obj;
                        if (z14.m12812k(gf9Var2.mo240b(), str)) {
                        }
                        xf5Var = xf5Var2;
                        c0561p3 = null;
                    }
                    return ap1Var;
                }
            }
            xf5Var.mo11013g(null);
            return c0561p3;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007a A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:13:0x0029, B:28:0x0076, B:30:0x007a), top: B:39:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m2965c(pn1 pn1Var) throws Throwable {
        nz7 nz7Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        List list;
        e08 e08Var;
        if (pn1Var instanceof nz7) {
            nz7Var = (nz7) pn1Var;
            int i = nz7Var.f24611o;
            if ((i & Integer.MIN_VALUE) != 0) {
                nz7Var.f24611o = i - Integer.MIN_VALUE;
            } else {
                nz7Var = new nz7(this, pn1Var);
            }
        } else {
            nz7Var = new nz7(this, pn1Var);
        }
        Object obj = nz7Var.f24609m;
        int i2 = nz7Var.f24611o;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f7874g;
                nz7Var.f24608l = xf5Var;
                nz7Var.f24611o = 1;
                if (xf5Var.mo11012f(nz7Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = nz7Var.f24608l;
                try {
                    yy4.m12769w(obj);
                    e08Var = (e08) obj;
                    if (e08Var != null) {
                        list = e08Var.f6992a;
                    } else {
                        list = null;
                    }
                    xf5Var2.mo11013g(null);
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = nz7Var.f24608l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            String str = (String) ((h08) this.f7870c).mo240b();
            if (str != null) {
                long jLongValue = ((Number) ((h08) this.f7868a).mo240b()).longValue();
                nz7Var.f24608l = xf5Var;
                nz7Var.f24611o = 2;
                Object objM2976n = m2976n(str, jLongValue, nz7Var);
                if (objM2976n != obj2) {
                    xf5 xf5Var4 = xf5Var;
                    obj = objM2976n;
                    xf5Var2 = xf5Var4;
                    e08Var = (e08) obj;
                    if (e08Var != null) {
                        list = e08Var.f6992a;
                    }
                    xf5Var2.mo11013g(null);
                    return list;
                }
                return obj2;
            }
            xf5Var2 = xf5Var;
            list = null;
            xf5Var2.mo11013g(null);
            return list;
        } catch (Throwable th3) {
            xf5 xf5Var5 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var5;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (r0.m2974l(r1, r2, r4, r5) == r10) goto L53;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0138 -> B:54:0x013b). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2966d(java.lang.String r17, long r18, p000.e08 r20, p000.pn1 r21) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ek3.m2966d(java.lang.String, long, e08, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m2967e(boolean z, nn1 nn1Var) {
        ut1 ut1Var;
        if (nn1Var instanceof ut1) {
            ut1Var = (ut1) nn1Var;
            int i = ut1Var.f36113n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ut1Var.f36113n = i - Integer.MIN_VALUE;
            } else {
                ut1Var = new ut1(this, nn1Var);
            }
        } else {
            ut1Var = new ut1(this, nn1Var);
        }
        Object objM2968f = ut1Var.f36111l;
        int i2 = ut1Var.f36113n;
        if (i2 == 0) {
            yy4.m12769w(objM2968f);
            ut1Var.f36113n = 1;
            objM2968f = m2968f(z, false, ut1Var);
            Object obj = ap1.f1423i;
            if (objM2968f == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM2968f);
        }
        qq7 qq7Var = (qq7) objM2968f;
        if (qq7Var instanceof pq7) {
            return new pq7(((bu1) ((pq7) qq7Var).f27693a).f3239a);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02b6 A[Catch: all -> 0x031d, TRY_LEAVE, TryCatch #5 {all -> 0x031d, blocks: (B:139:0x02fa, B:141:0x02fe, B:142:0x030f, B:146:0x0317, B:147:0x031c, B:114:0x0282, B:115:0x0287, B:117:0x0291, B:120:0x02a1, B:121:0x02b6, B:98:0x023e), top: B:162:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02fe A[Catch: all -> 0x031d, TryCatch #5 {all -> 0x031d, blocks: (B:139:0x02fa, B:141:0x02fe, B:142:0x030f, B:146:0x0317, B:147:0x031c, B:114:0x0282, B:115:0x0287, B:117:0x0291, B:120:0x02a1, B:121:0x02b6, B:98:0x023e), top: B:162:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x030f A[Catch: all -> 0x031d, TryCatch #5 {all -> 0x031d, blocks: (B:139:0x02fa, B:141:0x02fe, B:142:0x030f, B:146:0x0317, B:147:0x031c, B:114:0x0282, B:115:0x0287, B:117:0x0291, B:120:0x02a1, B:121:0x02b6, B:98:0x023e), top: B:162:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0313  */
    /* JADX WARN: Code duplicated, block: B:146:0x0317 A[Catch: all -> 0x031d, TryCatch #5 {all -> 0x031d, blocks: (B:139:0x02fa, B:141:0x02fe, B:142:0x030f, B:146:0x0317, B:147:0x031c, B:114:0x0282, B:115:0x0287, B:117:0x0291, B:120:0x02a1, B:121:0x02b6, B:98:0x023e), top: B:162:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb A[Catch: all -> 0x0330, TryCatch #0 {all -> 0x0330, blocks: (B:89:0x01f9, B:91:0x0203, B:93:0x0211, B:95:0x0224, B:79:0x01a9, B:81:0x01b5, B:83:0x01c3, B:86:0x01c9, B:101:0x0247, B:103:0x024b, B:106:0x025a, B:108:0x0260, B:111:0x0266, B:124:0x02c2, B:126:0x02c6, B:128:0x02cf, B:131:0x02d5, B:133:0x02db, B:151:0x0321, B:67:0x014d, B:69:0x015b, B:72:0x016b, B:76:0x0190, B:74:0x0183, B:46:0x00e2, B:48:0x00fb, B:50:0x00ff, B:52:0x0105, B:54:0x010b, B:58:0x0118, B:61:0x011f, B:63:0x0125, B:64:0x0133), top: B:159:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0183 A[Catch: all -> 0x0330, TryCatch #0 {all -> 0x0330, blocks: (B:89:0x01f9, B:91:0x0203, B:93:0x0211, B:95:0x0224, B:79:0x01a9, B:81:0x01b5, B:83:0x01c3, B:86:0x01c9, B:101:0x0247, B:103:0x024b, B:106:0x025a, B:108:0x0260, B:111:0x0266, B:124:0x02c2, B:126:0x02c6, B:128:0x02cf, B:131:0x02d5, B:133:0x02db, B:151:0x0321, B:67:0x014d, B:69:0x015b, B:72:0x016b, B:76:0x0190, B:74:0x0183, B:46:0x00e2, B:48:0x00fb, B:50:0x00ff, B:52:0x0105, B:54:0x010b, B:58:0x0118, B:61:0x011f, B:63:0x0125, B:64:0x0133), top: B:159:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b5 A[Catch: all -> 0x0330, TryCatch #0 {all -> 0x0330, blocks: (B:89:0x01f9, B:91:0x0203, B:93:0x0211, B:95:0x0224, B:79:0x01a9, B:81:0x01b5, B:83:0x01c3, B:86:0x01c9, B:101:0x0247, B:103:0x024b, B:106:0x025a, B:108:0x0260, B:111:0x0266, B:124:0x02c2, B:126:0x02c6, B:128:0x02cf, B:131:0x02d5, B:133:0x02db, B:151:0x0321, B:67:0x014d, B:69:0x015b, B:72:0x016b, B:76:0x0190, B:74:0x0183, B:46:0x00e2, B:48:0x00fb, B:50:0x00ff, B:52:0x0105, B:54:0x010b, B:58:0x0118, B:61:0x011f, B:63:0x0125, B:64:0x0133), top: B:159:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x023d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14, types: [aw1] */
    /* JADX WARN: Type inference failed for: r2v21, types: [aw1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [aw1] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX INFO: renamed from: f */
    public final Object m2968f(boolean z, boolean z2, nn1 nn1Var) {
        vt1 vt1Var;
        Object obj;
        ?? r2;
        boolean z3;
        boolean z4;
        xf5 xf5Var;
        String str;
        gf9 gf9Var;
        gf9 gf9Var2;
        long jLongValue;
        st1 st1Var;
        String str2;
        Object obj2;
        Object obj3;
        ?? r3;
        boolean z5;
        boolean z6;
        qq7 pq7Var;
        st1 st1Var2;
        boolean z7;
        String str3;
        ?? r4;
        ?? r5;
        qq7 qq7Var;
        Object obj4;
        gf9 gf9Var3;
        xf5 xf5Var2;
        qq7 qq7Var2;
        qq7 qq7Var3;
        long j;
        C0561p3 c0561p3;
        gf9 gf9Var4;
        qq7 qq7Var4;
        String str4;
        boolean z8;
        ?? r6;
        Object obj5 = (aw1) this.f7873f;
        gf9 gf9Var5 = (gf9) this.f7871d;
        gf9 gf9Var6 = (gf9) this.f7870c;
        if (nn1Var instanceof vt1) {
            vt1Var = (vt1) nn1Var;
            int i = vt1Var.f37545t;
            if ((i & Integer.MIN_VALUE) != 0) {
                vt1Var.f37545t = i - Integer.MIN_VALUE;
            } else {
                vt1Var = new vt1(this, nn1Var);
            }
        } else {
            vt1Var = new vt1(this, nn1Var);
        }
        Object objM649b = vt1Var.f37543r;
        int i2 = vt1Var.f37545t;
        du1 du1Var = du1.f6692j;
        du1 du1Var2 = du1.f6691i;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                switch (i2) {
                    case 0:
                        yy4.m12769w(objM649b);
                        xf5 xf5Var3 = (xf5) this.f7874g;
                        vt1Var.f37539n = xf5Var3;
                        z3 = z;
                        vt1Var.f37537l = z3;
                        z4 = z2;
                        vt1Var.f37538m = z4;
                        vt1Var.f37545t = 1;
                        if (xf5Var3.mo11012f(vt1Var) != ap1Var) {
                            xf5Var = xf5Var3;
                            try {
                                str = (String) gf9Var6.mo240b();
                                gf9Var = gf9Var5;
                                gf9Var2 = gf9Var6;
                                jLongValue = ((Number) gf9Var5.mo240b()).longValue();
                                st1Var = (st1) this.f7875h;
                                if (st1Var != null) {
                                    str2 = st1Var.f32835a;
                                } else {
                                    str2 = null;
                                }
                                if (z14.m12812k(str2, str) || (st1Var2 = (st1) this.f7875h) == null) {
                                    obj2 = obj5;
                                } else {
                                    Object obj6 = obj5;
                                    obj2 = obj6;
                                    obj3 = obj6;
                                    if (st1Var2.f32836b != jLongValue) {
                                    }
                                    if (z3 && str != null) {
                                        st1 st1Var3 = (st1) this.f7875h;
                                        if (st1Var3 != null) {
                                            pq7Var = new pq7(new bu1(st1Var3.f32837c, du1Var2));
                                        } else {
                                            vt1Var.f37539n = xf5Var;
                                            vt1Var.f37540o = str;
                                            vt1Var.f37537l = z3;
                                            vt1Var.f37538m = z4;
                                            vt1Var.f37542q = jLongValue;
                                            vt1Var.f37545t = 2;
                                            ?? r7 = obj3;
                                            objM649b = r7.m649b(str, vt1Var);
                                            if (objM649b != ap1Var) {
                                                boolean z9 = z4;
                                                z5 = z3;
                                                z6 = z9;
                                                r4 = r7;
                                                C0561p3 c0561p4 = (C0561p3) objM649b;
                                                boolean z10 = z6;
                                                if (z14.m12812k(gf9Var2.mo240b(), str) || ((Number) gf9Var.mo240b()).longValue() != jLongValue) {
                                                    m2975m(null);
                                                    pq7Var = new nq7(sk5Var);
                                                } else if (c0561p4 != null) {
                                                    m2975m(new st1(str, jLongValue, c0561p4));
                                                    pq7Var = new pq7(new bu1(c0561p4, du1Var2));
                                                } else {
                                                    z3 = z5;
                                                    z4 = z10;
                                                    r3 = r4;
                                                    q84 q84Var = (q84) this.f7872e;
                                                    vt1Var.f37539n = xf5Var;
                                                    vt1Var.f37540o = str;
                                                    vt1Var.f37537l = z3;
                                                    vt1Var.f37538m = z4;
                                                    vt1Var.f37542q = jLongValue;
                                                    vt1Var.f37545t = 3;
                                                    objM649b = q84Var.mo37c(vt1Var);
                                                    if (objM649b != ap1Var) {
                                                        z7 = z3;
                                                        str3 = str;
                                                        r5 = r3;
                                                        qq7Var = (qq7) objM649b;
                                                        if (z14.m12812k(gf9Var2.mo240b(), str3)) {
                                                        }
                                                        obj4 = null;
                                                        m2975m(null);
                                                        pq7Var = new nq7(sk5Var);
                                                        xf5Var.mo11013g(obj4);
                                                        return pq7Var;
                                                    }
                                                }
                                            }
                                        }
                                        obj4 = null;
                                        xf5Var.mo11013g(obj4);
                                        return pq7Var;
                                    }
                                    r3 = obj3;
                                    q84 q84Var2 = (q84) this.f7872e;
                                    vt1Var.f37539n = xf5Var;
                                    vt1Var.f37540o = str;
                                    vt1Var.f37537l = z3;
                                    vt1Var.f37538m = z4;
                                    vt1Var.f37542q = jLongValue;
                                    vt1Var.f37545t = 3;
                                    objM649b = q84Var2.mo37c(vt1Var);
                                    if (objM649b != ap1Var) {
                                        z7 = z3;
                                        str3 = str;
                                        r5 = r3;
                                        qq7Var = (qq7) objM649b;
                                        if (z14.m12812k(gf9Var2.mo240b(), str3) || ((Number) gf9Var.mo240b()).longValue() != jLongValue) {
                                            obj4 = null;
                                            m2975m(null);
                                            pq7Var = new nq7(sk5Var);
                                        } else if (!(qq7Var instanceof pq7) || str3 == null) {
                                            gf9Var3 = gf9Var;
                                            if ((qq7Var instanceof nq7) && z14.m12812k(((nq7) qq7Var).f24238a, qk5.f28926i) && str3 != null) {
                                                st1 st1Var4 = (st1) this.f7875h;
                                                if (st1Var4 == null || (c0561p3 = st1Var4.f32837c) == null) {
                                                    vt1Var.f37539n = xf5Var;
                                                    vt1Var.f37540o = str3;
                                                    vt1Var.f37541p = qq7Var;
                                                    vt1Var.f37537l = z7;
                                                    vt1Var.f37538m = z4;
                                                    vt1Var.f37542q = jLongValue;
                                                    vt1Var.f37545t = 6;
                                                    Object objM649b2 = r5.m649b(str3, vt1Var);
                                                    if (objM649b2 != ap1Var) {
                                                        long j2 = jLongValue;
                                                        qq7Var3 = qq7Var;
                                                        objM649b = objM649b2;
                                                        xf5Var2 = xf5Var;
                                                        j = j2;
                                                        c0561p3 = (C0561p3) objM649b;
                                                        qq7Var = qq7Var3;
                                                        jLongValue = j;
                                                    }
                                                } else {
                                                    xf5Var2 = xf5Var;
                                                }
                                                if (z14.m12812k(gf9Var2.mo240b(), str3) || ((Number) gf9Var3.mo240b()).longValue() != jLongValue) {
                                                    m2975m(null);
                                                    pq7Var = new nq7(sk5Var);
                                                } else if (c0561p3 != null) {
                                                    m2975m(new st1(str3, jLongValue, c0561p3));
                                                    pq7Var = new pq7(new bu1(c0561p3, du1.f6693k));
                                                } else if (qq7Var instanceof pq7) {
                                                    pq7Var = new pq7(new bu1((C0561p3) ((pq7) qq7Var).f27693a, du1Var));
                                                } else {
                                                    if (qq7Var instanceof nq7) {
                                                        throw new sf1();
                                                    }
                                                    pq7Var = qq7Var;
                                                }
                                                xf5Var = xf5Var2;
                                                obj4 = null;
                                            } else {
                                                if (!z4 && (qq7Var instanceof nq7)) {
                                                    InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
                                                    pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
                                                    if (pk5Var != null && pk5Var.f27406i == 401) {
                                                        m2975m(null);
                                                        vt1Var.f37539n = xf5Var;
                                                        vt1Var.f37540o = null;
                                                        vt1Var.f37541p = qq7Var;
                                                        vt1Var.f37537l = z7;
                                                        vt1Var.f37538m = z4;
                                                        vt1Var.f37542q = jLongValue;
                                                        vt1Var.f37545t = 7;
                                                        if (r5.m648a(vt1Var) != ap1Var) {
                                                            qq7Var2 = qq7Var;
                                                            xf5Var2 = xf5Var;
                                                            qq7Var = qq7Var2;
                                                        }
                                                    }
                                                    if (qq7Var instanceof pq7) {
                                                        pq7Var = new pq7(new bu1((C0561p3) ((pq7) qq7Var).f27693a, du1Var));
                                                    } else {
                                                        if (qq7Var instanceof nq7) {
                                                            throw new sf1();
                                                        }
                                                        pq7Var = qq7Var;
                                                    }
                                                    xf5Var = xf5Var2;
                                                    obj4 = null;
                                                }
                                                xf5Var2 = xf5Var;
                                                if (qq7Var instanceof pq7) {
                                                    pq7Var = new pq7(new bu1((C0561p3) ((pq7) qq7Var).f27693a, du1Var));
                                                } else {
                                                    if (qq7Var instanceof nq7) {
                                                        throw new sf1();
                                                    }
                                                    pq7Var = qq7Var;
                                                }
                                                xf5Var = xf5Var2;
                                                obj4 = null;
                                            }
                                        } else {
                                            gf9Var4 = gf9Var;
                                            m2975m(new st1(str3, jLongValue, (C0561p3) ((pq7) qq7Var).f27693a));
                                            C0561p3 c0561p5 = (C0561p3) ((pq7) qq7Var).f27693a;
                                            vt1Var.f37539n = xf5Var;
                                            vt1Var.f37540o = str3;
                                            vt1Var.f37541p = qq7Var;
                                            vt1Var.f37537l = z7;
                                            vt1Var.f37538m = z4;
                                            vt1Var.f37542q = jLongValue;
                                            vt1Var.f37545t = 4;
                                            if (r5.m651d(str3, c0561p5, vt1Var) != ap1Var) {
                                                qq7Var4 = qq7Var;
                                                str4 = str3;
                                                z8 = z4;
                                                r6 = r5;
                                                if (z14.m12812k(gf9Var2.mo240b(), str4) || ((Number) gf9Var4.mo240b()).longValue() != jLongValue) {
                                                    m2975m(null);
                                                    vt1Var.f37539n = xf5Var;
                                                    vt1Var.f37540o = null;
                                                    vt1Var.f37541p = null;
                                                    vt1Var.f37537l = z7;
                                                    vt1Var.f37538m = z8;
                                                    vt1Var.f37542q = jLongValue;
                                                    vt1Var.f37545t = 5;
                                                    if (r6.m648a(vt1Var) != ap1Var) {
                                                        xf5Var2 = xf5Var;
                                                        pq7Var = new nq7(sk5Var);
                                                        xf5Var = xf5Var2;
                                                    }
                                                } else {
                                                    pq7Var = new pq7(new bu1((C0561p3) ((pq7) qq7Var4).f27693a, du1Var));
                                                }
                                                obj4 = null;
                                            }
                                        }
                                        xf5Var.mo11013g(obj4);
                                        return pq7Var;
                                    }
                                }
                                m2975m(null);
                                obj3 = obj2;
                                if (z3) {
                                }
                                r3 = obj3;
                                q84 q84Var3 = (q84) this.f7872e;
                                vt1Var.f37539n = xf5Var;
                                vt1Var.f37540o = str;
                                vt1Var.f37537l = z3;
                                vt1Var.f37538m = z4;
                                vt1Var.f37542q = jLongValue;
                                vt1Var.f37545t = 3;
                                objM649b = q84Var3.mo37c(vt1Var);
                                if (objM649b != ap1Var) {
                                    z7 = z3;
                                    str3 = str;
                                    r5 = r3;
                                    qq7Var = (qq7) objM649b;
                                    if (z14.m12812k(gf9Var2.mo240b(), str3)) {
                                    }
                                    obj4 = null;
                                    m2975m(null);
                                    pq7Var = new nq7(sk5Var);
                                    xf5Var.mo11013g(obj4);
                                    return pq7Var;
                                }
                            } catch (Throwable th) {
                                th = th;
                                obj5 = xf5Var;
                                obj = null;
                                r2 = obj5;
                                r2.mo11013g(obj);
                                throw th;
                            }
                        }
                        return ap1Var;
                    case 1:
                        boolean z11 = vt1Var.f37538m;
                        boolean z12 = vt1Var.f37537l;
                        xf5Var = vt1Var.f37539n;
                        yy4.m12769w(objM649b);
                        z4 = z11;
                        z3 = z12;
                        str = (String) gf9Var6.mo240b();
                        gf9Var = gf9Var5;
                        gf9Var2 = gf9Var6;
                        jLongValue = ((Number) gf9Var5.mo240b()).longValue();
                        st1Var = (st1) this.f7875h;
                        if (st1Var != null) {
                            str2 = st1Var.f32835a;
                        } else {
                            str2 = null;
                        }
                        if (z14.m12812k(str2, str)) {
                            obj2 = obj5;
                            m2975m(null);
                            obj3 = obj2;
                        } else {
                            obj2 = obj5;
                            m2975m(null);
                            obj3 = obj2;
                        }
                        if (z3) {
                        }
                        r3 = obj3;
                        q84 q84Var4 = (q84) this.f7872e;
                        vt1Var.f37539n = xf5Var;
                        vt1Var.f37540o = str;
                        vt1Var.f37537l = z3;
                        vt1Var.f37538m = z4;
                        vt1Var.f37542q = jLongValue;
                        vt1Var.f37545t = 3;
                        objM649b = q84Var4.mo37c(vt1Var);
                        if (objM649b != ap1Var) {
                            z7 = z3;
                            str3 = str;
                            r5 = r3;
                            qq7Var = (qq7) objM649b;
                            if (z14.m12812k(gf9Var2.mo240b(), str3)) {
                                break;
                            }
                            obj4 = null;
                            m2975m(null);
                            pq7Var = new nq7(sk5Var);
                            xf5Var.mo11013g(obj4);
                            return pq7Var;
                        }
                        return ap1Var;
                    case 2:
                        long j3 = vt1Var.f37542q;
                        z6 = vt1Var.f37538m;
                        z5 = vt1Var.f37537l;
                        str = vt1Var.f37540o;
                        xf5 xf5Var4 = vt1Var.f37539n;
                        try {
                            yy4.m12769w(objM649b);
                            gf9Var = gf9Var5;
                            xf5Var = xf5Var4;
                            gf9Var2 = gf9Var6;
                            jLongValue = j3;
                            r4 = obj5;
                            C0561p3 c0561p6 = (C0561p3) objM649b;
                            boolean z13 = z6;
                            if (z14.m12812k(gf9Var2.mo240b(), str)) {
                                m2975m(null);
                                pq7Var = new nq7(sk5Var);
                            } else {
                                m2975m(null);
                                pq7Var = new nq7(sk5Var);
                            }
                            obj4 = null;
                            xf5Var.mo11013g(obj4);
                            return pq7Var;
                        } catch (Throwable th2) {
                            th = th2;
                            obj5 = xf5Var4;
                            obj = null;
                            r2 = obj5;
                            r2.mo11013g(obj);
                            throw th;
                        }
                    case 3:
                        long j4 = vt1Var.f37542q;
                        boolean z14 = vt1Var.f37538m;
                        z7 = vt1Var.f37537l;
                        String str5 = vt1Var.f37540o;
                        xf5 xf5Var5 = vt1Var.f37539n;
                        try {
                            yy4.m12769w(objM649b);
                            z4 = z14;
                            str3 = str5;
                            gf9Var2 = gf9Var6;
                            gf9Var = gf9Var5;
                            jLongValue = j4;
                            xf5Var = xf5Var5;
                            r5 = obj5;
                            qq7Var = (qq7) objM649b;
                            if (z14.m12812k(gf9Var2.mo240b(), str3)) {
                                break;
                            }
                            obj4 = null;
                            m2975m(null);
                            pq7Var = new nq7(sk5Var);
                            xf5Var.mo11013g(obj4);
                            return pq7Var;
                        } catch (Throwable th3) {
                            th = th3;
                            obj5 = xf5Var5;
                            obj = null;
                            r2 = obj5;
                            r2.mo11013g(obj);
                            throw th;
                        }
                    case 4:
                        long j5 = vt1Var.f37542q;
                        z8 = vt1Var.f37538m;
                        z7 = vt1Var.f37537l;
                        qq7Var4 = vt1Var.f37541p;
                        String str6 = vt1Var.f37540o;
                        xf5 xf5Var6 = vt1Var.f37539n;
                        try {
                            yy4.m12769w(objM649b);
                            gf9Var4 = gf9Var5;
                            str4 = str6;
                            gf9Var2 = gf9Var6;
                            jLongValue = j5;
                            xf5Var = xf5Var6;
                            r6 = obj5;
                            if (z14.m12812k(gf9Var2.mo240b(), str4)) {
                                break;
                            }
                            m2975m(null);
                            vt1Var.f37539n = xf5Var;
                            vt1Var.f37540o = null;
                            vt1Var.f37541p = null;
                            vt1Var.f37537l = z7;
                            vt1Var.f37538m = z8;
                            vt1Var.f37542q = jLongValue;
                            vt1Var.f37545t = 5;
                            if (r6.m648a(vt1Var) != ap1Var) {
                                xf5Var2 = xf5Var;
                                pq7Var = new nq7(sk5Var);
                                xf5Var = xf5Var2;
                                obj4 = null;
                                xf5Var.mo11013g(obj4);
                                return pq7Var;
                            }
                            return ap1Var;
                        } catch (Throwable th4) {
                            th = th4;
                            obj5 = xf5Var6;
                            obj = null;
                            r2 = obj5;
                            r2.mo11013g(obj);
                            throw th;
                        }
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        xf5Var2 = vt1Var.f37539n;
                        yy4.m12769w(objM649b);
                        pq7Var = new nq7(sk5Var);
                        xf5Var = xf5Var2;
                        obj4 = null;
                        xf5Var.mo11013g(obj4);
                        return pq7Var;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        j = vt1Var.f37542q;
                        qq7 qq7Var5 = vt1Var.f37541p;
                        str3 = vt1Var.f37540o;
                        xf5 xf5Var7 = vt1Var.f37539n;
                        try {
                            yy4.m12769w(objM649b);
                            gf9Var3 = gf9Var5;
                            gf9Var2 = gf9Var6;
                            qq7Var3 = qq7Var5;
                            xf5Var2 = xf5Var7;
                            c0561p3 = (C0561p3) objM649b;
                            qq7Var = qq7Var3;
                            jLongValue = j;
                            if (z14.m12812k(gf9Var2.mo240b(), str3)) {
                                m2975m(null);
                                pq7Var = new nq7(sk5Var);
                            } else {
                                m2975m(null);
                                pq7Var = new nq7(sk5Var);
                            }
                            xf5Var = xf5Var2;
                            obj4 = null;
                            xf5Var.mo11013g(obj4);
                            return pq7Var;
                        } catch (Throwable th5) {
                            th = th5;
                            obj5 = xf5Var7;
                            obj = null;
                            r2 = obj5;
                            r2.mo11013g(obj);
                            throw th;
                        }
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        qq7Var2 = vt1Var.f37541p;
                        xf5Var2 = vt1Var.f37539n;
                        yy4.m12769w(objM649b);
                        qq7Var = qq7Var2;
                        if (qq7Var instanceof pq7) {
                            pq7Var = new pq7(new bu1((C0561p3) ((pq7) qq7Var).f27693a, du1Var));
                        } else {
                            if (qq7Var instanceof nq7) {
                                throw new sf1();
                            }
                            pq7Var = qq7Var;
                        }
                        xf5Var = xf5Var2;
                        obj4 = null;
                        xf5Var.mo11013g(obj4);
                        return pq7Var;
                    default:
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m2969g(nn1 nn1Var) throws Throwable {
        wt1 wt1Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (nn1Var instanceof wt1) {
            wt1Var = (wt1) nn1Var;
            int i = wt1Var.f39266o;
            if ((i & Integer.MIN_VALUE) != 0) {
                wt1Var.f39266o = i - Integer.MIN_VALUE;
            } else {
                wt1Var = new wt1(this, nn1Var);
            }
        } else {
            wt1Var = new wt1(this, nn1Var);
        }
        Object obj = wt1Var.f39264m;
        int i2 = wt1Var.f39266o;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f7874g;
                wt1Var.f39263l = xf5Var;
                wt1Var.f39266o = 1;
                if (xf5Var.mo11012f(wt1Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = wt1Var.f39263l;
                try {
                    yy4.m12769w(obj);
                    dc9 dc9Var = dc9.f5870a;
                    xf5Var2.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = wt1Var.f39263l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            m2975m(null);
            aw1 aw1Var = (aw1) this.f7873f;
            wt1Var.f39263l = xf5Var;
            wt1Var.f39266o = 2;
            if (aw1Var.m648a(wt1Var) != ap1Var) {
                xf5Var2 = xf5Var;
                dc9 dc9Var2 = dc9.f5870a;
                xf5Var2.mo11013g(null);
                return dc9Var2;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public final C0561p3 m2970h() {
        st1 st1Var = (st1) this.f7875h;
        if (st1Var != null) {
            if (!z14.m12812k(st1Var.f32835a, ((gf9) this.f7870c).mo240b()) || st1Var.f32836b != ((Number) ((gf9) this.f7871d).mo240b()).longValue()) {
                st1Var = null;
            }
            if (st1Var != null) {
                return st1Var.f32837c;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cb A[Catch: all -> 0x019c, TryCatch #3 {all -> 0x019c, blocks: (B:22:0x0055, B:41:0x00c2, B:43:0x00cb, B:45:0x00d5), top: B:99:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5 A[Catch: all -> 0x019c, TRY_LEAVE, TryCatch #3 {all -> 0x019c, blocks: (B:22:0x0055, B:41:0x00c2, B:43:0x00cb, B:45:0x00d5), top: B:99:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9 A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0104 A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010d A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0121  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0130 A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0134 A[Catch: all -> 0x019a, TRY_LEAVE, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:69:0x0161 A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:17:0x0042, B:67:0x015b, B:69:0x0161, B:70:0x0167), top: B:95:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0167 A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #0 {all -> 0x0170, blocks: (B:17:0x0042, B:67:0x015b, B:69:0x0161, B:70:0x0167), top: B:95:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0172 A[Catch: all -> 0x019a, TRY_ENTER, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0176 A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x018c A[PHI: r1 r14
  0x018c: PHI (r1v20 qq7) = (r1v13 qq7), (r1v23 qq7), (r1v23 qq7) binds: [B:53:0x0102, B:77:0x017f, B:78:0x0181] A[DONT_GENERATE, DONT_INLINE]
  0x018c: PHI (r14v7 xf5) = (r14v5 xf5), (r14v9 xf5), (r14v9 xf5) binds: [B:53:0x0102, B:77:0x017f, B:78:0x0181] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x0192 A[Catch: all -> 0x019a, TRY_ENTER, TryCatch #2 {all -> 0x019a, blocks: (B:58:0x0122, B:60:0x012a, B:61:0x0130, B:63:0x0134, B:74:0x0172, B:76:0x0176, B:79:0x0183, B:84:0x0192, B:85:0x0197, B:25:0x0063, B:48:0x00ed, B:50:0x00f5, B:52:0x00f9, B:54:0x0104, B:55:0x010d), top: B:98:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x019d: MOVE (r5 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:414), block:B:90:0x019d */
    /* JADX INFO: renamed from: i */
    public final Object m2971i(pn1 pn1Var) throws Throwable {
        pz7 pz7Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        xf5 xf5Var3;
        String str;
        long j;
        xf5 xf5Var4;
        qq7 nq7Var;
        e08 e08Var;
        long j2;
        xf5 xf5Var5;
        String str2;
        qq7 qq7Var;
        String str3;
        Object objM2966d;
        String str4;
        e08 e08Var2;
        String str5;
        String str6;
        if (pn1Var instanceof pz7) {
            pz7Var = (pz7) pn1Var;
            int i = pz7Var.f28168s;
            if ((i & Integer.MIN_VALUE) != 0) {
                pz7Var.f28168s = i - Integer.MIN_VALUE;
            } else {
                pz7Var = new pz7(this, pn1Var);
            }
        } else {
            pz7Var = new pz7(this, pn1Var);
        }
        pz7 pz7Var2 = pz7Var;
        Object objMo37c = pz7Var2.f28166q;
        int i2 = pz7Var2.f28168s;
        qk5 qk5Var = qk5.f28926i;
        sk5 sk5Var = sk5.f32500i;
        Object obj = ap1.f1423i;
        try {
            try {
                if (i2 == 0) {
                    yy4.m12769w(objMo37c);
                    xf5Var3 = (xf5) this.f7874g;
                    pz7Var2.f28161l = xf5Var3;
                    pz7Var2.f28168s = 1;
                    if (xf5Var3.mo11012f(pz7Var2) != obj) {
                    }
                    return obj;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        long j3 = pz7Var2.f28165p;
                        str = pz7Var2.f28162m;
                        xf5 xf5Var6 = pz7Var2.f28161l;
                        try {
                            yy4.m12769w(objMo37c);
                            j = j3;
                            xf5Var4 = xf5Var6;
                            e08Var = (e08) objMo37c;
                            if (m2973k(j, str)) {
                                if (e08Var != null) {
                                    pz7Var2.f28161l = xf5Var4;
                                    pz7Var2.f28162m = str;
                                    pz7Var2.f28163n = e08Var;
                                    pz7Var2.f28165p = j;
                                    pz7Var2.f28168s = 3;
                                    str3 = str;
                                    j2 = j;
                                    objM2966d = m2966d(str3, j2, e08Var, pz7Var2);
                                    if (objM2966d != obj) {
                                        xf5 xf5Var7 = xf5Var4;
                                        str2 = str3;
                                        objMo37c = objM2966d;
                                        xf5Var5 = xf5Var7;
                                        qq7Var = (qq7) objMo37c;
                                        if (!(qq7Var instanceof nq7)) {
                                            C0434lo c0434lo = (C0434lo) this.f7869b;
                                            pz7Var2.f28161l = xf5Var5;
                                            pz7Var2.f28162m = str2;
                                            pz7Var2.f28163n = e08Var;
                                            pz7Var2.f28165p = j2;
                                            pz7Var2.f28168s = 4;
                                            objMo37c = c0434lo.mo37c(pz7Var2);
                                            if (objMo37c != obj) {
                                                str4 = str2;
                                                qq7Var = (qq7) objMo37c;
                                                if (!m2973k(j2, str4)) {
                                                    nq7Var = new nq7(sk5Var);
                                                } else if (qq7Var instanceof pq7) {
                                                    e08Var2 = new e08(2, xb1.m12033M0((Iterable) ((pq7) qq7Var).f27693a, 50));
                                                    pz7Var2.f28161l = xf5Var5;
                                                    pz7Var2.f28162m = str4;
                                                    pz7Var2.f28163n = null;
                                                    pz7Var2.f28164o = e08Var2;
                                                    pz7Var2.f28165p = j2;
                                                    pz7Var2.f28168s = 5;
                                                    str5 = str4;
                                                    if (m2974l(str5, j2, e08Var2, pz7Var2) != obj) {
                                                        str6 = str5;
                                                        xf5Var2 = xf5Var5;
                                                        if (m2973k(j2, str6)) {
                                                            nq7Var = new pq7(e08Var2.f6992a);
                                                        } else {
                                                            nq7Var = new nq7(sk5Var);
                                                        }
                                                        xf5Var3 = xf5Var2;
                                                    }
                                                } else {
                                                    if (qq7Var instanceof nq7) {
                                                        throw new sf1();
                                                    }
                                                    if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                                        nq7Var = qq7Var;
                                                    } else {
                                                        nq7Var = qq7Var;
                                                    }
                                                }
                                            }
                                        } else if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                            nq7Var = new pq7(e08Var.f6992a);
                                        } else {
                                            nq7Var = qq7Var;
                                        }
                                        xf5Var3 = xf5Var5;
                                    }
                                } else {
                                    String str7 = str;
                                    j2 = j;
                                    xf5Var5 = xf5Var4;
                                    str2 = str7;
                                    qq7Var = null;
                                    if (!(qq7Var instanceof nq7)) {
                                        C0434lo c0434lo2 = (C0434lo) this.f7869b;
                                        pz7Var2.f28161l = xf5Var5;
                                        pz7Var2.f28162m = str2;
                                        pz7Var2.f28163n = e08Var;
                                        pz7Var2.f28165p = j2;
                                        pz7Var2.f28168s = 4;
                                        objMo37c = c0434lo2.mo37c(pz7Var2);
                                        if (objMo37c != obj) {
                                            str4 = str2;
                                            qq7Var = (qq7) objMo37c;
                                            if (!m2973k(j2, str4)) {
                                                nq7Var = new nq7(sk5Var);
                                            } else if (qq7Var instanceof pq7) {
                                                e08Var2 = new e08(2, xb1.m12033M0((Iterable) ((pq7) qq7Var).f27693a, 50));
                                                pz7Var2.f28161l = xf5Var5;
                                                pz7Var2.f28162m = str4;
                                                pz7Var2.f28163n = null;
                                                pz7Var2.f28164o = e08Var2;
                                                pz7Var2.f28165p = j2;
                                                pz7Var2.f28168s = 5;
                                                str5 = str4;
                                                if (m2974l(str5, j2, e08Var2, pz7Var2) != obj) {
                                                    str6 = str5;
                                                    xf5Var2 = xf5Var5;
                                                    if (m2973k(j2, str6)) {
                                                        nq7Var = new nq7(sk5Var);
                                                    } else {
                                                        nq7Var = new pq7(e08Var2.f6992a);
                                                    }
                                                    xf5Var3 = xf5Var2;
                                                }
                                            } else {
                                                if (qq7Var instanceof nq7) {
                                                    throw new sf1();
                                                }
                                                if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                                    nq7Var = qq7Var;
                                                } else {
                                                    nq7Var = qq7Var;
                                                }
                                            }
                                        }
                                    } else if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                        nq7Var = new pq7(e08Var.f6992a);
                                    } else {
                                        nq7Var = qq7Var;
                                    }
                                    xf5Var3 = xf5Var5;
                                }
                                return obj;
                            }
                            nq7Var = new nq7(sk5Var);
                            xf5Var3 = xf5Var4;
                            xf5Var3.mo11013g(null);
                            return nq7Var;
                        } catch (Throwable th) {
                            th = th;
                            xf5Var2 = xf5Var6;
                        }
                    } else {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                j2 = pz7Var2.f28165p;
                                e08Var = pz7Var2.f28163n;
                                str4 = pz7Var2.f28162m;
                                xf5 xf5Var8 = pz7Var2.f28161l;
                                yy4.m12769w(objMo37c);
                                xf5Var5 = xf5Var8;
                                qq7Var = (qq7) objMo37c;
                                if (!m2973k(j2, str4)) {
                                    nq7Var = new nq7(sk5Var);
                                } else {
                                    if (qq7Var instanceof pq7) {
                                        e08Var2 = new e08(2, xb1.m12033M0((Iterable) ((pq7) qq7Var).f27693a, 50));
                                        pz7Var2.f28161l = xf5Var5;
                                        pz7Var2.f28162m = str4;
                                        pz7Var2.f28163n = null;
                                        pz7Var2.f28164o = e08Var2;
                                        pz7Var2.f28165p = j2;
                                        pz7Var2.f28168s = 5;
                                        str5 = str4;
                                        if (m2974l(str5, j2, e08Var2, pz7Var2) != obj) {
                                            str6 = str5;
                                            xf5Var2 = xf5Var5;
                                        }
                                        return obj;
                                    }
                                    if (qq7Var instanceof nq7) {
                                        throw new sf1();
                                    }
                                    if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var) || e08Var == null) {
                                        nq7Var = qq7Var;
                                    } else {
                                        nq7Var = new pq7(e08Var.f6992a);
                                    }
                                }
                                xf5Var3 = xf5Var5;
                                xf5Var3.mo11013g(null);
                                return nq7Var;
                            }
                            if (i2 != 5) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j2 = pz7Var2.f28165p;
                            e08Var2 = pz7Var2.f28164o;
                            str6 = pz7Var2.f28162m;
                            xf5Var2 = pz7Var2.f28161l;
                            try {
                                yy4.m12769w(objMo37c);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (m2973k(j2, str6)) {
                                nq7Var = new nq7(sk5Var);
                            } else {
                                nq7Var = new pq7(e08Var2.f6992a);
                            }
                            xf5Var3 = xf5Var2;
                            xf5Var3.mo11013g(null);
                            return nq7Var;
                        }
                        j2 = pz7Var2.f28165p;
                        e08Var = pz7Var2.f28163n;
                        str2 = pz7Var2.f28162m;
                        xf5Var5 = pz7Var2.f28161l;
                        try {
                            yy4.m12769w(objMo37c);
                            qq7Var = (qq7) objMo37c;
                            if (!(qq7Var instanceof nq7)) {
                                C0434lo c0434lo3 = (C0434lo) this.f7869b;
                                pz7Var2.f28161l = xf5Var5;
                                pz7Var2.f28162m = str2;
                                pz7Var2.f28163n = e08Var;
                                pz7Var2.f28165p = j2;
                                pz7Var2.f28168s = 4;
                                objMo37c = c0434lo3.mo37c(pz7Var2);
                                if (objMo37c != obj) {
                                    str4 = str2;
                                    qq7Var = (qq7) objMo37c;
                                    if (!m2973k(j2, str4)) {
                                        nq7Var = new nq7(sk5Var);
                                    } else if (qq7Var instanceof pq7) {
                                        e08Var2 = new e08(2, xb1.m12033M0((Iterable) ((pq7) qq7Var).f27693a, 50));
                                        pz7Var2.f28161l = xf5Var5;
                                        pz7Var2.f28162m = str4;
                                        pz7Var2.f28163n = null;
                                        pz7Var2.f28164o = e08Var2;
                                        pz7Var2.f28165p = j2;
                                        pz7Var2.f28168s = 5;
                                        str5 = str4;
                                        if (m2974l(str5, j2, e08Var2, pz7Var2) != obj) {
                                            str6 = str5;
                                            xf5Var2 = xf5Var5;
                                            if (m2973k(j2, str6)) {
                                                nq7Var = new nq7(sk5Var);
                                            } else {
                                                nq7Var = new pq7(e08Var2.f6992a);
                                            }
                                            xf5Var3 = xf5Var2;
                                            xf5Var3.mo11013g(null);
                                            return nq7Var;
                                        }
                                    } else {
                                        if (qq7Var instanceof nq7) {
                                            throw new sf1();
                                        }
                                        if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                            nq7Var = qq7Var;
                                        } else {
                                            nq7Var = qq7Var;
                                        }
                                    }
                                }
                                return obj;
                            }
                            if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                nq7Var = new pq7(e08Var.f6992a);
                            } else {
                                nq7Var = qq7Var;
                            }
                            xf5Var3 = xf5Var5;
                            xf5Var3.mo11013g(null);
                            return nq7Var;
                        } catch (Throwable th3) {
                            th = th3;
                            xf5Var2 = xf5Var5;
                        }
                    }
                    xf5Var2.mo11013g(null);
                    throw th;
                }
                xf5 xf5Var9 = pz7Var2.f28161l;
                yy4.m12769w(objMo37c);
                xf5Var3 = xf5Var9;
                str = (String) ((h08) this.f7870c).mo240b();
                if (str != null) {
                    long jLongValue = ((Number) ((h08) this.f7868a).mo240b()).longValue();
                    pz7Var2.f28161l = xf5Var3;
                    pz7Var2.f28162m = str;
                    pz7Var2.f28165p = jLongValue;
                    pz7Var2.f28168s = 2;
                    Object objM2976n = m2976n(str, jLongValue, pz7Var2);
                    if (objM2976n != obj) {
                        j = jLongValue;
                        xf5Var4 = xf5Var3;
                        objMo37c = objM2976n;
                        e08Var = (e08) objMo37c;
                        if (m2973k(j, str)) {
                            nq7Var = new nq7(sk5Var);
                            xf5Var3 = xf5Var4;
                        } else if (e08Var != null) {
                            pz7Var2.f28161l = xf5Var4;
                            pz7Var2.f28162m = str;
                            pz7Var2.f28163n = e08Var;
                            pz7Var2.f28165p = j;
                            pz7Var2.f28168s = 3;
                            str3 = str;
                            j2 = j;
                            objM2966d = m2966d(str3, j2, e08Var, pz7Var2);
                            if (objM2966d != obj) {
                                xf5 xf5Var10 = xf5Var4;
                                str2 = str3;
                                objMo37c = objM2966d;
                                xf5Var5 = xf5Var10;
                                qq7Var = (qq7) objMo37c;
                                if (!(qq7Var instanceof nq7)) {
                                    C0434lo c0434lo4 = (C0434lo) this.f7869b;
                                    pz7Var2.f28161l = xf5Var5;
                                    pz7Var2.f28162m = str2;
                                    pz7Var2.f28163n = e08Var;
                                    pz7Var2.f28165p = j2;
                                    pz7Var2.f28168s = 4;
                                    objMo37c = c0434lo4.mo37c(pz7Var2);
                                    if (objMo37c != obj) {
                                        str4 = str2;
                                        qq7Var = (qq7) objMo37c;
                                        if (!m2973k(j2, str4)) {
                                            nq7Var = new nq7(sk5Var);
                                        } else if (qq7Var instanceof pq7) {
                                            e08Var2 = new e08(2, xb1.m12033M0((Iterable) ((pq7) qq7Var).f27693a, 50));
                                            pz7Var2.f28161l = xf5Var5;
                                            pz7Var2.f28162m = str4;
                                            pz7Var2.f28163n = null;
                                            pz7Var2.f28164o = e08Var2;
                                            pz7Var2.f28165p = j2;
                                            pz7Var2.f28168s = 5;
                                            str5 = str4;
                                            if (m2974l(str5, j2, e08Var2, pz7Var2) != obj) {
                                                str6 = str5;
                                                xf5Var2 = xf5Var5;
                                                if (m2973k(j2, str6)) {
                                                    nq7Var = new nq7(sk5Var);
                                                } else {
                                                    nq7Var = new pq7(e08Var2.f6992a);
                                                }
                                                xf5Var3 = xf5Var2;
                                            }
                                        } else {
                                            if (qq7Var instanceof nq7) {
                                                throw new sf1();
                                            }
                                            if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                                nq7Var = qq7Var;
                                            } else {
                                                nq7Var = qq7Var;
                                            }
                                        }
                                    }
                                } else if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                    nq7Var = new pq7(e08Var.f6992a);
                                } else {
                                    nq7Var = qq7Var;
                                }
                                xf5Var3 = xf5Var5;
                            }
                        } else {
                            String str8 = str;
                            j2 = j;
                            xf5Var5 = xf5Var4;
                            str2 = str8;
                            qq7Var = null;
                            if (!(qq7Var instanceof nq7)) {
                                C0434lo c0434lo5 = (C0434lo) this.f7869b;
                                pz7Var2.f28161l = xf5Var5;
                                pz7Var2.f28162m = str2;
                                pz7Var2.f28163n = e08Var;
                                pz7Var2.f28165p = j2;
                                pz7Var2.f28168s = 4;
                                objMo37c = c0434lo5.mo37c(pz7Var2);
                                if (objMo37c != obj) {
                                    str4 = str2;
                                    qq7Var = (qq7) objMo37c;
                                    if (!m2973k(j2, str4)) {
                                        nq7Var = new nq7(sk5Var);
                                    } else if (qq7Var instanceof pq7) {
                                        e08Var2 = new e08(2, xb1.m12033M0((Iterable) ((pq7) qq7Var).f27693a, 50));
                                        pz7Var2.f28161l = xf5Var5;
                                        pz7Var2.f28162m = str4;
                                        pz7Var2.f28163n = null;
                                        pz7Var2.f28164o = e08Var2;
                                        pz7Var2.f28165p = j2;
                                        pz7Var2.f28168s = 5;
                                        str5 = str4;
                                        if (m2974l(str5, j2, e08Var2, pz7Var2) != obj) {
                                            str6 = str5;
                                            xf5Var2 = xf5Var5;
                                            if (m2973k(j2, str6)) {
                                                nq7Var = new nq7(sk5Var);
                                            } else {
                                                nq7Var = new pq7(e08Var2.f6992a);
                                            }
                                            xf5Var3 = xf5Var2;
                                        }
                                    } else {
                                        if (qq7Var instanceof nq7) {
                                            throw new sf1();
                                        }
                                        if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                            nq7Var = qq7Var;
                                        } else {
                                            nq7Var = qq7Var;
                                        }
                                    }
                                }
                            } else if (z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                                nq7Var = new pq7(e08Var.f6992a);
                            } else {
                                nq7Var = qq7Var;
                            }
                            xf5Var3 = xf5Var5;
                        }
                    }
                    return obj;
                }
                nq7Var = new nq7(sk5Var);
                xf5Var3.mo11013g(null);
                return nq7Var;
            } catch (Throwable th4) {
                th = th4;
                xf5Var2 = xf5Var3;
            }
        } catch (Throwable th5) {
            th = th5;
            xf5Var2 = xf5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8 A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0 A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8 A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7 A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0104 A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0118 A[Catch: all -> 0x0165, LOOP:0: B:50:0x0102->B:54:0x0118, LOOP_END, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011e A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:20:0x004f, B:32:0x00b9, B:34:0x00bd, B:35:0x00c2, B:37:0x00c8, B:38:0x00d0, B:40:0x00d8, B:42:0x00de, B:44:0x00e4, B:48:0x00f7, B:57:0x011e, B:58:0x0121, B:49:0x00fc, B:51:0x0104, B:54:0x0118), top: B:79:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:15:0x003a, B:62:0x014b, B:64:0x0151, B:65:0x0157), top: B:78:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0157 A[Catch: all -> 0x0161, TRY_LEAVE, TryCatch #0 {all -> 0x0161, blocks: (B:15:0x003a, B:62:0x014b, B:64:0x0151, B:65:0x0157), top: B:78:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:81:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: j */
    public final Object m2972j(String str, Integer num, pn1 pn1Var) throws Throwable {
        qz7 qz7Var;
        xf5 xf5Var;
        String str2;
        Integer num2;
        xf5 xf5Var2;
        xf5 xf5Var3;
        String str3;
        Integer num3;
        String str4;
        long j;
        Object nq7Var;
        e08 e08Var;
        ArrayList arrayListM12042V0;
        int size;
        int i;
        int i2;
        int iIntValue;
        Object obj;
        e08 e08Var2;
        String str5;
        String str6;
        ArrayList arrayList;
        int iIntValue2;
        if (pn1Var instanceof qz7) {
            qz7Var = (qz7) pn1Var;
            int i3 = qz7Var.f29621t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qz7Var.f29621t = i3 - Integer.MIN_VALUE;
            } else {
                qz7Var = new qz7(this, pn1Var);
            }
        } else {
            qz7Var = new qz7(this, pn1Var);
        }
        qz7 qz7Var2 = qz7Var;
        Object obj2 = qz7Var2.f29619r;
        int i4 = qz7Var2.f29621t;
        sk5 sk5Var = sk5.f32500i;
        Object obj3 = ap1.f1423i;
        try {
            if (i4 == 0) {
                yy4.m12769w(obj2);
                xf5Var = (xf5) this.f7874g;
                str2 = str;
                qz7Var2.f29613l = str2;
                qz7Var2.f29614m = num;
                qz7Var2.f29615n = xf5Var;
                qz7Var2.f29621t = 1;
                if (xf5Var.mo11012f(qz7Var2) != obj3) {
                    num2 = num;
                }
                return obj3;
            }
            if (i4 != 1) {
                if (i4 == 2) {
                    j = qz7Var2.f29618q;
                    str4 = qz7Var2.f29616o;
                    xf5Var3 = qz7Var2.f29615n;
                    num3 = qz7Var2.f29614m;
                    str3 = qz7Var2.f29613l;
                    try {
                        yy4.m12769w(obj2);
                        e08Var = (e08) obj2;
                        if (e08Var == null) {
                            e08Var = new e08(3, (List) null);
                        }
                        if (m2973k(j, str4)) {
                            arrayListM12042V0 = xb1.m12042V0(e08Var.f6992a);
                            if (num3 == null) {
                                iIntValue2 = num3.intValue();
                                if (iIntValue2 >= 0 || iIntValue2 >= arrayListM12042V0.size() || !((wb4) arrayListM12042V0.get(iIntValue2)).m11450a().equals(str3)) {
                                    num3 = null;
                                }
                                if (num3 != null) {
                                    size = arrayListM12042V0.size();
                                    i = 0;
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < size) {
                                            iIntValue = -1;
                                            break;
                                        }
                                        obj = arrayListM12042V0.get(i2);
                                        i2++;
                                        if (((wb4) obj).m11450a().equals(str3)) {
                                            iIntValue = i;
                                            break;
                                        }
                                        i++;
                                    }
                                } else {
                                    iIntValue = num3.intValue();
                                }
                            } else {
                                size = arrayListM12042V0.size();
                                i = 0;
                                i2 = 0;
                                while (true) {
                                    if (i2 < size) {
                                        iIntValue = -1;
                                        break;
                                    }
                                    obj = arrayListM12042V0.get(i2);
                                    i2++;
                                    if (((wb4) obj).m11450a().equals(str3)) {
                                        iIntValue = i;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            if (iIntValue >= 0) {
                                arrayListM12042V0.remove(iIntValue);
                            }
                            e08Var2 = new e08(arrayListM12042V0, xb1.m12074y0(e08Var.f6993b, new zz7(str3)));
                            qz7Var2.f29613l = null;
                            qz7Var2.f29614m = null;
                            qz7Var2.f29615n = xf5Var3;
                            qz7Var2.f29616o = str4;
                            qz7Var2.f29617p = arrayListM12042V0;
                            qz7Var2.f29618q = j;
                            qz7Var2.f29621t = 3;
                            str5 = str4;
                            if (m2974l(str5, j, e08Var2, qz7Var2) != obj3) {
                                str6 = str5;
                                xf5Var2 = xf5Var3;
                                arrayList = arrayListM12042V0;
                                if (m2973k(j, str6)) {
                                    nq7Var = new pq7(arrayList);
                                } else {
                                    nq7Var = new nq7(sk5Var);
                                }
                                xf5Var = xf5Var2;
                            }
                            return obj3;
                        }
                        nq7Var = new nq7(sk5Var);
                        xf5Var = xf5Var3;
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2 = xf5Var3;
                    }
                } else {
                    if (i4 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = qz7Var2.f29618q;
                    arrayList = qz7Var2.f29617p;
                    str6 = qz7Var2.f29616o;
                    xf5Var2 = qz7Var2.f29615n;
                    try {
                        yy4.m12769w(obj2);
                        if (m2973k(j, str6)) {
                            nq7Var = new nq7(sk5Var);
                        } else {
                            nq7Var = new pq7(arrayList);
                        }
                        xf5Var = xf5Var2;
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                xf5Var2.mo11013g(null);
                throw th;
            }
            xf5 xf5Var4 = qz7Var2.f29615n;
            num2 = qz7Var2.f29614m;
            String str7 = qz7Var2.f29613l;
            yy4.m12769w(obj2);
            xf5Var = xf5Var4;
            str2 = str7;
            String str8 = (String) ((h08) this.f7870c).mo240b();
            if (str8 != null) {
                long jLongValue = ((Number) ((h08) this.f7868a).mo240b()).longValue();
                qz7Var2.f29613l = str2;
                qz7Var2.f29614m = num2;
                qz7Var2.f29615n = xf5Var;
                qz7Var2.f29616o = str8;
                qz7Var2.f29618q = jLongValue;
                qz7Var2.f29621t = 2;
                Object objM2976n = m2976n(str8, jLongValue, qz7Var2);
                if (objM2976n != obj3) {
                    xf5Var3 = xf5Var;
                    obj2 = objM2976n;
                    str3 = str2;
                    num3 = num2;
                    str4 = str8;
                    j = jLongValue;
                    e08Var = (e08) obj2;
                    if (e08Var == null) {
                        e08Var = new e08(3, (List) null);
                    }
                    if (m2973k(j, str4)) {
                        nq7Var = new nq7(sk5Var);
                        xf5Var = xf5Var3;
                    } else {
                        arrayListM12042V0 = xb1.m12042V0(e08Var.f6992a);
                        if (num3 == null) {
                            iIntValue2 = num3.intValue();
                            if (iIntValue2 >= 0) {
                                num3 = null;
                            } else {
                                num3 = null;
                            }
                            if (num3 != null) {
                                size = arrayListM12042V0.size();
                                i = 0;
                                i2 = 0;
                                while (true) {
                                    if (i2 < size) {
                                        iIntValue = -1;
                                        break;
                                    }
                                    obj = arrayListM12042V0.get(i2);
                                    i2++;
                                    if (((wb4) obj).m11450a().equals(str3)) {
                                        iIntValue = i;
                                        break;
                                    }
                                    i++;
                                }
                            } else {
                                iIntValue = num3.intValue();
                            }
                        } else {
                            size = arrayListM12042V0.size();
                            i = 0;
                            i2 = 0;
                            while (true) {
                                if (i2 < size) {
                                    iIntValue = -1;
                                    break;
                                }
                                obj = arrayListM12042V0.get(i2);
                                i2++;
                                if (((wb4) obj).m11450a().equals(str3)) {
                                    iIntValue = i;
                                    break;
                                }
                                i++;
                            }
                        }
                        if (iIntValue >= 0) {
                            arrayListM12042V0.remove(iIntValue);
                        }
                        e08Var2 = new e08(arrayListM12042V0, xb1.m12074y0(e08Var.f6993b, new zz7(str3)));
                        qz7Var2.f29613l = null;
                        qz7Var2.f29614m = null;
                        qz7Var2.f29615n = xf5Var3;
                        qz7Var2.f29616o = str4;
                        qz7Var2.f29617p = arrayListM12042V0;
                        qz7Var2.f29618q = j;
                        qz7Var2.f29621t = 3;
                        str5 = str4;
                        if (m2974l(str5, j, e08Var2, qz7Var2) != obj3) {
                            str6 = str5;
                            xf5Var2 = xf5Var3;
                            arrayList = arrayListM12042V0;
                            if (m2973k(j, str6)) {
                                nq7Var = new nq7(sk5Var);
                            } else {
                                nq7Var = new pq7(arrayList);
                            }
                            xf5Var = xf5Var2;
                        }
                    }
                }
                return obj3;
            }
            nq7Var = new nq7(sk5Var);
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th3) {
            th = th3;
            xf5Var2 = xf5Var;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2973k(long j, String str) {
        return z14.m12812k(((h08) this.f7870c).mo240b(), str) && ((Number) ((h08) this.f7868a).mo240b()).longValue() == j;
    }

    /* JADX INFO: renamed from: l */
    public final Object m2974l(String str, long j, e08 e08Var, pn1 pn1Var) {
        if (!m2973k(j, str)) {
            return dc9.f5870a;
        }
        this.f7875h = new lz7(str, j, e08Var);
        return ((rx1) this.f7873f).m9441c(str, e08Var, pn1Var);
    }

    /* JADX INFO: renamed from: m */
    public final void m2975m(st1 st1Var) {
        this.f7875h = st1Var;
        ((mg8) this.f7868a).m7180l(st1Var != null ? new cu1(st1Var.f32835a, st1Var.f32836b, st1Var.f32837c) : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m2976n(String str, long j, pn1 pn1Var) {
        rz7 rz7Var;
        lz7 lz7Var;
        e08 e08Var;
        if (pn1Var instanceof rz7) {
            rz7Var = (rz7) pn1Var;
            int i = rz7Var.f31362p;
            if ((i & Integer.MIN_VALUE) != 0) {
                rz7Var.f31362p = i - Integer.MIN_VALUE;
            } else {
                rz7Var = new rz7(this, pn1Var);
            }
        } else {
            rz7Var = new rz7(this, pn1Var);
        }
        Object objM9440b = rz7Var.f31360n;
        int i2 = rz7Var.f31362p;
        if (i2 == 0) {
            yy4.m12769w(objM9440b);
            lz7 lz7Var2 = (lz7) this.f7875h;
            if (!z14.m12812k(lz7Var2 != null ? lz7Var2.f20610a : null, str) || (lz7Var = (lz7) this.f7875h) == null || lz7Var.f20611b != j) {
                this.f7875h = null;
                lz7Var = null;
            }
            if (lz7Var != null && (e08Var = lz7Var.f20612c) != null) {
                return e08Var;
            }
            rx1 rx1Var = (rx1) this.f7873f;
            rz7Var.f31358l = str;
            rz7Var.f31359m = j;
            rz7Var.f31362p = 1;
            objM9440b = rx1Var.m9440b(str, rz7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9440b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = rz7Var.f31359m;
            str = rz7Var.f31358l;
            yy4.m12769w(objM9440b);
        }
        e08 e08Var2 = (e08) objM9440b;
        if (!m2973k(j, str)) {
            return null;
        }
        if (e08Var2 != null) {
            this.f7875h = new lz7(str, j, e08Var2);
        }
        return e08Var2;
    }

    /* JADX INFO: renamed from: o */
    public final void m2977o(t07 t07Var) {
        if (z14.m12812k((t07) this.f7874g, t07Var)) {
            return;
        }
        this.f7874g = t07Var;
        xf8 xf8Var = (xf8) this.f7875h;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f7875h = null;
        mg8 mg8Var = (mg8) this.f7868a;
        dk3 dk3Var = new dk3(null, 31);
        mg8Var.getClass();
        mg8Var.m7181m(null, dk3Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009b A[Catch: all -> 0x00d5, TryCatch #1 {all -> 0x00d5, blocks: (B:32:0x0096, B:34:0x009b, B:35:0x00a1, B:27:0x0066, B:29:0x0072, B:30:0x007a), top: B:56:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #1 {all -> 0x00d5, blocks: (B:32:0x0096, B:34:0x009b, B:35:0x00a1, B:27:0x0066, B:29:0x0072, B:30:0x007a), top: B:56:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:15:0x0030, B:39:0x00b5, B:41:0x00bb, B:42:0x00c1, B:47:0x00cc, B:48:0x00d1), top: B:55:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #0 {all -> 0x00d2, blocks: (B:15:0x0030, B:39:0x00b5, B:41:0x00bb, B:42:0x00c1, B:47:0x00cc, B:48:0x00d1), top: B:55:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc A[Catch: all -> 0x00d2, TRY_ENTER, TryCatch #0 {all -> 0x00d2, blocks: (B:15:0x0030, B:39:0x00b5, B:41:0x00bb, B:42:0x00c1, B:47:0x00cc, B:48:0x00d1), top: B:55:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: p */
    public final Object m2978p(pn1 pn1Var) throws Throwable {
        sz7 sz7Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        String str;
        long jLongValue;
        Object objM2976n;
        Object nq7Var;
        e08 e08Var;
        Object objM2966d;
        Object pq7Var;
        if (pn1Var instanceof sz7) {
            sz7Var = (sz7) pn1Var;
            int i = sz7Var.f33135q;
            if ((i & Integer.MIN_VALUE) != 0) {
                sz7Var.f33135q = i - Integer.MIN_VALUE;
            } else {
                sz7Var = new sz7(this, pn1Var);
            }
        } else {
            sz7Var = new sz7(this, pn1Var);
        }
        sz7 sz7Var2 = sz7Var;
        Object obj = sz7Var2.f33133o;
        int i2 = sz7Var2.f33135q;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f7874g;
                sz7Var2.f33130l = xf5Var;
                sz7Var2.f33135q = 1;
                if (xf5Var.mo11012f(sz7Var2) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    long j = sz7Var2.f33132n;
                    str = sz7Var2.f33131m;
                    xf5 xf5Var3 = sz7Var2.f33130l;
                    try {
                        yy4.m12769w(obj);
                        objM2976n = obj;
                        xf5Var = xf5Var3;
                        jLongValue = j;
                        e08Var = (e08) objM2976n;
                        if (e08Var != null) {
                            sz7Var2.f33130l = xf5Var;
                            sz7Var2.f33131m = null;
                            sz7Var2.f33132n = jLongValue;
                            sz7Var2.f33135q = 3;
                            objM2966d = m2966d(str, jLongValue, e08Var, sz7Var2);
                            if (objM2966d != obj2) {
                                xf5 xf5Var4 = xf5Var;
                                obj = objM2966d;
                                xf5Var2 = xf5Var4;
                                pq7Var = (qq7) obj;
                                if (pq7Var instanceof pq7) {
                                    pq7Var = new pq7(dc9Var);
                                } else if (!(pq7Var instanceof nq7)) {
                                    throw new sf1();
                                }
                                Object obj3 = pq7Var;
                                xf5Var = xf5Var2;
                                nq7Var = obj3;
                            }
                            return obj2;
                        }
                        nq7Var = new pq7(dc9Var);
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    } catch (Throwable th2) {
                        th = th2;
                        xf5Var2 = xf5Var3;
                    }
                } else {
                    if (i2 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xf5Var2 = sz7Var2.f33130l;
                    try {
                        yy4.m12769w(obj);
                        pq7Var = (qq7) obj;
                        if (pq7Var instanceof pq7) {
                            pq7Var = new pq7(dc9Var);
                        } else if (!(pq7Var instanceof nq7)) {
                            throw new sf1();
                        }
                        Object obj4 = pq7Var;
                        xf5Var = xf5Var2;
                        nq7Var = obj4;
                        xf5Var.mo11013g(null);
                        return nq7Var;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                xf5Var2.mo11013g(null);
                throw th;
            }
            xf5 xf5Var5 = sz7Var2.f33130l;
            yy4.m12769w(obj);
            xf5Var = xf5Var5;
            str = (String) ((h08) this.f7870c).mo240b();
            if (str != null) {
                jLongValue = ((Number) ((h08) this.f7868a).mo240b()).longValue();
                sz7Var2.f33130l = xf5Var;
                sz7Var2.f33131m = str;
                sz7Var2.f33132n = jLongValue;
                sz7Var2.f33135q = 2;
                objM2976n = m2976n(str, jLongValue, sz7Var2);
                if (objM2976n != obj2) {
                    e08Var = (e08) objM2976n;
                    if (e08Var != null) {
                        nq7Var = new pq7(dc9Var);
                    } else {
                        sz7Var2.f33130l = xf5Var;
                        sz7Var2.f33131m = null;
                        sz7Var2.f33132n = jLongValue;
                        sz7Var2.f33135q = 3;
                        objM2966d = m2966d(str, jLongValue, e08Var, sz7Var2);
                        if (objM2966d != obj2) {
                            xf5 xf5Var6 = xf5Var;
                            obj = objM2966d;
                            xf5Var2 = xf5Var6;
                            pq7Var = (qq7) obj;
                            if (pq7Var instanceof pq7) {
                                pq7Var = new pq7(dc9Var);
                            } else if (!(pq7Var instanceof nq7)) {
                                throw new sf1();
                            }
                            Object obj5 = pq7Var;
                            xf5Var = xf5Var2;
                            nq7Var = obj5;
                        }
                    }
                }
                return obj2;
            }
            nq7Var = new nq7(sk5.f32500i);
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th4) {
            xf5 xf5Var7 = xf5Var;
            th = th4;
            xf5Var2 = xf5Var7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f9 A[Catch: all -> 0x0177, TryCatch #0 {all -> 0x0177, blocks: (B:56:0x00ed, B:58:0x00f9, B:60:0x0101, B:63:0x010d), top: B:84:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0101 A[Catch: all -> 0x0177, TryCatch #0 {all -> 0x0177, blocks: (B:56:0x00ed, B:58:0x00f9, B:60:0x0101, B:63:0x010d), top: B:84:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:63:0x010d A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #0 {all -> 0x0177, blocks: (B:56:0x00ed, B:58:0x00f9, B:60:0x0101, B:63:0x010d), top: B:84:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:69:0x014d A[Catch: all -> 0x017b, TryCatch #2 {all -> 0x017b, blocks: (B:67:0x0145, B:69:0x014d, B:70:0x0153, B:72:0x015f, B:73:0x0165, B:54:0x00ea, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d8), top: B:86:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0153 A[Catch: all -> 0x017b, TryCatch #2 {all -> 0x017b, blocks: (B:67:0x0145, B:69:0x014d, B:70:0x0153, B:72:0x015f, B:73:0x0165, B:54:0x00ea, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d8), top: B:86:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x015f A[Catch: all -> 0x017b, TryCatch #2 {all -> 0x017b, blocks: (B:67:0x0145, B:69:0x014d, B:70:0x0153, B:72:0x015f, B:73:0x0165, B:54:0x00ea, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d8), top: B:86:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0165 A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #2 {all -> 0x017b, blocks: (B:67:0x0145, B:69:0x014d, B:70:0x0153, B:72:0x015f, B:73:0x0165, B:54:0x00ea, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d8), top: B:86:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v5, types: [vf5] */
    /* JADX INFO: renamed from: q */
    public final Object m2979q(kd9 kd9Var, String str, long j, pn1 pn1Var) throws Throwable {
        xt1 xt1Var;
        Object obj;
        ?? r5;
        kd9 kd9Var2;
        xf5 xf5Var;
        ap1 ap1Var;
        ap1 ap1Var2;
        Object nq7Var;
        Object obj2;
        xf5 xf5Var2;
        C0561p3 c0561p3;
        long j2;
        String str2;
        kd9 kd9Var3;
        xf5 xf5Var3;
        C0561p3 c0561p3M8299a;
        Object objM652e;
        String str3;
        long j3;
        xf5 xf5Var4;
        C0561p3 c0561p4;
        xf5 xf5Var5;
        xf5 xf5Var6;
        xf5 xf5Var7;
        String str4 = str;
        long j4 = j;
        aw1 aw1Var = (aw1) this.f7873f;
        if (pn1Var instanceof xt1) {
            xt1Var = (xt1) pn1Var;
            int i = xt1Var.f40868s;
            if ((i & Integer.MIN_VALUE) != 0) {
                xt1Var.f40868s = i - Integer.MIN_VALUE;
            } else {
                xt1Var = new xt1(this, pn1Var);
            }
        } else {
            xt1Var = new xt1(this, pn1Var);
        }
        xt1 xt1Var2 = xt1Var;
        qo1 qo1Var = xt1Var2.f27540j;
        Object objM649b = xt1Var2.f40866q;
        int i2 = xt1Var2.f40868s;
        dc9 dc9Var = dc9.f5870a;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var3 = ap1.f1423i;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        j4 = xt1Var2.f40865p;
                        xf5 xf5Var8 = xt1Var2.f40863n;
                        String str5 = xt1Var2.f40862m;
                        kd9Var2 = xt1Var2.f40861l;
                        yy4.m12769w(objM649b);
                        xf5Var = xf5Var8;
                        str4 = str5;
                    } else {
                        if (i2 == 2) {
                            j4 = xt1Var2.f40865p;
                            xf5 xf5Var9 = xt1Var2.f40863n;
                            str4 = xt1Var2.f40862m;
                            kd9 kd9Var4 = xt1Var2.f40861l;
                            yy4.m12769w(objM649b);
                            kd9Var2 = kd9Var4;
                            ap1Var2 = ap1Var3;
                            xf5Var6 = xf5Var9;
                            C0561p3 c0561p5 = (C0561p3) objM649b;
                            xf5Var2 = xf5Var6;
                            c0561p3 = c0561p5;
                            j2 = j4;
                            str2 = str4;
                            kd9Var3 = kd9Var2;
                            xf5Var3 = xf5Var2;
                            try {
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!m2960r(this, str2, j2)) {
                                    nq7Var = new nq7(sk5Var);
                                } else if (c0561p3 == null) {
                                    m2975m(null);
                                    nq7Var = new pq7(dc9Var);
                                } else {
                                    c0561p3M8299a = C0561p3.m8299a(c0561p3, null, null, null, null, null, null, c0561p3.f26726u.m289b(kd9Var3), 7340031);
                                    yt1 yt1Var = new yt1(this, str2, j2, (byte) 0);
                                    xt1Var2.f40861l = null;
                                    xt1Var2.f40862m = str2;
                                    xt1Var2.f40863n = xf5Var3;
                                    xt1Var2.f40864o = c0561p3M8299a;
                                    xt1Var2.f40865p = j2;
                                    xt1Var2.f40868s = 3;
                                    objM652e = aw1Var.m652e(str2, c0561p3M8299a, yt1Var, xt1Var2);
                                    if (objM652e == ap1Var2) {
                                        return ap1Var2;
                                    }
                                    str3 = str2;
                                    j3 = j2;
                                    xf5Var4 = xf5Var3;
                                    objM649b = objM652e;
                                    c0561p4 = c0561p3M8299a;
                                }
                                xf5Var5 = xf5Var3;
                                obj2 = null;
                                xf5Var7 = xf5Var5;
                                xf5Var7.mo11013g(obj2);
                                return nq7Var;
                            } catch (Throwable th) {
                                th = th;
                                xf5Var = xf5Var3;
                                obj = null;
                                r5 = xf5Var;
                                r5.mo11013g(obj);
                                throw th;
                            }
                        }
                        if (i2 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = xt1Var2.f40865p;
                        c0561p4 = xt1Var2.f40864o;
                        xf5 xf5Var10 = xt1Var2.f40863n;
                        str3 = xt1Var2.f40862m;
                        yy4.m12769w(objM649b);
                        xf5Var4 = xf5Var10;
                    }
                    if (((Boolean) objM649b).booleanValue()) {
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (m2960r(this, str3, j3)) {
                            m2975m(new st1(str3, j3, c0561p4));
                            nq7Var = new pq7(dc9Var);
                            xf5Var5 = xf5Var4;
                        } else {
                            nq7Var = new nq7(sk5Var);
                            xf5Var5 = xf5Var4;
                        }
                    } else {
                        nq7Var = new nq7(sk5Var);
                        xf5Var5 = xf5Var4;
                    }
                    obj2 = null;
                    xf5Var7 = xf5Var5;
                    xf5Var7.mo11013g(obj2);
                    return nq7Var;
                }
                yy4.m12769w(objM649b);
                if (!m2960r(this, str4, j4)) {
                    return new nq7(sk5Var);
                }
                xf5 xf5Var11 = (xf5) this.f7874g;
                xt1Var2.f40861l = kd9Var;
                xt1Var2.f40862m = str4;
                xt1Var2.f40863n = xf5Var11;
                xt1Var2.f40865p = j4;
                xt1Var2.f40868s = 1;
                if (xf5Var11.mo11012f(xt1Var2) == ap1Var3) {
                    return ap1Var3;
                }
                kd9Var2 = kd9Var;
                xf5Var = xf5Var11;
                if (m2960r(this, str4, j4)) {
                    st1 st1Var = (st1) this.f7875h;
                    if (st1Var != null) {
                        if (z14.m12812k(st1Var.f32835a, str4)) {
                            ap1Var = ap1Var3;
                            if (st1Var.f32836b == j4) {
                            }
                            if (st1Var == null && (c0561p5 = st1Var.f32837c) != null) {
                                ap1Var2 = ap1Var;
                                xf5Var2 = xf5Var;
                            }
                            c0561p3 = c0561p5;
                            j2 = j4;
                            str2 = str4;
                            kd9Var3 = kd9Var2;
                            xf5Var3 = xf5Var2;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!m2960r(this, str2, j2)) {
                                nq7Var = new nq7(sk5Var);
                            } else if (c0561p3 == null) {
                                m2975m(null);
                                nq7Var = new pq7(dc9Var);
                            } else {
                                c0561p3M8299a = C0561p3.m8299a(c0561p3, null, null, null, null, null, null, c0561p3.f26726u.m289b(kd9Var3), 7340031);
                                yt1 yt1Var2 = new yt1(this, str2, j2, (byte) 0);
                                xt1Var2.f40861l = null;
                                xt1Var2.f40862m = str2;
                                xt1Var2.f40863n = xf5Var3;
                                xt1Var2.f40864o = c0561p3M8299a;
                                xt1Var2.f40865p = j2;
                                xt1Var2.f40868s = 3;
                                objM652e = aw1Var.m652e(str2, c0561p3M8299a, yt1Var2, xt1Var2);
                                if (objM652e == ap1Var2) {
                                    return ap1Var2;
                                }
                                str3 = str2;
                                j3 = j2;
                                xf5Var4 = xf5Var3;
                                objM649b = objM652e;
                                c0561p4 = c0561p3M8299a;
                                if (((Boolean) objM649b).booleanValue()) {
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var5 = xf5Var4;
                                } else {
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (m2960r(this, str3, j3)) {
                                        nq7Var = new nq7(sk5Var);
                                        xf5Var5 = xf5Var4;
                                    } else {
                                        m2975m(new st1(str3, j3, c0561p4));
                                        nq7Var = new pq7(dc9Var);
                                        xf5Var5 = xf5Var4;
                                    }
                                }
                                obj2 = null;
                                xf5Var7 = xf5Var5;
                            }
                            xf5Var5 = xf5Var3;
                            obj2 = null;
                            xf5Var7 = xf5Var5;
                        } else {
                            ap1Var = ap1Var3;
                        }
                        st1Var = null;
                        if (st1Var == null) {
                        }
                    } else {
                        ap1Var = ap1Var3;
                    }
                    xt1Var2.f40861l = kd9Var2;
                    xt1Var2.f40862m = str4;
                    xt1Var2.f40863n = xf5Var;
                    xt1Var2.f40865p = j4;
                    xt1Var2.f40868s = 2;
                    objM649b = aw1Var.m649b(str4, xt1Var2);
                    ap1Var2 = ap1Var;
                    xf5Var6 = xf5Var;
                    if (objM649b == ap1Var2) {
                        return ap1Var2;
                    }
                    C0561p3 c0561p6 = (C0561p3) objM649b;
                    xf5Var2 = xf5Var6;
                    c0561p3 = c0561p6;
                    j2 = j4;
                    str2 = str4;
                    kd9Var3 = kd9Var2;
                    xf5Var3 = xf5Var2;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m2960r(this, str2, j2)) {
                        nq7Var = new nq7(sk5Var);
                    } else if (c0561p3 == null) {
                        m2975m(null);
                        nq7Var = new pq7(dc9Var);
                    } else {
                        c0561p3M8299a = C0561p3.m8299a(c0561p3, null, null, null, null, null, null, c0561p3.f26726u.m289b(kd9Var3), 7340031);
                        yt1 yt1Var3 = new yt1(this, str2, j2, (byte) 0);
                        xt1Var2.f40861l = null;
                        xt1Var2.f40862m = str2;
                        xt1Var2.f40863n = xf5Var3;
                        xt1Var2.f40864o = c0561p3M8299a;
                        xt1Var2.f40865p = j2;
                        xt1Var2.f40868s = 3;
                        objM652e = aw1Var.m652e(str2, c0561p3M8299a, yt1Var3, xt1Var2);
                        if (objM652e == ap1Var2) {
                            return ap1Var2;
                        }
                        str3 = str2;
                        j3 = j2;
                        xf5Var4 = xf5Var3;
                        objM649b = objM652e;
                        c0561p4 = c0561p3M8299a;
                        if (((Boolean) objM649b).booleanValue()) {
                            nq7Var = new nq7(sk5Var);
                            xf5Var5 = xf5Var4;
                        } else {
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (m2960r(this, str3, j3)) {
                                nq7Var = new nq7(sk5Var);
                                xf5Var5 = xf5Var4;
                            } else {
                                m2975m(new st1(str3, j3, c0561p4));
                                nq7Var = new pq7(dc9Var);
                                xf5Var5 = xf5Var4;
                            }
                        }
                        obj2 = null;
                        xf5Var7 = xf5Var5;
                    }
                    xf5Var5 = xf5Var3;
                    obj2 = null;
                    xf5Var7 = xf5Var5;
                } else {
                    nq7Var = new nq7(sk5Var);
                    obj2 = null;
                    xf5Var7 = xf5Var;
                }
                xf5Var7.mo11013g(obj2);
                return nq7Var;
            } catch (Throwable th2) {
                th = th2;
                obj = null;
                r5 = xf5Var;
                r5.mo11013g(obj);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
            r5 = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0136  */
    /* JADX WARN: Code duplicated, block: B:70:0x0150  */
    /* JADX WARN: Code duplicated, block: B:73:0x0157 A[Catch: all -> 0x01fa, TryCatch #3 {all -> 0x01fa, blocks: (B:86:0x01c7, B:88:0x01cf, B:89:0x01d5, B:91:0x01e1, B:92:0x01e7, B:71:0x0151, B:73:0x0157, B:74:0x0160), top: B:107:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0160 A[Catch: all -> 0x01fa, TRY_LEAVE, TryCatch #3 {all -> 0x01fa, blocks: (B:86:0x01c7, B:88:0x01cf, B:89:0x01d5, B:91:0x01e1, B:92:0x01e7, B:71:0x0151, B:73:0x0157, B:74:0x0160), top: B:107:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0167  */
    /* JADX WARN: Code duplicated, block: B:79:0x017e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0181  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cf A[Catch: all -> 0x01fa, TryCatch #3 {all -> 0x01fa, blocks: (B:86:0x01c7, B:88:0x01cf, B:89:0x01d5, B:91:0x01e1, B:92:0x01e7, B:71:0x0151, B:73:0x0157, B:74:0x0160), top: B:107:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d5 A[Catch: all -> 0x01fa, TryCatch #3 {all -> 0x01fa, blocks: (B:86:0x01c7, B:88:0x01cf, B:89:0x01d5, B:91:0x01e1, B:92:0x01e7, B:71:0x0151, B:73:0x0157, B:74:0x0160), top: B:107:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01e1 A[Catch: all -> 0x01fa, TryCatch #3 {all -> 0x01fa, blocks: (B:86:0x01c7, B:88:0x01cf, B:89:0x01d5, B:91:0x01e1, B:92:0x01e7, B:71:0x0151, B:73:0x0157, B:74:0x0160), top: B:107:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e7 A[Catch: all -> 0x01fa, TRY_LEAVE, TryCatch #3 {all -> 0x01fa, blocks: (B:86:0x01c7, B:88:0x01cf, B:89:0x01d5, B:91:0x01e1, B:92:0x01e7, B:71:0x0151, B:73:0x0157, B:74:0x0160), top: B:107:0x0036 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00f5: MOVE (r5 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:246), block:B:53:0x00f3 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v6, types: [vf5] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [aw1] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX INFO: renamed from: s */
    public final Object m2980s(km2 km2Var, String str, long j, long j2, pn1 pn1Var) throws Throwable {
        zt1 zt1Var;
        Object obj;
        Object obj2;
        ?? r5;
        km2 km2Var2;
        String str2;
        xf5 xf5Var;
        long j3;
        long j4;
        dc9 dc9Var;
        km2 km2Var3;
        String str3;
        long j5;
        C0561p3 c0561p3;
        xf5 xf5Var2;
        C0561p3 c0561p4;
        String str4;
        km2 km2Var4;
        long j6;
        long j7;
        Object nq7Var;
        Object obj3;
        dc9 dc9Var2;
        String str5;
        xf5 xf5Var3;
        ek3 ek3Var;
        long j8;
        C0561p3 c0561p3M8299a;
        ?? r3;
        xf5 xf5Var4;
        String str6;
        String str7;
        ?? r6 = (aw1) this.f7873f;
        if (pn1Var instanceof zt1) {
            zt1Var = (zt1) pn1Var;
            int i = zt1Var.f43906t;
            if ((i & Integer.MIN_VALUE) != 0) {
                zt1Var.f43906t = i - Integer.MIN_VALUE;
            } else {
                zt1Var = new zt1(this, pn1Var);
            }
        } else {
            zt1Var = new zt1(this, pn1Var);
        }
        qo1 qo1Var = zt1Var.f27540j;
        Object objM649b = zt1Var.f43904r;
        int i2 = zt1Var.f43906t;
        dc9 dc9Var3 = dc9.f5870a;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    if (i2 == 0) {
                        yy4.m12769w(objM649b);
                        if (!m2961t(this, str, j)) {
                            return new nq7(sk5Var);
                        }
                        xf5 xf5Var5 = (xf5) this.f7874g;
                        km2Var2 = km2Var;
                        zt1Var.f43898l = km2Var2;
                        zt1Var.f43899m = str;
                        zt1Var.f43900n = xf5Var5;
                        zt1Var.f43902p = j;
                        zt1Var.f43903q = j2;
                        zt1Var.f43906t = 1;
                        if (xf5Var5.mo11012f(zt1Var) != ap1Var) {
                            str2 = str;
                            xf5Var = xf5Var5;
                            j3 = j2;
                            j4 = j;
                        }
                        return ap1Var;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            try {
                                if (i2 == 3) {
                                    j7 = zt1Var.f43902p;
                                    xf5 xf5Var6 = zt1Var.f43900n;
                                    str4 = zt1Var.f43899m;
                                    yy4.m12769w(objM649b);
                                    dc9Var = dc9Var3;
                                    xf5Var4 = xf5Var6;
                                    if (m2961t(this, str4, j7)) {
                                        nq7Var = new pq7(dc9Var);
                                        r6 = xf5Var4;
                                    } else {
                                        nq7Var = new nq7(sk5Var);
                                        r6 = xf5Var4;
                                    }
                                    r3 = r6;
                                    obj3 = null;
                                    r3.mo11013g(obj3);
                                    return nq7Var;
                                }
                                if (i2 != 4) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                j8 = zt1Var.f43902p;
                                C0561p3 c0561p5 = zt1Var.f43901o;
                                xf5 xf5Var7 = zt1Var.f43900n;
                                str5 = zt1Var.f43899m;
                                yy4.m12769w(objM649b);
                                ek3Var = this;
                                c0561p3M8299a = c0561p5;
                                dc9Var2 = dc9Var3;
                                xf5Var3 = xf5Var7;
                                if (((Boolean) objM649b).booleanValue()) {
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (m2961t(ek3Var, str5, j8)) {
                                        ek3Var.m2975m(new st1(str5, j8, c0561p3M8299a));
                                        nq7Var = new pq7(dc9Var2);
                                        r6 = xf5Var3;
                                    } else {
                                        nq7Var = new nq7(sk5Var);
                                        r6 = xf5Var3;
                                    }
                                } else {
                                    nq7Var = new nq7(sk5Var);
                                    r6 = xf5Var3;
                                }
                                r3 = r6;
                                obj3 = null;
                                r3.mo11013g(obj3);
                                return nq7Var;
                            } catch (Throwable th) {
                                th = th;
                                obj = null;
                                r5 = r6;
                                r5.mo11013g(obj);
                                throw th;
                            }
                        }
                        j3 = zt1Var.f43903q;
                        j5 = zt1Var.f43902p;
                        xf5 xf5Var8 = zt1Var.f43900n;
                        str3 = zt1Var.f43899m;
                        km2Var3 = zt1Var.f43898l;
                        yy4.m12769w(objM649b);
                        dc9Var = dc9Var3;
                        xf5Var = xf5Var8;
                        xf5Var2 = xf5Var;
                        str4 = str3;
                        km2Var4 = km2Var3;
                        c0561p4 = (C0561p3) objM649b;
                        j6 = j3;
                        j7 = j5;
                        try {
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (m2961t(this, str4, j7)) {
                                if (c0561p4 == null) {
                                    m2975m(null);
                                    zt1Var.f43898l = null;
                                    zt1Var.f43899m = str4;
                                    zt1Var.f43900n = xf5Var2;
                                    zt1Var.f43901o = null;
                                    zt1Var.f43902p = j7;
                                    zt1Var.f43903q = j6;
                                    zt1Var.f43906t = 3;
                                    if (r6.m648a(zt1Var) != ap1Var) {
                                        xf5Var4 = xf5Var2;
                                        if (m2961t(this, str4, j7)) {
                                            nq7Var = new pq7(dc9Var);
                                            r6 = xf5Var4;
                                        } else {
                                            nq7Var = new nq7(sk5Var);
                                            r6 = xf5Var4;
                                        }
                                        r3 = r6;
                                        obj3 = null;
                                    }
                                } else {
                                    dc9Var2 = dc9Var;
                                    String str8 = km2Var4.f18258a;
                                    String str9 = km2Var4.f18259b;
                                    String str10 = km2Var4.f18260c;
                                    long j9 = j7;
                                    str6 = km2Var4.f18261d;
                                    if (c0561p4.f26715j < j6) {
                                        str6 = null;
                                    }
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    c0561p3M8299a = C0561p3.m8299a(c0561p4, str8, str9, str10, str6, null, km2Var4.f18262e, null, 8322036);
                                    str7 = str4;
                                    yt1 yt1Var = new yt1(this, str7, j9, (byte) 1);
                                    ek3Var = this;
                                    j8 = j9;
                                    zt1Var.f43898l = null;
                                    zt1Var.f43899m = str7;
                                    zt1Var.f43900n = xf5Var2;
                                    zt1Var.f43901o = c0561p3M8299a;
                                    zt1Var.f43902p = j8;
                                    zt1Var.f43903q = j6;
                                    zt1Var.f43906t = 4;
                                    objM649b = r6.m652e(str7, c0561p3M8299a, yt1Var, zt1Var);
                                    if (objM649b != ap1Var) {
                                        xf5Var3 = xf5Var2;
                                        str5 = str7;
                                        if (((Boolean) objM649b).booleanValue()) {
                                            nq7Var = new nq7(sk5Var);
                                            r6 = xf5Var3;
                                        } else {
                                            qo1Var.getClass();
                                            b04.m782t(qo1Var);
                                            if (m2961t(ek3Var, str5, j8)) {
                                                nq7Var = new nq7(sk5Var);
                                                r6 = xf5Var3;
                                            } else {
                                                ek3Var.m2975m(new st1(str5, j8, c0561p3M8299a));
                                                nq7Var = new pq7(dc9Var2);
                                                r6 = xf5Var3;
                                            }
                                        }
                                        r3 = r6;
                                        obj3 = null;
                                    }
                                }
                                return ap1Var;
                            }
                            try {
                                nq7Var = new nq7(sk5Var);
                                obj3 = null;
                                r3 = xf5Var2;
                            } catch (Throwable th2) {
                                th = th2;
                                obj = null;
                                r5 = xf5Var2;
                                r5.mo11013g(obj);
                                throw th;
                            }
                            r3.mo11013g(obj3);
                            return nq7Var;
                        } catch (Throwable th3) {
                            th = th3;
                            r6 = xf5Var2;
                            obj = null;
                            r5 = r6;
                            r5.mo11013g(obj);
                            throw th;
                        }
                    }
                    j3 = zt1Var.f43903q;
                    j4 = zt1Var.f43902p;
                    xf5 xf5Var9 = zt1Var.f43900n;
                    str2 = zt1Var.f43899m;
                    km2Var2 = zt1Var.f43898l;
                    yy4.m12769w(objM649b);
                    xf5Var = xf5Var9;
                    if (m2961t(this, str2, j4)) {
                        st1 st1Var = (st1) this.f7875h;
                        if (st1Var != null) {
                            if (z14.m12812k(st1Var.f32835a, str2)) {
                                dc9Var = dc9Var3;
                                if (st1Var.f32836b == j4) {
                                }
                                if (st1Var == null && (c0561p3 = st1Var.f32837c) != null) {
                                    xf5Var2 = xf5Var;
                                    c0561p4 = c0561p3;
                                    str4 = str2;
                                    long j10 = j4;
                                    km2Var4 = km2Var2;
                                    j6 = j3;
                                    j7 = j10;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (m2961t(this, str4, j7)) {
                                        nq7Var = new nq7(sk5Var);
                                        obj3 = null;
                                        r3 = xf5Var2;
                                    } else if (c0561p4 == null) {
                                        m2975m(null);
                                        zt1Var.f43898l = null;
                                        zt1Var.f43899m = str4;
                                        zt1Var.f43900n = xf5Var2;
                                        zt1Var.f43901o = null;
                                        zt1Var.f43902p = j7;
                                        zt1Var.f43903q = j6;
                                        zt1Var.f43906t = 3;
                                        if (r6.m648a(zt1Var) != ap1Var) {
                                            xf5Var4 = xf5Var2;
                                            if (m2961t(this, str4, j7)) {
                                                nq7Var = new pq7(dc9Var);
                                                r6 = xf5Var4;
                                            } else {
                                                nq7Var = new nq7(sk5Var);
                                                r6 = xf5Var4;
                                            }
                                            r3 = r6;
                                            obj3 = null;
                                        }
                                    } else {
                                        dc9Var2 = dc9Var;
                                        String str11 = km2Var4.f18258a;
                                        String str12 = km2Var4.f18259b;
                                        String str13 = km2Var4.f18260c;
                                        long j11 = j7;
                                        str6 = km2Var4.f18261d;
                                        if (c0561p4.f26715j < j6) {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        c0561p3M8299a = C0561p3.m8299a(c0561p4, str11, str12, str13, str6, null, km2Var4.f18262e, null, 8322036);
                                        str7 = str4;
                                        yt1 yt1Var2 = new yt1(this, str7, j11, (byte) 1);
                                        ek3Var = this;
                                        j8 = j11;
                                        zt1Var.f43898l = null;
                                        zt1Var.f43899m = str7;
                                        zt1Var.f43900n = xf5Var2;
                                        zt1Var.f43901o = c0561p3M8299a;
                                        zt1Var.f43902p = j8;
                                        zt1Var.f43903q = j6;
                                        zt1Var.f43906t = 4;
                                        objM649b = r6.m652e(str7, c0561p3M8299a, yt1Var2, zt1Var);
                                        if (objM649b != ap1Var) {
                                            xf5Var3 = xf5Var2;
                                            str5 = str7;
                                            if (((Boolean) objM649b).booleanValue()) {
                                                nq7Var = new nq7(sk5Var);
                                                r6 = xf5Var3;
                                            } else {
                                                qo1Var.getClass();
                                                b04.m782t(qo1Var);
                                                if (m2961t(ek3Var, str5, j8)) {
                                                    nq7Var = new nq7(sk5Var);
                                                    r6 = xf5Var3;
                                                } else {
                                                    ek3Var.m2975m(new st1(str5, j8, c0561p3M8299a));
                                                    nq7Var = new pq7(dc9Var2);
                                                    r6 = xf5Var3;
                                                }
                                            }
                                            r3 = r6;
                                            obj3 = null;
                                        }
                                    }
                                }
                                return ap1Var;
                            }
                            dc9Var = dc9Var3;
                            st1Var = null;
                            if (st1Var == null) {
                            }
                        } else {
                            dc9Var = dc9Var3;
                        }
                        zt1Var.f43898l = km2Var2;
                        zt1Var.f43899m = str2;
                        zt1Var.f43900n = xf5Var;
                        zt1Var.f43902p = j4;
                        zt1Var.f43903q = j3;
                        zt1Var.f43906t = 2;
                        objM649b = r6.m649b(str2, zt1Var);
                        if (objM649b != ap1Var) {
                            km2Var3 = km2Var2;
                            str3 = str2;
                            j5 = j4;
                            xf5Var = xf5Var;
                            xf5Var2 = xf5Var;
                            str4 = str3;
                            km2Var4 = km2Var3;
                            c0561p4 = (C0561p3) objM649b;
                            j6 = j3;
                            j7 = j5;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (m2961t(this, str4, j7)) {
                                nq7Var = new nq7(sk5Var);
                                obj3 = null;
                                r3 = xf5Var2;
                            } else if (c0561p4 == null) {
                                m2975m(null);
                                zt1Var.f43898l = null;
                                zt1Var.f43899m = str4;
                                zt1Var.f43900n = xf5Var2;
                                zt1Var.f43901o = null;
                                zt1Var.f43902p = j7;
                                zt1Var.f43903q = j6;
                                zt1Var.f43906t = 3;
                                if (r6.m648a(zt1Var) != ap1Var) {
                                    xf5Var4 = xf5Var2;
                                    if (m2961t(this, str4, j7)) {
                                        nq7Var = new pq7(dc9Var);
                                        r6 = xf5Var4;
                                    } else {
                                        nq7Var = new nq7(sk5Var);
                                        r6 = xf5Var4;
                                    }
                                    r3 = r6;
                                    obj3 = null;
                                }
                            } else {
                                dc9Var2 = dc9Var;
                                String str14 = km2Var4.f18258a;
                                String str15 = km2Var4.f18259b;
                                String str16 = km2Var4.f18260c;
                                long j12 = j7;
                                str6 = km2Var4.f18261d;
                                if (c0561p4.f26715j < j6) {
                                    str6 = null;
                                }
                                if (str6 == null) {
                                    str6 = "";
                                }
                                c0561p3M8299a = C0561p3.m8299a(c0561p4, str14, str15, str16, str6, null, km2Var4.f18262e, null, 8322036);
                                str7 = str4;
                                yt1 yt1Var3 = new yt1(this, str7, j12, (byte) 1);
                                ek3Var = this;
                                j8 = j12;
                                zt1Var.f43898l = null;
                                zt1Var.f43899m = str7;
                                zt1Var.f43900n = xf5Var2;
                                zt1Var.f43901o = c0561p3M8299a;
                                zt1Var.f43902p = j8;
                                zt1Var.f43903q = j6;
                                zt1Var.f43906t = 4;
                                objM649b = r6.m652e(str7, c0561p3M8299a, yt1Var3, zt1Var);
                                if (objM649b != ap1Var) {
                                    xf5Var3 = xf5Var2;
                                    str5 = str7;
                                    if (((Boolean) objM649b).booleanValue()) {
                                        nq7Var = new nq7(sk5Var);
                                        r6 = xf5Var3;
                                    } else {
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (m2961t(ek3Var, str5, j8)) {
                                            nq7Var = new nq7(sk5Var);
                                            r6 = xf5Var3;
                                        } else {
                                            ek3Var.m2975m(new st1(str5, j8, c0561p3M8299a));
                                            nq7Var = new pq7(dc9Var2);
                                            r6 = xf5Var3;
                                        }
                                    }
                                    r3 = r6;
                                    obj3 = null;
                                }
                            }
                        }
                        return ap1Var;
                    }
                    nq7Var = new nq7(sk5Var);
                    obj3 = null;
                    r3 = xf5Var;
                    r3.mo11013g(obj3);
                    return nq7Var;
                } catch (Throwable th4) {
                    th = th4;
                    r6 = xf5Var;
                    obj = null;
                    r5 = r6;
                    r5.mo11013g(obj);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            obj = null;
            r5 = obj2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fa A[Catch: all -> 0x0172, TryCatch #0 {all -> 0x0172, blocks: (B:56:0x00ee, B:58:0x00fa, B:60:0x0102, B:63:0x010e), top: B:84:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0102 A[Catch: all -> 0x0172, TryCatch #0 {all -> 0x0172, blocks: (B:56:0x00ee, B:58:0x00fa, B:60:0x0102, B:63:0x010e), top: B:84:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:63:0x010e A[Catch: all -> 0x0172, TRY_LEAVE, TryCatch #0 {all -> 0x0172, blocks: (B:56:0x00ee, B:58:0x00fa, B:60:0x0102, B:63:0x010e), top: B:84:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148 A[Catch: all -> 0x0176, TryCatch #1 {all -> 0x0176, blocks: (B:67:0x0140, B:69:0x0148, B:70:0x014e, B:72:0x015a, B:73:0x0160, B:54:0x00eb, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d9), top: B:85:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014e A[Catch: all -> 0x0176, TryCatch #1 {all -> 0x0176, blocks: (B:67:0x0140, B:69:0x0148, B:70:0x014e, B:72:0x015a, B:73:0x0160, B:54:0x00eb, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d9), top: B:85:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x015a A[Catch: all -> 0x0176, TryCatch #1 {all -> 0x0176, blocks: (B:67:0x0140, B:69:0x0148, B:70:0x014e, B:72:0x015a, B:73:0x0160, B:54:0x00eb, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d9), top: B:85:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0160 A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #1 {all -> 0x0176, blocks: (B:67:0x0140, B:69:0x0148, B:70:0x014e, B:72:0x015a, B:73:0x0160, B:54:0x00eb, B:31:0x009c, B:37:0x00ae, B:39:0x00b4, B:41:0x00bc, B:47:0x00ca, B:52:0x00d9), top: B:85:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v5, types: [vf5] */
    /* JADX INFO: renamed from: u */
    public final Object m2981u(String str, String str2, long j, pn1 pn1Var) throws Throwable {
        au1 au1Var;
        Object obj;
        ?? r5;
        String str3;
        xf5 xf5Var;
        ap1 ap1Var;
        ap1 ap1Var2;
        Object nq7Var;
        Object obj2;
        xf5 xf5Var2;
        C0561p3 c0561p3;
        String str4;
        long j2;
        xf5 xf5Var3;
        String str5;
        C0561p3 c0561p3M8299a;
        Object objM652e;
        String str6;
        long j3;
        xf5 xf5Var4;
        C0561p3 c0561p4;
        xf5 xf5Var5;
        xf5 xf5Var6;
        xf5 xf5Var7;
        String str7 = str2;
        long j4 = j;
        aw1 aw1Var = (aw1) this.f7873f;
        if (pn1Var instanceof au1) {
            au1Var = (au1) pn1Var;
            int i = au1Var.f1677s;
            if ((i & Integer.MIN_VALUE) != 0) {
                au1Var.f1677s = i - Integer.MIN_VALUE;
            } else {
                au1Var = new au1(this, pn1Var);
            }
        } else {
            au1Var = new au1(this, pn1Var);
        }
        au1 au1Var2 = au1Var;
        qo1 qo1Var = au1Var2.f27540j;
        Object objM649b = au1Var2.f1675q;
        int i2 = au1Var2.f1677s;
        dc9 dc9Var = dc9.f5870a;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var3 = ap1.f1423i;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        j4 = au1Var2.f1674p;
                        xf5 xf5Var8 = au1Var2.f1672n;
                        String str8 = au1Var2.f1671m;
                        str3 = au1Var2.f1670l;
                        yy4.m12769w(objM649b);
                        xf5Var = xf5Var8;
                        str7 = str8;
                    } else {
                        if (i2 == 2) {
                            j4 = au1Var2.f1674p;
                            xf5 xf5Var9 = au1Var2.f1672n;
                            str7 = au1Var2.f1671m;
                            String str9 = au1Var2.f1670l;
                            yy4.m12769w(objM649b);
                            str3 = str9;
                            ap1Var2 = ap1Var3;
                            xf5Var6 = xf5Var9;
                            C0561p3 c0561p5 = (C0561p3) objM649b;
                            xf5Var2 = xf5Var6;
                            c0561p3 = c0561p5;
                            str4 = str3;
                            j2 = j4;
                            xf5Var3 = xf5Var2;
                            str5 = str7;
                            try {
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!m2962v(this, str5, j2)) {
                                    nq7Var = new nq7(sk5Var);
                                } else if (c0561p3 == null) {
                                    m2975m(null);
                                    nq7Var = new pq7(dc9Var);
                                } else {
                                    c0561p3M8299a = C0561p3.m8299a(c0561p3, null, null, null, null, str4, null, null, 8355839);
                                    yt1 yt1Var = new yt1(this, str5, j2, (byte) 2);
                                    au1Var2.f1670l = null;
                                    au1Var2.f1671m = str5;
                                    au1Var2.f1672n = xf5Var3;
                                    au1Var2.f1673o = c0561p3M8299a;
                                    au1Var2.f1674p = j2;
                                    au1Var2.f1677s = 3;
                                    objM652e = aw1Var.m652e(str5, c0561p3M8299a, yt1Var, au1Var2);
                                    if (objM652e == ap1Var2) {
                                        return ap1Var2;
                                    }
                                    str6 = str5;
                                    j3 = j2;
                                    xf5Var4 = xf5Var3;
                                    objM649b = objM652e;
                                    c0561p4 = c0561p3M8299a;
                                }
                                xf5Var5 = xf5Var3;
                                obj2 = null;
                                xf5Var7 = xf5Var5;
                                xf5Var7.mo11013g(obj2);
                                return nq7Var;
                            } catch (Throwable th) {
                                th = th;
                                xf5Var = xf5Var3;
                                obj = null;
                                r5 = xf5Var;
                                r5.mo11013g(obj);
                                throw th;
                            }
                        }
                        if (i2 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = au1Var2.f1674p;
                        c0561p4 = au1Var2.f1673o;
                        xf5 xf5Var10 = au1Var2.f1672n;
                        str6 = au1Var2.f1671m;
                        yy4.m12769w(objM649b);
                        xf5Var4 = xf5Var10;
                    }
                    if (((Boolean) objM649b).booleanValue()) {
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (m2962v(this, str6, j3)) {
                            m2975m(new st1(str6, j3, c0561p4));
                            nq7Var = new pq7(dc9Var);
                            xf5Var5 = xf5Var4;
                        } else {
                            nq7Var = new nq7(sk5Var);
                            xf5Var5 = xf5Var4;
                        }
                    } else {
                        nq7Var = new nq7(sk5Var);
                        xf5Var5 = xf5Var4;
                    }
                    obj2 = null;
                    xf5Var7 = xf5Var5;
                    xf5Var7.mo11013g(obj2);
                    return nq7Var;
                }
                yy4.m12769w(objM649b);
                if (!m2962v(this, str7, j4)) {
                    return new nq7(sk5Var);
                }
                xf5 xf5Var11 = (xf5) this.f7874g;
                au1Var2.f1670l = str;
                au1Var2.f1671m = str7;
                au1Var2.f1672n = xf5Var11;
                au1Var2.f1674p = j4;
                au1Var2.f1677s = 1;
                if (xf5Var11.mo11012f(au1Var2) == ap1Var3) {
                    return ap1Var3;
                }
                str3 = str;
                xf5Var = xf5Var11;
                if (m2962v(this, str7, j4)) {
                    st1 st1Var = (st1) this.f7875h;
                    if (st1Var != null) {
                        if (z14.m12812k(st1Var.f32835a, str7)) {
                            ap1Var = ap1Var3;
                            if (st1Var.f32836b == j4) {
                            }
                            if (st1Var == null && (c0561p5 = st1Var.f32837c) != null) {
                                ap1Var2 = ap1Var;
                                xf5Var2 = xf5Var;
                            }
                            c0561p3 = c0561p5;
                            str4 = str3;
                            j2 = j4;
                            xf5Var3 = xf5Var2;
                            str5 = str7;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!m2962v(this, str5, j2)) {
                                nq7Var = new nq7(sk5Var);
                            } else if (c0561p3 == null) {
                                m2975m(null);
                                nq7Var = new pq7(dc9Var);
                            } else {
                                c0561p3M8299a = C0561p3.m8299a(c0561p3, null, null, null, null, str4, null, null, 8355839);
                                yt1 yt1Var2 = new yt1(this, str5, j2, (byte) 2);
                                au1Var2.f1670l = null;
                                au1Var2.f1671m = str5;
                                au1Var2.f1672n = xf5Var3;
                                au1Var2.f1673o = c0561p3M8299a;
                                au1Var2.f1674p = j2;
                                au1Var2.f1677s = 3;
                                objM652e = aw1Var.m652e(str5, c0561p3M8299a, yt1Var2, au1Var2);
                                if (objM652e == ap1Var2) {
                                    return ap1Var2;
                                }
                                str6 = str5;
                                j3 = j2;
                                xf5Var4 = xf5Var3;
                                objM649b = objM652e;
                                c0561p4 = c0561p3M8299a;
                                if (((Boolean) objM649b).booleanValue()) {
                                    nq7Var = new nq7(sk5Var);
                                    xf5Var5 = xf5Var4;
                                } else {
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (m2962v(this, str6, j3)) {
                                        nq7Var = new nq7(sk5Var);
                                        xf5Var5 = xf5Var4;
                                    } else {
                                        m2975m(new st1(str6, j3, c0561p4));
                                        nq7Var = new pq7(dc9Var);
                                        xf5Var5 = xf5Var4;
                                    }
                                }
                                obj2 = null;
                                xf5Var7 = xf5Var5;
                            }
                            xf5Var5 = xf5Var3;
                            obj2 = null;
                            xf5Var7 = xf5Var5;
                        } else {
                            ap1Var = ap1Var3;
                        }
                        st1Var = null;
                        if (st1Var == null) {
                        }
                    } else {
                        ap1Var = ap1Var3;
                    }
                    au1Var2.f1670l = str3;
                    au1Var2.f1671m = str7;
                    au1Var2.f1672n = xf5Var;
                    au1Var2.f1674p = j4;
                    au1Var2.f1677s = 2;
                    objM649b = aw1Var.m649b(str7, au1Var2);
                    ap1Var2 = ap1Var;
                    xf5Var6 = xf5Var;
                    if (objM649b == ap1Var2) {
                        return ap1Var2;
                    }
                    C0561p3 c0561p6 = (C0561p3) objM649b;
                    xf5Var2 = xf5Var6;
                    c0561p3 = c0561p6;
                    str4 = str3;
                    j2 = j4;
                    xf5Var3 = xf5Var2;
                    str5 = str7;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (!m2962v(this, str5, j2)) {
                        nq7Var = new nq7(sk5Var);
                    } else if (c0561p3 == null) {
                        m2975m(null);
                        nq7Var = new pq7(dc9Var);
                    } else {
                        c0561p3M8299a = C0561p3.m8299a(c0561p3, null, null, null, null, str4, null, null, 8355839);
                        yt1 yt1Var3 = new yt1(this, str5, j2, (byte) 2);
                        au1Var2.f1670l = null;
                        au1Var2.f1671m = str5;
                        au1Var2.f1672n = xf5Var3;
                        au1Var2.f1673o = c0561p3M8299a;
                        au1Var2.f1674p = j2;
                        au1Var2.f1677s = 3;
                        objM652e = aw1Var.m652e(str5, c0561p3M8299a, yt1Var3, au1Var2);
                        if (objM652e == ap1Var2) {
                            return ap1Var2;
                        }
                        str6 = str5;
                        j3 = j2;
                        xf5Var4 = xf5Var3;
                        objM649b = objM652e;
                        c0561p4 = c0561p3M8299a;
                        if (((Boolean) objM649b).booleanValue()) {
                            nq7Var = new nq7(sk5Var);
                            xf5Var5 = xf5Var4;
                        } else {
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (m2962v(this, str6, j3)) {
                                nq7Var = new nq7(sk5Var);
                                xf5Var5 = xf5Var4;
                            } else {
                                m2975m(new st1(str6, j3, c0561p4));
                                nq7Var = new pq7(dc9Var);
                                xf5Var5 = xf5Var4;
                            }
                        }
                        obj2 = null;
                        xf5Var7 = xf5Var5;
                    }
                    xf5Var5 = xf5Var3;
                    obj2 = null;
                    xf5Var7 = xf5Var5;
                } else {
                    nq7Var = new nq7(sk5Var);
                    obj2 = null;
                    xf5Var7 = xf5Var;
                }
                xf5Var7.mo11013g(obj2);
                return nq7Var;
            } catch (Throwable th2) {
                th = th2;
                obj = null;
                r5 = xf5Var;
                r5.mo11013g(obj);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
            r5 = i2;
        }
    }

    public ek3(db1 db1Var, se7 se7Var, w52 w52Var, C0308i8 c0308i8) {
        this.f7870c = db1Var;
        this.f7869b = se7Var;
        this.f7872e = w52Var;
        this.f7873f = c0308i8;
        mg8 mg8VarM51e = a25.m51e(new dk3(null, 31));
        this.f7868a = mg8VarM51e;
        this.f7871d = ni0.m7572t(mg8VarM51e);
        e65.m2776G(db1Var, null, null, new C0045b4(this, null, (byte) 23), 3);
    }

    public ek3(gf9 gf9Var, gf9 gf9Var2, q84 q84Var, aw1 aw1Var) {
        this.f7870c = gf9Var;
        this.f7871d = gf9Var2;
        this.f7872e = q84Var;
        this.f7873f = aw1Var;
        this.f7874g = new xf5();
        mg8 mg8VarM51e = a25.m51e(null);
        this.f7868a = mg8VarM51e;
        this.f7869b = ni0.m7572t(mg8VarM51e);
    }

    public ek3(h08 h08Var, C0434lo c0434lo, j08 j08Var, j08 j08Var2, rx1 rx1Var, h08 h08Var2) {
        this.f7870c = h08Var;
        this.f7869b = c0434lo;
        this.f7871d = j08Var;
        this.f7872e = j08Var2;
        this.f7873f = rx1Var;
        this.f7868a = h08Var2;
        this.f7874g = new xf5();
    }
}
