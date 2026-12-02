package p000;

import android.graphics.Shader;
import android.os.Build;
import android.view.DragEvent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ni0 {

    /* JADX INFO: renamed from: E */
    public static pr3 f23846E;

    /* JADX INFO: renamed from: F */
    public static pr3 f23847F;

    /* JADX INFO: renamed from: i */
    public static ExecutorService f23848i;

    /* JADX INFO: renamed from: j */
    public static final C0856x1 f23849j = new C0856x1((byte) 0);

    /* JADX INFO: renamed from: k */
    public static final bh1 f23850k = new bh1(-338223272, false, new C0044b3((byte) 6));

    /* JADX INFO: renamed from: l */
    public static final bh1 f23851l = new bh1(1629170786, false, new C0044b3((byte) 7));

    /* JADX INFO: renamed from: m */
    public static final bh1 f23852m = new bh1(612782301, false, new C0044b3((byte) 8));

    /* JADX INFO: renamed from: n */
    public static final bh1 f23853n = new bh1(1419430456, false, new C0044b3((byte) 9));

    /* JADX INFO: renamed from: o */
    public static final bh1 f23854o = new bh1(1250831964, false, new hm0((byte) 9));

    /* JADX INFO: renamed from: p */
    public static final bh1 f23855p = new bh1(-128849821, false, new hm0((byte) 10));

    /* JADX INFO: renamed from: q */
    public static final bh1 f23856q = new bh1(-494014941, false, new hm0((byte) 11));

    /* JADX INFO: renamed from: r */
    public static final bh1 f23857r = new bh1(-1797296803, false, new hm0((byte) 12));

    /* JADX INFO: renamed from: s */
    public static final bh1 f23858s = new bh1(-1128295574, false, new C0044b3((byte) 10));

    /* JADX INFO: renamed from: t */
    public static final bh1 f23859t = new bh1(-425565427, false, new C0044b3((byte) 11));

    /* JADX INFO: renamed from: u */
    public static final bh1 f23860u = new bh1(-1192942878, false, new dh1((byte) 29));

    /* JADX INFO: renamed from: v */
    public static final bh1 f23861v = new bh1(-1369111157, false, new kh1((byte) 0));

    /* JADX INFO: renamed from: w */
    public static final bh1 f23862w = new bh1(-1944321488, false, new lh1((byte) 11));

    /* JADX INFO: renamed from: x */
    public static final bh1 f23863x = new bh1(-541972496, false, new mh1((byte) 13));

    /* JADX INFO: renamed from: y */
    public static final bh1 f23864y = new bh1(-425164865, false, new lh1((byte) 12));

    /* JADX INFO: renamed from: z */
    public static final bh1 f23865z = new bh1(-39202156, false, new lh1((byte) 27));

    /* JADX INFO: renamed from: A */
    public static final bh1 f23842A = new bh1(1582488484, false, new lh1((byte) 28));

    /* JADX INFO: renamed from: B */
    public static final bh1 f23843B = new bh1(414328099, false, new lh1((byte) 29));

    /* JADX INFO: renamed from: C */
    public static final bh1 f23844C = new bh1(-1514016380, false, new qh1((byte) 0));

    /* JADX INFO: renamed from: D */
    public static final x92 f23845D = new x92();

    /* JADX INFO: renamed from: A */
    public static int m7515A(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (true ^ z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m7516B(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = m7516B(file2) && z;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004d -> B:26:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0060 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: C */
    public static final Object m7517C(n31 n31Var, long j, pn1 pn1Var) {
        p31 p31Var;
        p31 p31Var2;
        long j2;
        n31 n31Var2;
        long j3;
        long j4;
        if (pn1Var instanceof p31) {
            p31Var = (p31) pn1Var;
            int i = p31Var.f26736p;
            if ((i & Integer.MIN_VALUE) != 0) {
                p31Var.f26736p = i - Integer.MIN_VALUE;
            } else {
                p31Var = new p31(pn1Var);
            }
        } else {
            p31Var = new p31(pn1Var);
        }
        Object obj = p31Var.f26735o;
        int i2 = p31Var.f26736p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            p31Var2 = p31Var;
            j2 = j;
            if (j > 0 || n31Var.mo1160h()) {
                return new Long(j2 - j);
            }
            t01 t01VarMo1158f = n31Var.mo1158f();
            t01VarMo1158f.getClass();
            if (((int) t01VarMo1158f.f33168k) == 0) {
                p31Var2.f26732l = n31Var;
                p31Var2.f26733m = j2;
                p31Var2.f26734n = j;
                p31Var2.f26736p = 1;
                Object objMo1159g = n31Var.mo1159g(1, p31Var2);
                ap1 ap1Var = ap1.f1423i;
                if (objMo1159g == ap1Var) {
                    return ap1Var;
                }
                n31Var2 = n31Var;
                j3 = j;
                j4 = j2;
                p31Var = p31Var2;
            }
            long jMin = Math.min(j, x11.m11766A(n31Var.mo1158f()));
            x11.m11797s(n31Var.mo1158f(), jMin);
            j -= jMin;
            if (j > 0) {
            }
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = p31Var.f26734n;
        j4 = p31Var.f26733m;
        n31Var2 = p31Var.f26732l;
        yy4.m12769w(obj);
        long j5 = j3;
        n31Var = n31Var2;
        j = j5;
        p31Var2 = p31Var;
        j2 = j4;
        long jMin2 = Math.min(j, x11.m11766A(n31Var.mo1158f()));
        x11.m11797s(n31Var.mo1158f(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return new Long(j2 - j);
    }

    /* JADX INFO: renamed from: E */
    public static final pr3 m7518E() {
        pr3 pr3Var = f23846E;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.CheckCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(12.0f, 2.0f);
        vk1VarM7216d.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        vk1VarM7216d.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
        vk1VarM7216d.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
        vk1VarM7216d.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 20.0f);
        vk1VarM7216d.m11066y(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        vk1VarM7216d.m11056J(3.59f, -8.0f, 8.0f, -8.0f);
        vk1VarM7216d.m11056J(8.0f, 3.59f, 8.0f, 8.0f);
        vk1VarM7216d.m11056J(-3.59f, 8.0f, -8.0f, 8.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(16.59f, 7.58f);
        vk1VarM7216d.m11049C(10.0f, 14.17f);
        vk1VarM7216d.m11050D(-2.59f, -2.58f);
        vk1VarM7216d.m11049C(6.0f, 13.0f);
        vk1VarM7216d.m11050D(4.0f, 4.0f);
        vk1VarM7216d.m11050D(8.0f, -8.0f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f23846E = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: F */
    public static final pr3 m7519F() {
        pr3 pr3Var = f23847F;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("AutoMirrored.Outlined.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new oz5(8.59f, 16.59f));
        arrayList.add(new nz5(13.17f, 12.0f));
        arrayList.add(new nz5(8.59f, 7.41f));
        arrayList.add(new nz5(10.0f, 6.0f));
        arrayList.add(new vz5(6.0f, 6.0f));
        arrayList.add(new vz5(-6.0f, 6.0f));
        arrayList.add(new vz5(-1.41f, -1.41f));
        arrayList.add(kz5.f18863c);
        or3.m8122d(or3Var, arrayList, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f23847F = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: G */
    public static final long m7520G(lb2 lb2Var) {
        DragEvent dragEvent = lb2Var.f19492a;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
    }

    /* JADX INFO: renamed from: H */
    public static final void m7521H(us8 us8Var, int i, int i2) {
        us8Var.f36093m = false;
        dx8 dx8Var = us8Var.f36096p;
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        us8Var.m10797c(iMin, "", iMax);
        if (dx8Var != null) {
            long jM9745r = sd5.m9745r(iMin, iMax, 0, dx8Var.f6870a);
            if (dx8.m2611d(jM9745r)) {
                us8Var.m10799f(null);
            } else {
                us8Var.m10798e(dx8.m2614g(jM9745r), dx8.m2613f(jM9745r), null);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public static final void m7522I(us8 us8Var, int i, int i2, CharSequence charSequence) {
        us8 us8Var2;
        j81 j81Var = us8Var.f36091k;
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int i3 = 0;
        int i4 = iMin;
        while (i4 < iMax && i3 < charSequence.length() && charSequence.charAt(i3) == j81Var.charAt(i4)) {
            i3++;
            i4++;
        }
        int length = charSequence.length();
        int i5 = iMax;
        while (i5 > i4 && length > i3 && charSequence.charAt(length - 1) == j81Var.charAt(i5 - 1)) {
            length--;
            i5--;
        }
        if (i4 == i5 && i3 == length) {
            us8Var.m10799f(null);
            us8Var.f36098r = null;
            us8Var2 = us8Var;
        } else {
            CharSequence charSequenceSubSequence = (i3 == 0 && length == charSequence.length()) ? charSequence : charSequence.subSequence(i3, length);
            us8Var2 = us8Var;
            us8.m10793d(us8Var2, i4, i5, charSequenceSubSequence, 0, false, 24);
        }
        int length2 = charSequence.length() + iMin;
        us8Var2.m10800g(qr4.m8900c(length2, length2));
    }

    /* JADX INFO: renamed from: J */
    public static final File m7523J(File file, byte[] bArr) throws IOException {
        File file2 = new File(file, "lane-audio-ca.pem");
        if (file2.isFile() && file2.length() == bArr.length && Arrays.equals(tu2.m10403V(file2), bArr)) {
            return file2;
        }
        File fileCreateTempFile = File.createTempFile("ca-", ".part", file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (!fileCreateTempFile.renameTo(file2)) {
                    throw new IllegalStateException("Native audio certificate installation failed");
                }
                fileCreateTempFile.delete();
                return file2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b04.m775m(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            fileCreateTempFile.delete();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:105:0x0307  */
    /* JADX WARN: Code duplicated, block: B:107:0x030f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0333  */
    /* JADX WARN: Code duplicated, block: B:112:0x0338  */
    /* JADX WARN: Code duplicated, block: B:114:0x0348  */
    /* JADX WARN: Code duplicated, block: B:117:0x035a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0367  */
    /* JADX WARN: Code duplicated, block: B:121:0x036b  */
    /* JADX WARN: Code duplicated, block: B:126:0x038d  */
    /* JADX WARN: Code duplicated, block: B:130:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x03af  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:138:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0242  */
    /* JADX WARN: Code duplicated, block: B:76:0x024a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:92:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e8  */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02c4, code lost:
    
        r6 = r3;
        r7 = r8;
        r8 = r9;
        r9 = r10;
        r10 = r11;
        r11 = r12;
        r12 = r13;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x03bf, please report this as an issue */
    /* JADX WARN: Type inference failed for: r1v17, types: [int, short] */
    /* JADX WARN: Type inference failed for: r3v14, types: [int, short] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int, short] */
    /* JADX WARN: Type inference failed for: r5v37, types: [int, short] */
    /* JADX WARN: Type inference failed for: r6v8, types: [int, short] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02ae -> B:86:0x02b4). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m7524K(p000.n31 r33, p000.l81 r34, long r35, boolean r37, boolean r38, p000.pn1 r39) throws p000.wz8, java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 998
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ni0.m7524K(n31, l81, long, boolean, boolean, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[PHI: r9 r11
  0x0057: PHI (r9v4 af8) = (r9v0 af8), (r9v6 af8) binds: [B:15:0x003d, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x0057: PHI (r11v2 boolean) = (r11v0 boolean), (r11v3 boolean) binds: [B:15:0x003d, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: L */
    public static final Object m7525L(af8 af8Var, n31 n31Var, boolean z, pn1 pn1Var) {
        r31 r31Var;
        if (pn1Var instanceof r31) {
            r31Var = (r31) pn1Var;
            int i = r31Var.f29875o;
            if ((i & Integer.MIN_VALUE) != 0) {
                r31Var.f29875o = i - Integer.MIN_VALUE;
            } else {
                r31Var = new r31(pn1Var);
            }
        } else {
            r31Var = new r31(pn1Var);
        }
        Object objMo1159g = r31Var.f29874n;
        int i2 = r31Var.f29875o;
        if (i2 == 0) {
            yy4.m12769w(objMo1159g);
            if (x11.m11766A(af8Var) < 2) {
                r31Var.f29872l = af8Var;
                r31Var.f29873m = z;
                r31Var.f29875o = 1;
                objMo1159g = n31Var.mo1159g(2, r31Var);
                Object obj = ap1.f1423i;
                if (objMo1159g == obj) {
                    return obj;
                }
            } else if (af8Var.mo285b().m9974f(1L) == 10) {
                x11.m11797s(af8Var, 2L);
                return Boolean.TRUE;
            }
            if (z) {
                return Boolean.FALSE;
            }
            x11.m11797s(af8Var, 1L);
            return Boolean.TRUE;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = r31Var.f29873m;
        af8Var = r31Var.f29872l;
        yy4.m12769w(objMo1159g);
        if (((Boolean) objMo1159g).booleanValue()) {
            if (af8Var.mo285b().m9974f(1L) == 10) {
                x11.m11797s(af8Var, 2L);
                return Boolean.TRUE;
            }
        }
        if (z) {
            return Boolean.FALSE;
        }
        x11.m11797s(af8Var, 1L);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: M */
    public static final void m7526M(af8 af8Var, l81 l81Var, bk7 bk7Var, long j) {
        if (j > 0) {
            af8Var.getClass();
            af8Var.mo284V(j);
            String strM9715A = sd5.m9715A(af8Var.mo285b(), j);
            l81Var.append(strM9715A);
            bk7Var.f2804i += (long) strM9715A.length();
        }
    }

    /* JADX INFO: renamed from: N */
    public static final ob5 m7527N() {
        return g74.f10676i;
    }

    /* JADX INFO: renamed from: O */
    public static final ob5 m7528O(ob5 ob5Var, iw5 iw5Var) {
        return ob5Var.mo6714D(new hw5(iw5Var));
    }

    /* JADX INFO: renamed from: P */
    public static final ob5 m7529P(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(new ew5(f, f, f, f));
    }

    /* JADX INFO: renamed from: Q */
    public static final ob5 m7530Q(ob5 ob5Var, float f, float f2) {
        return ob5Var.mo6714D(new ew5(f, f2, f, f2));
    }

    /* JADX INFO: renamed from: R */
    public static ob5 m7531R(ob5 ob5Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return m7530Q(ob5Var, f, f2);
    }

    /* JADX INFO: renamed from: S */
    public static final ob5 m7532S(ob5 ob5Var, float f, float f2, float f3, float f4) {
        return ob5Var.mo6714D(new ew5(f, f2, f3, f4));
    }

    /* JADX INFO: renamed from: T */
    public static ob5 m7533T(ob5 ob5Var, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return m7532S(ob5Var, f, f2, f3, f4);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009a  */
    /* JADX INFO: renamed from: U */
    public static long m7534U(int i, String str) {
        int iM7515A = m7515A(str, 0, i, false);
        Matcher matcher = rn1.f30796n.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iM7652n0 = -1;
        int i5 = -1;
        int i6 = -1;
        while (iM7515A < i) {
            int iM7515A2 = m7515A(str, iM7515A + 1, i, true);
            matcher.region(iM7515A, iM7515A2);
            if (i3 == -1 && matcher.usePattern(rn1.f30796n).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i5 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i6 = Integer.parseInt(strGroup3);
            } else if (i4 == -1 && matcher.usePattern(rn1.f30795m).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i4 = Integer.parseInt(strGroup4);
            } else if (iM7652n0 == -1) {
                Pattern pattern = rn1.f30794l;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    locale.getClass();
                    String lowerCase = strGroup5.toLowerCase(locale);
                    lowerCase.getClass();
                    String strPattern = pattern.pattern();
                    strPattern.getClass();
                    iM7652n0 = nl8.m7652n0(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i2 != -1 && matcher.usePattern(rn1.f30793k).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i2 = Integer.parseInt(strGroup6);
                }
            } else if (i2 != -1) {
            }
            iM7515A = m7515A(str, iM7515A2 + 1, i, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            fr2.m3618q("Failed requirement.");
            return 0L;
        }
        if (iM7652n0 == -1) {
            fr2.m3618q("Failed requirement.");
            return 0L;
        }
        if (1 > i4 || i4 >= 32) {
            fr2.m3618q("Failed requirement.");
            return 0L;
        }
        if (i3 < 0 || i3 >= 24) {
            fr2.m3618q("Failed requirement.");
            return 0L;
        }
        if (i5 < 0 || i5 >= 60) {
            fr2.m3618q("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            fr2.m3618q("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(wx9.f39436a);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iM7652n0 - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: V */
    public static final Comparable m7535V(n31 n31Var, int i, pn1 pn1Var) {
        s31 s31Var;
        if (pn1Var instanceof s31) {
            s31Var = (s31) pn1Var;
            int i2 = s31Var.f31513o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s31Var.f31513o = i2 - Integer.MIN_VALUE;
            } else {
                s31Var = new s31(pn1Var);
            }
        } else {
            s31Var = new s31(pn1Var);
        }
        Object objMo1159g = s31Var.f31512n;
        int i3 = s31Var.f31513o;
        if (i3 == 0) {
            yy4.m12769w(objMo1159g);
            if (!n31Var.mo1160h()) {
                s31Var.f31510l = n31Var;
                s31Var.f31511m = i;
                s31Var.f31513o = 1;
                objMo1159g = n31Var.mo1159g(i, s31Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo1159g == ap1Var) {
                    return ap1Var;
                }
            }
            return null;
        }
        if (i3 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = s31Var.f31511m;
        n31Var = s31Var.f31510l;
        yy4.m12769w(objMo1159g);
        if (((Boolean) objMo1159g).booleanValue()) {
            return new j41(ka5.m6126O(n31Var.mo1158f().peek(), i));
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    public static float m7536W(float f, l70 l70Var) {
        float fM7751j = nv4.m7751j((f - 16200.0f) * 0.001f, 0.0f, 30.5f);
        float f2 = fM7751j * 0.42f;
        float fM7751j2 = nv4.m7751j((fM7751j - 25.0f) / 3.0f, 0.0f, 1.0f);
        float f3 = 3.0f * fM7751j2;
        float f4 = (((fM7751j2 * fM7751j2) - f3) + 2.5f) * f3 * fM7751j2 * fM7751j2 * fM7751j2;
        float f5 = fM7751j - 28.0f;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        return nv4.m7751j(1.0f, 0.0f, 2.0f) * ((nv4.m7751j(1.0f, 0.0f, 2.0f) * ((m7537X(fM7751j, 22.1f, 24.5f) * 0.8f) + (m7537X(fM7751j, 18.1f, 22.1f) * 0.9f) + (m7537X(fM7751j, 15.7f, 18.1f) * 1.05f) + (m7537X(fM7751j, 10.3f, 11.75f) * 0.8f) + (m7537X(fM7751j, 4.8f, 7.4f) * 0.6f) + (m7537X(fM7751j, 0.0f, 4.8f) * 0.85f))) + (f2 - ((f4 + f5) * 0.42f)));
    }

    /* JADX INFO: renamed from: X */
    public static float m7537X(float f, float f2, float f3) {
        float fM7751j = nv4.m7751j((f - f2) / (f3 - f2), 0.0f, 1.0f);
        return ((((6.0f * fM7751j) - 15.0f) * fM7751j) + 10.0f) * fM7751j * fM7751j * fM7751j;
    }

    /* JADX INFO: renamed from: Y */
    public static byte[] m7538Y(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                fr2.m3619r(ov6.m8185m(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Z */
    public static final Object m7539Z(n31 n31Var, byte[] bArr, int i, int i2, pn1 pn1Var) {
        t31 t31Var;
        if (pn1Var instanceof t31) {
            t31Var = (t31) pn1Var;
            int i3 = t31Var.f33302q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t31Var.f33302q = i3 - Integer.MIN_VALUE;
            } else {
                t31Var = new t31(pn1Var);
            }
        } else {
            t31Var = new t31(pn1Var);
        }
        Object obj = t31Var.f33301p;
        int i4 = t31Var.f33302q;
        if (i4 == 0) {
            yy4.m12769w(obj);
            if (n31Var.mo1160h()) {
                return new Integer(-1);
            }
            if (n31Var.mo1158f().mo287r()) {
                t31Var.f33297l = n31Var;
                t31Var.f33298m = bArr;
                t31Var.f33299n = i;
                t31Var.f33300o = i2;
                t31Var.f33302q = 1;
                Object objMo1159g = n31Var.mo1159g(1, t31Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo1159g == ap1Var) {
                    return ap1Var;
                }
            }
        } else {
            if (i4 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = t31Var.f33300o;
            i = t31Var.f33299n;
            bArr = t31Var.f33298m;
            n31Var = t31Var.f33297l;
            yy4.m12769w(obj);
        }
        if (n31Var.mo1160h()) {
            return new Integer(-1);
        }
        t01 t01VarMo1158f = n31Var.mo1158f();
        t01VarMo1158f.getClass();
        bArr.getClass();
        int iM9975g = t01VarMo1158f.m9975g(bArr, i, i2 + i);
        if (iM9975g == -1) {
            iM9975g = 0;
        }
        return new Integer(iM9975g);
    }

    /* JADX INFO: renamed from: a */
    public static final void m7540a(c43 c43Var, v27 v27Var, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2;
        String strM5641b;
        String strM5641b2;
        w73Var.getClass();
        k93Var.m6067d0(1646181130);
        int i2 = i | (k93Var.m6070f(c43Var) ? 4 : 2) | (k93Var.m6070f(v27Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            String str = c43Var.f3688c;
            if (nl8.m7654p0(str)) {
                str = c43Var.f3687b;
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7530Q = m7530Q(ds7.m2498q(ob8.m7962f(lb5Var, 1.0f), false, ec4.m2880a((dl8) kk8.f18134E.getValue(), new Object[]{str}, k93Var), new tr7(0), w73Var, 9), 28.0f, 9.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            hz0.m4755M(str, c43Var.f3689d, ob8.m7970n(lb5Var, 42.0f), k93Var, 384);
            ob5 ob5VarM7533T = m7533T(new if4(1.0f, true), 14.0f, 0.0f, 0.0f, 0.0f, 14);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            pw8.m8565b(str, null, q43.f28331a, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 2, false, 1, 0, null, null, k93Var, 1597440, 25008, 239402);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 5.0f));
            long jM12c = c04.f3512a.mo6876m().m12c();
            if (v27Var != null) {
                ue9 ue9Var = v27Var.f36460a;
                if (!ue9Var.f35571c) {
                    strM5641b = jd4.m5641b(mc4.f21365Kb, new Object[0]);
                } else if (ue9Var.f35570b) {
                    strM5641b = jd4.m5641b(mc4.f21647d9, new Object[0]);
                } else {
                    Long l = ue9Var.f35573e;
                    if (l == null) {
                        strM5641b = jd4.m5641b(mc4.f21886t, new Object[0]);
                    } else {
                        long jLongValue = jM12c - l.longValue();
                        if (jLongValue < 0) {
                            jLongValue = 0;
                        }
                        long j = jLongValue / 60000;
                        if (j < 1) {
                            strM5641b2 = jd4.m5641b(mc4.f21630c7, new Object[0]);
                        } else if (j < 60) {
                            strM5641b2 = jd4.m5641b(mc4.f21799n8, Long.valueOf(j));
                        } else {
                            strM5641b2 = j < 1440 ? jd4.m5641b(mc4.f21984z6, Long.valueOf(j / 60)) : jd4.m5641b(mc4.f21223B4, Long.valueOf(j / 1440));
                        }
                        strM5641b = jd4.m5641b(mc4.f21854r, strM5641b2);
                    }
                }
            } else {
                strM5641b = jd4.m5641b(mc4.f21886t, new Object[0]);
            }
            pw8.m8565b(strM5641b, null, q43.f28332b, qu4.m8959o(11), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(17), 2, false, 1, 0, null, null, k93Var, 24576, 25008, 239466);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 7, i, c43Var, v27Var, w73Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a0 */
    public static final Object m7541a0(n31 n31Var, pn1 pn1Var) throws Throwable {
        u31 u31Var;
        t01 t01Var;
        if (pn1Var instanceof u31) {
            u31Var = (u31) pn1Var;
            int i = u31Var.f35043o;
            if ((i & Integer.MIN_VALUE) != 0) {
                u31Var.f35043o = i - Integer.MIN_VALUE;
            } else {
                u31Var = new u31(pn1Var);
            }
        } else {
            u31Var = new u31(pn1Var);
        }
        Object obj = u31Var.f35042n;
        int i2 = u31Var.f35043o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            t01Var = new t01();
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t01 t01Var2 = u31Var.f35041m;
            n31 n31Var2 = u31Var.f35040l;
            yy4.m12769w(obj);
            t01Var = t01Var2;
            n31Var = n31Var2;
        }
        while (!n31Var.mo1160h()) {
            t01Var.m9980t(n31Var.mo1158f());
            u31Var.f35040l = n31Var;
            u31Var.f35041m = t01Var;
            u31Var.f35043o = 1;
            Object objMo1159g = n31Var.mo1159g(1, u31Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo1159g == ap1Var) {
                return ap1Var;
            }
        }
        Throwable thMo1157b = n31Var.mo1157b();
        if (thMo1157b == null) {
            return t01Var;
        }
        throw thMo1157b;
    }

    /* JADX INFO: renamed from: b */
    public static final void m7542b(Object obj, y73 y73Var, k93 k93Var) {
        boolean zM6070f = k93Var.m6070f(obj);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new v92(y73Var);
            k93Var.m6083l0(objM6051Q);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static byte[] m7543b0(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[PHI: r10 r11 r12
  0x0063: PHI (r10v5 n31) = (r10v11 n31), (r10v7 n31) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r11v6 t01) = (r11v5 t01), (r11v7 t01) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r12v7 int) = (r12v6 int), (r12v8 int) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004c -> B:24:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005f -> B:23:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c0 */
    public static final java.lang.Object m7544c0(p000.ip1 r10, int r11, p000.pn1 r12) {
        /*
            boolean r0 = r12 instanceof p000.v31
            if (r0 == 0) goto L13
            r0 = r12
            v31 r0 = (p000.v31) r0
            int r1 = r0.f36494p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36494p = r1
            goto L18
        L13:
            v31 r0 = new v31
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f36493o
            int r1 = r0.f36494p
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            int r10 = r0.f36492n
            t01 r11 = r0.f36491m
            n31 r1 = r0.f36490l
            p000.yy4.m12769w(r12)
            goto L61
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r10)
            r10 = 0
            return r10
        L32:
            p000.yy4.m12769w(r12)
            t01 r12 = new t01
            r12.<init>()
            r9 = r12
            r12 = r11
            r11 = r9
        L3d:
            long r3 = r11.f33168k
            long r5 = (long) r12
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L91
            t01 r1 = r10.mo1158f()
            boolean r1 = r1.mo287r()
            if (r1 == 0) goto L63
            r0.f36490l = r10
            r0.f36491m = r11
            r0.f36492n = r12
            r0.f36494p = r2
            java.lang.Object r1 = r10.mo1159g(r2, r0)
            ap1 r3 = p000.ap1.f1423i
            if (r1 != r3) goto L5f
            return r3
        L5f:
            r1 = r10
            r10 = r12
        L61:
            r12 = r10
            r10 = r1
        L63:
            boolean r1 = r10.mo1160h()
            if (r1 != 0) goto L91
            t01 r1 = r10.mo1158f()
            long r3 = p000.x11.m11766A(r1)
            long r5 = (long) r12
            long r7 = r11.f33168k
            long r7 = r5 - r7
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 <= 0) goto L85
            t01 r1 = r10.mo1158f()
            long r3 = r11.f33168k
            long r5 = r5 - r3
            r1.m9976i(r11, r5)
            goto L3d
        L85:
            t01 r1 = r10.mo1158f()
            long r3 = r1.m9981u(r11)
            p000.z14.m12818q(r3)
            goto L3d
        L91:
            long r0 = r11.f33168k
            long r2 = (long) r12
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 < 0) goto L99
            return r11
        L99:
            java.io.EOFException r10 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r12 = p000.tc5.m10175r(r12, r0, r1)
            long r0 = r11.f33168k
            java.lang.String r11 = " available"
            java.lang.String r11 = p000.ml1.m7223k(r0, r11, r12)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ni0.m7544c0(ip1, int, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d0 */
    public static final Object m7545d0(n31 n31Var, nn1 nn1Var) {
        w31 w31Var;
        t01 t01Var;
        if (nn1Var instanceof w31) {
            w31Var = (w31) nn1Var;
            int i = w31Var.f38071o;
            if ((i & Integer.MIN_VALUE) != 0) {
                w31Var.f38071o = i - Integer.MIN_VALUE;
            } else {
                w31Var = new w31(nn1Var);
            }
        } else {
            w31Var = new w31(nn1Var);
        }
        Object obj = w31Var.f38070n;
        int i2 = w31Var.f38071o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            t01Var = new t01();
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t01 t01Var2 = w31Var.f38069m;
            n31 n31Var2 = w31Var.f38068l;
            yy4.m12769w(obj);
            t01Var = t01Var2;
            n31Var = n31Var2;
        }
        while (!n31Var.mo1160h()) {
            t01Var.m9980t(n31Var.mo1158f());
            w31Var.f38068l = n31Var;
            w31Var.f38069m = t01Var;
            w31Var.f38071o = 1;
            Object objMo1159g = n31Var.mo1159g(1, w31Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo1159g == ap1Var) {
                return ap1Var;
            }
        }
        Throwable thMo1157b = n31Var.mo1157b();
        if (thMo1157b != null) {
            throw thMo1157b;
        }
        t01Var.mo285b();
        return t01Var;
    }

    /* JADX INFO: renamed from: e0 */
    public static long m7546e0(InputStream inputStream, int i) throws IOException {
        byte[] bArrM7538Y = m7538Y(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrM7538Y[i2] & 255)) << (i2 << 3);
        }
        return j;
    }

    /* JADX INFO: renamed from: f */
    public static final void m7547f(Object obj, Object obj2, y73 y73Var, k93 k93Var) {
        boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(obj2);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new v92(y73Var);
            k93Var.m6083l0(objM6051Q);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static float[] m7548f0(float f, boolean z, l70 l70Var) {
        return new float[]{nv4.m7752k(4, 4, 6), z ? 0.0f : m7536W(f, l70Var), m7537X(f, 16200.0f, 17700.0f), z ? 0.0f : 1.0f};
    }

    /* JADX INFO: renamed from: g0 */
    public static final ob5 m7549g0(ob5 ob5Var, uy7 uy7Var, bv5 bv5Var, C0098cl c0098cl, boolean z, qw2 qw2Var, ee5 ee5Var, k01 k01Var) {
        bv5 bv5Var2 = bv5.f3294i;
        lb5 lb5Var = lb5.f19503i;
        return ob5Var.mo6714D(bv5Var == bv5Var2 ? e72.m2814h(lb5Var, nk3.f23985c) : e72.m2814h(lb5Var, nk3.f23984b)).mo6714D(new ky7(c0098cl, k01Var, qw2Var, ee5Var, bv5Var, uy7Var, z, false));
    }

    /* JADX INFO: renamed from: h */
    public static final void m7550h(Object obj, String str, Object obj2, y73 y73Var, k93 k93Var) {
        boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(str) | k93Var.m6070f(obj2);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new v92(y73Var);
            k93Var.m6083l0(objM6051Q);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (m7517C(r6, r7, r0) == r5) goto L22;
     */
    /* JADX INFO: renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m7551h0(p000.n31 r6, p000.j41 r7, p000.pn1 r8) {
        /*
            boolean r0 = r8 instanceof p000.x31
            if (r0 == 0) goto L13
            r0 = r8
            x31 r0 = (p000.x31) r0
            int r1 = r0.f39662o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39662o = r1
            goto L18
        L13:
            x31 r0 = new x31
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f39661n
            int r1 = r0.f39662o
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L39
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            p000.yy4.m12769w(r8)
            goto L62
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r2
        L31:
            j41 r7 = r0.f39660m
            n31 r6 = r0.f39659l
            p000.yy4.m12769w(r8)
            goto L4b
        L39:
            p000.yy4.m12769w(r8)
            byte[] r8 = r7.f15675i
            int r8 = r8.length
            r0.f39659l = r6
            r0.f39660m = r7
            r0.f39662o = r4
            java.lang.Comparable r8 = m7535V(r6, r8, r0)
            if (r8 == r5) goto L61
        L4b:
            boolean r8 = p000.z14.m12812k(r8, r7)
            if (r8 == 0) goto L65
            byte[] r7 = r7.f15675i
            int r7 = r7.length
            long r7 = (long) r7
            r0.f39659l = r2
            r0.f39660m = r2
            r0.f39662o = r3
            java.lang.Object r6 = m7517C(r6, r7, r0)
            if (r6 != r5) goto L62
        L61:
            return r5
        L62:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L65:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ni0.m7551h0(n31, j41, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    public static final void m7552i(Object[] objArr, y73 y73Var, k93 k93Var) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zM6066d = k93Var.m6066d(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zM6066d |= k93Var.m6070f(obj);
        }
        Object objM6051Q = k93Var.m6051Q();
        if (zM6066d || objM6051Q == ti1.f33974a) {
            k93Var.m6083l0(new v92(y73Var));
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static final se7 m7553i0(ex2 ex2Var, zo1 zo1Var, o88 o88Var, Object obj) {
        w71 w71Var;
        ex2 ex2VarMo10965f;
        u71.f35226c.getClass();
        t71 t71Var = t71.f33465a;
        dz3 dz3Var = (!(ex2Var instanceof w71) || (ex2VarMo10965f = (w71Var = (w71) ex2Var).mo10965f()) == null) ? new dz3(ex2Var, tn2.f34412i, (byte) 26) : new dz3(ex2VarMo10965f, w71Var.f38320i, (byte) 26);
        mg8 mg8VarM51e = a25.m51e(obj);
        return new se7(mg8VarM51e, e65.m2775F(zo1Var, (qo1) dz3Var.f6938k, o88Var.equals(n88.f23434a) ? cp1.f4894i : cp1.f4897l, new zs0(o88Var, (ex2) dz3Var.f6937j, mg8VarM51e, obj, (nn1) null)));
    }

    /* JADX INFO: renamed from: j */
    public static final long m7554j(float f, boolean z, boolean z2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L);
    }

    /* JADX INFO: renamed from: j0 */
    public static final ob5 m7555j0(ob5 ob5Var, f09 f09Var, C0434lo c0434lo, tu8 tu8Var, do1 do1Var) {
        return ob5Var.mo6714D(new ks8(f09Var, c0434lo, tu8Var, do1Var));
    }

    /* JADX INFO: renamed from: k */
    public static final void m7556k(m83 m83Var, k93 k93Var, Object obj) {
        qo1 qo1Var = k93Var.f17468R;
        boolean zM6070f = k93Var.m6070f(obj);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new sd4(qo1Var, m83Var);
            k93Var.m6083l0(objM6051Q);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static final Shader.TileMode m7557k0(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i == 3) {
            return Build.VERSION.SDK_INT >= 31 ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }

    /* JADX INFO: renamed from: l */
    public static final void m7558l(Object obj, Object obj2, m83 m83Var, k93 k93Var) {
        qo1 qo1Var = k93Var.f17468R;
        boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(obj2);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new sd4(qo1Var, m83Var);
            k93Var.m6083l0(objM6051Q);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v3, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: l0 */
    public static final Serializable m7559l0(n31 n31Var, pn1 pn1Var) throws Throwable {
        y31 y31Var;
        if (pn1Var instanceof y31) {
            y31Var = (y31) pn1Var;
            int i = y31Var.f41248m;
            if ((i & Integer.MIN_VALUE) != 0) {
                y31Var.f41248m = i - Integer.MIN_VALUE;
            } else {
                y31Var = new y31(pn1Var);
            }
        } else {
            y31Var = new y31(pn1Var);
        }
        Object objM7541a0 = y31Var.f41247l;
        int i2 = y31Var.f41248m;
        if (i2 == 0) {
            yy4.m12769w(objM7541a0);
            y31Var.f41248m = 1;
            objM7541a0 = m7541a0(n31Var, y31Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM7541a0 == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM7541a0);
        }
        t01 t01Var = (t01) objM7541a0;
        return ka5.m6126O(t01Var, (int) t01Var.f33168k);
    }

    /* JADX INFO: renamed from: m */
    public static final void m7560m(Object obj, Object obj2, Object obj3, m83 m83Var, k93 k93Var) {
        qo1 qo1Var = k93Var.f17468R;
        boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(obj2) | k93Var.m6070f(obj3);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new sd4(qo1Var, m83Var);
            k93Var.m6083l0(objM6051Q);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static final String m7561m0(int i) {
        if (i == 0) {
            return "0";
        }
        char[] cArr = AbstractC0021ak.f923a;
        int i2 = 0;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        return ul8.m10749M(cArr2, i2, 8);
    }

    /* JADX INFO: renamed from: n */
    public static final void m7562n(Object[] objArr, m83 m83Var, k93 k93Var) {
        qo1 qo1Var = k93Var.f17468R;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zM6066d = k93Var.m6066d(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zM6066d |= k93Var.m6070f(obj);
        }
        Object objM6051Q = k93Var.m6051Q();
        if (zM6066d || objM6051Q == ti1.f33974a) {
            k93Var.m6083l0(new sd4(qo1Var, m83Var));
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static final String m7563n0(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        float f2 = f * 10.0f;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        return String.valueOf(i / 10.0f);
    }

    /* JADX INFO: renamed from: o */
    public static iw5 m7564o(int i, float f) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        return new iw5(f, 0.0f, f, 0.0f);
    }

    /* JADX INFO: renamed from: o0 */
    public static final uj7 m7565o0(uj7 uj7Var, be4 be4Var, be4 be4Var2) {
        if (!be4Var.mo639g() || !be4Var2.mo639g()) {
            return uj7.f35798e;
        }
        return s85.m9657d(be4Var2.mo633L(C0863x8.m11930E(be4Var).mo643r(uj7Var.m10734h())), uj7Var.m10733g());
    }

    /* JADX INFO: renamed from: p */
    public static iw5 m7566p(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return new iw5(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: p0 */
    public static void m7567p0(OutputStream outputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 << 3)) & 255);
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: q */
    public static final void m7568q(w73 w73Var, k93 k93Var) {
        uu5 uu5Var = k93Var.f17463M.f35686b.f28453G;
        uu5Var.m10809N(ku5.f18600c);
        gp4.m4230I(uu5Var, 0, w73Var);
    }

    /* JADX INFO: renamed from: q0 */
    public static void m7569q0(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        m7567p0(byteArrayOutputStream, i, 2);
    }

    /* JADX INFO: renamed from: r */
    public static final void m7570r(jh4 jh4Var, Object obj, int i, Object obj2, k93 k93Var, int i2) {
        k93Var.m6067d0(1439843069);
        int i3 = (k93Var.m6070f(jh4Var) ? 4 : 2) | i2 | (k93Var.m6070f(obj) ? 32 : 16) | (k93Var.m6066d(i) ? 256 : 128) | (k93Var.m6070f(obj2) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            ((hv7) obj).mo1770b(obj2, e72.m2831y(980966366, new C0773ut(i, jh4Var, obj2), k93Var), k93Var, 48);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk(jh4Var, obj, i, obj2, i2);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m7571s(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static final se7 m7572t(mg8 mg8Var) {
        return new se7(mg8Var, null);
    }

    /* JADX INFO: renamed from: u */
    public static final float m7573u(gw5 gw5Var, ce4 ce4Var) {
        return ce4Var == ce4.f4130i ? gw5Var.mo1369c(ce4Var) : gw5Var.mo1368b(ce4Var);
    }

    /* JADX INFO: renamed from: v */
    public static final float m7574v(gw5 gw5Var, ce4 ce4Var) {
        return ce4Var == ce4.f4130i ? gw5Var.mo1368b(ce4Var) : gw5Var.mo1369c(ce4Var);
    }

    /* JADX INFO: renamed from: w */
    public static final void m7575w(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbM10176s = tc5.m10176s(j, "size=", " offset=");
            sbM10176s.append(j2);
            sbM10176s.append(" byteCount=");
            sbM10176s.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbM10176s.toString());
        }
    }

    /* JADX INFO: renamed from: x */
    public static byte[] m7576x(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        if (r1.mo1159g(r6, r13) != r8) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        if (r0 != r8) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [l41] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [l41] */
    /* JADX WARN: Type inference failed for: r2v5, types: [l41] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b9 -> B:36:0x00bb). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m7577y(p000.n31 r17, p000.l41 r18, long r19, p000.pn1 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ni0.m7577y(n31, l41, long, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: z */
    public static final zo1 m7578z(k93 k93Var) {
        return new em7(k93Var.f17468R);
    }
}
