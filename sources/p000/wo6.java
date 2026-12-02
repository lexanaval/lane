package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wo6 {

    /* JADX INFO: renamed from: a */
    public final tx9 f39053a;

    /* JADX INFO: renamed from: b */
    public final id0 f39054b;

    /* JADX INFO: renamed from: c */
    public final ig9 f39055c;

    /* JADX INFO: renamed from: d */
    public final xs7 f39056d;

    /* JADX INFO: renamed from: e */
    public final C0389kg f39057e;

    /* JADX INFO: renamed from: f */
    public final f84 f39058f;

    /* JADX INFO: renamed from: g */
    public final d54 f39059g;

    /* JADX INFO: renamed from: h */
    public final n84 f39060h;

    /* JADX INFO: renamed from: i */
    public final s84 f39061i;

    /* JADX INFO: renamed from: s */
    public ym6 f39071s;

    /* JADX INFO: renamed from: t */
    public String f39072t;

    /* JADX INFO: renamed from: j */
    public final xf5 f39062j = new xf5();

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f39063k = new LinkedHashMap();

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f39064l = new LinkedHashMap();

    /* JADX INFO: renamed from: m */
    public final LinkedHashMap f39065m = new LinkedHashMap();

    /* JADX INFO: renamed from: n */
    public final LinkedHashMap f39066n = new LinkedHashMap();

    /* JADX INFO: renamed from: o */
    public final l54 f39067o = yb4.m12578h(new lk6((byte) 14));

    /* JADX INFO: renamed from: p */
    public final LinkedHashMap f39068p = new LinkedHashMap();

    /* JADX INFO: renamed from: q */
    public final LinkedHashMap f39069q = new LinkedHashMap();

    /* JADX INFO: renamed from: r */
    public final LinkedHashMap f39070r = new LinkedHashMap();

    /* JADX INFO: renamed from: u */
    public long f39073u = -1;

    public wo6(tx9 tx9Var, id0 id0Var, ig9 ig9Var, xs7 xs7Var, C0389kg c0389kg, f84 f84Var, d54 d54Var, n84 n84Var, s84 s84Var) {
        this.f39053a = tx9Var;
        this.f39054b = id0Var;
        this.f39055c = ig9Var;
        this.f39056d = xs7Var;
        this.f39057e = c0389kg;
        this.f39058f = f84Var;
        this.f39059g = d54Var;
        this.f39060h = n84Var;
        this.f39061i = s84Var;
    }

    /* JADX INFO: renamed from: H */
    public static final Boolean m11612H(wo6 wo6Var, String str, long j, nn1 nn1Var) {
        b04.m782t(nn1Var.mo914q());
        return Boolean.valueOf(wo6Var.m11638Q(j, str) && !wo6Var.f39054b.f14301A);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ Object m11613I(wo6 wo6Var, String str, int i, int i2, uk5 uk5Var, String str2, long j, String str3, jk4 jk4Var, List list, String str4, es6 es6Var, nn1 nn1Var, int i3) {
        return wo6Var.m11633G(str, i, i2, uk5Var, str2, j, str3, (i3 & 128) != 0 ? null : jk4Var, (i3 & 256) != 0 ? wn2.f38991i : list, (i3 & 512) != 0 ? null : str4, (i3 & 1024) != 0 ? es6.f8336k : es6Var, nn1Var);
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m11614J(jk4 jk4Var, String str) {
        return jk4Var != null && z14.m12812k(vz4.m11206t(jk4Var.f16358h), str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: N */
    public static final Object m11615N(wo6 wo6Var, String str, long j, C0561p3 c0561p3, String str2, jk4 jk4Var, pn1 pn1Var) {
        io6 io6Var;
        long j2;
        if (pn1Var instanceof io6) {
            io6Var = (io6) pn1Var;
            int i = io6Var.f14947p;
            if ((i & Integer.MIN_VALUE) != 0) {
                io6Var.f14947p = i - Integer.MIN_VALUE;
            } else {
                io6Var = new io6(pn1Var);
            }
        } else {
            io6Var = new io6(pn1Var);
        }
        Object objM2782O = io6Var.f14946o;
        int i2 = io6Var.f14947p;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            om5 om5Var = om5.f25906j;
            j2 = j;
            ti2 ti2Var = new ti2(wo6Var, jk4Var, str, j2, c0561p3, str2, null);
            io6Var.f14943l = wo6Var;
            io6Var.f14944m = str;
            io6Var.f14945n = j2;
            io6Var.f14947p = 1;
            objM2782O = e65.m2782O(om5Var, ti2Var, io6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2782O == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = io6Var.f14945n;
            String str3 = io6Var.f14944m;
            wo6 wo6Var2 = io6Var.f14943l;
            yy4.m12769w(objM2782O);
            j2 = j3;
            str = str3;
            wo6Var = wo6Var2;
        }
        qq7 qq7Var = (qq7) objM2782O;
        qo1 qo1Var = io6Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        return m11616O(wo6Var, str, j2) ? qq7Var : new nq7(sk5.f32500i);
    }

    /* JADX INFO: renamed from: O */
    public static final boolean m11616O(wo6 wo6Var, String str, long j) {
        return wo6Var.m11638Q(j, str) && !wo6Var.f39054b.f14301A;
    }

    /* JADX INFO: renamed from: T */
    public static final boolean m11617T(wo6 wo6Var, String str, long j) {
        return wo6Var.m11638Q(j, str) && !wo6Var.f39054b.f14301A;
    }

    /* JADX INFO: renamed from: W */
    public static boolean m11618W(ul6 ul6Var) {
        long j = ul6Var.f35864b;
        List list = ul6Var.f35865c;
        if (j < 0) {
            return false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!m11619X((String) it.next())) {
                    return false;
                }
            }
        }
        return xb1.m12052c0(list).size() == list.size();
    }

    /* JADX INFO: renamed from: X */
    public static boolean m11619X(String str) {
        return !nl8.m7654p0(str) && str.length() <= 512;
    }

    /* JADX INFO: renamed from: c0 */
    public static jk4 m11620c0(jk4 jk4Var, ul6 ul6Var) {
        if (ul6Var.f35864b < jk4Var.f16360j) {
            return m11621d0(jk4Var, ul6Var);
        }
        gk4 gk4VarM4126a = gk4.m4126a(jk4Var.f16366p);
        long j = ul6Var.f35864b;
        List list = ul6Var.f35865c;
        return jk4.m5723a(jk4Var, null, null, null, list, null, null, list.size(), j, null, null, null, gk4VarM4126a, false, 97487);
    }

    /* JADX INFO: renamed from: d0 */
    public static jk4 m11621d0(jk4 jk4Var, ul6 ul6Var) {
        return jk4.m5723a(jk4Var, null, null, null, null, null, null, 0, Math.max(jk4Var.f16360j, ul6Var.f35864b), null, null, null, gk4.m4126a(jk4Var.f16366p), false, 97791);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m11622e(wo6 wo6Var, String str, boolean z, String str2, nn1 nn1Var, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return wo6Var.m11650d(str, z, str2, es6.f8336k, nn1Var);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m11623f(wo6 wo6Var, String str, long j) {
        return wo6Var.m11638Q(j, str) && !wo6Var.f39054b.f14301A;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m11624k(ym6 ym6Var, long j, long j2) {
        long j3 = ym6Var.f42066b;
        return j >= j3 && j - j3 < j2;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ Object m11625u(wo6 wo6Var, String str, int i, int i2, boolean z, String str2, es6 es6Var, nn1 nn1Var, int i3) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        if ((i3 & 4) != 0) {
            i2 = 20;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 16) != 0) {
            str2 = null;
        }
        if ((i3 & 32) != 0) {
            es6Var = es6.f8336k;
        }
        return wo6Var.m11663t(str, i, i2, z, str2, es6Var, (i3 & 64) != 0, nn1Var);
    }

    /* JADX INFO: renamed from: z */
    public static uk5 m11626z(nr6 nr6Var) {
        if (nr6Var instanceof kr6) {
            return ((kr6) nr6Var).f18509i;
        }
        if (!(nr6Var instanceof mr6)) {
            return new pk5(409, "Playlist changed. Retry the selected action.", null, null, 12);
        }
        mr6 mr6Var = (mr6) nr6Var;
        return new pk5(mr6Var.f22668i, mr6Var.f22670k, null, mr6Var.f22669j, 4);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0226  */
    /* JADX WARN: Code duplicated, block: B:117:0x022e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0247  */
    /* JADX WARN: Code duplicated, block: B:124:0x0256 A[Catch: all -> 0x03f9, TryCatch #36 {all -> 0x03f9, blocks: (B:122:0x024c, B:124:0x0256, B:126:0x025c), top: B:218:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x025f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0342  */
    /* JADX WARN: Code duplicated, block: B:175:0x0391  */
    /* JADX WARN: Code duplicated, block: B:200:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:204:0x0405  */
    /* JADX WARN: Code duplicated, block: B:222:0x0265 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x035a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x03b5 -> B:180:0x03b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: A */
    public final java.lang.Object m11627A(java.lang.String r19, java.lang.String r20, long r21, p000.pn1 r23) {
        /*
            Method dump skipped, instruction units count: 1064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11627A(java.lang.String, java.lang.String, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025d  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0303  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:72:0x0194  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0211  */
    /* JADX WARN: Code duplicated, block: B:94:0x0236  */
    /* JADX WARN: Code duplicated, block: B:96:0x023e  */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0286, code lost:
    
        if (r5.m12315g(r0, r11, r21, r22, r10, r24) == r7) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02c6, code lost:
    
        if (r2 != r7) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02ea, code lost:
    
        if (r2 == r7) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x010a, code lost:
    
        if (p000.nv4.m7758q((p000.zl4) ((p000.pq7) r2).f27693a, r12) == false) goto L135;
     */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11628B(java.lang.String r19, int r20, int r21, p000.jk4 r22, p000.kx5 r23, java.lang.String r24, long r25, p000.nn1 r27) {
        /*
            Method dump skipped, instruction units count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11628B(java.lang.String, int, int, jk4, kx5, java.lang.String, long, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x0201  */
    /* JADX WARN: Code duplicated, block: B:123:0x0204  */
    /* JADX WARN: Code duplicated, block: B:127:0x021f  */
    /* JADX WARN: Code duplicated, block: B:147:0x025d  */
    /* JADX WARN: Code duplicated, block: B:167:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:189:0x0347  */
    /* JADX WARN: Code duplicated, block: B:191:0x034b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0351  */
    /* JADX WARN: Code duplicated, block: B:199:0x0358  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0289, code lost:
    
        if (r0 != r7) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02b2, code lost:
    
        if (r0 != r7) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02f7, code lost:
    
        if (r10.m12314f(r5, r0, r2) == r7) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0316, code lost:
    
        if (r0 != r7) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0335, code lost:
    
        if (r0 == r7) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        if (r0 != r7) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11629C(long r19, p000.pn1 r21, p000.jk4 r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 886
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11629C(long, pn1, jk4, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:131:0x0220  */
    /* JADX WARN: Code duplicated, block: B:138:0x0240  */
    /* JADX WARN: Code duplicated, block: B:140:0x0248  */
    /* JADX WARN: Code duplicated, block: B:142:0x024e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0251  */
    /* JADX WARN: Code duplicated, block: B:148:0x026e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0274 A[Catch: m58 -> 0x02a7, qa1 -> 0x02a9, m48 -> 0x02ab, kd0 -> 0x02f4, CancellationException -> 0x02fb, IOException | Exception -> 0x0301, IOException | Exception -> 0x0301, TryCatch #28 {IOException | Exception -> 0x0301, blocks: (B:15:0x003a, B:18:0x0049, B:18:0x0049, B:153:0x028f, B:153:0x028f, B:21:0x005a, B:21:0x005a, B:149:0x0270, B:149:0x0270, B:151:0x0274, B:151:0x0274, B:146:0x0257, B:146:0x0257), top: B:189:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x028f A[Catch: m58 -> 0x02a7, qa1 -> 0x02a9, m48 -> 0x02ab, kd0 -> 0x02f4, CancellationException -> 0x02fb, IOException | Exception -> 0x0301, IOException | Exception -> 0x0301, PHI: r1 r3 r6 r8 r9
  0x028f: PHI (r1v10 boolean) = (r1v8 boolean), (r1v8 boolean), (r1v11 boolean) binds: [B:150:0x0272, B:152:0x028d, B:18:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x028f: PHI (r3v40 java.lang.String) = (r3v38 java.lang.String), (r3v38 java.lang.String), (r3v41 java.lang.String) binds: [B:150:0x0272, B:152:0x028d, B:18:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x028f: PHI (r6v55 long) = (r6v53 long), (r6v53 long), (r6v56 long) binds: [B:150:0x0272, B:152:0x028d, B:18:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x028f: PHI (r8v23 xs7) = (r8v21 xs7), (r8v21 xs7), (r8v24 xs7) binds: [B:150:0x0272, B:152:0x028d, B:18:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x028f: PHI (r9v49 java.lang.String) = (r9v46 java.lang.String), (r9v46 java.lang.String), (r9v50 java.lang.String) binds: [B:150:0x0272, B:152:0x028d, B:18:0x0049] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #28 {IOException | Exception -> 0x0301, blocks: (B:15:0x003a, B:18:0x0049, B:18:0x0049, B:153:0x028f, B:153:0x028f, B:21:0x005a, B:21:0x005a, B:149:0x0270, B:149:0x0270, B:151:0x0274, B:151:0x0274, B:146:0x0257, B:146:0x0257), top: B:189:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:181:0x0304  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02a4, code lost:
    
        if (r8.m12312d(r3, r9, r2) == r5) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ca, code lost:
    
        if (r0 != r5) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02eb, code lost:
    
        if (r0 == r5) goto L171;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [wo6] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11630D(java.lang.String r18, java.lang.String r19, boolean r20, java.lang.String r21, long r22, p000.pn1 r24) {
        /*
            Method dump skipped, instruction units count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11630D(java.lang.String, java.lang.String, boolean, java.lang.String, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:121:0x0209 A[Catch: m58 -> 0x026f, qa1 -> 0x0272, m48 -> 0x0275, kd0 -> 0x02ba, CancellationException -> 0x02c1, IOException | Exception -> 0x02c7, IOException | Exception -> 0x02c7, TryCatch #1 {IOException | Exception -> 0x02c7, blocks: (B:15:0x0042, B:18:0x0053, B:18:0x0053, B:135:0x024b, B:135:0x024b, B:137:0x0251, B:137:0x0251, B:21:0x0062, B:21:0x0062, B:119:0x0205, B:119:0x0205, B:121:0x0209, B:121:0x0209, B:123:0x020f, B:123:0x020f, B:125:0x0215, B:125:0x0215, B:128:0x021f, B:128:0x021f, B:130:0x0229, B:130:0x0229, B:116:0x01e6, B:116:0x01e6), top: B:176:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x021d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0251 A[Catch: m58 -> 0x026b, qa1 -> 0x026d, m48 -> 0x0275, kd0 -> 0x02ba, CancellationException -> 0x02c1, IOException | Exception -> 0x02c7, IOException | Exception -> 0x02c7, TRY_LEAVE, TryCatch #1 {IOException | Exception -> 0x02c7, blocks: (B:15:0x0042, B:18:0x0053, B:18:0x0053, B:135:0x024b, B:135:0x024b, B:137:0x0251, B:137:0x0251, B:21:0x0062, B:21:0x0062, B:119:0x0205, B:119:0x0205, B:121:0x0209, B:121:0x0209, B:123:0x020f, B:123:0x020f, B:125:0x0215, B:125:0x0215, B:128:0x021f, B:128:0x021f, B:130:0x0229, B:130:0x0229, B:116:0x01e6, B:116:0x01e6), top: B:176:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:90:0x0158  */
    /* JADX WARN: Code duplicated, block: B:98:0x018b  */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0268, code lost:
    
        if (r9.m12314f(r8, r0, r2) == r6) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0292, code lost:
    
        if (r0 != r6) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02b1, code lost:
    
        if (r0 == r6) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11631E(p000.ul6 r19, java.lang.String r20, long r21, p000.nn1 r23) {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11631E(ul6, java.lang.String, long, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:148:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:150:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:152:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:154:0x04de  */
    /* JADX WARN: Code duplicated, block: B:156:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:161:0x0531  */
    /* JADX WARN: Code duplicated, block: B:163:0x053a  */
    /* JADX WARN: Code duplicated, block: B:165:0x053e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0575  */
    /* JADX WARN: Code duplicated, block: B:327:0x0395 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v131 */
    /* JADX WARN: Type inference failed for: r0v139 */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r10v0, types: [qk5] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2, types: [cn6] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [cn6] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [int] */
    /* JADX WARN: Type inference failed for: r10v29, types: [cn6] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31, types: [uk5] */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34, types: [cn6] */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v60 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v63 */
    /* JADX WARN: Type inference failed for: r10v64 */
    /* JADX WARN: Type inference failed for: r10v65 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v27, types: [v02] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v49, types: [v02] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r12v14, types: [cn6] */
    /* JADX WARN: Type inference failed for: r12v32, types: [cn6] */
    /* JADX WARN: Type inference failed for: r12v33, types: [cn6] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v36, types: [tr6, uk5, v02] */
    /* JADX WARN: Type inference failed for: r15v43 */
    /* JADX WARN: Type inference failed for: r15v44 */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Type inference failed for: r15v47 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v7, types: [ny] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v28 */
    /* JADX WARN: Type inference failed for: r16v29 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v32 */
    /* JADX WARN: Type inference failed for: r16v33 */
    /* JADX WARN: Type inference failed for: r16v34 */
    /* JADX WARN: Type inference failed for: r16v35 */
    /* JADX WARN: Type inference failed for: r16v36 */
    /* JADX WARN: Type inference failed for: r16v37 */
    /* JADX WARN: Type inference failed for: r16v38 */
    /* JADX WARN: Type inference failed for: r16v39 */
    /* JADX WARN: Type inference failed for: r16v40 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v15 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r30v12 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25, types: [int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v70, types: [int] */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v87 */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [v02] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [v02] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42, types: [cn6] */
    /* JADX WARN: Type inference failed for: r7v47, types: [v02] */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49, types: [v02] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v82 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v35, types: [cn6] */
    /* JADX WARN: Type inference failed for: r8v45, types: [cn6] */
    /* JADX WARN: Type inference failed for: r8v51, types: [cn6] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [cn6] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29, types: [cn6] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32, types: [cn6] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41, types: [v02] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v54, types: [int] */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v58, types: [int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v60, types: [int] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v69 */
    /* JADX WARN: Type inference failed for: r9v70 */
    /* JADX WARN: Type inference failed for: r9v71 */
    /* JADX WARN: Type inference failed for: r9v72 */
    /* JADX WARN: Type inference failed for: r9v73 */
    /* JADX WARN: Type inference failed for: r9v74 */
    /* JADX WARN: Type inference failed for: r9v75 */
    /* JADX WARN: Type inference failed for: r9v76 */
    /* JADX WARN: Type inference failed for: r9v77 */
    /* JADX WARN: Type inference failed for: r9v78 */
    /* JADX WARN: Type inference failed for: r9v79 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v81 */
    /* JADX WARN: Type inference failed for: r9v82 */
    /* JADX WARN: Type inference failed for: r9v83 */
    /* JADX WARN: Type inference failed for: r9v84 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v86 */
    /* JADX WARN: Type inference failed for: r9v87 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:167:0x0560 -> B:94:0x0392). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:215:0x069d -> B:216:0x06a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:255:0x07af -> B:44:0x0204). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: F */
    public final java.lang.Object m11632F(java.lang.String r30, p000.en6 r31, java.lang.String r32, long r33, p000.pn1 r35) {
        /*
            Method dump skipped, instruction units count: 2302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11632F(java.lang.String, en6, java.lang.String, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:991:0x21a1 -> B:992:0x21b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 91541. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: G */
    public final java.lang.Object m11633G(java.lang.String r44, int r45, int r46, p000.uk5 r47, java.lang.String r48, long r49, java.lang.String r51, p000.jk4 r52, java.util.List r53, java.lang.String r54, p000.es6 r55, p000.nn1 r56) {
        /*
            Method dump skipped, instruction units count: 9154
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11633G(java.lang.String, int, int, uk5, java.lang.String, long, java.lang.String, jk4, java.util.List, java.lang.String, es6, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0262  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:57:0x0134  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fb  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0213, code lost:
    
        if (r4.m12312d(r0, r8, r7) == r11) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0231, code lost:
    
        if (r5 != r11) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x024f, code lost:
    
        if (r5 == r11) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0166, code lost:
    
        if (r5 != r11) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r16v0, types: [wo6] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [long] */
    /* JADX WARN: Type inference failed for: r1v7, types: [long] */
    /* JADX WARN: Type inference failed for: r1v9, types: [long] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [long] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [long] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [long] */
    /* JADX WARN: Type inference failed for: r4v10, types: [xs7] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [ig9] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.String] */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11634K(java.lang.String r17, java.lang.String r18, long r19, p000.pn1 r21) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11634K(java.lang.String, java.lang.String, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0106 A[Catch: all -> 0x0110, TRY_LEAVE, TryCatch #0 {all -> 0x0110, blocks: (B:14:0x0037, B:39:0x00d6, B:41:0x00e4, B:43:0x00e8, B:45:0x00ec, B:46:0x00fa, B:49:0x0100, B:50:0x0105, B:51:0x0106), top: B:62:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: L */
    public final Object m11635L(String str, nn1 nn1Var) throws Throwable {
        go6 go6Var;
        long jM5005n;
        String str2;
        String str3;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        qq7 nq7Var;
        String str4;
        if (nn1Var instanceof go6) {
            go6Var = (go6) nn1Var;
            int i = go6Var.f11575r;
            if ((i & Integer.MIN_VALUE) != 0) {
                go6Var.f11575r = i - Integer.MIN_VALUE;
            } else {
                go6Var = new go6(this, nn1Var);
            }
        } else {
            go6Var = new go6(this, nn1Var);
        }
        go6 go6Var2 = go6Var;
        qo1 qo1Var = go6Var2.f27540j;
        Object obj = go6Var2.f11573p;
        int i2 = go6Var2.f11575r;
        sk5 sk5Var = sk5.f32500i;
        id0 id0Var = this.f39054b;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                String strM5004m = id0Var.m5004m();
                jM5005n = id0Var.m5005n();
                str2 = str;
                go6Var2.f11569l = str2;
                go6Var2.f11570m = strM5004m;
                xf5 xf5Var3 = this.f39062j;
                go6Var2.f11571n = xf5Var3;
                go6Var2.f11572o = jM5005n;
                go6Var2.f11575r = 1;
                if (xf5Var3.mo11012f(go6Var2) != ap1Var) {
                    str3 = strM5004m;
                    xf5Var = xf5Var3;
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j = go6Var2.f11572o;
                xf5Var2 = go6Var2.f11571n;
                str4 = go6Var2.f11570m;
                try {
                    yy4.m12769w(obj);
                    jM5005n = j;
                    qq7 qq7Var = (qq7) obj;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (m11638Q(jM5005n, str4) || id0Var.f14301A) {
                        m11647b();
                        nq7Var = new nq7(sk5Var);
                    } else if (qq7Var instanceof pq7) {
                        nq7Var = new pq7(((an6) ((pq7) qq7Var).f27693a).f1108a);
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            throw new sf1();
                        }
                        nq7Var = qq7Var;
                    }
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return nq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            long j2 = go6Var2.f11572o;
            xf5 xf5Var4 = go6Var2.f11571n;
            String str5 = go6Var2.f11570m;
            String str6 = go6Var2.f11569l;
            yy4.m12769w(obj);
            xf5Var = xf5Var4;
            str3 = str5;
            str2 = str6;
            jM5005n = j2;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (!m11647b() || str3 == null || !m11638Q(jM5005n, str3) || id0Var.f14301A) {
                nq7Var = new nq7(sk5Var);
            } else if (nl8.m7654p0(str2)) {
                nq7Var = new nq7(new pk5(400, "Invalid playlist ID", null, null, 12));
            } else {
                if (!((Boolean) this.f39058f.mo240b()).booleanValue()) {
                    go6Var2.f11569l = null;
                    go6Var2.f11570m = str3;
                    go6Var2.f11571n = xf5Var;
                    go6Var2.f11572o = jM5005n;
                    go6Var2.f11575r = 2;
                    Object objM11622e = m11622e(this, str2, true, null, go6Var2, 12);
                    if (objM11622e != ap1Var) {
                        xf5Var2 = xf5Var;
                        obj = objM11622e;
                        str4 = str3;
                        qq7 qq7Var2 = (qq7) obj;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (m11638Q(jM5005n, str4)) {
                            m11647b();
                            nq7Var = new nq7(sk5Var);
                        } else {
                            m11647b();
                            nq7Var = new nq7(sk5Var);
                        }
                        xf5Var = xf5Var2;
                    }
                    return ap1Var;
                }
                nq7Var = new nq7(qk5.f28926i);
            }
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th3) {
            th = th3;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0290  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:146:0x02dc A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e0 A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:150:0x02e8 A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0300  */
    /* JADX WARN: Code duplicated, block: B:155:0x0308 A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:157:0x030c A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0316 A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:160:0x031c  */
    /* JADX WARN: Code duplicated, block: B:163:0x032d A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0334 A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:166:0x033c A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0367 A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x036b A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0377 A[Catch: all -> 0x05a9, TRY_LEAVE, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0396  */
    /* JADX WARN: Code duplicated, block: B:182:0x039b  */
    /* JADX WARN: Code duplicated, block: B:185:0x03a4 A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x03ab A[Catch: all -> 0x05a9, TRY_LEAVE, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03db  */
    /* JADX WARN: Code duplicated, block: B:192:0x03e7 A[Catch: all -> 0x05d6, TryCatch #41 {all -> 0x05d6, blocks: (B:257:0x0547, B:230:0x04ab, B:235:0x04d6, B:208:0x0445, B:228:0x048c, B:233:0x04b7, B:218:0x045f, B:220:0x046c, B:223:0x0477, B:225:0x0481, B:238:0x04e7, B:263:0x057b, B:190:0x03e1, B:192:0x03e7, B:194:0x03eb, B:196:0x03f9, B:197:0x0400, B:199:0x0408, B:201:0x040e, B:203:0x0418, B:205:0x041e, B:264:0x057c, B:266:0x059d, B:267:0x05a2, B:180:0x0397, B:278:0x05d5), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03eb A[Catch: all -> 0x05d6, TryCatch #41 {all -> 0x05d6, blocks: (B:257:0x0547, B:230:0x04ab, B:235:0x04d6, B:208:0x0445, B:228:0x048c, B:233:0x04b7, B:218:0x045f, B:220:0x046c, B:223:0x0477, B:225:0x0481, B:238:0x04e7, B:263:0x057b, B:190:0x03e1, B:192:0x03e7, B:194:0x03eb, B:196:0x03f9, B:197:0x0400, B:199:0x0408, B:201:0x040e, B:203:0x0418, B:205:0x041e, B:264:0x057c, B:266:0x059d, B:267:0x05a2, B:180:0x0397, B:278:0x05d5), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:196:0x03f9 A[Catch: all -> 0x05d6, TryCatch #41 {all -> 0x05d6, blocks: (B:257:0x0547, B:230:0x04ab, B:235:0x04d6, B:208:0x0445, B:228:0x048c, B:233:0x04b7, B:218:0x045f, B:220:0x046c, B:223:0x0477, B:225:0x0481, B:238:0x04e7, B:263:0x057b, B:190:0x03e1, B:192:0x03e7, B:194:0x03eb, B:196:0x03f9, B:197:0x0400, B:199:0x0408, B:201:0x040e, B:203:0x0418, B:205:0x041e, B:264:0x057c, B:266:0x059d, B:267:0x05a2, B:180:0x0397, B:278:0x05d5), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0400 A[Catch: all -> 0x05d6, TryCatch #41 {all -> 0x05d6, blocks: (B:257:0x0547, B:230:0x04ab, B:235:0x04d6, B:208:0x0445, B:228:0x048c, B:233:0x04b7, B:218:0x045f, B:220:0x046c, B:223:0x0477, B:225:0x0481, B:238:0x04e7, B:263:0x057b, B:190:0x03e1, B:192:0x03e7, B:194:0x03eb, B:196:0x03f9, B:197:0x0400, B:199:0x0408, B:201:0x040e, B:203:0x0418, B:205:0x041e, B:264:0x057c, B:266:0x059d, B:267:0x05a2, B:180:0x0397, B:278:0x05d5), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:199:0x0408 A[Catch: all -> 0x05d6, TryCatch #41 {all -> 0x05d6, blocks: (B:257:0x0547, B:230:0x04ab, B:235:0x04d6, B:208:0x0445, B:228:0x048c, B:233:0x04b7, B:218:0x045f, B:220:0x046c, B:223:0x0477, B:225:0x0481, B:238:0x04e7, B:263:0x057b, B:190:0x03e1, B:192:0x03e7, B:194:0x03eb, B:196:0x03f9, B:197:0x0400, B:199:0x0408, B:201:0x040e, B:203:0x0418, B:205:0x041e, B:264:0x057c, B:266:0x059d, B:267:0x05a2, B:180:0x0397, B:278:0x05d5), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0476  */
    /* JADX WARN: Code duplicated, block: B:242:0x04f7 A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x04fb A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x050e A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0517 A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x0521  */
    /* JADX WARN: Code duplicated, block: B:260:0x0574 A[Catch: all -> 0x05a9, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x059d A[Catch: all -> 0x05d6, TryCatch #41 {all -> 0x05d6, blocks: (B:257:0x0547, B:230:0x04ab, B:235:0x04d6, B:208:0x0445, B:228:0x048c, B:233:0x04b7, B:218:0x045f, B:220:0x046c, B:223:0x0477, B:225:0x0481, B:238:0x04e7, B:263:0x057b, B:190:0x03e1, B:192:0x03e7, B:194:0x03eb, B:196:0x03f9, B:197:0x0400, B:199:0x0408, B:201:0x040e, B:203:0x0418, B:205:0x041e, B:264:0x057c, B:266:0x059d, B:267:0x05a2, B:180:0x0397, B:278:0x05d5), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05a3 A[Catch: all -> 0x05a9, TRY_ENTER, TryCatch #10 {all -> 0x05a9, blocks: (B:240:0x04f3, B:242:0x04f7, B:244:0x04fb, B:246:0x050e, B:249:0x0517, B:253:0x0525, B:259:0x054a, B:260:0x0574, B:261:0x0579, B:171:0x0361, B:173:0x0367, B:175:0x036b, B:177:0x0377, B:183:0x039e, B:185:0x03a4, B:186:0x03ab, B:268:0x05a3, B:269:0x05a8), top: B:299:0x0361 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x05cd A[Catch: all -> 0x05d8, TryCatch #42 {all -> 0x05d8, blocks: (B:153:0x0302, B:155:0x0308, B:157:0x030c, B:161:0x0320, B:163:0x032d, B:164:0x0334, B:166:0x033c, B:168:0x0346, B:273:0x05ad, B:158:0x0316, B:159:0x031b, B:132:0x0293, B:144:0x02d8, B:146:0x02dc, B:148:0x02e0, B:150:0x02e8, B:274:0x05cd, B:275:0x05d2, B:138:0x02bd, B:103:0x022a, B:118:0x0245, B:121:0x0255, B:124:0x0260, B:129:0x0276, B:135:0x02a0, B:142:0x02ce, B:126:0x026b, B:88:0x01ca, B:90:0x01d0, B:94:0x01f7, B:100:0x0211), top: B:298:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x04a9, code lost:
    
        if (r0 != r10) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x04d4, code lost:
    
        if (r0 != r10) goto L235;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0169: MOVE (r1 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:68:0x0169 */
    /* JADX WARN: Type inference failed for: r1v0, types: [wo6] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v57, types: [wo6] */
    /* JADX WARN: Type inference failed for: r1v6, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v22, types: [wo6] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53, types: [wo6] */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX INFO: renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11636M(long r19, p000.pn1 r21, p000.jk4 r22, java.lang.String r23, java.lang.String r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11636M(long, pn1, jk4, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012a, code lost:
    
        if (r3 == r12) goto L57;
     */
    /* JADX INFO: renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11637P(java.lang.String r17, java.util.List r18, p000.pn1 r19) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11637P(java.lang.String, java.util.List, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m11638Q(long j, String str) {
        id0 id0Var = this.f39054b;
        return z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:115:0x0226  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b7  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0165, code lost:
    
        if (r0 != r14) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0186, code lost:
    
        if (r0 != r14) goto L86;
     */
    /* JADX INFO: renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11639R(long r19, p000.pn1 r21, p000.jk4 r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11639R(long, pn1, jk4, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0163  */
    /* JADX WARN: Code duplicated, block: B:79:0x0167  */
    /* JADX WARN: Code duplicated, block: B:81:0x0172  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0115, code lost:
    
        if (r0 != r12) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0136, code lost:
    
        if (r0 == r12) goto L68;
     */
    /* JADX INFO: renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11640S(int r17, int r18, p000.pn1 r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11640S(int, int, pn1, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX INFO: renamed from: U */
    public final Object m11641U(String str, int i, int i2, boolean z, es6 es6Var, boolean z2, nn1 nn1Var) {
        ro6 ro6Var;
        boolean z3;
        dn6 dn6Var;
        int i3 = i;
        int i4 = i2;
        if (nn1Var instanceof ro6) {
            ro6Var = (ro6) nn1Var;
            int i5 = ro6Var.f30889r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ro6Var.f30889r = i5 - Integer.MIN_VALUE;
            } else {
                ro6Var = new ro6(this, nn1Var);
            }
        } else {
            ro6Var = new ro6(this, nn1Var);
        }
        ro6 ro6Var2 = ro6Var;
        Object objM11648b0 = ro6Var2.f30887p;
        int i6 = ro6Var2.f30889r;
        LinkedHashMap linkedHashMap = this.f39070r;
        pk5 pk5Var = null;
        if (i6 == 0) {
            yy4.m12769w(objM11648b0);
            dn6 dn6Var2 = new dn6(str, i3, i4, es6Var);
            long j = c04.f3512a.mo6876m().f13i;
            ym6 ym6Var = (ym6) linkedHashMap.get(dn6Var2);
            if (z2 && !z && ym6Var != null) {
                if (m11624k(ym6Var, j, 120L)) {
                    return new pq7(ym6Var.f42065a);
                }
            }
            y73 hl6Var = new hl6(this, str, i3, i4, es6Var, (nn1) null);
            ro6Var2.f30883l = dn6Var2;
            ro6Var2.f30884m = i3;
            ro6Var2.f30885n = i4;
            ro6Var2.f30886o = z2;
            ro6Var2.f30889r = 1;
            objM11648b0 = m11648b0(ro6Var2, hl6Var);
            Object obj = ap1.f1423i;
            if (objM11648b0 == obj) {
                return obj;
            }
            z3 = z2;
            dn6Var = dn6Var2;
        } else {
            if (i6 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = ro6Var2.f30886o;
            int i7 = ro6Var2.f30885n;
            int i8 = ro6Var2.f30884m;
            dn6Var = ro6Var2.f30883l;
            yy4.m12769w(objM11648b0);
            i4 = i7;
            i3 = i8;
            pk5Var = null;
        }
        qq7 qq7Var = (qq7) objM11648b0;
        if (qq7Var instanceof nq7) {
            InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
            pk5 pk5Var2 = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : pk5Var;
            if (pk5Var2 != null && pk5Var2.f27406i == 401) {
                m11649c();
            }
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return pk5Var;
        }
        kx5 kx5Var = (kx5) ((pq7) qq7Var).f27693a;
        if (kx5Var.f18782c != i3 || kx5Var.f18783d != i4 || kx5Var.f18781b < 0 || kx5Var.f18784e < 0 || kx5Var.f18780a.size() > i4) {
            return new nq7(new rk5("Unexpected playlist track page"));
        }
        if (z3) {
            linkedHashMap.put(dn6Var, new ym6(c04.f3512a.mo6876m().f13i, kx5Var));
        }
        return qq7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r7 == r5) goto L22;
     */
    /* JADX INFO: renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11642V(p000.nn1 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.so6
            if (r0 == 0) goto L13
            r0 = r7
            so6 r0 = (p000.so6) r0
            int r1 = r0.f32638n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32638n = r1
            goto L18
        L13:
            so6 r0 = new so6
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f32636l
            int r1 = r0.f32638n
            ig9 r6 = r6.f39055c
            r2 = 2
            r3 = 0
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L37
            if (r1 == r4) goto L33
            if (r1 != r2) goto L2d
            p000.yy4.m12769w(r7)
            goto L52
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r3
        L33:
            p000.yy4.m12769w(r7)
            goto L42
        L37:
            p000.yy4.m12769w(r7)
            r0.f32638n = r4
            java.lang.Object r7 = r6.m5082f(r0)
            if (r7 == r5) goto L51
        L42:
            p3 r7 = (p000.C0561p3) r7
            if (r7 != 0) goto L6a
            r0.f32638n = r2
            r7 = 0
            ek3 r6 = r6.f14558h
            java.lang.Object r7 = r6.m2967e(r7, r0)
            if (r7 != r5) goto L52
        L51:
            return r5
        L52:
            qq7 r7 = (p000.qq7) r7
            boolean r6 = r7 instanceof p000.pq7
            if (r6 == 0) goto L61
            pq7 r7 = (p000.pq7) r7
            java.lang.Object r6 = r7.f27693a
            p3 r6 = (p000.C0561p3) r6
            java.lang.String r6 = r6.f26708c
            return r6
        L61:
            boolean r6 = r7 instanceof p000.nq7
            if (r6 == 0) goto L66
            return r3
        L66:
            p000.fr2.m3615n()
            return r3
        L6a:
            java.lang.String r6 = r7.f26708c
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11642V(nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: Y */
    public final ul6 m11643Y(jk4 jk4Var) {
        ul6 ul6Var = (ul6) this.f39064l.get("lane_likes");
        if (ul6Var == null || !z14.m12812k(jk4Var.f16351a, "lane_likes") || jk4Var.f16365o != lk4.f19990k) {
            return null;
        }
        Long l = ul6Var.f35866d;
        long j = this.f39073u;
        if (l == null || l.longValue() != j) {
            return null;
        }
        return ul6Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea A[Catch: all -> 0x014b, TryCatch #2 {all -> 0x014b, blocks: (B:22:0x0054, B:46:0x00e0, B:49:0x00ea, B:51:0x00ee, B:63:0x0145, B:64:0x014a), top: B:78:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee A[Catch: all -> 0x014b, TRY_LEAVE, TryCatch #2 {all -> 0x014b, blocks: (B:22:0x0054, B:46:0x00e0, B:49:0x00ea, B:51:0x00ee, B:63:0x0145, B:64:0x014a), top: B:78:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0120 A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:55:0x0112, B:57:0x0120, B:58:0x012b), top: B:80:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x012b A[Catch: all -> 0x013e, TRY_LEAVE, TryCatch #3 {all -> 0x013e, blocks: (B:55:0x0112, B:57:0x0120, B:58:0x012b), top: B:80:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0145 A[Catch: all -> 0x014b, TRY_ENTER, TryCatch #2 {all -> 0x014b, blocks: (B:22:0x0054, B:46:0x00e0, B:49:0x00ea, B:51:0x00ee, B:63:0x0145, B:64:0x014a), top: B:78:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2, types: [nq7] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v3, types: [nq7] */
    /* JADX WARN: Type inference failed for: r13v4, types: [nq7] */
    /* JADX WARN: Type inference failed for: r13v5, types: [pq7] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4, types: [xf5] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v4, types: [xf5] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX INFO: renamed from: Z */
    public final Object m11644Z(jk4 jk4Var, nn1 nn1Var) throws Throwable {
        to6 to6Var;
        String strM5004m;
        long j;
        ?? nq7Var;
        Throwable th;
        ?? r2;
        jk4 jk4Var2;
        ?? r14;
        long j2;
        String str;
        qq7 qq7Var;
        ul6 ul6Var;
        wo6 wo6Var;
        qq7 qq7Var2;
        String str2;
        jk4 jk4Var3;
        long j3;
        if (nn1Var instanceof to6) {
            to6Var = (to6) nn1Var;
            int i = to6Var.f34452s;
            if ((i & Integer.MIN_VALUE) != 0) {
                to6Var.f34452s = i - Integer.MIN_VALUE;
            } else {
                to6Var = new to6(this, nn1Var);
            }
        } else {
            to6Var = new to6(this, nn1Var);
        }
        to6 to6Var2 = to6Var;
        Object obj = to6Var2.f34450q;
        int i2 = to6Var2.f34452s;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                id0 id0Var = this.f39054b;
                strM5004m = id0Var.m5004m();
                long jM5005n = id0Var.m5005n();
                to6Var2.f34445l = jk4Var;
                to6Var2.f34446m = strM5004m;
                xf5 xf5Var = this.f39062j;
                to6Var2.f34447n = xf5Var;
                to6Var2.f34449p = jM5005n;
                to6Var2.f34452s = 1;
                if (xf5Var.mo11012f(to6Var2) != ap1Var) {
                    j = jM5005n;
                    nq7Var = xf5Var;
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    long j4 = to6Var2.f34449p;
                    xf5 xf5Var2 = to6Var2.f34447n;
                    String str3 = to6Var2.f34446m;
                    jk4 jk4Var4 = to6Var2.f34445l;
                    try {
                        yy4.m12769w(obj);
                        j2 = j4;
                        jk4Var2 = jk4Var4;
                        str = str3;
                        r14 = xf5Var2;
                        qq7Var = (qq7) obj;
                        if (!(qq7Var instanceof nq7)) {
                            if (qq7Var instanceof pq7) {
                                throw new sf1();
                            }
                            ul6Var = (ul6) ((pq7) qq7Var).f27693a;
                            to6Var2.f34445l = jk4Var2;
                            to6Var2.f34446m = str;
                            to6Var2.f34447n = r14;
                            to6Var2.f34448o = (pq7) qq7Var;
                            to6Var2.f34449p = j2;
                            to6Var2.f34452s = 3;
                            wo6Var = this;
                            if (wo6Var.m11631E(ul6Var, str, j2, to6Var2) != ap1Var) {
                                nq7Var = r14;
                                qq7Var2 = qq7Var;
                                str2 = str;
                                jk4Var3 = jk4Var2;
                                j3 = j2;
                                qo1 qo1Var = to6Var2.f27540j;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (wo6Var.m11638Q(j3, str2)) {
                                    nq7Var = new pq7(m11621d0(jk4Var3, (ul6) ((pq7) qq7Var2).f27693a));
                                } else {
                                    wo6Var.m11647b();
                                    nq7Var = new nq7(sk5Var);
                                }
                            }
                            return ap1Var;
                        }
                        nq7Var = qq7Var;
                        nq7Var = r14;
                        nq7Var.mo11013g(null);
                        return nq7Var;
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = xf5Var2;
                    }
                } else {
                    if (i2 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j3 = to6Var2.f34449p;
                    qq7Var2 = to6Var2.f34448o;
                    xf5 xf5Var3 = to6Var2.f34447n;
                    str2 = to6Var2.f34446m;
                    jk4Var3 = to6Var2.f34445l;
                    try {
                        yy4.m12769w(obj);
                        wo6Var = this;
                        nq7Var = xf5Var3;
                        try {
                            qo1 qo1Var2 = to6Var2.f27540j;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (wo6Var.m11638Q(j3, str2)) {
                                wo6Var.m11647b();
                                nq7Var = new nq7(sk5Var);
                            } else {
                                nq7Var = new pq7(m11621d0(jk4Var3, (ul6) ((pq7) qq7Var2).f27693a));
                            }
                            nq7Var.mo11013g(null);
                            return nq7Var;
                        } catch (Throwable th3) {
                            r2 = nq7Var;
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r2 = xf5Var3;
                    }
                }
                r2.mo11013g(null);
                throw th;
            }
            j = to6Var2.f34449p;
            xf5 xf5Var4 = to6Var2.f34447n;
            strM5004m = to6Var2.f34446m;
            jk4 jk4Var5 = to6Var2.f34445l;
            yy4.m12769w(obj);
            nq7Var = xf5Var4;
            jk4Var = jk4Var5;
            if (!m11647b() || strM5004m == null || !m11638Q(j, strM5004m)) {
                nq7Var = new nq7(sk5Var);
            } else if (yb4.m12591u(jk4Var)) {
                nq7Var = new pq7(jk4Var);
            } else if (!z14.m12812k(jk4Var.f16351a, "lane_likes") || jk4Var.f16365o != lk4.f19990k) {
                nq7Var = new nq7(new pk5(403, "Track order cannot be verified", null, null, 12));
            } else {
                if (!((Boolean) this.f39058f.mo240b()).booleanValue()) {
                    to6Var2.f34445l = jk4Var;
                    to6Var2.f34446m = strM5004m;
                    to6Var2.f34447n = nq7Var;
                    to6Var2.f34449p = j;
                    to6Var2.f34452s = 2;
                    Object objM11654j = m11654j("lane_likes", to6Var2);
                    if (objM11654j != ap1Var) {
                        jk4Var2 = jk4Var;
                        r14 = nq7Var;
                        obj = objM11654j;
                        j2 = j;
                        str = strM5004m;
                        qq7Var = (qq7) obj;
                        if (!(qq7Var instanceof nq7)) {
                            nq7Var = qq7Var;
                            nq7Var = r14;
                        } else {
                            if (qq7Var instanceof pq7) {
                                throw new sf1();
                            }
                            ul6Var = (ul6) ((pq7) qq7Var).f27693a;
                            to6Var2.f34445l = jk4Var2;
                            to6Var2.f34446m = str;
                            to6Var2.f34447n = r14;
                            to6Var2.f34448o = (pq7) qq7Var;
                            to6Var2.f34449p = j2;
                            to6Var2.f34452s = 3;
                            wo6Var = this;
                            if (wo6Var.m11631E(ul6Var, str, j2, to6Var2) != ap1Var) {
                                nq7Var = r14;
                                qq7Var2 = qq7Var;
                                str2 = str;
                                jk4Var3 = jk4Var2;
                                j3 = j2;
                                qo1 qo1Var3 = to6Var2.f27540j;
                                qo1Var3.getClass();
                                b04.m782t(qo1Var3);
                                if (wo6Var.m11638Q(j3, str2)) {
                                    wo6Var.m11647b();
                                    nq7Var = new nq7(sk5Var);
                                } else {
                                    nq7Var = new pq7(m11621d0(jk4Var3, (ul6) ((pq7) qq7Var2).f27693a));
                                }
                            }
                        }
                    }
                    return ap1Var;
                }
                nq7Var = new nq7(qk5.f28926i);
            }
            nq7Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th5) {
            th = th5;
            r2 = nq7Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m11645a(String str, List list, nn1 nn1Var) {
        if (!nl8.m7654p0(str)) {
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!m11619X((String) it.next())) {
                    }
                }
            }
            if (list.isEmpty()) {
                return new pq7(dc9.f5870a);
            }
            id0 id0Var = this.f39054b;
            String strM5004m = id0Var.m5004m();
            return strM5004m == null ? new nq7(sk5.f32500i) : m11646a0(str, new fn6(id0Var.m5005n(), null, this, strM5004m, str, xb1.m12040T0(xb1.m12044X0(list))), nn1Var);
        }
        return new nq7(new pk5(400, "Invalid playlist or track ID", null, null, 12));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r10 == r6) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [wo6] */
    /* JADX WARN: Type inference failed for: r7v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v9, types: [vf5] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [y73] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [y73] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11646a0(java.lang.String r8, p000.y73 r9, p000.nn1 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.uo6
            if (r0 == 0) goto L13
            r0 = r10
            uo6 r0 = (p000.uo6) r0
            int r1 = r0.f35959r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35959r = r1
            goto L18
        L13:
            uo6 r0 = new uo6
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f35957p
            int r1 = r0.f35959r
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L4f
            if (r1 == r4) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            vf5 r7 = r0.f35956o
            p000.yy4.m12769w(r10)     // Catch: java.lang.Throwable -> La4
            goto La0
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r5
        L37:
            vf5 r7 = r0.f35956o
            zo8 r8 = r0.f35954m
            y73 r8 = (p000.y73) r8
            p000.yy4.m12769w(r10)
            goto L8f
        L41:
            xf5 r8 = r0.f35955n
            zo8 r9 = r0.f35954m
            y73 r9 = (p000.y73) r9
            java.lang.String r1 = r0.f35953l
            p000.yy4.m12769w(r10)
            r10 = r8
            r8 = r1
            goto L65
        L4f:
            p000.yy4.m12769w(r10)
            r0.f35953l = r8
            r10 = r9
            zo8 r10 = (p000.zo8) r10
            r0.f35954m = r10
            xf5 r10 = r7.f39062j
            r0.f35955n = r10
            r0.f35959r = r4
            java.lang.Object r1 = r10.mo11012f(r0)
            if (r1 == r6) goto L9f
        L65:
            java.util.LinkedHashMap r7 = r7.f39063k     // Catch: java.lang.Throwable -> La9
            java.lang.Object r1 = r7.get(r8)     // Catch: java.lang.Throwable -> La9
            if (r1 != 0) goto L75
            xf5 r1 = new xf5     // Catch: java.lang.Throwable -> La9
            r1.<init>()     // Catch: java.lang.Throwable -> La9
            r7.put(r8, r1)     // Catch: java.lang.Throwable -> La9
        L75:
            vf5 r1 = (p000.vf5) r1     // Catch: java.lang.Throwable -> La9
            r10.mo11013g(r5)
            r0.f35953l = r5
            r7 = r9
            zo8 r7 = (p000.zo8) r7
            r0.f35954m = r7
            r0.f35955n = r5
            r0.f35956o = r1
            r0.f35959r = r3
            java.lang.Object r7 = r1.mo11012f(r0)
            if (r7 == r6) goto L9f
            r8 = r9
            r7 = r1
        L8f:
            r0.f35953l = r5     // Catch: java.lang.Throwable -> La4
            r0.f35954m = r5     // Catch: java.lang.Throwable -> La4
            r0.f35955n = r5     // Catch: java.lang.Throwable -> La4
            r0.f35956o = r7     // Catch: java.lang.Throwable -> La4
            r0.f35959r = r2     // Catch: java.lang.Throwable -> La4
            java.lang.Object r10 = r8.mo37c(r0)     // Catch: java.lang.Throwable -> La4
            if (r10 != r6) goto La0
        L9f:
            return r6
        La0:
            r7.mo11013g(r5)
            return r10
        La4:
            r8 = move-exception
            r7.mo11013g(r5)
            throw r8
        La9:
            r7 = move-exception
            r10.mo11013g(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11646a0(java.lang.String, y73, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11647b() {
        id0 id0Var = this.f39054b;
        String strM5004m = id0Var.m5004m();
        long jM5005n = id0Var.m5005n();
        if (!z14.m12812k(this.f39072t, strM5004m) || this.f39073u != jM5005n) {
            m11649c();
            this.f39072t = strM5004m;
            this.f39073u = jM5005n;
        }
        return strM5004m != null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b0 */
    public final Object m11648b0(nn1 nn1Var, y73 y73Var) {
        vo6 vo6Var;
        long jM5005n;
        String str;
        Object nq7Var;
        long j;
        String message;
        nq7 nq7Var2;
        if (nn1Var instanceof vo6) {
            vo6Var = (vo6) nn1Var;
            int i = vo6Var.f37365p;
            if ((i & Integer.MIN_VALUE) != 0) {
                vo6Var.f37365p = i - Integer.MIN_VALUE;
            } else {
                vo6Var = new vo6(this, nn1Var);
            }
        } else {
            vo6Var = new vo6(this, nn1Var);
        }
        Object objMo37c = vo6Var.f37363n;
        int i2 = vo6Var.f37365p;
        sk5 sk5Var = sk5.f32500i;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                id0 id0Var = this.f39054b;
                String strM5004m = id0Var.m5004m();
                if (strM5004m == null) {
                    return new nq7(sk5Var);
                }
                jM5005n = id0Var.m5005n();
                try {
                    vo6Var.f37361l = strM5004m;
                    vo6Var.f37362m = jM5005n;
                    vo6Var.f37365p = 1;
                    objMo37c = y73Var.mo37c(vo6Var);
                    if (objMo37c != obj) {
                        str = strM5004m;
                    }
                } catch (kd0 e) {
                    e = e;
                    str = strM5004m;
                    nq7Var = new nq7(e.f17620i);
                } catch (IOException unused) {
                    str = strM5004m;
                    nq7Var = new nq7(qk5.f28926i);
                } catch (m48 e2) {
                    e = e2;
                    str = strM5004m;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                } catch (m58 e3) {
                    e = e3;
                    str = strM5004m;
                    vo6Var.f37361l = str;
                    vo6Var.f37362m = jM5005n;
                    vo6Var.f37365p = 3;
                    objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, vo6Var);
                    if (objMo37c != obj) {
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                        jM5005n = j;
                        nq7Var = nq7Var2;
                        qo1 qo1Var = vo6Var.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (m11638Q(jM5005n, str)) {
                            return nq7Var;
                        }
                        m11649c();
                        return new nq7(sk5Var);
                    }
                } catch (qa1 e4) {
                    e = e4;
                    str = strM5004m;
                    vo6Var.f37361l = str;
                    vo6Var.f37362m = jM5005n;
                    vo6Var.f37365p = 2;
                    objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, vo6Var);
                    if (objMo37c != obj) {
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                        jM5005n = j;
                        nq7Var = nq7Var2;
                        qo1 qo1Var2 = vo6Var.f27540j;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (m11638Q(jM5005n, str)) {
                            return nq7Var;
                        }
                        m11649c();
                        return new nq7(sk5Var);
                    }
                } catch (Exception e5) {
                    e = e5;
                    str = strM5004m;
                    nq7Var = new nq7(new tk5(e));
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    j = vo6Var.f37362m;
                    str = vo6Var.f37361l;
                    yy4.m12769w(objMo37c);
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                    jM5005n = j;
                    nq7Var = nq7Var2;
                    qo1 qo1Var3 = vo6Var.f27540j;
                    qo1Var3.getClass();
                    b04.m782t(qo1Var3);
                    if (m11638Q(jM5005n, str)) {
                        return nq7Var;
                    }
                    m11649c();
                    return new nq7(sk5Var);
                }
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = vo6Var.f37362m;
                str = vo6Var.f37361l;
                yy4.m12769w(objMo37c);
                nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                jM5005n = j;
                nq7Var = nq7Var2;
                qo1 qo1Var4 = vo6Var.f27540j;
                qo1Var4.getClass();
                b04.m782t(qo1Var4);
                if (m11638Q(jM5005n, str)) {
                    return nq7Var;
                }
                m11649c();
                return new nq7(sk5Var);
            }
            jM5005n = vo6Var.f37362m;
            str = vo6Var.f37361l;
            try {
                yy4.m12769w(objMo37c);
            } catch (kd0 e6) {
                e = e6;
                nq7Var = new nq7(e.f17620i);
            } catch (IOException unused2) {
                nq7Var = new nq7(qk5.f28926i);
            } catch (m48 e7) {
                e = e7;
                message = e.getMessage();
                if (message == null) {
                    message = "Unknown serialization error";
                }
                nq7Var = new nq7(new rk5(message));
            } catch (m58 e8) {
                e = e8;
                vo6Var.f37361l = str;
                vo6Var.f37362m = jM5005n;
                vo6Var.f37365p = 3;
                objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, vo6Var);
                if (objMo37c != obj) {
                    j = jM5005n;
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                    jM5005n = j;
                    nq7Var = nq7Var2;
                }
                return obj;
            } catch (qa1 e9) {
                e = e9;
                vo6Var.f37361l = str;
                vo6Var.f37362m = jM5005n;
                vo6Var.f37365p = 2;
                objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, vo6Var);
                if (objMo37c != obj) {
                    j = jM5005n;
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                    jM5005n = j;
                    nq7Var = nq7Var2;
                }
                return obj;
            } catch (Exception e10) {
                e = e10;
                nq7Var = new nq7(new tk5(e));
            }
            nq7Var = new pq7(objMo37c);
            qo1 qo1Var5 = vo6Var.f27540j;
            qo1Var5.getClass();
            b04.m782t(qo1Var5);
            if (m11638Q(jM5005n, str)) {
                return nq7Var;
            }
            m11649c();
            return new nq7(sk5Var);
        } catch (CancellationException e11) {
            throw e11;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11649c() {
        this.f39068p.clear();
        this.f39069q.clear();
        this.f39070r.clear();
        this.f39071s = null;
        this.f39064l.clear();
        this.f39065m.clear();
        this.f39066n.clear();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: d */
    public final Object m11650d(String str, boolean z, String str2, es6 es6Var, nn1 nn1Var) {
        gn6 gn6Var;
        zm6 zm6Var;
        String strM11206t;
        an6 an6Var;
        jk4 jk4Var;
        String str3 = str;
        es6 es6Var2 = es6Var;
        if (nn1Var instanceof gn6) {
            gn6Var = (gn6) nn1Var;
            int i = gn6Var.f11528r;
            if ((i & Integer.MIN_VALUE) != 0) {
                gn6Var.f11528r = i - Integer.MIN_VALUE;
            } else {
                gn6Var = new gn6(this, nn1Var);
            }
        } else {
            gn6Var = new gn6(this, nn1Var);
        }
        gn6 gn6Var2 = gn6Var;
        Object objM11648b0 = gn6Var2.f11526p;
        int i2 = gn6Var2.f11528r;
        LinkedHashMap linkedHashMap = this.f39069q;
        LinkedHashMap linkedHashMap2 = this.f39068p;
        if (i2 == 0) {
            yy4.m12769w(objM11648b0);
            long j = c04.f3512a.mo6876m().f13i;
            zm6Var = new zm6(str3, es6Var2);
            ym6 ym6Var = (ym6) (es6Var2 == es6.f8336k ? linkedHashMap2.get(str3) : linkedHashMap.get(zm6Var));
            strM11206t = vz4.m11206t(str2);
            if (strM11206t == null) {
                strM11206t = vz4.m11206t((ym6Var == null || (an6Var = (an6) ym6Var.f42065a) == null || (jk4Var = an6Var.f1108a) == null) ? null : jk4Var.f16358h);
            }
            if (!z && ym6Var != null) {
                Object obj = ym6Var.f42065a;
                if (m11624k(ym6Var, j, 120L) && (strM11206t == null || z14.m12812k(vz4.m11206t(((an6) obj).f1108a.f16358h), strM11206t))) {
                    return new pq7(an6.m429a((an6) obj, null, null, true, 7));
                }
            }
            y73 lt0Var = new lt0(this, str3, strM11206t, es6Var2, null, (byte) 9);
            gn6Var2.f11522l = str3;
            gn6Var2.f11523m = es6Var2;
            gn6Var2.f11524n = zm6Var;
            gn6Var2.f11525o = strM11206t;
            gn6Var2.f11528r = 1;
            objM11648b0 = m11648b0(gn6Var2, lt0Var);
            Object obj2 = ap1.f1423i;
            if (objM11648b0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str4 = gn6Var2.f11525o;
            zm6 zm6Var2 = gn6Var2.f11524n;
            es6Var2 = gn6Var2.f11523m;
            String str5 = gn6Var2.f11522l;
            yy4.m12769w(objM11648b0);
            zm6Var = zm6Var2;
            strM11206t = str4;
            str3 = str5;
        }
        qq7 qq7Var = (qq7) objM11648b0;
        if (qq7Var instanceof nq7) {
            InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
            pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
            if (pk5Var != null && pk5Var.f27406i == 401) {
                m11649c();
            }
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        jk4 jk4VarM11620c0 = (jk4) ((pq7) qq7Var).f27693a;
        ul6 ul6VarM11643Y = m11643Y(jk4VarM11620c0);
        if (ul6VarM11643Y != null) {
            jk4VarM11620c0 = es6Var2 == es6.f8336k ? m11620c0(jk4VarM11620c0, ul6VarM11643Y) : jk4.m5723a(jk4VarM11620c0, null, null, null, null, null, null, 0, 0L, null, null, null, gk4.m4126a(jk4VarM11620c0.f16366p), false, 98303);
        }
        jk4 jk4Var2 = jk4VarM11620c0;
        String str6 = jk4Var2.f16351a;
        if (str6 != null && !str6.equals(str3)) {
            return new nq7(new rk5("Unexpected playlist ID"));
        }
        if (strM11206t != null && !z14.m12812k(vz4.m11206t(jk4Var2.f16358h), strM11206t)) {
            return new nq7(new rk5("Unexpected playlist platform"));
        }
        jk4 jk4VarM5723a = jk4.m5723a(jk4Var2, null, null, null, wn2.f38991i, null, null, 0, 0L, null, null, null, null, false, 131023);
        if (ul6VarM11643Y != null) {
            jk4VarM5723a = m11621d0(jk4VarM5723a, ul6VarM11643Y);
        }
        an6 an6Var2 = new an6(jk4VarM5723a, jk4Var2, vz4.m11195i(jk4Var2), false);
        ym6 ym6Var2 = new ym6(c04.f3512a.mo6876m().f13i, an6Var2);
        if (es6Var2 == es6.f8336k) {
            linkedHashMap2.put(str3, ym6Var2);
        } else {
            linkedHashMap.put(zm6Var, ym6Var2);
        }
        return new pq7(an6Var2);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:13:0x002b, B:31:0x0088, B:34:0x0090, B:36:0x0094, B:37:0x00a9, B:39:0x00af, B:41:0x00bb, B:42:0x00c6, B:43:0x00cd, B:44:0x00ce, B:48:0x00da, B:49:0x00df), top: B:56:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:13:0x002b, B:31:0x0088, B:34:0x0090, B:36:0x0094, B:37:0x00a9, B:39:0x00af, B:41:0x00bb, B:42:0x00c6, B:43:0x00cd, B:44:0x00ce, B:48:0x00da, B:49:0x00df), top: B:56:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:13:0x002b, B:31:0x0088, B:34:0x0090, B:36:0x0094, B:37:0x00a9, B:39:0x00af, B:41:0x00bb, B:42:0x00c6, B:43:0x00cd, B:44:0x00ce, B:48:0x00da, B:49:0x00df), top: B:56:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb A[Catch: all -> 0x00e0, LOOP:0: B:37:0x00a9->B:41:0x00bb, LOOP_END, TryCatch #0 {all -> 0x00e0, blocks: (B:13:0x002b, B:31:0x0088, B:34:0x0090, B:36:0x0094, B:37:0x00a9, B:39:0x00af, B:41:0x00bb, B:42:0x00c6, B:43:0x00cd, B:44:0x00ce, B:48:0x00da, B:49:0x00df), top: B:56:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00da A[Catch: all -> 0x00e0, TRY_ENTER, TryCatch #0 {all -> 0x00e0, blocks: (B:13:0x002b, B:31:0x0088, B:34:0x0090, B:36:0x0094, B:37:0x00a9, B:39:0x00af, B:41:0x00bb, B:42:0x00c6, B:43:0x00cd, B:44:0x00ce, B:48:0x00da, B:49:0x00df), top: B:56:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m11651g(String str, pn1 pn1Var) throws Throwable {
        in6 in6Var;
        String str2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        String str3;
        qq7 nq7Var;
        qq7 qq7Var;
        ArrayList arrayList;
        qq7 pq7Var;
        String str4;
        if (pn1Var instanceof in6) {
            in6Var = (in6) pn1Var;
            int i = in6Var.f14918p;
            if ((i & Integer.MIN_VALUE) != 0) {
                in6Var.f14918p = i - Integer.MIN_VALUE;
            } else {
                in6Var = new in6(this, pn1Var);
            }
        } else {
            in6Var = new in6(this, pn1Var);
        }
        Object objM11653i = in6Var.f14916n;
        int i2 = in6Var.f14918p;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM11653i);
                in6Var.f14914l = str;
                xf5 xf5Var3 = this.f39062j;
                in6Var.f14915m = xf5Var3;
                in6Var.f14918p = 1;
                if (xf5Var3.mo11012f(in6Var) != obj) {
                    str2 = str;
                    xf5Var = xf5Var3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = in6Var.f14915m;
                str3 = in6Var.f14914l;
                try {
                    yy4.m12769w(objM11653i);
                    qq7Var = (qq7) objM11653i;
                    if (qq7Var instanceof nq7) {
                        pq7Var = qq7Var;
                    } else {
                        if (qq7Var instanceof pq7) {
                            throw new sf1();
                        }
                        Iterable<jk4> iterable = (Iterable) ((pq7) qq7Var).f27693a;
                        arrayList = new ArrayList(yb1.m12566V(iterable, 10));
                        for (jk4 jk4Var : iterable) {
                            str4 = jk4Var.f16351a;
                            if (str4 != null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            arrayList.add(new gr6(jk4Var, str4, vz4.m11199m(jk4Var, str3)));
                        }
                        pq7Var = new pq7(arrayList);
                    }
                    qq7 qq7Var2 = pq7Var;
                    xf5Var = xf5Var2;
                    nq7Var = qq7Var2;
                    xf5Var.mo11013g(null);
                    return nq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = in6Var.f14915m;
            str2 = in6Var.f14914l;
            yy4.m12769w(objM11653i);
            if (!m11647b()) {
                nq7Var = new nq7(sk5.f32500i);
            } else {
                if (!nl8.m7654p0(str2)) {
                    in6Var.f14914l = str2;
                    in6Var.f14915m = xf5Var;
                    in6Var.f14918p = 2;
                    objM11653i = m11653i(false, in6Var);
                    if (objM11653i != obj) {
                        xf5Var2 = xf5Var;
                        str3 = str2;
                        qq7Var = (qq7) objM11653i;
                        if (qq7Var instanceof nq7) {
                            pq7Var = qq7Var;
                        } else {
                            if (qq7Var instanceof pq7) {
                                throw new sf1();
                            }
                            Iterable<jk4> iterable2 = (Iterable) ((pq7) qq7Var).f27693a;
                            arrayList = new ArrayList(yb1.m12566V(iterable2, 10));
                            while (r14.hasNext()) {
                                str4 = jk4Var.f16351a;
                                if (str4 != null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                arrayList.add(new gr6(jk4Var, str4, vz4.m11199m(jk4Var, str3)));
                            }
                            pq7Var = new pq7(arrayList);
                        }
                        qq7 qq7Var3 = pq7Var;
                        xf5Var = xf5Var2;
                        nq7Var = qq7Var3;
                    }
                    return obj;
                }
                nq7Var = new nq7(new pk5(400, "Invalid track ID", null, null, 12));
            }
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0237  */
    /* JADX WARN: Code duplicated, block: B:154:0x02df  */
    /* JADX WARN: Code duplicated, block: B:163:0x0332  */
    /* JADX WARN: Code duplicated, block: B:170:0x0371  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b2 A[Catch: all -> 0x045b, TryCatch #29 {all -> 0x045b, blocks: (B:179:0x03a5, B:181:0x03b2, B:182:0x03bc, B:184:0x03c0, B:186:0x03c4, B:190:0x03da, B:199:0x0438, B:202:0x0455, B:203:0x045a), top: B:234:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x03bc A[Catch: all -> 0x045b, TryCatch #29 {all -> 0x045b, blocks: (B:179:0x03a5, B:181:0x03b2, B:182:0x03bc, B:184:0x03c0, B:186:0x03c4, B:190:0x03da, B:199:0x0438, B:202:0x0455, B:203:0x045a), top: B:234:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x03c0 A[Catch: all -> 0x045b, TryCatch #29 {all -> 0x045b, blocks: (B:179:0x03a5, B:181:0x03b2, B:182:0x03bc, B:184:0x03c0, B:186:0x03c4, B:190:0x03da, B:199:0x0438, B:202:0x0455, B:203:0x045a), top: B:234:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x03c4 A[Catch: all -> 0x045b, TryCatch #29 {all -> 0x045b, blocks: (B:179:0x03a5, B:181:0x03b2, B:182:0x03bc, B:184:0x03c0, B:186:0x03c4, B:190:0x03da, B:199:0x0438, B:202:0x0455, B:203:0x045a), top: B:234:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:196:0x0427 A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0432 A[Catch: all -> 0x04a8, TRY_LEAVE, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0455 A[Catch: all -> 0x045b, TryCatch #29 {all -> 0x045b, blocks: (B:179:0x03a5, B:181:0x03b2, B:182:0x03bc, B:184:0x03c0, B:186:0x03c4, B:190:0x03da, B:199:0x0438, B:202:0x0455, B:203:0x045a), top: B:234:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0465 A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x047e A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0491 A[Catch: all -> 0x04a8, TRY_LEAVE, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0111 A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0118 A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x011c A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0125 A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ec A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01f6 A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa A[Catch: all -> 0x04a8, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01fe A[Catch: all -> 0x04a8, TRY_LEAVE, TryCatch #5 {all -> 0x04a8, blocks: (B:194:0x041a, B:196:0x0427, B:197:0x0432, B:161:0x0307, B:168:0x0346, B:209:0x0464, B:88:0x01dd, B:90:0x01ec, B:91:0x01f6, B:93:0x01fa, B:95:0x01fe, B:97:0x020a, B:99:0x0216, B:210:0x0465, B:211:0x046a, B:43:0x010b, B:45:0x0111, B:46:0x0118, B:48:0x011c, B:52:0x0125, B:54:0x012f, B:56:0x0135, B:58:0x0139, B:60:0x013f, B:63:0x0147, B:65:0x014b, B:67:0x014f, B:69:0x0165, B:71:0x016d, B:74:0x0177, B:76:0x017d, B:77:0x0191, B:79:0x0195, B:80:0x019c, B:84:0x01a3, B:85:0x01b1, B:212:0x046b, B:213:0x047e, B:214:0x0491), top: B:224:0x0027 }] */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0081: MOVE (r6 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:130), block:B:25:0x0081 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0460: MOVE (r6 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:1121), block:B:207:0x0460 */
    /* JADX INFO: renamed from: h */
    public final Object m11652h(jk4 jk4Var, String str, String str2, fi6 fi6Var, nn1 nn1Var) throws Throwable {
        jn6 jn6Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        xf5 xf5Var3;
        jk4 jk4Var2;
        String str3;
        String str4;
        fi6 fi6Var2;
        String str5;
        Object nq7Var;
        ym6 ym6Var;
        jk4 jk4Var3;
        jk4 jk4Var4;
        jk4 jk4Var5;
        String str6;
        String str7;
        String str8;
        long j;
        String str9;
        jk4 jk4Var6;
        String str10;
        String str11;
        String str12;
        gk4 gk4Var;
        an6 an6Var;
        xf5 xf5Var4;
        jk4 jk4Var7;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        jn6 jn6Var2;
        String str18;
        String str19;
        String str20;
        String str21;
        jk4 jk4Var8;
        nq7 nq7Var2;
        long j2;
        jk4 jk4Var9;
        xf5 xf5Var5;
        String str22;
        String str23;
        jk4 jk4Var10;
        String str24;
        String str25;
        jk4 jk4Var11;
        jk4 jk4Var12;
        String message;
        String str26;
        String str27;
        jk4 jk4Var13;
        xf5 xf5Var6;
        String str28;
        String str29;
        long j3;
        nq7 nq7Var3;
        int i;
        jk4 jk4Var14;
        String str30;
        long j4;
        if (nn1Var instanceof jn6) {
            jn6Var = (jn6) nn1Var;
            int i2 = jn6Var.f16475B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jn6Var.f16475B = i2 - Integer.MIN_VALUE;
            } else {
                jn6Var = new jn6(this, nn1Var);
            }
        } else {
            jn6Var = new jn6(this, nn1Var);
        }
        jn6 jn6Var3 = jn6Var;
        Object objM10432A = jn6Var3.f16490z;
        int i3 = jn6Var3.f16475B;
        sk5 sk5Var = sk5.f32500i;
        Object obj = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    try {
                        switch (i3) {
                            case 0:
                                yy4.m12769w(objM10432A);
                                jk4Var2 = jk4Var;
                                jn6Var3.f16476l = jk4Var2;
                                str3 = str;
                                jn6Var3.f16477m = str3;
                                str4 = str2;
                                jn6Var3.f16478n = str4;
                                fi6Var2 = fi6Var;
                                jn6Var3.f16479o = fi6Var2;
                                xf5 xf5Var7 = this.f39062j;
                                jn6Var3.f16480p = xf5Var7;
                                jn6Var3.f16475B = 1;
                                if (xf5Var7.mo11012f(jn6Var3) != ap1Var) {
                                    xf5Var2 = xf5Var7;
                                    if (m11647b()) {
                                        str5 = jk4Var2.f16351a;
                                        if (str5 == null) {
                                            nq7Var = new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
                                        } else {
                                            if (nl8.m7654p0(str5)) {
                                                str5 = null;
                                            }
                                            if (str5 != null) {
                                                ym6Var = (ym6) this.f39068p.get(str5);
                                                if (ym6Var != null || (an6Var = (an6) ym6Var.f42065a) == null) {
                                                    jk4Var3 = null;
                                                } else {
                                                    jk4Var3 = an6Var.f1108a;
                                                }
                                                if (jk4Var2.f16365o == lk4.f19990k && jk4Var2.f16366p.f11326d && (jk4Var3 == null || (gk4Var = jk4Var3.f16366p) == null || gk4Var.f11326d)) {
                                                    String string = nl8.m7639L0(str3).toString();
                                                    String string2 = nl8.m7639L0(str4).toString();
                                                    if (string.length() == 0 || string.length() > 40 || string2.length() > 180) {
                                                        nq7Var = new nq7(new pk5(400, "Invalid playlist name or description", null, null, 12));
                                                    } else if (fi6Var2 == null || qp4.m8863v(fi6Var2)) {
                                                        String str31 = this.f39072t;
                                                        if (str31 == null) {
                                                            nq7Var = new nq7(sk5Var);
                                                        } else {
                                                            long j5 = this.f39073u;
                                                            if (jk4Var3 == null) {
                                                                jk4Var3 = jk4Var2;
                                                            }
                                                            if (fi6Var2 == null) {
                                                                str9 = jk4Var3.f16352b;
                                                                jk4Var6 = jk4Var2;
                                                                str10 = string;
                                                                str11 = str31;
                                                                str12 = string2;
                                                                j = j5;
                                                                try {
                                                                    try {
                                                                        tx9 tx9Var = this.f39053a;
                                                                        tl2 tl2Var = new tl2(str9, str10, str12);
                                                                        jn6Var3.f16476l = jk4Var6;
                                                                        jk4Var8 = jk4Var6;
                                                                        try {
                                                                            jn6Var3.f16477m = null;
                                                                            jn6Var3.f16478n = null;
                                                                            jn6Var3.f16479o = null;
                                                                            jn6Var3.f16480p = xf5Var2;
                                                                            jn6Var3.f16481q = str12;
                                                                            jn6Var3.f16482r = str11;
                                                                            jn6Var3.f16483s = str10;
                                                                            jn6Var3.f16484t = str5;
                                                                            jn6Var3.f16485u = jk4Var3;
                                                                            jn6Var3.f16486v = jn6Var3;
                                                                            jn6Var3.f16487w = str9;
                                                                            jn6Var3.f16489y = j;
                                                                            jn6Var3.f16475B = 3;
                                                                            objM10432A = tx9Var.m10432A(str5, tl2Var, jn6Var3);
                                                                            if (objM10432A != ap1Var) {
                                                                                jk4Var6 = jk4Var8;
                                                                                xf5Var4 = xf5Var2;
                                                                                jk4Var7 = jk4Var3;
                                                                                str13 = str5;
                                                                                jn6Var2 = jn6Var3;
                                                                                try {
                                                                                    j2 = j;
                                                                                    try {
                                                                                        nq7Var = new pq7((v02) objM10432A);
                                                                                    } catch (kd0 e) {
                                                                                        e = e;
                                                                                        j = j2;
                                                                                        nq7Var = new nq7(e.f17620i);
                                                                                        str26 = str10;
                                                                                        str23 = str11;
                                                                                        String str32 = str13;
                                                                                        str27 = str9;
                                                                                        jk4Var13 = jk4Var6;
                                                                                        xf5Var6 = xf5Var4;
                                                                                        long j6 = j;
                                                                                        str28 = str32;
                                                                                        str29 = str12;
                                                                                        j3 = j6;
                                                                                        b04.m782t(jn6Var3.mo914q());
                                                                                        if (m11638Q(j3, str23)) {
                                                                                            m11647b();
                                                                                            nq7Var = new nq7(sk5Var);
                                                                                        } else if (!(nq7Var instanceof nq7)) {
                                                                                            if (nq7Var instanceof pq7) {
                                                                                                throw new sf1();
                                                                                            }
                                                                                            v02 v02Var = (v02) ((pq7) nq7Var).f27693a;
                                                                                            i = v02Var.m10861e().f9762i;
                                                                                            if (200 <= i) {
                                                                                            }
                                                                                            nq7Var = new nq7(new pk5(v02Var.m10861e().f9762i, v02Var.m10861e().f9763j, null, null, 12));
                                                                                        }
                                                                                        xf5Var2 = xf5Var6;
                                                                                        xf5Var2.mo11013g(null);
                                                                                        return nq7Var;
                                                                                    } catch (IOException unused) {
                                                                                        j = j2;
                                                                                        nq7Var = new nq7(qk5.f28926i);
                                                                                        str26 = str10;
                                                                                        str23 = str11;
                                                                                        String str33 = str13;
                                                                                        str27 = str9;
                                                                                        jk4Var13 = jk4Var6;
                                                                                        xf5Var6 = xf5Var4;
                                                                                        long j7 = j;
                                                                                        str28 = str33;
                                                                                        str29 = str12;
                                                                                        j3 = j7;
                                                                                        b04.m782t(jn6Var3.mo914q());
                                                                                        if (m11638Q(j3, str23)) {
                                                                                            m11647b();
                                                                                            nq7Var = new nq7(sk5Var);
                                                                                        } else if (!(nq7Var instanceof nq7)) {
                                                                                            if (nq7Var instanceof pq7) {
                                                                                                throw new sf1();
                                                                                            }
                                                                                            v02 v02Var2 = (v02) ((pq7) nq7Var).f27693a;
                                                                                            i = v02Var2.m10861e().f9762i;
                                                                                            if (200 <= i) {
                                                                                            }
                                                                                            nq7Var = new nq7(new pk5(v02Var2.m10861e().f9762i, v02Var2.m10861e().f9763j, null, null, 12));
                                                                                        }
                                                                                        xf5Var2 = xf5Var6;
                                                                                        xf5Var2.mo11013g(null);
                                                                                        return nq7Var;
                                                                                    } catch (m48 e2) {
                                                                                        e = e2;
                                                                                        j = j2;
                                                                                        message = e.getMessage();
                                                                                        if (message == null) {
                                                                                            message = "Unknown serialization error";
                                                                                        }
                                                                                        j2 = j;
                                                                                        nq7Var2 = new nq7(new rk5(message));
                                                                                        nq7Var = nq7Var2;
                                                                                    } catch (m58 e3) {
                                                                                        e = e3;
                                                                                        String str34 = str13;
                                                                                        jk4Var3 = jk4Var7;
                                                                                        xf5Var2 = xf5Var4;
                                                                                        str18 = str12;
                                                                                        str19 = str11;
                                                                                        str20 = str10;
                                                                                        str21 = str34;
                                                                                        j = j2;
                                                                                        v02 v02Var3 = e.f13224i;
                                                                                        jn6Var3.f16476l = jk4Var6;
                                                                                        jk4Var12 = jk4Var6;
                                                                                        jn6Var3.f16477m = null;
                                                                                        jn6Var3.f16478n = null;
                                                                                        jn6Var3.f16479o = null;
                                                                                        jn6Var3.f16480p = xf5Var2;
                                                                                        jn6Var3.f16481q = str18;
                                                                                        jn6Var3.f16482r = str19;
                                                                                        jn6Var3.f16483s = str20;
                                                                                        jn6Var3.f16484t = str21;
                                                                                        jn6Var3.f16485u = jk4Var3;
                                                                                        jn6Var3.f16486v = null;
                                                                                        jn6Var3.f16487w = str9;
                                                                                        jn6Var3.f16488x = null;
                                                                                        jn6Var3.f16489y = j;
                                                                                        jn6Var3.f16475B = 5;
                                                                                        objM10432A = AbstractC0405kw.m6409a(v02Var3, null, jn6Var2);
                                                                                        if (objM10432A != ap1Var) {
                                                                                            String str35 = str19;
                                                                                            xf5Var5 = xf5Var2;
                                                                                            str22 = str21;
                                                                                            str23 = str35;
                                                                                            jk4Var10 = jk4Var3;
                                                                                            str24 = str20;
                                                                                            str25 = str18;
                                                                                            jk4Var11 = jk4Var12;
                                                                                            nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                                                                            nq7Var = nq7Var3;
                                                                                            xf5Var6 = xf5Var5;
                                                                                            String str36 = str24;
                                                                                            str27 = str9;
                                                                                            jk4Var13 = jk4Var11;
                                                                                            String str37 = str22;
                                                                                            jk4Var7 = jk4Var10;
                                                                                            str26 = str36;
                                                                                            long j8 = j;
                                                                                            str28 = str37;
                                                                                            str29 = str25;
                                                                                            j3 = j8;
                                                                                            b04.m782t(jn6Var3.mo914q());
                                                                                            if (m11638Q(j3, str23)) {
                                                                                                m11647b();
                                                                                                nq7Var = new nq7(sk5Var);
                                                                                            } else if (!(nq7Var instanceof nq7)) {
                                                                                                if (nq7Var instanceof pq7) {
                                                                                                    throw new sf1();
                                                                                                }
                                                                                                v02 v02Var4 = (v02) ((pq7) nq7Var).f27693a;
                                                                                                i = v02Var4.m10861e().f9762i;
                                                                                                if (200 <= i) {
                                                                                                }
                                                                                                nq7Var = new nq7(new pk5(v02Var4.m10861e().f9762i, v02Var4.m10861e().f9763j, null, null, 12));
                                                                                            }
                                                                                            xf5Var2 = xf5Var6;
                                                                                            xf5Var2.mo11013g(null);
                                                                                            return nq7Var;
                                                                                        }
                                                                                        return ap1Var;
                                                                                    } catch (qa1 e4) {
                                                                                        e = e4;
                                                                                        String str38 = str13;
                                                                                        jk4Var3 = jk4Var7;
                                                                                        xf5Var2 = xf5Var4;
                                                                                        str14 = str12;
                                                                                        str15 = str11;
                                                                                        str16 = str10;
                                                                                        str17 = str38;
                                                                                        j = j2;
                                                                                        v02 v02Var5 = e.f13224i;
                                                                                        jn6Var3.f16476l = jk4Var6;
                                                                                        jk4Var9 = jk4Var6;
                                                                                        jn6Var3.f16477m = null;
                                                                                        jn6Var3.f16478n = null;
                                                                                        jn6Var3.f16479o = null;
                                                                                        jn6Var3.f16480p = xf5Var2;
                                                                                        jn6Var3.f16481q = str14;
                                                                                        jn6Var3.f16482r = str15;
                                                                                        jn6Var3.f16483s = str16;
                                                                                        jn6Var3.f16484t = str17;
                                                                                        jn6Var3.f16485u = jk4Var3;
                                                                                        jn6Var3.f16486v = null;
                                                                                        jn6Var3.f16487w = str9;
                                                                                        jn6Var3.f16488x = null;
                                                                                        jn6Var3.f16489y = j;
                                                                                        jn6Var3.f16475B = 4;
                                                                                        objM10432A = AbstractC0405kw.m6409a(v02Var5, null, jn6Var2);
                                                                                        if (objM10432A != ap1Var) {
                                                                                            String str39 = str15;
                                                                                            xf5Var5 = xf5Var2;
                                                                                            str22 = str17;
                                                                                            str23 = str39;
                                                                                            jk4Var10 = jk4Var3;
                                                                                            str24 = str16;
                                                                                            str25 = str14;
                                                                                            jk4Var11 = jk4Var9;
                                                                                            nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                                                                            nq7Var = nq7Var3;
                                                                                            xf5Var6 = xf5Var5;
                                                                                            String str310 = str24;
                                                                                            str27 = str9;
                                                                                            jk4Var13 = jk4Var11;
                                                                                            String str311 = str22;
                                                                                            jk4Var7 = jk4Var10;
                                                                                            str26 = str310;
                                                                                            long j9 = j;
                                                                                            str28 = str311;
                                                                                            str29 = str25;
                                                                                            j3 = j9;
                                                                                            b04.m782t(jn6Var3.mo914q());
                                                                                            if (m11638Q(j3, str23)) {
                                                                                                m11647b();
                                                                                                nq7Var = new nq7(sk5Var);
                                                                                            } else if (!(nq7Var instanceof nq7)) {
                                                                                                if (nq7Var instanceof pq7) {
                                                                                                    throw new sf1();
                                                                                                }
                                                                                                v02 v02Var6 = (v02) ((pq7) nq7Var).f27693a;
                                                                                                i = v02Var6.m10861e().f9762i;
                                                                                                if (200 <= i) {
                                                                                                }
                                                                                                nq7Var = new nq7(new pk5(v02Var6.m10861e().f9762i, v02Var6.m10861e().f9763j, null, null, 12));
                                                                                            }
                                                                                            xf5Var2 = xf5Var6;
                                                                                            xf5Var2.mo11013g(null);
                                                                                            return nq7Var;
                                                                                        }
                                                                                        return ap1Var;
                                                                                    } catch (Exception e5) {
                                                                                        e = e5;
                                                                                        j = j2;
                                                                                        j2 = j;
                                                                                        nq7Var2 = new nq7(new tk5(e));
                                                                                        nq7Var = nq7Var2;
                                                                                    }
                                                                                    str28 = str13;
                                                                                    str26 = str10;
                                                                                    str23 = str11;
                                                                                    str29 = str12;
                                                                                    j3 = j2;
                                                                                    str27 = str9;
                                                                                    jk4Var13 = jk4Var6;
                                                                                    xf5Var6 = xf5Var4;
                                                                                } catch (m58 e6) {
                                                                                    e = e6;
                                                                                    j2 = j;
                                                                                } catch (qa1 e7) {
                                                                                    e = e7;
                                                                                    j2 = j;
                                                                                }
                                                                                try {
                                                                                    b04.m782t(jn6Var3.mo914q());
                                                                                    if (m11638Q(j3, str23)) {
                                                                                        m11647b();
                                                                                        nq7Var = new nq7(sk5Var);
                                                                                    } else if (!(nq7Var instanceof nq7)) {
                                                                                        if (nq7Var instanceof pq7) {
                                                                                            throw new sf1();
                                                                                        }
                                                                                        v02 v02Var7 = (v02) ((pq7) nq7Var).f27693a;
                                                                                        i = v02Var7.m10861e().f9762i;
                                                                                        if (200 <= i || i >= 300) {
                                                                                            nq7Var = new nq7(new pk5(v02Var7.m10861e().f9762i, v02Var7.m10861e().f9763j, null, null, 12));
                                                                                        } else {
                                                                                            jk4 jk4VarM11183V = vz4.m11183V(jk4Var7, str26, str29, str27);
                                                                                            om5 om5Var = om5.f25906j;
                                                                                            sv3 sv3Var = new sv3(this, str28, jk4VarM11183V, jk4Var13, str26, str29, str27, str23, j3, null);
                                                                                            jn6Var3.f16476l = null;
                                                                                            jn6Var3.f16477m = null;
                                                                                            jn6Var3.f16478n = null;
                                                                                            jn6Var3.f16479o = null;
                                                                                            jn6Var3.f16480p = xf5Var6;
                                                                                            jn6Var3.f16481q = null;
                                                                                            jn6Var3.f16482r = str23;
                                                                                            jn6Var3.f16483s = null;
                                                                                            jn6Var3.f16484t = null;
                                                                                            jn6Var3.f16485u = null;
                                                                                            jn6Var3.f16486v = null;
                                                                                            jn6Var3.f16487w = null;
                                                                                            jn6Var3.f16488x = jk4VarM11183V;
                                                                                            jn6Var3.f16489y = j3;
                                                                                            jn6Var3.f16475B = 6;
                                                                                            if (e65.m2782O(om5Var, sv3Var, jn6Var3) != ap1Var) {
                                                                                                jk4Var14 = jk4VarM11183V;
                                                                                                str30 = str23;
                                                                                                j4 = j3;
                                                                                                xf5Var2 = xf5Var6;
                                                                                                b04.m782t(jn6Var3.mo914q());
                                                                                                if (m11638Q(j4, str30)) {
                                                                                                    nq7Var = new pq7(jk4Var14);
                                                                                                } else {
                                                                                                    m11647b();
                                                                                                    nq7Var = new nq7(sk5Var);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    xf5Var2 = xf5Var6;
                                                                                } catch (Throwable th) {
                                                                                    th = th;
                                                                                    xf5Var2 = xf5Var6;
                                                                                    obj = null;
                                                                                    xf5Var2.mo11013g(obj);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        } catch (kd0 e8) {
                                                                            e = e8;
                                                                            jk4Var6 = jk4Var8;
                                                                            xf5Var4 = xf5Var2;
                                                                            jk4Var7 = jk4Var3;
                                                                            str13 = str5;
                                                                            nq7Var = new nq7(e.f17620i);
                                                                            str26 = str10;
                                                                            str23 = str11;
                                                                            String str312 = str13;
                                                                            str27 = str9;
                                                                            jk4Var13 = jk4Var6;
                                                                            xf5Var6 = xf5Var4;
                                                                            long j10 = j;
                                                                            str28 = str312;
                                                                            str29 = str12;
                                                                            j3 = j10;
                                                                            b04.m782t(jn6Var3.mo914q());
                                                                            if (m11638Q(j3, str23)) {
                                                                                m11647b();
                                                                                nq7Var = new nq7(sk5Var);
                                                                            } else if (!(nq7Var instanceof nq7)) {
                                                                                if (nq7Var instanceof pq7) {
                                                                                    throw new sf1();
                                                                                }
                                                                                v02 v02Var8 = (v02) ((pq7) nq7Var).f27693a;
                                                                                i = v02Var8.m10861e().f9762i;
                                                                                if (200 <= i) {
                                                                                }
                                                                                nq7Var = new nq7(new pk5(v02Var8.m10861e().f9762i, v02Var8.m10861e().f9763j, null, null, 12));
                                                                            }
                                                                            xf5Var2 = xf5Var6;
                                                                            xf5Var2.mo11013g(null);
                                                                            return nq7Var;
                                                                        } catch (IOException unused2) {
                                                                            jk4Var6 = jk4Var8;
                                                                            xf5Var4 = xf5Var2;
                                                                            jk4Var7 = jk4Var3;
                                                                            str13 = str5;
                                                                            nq7Var = new nq7(qk5.f28926i);
                                                                            str26 = str10;
                                                                            str23 = str11;
                                                                            String str313 = str13;
                                                                            str27 = str9;
                                                                            jk4Var13 = jk4Var6;
                                                                            xf5Var6 = xf5Var4;
                                                                            long j11 = j;
                                                                            str28 = str313;
                                                                            str29 = str12;
                                                                            j3 = j11;
                                                                            b04.m782t(jn6Var3.mo914q());
                                                                            if (m11638Q(j3, str23)) {
                                                                                m11647b();
                                                                                nq7Var = new nq7(sk5Var);
                                                                            } else if (!(nq7Var instanceof nq7)) {
                                                                                if (nq7Var instanceof pq7) {
                                                                                    throw new sf1();
                                                                                }
                                                                                v02 v02Var9 = (v02) ((pq7) nq7Var).f27693a;
                                                                                i = v02Var9.m10861e().f9762i;
                                                                                if (200 <= i) {
                                                                                }
                                                                                nq7Var = new nq7(new pk5(v02Var9.m10861e().f9762i, v02Var9.m10861e().f9763j, null, null, 12));
                                                                            }
                                                                            xf5Var2 = xf5Var6;
                                                                            xf5Var2.mo11013g(null);
                                                                            return nq7Var;
                                                                        } catch (m48 e9) {
                                                                            e = e9;
                                                                            jk4Var6 = jk4Var8;
                                                                            xf5Var4 = xf5Var2;
                                                                            jk4Var7 = jk4Var3;
                                                                            str13 = str5;
                                                                            message = e.getMessage();
                                                                            if (message == null) {
                                                                                message = "Unknown serialization error";
                                                                            }
                                                                            j2 = j;
                                                                            nq7Var2 = new nq7(new rk5(message));
                                                                            nq7Var = nq7Var2;
                                                                            str28 = str13;
                                                                            str26 = str10;
                                                                            str23 = str11;
                                                                            str29 = str12;
                                                                            j3 = j2;
                                                                            str27 = str9;
                                                                            jk4Var13 = jk4Var6;
                                                                            xf5Var6 = xf5Var4;
                                                                            b04.m782t(jn6Var3.mo914q());
                                                                            if (m11638Q(j3, str23)) {
                                                                                m11647b();
                                                                                nq7Var = new nq7(sk5Var);
                                                                            } else if (!(nq7Var instanceof nq7)) {
                                                                                if (nq7Var instanceof pq7) {
                                                                                    throw new sf1();
                                                                                }
                                                                                v02 v02Var10 = (v02) ((pq7) nq7Var).f27693a;
                                                                                i = v02Var10.m10861e().f9762i;
                                                                                if (200 <= i) {
                                                                                }
                                                                                nq7Var = new nq7(new pk5(v02Var10.m10861e().f9762i, v02Var10.m10861e().f9763j, null, null, 12));
                                                                            }
                                                                            xf5Var2 = xf5Var6;
                                                                            xf5Var2.mo11013g(null);
                                                                            return nq7Var;
                                                                        } catch (m58 e10) {
                                                                            e = e10;
                                                                            jk4Var6 = jk4Var8;
                                                                            str18 = str12;
                                                                            str19 = str11;
                                                                            str20 = str10;
                                                                            str21 = str5;
                                                                            jn6Var2 = jn6Var3;
                                                                            v02 v02Var11 = e.f13224i;
                                                                            jn6Var3.f16476l = jk4Var6;
                                                                            jk4Var12 = jk4Var6;
                                                                            jn6Var3.f16477m = null;
                                                                            jn6Var3.f16478n = null;
                                                                            jn6Var3.f16479o = null;
                                                                            jn6Var3.f16480p = xf5Var2;
                                                                            jn6Var3.f16481q = str18;
                                                                            jn6Var3.f16482r = str19;
                                                                            jn6Var3.f16483s = str20;
                                                                            jn6Var3.f16484t = str21;
                                                                            jn6Var3.f16485u = jk4Var3;
                                                                            jn6Var3.f16486v = null;
                                                                            jn6Var3.f16487w = str9;
                                                                            jn6Var3.f16488x = null;
                                                                            jn6Var3.f16489y = j;
                                                                            jn6Var3.f16475B = 5;
                                                                            objM10432A = AbstractC0405kw.m6409a(v02Var11, null, jn6Var2);
                                                                            if (objM10432A != ap1Var) {
                                                                                String str314 = str19;
                                                                                xf5Var5 = xf5Var2;
                                                                                str22 = str21;
                                                                                str23 = str314;
                                                                                jk4Var10 = jk4Var3;
                                                                                str24 = str20;
                                                                                str25 = str18;
                                                                                jk4Var11 = jk4Var12;
                                                                                nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                                                                nq7Var = nq7Var3;
                                                                                xf5Var6 = xf5Var5;
                                                                                String str315 = str24;
                                                                                str27 = str9;
                                                                                jk4Var13 = jk4Var11;
                                                                                String str316 = str22;
                                                                                jk4Var7 = jk4Var10;
                                                                                str26 = str315;
                                                                                long j12 = j;
                                                                                str28 = str316;
                                                                                str29 = str25;
                                                                                j3 = j12;
                                                                                b04.m782t(jn6Var3.mo914q());
                                                                                if (m11638Q(j3, str23)) {
                                                                                    m11647b();
                                                                                    nq7Var = new nq7(sk5Var);
                                                                                } else if (!(nq7Var instanceof nq7)) {
                                                                                    if (nq7Var instanceof pq7) {
                                                                                        throw new sf1();
                                                                                    }
                                                                                    v02 v02Var12 = (v02) ((pq7) nq7Var).f27693a;
                                                                                    i = v02Var12.m10861e().f9762i;
                                                                                    if (200 <= i) {
                                                                                    }
                                                                                    nq7Var = new nq7(new pk5(v02Var12.m10861e().f9762i, v02Var12.m10861e().f9763j, null, null, 12));
                                                                                }
                                                                                xf5Var2 = xf5Var6;
                                                                                xf5Var2.mo11013g(null);
                                                                                return nq7Var;
                                                                            }
                                                                            return ap1Var;
                                                                        } catch (qa1 e11) {
                                                                            e = e11;
                                                                            jk4Var6 = jk4Var8;
                                                                            str14 = str12;
                                                                            str15 = str11;
                                                                            str16 = str10;
                                                                            str17 = str5;
                                                                            jn6Var2 = jn6Var3;
                                                                            v02 v02Var13 = e.f13224i;
                                                                            jn6Var3.f16476l = jk4Var6;
                                                                            jk4Var9 = jk4Var6;
                                                                            jn6Var3.f16477m = null;
                                                                            jn6Var3.f16478n = null;
                                                                            jn6Var3.f16479o = null;
                                                                            jn6Var3.f16480p = xf5Var2;
                                                                            jn6Var3.f16481q = str14;
                                                                            jn6Var3.f16482r = str15;
                                                                            jn6Var3.f16483s = str16;
                                                                            jn6Var3.f16484t = str17;
                                                                            jn6Var3.f16485u = jk4Var3;
                                                                            jn6Var3.f16486v = null;
                                                                            jn6Var3.f16487w = str9;
                                                                            jn6Var3.f16488x = null;
                                                                            jn6Var3.f16489y = j;
                                                                            jn6Var3.f16475B = 4;
                                                                            objM10432A = AbstractC0405kw.m6409a(v02Var13, null, jn6Var2);
                                                                            if (objM10432A != ap1Var) {
                                                                                String str317 = str15;
                                                                                xf5Var5 = xf5Var2;
                                                                                str22 = str17;
                                                                                str23 = str317;
                                                                                jk4Var10 = jk4Var3;
                                                                                str24 = str16;
                                                                                str25 = str14;
                                                                                jk4Var11 = jk4Var9;
                                                                                nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                                                                nq7Var = nq7Var3;
                                                                                xf5Var6 = xf5Var5;
                                                                                String str318 = str24;
                                                                                str27 = str9;
                                                                                jk4Var13 = jk4Var11;
                                                                                String str319 = str22;
                                                                                jk4Var7 = jk4Var10;
                                                                                str26 = str318;
                                                                                long j13 = j;
                                                                                str28 = str319;
                                                                                str29 = str25;
                                                                                j3 = j13;
                                                                                b04.m782t(jn6Var3.mo914q());
                                                                                if (m11638Q(j3, str23)) {
                                                                                    m11647b();
                                                                                    nq7Var = new nq7(sk5Var);
                                                                                } else if (!(nq7Var instanceof nq7)) {
                                                                                    if (nq7Var instanceof pq7) {
                                                                                        throw new sf1();
                                                                                    }
                                                                                    v02 v02Var14 = (v02) ((pq7) nq7Var).f27693a;
                                                                                    i = v02Var14.m10861e().f9762i;
                                                                                    if (200 <= i) {
                                                                                    }
                                                                                    nq7Var = new nq7(new pk5(v02Var14.m10861e().f9762i, v02Var14.m10861e().f9763j, null, null, 12));
                                                                                }
                                                                                xf5Var2 = xf5Var6;
                                                                                xf5Var2.mo11013g(null);
                                                                                return nq7Var;
                                                                            }
                                                                            return ap1Var;
                                                                        } catch (Exception e12) {
                                                                            e = e12;
                                                                            jk4Var6 = jk4Var8;
                                                                            xf5Var4 = xf5Var2;
                                                                            jk4Var7 = jk4Var3;
                                                                            str13 = str5;
                                                                            j2 = j;
                                                                            nq7Var2 = new nq7(new tk5(e));
                                                                            nq7Var = nq7Var2;
                                                                            str28 = str13;
                                                                            str26 = str10;
                                                                            str23 = str11;
                                                                            str29 = str12;
                                                                            j3 = j2;
                                                                            str27 = str9;
                                                                            jk4Var13 = jk4Var6;
                                                                            xf5Var6 = xf5Var4;
                                                                            b04.m782t(jn6Var3.mo914q());
                                                                            if (m11638Q(j3, str23)) {
                                                                                m11647b();
                                                                                nq7Var = new nq7(sk5Var);
                                                                            } else if (!(nq7Var instanceof nq7)) {
                                                                                if (nq7Var instanceof pq7) {
                                                                                    throw new sf1();
                                                                                }
                                                                                v02 v02Var15 = (v02) ((pq7) nq7Var).f27693a;
                                                                                i = v02Var15.m10861e().f9762i;
                                                                                if (200 <= i) {
                                                                                }
                                                                                nq7Var = new nq7(new pk5(v02Var15.m10861e().f9762i, v02Var15.m10861e().f9763j, null, null, 12));
                                                                            }
                                                                            xf5Var2 = xf5Var6;
                                                                            xf5Var2.mo11013g(null);
                                                                            return nq7Var;
                                                                        }
                                                                    } catch (kd0 e13) {
                                                                        e = e13;
                                                                    } catch (IOException unused3) {
                                                                    } catch (m48 e14) {
                                                                        e = e14;
                                                                    } catch (m58 e15) {
                                                                        e = e15;
                                                                    } catch (qa1 e16) {
                                                                        e = e16;
                                                                    } catch (Exception e17) {
                                                                        e = e17;
                                                                    }
                                                                } catch (CancellationException e18) {
                                                                    throw e18;
                                                                }
                                                            } else {
                                                                ig9 ig9Var = this.f39055c;
                                                                jn6Var3.f16476l = jk4Var2;
                                                                jn6Var3.f16477m = null;
                                                                jn6Var3.f16478n = null;
                                                                jn6Var3.f16479o = null;
                                                                jn6Var3.f16480p = xf5Var2;
                                                                jn6Var3.f16481q = string2;
                                                                jn6Var3.f16482r = str31;
                                                                jn6Var3.f16483s = string;
                                                                jn6Var3.f16484t = str5;
                                                                jn6Var3.f16485u = jk4Var3;
                                                                jn6Var3.f16489y = j5;
                                                                jn6Var3.f16475B = 2;
                                                                Object objM8840I = qp4.m8840I(ig9Var, fi6Var2, jn6Var3);
                                                                if (objM8840I != ap1Var) {
                                                                    jk4Var4 = jk4Var2;
                                                                    objM10432A = objM8840I;
                                                                    jk4Var5 = jk4Var3;
                                                                    str6 = string2;
                                                                    str7 = string;
                                                                    str8 = str31;
                                                                    j = j5;
                                                                    nq7Var = (qq7) objM10432A;
                                                                    b04.m782t(jn6Var3.mo914q());
                                                                    if (!m11638Q(j, str8)) {
                                                                        m11647b();
                                                                        nq7Var = new nq7(sk5Var);
                                                                    } else if (!(nq7Var instanceof nq7)) {
                                                                        if (nq7Var instanceof pq7) {
                                                                            throw new sf1();
                                                                        }
                                                                        jk4Var6 = jk4Var4;
                                                                        str12 = str6;
                                                                        str11 = str8;
                                                                        str10 = str7;
                                                                        jk4Var3 = jk4Var5;
                                                                        str9 = (String) ((pq7) nq7Var).f27693a;
                                                                        tx9 tx9Var2 = this.f39053a;
                                                                        tl2 tl2Var2 = new tl2(str9, str10, str12);
                                                                        jn6Var3.f16476l = jk4Var6;
                                                                        jk4Var8 = jk4Var6;
                                                                        jn6Var3.f16477m = null;
                                                                        jn6Var3.f16478n = null;
                                                                        jn6Var3.f16479o = null;
                                                                        jn6Var3.f16480p = xf5Var2;
                                                                        jn6Var3.f16481q = str12;
                                                                        jn6Var3.f16482r = str11;
                                                                        jn6Var3.f16483s = str10;
                                                                        jn6Var3.f16484t = str5;
                                                                        jn6Var3.f16485u = jk4Var3;
                                                                        jn6Var3.f16486v = jn6Var3;
                                                                        jn6Var3.f16487w = str9;
                                                                        jn6Var3.f16489y = j;
                                                                        jn6Var3.f16475B = 3;
                                                                        objM10432A = tx9Var2.m10432A(str5, tl2Var2, jn6Var3);
                                                                        if (objM10432A != ap1Var) {
                                                                            jk4Var6 = jk4Var8;
                                                                            xf5Var4 = xf5Var2;
                                                                            jk4Var7 = jk4Var3;
                                                                            str13 = str5;
                                                                            jn6Var2 = jn6Var3;
                                                                            j2 = j;
                                                                            nq7Var = new pq7((v02) objM10432A);
                                                                            str28 = str13;
                                                                            str26 = str10;
                                                                            str23 = str11;
                                                                            str29 = str12;
                                                                            j3 = j2;
                                                                            str27 = str9;
                                                                            jk4Var13 = jk4Var6;
                                                                            xf5Var6 = xf5Var4;
                                                                            b04.m782t(jn6Var3.mo914q());
                                                                            if (m11638Q(j3, str23)) {
                                                                                m11647b();
                                                                                nq7Var = new nq7(sk5Var);
                                                                            } else if (!(nq7Var instanceof nq7)) {
                                                                                if (nq7Var instanceof pq7) {
                                                                                    throw new sf1();
                                                                                }
                                                                                v02 v02Var16 = (v02) ((pq7) nq7Var).f27693a;
                                                                                i = v02Var16.m10861e().f9762i;
                                                                                if (200 <= i) {
                                                                                }
                                                                                nq7Var = new nq7(new pk5(v02Var16.m10861e().f9762i, v02Var16.m10861e().f9763j, null, null, 12));
                                                                            }
                                                                            xf5Var2 = xf5Var6;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        nq7Var = new nq7(new pk5(400, "Invalid playlist image", null, null, 12));
                                                    }
                                                } else {
                                                    nq7Var = new nq7(new pk5(403, "Playlist metadata cannot be edited", null, null, 12));
                                                }
                                            } else {
                                                nq7Var = new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
                                            }
                                        }
                                    } else {
                                        nq7Var = new nq7(sk5Var);
                                    }
                                    xf5Var2.mo11013g(null);
                                    return nq7Var;
                                }
                                return ap1Var;
                            case 1:
                                xf5 xf5Var8 = jn6Var3.f16480p;
                                fi6 fi6Var3 = jn6Var3.f16479o;
                                String str40 = jn6Var3.f16478n;
                                String str41 = jn6Var3.f16477m;
                                jk4 jk4Var15 = jn6Var3.f16476l;
                                yy4.m12769w(objM10432A);
                                fi6Var2 = fi6Var3;
                                str4 = str40;
                                jk4Var2 = jk4Var15;
                                xf5Var2 = xf5Var8;
                                str3 = str41;
                                if (m11647b()) {
                                    nq7Var = new nq7(sk5Var);
                                } else {
                                    str5 = jk4Var2.f16351a;
                                    if (str5 == null) {
                                        nq7Var = new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
                                    } else {
                                        if (nl8.m7654p0(str5)) {
                                            str5 = null;
                                        }
                                        if (str5 != null) {
                                            ym6Var = (ym6) this.f39068p.get(str5);
                                            if (ym6Var != null) {
                                                jk4Var3 = null;
                                            } else {
                                                jk4Var3 = null;
                                            }
                                            if (jk4Var2.f16365o == lk4.f19990k) {
                                                nq7Var = new nq7(new pk5(403, "Playlist metadata cannot be edited", null, null, 12));
                                            } else {
                                                nq7Var = new nq7(new pk5(403, "Playlist metadata cannot be edited", null, null, 12));
                                            }
                                        } else {
                                            nq7Var = new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
                                        }
                                    }
                                }
                                xf5Var2.mo11013g(null);
                                return nq7Var;
                            case 2:
                                j = jn6Var3.f16489y;
                                jk4Var5 = jn6Var3.f16485u;
                                str5 = jn6Var3.f16484t;
                                String str42 = jn6Var3.f16483s;
                                String str43 = jn6Var3.f16482r;
                                String str44 = jn6Var3.f16481q;
                                xf5 xf5Var9 = jn6Var3.f16480p;
                                jk4Var4 = jn6Var3.f16476l;
                                try {
                                    yy4.m12769w(objM10432A);
                                    str7 = str42;
                                    xf5Var2 = xf5Var9;
                                    str6 = str44;
                                    str8 = str43;
                                    nq7Var = (qq7) objM10432A;
                                    b04.m782t(jn6Var3.mo914q());
                                    if (!m11638Q(j, str8)) {
                                        m11647b();
                                        nq7Var = new nq7(sk5Var);
                                    } else if (!(nq7Var instanceof nq7)) {
                                        if (nq7Var instanceof pq7) {
                                            throw new sf1();
                                        }
                                        jk4Var6 = jk4Var4;
                                        str12 = str6;
                                        str11 = str8;
                                        str10 = str7;
                                        jk4Var3 = jk4Var5;
                                        str9 = (String) ((pq7) nq7Var).f27693a;
                                        tx9 tx9Var3 = this.f39053a;
                                        tl2 tl2Var3 = new tl2(str9, str10, str12);
                                        jn6Var3.f16476l = jk4Var6;
                                        jk4Var8 = jk4Var6;
                                        jn6Var3.f16477m = null;
                                        jn6Var3.f16478n = null;
                                        jn6Var3.f16479o = null;
                                        jn6Var3.f16480p = xf5Var2;
                                        jn6Var3.f16481q = str12;
                                        jn6Var3.f16482r = str11;
                                        jn6Var3.f16483s = str10;
                                        jn6Var3.f16484t = str5;
                                        jn6Var3.f16485u = jk4Var3;
                                        jn6Var3.f16486v = jn6Var3;
                                        jn6Var3.f16487w = str9;
                                        jn6Var3.f16489y = j;
                                        jn6Var3.f16475B = 3;
                                        objM10432A = tx9Var3.m10432A(str5, tl2Var3, jn6Var3);
                                        if (objM10432A != ap1Var) {
                                            jk4Var6 = jk4Var8;
                                            xf5Var4 = xf5Var2;
                                            jk4Var7 = jk4Var3;
                                            str13 = str5;
                                            jn6Var2 = jn6Var3;
                                            j2 = j;
                                            nq7Var = new pq7((v02) objM10432A);
                                            str28 = str13;
                                            str26 = str10;
                                            str23 = str11;
                                            str29 = str12;
                                            j3 = j2;
                                            str27 = str9;
                                            jk4Var13 = jk4Var6;
                                            xf5Var6 = xf5Var4;
                                            b04.m782t(jn6Var3.mo914q());
                                            if (m11638Q(j3, str23)) {
                                                m11647b();
                                                nq7Var = new nq7(sk5Var);
                                            } else if (!(nq7Var instanceof nq7)) {
                                                if (nq7Var instanceof pq7) {
                                                    throw new sf1();
                                                }
                                                v02 v02Var17 = (v02) ((pq7) nq7Var).f27693a;
                                                i = v02Var17.m10861e().f9762i;
                                                if (200 <= i) {
                                                }
                                                nq7Var = new nq7(new pk5(v02Var17.m10861e().f9762i, v02Var17.m10861e().f9763j, null, null, 12));
                                            }
                                            xf5Var2 = xf5Var6;
                                            break;
                                        }
                                        return ap1Var;
                                    }
                                    xf5Var2.mo11013g(null);
                                    return nq7Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    xf5Var2 = xf5Var9;
                                    obj = null;
                                    xf5Var2.mo11013g(obj);
                                    throw th;
                                }
                            case 3:
                                j = jn6Var3.f16489y;
                                str9 = jn6Var3.f16487w;
                                jn6Var2 = jn6Var3.f16486v;
                                jk4Var7 = jn6Var3.f16485u;
                                str13 = jn6Var3.f16484t;
                                str10 = jn6Var3.f16483s;
                                str11 = jn6Var3.f16482r;
                                str12 = jn6Var3.f16481q;
                                xf5Var4 = jn6Var3.f16480p;
                                jk4Var6 = jn6Var3.f16476l;
                                try {
                                    try {
                                        try {
                                            yy4.m12769w(objM10432A);
                                            j2 = j;
                                            nq7Var = new pq7((v02) objM10432A);
                                        } catch (kd0 e19) {
                                            e = e19;
                                            nq7Var = new nq7(e.f17620i);
                                            str26 = str10;
                                            str23 = str11;
                                            String str3110 = str13;
                                            str27 = str9;
                                            jk4Var13 = jk4Var6;
                                            xf5Var6 = xf5Var4;
                                            long j14 = j;
                                            str28 = str3110;
                                            str29 = str12;
                                            j3 = j14;
                                            b04.m782t(jn6Var3.mo914q());
                                            if (m11638Q(j3, str23)) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    if (nq7Var instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    v02 v02Var18 = (v02) ((pq7) nq7Var).f27693a;
                                                    i = v02Var18.m10861e().f9762i;
                                                    if (200 <= i) {
                                                    }
                                                    nq7Var = new nq7(new pk5(v02Var18.m10861e().f9762i, v02Var18.m10861e().f9763j, null, null, 12));
                                                }
                                                break;
                                            } else {
                                                m11647b();
                                                nq7Var = new nq7(sk5Var);
                                            }
                                            xf5Var2 = xf5Var6;
                                            xf5Var2.mo11013g(null);
                                            return nq7Var;
                                        } catch (IOException unused4) {
                                            nq7Var = new nq7(qk5.f28926i);
                                            str26 = str10;
                                            str23 = str11;
                                            String str3111 = str13;
                                            str27 = str9;
                                            jk4Var13 = jk4Var6;
                                            xf5Var6 = xf5Var4;
                                            long j15 = j;
                                            str28 = str3111;
                                            str29 = str12;
                                            j3 = j15;
                                            b04.m782t(jn6Var3.mo914q());
                                            if (m11638Q(j3, str23)) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    if (nq7Var instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    v02 v02Var19 = (v02) ((pq7) nq7Var).f27693a;
                                                    i = v02Var19.m10861e().f9762i;
                                                    if (200 <= i) {
                                                    }
                                                    nq7Var = new nq7(new pk5(v02Var19.m10861e().f9762i, v02Var19.m10861e().f9763j, null, null, 12));
                                                }
                                                break;
                                            } else {
                                                m11647b();
                                                nq7Var = new nq7(sk5Var);
                                            }
                                            xf5Var2 = xf5Var6;
                                            xf5Var2.mo11013g(null);
                                            return nq7Var;
                                        } catch (m48 e20) {
                                            e = e20;
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = "Unknown serialization error";
                                            }
                                            j2 = j;
                                            nq7Var2 = new nq7(new rk5(message));
                                            nq7Var = nq7Var2;
                                            str28 = str13;
                                            str26 = str10;
                                            str23 = str11;
                                            str29 = str12;
                                            j3 = j2;
                                            str27 = str9;
                                            jk4Var13 = jk4Var6;
                                            xf5Var6 = xf5Var4;
                                            b04.m782t(jn6Var3.mo914q());
                                            if (m11638Q(j3, str23)) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    if (nq7Var instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    v02 v02Var110 = (v02) ((pq7) nq7Var).f27693a;
                                                    i = v02Var110.m10861e().f9762i;
                                                    if (200 <= i) {
                                                    }
                                                    nq7Var = new nq7(new pk5(v02Var110.m10861e().f9762i, v02Var110.m10861e().f9763j, null, null, 12));
                                                }
                                                break;
                                            } else {
                                                m11647b();
                                                nq7Var = new nq7(sk5Var);
                                            }
                                            xf5Var2 = xf5Var6;
                                            xf5Var2.mo11013g(null);
                                            return nq7Var;
                                        } catch (Exception e21) {
                                            e = e21;
                                            j2 = j;
                                            nq7Var2 = new nq7(new tk5(e));
                                            nq7Var = nq7Var2;
                                            str28 = str13;
                                            str26 = str10;
                                            str23 = str11;
                                            str29 = str12;
                                            j3 = j2;
                                            str27 = str9;
                                            jk4Var13 = jk4Var6;
                                            xf5Var6 = xf5Var4;
                                            b04.m782t(jn6Var3.mo914q());
                                            if (m11638Q(j3, str23)) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    if (nq7Var instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    v02 v02Var111 = (v02) ((pq7) nq7Var).f27693a;
                                                    i = v02Var111.m10861e().f9762i;
                                                    if (200 <= i) {
                                                    }
                                                    nq7Var = new nq7(new pk5(v02Var111.m10861e().f9762i, v02Var111.m10861e().f9763j, null, null, 12));
                                                }
                                                break;
                                            } else {
                                                m11647b();
                                                nq7Var = new nq7(sk5Var);
                                            }
                                            xf5Var2 = xf5Var6;
                                            xf5Var2.mo11013g(null);
                                            return nq7Var;
                                        }
                                        str28 = str13;
                                        str26 = str10;
                                        str23 = str11;
                                        str29 = str12;
                                        j3 = j2;
                                        str27 = str9;
                                        jk4Var13 = jk4Var6;
                                        xf5Var6 = xf5Var4;
                                    } catch (m58 e22) {
                                        e = e22;
                                        jk4Var3 = jk4Var7;
                                        xf5Var2 = xf5Var4;
                                        str18 = str12;
                                        str19 = str11;
                                        str20 = str10;
                                        str21 = str13;
                                        v02 v02Var112 = e.f13224i;
                                        jn6Var3.f16476l = jk4Var6;
                                        jk4Var12 = jk4Var6;
                                        jn6Var3.f16477m = null;
                                        jn6Var3.f16478n = null;
                                        jn6Var3.f16479o = null;
                                        jn6Var3.f16480p = xf5Var2;
                                        jn6Var3.f16481q = str18;
                                        jn6Var3.f16482r = str19;
                                        jn6Var3.f16483s = str20;
                                        jn6Var3.f16484t = str21;
                                        jn6Var3.f16485u = jk4Var3;
                                        jn6Var3.f16486v = null;
                                        jn6Var3.f16487w = str9;
                                        jn6Var3.f16488x = null;
                                        jn6Var3.f16489y = j;
                                        jn6Var3.f16475B = 5;
                                        objM10432A = AbstractC0405kw.m6409a(v02Var112, null, jn6Var2);
                                        if (objM10432A != ap1Var) {
                                            String str3112 = str19;
                                            xf5Var5 = xf5Var2;
                                            str22 = str21;
                                            str23 = str3112;
                                            jk4Var10 = jk4Var3;
                                            str24 = str20;
                                            str25 = str18;
                                            jk4Var11 = jk4Var12;
                                            nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                            nq7Var = nq7Var3;
                                            xf5Var6 = xf5Var5;
                                            String str3113 = str24;
                                            str27 = str9;
                                            jk4Var13 = jk4Var11;
                                            String str3114 = str22;
                                            jk4Var7 = jk4Var10;
                                            str26 = str3113;
                                            long j16 = j;
                                            str28 = str3114;
                                            str29 = str25;
                                            j3 = j16;
                                            b04.m782t(jn6Var3.mo914q());
                                            if (m11638Q(j3, str23)) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    if (nq7Var instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    v02 v02Var113 = (v02) ((pq7) nq7Var).f27693a;
                                                    i = v02Var113.m10861e().f9762i;
                                                    if (200 <= i) {
                                                    }
                                                    nq7Var = new nq7(new pk5(v02Var113.m10861e().f9762i, v02Var113.m10861e().f9763j, null, null, 12));
                                                }
                                                break;
                                            } else {
                                                m11647b();
                                                nq7Var = new nq7(sk5Var);
                                            }
                                            xf5Var2 = xf5Var6;
                                            xf5Var2.mo11013g(null);
                                            return nq7Var;
                                        }
                                        return ap1Var;
                                    } catch (qa1 e23) {
                                        e = e23;
                                        jk4Var3 = jk4Var7;
                                        xf5Var2 = xf5Var4;
                                        str14 = str12;
                                        str15 = str11;
                                        str16 = str10;
                                        str17 = str13;
                                        v02 v02Var114 = e.f13224i;
                                        jn6Var3.f16476l = jk4Var6;
                                        jk4Var9 = jk4Var6;
                                        jn6Var3.f16477m = null;
                                        jn6Var3.f16478n = null;
                                        jn6Var3.f16479o = null;
                                        jn6Var3.f16480p = xf5Var2;
                                        jn6Var3.f16481q = str14;
                                        jn6Var3.f16482r = str15;
                                        jn6Var3.f16483s = str16;
                                        jn6Var3.f16484t = str17;
                                        jn6Var3.f16485u = jk4Var3;
                                        jn6Var3.f16486v = null;
                                        jn6Var3.f16487w = str9;
                                        jn6Var3.f16488x = null;
                                        jn6Var3.f16489y = j;
                                        jn6Var3.f16475B = 4;
                                        objM10432A = AbstractC0405kw.m6409a(v02Var114, null, jn6Var2);
                                        if (objM10432A != ap1Var) {
                                            String str3115 = str15;
                                            xf5Var5 = xf5Var2;
                                            str22 = str17;
                                            str23 = str3115;
                                            jk4Var10 = jk4Var3;
                                            str24 = str16;
                                            str25 = str14;
                                            jk4Var11 = jk4Var9;
                                            nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                            nq7Var = nq7Var3;
                                            xf5Var6 = xf5Var5;
                                            String str3116 = str24;
                                            str27 = str9;
                                            jk4Var13 = jk4Var11;
                                            String str3117 = str22;
                                            jk4Var7 = jk4Var10;
                                            str26 = str3116;
                                            long j17 = j;
                                            str28 = str3117;
                                            str29 = str25;
                                            j3 = j17;
                                            b04.m782t(jn6Var3.mo914q());
                                            if (m11638Q(j3, str23)) {
                                                if (!(nq7Var instanceof nq7)) {
                                                    if (nq7Var instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    v02 v02Var115 = (v02) ((pq7) nq7Var).f27693a;
                                                    i = v02Var115.m10861e().f9762i;
                                                    if (200 <= i) {
                                                    }
                                                    nq7Var = new nq7(new pk5(v02Var115.m10861e().f9762i, v02Var115.m10861e().f9763j, null, null, 12));
                                                }
                                                break;
                                            } else {
                                                m11647b();
                                                nq7Var = new nq7(sk5Var);
                                            }
                                            xf5Var2 = xf5Var6;
                                            xf5Var2.mo11013g(null);
                                            return nq7Var;
                                        }
                                        return ap1Var;
                                    }
                                    b04.m782t(jn6Var3.mo914q());
                                    if (m11638Q(j3, str23)) {
                                        if (!(nq7Var instanceof nq7)) {
                                            if (nq7Var instanceof pq7) {
                                                throw new sf1();
                                            }
                                            v02 v02Var116 = (v02) ((pq7) nq7Var).f27693a;
                                            i = v02Var116.m10861e().f9762i;
                                            if (200 <= i) {
                                            }
                                            nq7Var = new nq7(new pk5(v02Var116.m10861e().f9762i, v02Var116.m10861e().f9763j, null, null, 12));
                                        }
                                        break;
                                    } else {
                                        m11647b();
                                        nq7Var = new nq7(sk5Var);
                                    }
                                    xf5Var2 = xf5Var6;
                                    xf5Var2.mo11013g(null);
                                    return nq7Var;
                                } catch (CancellationException e24) {
                                    throw e24;
                                }
                            case 4:
                                j = jn6Var3.f16489y;
                                str9 = jn6Var3.f16487w;
                                jk4Var10 = jn6Var3.f16485u;
                                str22 = jn6Var3.f16484t;
                                str24 = jn6Var3.f16483s;
                                str23 = jn6Var3.f16482r;
                                str25 = jn6Var3.f16481q;
                                xf5Var5 = jn6Var3.f16480p;
                                jk4Var11 = jn6Var3.f16476l;
                                yy4.m12769w(objM10432A);
                                nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                nq7Var = nq7Var3;
                                xf5Var6 = xf5Var5;
                                String str3118 = str24;
                                str27 = str9;
                                jk4Var13 = jk4Var11;
                                String str3119 = str22;
                                jk4Var7 = jk4Var10;
                                str26 = str3118;
                                long j18 = j;
                                str28 = str3119;
                                str29 = str25;
                                j3 = j18;
                                b04.m782t(jn6Var3.mo914q());
                                if (m11638Q(j3, str23)) {
                                    if (!(nq7Var instanceof nq7)) {
                                        if (nq7Var instanceof pq7) {
                                            throw new sf1();
                                        }
                                        v02 v02Var117 = (v02) ((pq7) nq7Var).f27693a;
                                        i = v02Var117.m10861e().f9762i;
                                        if (200 <= i) {
                                        }
                                        nq7Var = new nq7(new pk5(v02Var117.m10861e().f9762i, v02Var117.m10861e().f9763j, null, null, 12));
                                    }
                                    break;
                                } else {
                                    m11647b();
                                    nq7Var = new nq7(sk5Var);
                                }
                                xf5Var2 = xf5Var6;
                                xf5Var2.mo11013g(null);
                                return nq7Var;
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                j = jn6Var3.f16489y;
                                str9 = jn6Var3.f16487w;
                                jk4Var10 = jn6Var3.f16485u;
                                str22 = jn6Var3.f16484t;
                                str24 = jn6Var3.f16483s;
                                str23 = jn6Var3.f16482r;
                                str25 = jn6Var3.f16481q;
                                xf5Var5 = jn6Var3.f16480p;
                                jk4Var11 = jn6Var3.f16476l;
                                yy4.m12769w(objM10432A);
                                nq7Var3 = new nq7((InterfaceC0518ny) objM10432A);
                                nq7Var = nq7Var3;
                                xf5Var6 = xf5Var5;
                                String str31110 = str24;
                                str27 = str9;
                                jk4Var13 = jk4Var11;
                                String str31111 = str22;
                                jk4Var7 = jk4Var10;
                                str26 = str31110;
                                long j19 = j;
                                str28 = str31111;
                                str29 = str25;
                                j3 = j19;
                                b04.m782t(jn6Var3.mo914q());
                                if (m11638Q(j3, str23)) {
                                    if (!(nq7Var instanceof nq7)) {
                                        if (nq7Var instanceof pq7) {
                                            throw new sf1();
                                        }
                                        v02 v02Var118 = (v02) ((pq7) nq7Var).f27693a;
                                        i = v02Var118.m10861e().f9762i;
                                        if (200 <= i) {
                                        }
                                        nq7Var = new nq7(new pk5(v02Var118.m10861e().f9762i, v02Var118.m10861e().f9763j, null, null, 12));
                                    }
                                    break;
                                } else {
                                    m11647b();
                                    nq7Var = new nq7(sk5Var);
                                }
                                xf5Var2 = xf5Var6;
                                xf5Var2.mo11013g(null);
                                return nq7Var;
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                j4 = jn6Var3.f16489y;
                                jk4Var14 = jn6Var3.f16488x;
                                str30 = jn6Var3.f16482r;
                                xf5Var2 = jn6Var3.f16480p;
                                try {
                                    yy4.m12769w(objM10432A);
                                    b04.m782t(jn6Var3.mo914q());
                                    if (m11638Q(j4, str30)) {
                                        m11647b();
                                        nq7Var = new nq7(sk5Var);
                                    } else {
                                        nq7Var = new pq7(jk4Var14);
                                    }
                                    xf5Var2.mo11013g(null);
                                    return nq7Var;
                                } catch (Throwable th3) {
                                    th = th3;
                                    xf5Var2.mo11013g(obj);
                                    throw th;
                                }
                            default:
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        xf5Var2 = xf5Var;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    xf5Var2 = xf5Var5;
                }
            } catch (Throwable th6) {
                th = th6;
                xf5Var2 = xf5Var3;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: i */
    public final Object m11653i(boolean z, pn1 pn1Var) {
        kn6 kn6Var;
        Iterable iterableM13004D;
        if (pn1Var instanceof kn6) {
            kn6Var = (kn6) pn1Var;
            int i = kn6Var.f18321n;
            if ((i & Integer.MIN_VALUE) != 0) {
                kn6Var.f18321n = i - Integer.MIN_VALUE;
            } else {
                kn6Var = new kn6(this, pn1Var);
            }
        } else {
            kn6Var = new kn6(this, pn1Var);
        }
        Object objM11648b0 = kn6Var.f18319l;
        int i2 = kn6Var.f18321n;
        Object obj = null;
        obj = null;
        if (i2 == 0) {
            yy4.m12769w(objM11648b0);
            long j = c04.f3512a.mo6876m().f13i;
            ym6 ym6Var = this.f39071s;
            if (!z && ym6Var != null && m11624k(ym6Var, j, 20L)) {
                return new pq7(ym6Var.f42065a);
            }
            y73 u11Var = new u11(this, null, (byte) 2);
            kn6Var.f18321n = 1;
            objM11648b0 = m11648b0(kn6Var, u11Var);
            Object obj2 = ap1.f1423i;
            if (objM11648b0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM11648b0);
        }
        qq7 qq7Var = (qq7) objM11648b0;
        if (qq7Var instanceof nq7) {
            InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
            pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
            if (pk5Var != null && pk5Var.f27406i == 401) {
                m11649c();
            }
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        Iterable iterable = (Iterable) ((pq7) qq7Var).f27693a;
        Iterator it = iterable.iterator();
        boolean z2 = false;
        Object obj3 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z2) {
                    break;
                }
                obj = obj3;
                break;
            }
            Object next = it.next();
            if (((jk4) next).f16365o == lk4.f19990k) {
                if (z2) {
                    break;
                }
                z2 = true;
                obj3 = next;
            }
        }
        jk4 jk4Var = (jk4) obj;
        if (jk4Var == null) {
            return new nq7(new rk5("Missing liked tracks collection"));
        }
        jk4 jk4VarM5723a = jk4.m5723a(jk4Var, null, null, null, null, null, null, 0, 0L, null, null, null, null, false, 131070);
        ea2 ea2Var = new ea2(new zu2(new zu2(new zu2(xb1.m12047Z(iterable), true, new lk6((byte) 15)), true, new lk6((byte) 16)), true, new lk6((byte) 12)).iterator(), new lk6((byte) 13));
        if (ea2Var.hasNext()) {
            Object next2 = ea2Var.next();
            if (ea2Var.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next2);
                while (ea2Var.hasNext()) {
                    arrayList.add(ea2Var.next());
                }
                iterableM13004D = arrayList;
            } else {
                iterableM13004D = zl5.m13004D(next2);
            }
        } else {
            iterableM13004D = wn2.f38991i;
        }
        ArrayList arrayListM12073x0 = xb1.m12073x0(zl5.m13004D(jk4VarM5723a), iterableM13004D);
        this.f39071s = new ym6(c04.f3512a.mo6876m().f13i, arrayListM12073x0);
        return new pq7(arrayListM12073x0);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0158  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: j */
    public final Object m11654j(String str, nn1 nn1Var) {
        ln6 ln6Var;
        ym6 ym6Var;
        ym6 ym6VarM12674a;
        String str2 = str;
        if (nn1Var instanceof ln6) {
            ln6Var = (ln6) nn1Var;
            int i = ln6Var.f20097o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ln6Var.f20097o = i - Integer.MIN_VALUE;
            } else {
                ln6Var = new ln6(this, nn1Var);
            }
        } else {
            ln6Var = new ln6(this, nn1Var);
        }
        Object objM11648b0 = ln6Var.f20095m;
        int i2 = ln6Var.f20097o;
        ym6 ym6Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(objM11648b0);
            y73 c0007a6 = new C0007a6(this, str2, null, (byte) 24);
            ln6Var.f20094l = str2;
            ln6Var.f20097o = 1;
            objM11648b0 = m11648b0(ln6Var, c0007a6);
            Object obj = ap1.f1423i;
            if (objM11648b0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = ln6Var.f20094l;
            yy4.m12769w(objM11648b0);
        }
        qq7 qq7Var = (qq7) objM11648b0;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        ul6 ul6Var = (ul6) ((pq7) qq7Var).f27693a;
        if (!z14.m12812k(ul6Var.f35863a, str2) || !m11618W(ul6Var)) {
            return new nq7(new rk5("Unexpected playlist order snapshot"));
        }
        List listM12040T0 = xb1.m12040T0(ul6Var.f35865c);
        String str3 = ul6Var.f35863a;
        long j = ul6Var.f35864b;
        str3.getClass();
        ul6 ul6Var2 = new ul6(str3, j, listM12040T0);
        ul6Var2.f35866d = new Long(this.f39073u);
        LinkedHashMap linkedHashMap = this.f39064l;
        linkedHashMap.put(str2, ul6Var2);
        if (z14.m12812k(str2, "lane_likes")) {
            Object obj2 = linkedHashMap.get(str2);
            if (obj2 == null) {
                fr2.m3618q("Required value was null.");
                return null;
            }
            ul6 ul6Var3 = (ul6) obj2;
            LinkedHashMap linkedHashMap2 = this.f39068p;
            ym6 ym6Var3 = (ym6) linkedHashMap2.get("lane_likes");
            if (ym6Var3 != null) {
                an6 an6Var = (an6) ym6Var3.f42065a;
                if (m11643Y(an6Var.f1108a) != null) {
                    linkedHashMap2.put("lane_likes", ym6.m12674a(ym6Var3, an6.m429a(an6Var, m11621d0(an6Var.f1108a, ul6Var3), m11620c0(an6Var.f1109b, ul6Var3), false, 12)));
                }
            }
            LinkedHashMap linkedHashMap3 = this.f39069q;
            Set setKeySet = linkedHashMap3.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : setKeySet) {
                if (z14.m12812k(((zm6) obj3).f43596a, "lane_likes")) {
                    arrayList.add(obj3);
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj4 = arrayList.get(i3);
                i3++;
                zm6 zm6Var = (zm6) obj4;
                ym6 ym6Var4 = (ym6) linkedHashMap3.get(zm6Var);
                if (ym6Var4 != null) {
                    an6 an6Var2 = (an6) ym6Var4.f42065a;
                    if (m11643Y(an6Var2.f1108a) != null) {
                        jk4 jk4VarM11621d0 = m11621d0(an6Var2.f1108a, ul6Var3);
                        jk4 jk4Var = an6Var2.f1109b;
                        linkedHashMap3.put(zm6Var, ym6.m12674a(ym6Var4, an6.m429a(an6Var2, jk4VarM11621d0, jk4.m5723a(jk4Var, null, null, null, null, null, null, 0, 0L, null, null, null, gk4.m4126a(jk4Var.f16366p), false, 98303), false, 12)));
                    }
                }
                ym6Var2 = ym6Var2;
            }
            ym6Var = ym6Var2;
            ym6 ym6Var5 = this.f39071s;
            if (ym6Var5 != null) {
                Iterable<jk4> iterable = (Iterable) ym6Var5.f42065a;
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(iterable, 10));
                for (jk4 jk4VarM11620c0 : iterable) {
                    if (m11643Y(jk4VarM11620c0) != null) {
                        jk4VarM11620c0 = m11620c0(jk4VarM11620c0, ul6Var3);
                    }
                    arrayList2.add(jk4VarM11620c0);
                }
                ym6VarM12674a = ym6.m12674a(ym6Var5, arrayList2);
            } else {
                ym6VarM12674a = ym6Var;
            }
            this.f39071s = ym6VarM12674a;
        } else {
            ym6Var = null;
        }
        Object obj5 = linkedHashMap.get(str2);
        if (obj5 != null) {
            return new pq7(obj5);
        }
        fr2.m3618q("Required value was null.");
        return ym6Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x0029, B:27:0x006b, B:30:0x0073, B:32:0x0077, B:33:0x0086, B:35:0x008c, B:37:0x0099, B:39:0x009d, B:41:0x00a3, B:43:0x00a7, B:45:0x00ad, B:46:0x00b1, B:50:0x00bc, B:51:0x00c1), top: B:58:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0077 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x0029, B:27:0x006b, B:30:0x0073, B:32:0x0077, B:33:0x0086, B:35:0x008c, B:37:0x0099, B:39:0x009d, B:41:0x00a3, B:43:0x00a7, B:45:0x00ad, B:46:0x00b1, B:50:0x00bc, B:51:0x00c1), top: B:58:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x008c A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x0029, B:27:0x006b, B:30:0x0073, B:32:0x0077, B:33:0x0086, B:35:0x008c, B:37:0x0099, B:39:0x009d, B:41:0x00a3, B:43:0x00a7, B:45:0x00ad, B:46:0x00b1, B:50:0x00bc, B:51:0x00c1), top: B:58:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc A[Catch: all -> 0x00c2, TRY_ENTER, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x0029, B:27:0x006b, B:30:0x0073, B:32:0x0077, B:33:0x0086, B:35:0x008c, B:37:0x0099, B:39:0x009d, B:41:0x00a3, B:43:0x00a7, B:45:0x00ad, B:46:0x00b1, B:50:0x00bc, B:51:0x00c1), top: B:58:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m11655l(boolean z, pn1 pn1Var) throws Throwable {
        mn6 mn6Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        qq7 nq7Var;
        qq7 qq7Var;
        qq7 pq7Var;
        jk4 jk4Var;
        lk4 lk4Var;
        String str;
        if (pn1Var instanceof mn6) {
            mn6Var = (mn6) pn1Var;
            int i = mn6Var.f22513p;
            if ((i & Integer.MIN_VALUE) != 0) {
                mn6Var.f22513p = i - Integer.MIN_VALUE;
            } else {
                mn6Var = new mn6(this, pn1Var);
            }
        } else {
            mn6Var = new mn6(this, pn1Var);
        }
        Object obj = mn6Var.f22511n;
        int i2 = mn6Var.f22513p;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f39062j;
                mn6Var.f22510m = xf5Var;
                mn6Var.f22509l = z;
                mn6Var.f22513p = 1;
                if (xf5Var.mo11012f(mn6Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = mn6Var.f22510m;
                try {
                    yy4.m12769w(obj);
                    qq7Var = (qq7) obj;
                    if (qq7Var instanceof nq7) {
                        pq7Var = qq7Var;
                    } else {
                        if (qq7Var instanceof pq7) {
                            throw new sf1();
                        }
                        Iterable iterable = (Iterable) ((pq7) qq7Var).f27693a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : iterable) {
                            jk4Var = (jk4) obj3;
                            lk4Var = jk4Var.f16365o;
                            if (lk4Var != lk4.f19989j || lk4Var == lk4.f19990k) {
                                if (!jk4Var.f16366p.f11323a && (str = jk4Var.f16351a) != null && !nl8.m7654p0(str)) {
                                    arrayList.add(obj3);
                                }
                            }
                        }
                        pq7Var = new pq7(arrayList);
                    }
                    xf5Var = xf5Var2;
                    nq7Var = pq7Var;
                    xf5Var.mo11013g(null);
                    return nq7Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            z = mn6Var.f22509l;
            xf5 xf5Var3 = mn6Var.f22510m;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            if (m11647b()) {
                mn6Var.f22510m = xf5Var;
                mn6Var.f22509l = z;
                mn6Var.f22513p = 2;
                Object objM11653i = m11653i(z, mn6Var);
                if (objM11653i != obj2) {
                    xf5 xf5Var4 = xf5Var;
                    obj = objM11653i;
                    xf5Var2 = xf5Var4;
                    qq7Var = (qq7) obj;
                    if (qq7Var instanceof nq7) {
                        pq7Var = qq7Var;
                    } else {
                        if (qq7Var instanceof pq7) {
                            throw new sf1();
                        }
                        Iterable iterable2 = (Iterable) ((pq7) qq7Var).f27693a;
                        ArrayList arrayList2 = new ArrayList();
                        while (r8.hasNext()) {
                            jk4Var = (jk4) obj3;
                            lk4Var = jk4Var.f16365o;
                            if (lk4Var != lk4.f19989j) {
                            }
                            if (!jk4Var.f16366p.f11323a) {
                            }
                        }
                        pq7Var = new pq7(arrayList2);
                    }
                    xf5Var = xf5Var2;
                    nq7Var = pq7Var;
                }
                return obj2;
            }
            nq7Var = new nq7(sk5.f32500i);
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f9 A[Catch: all -> 0x0413, TRY_ENTER, TryCatch #39 {all -> 0x0413, blocks: (B:49:0x00ba, B:129:0x02a6, B:140:0x02e9, B:52:0x00d1, B:135:0x02d2, B:121:0x0274, B:126:0x0284, B:132:0x02b0, B:139:0x02e4, B:112:0x0246, B:114:0x024b, B:116:0x0251, B:109:0x0222, B:80:0x0157, B:105:0x01f9), top: B:234:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0212  */
    /* JADX WARN: Code duplicated, block: B:109:0x0222 A[Catch: all -> 0x0413, PHI: r3 r7 r9 r10 r11 r13
  0x0222: PHI (r3v8 int) = (r3v5 int), (r3v11 int) binds: [B:104:0x01f7, B:108:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0222: PHI (r7v7 long) = (r7v4 long), (r7v10 long) binds: [B:104:0x01f7, B:108:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0222: PHI (r9v10 java.lang.String) = (r9v5 java.lang.String), (r9v12 java.lang.String) binds: [B:104:0x01f7, B:108:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0222: PHI (r10v5 java.lang.Long) = (r10v2 java.lang.Long), (r10v7 java.lang.Long) binds: [B:104:0x01f7, B:108:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0222: PHI (r11v5 vf5) = (r11v2 vf5), (r11v7 vf5) binds: [B:104:0x01f7, B:108:0x021a] A[DONT_GENERATE, DONT_INLINE]
  0x0222: PHI (r13v11 java.lang.String) = (r13v9 java.lang.String), (r13v13 java.lang.String) binds: [B:104:0x01f7, B:108:0x021a] A[DONT_GENERATE, DONT_INLINE], TryCatch #39 {all -> 0x0413, blocks: (B:49:0x00ba, B:129:0x02a6, B:140:0x02e9, B:52:0x00d1, B:135:0x02d2, B:121:0x0274, B:126:0x0284, B:132:0x02b0, B:139:0x02e4, B:112:0x0246, B:114:0x024b, B:116:0x0251, B:109:0x0222, B:80:0x0157, B:105:0x01f9), top: B:234:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x023d  */
    /* JADX WARN: Code duplicated, block: B:114:0x024b A[Catch: all -> 0x0413, TRY_LEAVE, TryCatch #39 {all -> 0x0413, blocks: (B:49:0x00ba, B:129:0x02a6, B:140:0x02e9, B:52:0x00d1, B:135:0x02d2, B:121:0x0274, B:126:0x0284, B:132:0x02b0, B:139:0x02e4, B:112:0x0246, B:114:0x024b, B:116:0x0251, B:109:0x0222, B:80:0x0157, B:105:0x01f9), top: B:234:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:134:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:142:0x0305  */
    /* JADX WARN: Code duplicated, block: B:145:0x0310 A[Catch: all -> 0x0390, m48 -> 0x0394, IOException | Exception -> 0x0397, m58 -> 0x0399, qa1 -> 0x039c, kd0 -> 0x039f, CancellationException -> 0x03a3, TryCatch #42 {IOException | Exception -> 0x0397, blocks: (B:143:0x030c, B:145:0x0310, B:147:0x0316, B:149:0x031a, B:149:0x031a, B:157:0x0359, B:157:0x0359, B:159:0x036f, B:159:0x036f), top: B:236:0x030c }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0332  */
    /* JADX WARN: Code duplicated, block: B:241:0x031a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x026a, code lost:
    
        if (r10.m12312d(r8, r14, r2) == r6) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0379, code lost:
    
        if (r7.m12314f(r1, r7, r2) == r6) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03d0, code lost:
    
        if (r0 != r6) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03f8, code lost:
    
        if (r0 == r6) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00f0: MOVE (r1 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:241), block:B:58:0x00f0 */
    /* JADX WARN: Type inference failed for: r1v0, types: [wo6] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11656m(java.lang.String r30, int r31, java.lang.Long r32, p000.pn1 r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11656m(java.lang.String, int, java.lang.Long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b4 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:32:0x00ae, B:34:0x00b4, B:27:0x007a, B:29:0x0080), top: B:48:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c2, code lost:
    
        if (r4.m5092q(r2) == r9) goto L36;
     */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11657n(java.lang.String r18, java.lang.String r19, long r20, p000.nn1 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11657n(java.lang.String, java.lang.String, long, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: o */
    public final void m11658o(String str) {
        this.f39068p.remove(str);
        xb1.m12075z0(this.f39069q.keySet(), new li4(str, (byte) 15));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m11659p(pn1 pn1Var) {
        pn6 pn6Var;
        xf5 xf5Var;
        if (pn1Var instanceof pn6) {
            pn6Var = (pn6) pn1Var;
            int i = pn6Var.f27554o;
            if ((i & Integer.MIN_VALUE) != 0) {
                pn6Var.f27554o = i - Integer.MIN_VALUE;
            } else {
                pn6Var = new pn6(this, pn1Var);
            }
        } else {
            pn6Var = new pn6(this, pn1Var);
        }
        Object obj = pn6Var.f27552m;
        int i2 = pn6Var.f27554o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5 xf5Var2 = this.f39062j;
            pn6Var.f27551l = xf5Var2;
            pn6Var.f27554o = 1;
            Object objMo11012f = xf5Var2.mo11012f(pn6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = pn6Var.f27551l;
            yy4.m12769w(obj);
        }
        try {
            m11647b();
            this.f39071s = null;
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0232  */
    /* JADX WARN: Code duplicated, block: B:121:0x025c  */
    /* JADX WARN: Code duplicated, block: B:128:0x028f  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:149:0x0304  */
    /* JADX WARN: Code duplicated, block: B:151:0x031c A[PHI: r2 r4 r5 r7 r14 r15
  0x031c: PHI (r2v42 ??) = (r2v40 ??), (r2v40 ??), (r2v43 ??) binds: [B:148:0x0302, B:150:0x031a, B:39:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r4v48 java.lang.String) = (r4v46 java.lang.String), (r4v46 java.lang.String), (r4v51 java.lang.String) binds: [B:148:0x0302, B:150:0x031a, B:39:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r5v20 java.lang.String) = (r5v18 java.lang.String), (r5v18 java.lang.String), (r5v22 java.lang.String) binds: [B:148:0x0302, B:150:0x031a, B:39:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r7v55 java.lang.String) = (r7v53 java.lang.String), (r7v53 java.lang.String), (r7v57 java.lang.String) binds: [B:148:0x0302, B:150:0x031a, B:39:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r14v41 ul6) = (r14v39 ul6), (r14v39 ul6), (r14v42 ul6) binds: [B:148:0x0302, B:150:0x031a, B:39:0x00e1] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r15v15 ??) = (r15v13 ??), (r15v13 ??), (r15v16 ??) binds: [B:148:0x0302, B:150:0x031a, B:39:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x0322 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x0342 A[PHI: r2 r4 r7 r14 r15
  0x0342: PHI (r2v44 ??) = (r2v99 ??), (r2v100 ??), (r2v101 ??) binds: [B:152:0x0320, B:153:0x0322, B:157:0x033f] A[DONT_GENERATE, DONT_INLINE]
  0x0342: PHI (r4v52 java.lang.String) = (r4v107 java.lang.String), (r4v108 java.lang.String), (r4v109 java.lang.String) binds: [B:152:0x0320, B:153:0x0322, B:157:0x033f] A[DONT_GENERATE, DONT_INLINE]
  0x0342: PHI (r7v58 java.lang.String) = (r7v55 java.lang.String), (r7v55 java.lang.String), (r7v62 java.lang.String) binds: [B:152:0x0320, B:153:0x0322, B:157:0x033f] A[DONT_GENERATE, DONT_INLINE]
  0x0342: PHI (r14v43 ul6) = (r14v41 ul6), (r14v41 ul6), (r14v44 ul6) binds: [B:152:0x0320, B:153:0x0322, B:157:0x033f] A[DONT_GENERATE, DONT_INLINE]
  0x0342: PHI (r15v17 ??) = (r15v19 ??), (r15v20 ??), (r15v18 ??) binds: [B:152:0x0320, B:153:0x0322, B:157:0x033f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x0361  */
    /* JADX WARN: Code duplicated, block: B:182:0x0392  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:204:0x0407  */
    /* JADX WARN: Code duplicated, block: B:206:0x040d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0410  */
    /* JADX WARN: Code duplicated, block: B:210:0x0416  */
    /* JADX WARN: Code duplicated, block: B:212:0x041a  */
    /* JADX WARN: Code duplicated, block: B:217:0x0422  */
    /* JADX WARN: Code duplicated, block: B:220:0x042c A[Catch: m48 -> 0x0449, IOException | Exception -> 0x044d, IOException | Exception -> 0x044d, m58 -> 0x044f, qa1 -> 0x0473, kd0 -> 0x0497, CancellationException -> 0x0562, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException | Exception -> 0x044d, blocks: (B:31:0x0094, B:220:0x042c, B:220:0x042c), top: B:274:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:238:0x04b8 A[Catch: m48 -> 0x0507, m58 -> 0x050c, qa1 -> 0x0531, kd0 -> 0x0557, IOException | Exception -> 0x055d, IOException | Exception -> 0x055d, CancellationException -> 0x0560, PHI: r0 r2 r4 r5 r7 r9
  0x04b8: PHI (r0v26 java.lang.Object) = (r0v21 java.lang.Object), (r0v1 java.lang.Object) binds: [B:237:0x04b6, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x04b8: PHI (r2v11 ??) = (r2v73 ??), (r2v74 ??) binds: [B:237:0x04b6, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x04b8: PHI (r4v9 ??) = (r4v96 ??), (r4v97 ??) binds: [B:237:0x04b6, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x04b8: PHI (r5v8 ??) = (r5v54 ??), (r5v55 ??) binds: [B:237:0x04b6, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x04b8: PHI (r7v9 ??) = (r7v93 ??), (r7v94 ??) binds: [B:237:0x04b6, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE]
  0x04b8: PHI (r9v9 ??) = (r9v28 ??), (r9v29 ??) binds: [B:237:0x04b6, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE], TryCatch #21 {IOException | Exception -> 0x055d, blocks: (B:15:0x0044, B:22:0x005b, B:22:0x005b, B:238:0x04b8, B:238:0x04b8, B:240:0x04be, B:240:0x04be, B:242:0x04c4, B:242:0x04c4, B:236:0x049e, B:236:0x049e), top: B:274:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:240:0x04be A[Catch: m48 -> 0x0507, m58 -> 0x050c, qa1 -> 0x0531, kd0 -> 0x0557, IOException | Exception -> 0x055d, IOException | Exception -> 0x055d, CancellationException -> 0x0560, TryCatch #21 {IOException | Exception -> 0x055d, blocks: (B:15:0x0044, B:22:0x005b, B:22:0x005b, B:238:0x04b8, B:238:0x04b8, B:240:0x04be, B:240:0x04be, B:242:0x04c4, B:242:0x04c4, B:236:0x049e, B:236:0x049e), top: B:274:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:266:0x0564  */
    /* JADX WARN: Code duplicated, block: B:292:0x0349 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03bf, code lost:
    
        if (r0 != r13) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03e8, code lost:
    
        if (r0 != r13) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0445, code lost:
    
        if (r0 == r13) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x046b, code lost:
    
        if (r0 != r13) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x048f, code lost:
    
        if (r0 != r13) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0504, code lost:
    
        if (r5.m12314f(r4, r0, r6) == r13) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0529, code lost:
    
        if (r0 != r13) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x054e, code lost:
    
        if (r0 == r13) goto L256;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r14v50 */
    /* JADX WARN: Type inference failed for: r14v51 */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v57 */
    /* JADX WARN: Type inference failed for: r14v58 */
    /* JADX WARN: Type inference failed for: r14v59 */
    /* JADX WARN: Type inference failed for: r14v60 */
    /* JADX WARN: Type inference failed for: r14v61 */
    /* JADX WARN: Type inference failed for: r14v62 */
    /* JADX WARN: Type inference failed for: r14v63 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [long] */
    /* JADX WARN: Type inference failed for: r1v6, types: [long] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [long] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v11, types: [long] */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [long] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40, types: [long] */
    /* JADX WARN: Type inference failed for: r2v42, types: [long] */
    /* JADX WARN: Type inference failed for: r2v43, types: [long] */
    /* JADX WARN: Type inference failed for: r2v44, types: [long] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49, types: [long] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51, types: [long] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v60, types: [long] */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v63, types: [long] */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v7, types: [long] */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r33v23 */
    /* JADX WARN: Type inference failed for: r33v24 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1 */
    /* JADX WARN: Type inference failed for: r36v0, types: [wo6] */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v103 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v111 */
    /* JADX WARN: Type inference failed for: r4v112 */
    /* JADX WARN: Type inference failed for: r4v113 */
    /* JADX WARN: Type inference failed for: r4v114 */
    /* JADX WARN: Type inference failed for: r4v115 */
    /* JADX WARN: Type inference failed for: r4v116 */
    /* JADX WARN: Type inference failed for: r4v117 */
    /* JADX WARN: Type inference failed for: r4v118 */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v12, types: [long] */
    /* JADX WARN: Type inference failed for: r4v120 */
    /* JADX WARN: Type inference failed for: r4v121 */
    /* JADX WARN: Type inference failed for: r4v122 */
    /* JADX WARN: Type inference failed for: r4v123 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [long] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v38, types: [long] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v91 */
    /* JADX WARN: Type inference failed for: r4v96 */
    /* JADX WARN: Type inference failed for: r4v97 */
    /* JADX WARN: Type inference failed for: r4v98 */
    /* JADX WARN: Type inference failed for: r4v99 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v43, types: [xs7] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v49, types: [xs7] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6, types: [xs7] */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [xs7] */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v100 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v93 */
    /* JADX WARN: Type inference failed for: r7v94 */
    /* JADX WARN: Type inference failed for: r7v95 */
    /* JADX WARN: Type inference failed for: r7v96 */
    /* JADX WARN: Type inference failed for: r7v97 */
    /* JADX WARN: Type inference failed for: r7v98 */
    /* JADX WARN: Type inference failed for: r7v99 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, ul6, xs7] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.String, ul6, xs7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [ny, qk5] */
    /* JADX WARN: Type inference failed for: r9v1, types: [ul6] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [ul6] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [ul6] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [ul6] */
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
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11660q(java.lang.String r37, p000.ul6 r38, java.lang.String r39, long r40, p000.pn1 r42) {
        /*
            Method dump skipped, instruction units count: 1426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11660q(java.lang.String, ul6, java.lang.String, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:132:0x0219  */
    /* JADX WARN: Code duplicated, block: B:139:0x0232  */
    /* JADX WARN: Code duplicated, block: B:141:0x0238 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0166 A[Catch: Exception -> 0x01a5, m48 -> 0x01a8, IOException -> 0x01ab, m58 -> 0x01ad, qa1 -> 0x01af, kd0 -> 0x01b1, CancellationException -> 0x0239, TRY_LEAVE, TryCatch #12 {CancellationException -> 0x0239, blocks: (B:20:0x005b, B:77:0x0179, B:84:0x018a, B:79:0x017d, B:81:0x0181, B:23:0x0068, B:70:0x015f, B:74:0x0166, B:67:0x014a), top: B:148:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x017d A[Catch: Exception -> 0x0195, m48 -> 0x0197, m58 -> 0x0199, qa1 -> 0x019d, kd0 -> 0x01a2, IOException -> 0x01dc, CancellationException -> 0x0239, TryCatch #12 {CancellationException -> 0x0239, blocks: (B:20:0x005b, B:77:0x0179, B:84:0x018a, B:79:0x017d, B:81:0x0181, B:23:0x0068, B:70:0x015f, B:74:0x0166, B:67:0x014a), top: B:148:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: r */
    public final Object m11661r(jk4 jk4Var, nn1 nn1Var) {
        rn6 rn6Var;
        String str;
        String strM5004m;
        long jM5005n;
        Object objM7612c;
        String str2;
        long j;
        long j2;
        jk4 jk4Var2;
        String str3;
        String str4;
        jk4 jk4Var3;
        Object nq7Var;
        String str5;
        String message;
        String str6;
        nq7 nq7Var2;
        jk4 jk4Var4 = jk4Var;
        xs7 xs7Var = this.f39056d;
        if (nn1Var instanceof rn6) {
            rn6Var = (rn6) nn1Var;
            int i = rn6Var.f30834r;
            if ((i & Integer.MIN_VALUE) != 0) {
                rn6Var.f30834r = i - Integer.MIN_VALUE;
            } else {
                rn6Var = new rn6(this, nn1Var);
            }
        } else {
            rn6Var = new rn6(this, nn1Var);
        }
        Object objM12310b = rn6Var.f30832p;
        int i2 = rn6Var.f30834r;
        qk5 qk5Var = qk5.f28926i;
        sk5 sk5Var = sk5.f32500i;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM12310b);
                if (jk4Var4.f16365o == lk4.f19990k) {
                    return new pq7(Boolean.TRUE);
                }
                str = jk4Var4.f16351a;
                if (str == null) {
                    return new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
                }
                if (nl8.m7654p0(str)) {
                    return new nq7(new pk5(400, "Playlist has no ID", null, null, 12));
                }
                id0 id0Var = this.f39054b;
                strM5004m = id0Var.m5004m();
                if (strM5004m == null) {
                    return new nq7(sk5Var);
                }
                jM5005n = id0Var.m5005n();
                rn6Var.f30828l = jk4Var4;
                rn6Var.f30829m = str;
                rn6Var.f30830n = strM5004m;
                rn6Var.f30831o = jM5005n;
                rn6Var.f30834r = 1;
                objM7612c = this.f39055c.f14560j.m7612c(false, rn6Var);
                if (objM7612c != obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            j2 = rn6Var.f30831o;
                            str5 = rn6Var.f30830n;
                            yy4.m12769w(objM12310b);
                            nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                            nq7Var = nq7Var2;
                            j = j2;
                            str2 = str5;
                            if (m11638Q(j, str2)) {
                                return nq7Var;
                            }
                            return new nq7(sk5Var);
                        }
                        if (i2 != 5) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j2 = rn6Var.f30831o;
                        str5 = rn6Var.f30830n;
                        yy4.m12769w(objM12310b);
                        nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                        nq7Var = nq7Var2;
                        j = j2;
                        str2 = str5;
                        if (m11638Q(j, str2)) {
                            return new nq7(sk5Var);
                        }
                        return nq7Var;
                    }
                    j = rn6Var.f30831o;
                    str2 = rn6Var.f30830n;
                    jk4Var3 = rn6Var.f30828l;
                    try {
                        yy4.m12769w(objM12310b);
                        jk4 jk4Var5 = (jk4) objM12310b;
                        boolean z = jk4Var5 == null && (str6 = jk4Var5.f16358h) != null && str6.equalsIgnoreCase(jk4Var3.f16358h);
                        nq7Var = new pq7(Boolean.valueOf(z));
                    } catch (kd0 e) {
                        e = e;
                        nq7Var = new nq7(e.f17620i);
                    } catch (IOException unused) {
                        nq7Var = new nq7(qk5Var);
                    } catch (m48 e2) {
                        e = e2;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                    } catch (m58 e3) {
                        e = e3;
                        strM5004m = str2;
                        j2 = j;
                        rn6Var.f30828l = null;
                        rn6Var.f30829m = null;
                        rn6Var.f30830n = strM5004m;
                        rn6Var.f30831o = j2;
                        rn6Var.f30834r = 5;
                        objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                        if (objM12310b != obj) {
                            str5 = strM5004m;
                            nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                            nq7Var = nq7Var2;
                            j = j2;
                            str2 = str5;
                        }
                        return obj;
                    } catch (qa1 e4) {
                        e = e4;
                        strM5004m = str2;
                        j2 = j;
                        rn6Var.f30828l = null;
                        rn6Var.f30829m = null;
                        rn6Var.f30830n = strM5004m;
                        rn6Var.f30831o = j2;
                        rn6Var.f30834r = 4;
                        objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                        if (objM12310b != obj) {
                            str5 = strM5004m;
                            nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                            nq7Var = nq7Var2;
                            j = j2;
                            str2 = str5;
                        }
                        return obj;
                    } catch (Exception e5) {
                        e = e5;
                        nq7Var = new nq7(new tk5(e));
                    }
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                }
                long j3 = rn6Var.f30831o;
                String str7 = rn6Var.f30830n;
                str3 = rn6Var.f30829m;
                jk4Var2 = rn6Var.f30828l;
                try {
                    yy4.m12769w(objM12310b);
                    strM5004m = str7;
                    j = j3;
                    try {
                        str4 = (String) objM12310b;
                        if (str4 != null) {
                            rn6Var.f30828l = jk4Var2;
                            rn6Var.f30829m = null;
                            rn6Var.f30830n = strM5004m;
                            rn6Var.f30831o = j;
                            rn6Var.f30834r = 3;
                            objM12310b = xs7Var.m12310b(str4, str3, rn6Var);
                            if (objM12310b != obj) {
                                jk4Var3 = jk4Var2;
                                str2 = strM5004m;
                                jk4 jk4Var6 = (jk4) objM12310b;
                                if (jk4Var6 == null) {
                                }
                                nq7Var = new pq7(Boolean.valueOf(z));
                                if (m11638Q(j, str2)) {
                                    return new nq7(sk5Var);
                                }
                                return nq7Var;
                            }
                            return obj;
                        }
                        str2 = strM5004m;
                        nq7Var = new pq7(Boolean.valueOf(z));
                    } catch (kd0 e6) {
                        e = e6;
                        str2 = strM5004m;
                        nq7Var = new nq7(e.f17620i);
                    } catch (IOException unused2) {
                        str2 = strM5004m;
                        nq7Var = new nq7(qk5Var);
                    } catch (m48 e7) {
                        e = e7;
                        str2 = strM5004m;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                    } catch (m58 e8) {
                        e = e8;
                        j2 = j;
                        rn6Var.f30828l = null;
                        rn6Var.f30829m = null;
                        rn6Var.f30830n = strM5004m;
                        rn6Var.f30831o = j2;
                        rn6Var.f30834r = 5;
                        objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                        if (objM12310b != obj) {
                            str5 = strM5004m;
                            nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                            nq7Var = nq7Var2;
                            j = j2;
                            str2 = str5;
                            if (m11638Q(j, str2)) {
                                return new nq7(sk5Var);
                            }
                            return nq7Var;
                        }
                    } catch (qa1 e9) {
                        e = e9;
                        j2 = j;
                        rn6Var.f30828l = null;
                        rn6Var.f30829m = null;
                        rn6Var.f30830n = strM5004m;
                        rn6Var.f30831o = j2;
                        rn6Var.f30834r = 4;
                        objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                        if (objM12310b != obj) {
                            str5 = strM5004m;
                            nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                            nq7Var = nq7Var2;
                            j = j2;
                            str2 = str5;
                            if (m11638Q(j, str2)) {
                                return new nq7(sk5Var);
                            }
                            return nq7Var;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        str2 = strM5004m;
                        nq7Var = new nq7(new tk5(e));
                    }
                } catch (kd0 e11) {
                    e = e11;
                    str2 = str7;
                    j = j3;
                    nq7Var = new nq7(e.f17620i);
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                } catch (IOException unused3) {
                    str2 = str7;
                    j = j3;
                    nq7Var = new nq7(qk5Var);
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                } catch (m48 e12) {
                    e = e12;
                    str2 = str7;
                    j = j3;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                } catch (m58 e13) {
                    e = e13;
                    j2 = j3;
                    strM5004m = str7;
                    rn6Var.f30828l = null;
                    rn6Var.f30829m = null;
                    rn6Var.f30830n = strM5004m;
                    rn6Var.f30831o = j2;
                    rn6Var.f30834r = 5;
                    objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                    if (objM12310b != obj) {
                        str5 = strM5004m;
                        nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                        nq7Var = nq7Var2;
                        j = j2;
                        str2 = str5;
                        if (m11638Q(j, str2)) {
                            return new nq7(sk5Var);
                        }
                        return nq7Var;
                    }
                } catch (qa1 e14) {
                    e = e14;
                    j2 = j3;
                    strM5004m = str7;
                    rn6Var.f30828l = null;
                    rn6Var.f30829m = null;
                    rn6Var.f30830n = strM5004m;
                    rn6Var.f30831o = j2;
                    rn6Var.f30834r = 4;
                    objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                    if (objM12310b != obj) {
                        str5 = strM5004m;
                        nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                        nq7Var = nq7Var2;
                        j = j2;
                        str2 = str5;
                        if (m11638Q(j, str2)) {
                            return new nq7(sk5Var);
                        }
                        return nq7Var;
                    }
                } catch (Exception e15) {
                    e = e15;
                    str2 = str7;
                    j = j3;
                    nq7Var = new nq7(new tk5(e));
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                }
                if (m11638Q(j, str2)) {
                    return new nq7(sk5Var);
                }
                return nq7Var;
            }
            long j4 = rn6Var.f30831o;
            String str8 = rn6Var.f30830n;
            String str9 = rn6Var.f30829m;
            jk4 jk4Var7 = rn6Var.f30828l;
            yy4.m12769w(objM12310b);
            strM5004m = str8;
            jk4Var4 = jk4Var7;
            jM5005n = j4;
            objM7612c = objM12310b;
            str = str9;
            qq7 qq7Var = (qq7) objM7612c;
            qo1 qo1Var = rn6Var.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (!m11638Q(jM5005n, strM5004m)) {
                return new nq7(sk5Var);
            }
            if (qq7Var instanceof pq7) {
                return new pq7(Boolean.valueOf(nv4.m7758q((zl4) ((pq7) qq7Var).f27693a, jk4Var4)));
            }
            if (!(qq7Var instanceof nq7)) {
                fr2.m3615n();
                return null;
            }
            if (!z14.m12812k(((nq7) qq7Var).f24238a, qk5Var)) {
                return qq7Var;
            }
            try {
                rn6Var.f30828l = jk4Var4;
                rn6Var.f30829m = str;
                rn6Var.f30830n = strM5004m;
                rn6Var.f30831o = jM5005n;
                rn6Var.f30834r = 2;
                Object objM11642V = m11642V(rn6Var);
                if (objM11642V != obj) {
                    jk4Var2 = jk4Var4;
                    str3 = str;
                    objM12310b = objM11642V;
                    j = jM5005n;
                    str4 = (String) objM12310b;
                    if (str4 != null) {
                        str2 = strM5004m;
                    } else {
                        rn6Var.f30828l = jk4Var2;
                        rn6Var.f30829m = null;
                        rn6Var.f30830n = strM5004m;
                        rn6Var.f30831o = j;
                        rn6Var.f30834r = 3;
                        objM12310b = xs7Var.m12310b(str4, str3, rn6Var);
                        if (objM12310b != obj) {
                            jk4Var3 = jk4Var2;
                            str2 = strM5004m;
                            jk4 jk4Var8 = (jk4) objM12310b;
                            if (jk4Var8 == null) {
                            }
                            nq7Var = new pq7(Boolean.valueOf(z));
                            if (m11638Q(j, str2)) {
                                return new nq7(sk5Var);
                            }
                            return nq7Var;
                        }
                    }
                    nq7Var = new pq7(Boolean.valueOf(z));
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                }
            } catch (kd0 e16) {
                e = e16;
                str2 = strM5004m;
                j = jM5005n;
                nq7Var = new nq7(e.f17620i);
                if (m11638Q(j, str2)) {
                    return new nq7(sk5Var);
                }
                return nq7Var;
            } catch (IOException unused4) {
                str2 = strM5004m;
                j = jM5005n;
                nq7Var = new nq7(qk5Var);
                if (m11638Q(j, str2)) {
                    return new nq7(sk5Var);
                }
                return nq7Var;
            } catch (m48 e17) {
                e = e17;
                str2 = strM5004m;
                j = jM5005n;
                message = e.getMessage();
                if (message == null) {
                    message = "Unknown serialization error";
                }
                nq7Var = new nq7(new rk5(message));
                if (m11638Q(j, str2)) {
                    return new nq7(sk5Var);
                }
                return nq7Var;
            } catch (m58 e18) {
                e = e18;
                j2 = jM5005n;
                rn6Var.f30828l = null;
                rn6Var.f30829m = null;
                rn6Var.f30830n = strM5004m;
                rn6Var.f30831o = j2;
                rn6Var.f30834r = 5;
                objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                if (objM12310b != obj) {
                    str5 = strM5004m;
                    nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                    nq7Var = nq7Var2;
                    j = j2;
                    str2 = str5;
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                }
            } catch (qa1 e19) {
                e = e19;
                j2 = jM5005n;
                rn6Var.f30828l = null;
                rn6Var.f30829m = null;
                rn6Var.f30830n = strM5004m;
                rn6Var.f30831o = j2;
                rn6Var.f30834r = 4;
                objM12310b = AbstractC0405kw.m6409a(e.f13224i, null, rn6Var);
                if (objM12310b != obj) {
                    str5 = strM5004m;
                    nq7Var2 = new nq7((InterfaceC0518ny) objM12310b);
                    nq7Var = nq7Var2;
                    j = j2;
                    str2 = str5;
                    if (m11638Q(j, str2)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                }
            } catch (Exception e20) {
                e = e20;
                str2 = strM5004m;
                j = jM5005n;
                nq7Var = new nq7(new tk5(e));
                if (m11638Q(j, str2)) {
                    return new nq7(sk5Var);
                }
                return nq7Var;
            }
            return obj;
        } catch (CancellationException e21) {
            throw e21;
        }
    }

    /* JADX INFO: renamed from: s */
    public final ArrayList m11662s(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f39070r;
        Set setEntrySet = linkedHashMap2.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj;
            if (z14.m12812k(((dn6) entry.getKey()).f6406a, str) && ((dn6) entry.getKey()).f6409d == es6.f8336k) {
                arrayList.add(obj);
            }
        }
        Iterator it = xb1.m12032L0(arrayList, new vk4((byte) 6)).iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                List listM12032L0 = xb1.m12032L0(linkedHashMap.entrySet(), new vk4((byte) 7));
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12032L0, 10));
                Iterator it2 = listM12032L0.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((j39) ((Map.Entry) it2.next()).getValue());
                }
                Set setEntrySet2 = linkedHashMap2.entrySet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : setEntrySet2) {
                    Map.Entry entry2 = (Map.Entry) obj2;
                    if (z14.m12812k(((dn6) entry2.getKey()).f6406a, str) && ((dn6) entry2.getKey()).f6409d != es6.f8336k) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    xb1.m12045Y(arrayList4, ((kx5) ((ym6) ((Map.Entry) obj3).getValue()).f42065a).f18780a);
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList4.get(i3);
                    i3++;
                    if (hashSet.add(lq4.m6950j((j39) obj4))) {
                        arrayList5.add(obj4);
                    }
                }
                return vz4.m11202p(arrayList2, arrayList5);
            }
            Map.Entry entry3 = (Map.Entry) it.next();
            dn6 dn6Var = (dn6) entry3.getKey();
            for (Object obj5 : ((kx5) ((ym6) entry3.getValue()).f42065a).f18780a) {
                int i4 = i + 1;
                if (i < 0) {
                    zl5.m13018R();
                    throw null;
                }
                linkedHashMap.put(Long.valueOf(((((long) dn6Var.f6407b) - 1) * ((long) dn6Var.f6408c)) + ((long) i)), (j39) obj5);
                i = i4;
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15341. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: t */
    public final java.lang.Object m11663t(java.lang.String r43, int r44, int r45, boolean r46, java.lang.String r47, p000.es6 r48, boolean r49, p000.nn1 r50) {
        /*
            Method dump skipped, instruction units count: 1534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11663t(java.lang.String, int, int, boolean, java.lang.String, es6, boolean, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: v */
    public final Object m11664v(String str, String str2, pn1 pn1Var) {
        tn6 tn6Var;
        ck7 ck7Var;
        if (pn1Var instanceof tn6) {
            tn6Var = (tn6) pn1Var;
            int i = tn6Var.f34425o;
            if ((i & Integer.MIN_VALUE) != 0) {
                tn6Var.f34425o = i - Integer.MIN_VALUE;
            } else {
                tn6Var = new tn6(this, pn1Var);
            }
        } else {
            tn6Var = new tn6(this, pn1Var);
        }
        tn6 tn6Var2 = tn6Var;
        Object objM5866n = tn6Var2.f34423m;
        int i2 = tn6Var2.f34425o;
        if (i2 == 0) {
            yy4.m12769w(objM5866n);
            id0 id0Var = this.f39054b;
            String strM5004m = id0Var.m5004m();
            if (strM5004m == null) {
                return new nq7(sk5.f32500i);
            }
            long jM5005n = id0Var.m5005n();
            ck7 ck7Var2 = new ck7();
            C0458mb c0458mb = new C0458mb(this, strM5004m, jM5005n, (byte) 3);
            un6 un6Var = new un6(this, str, str2, ck7Var2, null);
            tn6Var2.f34422l = ck7Var2;
            tn6Var2.f34425o = 1;
            objM5866n = jt4.m5866n(c0458mb, un6Var, tn6Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objM5866n == ap1Var) {
                return ap1Var;
            }
            ck7Var = ck7Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var = tn6Var2.f34422l;
            yy4.m12769w(objM5866n);
        }
        qq7 qq7Var = (qq7) objM5866n;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (qq7Var instanceof pq7) {
            jk4 jk4Var = (jk4) ck7Var.f4584i;
            return jk4Var != null ? new pq7(new rj6(jk4Var, (List) ((pq7) qq7Var).f27693a)) : new nq7(new rk5(jd4.m5641b(mc4.f21922v4, new Object[0])));
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public final Object m11665w(String str, String str2, pn1 pn1Var) {
        vn6 vn6Var;
        if (pn1Var instanceof vn6) {
            vn6Var = (vn6) pn1Var;
            int i = vn6Var.f37338n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vn6Var.f37338n = i - Integer.MIN_VALUE;
            } else {
                vn6Var = new vn6(this, pn1Var);
            }
        } else {
            vn6Var = new vn6(this, pn1Var);
        }
        Object objM11664v = vn6Var.f37336l;
        int i2 = vn6Var.f37338n;
        if (i2 == 0) {
            yy4.m12769w(objM11664v);
            vn6Var.f37338n = 1;
            objM11664v = m11664v(str, str2, vn6Var);
            Object obj = ap1.f1423i;
            if (objM11664v == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM11664v);
        }
        qq7 qq7Var = (qq7) objM11664v;
        if (qq7Var instanceof pq7) {
            return new pq7(((rj6) ((pq7) qq7Var).f27693a).f30647b);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public final Object m11666x(String str, nn1 nn1Var) throws Throwable {
        wn6 wn6Var;
        String str2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        qq7 nq7Var;
        if (nn1Var instanceof wn6) {
            wn6Var = (wn6) nn1Var;
            int i = wn6Var.f39001p;
            if ((i & Integer.MIN_VALUE) != 0) {
                wn6Var.f39001p = i - Integer.MIN_VALUE;
            } else {
                wn6Var = new wn6(this, nn1Var);
            }
        } else {
            wn6Var = new wn6(this, nn1Var);
        }
        Object objM11654j = wn6Var.f38999n;
        int i2 = wn6Var.f39001p;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM11654j);
                wn6Var.f38997l = str;
                xf5 xf5Var3 = this.f39062j;
                wn6Var.f38998m = xf5Var3;
                wn6Var.f39001p = 1;
                if (xf5Var3.mo11012f(wn6Var) != obj) {
                    str2 = str;
                    xf5Var = xf5Var3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = wn6Var.f38998m;
                try {
                    yy4.m12769w(objM11654j);
                    xf5Var = xf5Var2;
                    nq7Var = (qq7) objM11654j;
                    xf5Var.mo11013g(null);
                    return nq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = wn6Var.f38998m;
            str2 = wn6Var.f38997l;
            yy4.m12769w(objM11654j);
            if (!m11647b()) {
                nq7Var = new nq7(sk5.f32500i);
            } else {
                if (!nl8.m7654p0(str2)) {
                    wn6Var.f38997l = null;
                    wn6Var.f38998m = xf5Var;
                    wn6Var.f39001p = 2;
                    objM11654j = m11654j(str2, wn6Var);
                    if (objM11654j != obj) {
                        xf5Var2 = xf5Var;
                        xf5Var = xf5Var2;
                        nq7Var = (qq7) objM11654j;
                    }
                    return obj;
                }
                nq7Var = new nq7(new pk5(400, "Invalid playlist ID", null, null, 12));
            }
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0136 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0137  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c9 A[Catch: all -> 0x01f3, TryCatch #1 {all -> 0x01f3, blocks: (B:82:0x01c3, B:84:0x01c9, B:86:0x01cd, B:89:0x01ed, B:90:0x01f2), top: B:112:0x01c3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd A[Catch: all -> 0x01f3, TryCatch #1 {all -> 0x01f3, blocks: (B:82:0x01c3, B:84:0x01c9, B:86:0x01cd, B:89:0x01ed, B:90:0x01f2), top: B:112:0x01c3 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ed A[Catch: all -> 0x01f3, TryCatch #1 {all -> 0x01f3, blocks: (B:82:0x01c3, B:84:0x01c9, B:86:0x01cd, B:89:0x01ed, B:90:0x01f2), top: B:112:0x01c3 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a8, code lost:
    
        if (r3 != r12) goto L29;
     */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11667y(java.lang.String r20, int r21, int r22, java.lang.String r23, java.lang.String r24, p000.es6 r25, p000.pn1 r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wo6.m11667y(java.lang.String, int, int, java.lang.String, java.lang.String, es6, pn1):java.lang.Object");
    }
}
