package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: x5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0860x5 {

    /* JADX INFO: renamed from: b */
    public static final C0216fr f39736b = new C0216fr();

    /* JADX INFO: renamed from: c */
    public static final bh1 f39737c = new bh1(-798407159, false, new C0044b3((byte) 12));

    /* JADX INFO: renamed from: d */
    public static final bh1 f39738d = new bh1(-1735725295, false, new C0044b3((byte) 13));

    /* JADX INFO: renamed from: e */
    public static final bh1 f39739e = new bh1(-1755587063, false, new C0044b3((byte) 14));

    /* JADX INFO: renamed from: f */
    public static final bh1 f39740f = new bh1(-298528716, false, new C0044b3((byte) 15));

    /* JADX INFO: renamed from: g */
    public static final bh1 f39741g = new bh1(-1387074931, false, new kh1((byte) 8));

    /* JADX INFO: renamed from: h */
    public static final bh1 f39742h = new bh1(1665810773, false, new lh1((byte) 13));

    /* JADX INFO: renamed from: i */
    public static final bh1 f39743i = new bh1(466526616, false, new ph1((byte) 12));

    /* JADX INFO: renamed from: j */
    public static final C0958zt f39744j = new C0958zt((byte) 14);

    /* JADX INFO: renamed from: k */
    public static final StackTraceElement[] f39745k = new StackTraceElement[0];

    /* JADX INFO: renamed from: l */
    public static final uj7 f39746l = new uj7(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f39747a;

    public /* synthetic */ C0860x5(byte b) {
        this.f39747a = b;
    }

    /* JADX INFO: renamed from: B */
    public static void m11833B(p80 p80Var) {
        if (p80.f26934i == null) {
            p80.f26934i = new p80();
            o80 o80Var = new o80("Okio Watchdog");
            o80Var.setDaemon(true);
            o80Var.start();
        }
        long jNanoTime = System.nanoTime();
        long j = p80Var.f23057c;
        boolean z = p80Var.f23055a;
        if (j != 0) {
            if (z) {
                p80Var.f26941g = Math.min(j, p80Var.mo2738c() - jNanoTime) + jNanoTime;
            } else {
                p80Var.f26941g = jNanoTime + j;
            }
        } else {
            if (!z) {
                throw new AssertionError();
            }
            p80Var.f26941g = p80Var.mo2738c();
        }
        tf1 tf1Var = p80.f26933h;
        int i = tf1Var.f33880j + 1;
        tf1Var.f33880j = i;
        p80[] p80VarArr = (p80[]) tf1Var.f33881k;
        if (i == p80VarArr.length) {
            p80[] p80VarArr2 = new p80[i << 1];
            r00.m9118w(0, 0, 14, p80VarArr, p80VarArr2);
            tf1Var.f33881k = p80VarArr2;
        }
        tf1Var.m10283m(i, p80Var);
        if (p80Var.f26940f == 1) {
            p80.f26936k.signal();
        }
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m11834C(h38 h38Var) {
        im5 im5VarM4366d = h38Var.m4366d();
        xe5 xe5Var = h38Var.f12124d.f3627i;
        return (im5VarM4366d != null ? im5VarM4366d.m5184s1() : false) || xe5Var.m12112c(l38.f19087q) || xe5Var.m12112c(l38.f19086p);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:9:0x001b->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[SYNTHETIC] */
    /* JADX INFO: renamed from: D */
    public static final boolean m11835D(h38 h38Var) {
        if (!m11834C(h38Var)) {
            c38 c38Var = h38Var.f12124d;
            if (c38Var.f3629k) {
                return true;
            }
            xe5 xe5Var = c38Var.f3627i;
            Object[] objArr = xe5Var.f40201b;
            Object[] objArr2 = xe5Var.f40202c;
            long[] jArr = xe5Var.f40200a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                if (((n38) obj).f23184c) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public static final void m11836E(ak9 ak9Var, te4 te4Var) {
        long jMo636P = ((yy3) te4Var.f33828N.f13141d).mo636P(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jMo636P >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jMo636P & 4294967295L)));
        ak9Var.layout(iRound, iRound2, ak9Var.getMeasuredWidth() + iRound, ak9Var.getMeasuredHeight() + iRound2);
    }

    /* JADX INFO: renamed from: F */
    public static final ob5 m11837F(ob5 ob5Var, Object obj) {
        return ob5Var.mo6714D(new fe4(obj));
    }

    /* JADX INFO: renamed from: G */
    public static int m11838G(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        bf2.m1141l(tc5.m10167j(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    /* JADX INFO: renamed from: H */
    public static Comparable m11839H(gb2 gb2Var, Comparable comparable) {
        return gb2Var.compareTo(comparable) <= 0 ? gb2Var : comparable;
    }

    /* JADX INFO: renamed from: I */
    public static final qo1 m11840I(zo1 zo1Var, qo1 qo1Var) {
        qo1 qo1VarM11866t = m11866t(zo1Var.mo672f(), qo1Var, true);
        f22 f22Var = p92.f26968a;
        return (qo1VarM11866t == f22Var || qo1VarM11866t.mo89O(fv7.f10078I) != null) ? qo1VarM11866t : qo1VarM11866t.mo88J(f22Var);
    }

    /* JADX INFO: renamed from: J */
    public static Object m11841J(w73 w73Var, pn1 pn1Var) {
        return e65.m2782O(tn2.f34412i, new C0905yd(w73Var, null, (byte) 20), pn1Var);
    }

    /* JADX INFO: renamed from: K */
    public static final long m11842K(long j) {
        boolean zM9262h = re2.m9262h(j);
        if (zM9262h) {
            return re2.m9258d(re2.m9263i(j, C0823w5.m11360W(999999L, ve2.NANOSECONDS)));
        }
        if (!zM9262h) {
            return 0L;
        }
        fr2.m3615n();
        return 0L;
    }

    /* JADX INFO: renamed from: L */
    public static final ob5 m11843L(ob5 ob5Var, boolean z, ee5 ee5Var, g37 g37Var, boolean z2, tr7 tr7Var, y73 y73Var) {
        ob5 ob5VarMo6714D;
        if (g37Var != null) {
            ob5VarMo6714D = new tz8(z, ee5Var, g37Var, false, z2, tr7Var, y73Var);
        } else if (g37Var == null) {
            ob5VarMo6714D = new tz8(z, ee5Var, null, false, z2, tr7Var, y73Var);
        } else {
            lb5 lb5Var = lb5.f19503i;
            ob5VarMo6714D = ee5Var != null ? kx3.m6415a(lb5Var, ee5Var, g37Var).mo6714D(new tz8(z, ee5Var, null, false, z2, tr7Var, y73Var)) : C0863x8.m11976w(lb5Var, new h28(g37Var, z, z2, tr7Var, y73Var, (byte) 1));
        }
        return ob5Var.mo6714D(ob5VarMo6714D);
    }

    /* JADX INFO: renamed from: M */
    public static ob5 m11844M(ob5 ob5Var, boolean z, boolean z2, tr7 tr7Var, y73 y73Var) {
        return ob5Var.mo6714D(new tz8(z, null, null, true, z2, tr7Var, y73Var));
    }

    /* JADX INFO: renamed from: N */
    public static final String m11845N(byte b) {
        if (b == 1) {
            return "quotation mark '\"'";
        }
        if (b == 2) {
            return "string escape sequence '\\'";
        }
        if (b == 4) {
            return "comma ','";
        }
        if (b == 5) {
            return "colon ':'";
        }
        if (b == 6) {
            return "start of the object '{'";
        }
        if (b == 7) {
            return "end of the object '}'";
        }
        if (b == 8) {
            return "start of the array '['";
        }
        if (b == 9) {
            return "end of the array ']'";
        }
        if (b == 10) {
            return "end of the input";
        }
        return b == 127 ? "invalid token" : "valid token";
    }

    /* JADX INFO: renamed from: O */
    public static final wb9 m11846O(nn1 nn1Var, qo1 qo1Var, Object obj) {
        wb9 wb9Var = null;
        if ((nn1Var instanceof bp1) && qo1Var.mo89O(w61.f38281l) != null) {
            bp1 bp1VarMo1232e = (bp1) nn1Var;
            while (!(bp1VarMo1232e instanceof k92) && (bp1VarMo1232e = bp1VarMo1232e.mo1232e()) != null) {
                if (bp1VarMo1232e instanceof wb9) {
                    wb9Var = (wb9) bp1VarMo1232e;
                    break;
                }
            }
            if (wb9Var != null) {
                wb9Var.m11456w0(qo1Var, obj);
            }
        }
        return wb9Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[Catch: all -> 0x00cd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:41:0x00c2, B:28:0x0070, B:31:0x0086, B:33:0x008d, B:38:0x00a9, B:43:0x00c7), top: B:56:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0086 A[Catch: all -> 0x00cd, TRY_ENTER, TryCatch #2 {all -> 0x00cd, blocks: (B:41:0x00c2, B:28:0x0070, B:31:0x0086, B:33:0x008d, B:38:0x00a9, B:43:0x00c7), top: B:56:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:41:0x00c2, B:28:0x0070, B:31:0x0086, B:33:0x008d, B:38:0x00a9, B:43:0x00c7), top: B:56:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[Catch: all -> 0x00cd, TRY_ENTER, TryCatch #2 {all -> 0x00cd, blocks: (B:41:0x00c2, B:28:0x0070, B:31:0x0086, B:33:0x008d, B:38:0x00a9, B:43:0x00c7), top: B:56:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:41:0x00c2, B:28:0x0070, B:31:0x0086, B:33:0x008d, B:38:0x00a9, B:43:0x00c7), top: B:56:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bf, code lost:
    
        if (r0.mo37c(r5) == r7) goto L40;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00bf -> B:56:0x00c2). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m11847P(p000.C0287ho r9, p000.C0483n r10, p000.m41 r11, p000.C0434lo r12, p000.C0520o r13, p000.pn1 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0860x5.m11847P(ho, n, m41, lo, o, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: a */
    public static C0255gt m11848a(float f, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new C0255gt(kg3.f17821B, Float.valueOf(f), new C0292ht(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public static final void m11849b(boolean z, ob5 ob5Var, boolean z2, b91 b91Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        b91 b91Var2;
        int i2;
        b91 b91VarM6358l;
        ob5 ob5Var3;
        k93Var.m6067d0(-1406741137);
        int i3 = i | (k93Var.m6072g(z) ? 4 : 2) | 384 | (k93Var.m6072g(z2) ? 2048 : 1024) | 204800;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                i2 = i3 & (-57345);
                b91VarM6358l = ko3.m6358l(k93Var);
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-57345);
                ob5Var3 = ob5Var;
                b91VarM6358l = b91Var;
            }
            k93Var.m6091q();
            float fFloor = (float) Math.floor(((e42) k93Var.m6078j(oj1.f25525h)).mo859r0(2.0f));
            vz8 vz8Var = z ? vz8.f37858i : vz8.f37859j;
            k93Var.m6065c0(2066206735);
            k93Var.m6090p(false);
            m11854g(vz8Var, null, new vl8(fFloor, 0.0f, 2, 0, null, 26), new vl8(fFloor, 0.0f, 0, 0, null, 30), ob5Var3, z2, b91VarM6358l, k93Var, ((i2 << 6) & 458752) | 12612096);
            ob5Var2 = ob5Var3;
            b91Var2 = b91VarM6358l;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            b91Var2 = b91Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gm0(z, ob5Var2, z2, b91Var2, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x017e  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:130:0x0205  */
    /* JADX WARN: Code duplicated, block: B:139:0x0225  */
    /* JADX WARN: Code duplicated, block: B:142:0x0239 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x023e  */
    /* JADX WARN: Code duplicated, block: B:147:0x025c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0261  */
    /* JADX WARN: Code duplicated, block: B:156:0x027a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x027c  */
    /* JADX WARN: Code duplicated, block: B:160:0x029d  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:165:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:171:0x02df  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:175:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:177:0x0304  */
    /* JADX WARN: Code duplicated, block: B:179:0x0307  */
    /* JADX WARN: Code duplicated, block: B:181:0x030a  */
    /* JADX WARN: Code duplicated, block: B:183:0x030e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0311  */
    /* JADX WARN: Code duplicated, block: B:185:0x0314  */
    /* JADX WARN: Code duplicated, block: B:187:0x031a  */
    /* JADX WARN: Code duplicated, block: B:189:0x031d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0320  */
    /* JADX WARN: Code duplicated, block: B:192:0x0323  */
    /* JADX WARN: Code duplicated, block: B:194:0x0327  */
    /* JADX WARN: Code duplicated, block: B:195:0x032a  */
    /* JADX WARN: Code duplicated, block: B:197:0x032e  */
    /* JADX WARN: Code duplicated, block: B:198:0x034f  */
    /* JADX WARN: Code duplicated, block: B:200:0x0365  */
    /* JADX WARN: Code duplicated, block: B:202:0x036b  */
    /* JADX WARN: Code duplicated, block: B:204:0x036e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0371  */
    /* JADX WARN: Code duplicated, block: B:208:0x0375  */
    /* JADX WARN: Code duplicated, block: B:209:0x0378  */
    /* JADX WARN: Code duplicated, block: B:210:0x037b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0381  */
    /* JADX WARN: Code duplicated, block: B:214:0x0384  */
    /* JADX WARN: Code duplicated, block: B:216:0x0387  */
    /* JADX WARN: Code duplicated, block: B:217:0x038a  */
    /* JADX WARN: Code duplicated, block: B:219:0x038e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0391  */
    /* JADX WARN: Code duplicated, block: B:222:0x0395  */
    /* JADX WARN: Code duplicated, block: B:223:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:226:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:231:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:234:0x0414  */
    /* JADX WARN: Code duplicated, block: B:239:0x0421  */
    /* JADX WARN: Code duplicated, block: B:242:0x042b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x0430  */
    /* JADX WARN: Code duplicated, block: B:88:0x0138  */
    /* JADX WARN: Code duplicated, block: B:91:0x0158  */
    /* JADX WARN: Code duplicated, block: B:93:0x015b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0162  */
    /* JADX WARN: Code duplicated, block: B:99:0x0166  */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011b, code lost:
    
        if (r13 == 2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x015c, code lost:
    
        if (r10 != 2) goto L95;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m11850c(boolean r27, p000.vz8 r28, p000.ob5 r29, p000.b91 r30, p000.vl8 r31, p000.vl8 r32, p000.k93 r33, int r34) {
        /*
            Method dump skipped, instruction units count: 1119
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0860x5.m11850c(boolean, vz8, ob5, b91, vl8, vl8, k93, int):void");
    }

    /* JADX INFO: renamed from: d */
    public static final void m11851d(final ua3 ua3Var, final w73 w73Var, final w73 w73Var2, k93 k93Var, final int i) {
        int i2;
        w73 w73Var3;
        ua3 ua3Var2;
        w73 w73Var4;
        hj7 hj7VarM6095u;
        m83 m83Var;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(38240904);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(ua3Var) : k93Var.m6074h(ua3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            w73Var3 = w73Var2;
            i2 |= k93Var.m6074h(w73Var3) ? 256 : 128;
        } else {
            w73Var3 = w73Var2;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            if (ua3Var == null) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                final w73 w73Var5 = w73Var3;
                m83Var = new m83() { // from class: ra3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i3 = i;
                        w73 w73Var6 = w73Var5;
                        w73 w73Var7 = w73Var;
                        ua3 ua3Var3 = ua3Var;
                        k93 k93Var2 = (k93) obj;
                        ((Integer) obj2).intValue();
                        int i4 = i3 | 1;
                        switch (b2) {
                            case 0:
                                C0860x5.m11851d(ua3Var3, w73Var7, w73Var6, k93Var2, i15.m4828F(i4));
                                break;
                            default:
                                C0860x5.m11851d(ua3Var3, w73Var7, w73Var6, k93Var2, i15.m4828F(i4));
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                ua3Var2 = ua3Var;
                w73Var4 = w73Var;
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                Object obj = ti1.f33974a;
                if (zM6070f || objM6051Q == obj) {
                    objM6051Q = ov6.m8183k(z02.class, qx7VarM1626a, null, null, k93Var);
                }
                z02 z02Var = (z02) objM6051Q;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == obj) {
                    objM6051Q2 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var);
                }
                id0 id0Var = (id0) objM6051Q2;
                qx7 qx7VarM1626a3 = c84.m1626a(k93Var);
                boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a3);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q3 == obj) {
                    objM6051Q3 = ov6.m8183k(ig9.class, qx7VarM1626a3, null, null, k93Var);
                }
                ig9 ig9Var = (ig9) objM6051Q3;
                Object objM6051Q4 = k93Var.m6051Q();
                if (objM6051Q4 == obj) {
                    objM6051Q4 = ni0.m7578z(k93Var);
                    k93Var.m6083l0(objM6051Q4);
                }
                zo1 zo1Var = (zo1) objM6051Q4;
                boolean zM6070f4 = k93Var.m6070f(z02Var) | k93Var.m6070f(id0Var) | k93Var.m6070f(ig9Var) | k93Var.m6070f(zo1Var);
                Object objM6051Q5 = k93Var.m6051Q();
                if (zM6070f4 || objM6051Q5 == obj) {
                    objM6051Q5 = new ya3(zo1Var, z02Var, id0Var.f14322p, new C0887xw(ig9Var, null, (byte) 3));
                    k93Var.m6083l0(objM6051Q5);
                }
                ya3 ya3Var = (ya3) objM6051Q5;
                boolean zM6074h = k93Var.m6074h(ya3Var) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(ua3Var2)));
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6074h || objM6051Q6 == obj) {
                    objM6051Q6 = new sa3(ya3Var, ua3Var2, (byte) 0);
                    k93Var.m6083l0(objM6051Q6);
                }
                ni0.m7547f(ya3Var, ua3Var2, (y73) objM6051Q6, k93Var);
                boolean zM6074h2 = k93Var.m6074h(ya3Var);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q7 == obj) {
                    objM6051Q7 = new s11(ya3Var, (byte) 23);
                    k93Var.m6083l0(objM6051Q7);
                }
                ni0.m7542b(ya3Var, (y73) objM6051Q7, k93Var);
                za3 za3Var = (za3) fy5.m3832u(ya3Var.f41604f, k93Var, 0).getValue();
                if (za3Var == null) {
                    k93Var.m6065c0(1069182958);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1069182959);
                    boolean zM6074h3 = k93Var.m6074h(ya3Var);
                    Object objM6051Q8 = k93Var.m6051Q();
                    if (zM6074h3 || objM6051Q8 == obj) {
                        objM6051Q8 = new e03(0, ya3Var, ya3.class, "retryPricing", "retryPricing()V", 0, (byte) 27);
                        k93Var.m6083l0(objM6051Q8);
                    }
                    w73 w73Var6 = (w73) ((x83) objM6051Q8);
                    boolean zM6074h4 = k93Var.m6074h(ya3Var) | ((i2 & 112) == 32);
                    Object objM6051Q9 = k93Var.m6051Q();
                    if (zM6074h4 || objM6051Q9 == obj) {
                        objM6051Q9 = new ee1(ya3Var, w73Var4, (byte) 18);
                        k93Var.m6083l0(objM6051Q9);
                    }
                    xa3.m12009i(za3Var, w73Var2, w73Var6, (w73) objM6051Q9, k93Var, 8 | ((i2 >> 3) & 112));
                    k93Var.m6090p(false);
                }
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        ua3Var2 = ua3Var;
        w73Var4 = w73Var;
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            final ua3 ua3Var3 = ua3Var2;
            final w73 w73Var7 = w73Var4;
            m83Var = new m83() { // from class: ra3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i3 = i;
                    w73 w73Var8 = w73Var2;
                    w73 w73Var9 = w73Var7;
                    ua3 ua3Var4 = ua3Var3;
                    k93 k93Var2 = (k93) obj2;
                    ((Integer) obj3).intValue();
                    int i4 = i3 | 1;
                    switch (b3) {
                        case 0:
                            C0860x5.m11851d(ua3Var4, w73Var9, w73Var8, k93Var2, i15.m4828F(i4));
                            break;
                        default:
                            C0860x5.m11851d(ua3Var4, w73Var9, w73Var8, k93Var2, i15.m4828F(i4));
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11852e(int i, int i2, w73 w73Var, k93 k93Var, boolean z) {
        int i3;
        w73Var.getClass();
        k93Var.m6067d0(1272056161);
        int i4 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (k93Var.m6072g(z) ? 32 : 16);
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            if (i5 != 0) {
                z = true;
            }
            b04.m763a(((i3 >> 3) & 14) | ((i3 << 3) & 112), 0, w73Var, k93Var, z);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new xs3(i, i2, w73Var, z);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m11853f(Object obj, int i, uh4 uh4Var, bh1 bh1Var, k93 k93Var, int i2) {
        k93Var.m6067d0(872548579);
        int i3 = (k93Var.m6074h(obj) ? 4 : 2) | i2 | (k93Var.m6066d(i) ? 32 : 16) | (k93Var.m6074h(uh4Var) ? 256 : 128);
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(uh4Var);
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (zM6070f || objM6051Q == obj2) {
                objM6051Q = new th4(obj, uh4Var);
                k93Var.m6083l0(objM6051Q);
            }
            th4 th4Var = (th4) objM6051Q;
            th4Var.f33951c = i;
            ky5 ky5Var = th4Var.f33955g;
            cb7 cb7Var = z26.f42764a;
            th4 th4Var2 = (th4) k93Var.m6078j(cb7Var);
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                if (th4Var2 != ((th4) ky5Var.getValue())) {
                    ky5Var.setValue(th4Var2);
                    if (th4Var.f33952d > 0) {
                        th4 th4Var3 = th4Var.f33953e;
                        if (th4Var3 != null) {
                            th4Var3.m10306b();
                        }
                        if (th4Var2 != null) {
                            th4Var2.m10305a();
                        } else {
                            th4Var2 = null;
                        }
                        th4Var.f33953e = th4Var2;
                    }
                }
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                boolean zM6070f2 = k93Var.m6070f(th4Var);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == obj2) {
                    objM6051Q2 = new mi3(th4Var, (byte) 21);
                    k93Var.m6083l0(objM6051Q2);
                }
                ni0.m7542b(th4Var, (y73) objM6051Q2, k93Var);
                yb4.m12572b(cb7Var.mo1659a(th4Var), bh1Var, k93Var, 56);
            } catch (Throwable th) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                throw th;
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk(obj, i, uh4Var, bh1Var, i2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m11854g(vz8 vz8Var, w73 w73Var, vl8 vl8Var, vl8 vl8Var2, ob5 ob5Var, boolean z, b91 b91Var, k93 k93Var, int i) {
        int i2;
        ob5 p89Var;
        ob5 ob5Var2;
        k93Var.m6067d0(-406243761);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(vz8Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var.m6070f(vl8Var) : k93Var.m6074h(vl8Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? k93Var.m6070f(vl8Var2) : k93Var.m6074h(vl8Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6072g(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6070f(b91Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var.m6070f(null) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (4793491 & i3) != 4793490)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            sr7 sr7VarM8924a = qr7.m8924a(4, e91.f7343f / 2.0f);
            lb5 lb5Var = lb5.f19503i;
            if (w73Var != null) {
                tr7 tr7Var = new tr7(1);
                if (sr7VarM8924a != null) {
                    p89Var = new p89(vz8Var, null, sr7VarM8924a, z, tr7Var, w73Var);
                } else {
                    p89Var = sr7VarM8924a == null ? new p89(vz8Var, null, null, z, tr7Var, w73Var) : C0863x8.m11976w(lb5Var, new ea1(sr7VarM8924a, vz8Var, z, tr7Var, w73Var));
                }
                ik3 ik3Var = e14.f7015a;
                ob5Var2 = va5.f36806i;
            } else {
                p89Var = lb5Var;
                ob5Var2 = p89Var;
            }
            ob5 ob5VarMo6714D = ob5Var.mo6714D(ob5Var2).mo6714D(p89Var).mo6714D(ni0.m7529P(lb5Var, 2.0f));
            int i4 = ((i3 >> 15) & 14) | ((i3 << 3) & 112) | ((i3 >> 9) & 7168) | 32768;
            int i5 = i3 << 6;
            m11850c(z, vz8Var, ob5VarMo6714D, b91Var, vl8Var, vl8Var2, k93Var, i4 | (57344 & i5) | 262144 | (i5 & 458752));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new c91(vz8Var, w73Var, vl8Var, vl8Var2, ob5Var, z, b91Var, i);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m11855h(StringBuilder sb, Class cls) {
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            sb.append("V");
            return;
        }
        if (cls.equals(Integer.TYPE)) {
            sb.append("I");
            return;
        }
        if (cls.equals(Long.TYPE)) {
            sb.append("J");
            return;
        }
        if (cls.equals(Short.TYPE)) {
            sb.append("S");
            return;
        }
        if (cls.equals(Byte.TYPE)) {
            sb.append("B");
            return;
        }
        if (cls.equals(Boolean.TYPE)) {
            sb.append("Z");
            return;
        }
        if (cls.equals(Character.TYPE)) {
            sb.append("C");
            return;
        }
        if (cls.equals(Float.TYPE)) {
            sb.append("F");
            return;
        }
        if (cls.equals(Double.TYPE)) {
            sb.append("D");
            return;
        }
        sb.append("L");
        String strReplace = cls.getName().replace('.', '/');
        strReplace.getClass();
        sb.append((CharSequence) strReplace);
        sb.append(";");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public static final void m11856i(pn1 pn1Var) {
        i32 i32Var;
        if (pn1Var instanceof i32) {
            i32Var = (i32) pn1Var;
            int i = i32Var.f13684m;
            if ((i & Integer.MIN_VALUE) != 0) {
                i32Var.f13684m = i - Integer.MIN_VALUE;
            } else {
                i32Var = new i32(pn1Var);
            }
        } else {
            i32Var = new i32(pn1Var);
        }
        Object obj = i32Var.f13683l;
        int i2 = i32Var.f13684m;
        if (i2 == 0) {
            yy4.m12769w(obj);
            i32Var.f13684m = 1;
            t61 t61Var = new t61(1, iz1.m5335C(i32Var));
            t61Var.m10088v();
            if (t61Var.m10086t() == ap1.f1423i) {
                return;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            yy4.m12769w(obj);
        }
        fr2.m3617p();
    }

    /* JADX INFO: renamed from: j */
    public static p80 m11857j() throws InterruptedException {
        tf1 tf1Var = p80.f26933h;
        p80 p80Var = ((p80[]) tf1Var.f33881k)[1];
        if (p80Var == null) {
            long jNanoTime = System.nanoTime();
            p80.f26936k.await(p80.f26937l, TimeUnit.MILLISECONDS);
            if (((p80[]) tf1Var.f33881k)[1] != null || System.nanoTime() - jNanoTime < p80.f26938m) {
                return null;
            }
            return p80.f26934i;
        }
        long jNanoTime2 = p80Var.f26941g - System.nanoTime();
        if (jNanoTime2 > 0) {
            p80.f26936k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        tf1Var.m10293x(p80Var);
        p80Var.f26939e = (byte) 2;
        return p80Var;
    }

    /* JADX INFO: renamed from: l */
    public static final byte m11858l(char c) {
        if (c < '~') {
            return s81.f31773b[c];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: m */
    public static final ef5 m11859m(ee5 ee5Var, k93 k93Var, int i) {
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = i15.m4847q(Boolean.FALSE);
            k93Var.m6083l0(objM6051Q);
        }
        ef5 ef5Var = (ef5) objM6051Q;
        boolean z = (((i & 14) ^ 6) > 4 && k93Var.m6070f(ee5Var)) || (i & 6) == 4;
        Object objM6051Q2 = k93Var.m6051Q();
        if (z || objM6051Q2 == c0769up) {
            objM6051Q2 = new pb2(ee5Var, ef5Var, null, (byte) 2);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7556k((m83) objM6051Q2, k93Var, ee5Var);
        return ef5Var;
    }

    /* JADX INFO: renamed from: n */
    public static byte[] m11860n(ArrayDeque arrayDeque, int i) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: o */
    public static int m11861o(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
    
        if (r2 == 1.0d) goto L14;
     */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m11862p(android.graphics.drawable.Drawable r16, android.graphics.Bitmap.Config r17, p000.hb8 r18, p000.dx7 r19, p000.hb8 r20, boolean r21) {
        /*
            r0 = r16
            r1 = r18
            r4 = r19
            r5 = r20
            boolean r2 = r0 instanceof android.graphics.drawable.BitmapDrawable
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r10 = 32
            if (r2 == 0) goto L5b
            r2 = r0
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            android.graphics.Bitmap r11 = r2.getBitmap()
            android.graphics.Bitmap$Config r2 = r11.getConfig()
            if (r17 == 0) goto L29
            boolean r3 = p000.C0823w5.m11387z(r17)
            if (r3 != 0) goto L29
            r3 = r17
            goto L2b
        L29:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
        L2b:
            if (r2 != r3) goto L5b
            if (r21 != 0) goto L5a
            int r2 = r11.getWidth()
            int r3 = r11.getHeight()
            long r2 = p000.hz0.m4775g0(r2, r3, r1, r4, r5)
            long r6 = r2 >> r10
            int r6 = (int) r6
            long r2 = r2 & r8
            int r2 = (int) r2
            r5 = r2
            int r2 = r11.getWidth()
            int r3 = r11.getHeight()
            r7 = r6
            r6 = r4
            r4 = r7
            r7 = r20
            double r2 = p000.hz0.m4776h0(r2, r3, r4, r5, r6, r7)
            r4 = r6
            r5 = r7
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L5b
        L5a:
            return r11
        L5b:
            android.graphics.drawable.Drawable r6 = r0.mutate()
            int r0 = p000.qh9.m8717b(r6)
            r2 = 512(0x200, float:7.175E-43)
            if (r0 > 0) goto L68
            r0 = r2
        L68:
            int r3 = p000.qh9.m8716a(r6)
            if (r3 <= 0) goto L6f
            r2 = r3
        L6f:
            long r11 = p000.hz0.m4775g0(r0, r2, r1, r4, r5)
            long r13 = r11 >> r10
            int r1 = (int) r13
            long r11 = r11 & r8
            int r3 = (int) r11
            r15 = r2
            r2 = r1
            r1 = r15
            double r2 = p000.hz0.m4776h0(r0, r1, r2, r3, r4, r5)
            double r4 = (double) r0
            double r4 = r4 * r2
            int r0 = p000.j15.m5434B(r4)
            double r4 = (double) r1
            double r2 = r2 * r4
            int r1 = p000.j15.m5434B(r2)
            if (r17 == 0) goto L96
            boolean r2 = p000.C0823w5.m11387z(r17)
            if (r2 != 0) goto L96
            r2 = r17
            goto L98
        L96:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L98:
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            android.graphics.Rect r3 = r6.getBounds()
            int r4 = r3.left
            int r5 = r3.top
            int r7 = r3.right
            int r3 = r3.bottom
            r8 = 0
            r6.setBounds(r8, r8, r0, r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r2)
            r6.draw(r0)
            r6.setBounds(r4, r5, r7, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0860x5.m11862p(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, hb8, dx7, hb8, boolean):android.graphics.Bitmap");
    }

    /* JADX INFO: renamed from: q */
    public static C0255gt m11863q(C0255gt c0255gt, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = ((Number) c0255gt.f11763j.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f2 = ((C0292ht) c0255gt.f11764k).f13289a;
        }
        return new C0255gt(c0255gt.f11762i, Float.valueOf(f), new C0292ht(f2), c0255gt.f11765l, c0255gt.f11766m, c0255gt.f11767n);
    }

    /* JADX INFO: renamed from: r */
    public static Bitmap m11864r(byte[] bArr, int i, int i2) throws IOException {
        BitmapFactory.Options options;
        if (i2 != -1) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int iMax = Math.max(options.outWidth, options.outHeight); iMax > i2; iMax /= 2) {
                options.inSampleSize <<= 1;
            }
        } else {
            options = null;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (bitmapDecodeByteArray == null) {
            throw new ty5("Could not decode image data", new IllegalStateException(), 1);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            gs2 gs2Var = new gs2(byteArrayInputStream);
            byteArrayInputStream.close();
            int iM4277k = gs2Var.m4277k();
            if (iM4277k == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(iM4277k);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static final Object m11865s(long j, nn1 nn1Var) {
        if (j > 0) {
            t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
            t61Var.m10088v();
            if (j < Long.MAX_VALUE) {
                m11871y(t61Var.f33424m).mo3039H(j, t61Var);
            }
            Object objM10086t = t61Var.m10086t();
            if (objM10086t == ap1.f1423i) {
                return objM10086t;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: t */
    public static final qo1 m11866t(qo1 qo1Var, qo1 qo1Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) qo1Var.mo90y(new qh1((byte) 11), bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) qo1Var2.mo90y(new qh1((byte) 11), bool)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return qo1Var.mo88J(qo1Var2);
        }
        qh1 qh1Var = new qh1((byte) 12);
        tn2 tn2Var = tn2.f34412i;
        qo1 qo1Var3 = (qo1) qo1Var.mo90y(qh1Var, tn2Var);
        Object objMo90y = qo1Var2;
        if (zBooleanValue2) {
            objMo90y = qo1Var2.mo90y(new qh1((byte) 13), tn2Var);
        }
        return qo1Var3.mo88J((qo1) objMo90y);
    }

    /* JADX INFO: renamed from: u */
    public static final ce5 m11867u(k38 k38Var, y73 y73Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            h38 h38VarM6008a = k38Var.m6008a();
            te4 te4Var = h38VarM6008a.f12123c;
            if (!te4Var.m10214L() || !te4Var.m10213K()) {
                ce5 ce5Var = o04.f24623a;
                ce5Var.getClass();
                return ce5Var;
            }
            uj7 uj7VarM4369g = h38VarM6008a.m4369g();
            ce5 ce5Var2 = new ce5(48);
            b0a b0aVar = new b0a((byte) 22);
            b0aVar.m815x(hz0.m4792z0(uj7VarM4369g));
            m11870x(y73Var, ce5Var2, h38VarM6008a, h38VarM6008a, new b0a((byte) 22), b0aVar);
            return ce5Var2;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m11868v(y73 y73Var, ce5 ce5Var, h38 h38Var, h38 h38Var2, b0a b0aVar, b0a b0aVar2) {
        b0a b0aVar3 = b0aVar;
        Region region = (Region) b0aVar3.f1944i;
        b0a b0aVar4 = b0aVar2;
        Region region2 = (Region) b0aVar4.f1944i;
        te4 te4Var = h38Var2.f12123c;
        te4 te4Var2 = h38Var2.f12123c;
        if (!te4Var.m10214L() || !te4Var2.m10213K() || region2.isEmpty()) {
            if (h38Var2.m4375n()) {
                m11869w(ce5Var, h38Var, h38Var2);
                return;
            }
            return;
        }
        uj7 uj7VarM4374m = h38Var2.m4374m();
        if (uj7VarM4374m.m10736j()) {
            j32 j32VarM4368f = h38Var2.m4368f();
            if (j32VarM4368f == null) {
                yy3 yy3Var = (yy3) te4Var2.f33828N.f13141d;
                uj7VarM4374m = C0863x8.m11930E(yy3Var).mo635N(yy3Var, false);
            } else {
                nb5 nb5Var = ((nb5) j32VarM4368f).f23501i;
                Object objM12116g = h38Var2.f12124d.f3627i.m12116g(b38.f2016b);
                if (objM12116g == null) {
                    objM12116g = null;
                }
                uj7VarM4374m = tt4.m10394t(nb5Var, objM12116g != null, false);
            }
        }
        t04 t04VarM4792z0 = hz0.m4792z0(uj7VarM4374m);
        b0aVar3.m815x(t04VarM4792z0);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i = h38Var2.f12126f;
            h38 h38Var3 = h38Var;
            if (i == h38Var3.f12126f) {
                i = -1;
            }
            Rect bounds = region.getBounds();
            j38 j38Var = new j38(h38Var2, new t04(bounds.left, bounds.top, bounds.right, bounds.bottom));
            ce5 ce5Var2 = ce5Var;
            ce5Var2.m1685i(i, j38Var);
            List listM4371i = h38Var2.m4371i((4 & 1) != 0 ? !h38Var2.f12122b : false, (4 & 2) == 0);
            int size = listM4371i.size() - 1;
            while (-1 < size) {
                if (!((Boolean) y73Var.mo37c(listM4371i.get(size))).booleanValue()) {
                    m11868v(y73Var, ce5Var2, h38Var3, (h38) listM4371i.get(size), b0aVar3, b0aVar4);
                }
                size--;
                ce5Var2 = ce5Var;
                h38Var3 = h38Var;
                b0aVar3 = b0aVar;
                b0aVar4 = b0aVar2;
            }
            if (m11835D(h38Var2)) {
                region2.op(t04VarM4792z0.f33180a, t04VarM4792z0.f33181b, t04VarM4792z0.f33182c, t04VarM4792z0.f33183d, Region.Op.DIFFERENCE);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m11869w(ce5 ce5Var, h38 h38Var, h38 h38Var2) {
        te4 te4Var;
        h38 h38VarM4373l = h38Var2.m4373l();
        uj7 uj7VarM4369g = (h38VarM4373l == null || (te4Var = h38VarM4373l.f12123c) == null || !te4Var.m10214L()) ? f39746l : h38VarM4373l.m4369g();
        int i = h38Var2.f12126f;
        if (i == h38Var.f12126f) {
            i = -1;
        }
        ce5Var.m1685i(i, new j38(h38Var2, hz0.m4792z0(uj7VarM4369g)));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:73:0x016b  */
    /* JADX WARN: Code duplicated, block: B:95:0x017c A[SYNTHETIC] */
    /* JADX INFO: renamed from: x */
    public static final void m11870x(y73 y73Var, ce5 ce5Var, h38 h38Var, h38 h38Var2, b0a b0aVar, b0a b0aVar2) {
        int size;
        boolean z;
        uj7 uj7VarM10394t;
        y73 y73Var2 = y73Var;
        ce5 ce5Var2 = ce5Var;
        int i = h38Var.f12126f;
        Region region = (Region) b0aVar.f1944i;
        b0a b0aVar3 = b0aVar2;
        Region region2 = (Region) b0aVar3.f1944i;
        te4 te4Var = h38Var2.f12123c;
        c38 c38Var = h38Var2.f12124d;
        te4 te4Var2 = h38Var2.f12123c;
        int i2 = h38Var2.f12126f;
        boolean z2 = (te4Var.m10214L() && te4Var2.m10213K()) ? false : true;
        if (!region2.isEmpty() || i2 == i) {
            if (!z2 || h38Var2.m4375n()) {
                t04 t04VarM4792z0 = hz0.m4792z0(h38Var2.m4374m());
                b0aVar.m815x(t04VarM4792z0);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (h38Var2.m4375n()) {
                        m11869w(ce5Var, h38Var, h38Var2);
                        return;
                    } else {
                        if (i2 == -1) {
                            Rect bounds = region.getBounds();
                            ce5Var2.m1685i(i2, new j38(h38Var2, new t04(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                ce5Var2.m1685i(i2, new j38(h38Var2, new t04(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listM4371i = h38Var2.m4371i((4 & 1) != 0 ? !h38Var2.f12122b : false, (4 & 2) == 0);
                if (c38Var.f3629k) {
                    h38 h38VarM4373l = h38Var2.m4373l();
                    while (true) {
                        if (h38VarM4373l == null) {
                            h38VarM4373l = null;
                            break;
                        }
                        xe5 xe5Var = h38VarM4373l.f12124d.f3627i;
                        if (xe5Var.m12112c(l38.f19093w) || xe5Var.m12112c(l38.f19092v)) {
                            break;
                        } else {
                            h38VarM4373l = h38VarM4373l.m4373l();
                        }
                    }
                    if (h38VarM4373l == null) {
                        z = false;
                    } else {
                        im5 im5VarM4366d = h38Var2.m4366d();
                        if (im5VarM4366d == null) {
                            im5VarM4366d = null;
                        } else {
                            if (!im5VarM4366d.mo5175j1().f23514v) {
                                im5VarM4366d = null;
                            }
                            if (im5VarM4366d == null) {
                                im5VarM4366d = null;
                            }
                        }
                        im5 im5VarM4366d2 = h38VarM4373l.m4366d();
                        if (im5VarM4366d2 == null) {
                            im5VarM4366d2 = null;
                        } else {
                            if (!im5VarM4366d2.mo5175j1().f23514v) {
                                im5VarM4366d2 = null;
                            }
                            if (im5VarM4366d2 == null) {
                                im5VarM4366d2 = null;
                            }
                        }
                        if (im5VarM4366d == null || im5VarM4366d2 == null) {
                            z = false;
                        } else {
                            uj7 uj7VarMo635N = im5VarM4366d2.mo635N(im5VarM4366d, false);
                            z = !uj7VarMo635N.equals(uj7VarMo635N.m10735i(s85.m9657d(0L, x11.m11778O(im5VarM4366d2.f19045k))));
                        }
                    }
                    if (z) {
                        b0a b0aVar4 = new b0a((byte) 22);
                        j32 j32VarM4368f = h38Var2.m4368f();
                        if (j32VarM4368f == null) {
                            yy3 yy3Var = (yy3) te4Var2.f33828N.f13141d;
                            uj7VarM10394t = C0863x8.m11930E(yy3Var).mo635N(yy3Var, false);
                        } else {
                            nb5 nb5Var = ((nb5) j32VarM4368f).f23501i;
                            Object objM12116g = c38Var.f3627i.m12116g(b38.f2016b);
                            uj7VarM10394t = tt4.m10394t(nb5Var, (objM12116g == null ? null : objM12116g) != null, false);
                        }
                        b0aVar4.m815x(hz0.m4792z0(uj7VarM10394t));
                        int size2 = listM4371i.size() - 1;
                        while (-1 < size2) {
                            if (!((Boolean) y73Var2.mo37c(listM4371i.get(size2))).booleanValue()) {
                                m11868v(y73Var2, ce5Var2, h38Var, (h38) listM4371i.get(size2), new b0a((byte) 22), b0aVar4);
                            }
                            size2--;
                            ce5Var2 = ce5Var;
                        }
                    } else {
                        size = listM4371i.size() - 1;
                        while (-1 < size) {
                            if (!((Boolean) y73Var2.mo37c(listM4371i.get(size))).booleanValue()) {
                                m11870x(y73Var2, ce5Var, h38Var, (h38) listM4371i.get(size), b0aVar, b0aVar3);
                            }
                            size--;
                            y73Var2 = y73Var;
                            b0aVar3 = b0aVar2;
                        }
                    }
                } else {
                    size = listM4371i.size() - 1;
                    while (-1 < size) {
                        if (!((Boolean) y73Var2.mo37c(listM4371i.get(size))).booleanValue()) {
                            m11870x(y73Var2, ce5Var, h38Var, (h38) listM4371i.get(size), b0aVar, b0aVar3);
                        }
                        size--;
                        y73Var2 = y73Var;
                        b0aVar3 = b0aVar2;
                    }
                }
                if (m11835D(h38Var2)) {
                    region2.op(t04VarM4792z0.f33180a, t04VarM4792z0.f33181b, t04VarM4792z0.f33182c, t04VarM4792z0.f33183d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static final h32 m11871y(qo1 qo1Var) {
        oo1 oo1VarMo89O = qo1Var.mo89O(fv7.f10078I);
        h32 h32Var = oo1VarMo89O instanceof h32 ? (h32) oo1VarMo89O : null;
        return h32Var == null ? l02.f18883a : h32Var;
    }

    /* JADX INFO: renamed from: z */
    public static final Object m11872z(o15 o15Var) {
        Object objMo31y = o15Var.mo31y();
        ge4 ge4Var = objMo31y instanceof ge4 ? (ge4) objMo31y : null;
        if (ge4Var != null) {
            return ge4Var.f10965w;
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final void m11873A(ku7 ku7Var, Object obj) {
        String str;
        ku7Var.getClass();
        if (obj == null) {
            return;
        }
        switch (this.f39747a) {
            case 0:
                str = "UPDATE `activity_checkpoint` SET `ownerKey` = ?,`payload` = ? WHERE `ownerKey` = ?";
                break;
            case 1:
                str = "UPDATE `library_overview` SET `owner` = ?,`likedTracksCount` = ? WHERE `owner` = ?";
                break;
            case 2:
                str = "UPDATE `library_overview_item` SET `owner` = ?,`position` = ?,`payload` = ? WHERE `owner` = ? AND `position` = ?";
                break;
            case 3:
                str = "UPDATE `offline_track_metadata` SET `owner` = ?,`platform` = ?,`songId` = ?,`payload` = ? WHERE `owner` = ? AND `platform` = ? AND `songId` = ?";
                break;
            case 4:
                str = "UPDATE `personal_wave_session` SET `ownerKey` = ?,`sourceId` = ?,`timezone` = ?,`mode` = ?,`requestId` = ?,`expiresAt` = ?,`createdAt` = ?,`payload` = ?,`currentIndex` = ?,`positionMs` = ?,`durationMs` = ?,`ended` = ? WHERE `ownerKey` = ? AND `sourceId` = ? AND `timezone` = ? AND `mode` = ?";
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                str = "UPDATE `playback_session` SET `ownerKey` = ?,`queueId` = ?,`payload` = ?,`currentIndex` = ?,`positionMs` = ?,`durationMs` = ?,`ended` = ? WHERE `ownerKey` = ?";
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "UPDATE `playlist_download_manifest` SET `owner` = ?,`platform` = ?,`playlistId` = ?,`payload` = ?,`collectionType` = ?,`albumPayload` = ? WHERE `owner` = ? AND `collectionType` = ? AND `platform` = ? AND `playlistId` = ?";
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "UPDATE `playlist_download_track` SET `owner` = ?,`collectionPlatform` = ?,`playlistId` = ?,`platform` = ?,`songId` = ?,`position` = ?,`payload` = ?,`collectionType` = ? WHERE `owner` = ? AND `collectionType` = ? AND `collectionPlatform` = ? AND `playlistId` = ? AND `platform` = ? AND `songId` = ?";
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                str = "UPDATE `playlist_metadata` SET `userId` = ?,`playlistId` = ?,`payload` = ? WHERE `userId` = ? AND `playlistId` = ?";
                break;
            case 9:
                str = "UPDATE `track_metadata` SET `userId` = ?,`platform` = ?,`songId` = ?,`payload` = ? WHERE `userId` = ? AND `platform` = ? AND `songId` = ?";
                break;
            default:
                str = "UPDATE `playlist_track_page` SET `userId` = ?,`playlistId` = ?,`page` = ?,`pageSize` = ?,`responsePage` = ?,`responsePageSize` = ?,`totalItems` = ?,`totalPages` = ?,`itemCount` = ? WHERE `userId` = ? AND `playlistId` = ? AND `page` = ? AND `pageSize` = ?";
                break;
        }
        qu7 qu7VarMo2194W = ku7Var.mo2194W(str);
        try {
            m11874k(qu7VarMo2194W, obj);
            qu7VarMo2194W.mo2568U();
            kf2.m6232l(qu7VarMo2194W, null);
            qu7 qu7VarMo2194W2 = ku7Var.mo2194W("SELECT changes()");
            try {
                qu7VarMo2194W2.mo2568U();
                qu7VarMo2194W2.getLong(0);
                kf2.m6232l(qu7VarMo2194W2, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kf2.m6232l(qu7VarMo2194W2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                kf2.m6232l(qu7VarMo2194W, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11874k(qu7 qu7Var, Object obj) {
        switch (this.f39747a) {
            case 0:
                C0452m5 c0452m5 = (C0452m5) obj;
                qu7Var.getClass();
                c0452m5.getClass();
                String str = c0452m5.f20863a;
                qu7Var.mo2572x(1, str);
                qu7Var.mo2572x(2, c0452m5.f20864b);
                qu7Var.mo2572x(3, str);
                break;
            case 1:
                rl4 rl4Var = (rl4) obj;
                qu7Var.getClass();
                rl4Var.getClass();
                String str2 = rl4Var.f30699a;
                qu7Var.mo2572x(1, str2);
                qu7Var.mo2569d(2, rl4Var.f30700b);
                qu7Var.mo2572x(3, str2);
                break;
            case 2:
                vl4 vl4Var = (vl4) obj;
                qu7Var.getClass();
                vl4Var.getClass();
                String str3 = vl4Var.f37245a;
                qu7Var.mo2572x(1, str3);
                long j = vl4Var.f37246b;
                qu7Var.mo2569d(2, j);
                qu7Var.mo2572x(3, vl4Var.f37247c);
                qu7Var.mo2572x(4, str3);
                qu7Var.mo2569d(5, j);
                break;
            case 3:
                lq5 lq5Var = (lq5) obj;
                qu7Var.getClass();
                lq5Var.getClass();
                String str4 = lq5Var.f20236a;
                qu7Var.mo2572x(1, str4);
                String str5 = lq5Var.f20237b;
                qu7Var.mo2572x(2, str5);
                String str6 = lq5Var.f20238c;
                qu7Var.mo2572x(3, str6);
                qu7Var.mo2572x(4, lq5Var.f20239d);
                qu7Var.mo2572x(5, str4);
                qu7Var.mo2572x(6, str5);
                qu7Var.mo2572x(7, str6);
                break;
            case 4:
                s26 s26Var = (s26) obj;
                qu7Var.getClass();
                s26Var.getClass();
                String str7 = s26Var.f31463a;
                qu7Var.mo2572x(1, str7);
                String str8 = s26Var.f31464b;
                qu7Var.mo2572x(2, str8);
                String str9 = s26Var.f31465c;
                qu7Var.mo2572x(3, str9);
                String str10 = s26Var.f31466d;
                qu7Var.mo2572x(4, str10);
                qu7Var.mo2572x(5, s26Var.f31467e);
                Long l = s26Var.f31468f;
                if (l == null) {
                    qu7Var.mo2571q();
                } else {
                    qu7Var.mo2569d(6, l.longValue());
                }
                qu7Var.mo2569d(7, s26Var.f31469g);
                qu7Var.mo2572x(8, s26Var.f31470h);
                qu7Var.mo2569d(9, s26Var.f31471i);
                qu7Var.mo2569d(10, s26Var.f31472j);
                qu7Var.mo2569d(11, s26Var.f31473k);
                qu7Var.mo2569d(12, s26Var.f31474l ? 1L : 0L);
                qu7Var.mo2572x(13, str7);
                qu7Var.mo2572x(14, str8);
                qu7Var.mo2572x(15, str9);
                qu7Var.mo2572x(16, str10);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                aa6 aa6Var = (aa6) obj;
                qu7Var.getClass();
                aa6Var.getClass();
                String str11 = aa6Var.f429a;
                qu7Var.mo2572x(1, str11);
                qu7Var.mo2572x(2, aa6Var.f430b);
                qu7Var.mo2572x(3, aa6Var.f431c);
                qu7Var.mo2569d(4, aa6Var.f432d);
                qu7Var.mo2569d(5, aa6Var.f433e);
                qu7Var.mo2569d(6, aa6Var.f434f);
                qu7Var.mo2569d(7, aa6Var.f435g ? 1L : 0L);
                qu7Var.mo2572x(8, str11);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                gj6 gj6Var = (gj6) obj;
                qu7Var.getClass();
                gj6Var.getClass();
                String str12 = gj6Var.f11209a;
                qu7Var.mo2572x(1, str12);
                String str13 = gj6Var.f11210b;
                qu7Var.mo2572x(2, str13);
                String str14 = gj6Var.f11211c;
                qu7Var.mo2572x(3, str14);
                qu7Var.mo2572x(4, gj6Var.f11212d);
                String str15 = gj6Var.f11213e;
                qu7Var.mo2572x(5, str15);
                String str16 = gj6Var.f11214f;
                if (str16 == null) {
                    qu7Var.mo2571q();
                } else {
                    qu7Var.mo2572x(6, str16);
                }
                qu7Var.mo2572x(7, str12);
                qu7Var.mo2572x(8, str15);
                qu7Var.mo2572x(9, str13);
                qu7Var.mo2572x(10, str14);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                sj6 sj6Var = (sj6) obj;
                qu7Var.getClass();
                sj6Var.getClass();
                String str17 = sj6Var.f32473a;
                qu7Var.mo2572x(1, str17);
                String str18 = sj6Var.f32474b;
                qu7Var.mo2572x(2, str18);
                String str19 = sj6Var.f32475c;
                qu7Var.mo2572x(3, str19);
                String str20 = sj6Var.f32476d;
                qu7Var.mo2572x(4, str20);
                String str21 = sj6Var.f32477e;
                qu7Var.mo2572x(5, str21);
                qu7Var.mo2569d(6, sj6Var.f32478f);
                qu7Var.mo2572x(7, sj6Var.f32479g);
                String str22 = sj6Var.f32480h;
                qu7Var.mo2572x(8, str22);
                qu7Var.mo2572x(9, str17);
                qu7Var.mo2572x(10, str22);
                qu7Var.mo2572x(11, str18);
                qu7Var.mo2572x(12, str19);
                qu7Var.mo2572x(13, str20);
                qu7Var.mo2572x(14, str21);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                kl6 kl6Var = (kl6) obj;
                qu7Var.getClass();
                kl6Var.getClass();
                String str23 = kl6Var.f18247a;
                qu7Var.mo2572x(1, str23);
                String str24 = kl6Var.f18248b;
                qu7Var.mo2572x(2, str24);
                qu7Var.mo2572x(3, kl6Var.f18249c);
                qu7Var.mo2572x(4, str23);
                qu7Var.mo2572x(5, str24);
                break;
            case 9:
                q49 q49Var = (q49) obj;
                qu7Var.getClass();
                q49Var.getClass();
                String str25 = q49Var.f28344a;
                qu7Var.mo2572x(1, str25);
                String str26 = q49Var.f28345b;
                qu7Var.mo2572x(2, str26);
                String str27 = q49Var.f28346c;
                qu7Var.mo2572x(3, str27);
                qu7Var.mo2572x(4, q49Var.f28347d);
                qu7Var.mo2572x(5, str25);
                qu7Var.mo2572x(6, str26);
                qu7Var.mo2572x(7, str27);
                break;
            default:
                as6 as6Var = (as6) obj;
                qu7Var.getClass();
                as6Var.getClass();
                String str28 = as6Var.f1594a;
                qu7Var.mo2572x(1, str28);
                String str29 = as6Var.f1595b;
                qu7Var.mo2572x(2, str29);
                long j2 = as6Var.f1596c;
                qu7Var.mo2569d(3, j2);
                long j3 = as6Var.f1597d;
                qu7Var.mo2569d(4, j3);
                qu7Var.mo2569d(5, as6Var.f1598e);
                qu7Var.mo2569d(6, as6Var.f1599f);
                qu7Var.mo2569d(7, as6Var.f1600g);
                qu7Var.mo2569d(8, as6Var.f1601h);
                qu7Var.mo2569d(9, as6Var.f1602i);
                qu7Var.mo2572x(10, str28);
                qu7Var.mo2572x(11, str29);
                qu7Var.mo2569d(12, j2);
                qu7Var.mo2569d(13, j3);
                break;
        }
    }
}
