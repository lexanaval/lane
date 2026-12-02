package p000;

import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v15 {

    /* JADX INFO: renamed from: a */
    public static pr3 f36404a;

    /* JADX INFO: renamed from: A */
    public static final String m10869A(String str) {
        String string;
        if (str != null && (string = nl8.m7639L0(str).toString()) != null) {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!nl8.m7654p0(lowerCase)) {
                return lowerCase;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static final ArrayList m10870B(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!nl8.m7654p0(((j39) obj).f15651a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public static final float m10871C(float f, float f2, float f3) {
        float fM7751j = nv4.m7751j((f3 - f) / (f2 - f), 0.0f, 1.0f);
        return tc5.m10159b(fM7751j, 2.0f, 3.0f, fM7751j * fM7751j);
    }

    /* JADX INFO: renamed from: D */
    public static String m10872D(af8 af8Var, Charset charset, int i) {
        if ((i & 1) != 0) {
            charset = z81.f43002a;
        }
        af8Var.getClass();
        charset.getClass();
        return charset.equals(z81.f43002a) ? sd5.m9720F(af8Var) : dz0.m2637Q(charset.newDecoder(), af8Var);
    }

    /* JADX INFO: renamed from: E */
    public static final ob5 m10873E(ob5 ob5Var, dd3 dd3Var, w73 w73Var) {
        ob5Var.getClass();
        dd3Var.getClass();
        w73Var.getClass();
        return ld0.m6766s(ob5Var, new xw7(w73Var, dd3Var, (byte) 14));
    }

    /* JADX INFO: renamed from: F */
    public static final jg8 m10874F(y73 y73Var, k93 k93Var) {
        y73Var.getClass();
        float fMo859r0 = ((e42) k93Var.m6078j(oj1.f25525h)).mo859r0(144.0f);
        boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6064c(fMo859r0);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = ae8.m271b(new C0353ji(y73Var, fMo859r0, (byte) 1));
            k93Var.m6083l0(objM6051Q);
        }
        float fFloatValue = ((Number) ((jg8) objM6051Q).getValue()).floatValue();
        EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var.m6078j(qc4.f28609c);
        enumC0218ft.getClass();
        float f = enumC0218ft.f9957i;
        return AbstractC0622qr.m8873b(fFloatValue, new tf8(1.0f, 160.0f / (f * f), Float.valueOf(0.001f)), "header-scroll-opacity", k93Var, 3072, 20);
    }

    /* JADX INFO: renamed from: G */
    public static final ob5 m10875G(ob5 ob5Var, float f) {
        return f == 0.0f ? ob5Var : z14.m12789C(ob5Var, 0.0f, 0.0f, 0.0f, f, null, 1048319);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public static final Object m10876H(uy7 uy7Var, float f, pn1 pn1Var) {
        ay7 ay7Var;
        zj7 zj7Var;
        if (pn1Var instanceof ay7) {
            ay7Var = (ay7) pn1Var;
            int i = ay7Var.f1848n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ay7Var.f1848n = i - Integer.MIN_VALUE;
            } else {
                ay7Var = new ay7(pn1Var);
            }
        } else {
            ay7Var = new ay7(pn1Var);
        }
        Object obj = ay7Var.f1847m;
        int i2 = ay7Var.f1848n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            zj7 zj7Var2 = new zj7();
            m83 by7Var = new by7(zj7Var2, f, null);
            ay7Var.f1846l = zj7Var2;
            ay7Var.f1848n = 1;
            Object objMo2591b = uy7Var.mo2591b(nf5.f23753i, by7Var, ay7Var);
            Object obj2 = ap1.f1423i;
            if (objMo2591b == obj2) {
                return obj2;
            }
            zj7Var = zj7Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7Var = ay7Var.f1846l;
            yy4.m12769w(obj);
        }
        return new Float(zj7Var.f43474i);
    }

    /* JADX INFO: renamed from: I */
    public static final ox5 m10877I(Object obj, Object obj2) {
        return new ox5(obj, obj2);
    }

    /* JADX INFO: renamed from: J */
    public static final Rect m10878J(t04 t04Var) {
        return new Rect(t04Var.f33180a, t04Var.f33181b, t04Var.f33182c, t04Var.f33183d);
    }

    /* JADX INFO: renamed from: K */
    public static final RectF m10879K(uj7 uj7Var) {
        return new RectF(uj7Var.f35799a, uj7Var.f35800b, uj7Var.f35801c, uj7Var.f35802d);
    }

    /* JADX INFO: renamed from: L */
    public static final byte[] m10880L(String str, Charset charset) throws CharacterCodingException {
        str.getClass();
        charset.getClass();
        Charset charset2 = z81.f43002a;
        if (!charset.equals(charset2)) {
            return jo7.m5815v(charset.newEncoder(), str, 0, str.length());
        }
        int length = str.length();
        C0823w5.m11377m(0, length, str.length());
        CharsetEncoder charsetEncoderNewEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, 0, length));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            bArrArray.getClass();
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                bArrArray2.getClass();
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: M */
    public static final uj7 m10881M(RectF rectF) {
        return new uj7(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: N */
    public static final d99 m10882N(long j) {
        float fM1010h;
        float f;
        float fM1009g;
        float fMax = Math.max(bc1.m1010h(j), Math.max(bc1.m1009g(j), bc1.m1007e(j)));
        float fMin = fMax - Math.min(bc1.m1010h(j), Math.min(bc1.m1009g(j), bc1.m1007e(j)));
        if (fMin == 0.0f) {
            fM1009g = 0.0f;
        } else if (fMax == bc1.m1010h(j)) {
            fM1009g = ((bc1.m1009g(j) - bc1.m1007e(j)) / fMin) % 6.0f;
        } else {
            if (fMax == bc1.m1009g(j)) {
                fM1010h = (bc1.m1007e(j) - bc1.m1010h(j)) / fMin;
                f = 2.0f;
            } else {
                fM1010h = (bc1.m1010h(j) - bc1.m1009g(j)) / fMin;
                f = 4.0f;
            }
            fM1009g = fM1010h + f;
        }
        float f2 = fM1009g * 60.0f;
        if (f2 < 0.0f) {
            f2 += 360.0f;
        }
        return new d99(Float.valueOf(f2), Float.valueOf(fMax != 0.0f ? fMin / fMax : 0.0f), Float.valueOf(fMax));
    }

    /* JADX INFO: renamed from: O */
    public static final na4 m10883O(na4 na4Var, float f, float f2, float f3) {
        float fM7453a = na4Var.m7453a();
        float f4 = na4Var.f23481c;
        float fM10871C = (m10871C(0.001f, 0.012f, fM7453a) * (f2 * ((float) Math.tanh((f3 * fM7453a) / f2)))) / Math.max(fM7453a, 1.0E-9f);
        int i = 0;
        while (true) {
            float f5 = na4Var.f23480b;
            if (i >= 8) {
                return new na4(f, f5 * fM10871C, f4 * fM10871C);
            }
            na4 na4Var2 = new na4(f, f5 * fM10871C, f4 * fM10871C);
            float[] fArrM10914y = m10914y(na4Var2);
            for (int i2 = 0; i2 < 3; i2++) {
                if (fArrM10914y[i2] < 0.0f) {
                    fM10871C *= 0.88f;
                    i++;
                }
            }
            return na4Var2;
        }
    }

    /* JADX INFO: renamed from: P */
    public static final String m10884P(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21317H8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21945wc, new Object[0]);
        }
        if (uk5Var instanceof pk5) {
            return zl5.m13005E(401, 403).contains(Integer.valueOf(((pk5) uk5Var).f27406i)) ? jd4.m5641b(mc4.f21652de, new Object[0]) : jd4.m5641b(mc4.f21875s4, new Object[0]);
        }
        return jd4.m5641b(mc4.f21875s4, new Object[0]);
    }

    /* JADX INFO: renamed from: Q */
    public static final qq7 m10885Q(qq7 qq7Var, int i) {
        return (!(qq7Var instanceof pq7) || ((kx5) ((pq7) qq7Var).f27693a).f18782c == i) ? qq7Var : new nq7(new rk5("Unexpected playlist search page"));
    }

    /* JADX INFO: renamed from: R */
    public static final String m10886R(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21362K8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21246Cc, new Object[0]);
        }
        if (uk5Var instanceof pk5) {
            int i = ((pk5) uk5Var).f27406i;
            if (i != 403) {
                return i != 404 ? jd4.m5641b(mc4.f21760l1, new Object[0]) : jd4.m5641b(mc4.f21803nc, new Object[0]);
            }
            return jd4.m5641b(mc4.f21707h9, new Object[0]);
        }
        if ((uk5Var instanceof rk5) || (uk5Var instanceof tk5)) {
            return jd4.m5641b(mc4.f21760l1, new Object[0]);
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: S */
    public static void m10887S(t01 t01Var, String str) {
        char cCharAt;
        long j;
        long j2;
        int length = str.length();
        Charset charset = z81.f43002a;
        str.getClass();
        charset.getClass();
        String string = str.toString();
        string.getClass();
        e65.m2791o(string.length(), 0L, length);
        int i = 0;
        while (i < length) {
            char cCharAt2 = string.charAt(i);
            if (cCharAt2 < 128) {
                w18 w18VarM9982w = t01Var.m9982w(1);
                byte[] bArr = w18VarM9982w.f37964a;
                int i2 = -i;
                int iMin = Math.min(length, w18VarM9982w.m11234a() + i);
                int i3 = i + 1;
                bArr[w18VarM9982w.f37966c + i + i2] = (byte) cCharAt2;
                while (true) {
                    i = i3;
                    if (i >= iMin || (cCharAt = string.charAt(i)) >= 128) {
                        break;
                    }
                    i3 = i + 1;
                    bArr[w18VarM9982w.f37966c + i + i2] = (byte) cCharAt;
                }
                int i4 = i2 + i;
                if (i4 == 1) {
                    w18VarM9982w.f37966c += i4;
                    t01Var.f33168k += (long) i4;
                } else {
                    if (i4 < 0 || i4 > w18VarM9982w.m11234a()) {
                        StringBuilder sbM10175r = tc5.m10175r(i4, "Invalid number of bytes written: ", ". Should be in 0..");
                        sbM10175r.append(w18VarM9982w.m11234a());
                        throw new IllegalStateException(sbM10175r.toString().toString());
                    }
                    if (i4 != 0) {
                        w18VarM9982w.f37966c += i4;
                        t01Var.f33168k += (long) i4;
                    } else if (w18VarM9982w.m11235b() == 0) {
                        t01Var.m9978l();
                    }
                }
            } else {
                if (cCharAt2 < 2048) {
                    w18 w18VarM9982w2 = t01Var.m9982w(2);
                    byte[] bArr2 = w18VarM9982w2.f37964a;
                    int i5 = w18VarM9982w2.f37966c;
                    bArr2[i5] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i5 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    w18VarM9982w2.f37966c = i5 + 2;
                    j = t01Var.f33168k;
                    j2 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    w18 w18VarM9982w3 = t01Var.m9982w(3);
                    byte[] bArr3 = w18VarM9982w3.f37964a;
                    int i6 = w18VarM9982w3.f37966c;
                    bArr3[i6] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i6 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    bArr3[i6 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    w18VarM9982w3.f37966c = i6 + 3;
                    j = t01Var.f33168k;
                    j2 = 3;
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < length ? string.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        t01Var.m9973B((byte) 63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        w18 w18VarM9982w4 = t01Var.m9982w(4);
                        byte[] bArr4 = w18VarM9982w4.f37964a;
                        int i9 = w18VarM9982w4.f37966c;
                        bArr4[i9] = (byte) ((i8 >> 18) | 240);
                        bArr4[i9 + 1] = (byte) (((i8 >> 12) & 63) | 128);
                        bArr4[i9 + 2] = (byte) (((i8 >> 6) & 63) | 128);
                        bArr4[i9 + 3] = (byte) ((i8 & 63) | 128);
                        w18VarM9982w4.f37966c = i9 + 4;
                        t01Var.f33168k += 4;
                        i += 2;
                    }
                }
                t01Var.f33168k = j + j2;
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T */
    public static final Object m10888T(n31 n31Var, s01 s01Var, pn1 pn1Var) throws Throwable {
        rh9 rh9Var;
        if (pn1Var instanceof rh9) {
            rh9Var = (rh9) pn1Var;
            int i = rh9Var.f30513m;
            if ((i & Integer.MIN_VALUE) != 0) {
                rh9Var.f30513m = i - Integer.MIN_VALUE;
            } else {
                rh9Var = new rh9(pn1Var);
            }
        } else {
            rh9Var = new rh9(pn1Var);
        }
        Object obj = rh9Var.f30512l;
        int i2 = rh9Var.f30513m;
        if (i2 == 0) {
            yy4.m12769w(obj);
            rh9Var.f30513m = 1;
            Object objM2635O = dz0.m2635O(n31Var, s01Var, Long.MAX_VALUE, rh9Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2635O == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Throwable] */
    /* JADX INFO: renamed from: U */
    public static final Object m10889U(n31 n31Var, ku2 ku2Var, hz5 hz5Var, pn1 pn1Var) throws IOException {
        sh9 sh9Var;
        ?? th;
        te7 te7Var;
        Throwable th2;
        RandomAccessFile randomAccessFile;
        if (pn1Var instanceof sh9) {
            sh9Var = (sh9) pn1Var;
            int i = sh9Var.f32332o;
            if ((i & Integer.MIN_VALUE) != 0) {
                sh9Var.f32332o = i - Integer.MIN_VALUE;
            } else {
                sh9Var = new sh9(pn1Var);
            }
        } else {
            sh9Var = new sh9(pn1Var);
        }
        Object objM2635O = sh9Var.f32331n;
        int i2 = sh9Var.f32332o;
        Long th3 = null;
        if (i2 == 0) {
            yy4.m12769w(objM2635O);
            o64 o64Var = ku2.f18597i;
            ap1 ap1Var = ap1.f1423i;
            if (ku2Var == o64Var) {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(hz5Var.toFile(), "rw");
                try {
                    FileChannel channel = randomAccessFile2.getChannel();
                    sh9Var.f32329l = randomAccessFile2;
                    sh9Var.f32332o = 1;
                    objM2635O = dz0.m2635O(n31Var, channel, Long.MAX_VALUE, sh9Var);
                    if (objM2635O != ap1Var) {
                        randomAccessFile = randomAccessFile2;
                        ((Number) objM2635O).longValue();
                        b04.m775m(randomAccessFile, null);
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    randomAccessFile = randomAccessFile2;
                    throw th2;
                }
            } else {
                te7 te7VarM10901l = m10901l(ku2Var.mo3976J(hz5Var, false));
                try {
                    sh9Var.f32329l = null;
                    sh9Var.f32330m = te7VarM10901l;
                    sh9Var.f32332o = 2;
                    objM2635O = dz0.m2635O(n31Var, te7VarM10901l, Long.MAX_VALUE, sh9Var);
                    if (objM2635O != ap1Var) {
                        te7Var = te7VarM10901l;
                        Long l = new Long(((Number) objM2635O).longValue());
                        if (te7Var != null) {
                            te7Var.close();
                        }
                        th = th3;
                        th3 = l;
                        if (th == 0) {
                            throw th;
                        }
                        th3.getClass();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    te7Var = te7VarM10901l;
                    if (te7Var != null) {
                        te7Var.close();
                    }
                }
            }
            return ap1Var;
        }
        if (i2 == 1) {
            randomAccessFile = sh9Var.f32329l;
            try {
                yy4.m12769w(objM2635O);
                ((Number) objM2635O).longValue();
                b04.m775m(randomAccessFile, null);
            } catch (Throwable th6) {
                th2 = th6;
                try {
                    throw th2;
                } catch (Throwable th7) {
                    b04.m775m(randomAccessFile, th2);
                    throw th7;
                }
            }
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            te7Var = sh9Var.f32330m;
            try {
                yy4.m12769w(objM2635O);
                Long l2 = new Long(((Number) objM2635O).longValue());
                if (te7Var != null) {
                    try {
                        te7Var.close();
                    } catch (Throwable th8) {
                        th3 = th8;
                    }
                }
                th = th3;
                th3 = l2;
            } catch (Throwable th9) {
                th = th9;
                if (te7Var != null) {
                    try {
                        te7Var.close();
                    } catch (Throwable th10) {
                        kf2.m6228h(th, th10);
                    }
                }
            }
            if (th == 0) {
                throw th;
            }
            th3.getClass();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: a */
    public static final void m10890a(float f, y73 y73Var, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(-682267717);
        int i2 = (k93Var.m6064c(f) ? 4 : 2) | i | (k93Var.m6074h(y73Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ef5 ef5VarM4851u = i15.m4851u(y73Var, k93Var);
            int i3 = i2 & 14;
            boolean zM6070f = (i3 == 4) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = new ks1(f, ef5VarM4851u, (byte) 6);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5Var, false, (y73) objM6051Q);
            boolean zM6070f2 = k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = new i87(ef5VarM4851u, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM1243a = bp8.m1243a(ob5VarM2744b, dc9.f5870a, (PointerInputEventHandler) objM6051Q2);
            boolean z = i3 == 4;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z || objM6051Q3 == obj) {
                objM6051Q3 = new s50(f, (byte) 6);
                k93Var.m6083l0(objM6051Q3);
            }
            z14.m12803a(ob5VarM1243a, (y73) objM6051Q3, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf(f, y73Var, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static BitmapShader m10891b(C0765ul c0765ul) {
        return new BitmapShader(z14.m12813l(c0765ul), ni0.m7557k0(0), ni0.m7557k0(0));
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:153:0x0312  */
    /* JADX INFO: renamed from: c */
    public static final void m10892c(l86 l86Var, Integer num, m83 m83Var, w73 w73Var, y73 y73Var, y73 y73Var2, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        nn1 nn1Var;
        Object obj;
        boolean z;
        String strM2880a;
        String str;
        String str2;
        j39 j39Var;
        String str3;
        C0769up c0769up;
        int i3;
        w73 w73Var3;
        w73 w73Var4;
        String str4;
        k93 k93Var3 = k93Var;
        se7 se7Var = l86Var.f19399y;
        m83Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        w73Var2.getClass();
        k93Var3.m6067d0(-1883944808);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var3.m6070f(l86Var) : k93Var3.m6074h(l86Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var3.m6070f(num) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var3.m6070f(m83Var) : k93Var3.m6074h(m83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var3.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var3.m6074h(y73Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var3.m6074h(y73Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var3.m6074h(w73Var2) ? 1048576 : 524288;
        }
        if (k93Var3.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            int i4 = i2 & 14;
            boolean z2 = i4 == 4 || ((i2 & 8) != 0 && k93Var3.m6070f(l86Var));
            Object objM6051Q = k93Var3.m6051Q();
            boolean z3 = z2;
            C0769up c0769up2 = ti1.f33974a;
            if (z3 || objM6051Q == c0769up2) {
                objM6051Q = iz1.m5373w(new z90(se7Var, (byte) 15));
                k93Var3.m6083l0(objM6051Q);
            }
            sa6 sa6Var = (sa6) se7Var.f32186i.getValue();
            ef5 ef5VarM3830s = fy5.m3830s((ex2) objM6051Q, new ah6(sa6Var.f32007a, sa6Var.f32020n, sa6Var.f32008b, sa6Var.f32015i, sa6Var.f32019m, sa6Var.f32016j, sa6Var.f32017k, sa6Var.f32010d), k93Var3, 0);
            boolean zM6070f = k93Var3.m6070f(((ah6) ef5VarM3830s.getValue()).f786a) | k93Var3.m6070f(((ah6) ef5VarM3830s.getValue()).f787b);
            Object objM6051Q2 = k93Var3.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up2) {
                List list = ((ah6) ef5VarM3830s.getValue()).f786a;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    j39 j39Var2 = (j39) next;
                    Iterator it2 = it;
                    String str5 = (String) xb1.m12061l0(i5, ((ah6) ef5VarM3830s.getValue()).f787b);
                    bg6 bg6Var = str5 != null ? new bg6(j39Var2, str5) : null;
                    if (bg6Var != null) {
                        arrayList.add(bg6Var);
                    }
                    i5 = i6;
                    it = it2;
                }
                nn1Var = null;
                k93Var3.m6083l0(arrayList);
                obj = arrayList;
            } else {
                nn1Var = null;
                obj = objM6051Q2;
            }
            List list2 = (List) obj;
            bg6 bg6Var2 = (bg6) xb1.m12061l0(((ah6) ef5VarM3830s.getValue()).f788c, list2);
            boolean zM6070f2 = k93Var3.m6070f(list2) | k93Var3.m6066d(((ah6) ef5VarM3830s.getValue()).f788c);
            Object objM6051Q3 = k93Var3.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up2) {
                int i7 = ((ah6) ef5VarM3830s.getValue()).f788c + 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                objM6051Q3 = xb1.m12053d0(list2, i7);
                k93Var3.m6083l0(objM6051Q3);
            }
            List list3 = (List) objM6051Q3;
            boolean zM6070f3 = k93Var3.m6070f(((ah6) ef5VarM3830s.getValue()).f789d);
            Object objM6051Q4 = k93Var3.m6051Q();
            if (zM6070f3 || objM6051Q4 == c0769up2) {
                objM6051Q4 = i15.m4847q(nn1Var);
                k93Var3.m6083l0(objM6051Q4);
            }
            ef5 ef5Var = (ef5) objM6051Q4;
            s96 s96Var = ((ah6) ef5VarM3830s.getValue()).f789d;
            boolean zM6070f4 = k93Var3.m6070f(ef5Var) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && k93Var3.m6074h(m83Var))) | k93Var3.m6070f(ef5VarM3830s);
            Object objM6051Q5 = k93Var3.m6051Q();
            if (zM6070f4 || objM6051Q5 == c0769up2) {
                objM6051Q5 = new C0314ie(m83Var, ef5VarM3830s, ef5Var, nn1Var);
                k93Var3.m6083l0(objM6051Q5);
            }
            ni0.m7556k((m83) objM6051Q5, k93Var3, s96Var);
            s96 s96Var2 = ((ah6) ef5VarM3830s.getValue()).f789d;
            if (s96Var2 instanceof r96) {
                k93Var3.m6065c0(2005274399);
                strM2880a = ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[0], k93Var3);
                k93Var3.m6090p(false);
            } else if (s96Var2 instanceof k96) {
                k93Var3.m6065c0(2005276956);
                strM2880a = ec4.m2880a((dl8) cj8.f4415C.getValue(), new Object[0], k93Var3);
                k93Var3.m6090p(false);
            } else if (s96Var2 instanceof n96) {
                k93Var3.m6065c0(2005279459);
                strM2880a = ec4.m2880a((dl8) gk8.f11393e0.getValue(), new Object[0], k93Var3);
                k93Var3.m6090p(false);
            } else {
                if (s96Var2 != null) {
                    throw tc5.m10163f(2005272692, k93Var3, false);
                }
                k93Var3.m6065c0(2005281459);
                if (((ah6) ef5VarM3830s.getValue()).f790e != null) {
                    k93Var3.m6065c0(2005282462);
                    z = false;
                    strM2880a = ec4.m2880a((dl8) gk8.f11399h0.getValue(), new Object[0], k93Var3);
                } else {
                    z = false;
                    k93Var3.m6065c0(2005283877);
                    strM2880a = ec4.m2880a((dl8) kk8.f18183e0.getValue(), new Object[0], k93Var3);
                }
                k93Var3.m6090p(z);
                k93Var3.m6090p(z);
            }
            bh6 bh6Var = (bh6) ef5Var.getValue();
            if (bh6Var == null || (str4 = bh6Var.f2669a) == null) {
                str = strM2880a;
            } else {
                if (nl8.m7654p0(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    str = str4;
                } else {
                    str = strM2880a;
                }
            }
            bh6 bh6Var2 = (bh6) ef5Var.getValue();
            if (bh6Var2 != null && (str3 = bh6Var2.f2670b) != null) {
                if (nl8.m7654p0(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    str2 = str3;
                } else {
                    if (bg6Var2 != null) {
                    }
                    str2 = null;
                }
            } else if (bg6Var2 != null || (j39Var = bg6Var2.f2618b) == null) {
                str2 = null;
            } else {
                str3 = j39Var.f15655e;
                str2 = str3;
            }
            boolean z4 = ((ah6) ef5VarM3830s.getValue()).f791f;
            t96 t96Var = ((ah6) ef5VarM3830s.getValue()).f792g;
            boolean z5 = ((ah6) ef5VarM3830s.getValue()).f793h;
            int i8 = i2;
            boolean z6 = (i4 == 4 || ((i2 & 8) != 0 && k93Var3.m6074h(l86Var))) | ((i2 & 458752) == 131072);
            Object objM6051Q6 = k93Var3.m6051Q();
            if (z6 || objM6051Q6 == c0769up2) {
                objM6051Q6 = new mw4(l86Var, y73Var2, (byte) 29);
                k93Var3.m6083l0(objM6051Q6);
            }
            y73 y73Var3 = (y73) objM6051Q6;
            boolean z7 = i4 == 4 || ((i8 & 8) != 0 && k93Var3.m6074h(l86Var));
            Object objM6051Q7 = k93Var3.m6051Q();
            if (z7 || objM6051Q7 == c0769up2) {
                c0769up = c0769up2;
                i3 = i4;
                w73Var3 = null;
                d54 d54Var = new d54(2, l86Var, l86.class, "moveUpcomingQueueItem", "moveUpcomingQueueItem(Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 27);
                k93Var3.m6083l0(d54Var);
                objM6051Q7 = d54Var;
            } else {
                i3 = i4;
                c0769up = c0769up2;
                w73Var3 = null;
            }
            m83 m83Var2 = (m83) ((x83) objM6051Q7);
            boolean z8 = i3 == 4 || ((i8 & 8) != 0 && k93Var3.m6074h(l86Var));
            Object objM6051Q8 = k93Var3.m6051Q();
            if (z8 || objM6051Q8 == c0769up) {
                objM6051Q8 = new bt5(1, l86Var, l86.class, "removeUpcomingQueueItem", "removeUpcomingQueueItem(Ljava/lang/String;)V", 0, (byte) 15);
                k93Var3.m6083l0(objM6051Q8);
            }
            y73 y73Var4 = (y73) ((x83) objM6051Q8);
            boolean z9 = i3 == 4 || ((i8 & 8) != 0 && k93Var3.m6074h(l86Var));
            Object objM6051Q9 = k93Var3.m6051Q();
            if (z9 || objM6051Q9 == c0769up) {
                objM6051Q9 = new dy4(0, l86Var, l86.class, "toggleShuffle", "toggleShuffle()V", 0, (byte) 27);
                k93Var3.m6083l0(objM6051Q9);
            }
            w73 w73Var5 = (w73) ((x83) objM6051Q9);
            boolean z10 = i3 == 4 || ((i8 & 8) != 0 && k93Var3.m6074h(l86Var));
            Object objM6051Q10 = k93Var3.m6051Q();
            if (z10 || objM6051Q10 == c0769up) {
                objM6051Q10 = new dy4(0, l86Var, l86.class, "cycleRepeatMode", "cycleRepeatMode()V", 0, (byte) 28);
                k93Var3.m6083l0(objM6051Q10);
            }
            w73 w73Var6 = (w73) ((x83) objM6051Q10);
            s96 s96Var3 = ((ah6) ef5VarM3830s.getValue()).f789d;
            if (s96Var3 == null) {
                k93Var3.m6065c0(2035199359);
                k93Var3.m6090p(false);
                w73Var4 = w73Var3;
            } else {
                k93Var3.m6065c0(2035199360);
                boolean zM6074h = ((i8 & 57344) == 16384) | k93Var3.m6074h(s96Var3);
                Object objM6051Q11 = k93Var3.m6051Q();
                if (zM6074h || objM6051Q11 == c0769up) {
                    objM6051Q11 = new qh5(y73Var, s96Var3, (byte) 18);
                    k93Var3.m6083l0(objM6051Q11);
                }
                w73Var4 = (w73) objM6051Q11;
                k93Var3.m6090p(false);
            }
            zg6.m12960b(bg6Var2, list3, str, str2, z4, t96Var, num, z5, y73Var3, m83Var2, y73Var4, w73Var5, w73Var6, w73Var2, w73Var, w73Var4, k93Var3, bg6.f2616c | ((i8 << 15) & 3670016), ((i8 >> 9) & 7168) | ((i8 << 3) & 57344));
            k93Var2 = k93Var3;
        } else {
            k93Var3.m6056W();
            k93Var2 = k93Var3;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yg1(l86Var, num, m83Var, w73Var, y73Var, y73Var2, w73Var2, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m10893d(lz6 lz6Var, boolean z, w73 w73Var, w73 w73Var2, y73 y73Var, k93 k93Var, int i) {
        int i2;
        w73 w73Var3;
        db3 db3Var;
        Object next;
        db3 db3Var2;
        boolean z2;
        iy6 iy6Var = lz6Var.f20604a;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-1724369356);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(lz6Var) : k93Var.m6074h(lz6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            w73Var3 = w73Var;
            i2 |= k93Var.m6074h(w73Var3) ? 256 : 128;
        } else {
            w73Var3 = w73Var;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z3 = lz6Var.f20605b;
            boolean z4 = z3 || iy6Var != null;
            if (z3) {
                k93Var.m6065c0(738433967);
                db3 db3Var3 = new db3("preview", ec4.m2880a((dl8) tk8.f34280g0.getValue(), new Object[0], k93Var), null, qz6.f29609l, ec4.m2880a((dl8) gk8.f11341C.getValue(), new Object[0], k93Var), 4);
                k93Var.m6090p(false);
                db3Var = db3Var3;
            } else {
                k93Var.m6065c0(1416860965);
                k93Var.m6090p(false);
                if (iy6Var != null) {
                    cq2 cq2Var = qz6.f29611n;
                    cq2Var.getClass();
                    C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
                    do {
                        if (!c0002a1.hasNext()) {
                            next = null;
                            break;
                        }
                        next = c0002a1.next();
                    } while (!((qz6) next).f29612i.equals(iy6Var.f15375d));
                    qz6 qz6Var = (qz6) next;
                    if (qz6Var != null) {
                        String str = iy6Var.f15372a;
                        re9 re9Var = iy6Var.f15373b;
                        db3Var2 = new db3(str, re9Var.f30383a, re9Var.f30387e, qz6Var, iy6Var.f15376e, 32);
                    } else {
                        db3Var2 = null;
                    }
                    db3Var = db3Var2;
                } else {
                    db3Var = null;
                }
            }
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(db3Var);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean zM6070f = k93Var.m6070f(db3Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new yk6(db3Var, ef5Var, null, (byte) 4);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, db3Var);
            if (db3Var == null) {
                db3Var = (db3) ef5Var.getValue();
            }
            if (db3Var == null) {
                k93Var.m6065c0(1417298002);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1417298003);
                k93Var.m6061a0(436899247, db3Var.f5796a);
                Object objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == obj) {
                    objM6051Q3 = new jf5(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q3);
                }
                jf5 jf5Var = (jf5) objM6051Q3;
                Boolean boolValueOf = Boolean.valueOf(z4);
                boolean zM6074h = k93Var.m6074h(jf5Var) | k93Var.m6072g(z4);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6074h || objM6051Q4 == obj) {
                    objM6051Q4 = new o63(jf5Var, z4, null, (byte) 3);
                    k93Var.m6083l0(objM6051Q4);
                }
                ni0.m7556k((m83) objM6051Q4, k93Var, boolValueOf);
                if (z4 || ((Boolean) jf5Var.f16159j.getValue()).booleanValue() || !jf5Var.m5686G1()) {
                    k93Var.m6065c0(659208945);
                    boolean z5 = (57344 & i2) == 16384;
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (z5 || objM6051Q5 == obj) {
                        objM6051Q5 = new C0534od(y73Var, (byte) 15);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    ni0.m7542b(dc9.f5870a, (y73) objM6051Q5, k93Var);
                    boolean z6 = ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(lz6Var))) | ((i2 & 7168) == 2048);
                    Object objM6051Q6 = k93Var.m6051Q();
                    if (z6 || objM6051Q6 == obj) {
                        z2 = false;
                        objM6051Q6 = new my6(lz6Var, w73Var2, (byte) 0);
                        k93Var.m6083l0(objM6051Q6);
                    } else {
                        z2 = false;
                    }
                    sd5.m9741n((w73) objM6051Q6, e72.m2831y(620222337, new qm0(jf5Var, db3Var, w73Var3, w73Var2, lz6Var, z, z4), k93Var), k93Var, 48);
                    k93Var.m6090p(z2);
                } else {
                    k93Var.m6065c0(659978706);
                    k93Var.m6090p(false);
                    z2 = false;
                }
                k93Var.m6090p(z2);
                k93Var.m6090p(z2);
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new co0(lz6Var, z, w73Var, w73Var2, y73Var, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m10894e(z57 z57Var, w73 w73Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        y73 y73Var2;
        gy5 gy5Var;
        gy5 gy5Var2;
        Object objM13005E;
        z57Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-714786290);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(z57Var) : k93Var.m6074h(z57Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            y73Var2 = y73Var;
            i2 |= k93Var.m6074h(y73Var2) ? 256 : 128;
        } else {
            y73Var2 = y73Var;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                List list = z57Var.f42937g.f4274b;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    bc1 bc1VarM7055p = m15.m7055p((String) it.next());
                    if (bc1VarM7055p != null) {
                        arrayList.add(bc1VarM7055p);
                    }
                }
                if (arrayList.size() < 2) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    objM13005E = arrayList.size() == 2 ? xb1.m12074y0(arrayList, xb1.m12067r0(arrayList)) : xb1.m12033M0(arrayList, 3);
                } else {
                    objM13005E = zl5.m13005E(new bc1(jo7.m5801h(4283977701L)), new bc1(bc1.f2451e), new bc1(jo7.m5801h(4292393182L)));
                }
                objM6051Q = i15.m4847q(objM13005E);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new hy5(0);
                k93Var.m6083l0(objM6051Q2);
            }
            hy5 hy5Var = (hy5) objM6051Q2;
            long j = ((bc1) ((List) ef5Var.getValue()).get(hy5Var.m4727h())).f2457a;
            boolean zM6066d = k93Var.m6066d(hy5Var.m4727h());
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6066d || objM6051Q3 == obj) {
                objM6051Q3 = new gy5(((Number) m10882N(j).f5746i).floatValue());
                k93Var.m6083l0(objM6051Q3);
            }
            gy5 gy5Var3 = (gy5) objM6051Q3;
            boolean zM6066d2 = k93Var.m6066d(hy5Var.m4727h());
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6066d2 || objM6051Q4 == obj) {
                objM6051Q4 = new gy5(((Number) m10882N(j).f5747j).floatValue());
                k93Var.m6083l0(objM6051Q4);
            }
            gy5 gy5Var4 = (gy5) objM6051Q4;
            boolean zM6066d3 = k93Var.m6066d(hy5Var.m4727h());
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6066d3 || objM6051Q5 == obj) {
                objM6051Q5 = new gy5(((Number) m10882N(j).f5748k).floatValue());
                k93Var.m6083l0(objM6051Q5);
            }
            gy5 gy5Var5 = (gy5) objM6051Q5;
            boolean zM6070f = k93Var.m6070f(gy5Var3) | k93Var.m6070f(gy5Var4) | k93Var.m6070f(gy5Var5);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f || objM6051Q6 == obj) {
                gy5Var = gy5Var5;
                gy5Var2 = gy5Var4;
                Object c0747u3 = new C0747u3(gy5Var3, gy5Var2, gy5Var, ef5Var, hy5Var, (byte) 10);
                k93Var.m6083l0(c0747u3);
                objM6051Q6 = c0747u3;
            } else {
                gy5Var2 = gy5Var4;
                gy5Var = gy5Var5;
            }
            n83 n83Var = (n83) objM6051Q6;
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            Object objM6051Q7 = k93Var.m6051Q();
            if (objM6051Q7 == obj) {
                objM6051Q7 = new h67((byte) 22);
                k93Var.m6083l0(objM6051Q7);
            }
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, ds7.m2477S(e38.m2744b(lb5.f19503i, false, (y73) objM6051Q7), "frame_gradient_sheet"), null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), jo7.m5801h(4279308561L), bc1.f2451e, 0L, null, null, null, e72.m2831y(2003170938, new lp6(z57Var, n83Var, gy5Var3, gy5Var2, gy5Var, bz0VarM5341K, y73Var2, ef5Var, hy5Var), k93Var), k93Var, ((i3 >> 3) & 14) | 905969664, 196992, 27760);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk(z57Var, w73Var, y73Var, i, (byte) 24);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m10895f(final float f, final float f2, final float f3, final m83 m83Var, final ob5 ob5Var, k93 k93Var, final int i) {
        k93Var.m6067d0(167018867);
        int i2 = i | (k93Var.m6064c(f) ? 4 : 2) | (k93Var.m6064c(f2) ? 32 : 16) | (k93Var.m6064c(f3) ? 256 : 128) | (k93Var.m6074h(m83Var) ? 2048 : 1024) | (k93Var.m6070f(ob5Var) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            ef5 ef5VarM4851u = i15.m4851u(m83Var, k93Var);
            int i3 = i2 & 112;
            int i4 = i2 & 896;
            boolean zM6070f = k93Var.m6070f(ef5VarM4851u) | (i3 == 32) | (i4 == 256);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = new d87(f2, f3, ef5VarM4851u);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5Var, false, (y73) objM6051Q);
            boolean zM6070f2 = k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = new i87(ef5VarM4851u, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM1243a = bp8.m1243a(ob5VarM2744b, dc9.f5870a, (PointerInputEventHandler) objM6051Q2);
            boolean z = ((i2 & 14) == 4) | (i3 == 32) | (i4 == 256);
            Object objM6051Q3 = k93Var.m6051Q();
            if (z || objM6051Q3 == obj) {
                objM6051Q3 = new y73() { // from class: e87
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        md2 md2Var = (md2) obj2;
                        md2Var.getClass();
                        int i5 = bc1.f2456j;
                        long j = bc1.f2451e;
                        md2.m7144Q0(md2Var, new oo4(zl5.m13005E(new bc1(j), new bc1(C0958zt.m13119y(f, 1.0f, 1.0f))), null, 0L, 9187343239835811840L, 0), 0L, 0L, 0.0f, null, null, 0, 126);
                        bc1 bc1Var = new bc1(bc1.f2454h);
                        long j2 = bc1.f2448b;
                        md2.m7144Q0(md2Var, new oo4(zl5.m13005E(bc1Var, new bc1(j2)), null, 0L, 2139095040L, 0), 0L, 0L, 0.0f, null, null, 0, 126);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * f2;
                        float fIntBitsToFloat2 = (1.0f - f3) * Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                        md2.m7150h0(md2Var, j, md2Var.mo859r0(7.0f), jFloatToRawIntBits, 0.0f, new vl8(md2Var.mo859r0(2.0f), 0.0f, 0, 0, null, 30), 104);
                        md2.m7150h0(md2Var, bc1.m1005c(0.4f, j2), md2Var.mo859r0(9.0f), jFloatToRawIntBits, 0.0f, new vl8(md2Var.mo859r0(1.0f), 0.0f, 0, 0, null, 30), 104);
                        return dc9.f5870a;
                    }
                };
                k93Var.m6083l0(objM6051Q3);
            }
            z14.m12803a(ob5VarM1243a, (y73) objM6051Q3, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, f2, f3, m83Var, ob5Var, i) { // from class: f87

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f8982i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f8983j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ float f8984k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ m83 f8985l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ ob5 f8986m;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(1);
                    v15.m10895f(this.f8982i, this.f8983j, this.f8984k, this.f8985l, this.f8986m, (k93) obj2, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m10896g(boolean z, co7 co7Var, yu8 yu8Var, k93 k93Var, int i) {
        tw8 tw8VarM9871d;
        k93Var.m6067d0(-1344558920);
        int i2 = i | (k93Var.m6066d(co7Var.ordinal()) ? 32 : 16) | (k93Var.m6074h(yu8Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean zM6070f = k93Var.m6070f(yu8Var);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new vu8(yu8Var, z);
                k93Var.m6083l0(objM6051Q);
            }
            rs8 rs8Var = (rs8) objM6051Q;
            boolean zM6074h = k93Var.m6074h(yu8Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == c0769up) {
                objM6051Q2 = new zu8(yu8Var, z);
                k93Var.m6083l0(objM6051Q2);
            }
            yq5 yq5Var = (yq5) objM6051Q2;
            boolean zM2615h = dx8.m2615h(yu8Var.m12732l().f3362b);
            int i3 = (int) (z ? yu8Var.m12732l().f3362b >> 32 : yu8Var.m12732l().f3362b & 4294967295L);
            sj4 sj4Var = yu8Var.f42384d;
            float fM12278m = (sj4Var == null || (tw8VarM9871d = sj4Var.m9871d()) == null) ? 0.0f : xo4.m12278m(tw8VarM9871d.f34799a, i3);
            boolean zM6074h2 = k93Var.m6074h(rs8Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new C0062bl(rs8Var, (byte) 8);
                k93Var.m6083l0(objM6051Q3);
            }
            ds7.m2490i(yq5Var, z, co7Var, zM2615h, 0L, fM12278m, bp8.m1243a(lb5.f19503i, rs8Var, (PointerInputEventHandler) objM6051Q3), k93Var, (i2 << 3) & 1008, 16);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(z, co7Var, yu8Var, i, (byte) 13);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m10897h(final nb3 nb3Var, final w73 w73Var, final w73 w73Var2, final ob5 ob5Var, float f, long j, k93 k93Var, final int i, final int i2) {
        int i3;
        long j2;
        final float f2;
        final long j3;
        int i4;
        nb3Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(280120653);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 2048 : 1024;
        }
        int i5 = i3 | 24576;
        int i6 = i2 & 32;
        if (i6 != 0) {
            i5 = 221184 | i3;
            j2 = j;
        } else {
            j2 = j;
            if ((196608 & i) == 0) {
                i5 |= k93Var.m6068e(j2) ? 131072 : 65536;
            }
        }
        if (k93Var.m6053T(i5 & 1, (74899 & i5) != 74898)) {
            if (i6 != 0) {
                j2 = bc1.f2454h;
            }
            final long j4 = j2;
            boolean z = ((i5 & 14) == 4 || ((i5 & 8) != 0 && k93Var.m6074h(nb3Var))) | ((57344 & i5) == 16384) | ((458752 & i5) == 131072) | ((i5 & 896) == 256) | ((i5 & 112) == 32);
            Object objM6051Q = k93Var.m6051Q();
            final float f3 = 20.0f;
            if (z || objM6051Q == ti1.f33974a) {
                i4 = 0;
                y73 y73Var = new y73() { // from class: s09
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        u41 u41Var = (u41) obj;
                        u41Var.getClass();
                        long jMo4499h = u41Var.f35073i.mo4499h();
                        nb3 nb3Var2 = nb3Var;
                        dd3 dd3Var = nb3Var2.f23498a;
                        float fMo184b = f3 * u41Var.mo184b();
                        long jM1005c = bc1.m1005c(0.18f, bc1.f2448b);
                        List listM12040T0 = xb1.m12040T0(nb3Var2.f23500c.f9291l);
                        dd3Var.getClass();
                        int i7 = Build.VERSION.SDK_INT;
                        long j5 = j4;
                        return u41Var.m10604c(new iv7(w73Var2, (i7 >= 31 || bc1.m1006d(j5) <= 0.0f || fMo184b <= 0.0f) ? v15.m10906q(jMo4499h, dd3Var, u41Var.m10603a(), fMo184b, jM1005c, listM12040T0, j5, 0.0f, null, 896) : s85.m9662i(u41Var, jMo4499h, dd3Var, fMo184b, j5, jM1005c, listM12040T0, 0.0f, null, 192), w73Var, (byte) 10));
                    }
                };
                k93Var.m6083l0(y73Var);
                objM6051Q = y73Var;
            } else {
                i4 = 0;
            }
            qz0.m9034a(ld0.m6765r(ob5Var, (y73) objM6051Q), k93Var, i4);
            f2 = 20.0f;
            j3 = j4;
        } else {
            k93Var.m6056W();
            f2 = f;
            j3 = j2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: t09
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v15.m10897h(nb3Var, w73Var, w73Var2, ob5Var, f2, j3, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m10898i(wo9 wo9Var, boolean z, uk5 uk5Var, m83 m83Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        m83Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-558022535);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(wo9Var) : k93Var.m6074h(wo9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var.m6070f(uk5Var) : k93Var.m6074h(uk5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zM6070f = k93Var.m6070f(wo9Var != null ? wo9Var.f39084a : null);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                String str = wo9Var != null ? wo9Var.f39085b : null;
                if (str == null) {
                    str = "";
                }
                objM6051Q = i15.m4847q(str);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean zM6070f2 = k93Var.m6070f(wo9Var != null ? wo9Var.f39084a : null);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(Boolean.valueOf(wo9Var != null && wo9Var.f39086c));
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            boolean zM9653H = s85.m9653H((String) ef5Var.getValue());
            String strM2880a = ec4.m2880a(wo9Var == null ? (dl8) gj8.f11257c0.getValue() : (dl8) gj8.f11246U.getValue(), new Object[0], k93Var);
            String strM2880a2 = ec4.m2880a((dl8) gj8.f11265g0.getValue(), new Object[0], k93Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = new qz2();
                k93Var.m6083l0(objM6051Q3);
            }
            qz2 qz2Var = (qz2) objM6051Q3;
            boolean z2 = ((i2 & 112) == 32) | ((i2 & 57344) == 16384);
            Object objM6051Q4 = k93Var.m6051Q();
            if (z2 || objM6051Q4 == c0769up) {
                objM6051Q4 = new ln1((byte) 4, w73Var, z);
                k93Var.m6083l0(objM6051Q4);
            }
            b04.m765c((w73) objM6051Q4, new o82(!z, false, false, false, 228), e72.m2831y(773805890, new mk0(wo9Var, strM2880a, z, qz2Var, strM2880a2, ef5Var, ef5Var2, zM9653H, uk5Var, w73Var, m83Var), k93Var), k93Var, 384);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new co0(wo9Var, z, uk5Var, m83Var, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final float m10899j(na4 na4Var, na4 na4Var2) {
        return m10871C(0.003f, 0.022f, Math.min(na4Var.m7453a(), na4Var2.m7453a())) * nv4.m7751j(((na4Var.f23481c * na4Var2.f23481c) + (na4Var.f23480b * na4Var2.f23480b)) / Math.max(1.0E-9f, na4Var2.m7453a() * na4Var.m7453a()), -1.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public static final Object m10900k(uy7 uy7Var, float f, tf8 tf8Var, pn1 pn1Var) {
        yx7 yx7Var;
        zj7 zj7Var;
        if (pn1Var instanceof yx7) {
            yx7Var = (yx7) pn1Var;
            int i = yx7Var.f42502n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yx7Var.f42502n = i - Integer.MIN_VALUE;
            } else {
                yx7Var = new yx7(pn1Var);
            }
        } else {
            yx7Var = new yx7(pn1Var);
        }
        Object obj = yx7Var.f42501m;
        int i2 = yx7Var.f42502n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            zj7 zj7Var2 = new zj7();
            m83 zx7Var = new zx7(f, tf8Var, zj7Var2, null);
            yx7Var.f42500l = zj7Var2;
            yx7Var.f42502n = 1;
            Object objMo2591b = uy7Var.mo2591b(nf5.f23753i, zx7Var, yx7Var);
            Object obj2 = ap1.f1423i;
            if (objMo2591b == obj2) {
                return obj2;
            }
            zj7Var = zj7Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7Var = yx7Var.f42500l;
            yy4.m12769w(obj);
        }
        return new Float(zj7Var.f43474i);
    }

    /* JADX INFO: renamed from: l */
    public static final te7 m10901l(fb8 fb8Var) {
        fb8Var.getClass();
        return new te7(fb8Var);
    }

    /* JADX INFO: renamed from: m */
    public static final ue7 m10902m(ze8 ze8Var) {
        ze8Var.getClass();
        return new ue7(ze8Var);
    }

    /* JADX INFO: renamed from: n */
    public static final String m10903n(long j) {
        int iM5793P = jo7.m5793P(j) & 16777215;
        vv6.m11125k(16);
        String string = Integer.toString(iM5793P, 16);
        string.getClass();
        String upperCase = nl8.m7659u0(6, string).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return "#".concat(upperCase);
    }

    /* JADX INFO: renamed from: o */
    public static final float m10904o(gp8 gp8Var) {
        float fSqrt = (float) Math.sqrt(gp8Var.f11609b);
        na4 na4Var = gp8Var.f11608a;
        return m10871C(0.14f, 0.42f, na4Var.f23479a) * Math.min(na4Var.m7453a(), 0.16f) * fSqrt;
    }

    /* JADX INFO: renamed from: p */
    public static m83 m10905p(final long j, final long j2, final List list, float f, final w73 w73Var, final m83 m83Var) {
        Float fValueOf;
        if (Float.intBitsToFloat((int) (j >> 32)) > 0.0f) {
            int i = (int) (4294967295L & j);
            if (Float.intBitsToFloat(i) > 0.0f) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    float fMax = ((ob3) it.next()).f25138a.f35802d;
                    while (it.hasNext()) {
                        fMax = Math.max(fMax, ((ob3) it.next()).f25138a.f35802d);
                    }
                    fValueOf = Float.valueOf(fMax);
                } else {
                    fValueOf = null;
                }
                final oo4 oo4VarM5812s = jo7.m5812s(j, nv4.m7751j(Math.max(f, (fValueOf != null ? fValueOf.floatValue() : 0.0f) / Float.intBitsToFloat(i)), 0.0f, 1.0f), 1.0f);
                final uj7 uj7VarM9657d = s85.m9657d(0L, j);
                final C0617qm c0617qmM13028g = zl5.m13028g();
                final C0617qm c0617qmM13028g2 = zl5.m13028g();
                c0617qmM13028g2.m8758i(6);
                final float[] fArr = new float[list.size()];
                final ck7 ck7Var = new ck7();
                ck7Var.f4584i = uj7.f35798e;
                return new m83() { // from class: r09
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) throws Throwable {
                        float[] fArr2;
                        uj7 uj7Var;
                        uj7 uj7Var2;
                        float f2;
                        float f3;
                        float f4;
                        float fMin;
                        oa1 oa1VarMo194y0;
                        long jM7889E;
                        long j3;
                        oa1 oa1Var;
                        oa1 oa1Var2;
                        long j4;
                        float[] fArr3;
                        List list2;
                        List list3;
                        float f5;
                        float f6;
                        C0617qm c0617qm = c0617qmM13028g;
                        m83 m83Var2 = m83Var;
                        C0617qm c0617qm2 = c0617qmM13028g2;
                        md2 md2Var = (md2) obj;
                        float fFloatValue = ((Float) obj2).floatValue();
                        md2Var.getClass();
                        float fFloatValue2 = ((Number) w73Var.mo240b()).floatValue();
                        long j5 = j;
                        int i2 = (int) (4294967295L & j5);
                        float f7 = 0.0f;
                        float fM7751j = nv4.m7751j(fFloatValue2, 0.0f, Float.intBitsToFloat(i2));
                        float fM7751j2 = nv4.m7751j(fFloatValue, 0.0f, 1.0f);
                        int i3 = (int) (j5 >> 32);
                        float fIntBitsToFloat = Float.intBitsToFloat(i3);
                        float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                        List list4 = list;
                        int size = list4.size();
                        float fMax2 = 0.0f;
                        float fMax3 = 0.0f;
                        int i4 = 0;
                        boolean z = false;
                        while (true) {
                            fArr2 = fArr;
                            if (i4 >= size) {
                                break;
                            }
                            int i5 = i3;
                            float f8 = fM7751j;
                            float fM7751j3 = nv4.m7751j(((Number) ((ob3) list4.get(i4)).f25140c.mo240b()).floatValue(), 0.0f, 1.0f);
                            fArr2[i4] = fM7751j3;
                            if (fM7751j3 > 0.0f) {
                                uj7 uj7Var3 = ((ob3) list4.get(i4)).f25138a;
                                float fMin2 = Math.min(fIntBitsToFloat, uj7Var3.f35799a);
                                float fMin3 = Math.min(fIntBitsToFloat2, uj7Var3.f35800b);
                                fMax2 = Math.max(fMax2, uj7Var3.f35801c);
                                fMax3 = Math.max(fMax3, uj7Var3.f35802d);
                                z = true;
                                fIntBitsToFloat2 = fMin3;
                                fIntBitsToFloat = fMin2;
                            }
                            i4++;
                            fM7751j = f8;
                            i3 = i5;
                            f7 = 0.0f;
                        }
                        int i6 = i3;
                        float f9 = fM7751j;
                        float f10 = f7;
                        float f11 = fMax2;
                        float f12 = fMax3;
                        try {
                            try {
                                if (fM7751j2 <= f10) {
                                    if (z) {
                                        if (fIntBitsToFloat < f10) {
                                            fIntBitsToFloat = f10;
                                        }
                                        if (fIntBitsToFloat2 < f10) {
                                            fIntBitsToFloat2 = 0.0f;
                                        }
                                        float fIntBitsToFloat3 = Float.intBitsToFloat(i6);
                                        if (f11 > fIntBitsToFloat3) {
                                            f11 = fIntBitsToFloat3;
                                        }
                                        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
                                        if (f12 > fIntBitsToFloat4) {
                                            f12 = fIntBitsToFloat4;
                                        }
                                        ck7 ck7Var2 = ck7Var;
                                        uj7 uj7Var4 = (uj7) ck7Var2.f4584i;
                                        if (uj7Var4.f35799a != fIntBitsToFloat || uj7Var4.f35800b != fIntBitsToFloat2 || uj7Var4.f35801c != f11 || uj7Var4.f35802d != f12) {
                                            ck7Var2.f4584i = new uj7(fIntBitsToFloat, fIntBitsToFloat2, f11, f12);
                                        }
                                        uj7Var = (uj7) ck7Var2.f4584i;
                                    }
                                    return dc9.f5870a;
                                }
                                uj7Var = uj7VarM9657d;
                                m83Var2.mo5o(md2Var, uj7Var2);
                                long j6 = j2;
                                oo4 oo4Var = oo4VarM5812s;
                                if (z) {
                                    j3 = jM7889E;
                                    try {
                                        if (bc1.m1006d(j6) <= 0.0f || fM7751j2 <= f10) {
                                            oa1Var = oa1VarMo194y0;
                                            j4 = j5;
                                            fArr3 = fArr2;
                                            list2 = list4;
                                        } else {
                                            md2Var.mo194y0().m7923v().mo9350s(uj7Var2, c0617qm);
                                            fArr3 = fArr2;
                                            List list5 = list4;
                                            oa1Var = oa1VarMo194y0;
                                            try {
                                                try {
                                                    md2.m7146Y(md2Var, j6, 0L, j5, 0.0f, null, null, 122);
                                                    long j7 = j5;
                                                    int size2 = list5.size();
                                                    int i7 = 0;
                                                    while (i7 < size2) {
                                                        float f13 = fArr3[i7];
                                                        if (f13 > 0.0f) {
                                                            float f14 = (fM7751j2 + f13) - (fM7751j2 * f13);
                                                            list3 = list5;
                                                            ob3 ob3Var = (ob3) list3.get(i7);
                                                            uj7 uj7Var5 = ob3Var.f25138a;
                                                            float f15 = uj7Var5.f35799a;
                                                            float f16 = uj7Var5.f35800b;
                                                            ((ct7) md2Var.mo194y0().f25076j).m2131x(f15, f16);
                                                            try {
                                                                f5 = f16;
                                                                f6 = f15;
                                                                try {
                                                                    qr4.m8914q(md2Var, ob3Var.f25139b, bc1.f2451e, f13 / f14, 24);
                                                                    ((ct7) md2Var.mo194y0().f25076j).m2131x(-f6, -f5);
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    ((ct7) md2Var.mo194y0().f25076j).m2131x(-f6, -f5);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                f5 = f16;
                                                                f6 = f15;
                                                            }
                                                        } else {
                                                            list3 = list5;
                                                        }
                                                        i7++;
                                                        j7 = j7;
                                                        list5 = list3;
                                                    }
                                                    list2 = list5;
                                                    j4 = j7;
                                                    md2Var.mo194y0().m7923v().mo9349q();
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    j3 = j3;
                                                    md2Var.mo194y0().m7923v().mo9349q();
                                                    throw th;
                                                }
                                            } catch (Throwable th4) {
                                                md2Var.mo194y0().m7923v().mo9349q();
                                                throw th4;
                                            }
                                        }
                                        md2Var.mo194y0().m7923v().mo9350s(uj7Var2, c0617qm2);
                                        float f17 = -f9;
                                        try {
                                            ((ct7) md2Var.mo194y0().f25076j).m2131x(0.0f, f17);
                                            List list6 = list2;
                                            try {
                                                md2.m7144Q0(md2Var, oo4Var, 0L, j4, fM7751j2, null, null, 0, 114);
                                                ((ct7) md2Var.mo194y0().f25076j).m2131x(-0.0f, -f17);
                                                int size3 = list6.size();
                                                for (int i8 = 0; i8 < size3; i8++) {
                                                    if (fArr3[i8] > 0.0f) {
                                                        ob3 ob3Var2 = (ob3) list6.get(i8);
                                                        uj7 uj7Var6 = ob3Var2.f25138a;
                                                        float f18 = uj7Var6.f35799a;
                                                        float f19 = uj7Var6.f35800b;
                                                        ((ct7) md2Var.mo194y0().f25076j).m2131x(f18, f19);
                                                        try {
                                                            qr4.m8914q(md2Var, ob3Var2.f25139b, bc1.f2451e, fArr3[i8], 56);
                                                            ((ct7) md2Var.mo194y0().f25076j).m2131x(-f18, -f19);
                                                        } catch (Throwable th5) {
                                                            ((ct7) md2Var.mo194y0().f25076j).m2131x(-f18, -f19);
                                                            throw th5;
                                                        }
                                                    }
                                                }
                                                md2Var.mo194y0().m7923v().mo9349q();
                                                try {
                                                    md2Var.mo194y0().m7923v().mo9349q();
                                                    ov6.m8194v(oa1Var, j3);
                                                    return dc9.f5870a;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j3 = j3;
                                                    ov6.m8194v(oa1Var, j3);
                                                    throw th;
                                                }
                                            } catch (Throwable th7) {
                                                try {
                                                    ((ct7) md2Var.mo194y0().f25076j).m2131x(-0.0f, -f17);
                                                    throw th7;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    try {
                                                        md2Var.mo194y0().m7923v().mo9349q();
                                                        throw th;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        md2Var.mo194y0().m7923v().mo9349q();
                                                        throw th;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        oa1Var = oa1VarMo194y0;
                                    }
                                } else {
                                    try {
                                        if (bc1.m1006d(j6) > 0.0f) {
                                            oa1Var2 = oa1VarMo194y0;
                                            j3 = jM7889E;
                                            try {
                                                md2.m7146Y(md2Var, j6, 0L, j5, 0.0f, null, null, 122);
                                            } catch (Throwable th12) {
                                                th = th12;
                                                oa1Var = oa1Var2;
                                                j3 = j3;
                                                try {
                                                    md2Var.mo194y0().m7923v().mo9349q();
                                                    throw th;
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                }
                                            }
                                        } else {
                                            j3 = jM7889E;
                                            oa1Var2 = oa1VarMo194y0;
                                        }
                                        float f20 = -f9;
                                        ((ct7) md2Var.mo194y0().f25076j).m2131x(0.0f, f20);
                                        try {
                                            md2.m7144Q0(md2Var, oo4Var, 0L, j5, fM7751j2, null, null, 6, 50);
                                            ((ct7) md2Var.mo194y0().f25076j).m2131x(-0.0f, -f20);
                                            try {
                                                md2Var.mo194y0().m7923v().mo9349q();
                                                oa1Var = oa1Var2;
                                                ov6.m8194v(oa1Var, j3);
                                                return dc9.f5870a;
                                            } catch (Throwable th14) {
                                                th = th14;
                                                oa1Var = oa1Var2;
                                                j3 = j3;
                                                ov6.m8194v(oa1Var, j3);
                                                throw th;
                                            }
                                        } catch (Throwable th15) {
                                            ((ct7) md2Var.mo194y0().f25076j).m2131x(-0.0f, -f20);
                                            throw th15;
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        j3 = jM7889E;
                                        oa1Var2 = oa1VarMo194y0;
                                    }
                                }
                            } catch (Throwable th17) {
                                th = th17;
                                j3 = jM7889E;
                                oa1Var = oa1VarMo194y0;
                            }
                            ((ct7) oa1VarMo194y0.f25076j).m2114d(f2, f3, f4, fMin, 1);
                            md2Var.mo194y0().m7923v().mo9350s(uj7Var2, c0617qm);
                        } catch (Throwable th18) {
                            th = th18;
                            j3 = jM7889E;
                            oa1Var = oa1VarMo194y0;
                        }
                        uj7Var2 = uj7Var;
                        f2 = uj7Var2.f35799a;
                        f3 = uj7Var2.f35800b;
                        f4 = uj7Var2.f35801c;
                        fMin = Math.min(uj7Var2.f35802d, Float.intBitsToFloat(i2) - f9);
                        oa1VarMo194y0 = md2Var.mo194y0();
                        jM7889E = oa1VarMo194y0.m7889E();
                        oa1VarMo194y0.m7923v().mo9341i();
                        ov6.m8194v(oa1Var, j3);
                        throw th;
                    }
                };
            }
        }
        return new me8((byte) 7);
    }

    /* JADX INFO: renamed from: q */
    public static m83 m10906q(long j, final dd3 dd3Var, final dd3 dd3Var2, float f, long j2, List list, final long j3, float f2, w73 w73Var, int i) {
        int i2 = i & 32;
        wn2 wn2Var = wn2.f38991i;
        List list2 = i2 != 0 ? wn2Var : list;
        final boolean z = (i & 128) == 0;
        float f3 = (i & 256) != 0 ? 0.65f : f2;
        w73 sk8Var = (i & 512) != 0 ? new sk8((byte) 21) : w73Var;
        dd3Var.getClass();
        dd3Var2.getClass();
        fd3 fd3Var = dd3Var2.f5889a;
        if (Float.intBitsToFloat((int) (j >> 32)) <= 0.0f || Float.intBitsToFloat((int) (j & 4294967295L)) <= 0.0f) {
            return new me8((byte) 9);
        }
        gy0 gy0Var = new gy0(f, f, 0);
        final boolean z2 = Build.VERSION.SDK_INT >= 31;
        if (!z2) {
            gy0Var = null;
        }
        if (!z14.m12812k(fd3Var.mo3431e(), gy0Var)) {
            fd3Var.mo3415E(gy0Var);
        }
        if (fd3Var.mo3438l() != 1) {
            fd3Var.mo3418H(1);
        }
        final float fCeil = (float) Math.ceil(f * 3.0f);
        final bk7 bk7Var = new bk7();
        bk7Var.f2804i = 0L;
        final bk7 bk7Var2 = new bk7();
        bk7Var2.f2804i = 0L;
        return m10905p(j, j2, z2 ? list2 : wn2Var, f3, sk8Var, new m83() { // from class: p09
            @Override // p000.m83
            /* JADX INFO: renamed from: o */
            public final Object mo5o(Object obj, Object obj2) {
                final int i3;
                dd3 dd3Var3;
                final int i4;
                md2 md2Var = (md2) obj;
                uj7 uj7Var = (uj7) obj2;
                md2Var.getClass();
                uj7Var.getClass();
                if (z2) {
                    final dd3 dd3Var4 = dd3Var;
                    long j4 = dd3Var4.f5909u;
                    float f4 = (int) (j4 >> 32);
                    float f5 = (int) (j4 & 4294967295L);
                    float f6 = uj7Var.f35799a;
                    float f7 = fCeil;
                    int iFloor = (int) Math.floor(nv4.m7751j(f6 - f7, 0.0f, f4));
                    int iFloor2 = (int) Math.floor(nv4.m7751j(uj7Var.f35800b - f7, 0.0f, f5));
                    long j5 = (((long) iFloor2) & 4294967295L) | (((long) iFloor) << 32);
                    final long jCeil = (((long) (((int) Math.ceil(nv4.m7751j(uj7Var.f35801c + f7, 0.0f, f4))) - iFloor)) << 32) | (((long) (((int) Math.ceil(nv4.m7751j(uj7Var.f35802d + f7, 0.0f, f5))) - iFloor2)) & 4294967295L);
                    if (((int) (jCeil >> 32)) > 0 && ((int) (4294967295L & jCeil)) > 0) {
                        boolean z3 = z;
                        bk7 bk7Var3 = bk7Var2;
                        bk7 bk7Var4 = bk7Var;
                        dd3 dd3Var5 = dd3Var2;
                        if (!z3 && x04.m11749a(bk7Var3.f2804i, jCeil) && p04.m8246b(bk7Var4.f2804i, j5)) {
                            i3 = iFloor;
                            dd3Var3 = dd3Var5;
                            i4 = iFloor2;
                        } else {
                            i3 = iFloor;
                            dd3Var3 = dd3Var5;
                            final long j6 = j3;
                            i4 = iFloor2;
                            md2Var.mo7156x(jCeil, new y73() { // from class: q09
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj3) {
                                    int i5 = i3;
                                    int i6 = i4;
                                    dd3 dd3Var6 = dd3Var4;
                                    md2 md2Var2 = (md2) obj3;
                                    md2Var2.getClass();
                                    long j7 = j6;
                                    if (bc1.m1006d(j7) > 0.0f) {
                                        md2.m7146Y(md2Var2, j7, 0L, 0L, 0.0f, null, null, 126);
                                    }
                                    long j8 = jCeil;
                                    float f8 = (int) (j8 >> 32);
                                    float f9 = (int) (j8 & 4294967295L);
                                    oa1 oa1VarMo194y0 = md2Var2.mo194y0();
                                    long jM7889E = oa1VarMo194y0.m7889E();
                                    oa1VarMo194y0.m7923v().mo9341i();
                                    try {
                                        ((ct7) oa1VarMo194y0.f25076j).m2114d(0.0f, 0.0f, f8, f9, 1);
                                        float f10 = -i5;
                                        float f11 = -i6;
                                        ((ct7) md2Var2.mo194y0().f25076j).m2131x(f10, f11);
                                        try {
                                            b04.m781s(md2Var2, dd3Var6);
                                            ((ct7) md2Var2.mo194y0().f25076j).m2131x(-f10, -f11);
                                            ov6.m8194v(oa1VarMo194y0, jM7889E);
                                            return dc9.f5870a;
                                        } catch (Throwable th) {
                                            ((ct7) md2Var2.mo194y0().f25076j).m2131x(-f10, -f11);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        ov6.m8194v(oa1VarMo194y0, jM7889E);
                                        throw th2;
                                    }
                                }
                            }, dd3Var3);
                            bk7Var4.f2804i = j5;
                            bk7Var3.f2804i = jCeil;
                        }
                        float f8 = i3;
                        float f9 = i4;
                        ((ct7) md2Var.mo194y0().f25076j).m2131x(f8, f9);
                        try {
                            b04.m781s(md2Var, dd3Var3);
                        } finally {
                            ((ct7) md2Var.mo194y0().f25076j).m2131x(-f8, -f9);
                        }
                    }
                }
                return dc9.f5870a;
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static final String m10907r(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21287F8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21231Bc, new Object[0]);
        }
        if (!(uk5Var instanceof pk5)) {
            return jd4.m5641b(mc4.f21490T1, new Object[0]);
        }
        int i = ((pk5) uk5Var).f27406i;
        if (i != 403) {
            return i != 404 ? jd4.m5641b(mc4.f21490T1, new Object[0]) : jd4.m5641b(mc4.f21393M9, new Object[0]);
        }
        return jd4.m5641b(mc4.f21607ae, new Object[0]);
    }

    /* JADX INFO: renamed from: s */
    public static final ArrayList m10908s(t14 t14Var) {
        t14Var.getClass();
        te4 te4VarMo5149B0 = ((xu4) t14Var).mo5149B0();
        boolean zM10911v = m10911v(te4VarMo5149B0);
        ne5 ne5Var = (ne5) te4VarMo5149B0.m10246o();
        kf5 kf5Var = (kf5) ne5Var.f23723j;
        ArrayList arrayList = new ArrayList(kf5Var.f17778k);
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var = (te4) ne5Var.get(i2);
            arrayList.add(zM10911v ? te4Var.m10243l() : te4Var.m10244m());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static ji5 m10909t(ok9 ok9Var) {
        ny3 ny3Var = ki5.f17933a;
        ir1 ir1Var = ir1.f15048b;
        ny3Var.getClass();
        ir1Var.getClass();
        s58 s58Var = new s58(ok9Var, ny3Var, ir1Var);
        p91 p91VarM3566a = fk7.m3566a(ji5.class);
        String strM8337c = p91VarM3566a.m8337c();
        if (strM8337c != null) {
            return (ji5) s58Var.m9604M(p91VarM3566a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM8337c));
        }
        fr2.m3618q("Local and anonymous classes can not be ViewModels");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x06d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public static final List m10910u(List list) {
        List list2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        na4 na4Var;
        na4 na4Var2;
        Object jp1Var;
        Object next;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<gp8> list3 = ((z47) it.next()).f42859a;
            ArrayList arrayList2 = new ArrayList(yb1.m12566V(list3, 10));
            for (gp8 gp8Var : list3) {
                arrayList2.add(new gp8(gp8Var.f11608a, gp8Var.f11609b / list.size()));
            }
            xb1.m12045Y(arrayList, arrayList2);
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            bf2.m1136e();
            return null;
        }
        Object next2 = it2.next();
        float f7 = 0.0f;
        if (it2.hasNext()) {
            gp8 gp8Var2 = (gp8) next2;
            na4 na4Var3 = gp8Var2.f11608a;
            float f8 = gp8Var2.f11609b;
            list2 = null;
            int size = arrayList.size();
            int i = 0;
            double dPow = 0.0d;
            f = 0.35f;
            f2 = 0.65f;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gp8 gp8Var3 = (gp8) obj;
                dPow += (double) (gp8Var3.f11609b * ((float) Math.pow(Math.max(f7, m10899j(na4Var3, gp8Var3.f11608a)), 3.0d)));
                na4Var3 = na4Var3;
                f7 = 0.0f;
            }
            na4 na4Var4 = na4Var3;
            float f9 = 0.45f;
            float f10 = 0.55f;
            float fM10871C = ((m10871C(0.12f, 0.37f, na4Var4.f23479a) * 0.45f) + 0.55f) * ((m10871C(0.008f, 0.075f, na4Var4.m7453a()) * 0.65f) + 0.35f) * ((((float) dPow) * 0.45f) + ((float) Math.pow(f8, 0.6200000047683716d)));
            while (true) {
                Object next3 = it2.next();
                gp8 gp8Var4 = (gp8) next3;
                float f11 = f9;
                na4 na4Var5 = gp8Var4.f11608a;
                float f12 = gp8Var4.f11609b;
                float f13 = f10;
                int size2 = arrayList.size();
                double dPow2 = 0.0d;
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    gp8 gp8Var5 = (gp8) obj2;
                    dPow2 += (double) (gp8Var5.f11609b * ((float) Math.pow(Math.max(0.0f, m10899j(na4Var5, gp8Var5.f11608a)), 3.0d)));
                    it2 = it2;
                    next2 = next2;
                }
                Iterator it3 = it2;
                Object obj3 = next2;
                float fM10871C2 = ((m10871C(0.12f, 0.37f, na4Var5.f23479a) * f11) + f13) * ((m10871C(0.008f, 0.075f, na4Var5.m7453a()) * 0.65f) + 0.35f) * ((((float) dPow2) * f11) + ((float) Math.pow(f12, 0.6200000047683716d)));
                if (Float.compare(fM10871C, fM10871C2) < 0) {
                    fM10871C = fM10871C2;
                    next2 = next3;
                } else {
                    next2 = obj3;
                }
                if (!it3.hasNext()) {
                    break;
                }
                it2 = it3;
                f10 = f13;
                f9 = f11;
            }
        } else {
            list2 = null;
            f = 0.35f;
            f2 = 0.65f;
        }
        na4 na4Var6 = ((gp8) next2).f11608a;
        Iterator it4 = arrayList.iterator();
        if (!it4.hasNext()) {
            bf2.m1136e();
            return list2;
        }
        Object next4 = it4.next();
        if (it4.hasNext()) {
            gp8 gp8Var6 = (gp8) next4;
            na4 na4Var7 = gp8Var6.f11608a;
            float f14 = gp8Var6.f11609b;
            float fM7453a = na4Var7.m7453a();
            float f15 = na4Var7.f23479a;
            float f16 = 0.09f;
            float f17 = 0.8f;
            f3 = 0.2f;
            float f18 = 0.98f;
            float fM10871C3 = (1.0f - (m10871C(0.82f, 0.98f, f15) * f2)) * ((m10871C(0.11f, 0.37f, f15) * 0.66f) + 0.34f) * ((m10871C(0.008f, 0.09f, fM7453a) * 0.8f) + 0.2f);
            f4 = 1.0f;
            float fPow = (float) Math.pow(Math.max(0.0f, m10899j(na4Var6, na4Var7)), 4.0d);
            float f19 = 0.92f;
            float fSqrt = ((fPow * 0.92f) + 0.08f) * ((float) Math.sqrt(f14)) * fM10871C3;
            float f20 = 0.32f;
            float f21 = (f15 + 0.32f) * fSqrt;
            while (true) {
                Object next5 = it4.next();
                gp8 gp8Var7 = (gp8) next5;
                na4 na4Var8 = gp8Var7.f11608a;
                float f22 = gp8Var7.f11609b;
                float f23 = f20;
                float fM7453a2 = na4Var8.m7453a();
                float f24 = f19;
                float f25 = na4Var8.f23479a;
                float f26 = f17;
                float fPow2 = (f25 + f23) * ((((float) Math.pow(Math.max(0.0f, m10899j(na4Var6, na4Var8)), 4.0d)) * f24) + 0.08f) * ((float) Math.sqrt(f22)) * (1.0f - (m10871C(0.82f, f18, f25) * f2)) * ((m10871C(0.11f, 0.37f, f25) * 0.66f) + 0.34f) * ((m10871C(0.008f, f16, fM7453a2) * f26) + 0.2f);
                if (Float.compare(f21, fPow2) < 0) {
                    next4 = next5;
                    f21 = fPow2;
                }
                if (!it4.hasNext()) {
                    break;
                }
                f20 = f23;
                f19 = f24;
                f17 = f26;
                f18 = 0.98f;
                f16 = 0.09f;
            }
        } else {
            f3 = 0.2f;
            f4 = 1.0f;
        }
        na4 na4Var9 = ((gp8) next4).f11608a;
        Iterator it5 = arrayList.iterator();
        if (!it5.hasNext()) {
            bf2.m1136e();
            return list2;
        }
        Object next6 = it5.next();
        if (it5.hasNext()) {
            gp8 gp8Var8 = (gp8) next6;
            na4 na4Var10 = gp8Var8.f11608a;
            float f27 = gp8Var8.f11609b;
            float fM10899j = (f4 - m10899j(na4Var6, na4Var10)) * 0.5f;
            f5 = 0.25f;
            float fM10871C4 = ((m10871C(0.008f, 0.048f, na4Var10.m7453a()) * 0.84f) + 0.16f) * m10871C(0.002f, 0.02f, f27) * ((float) Math.sqrt(f27));
            float f28 = na4Var10.f23479a;
            float f29 = 0.53f;
            f6 = 0.5f;
            float fM10871C5 = ((m10871C(0.18f, 0.53f, f28) * f2) + f) * fM10871C4 * ((float) Math.pow((fM10899j * 0.75f) + 0.25f, 2.0d));
            while (true) {
                Object next7 = it5.next();
                gp8 gp8Var9 = (gp8) next7;
                na4 na4Var11 = gp8Var9.f11608a;
                float f30 = gp8Var9.f11609b;
                float fM10871C6 = ((m10871C(0.18f, f29, na4Var11.f23479a) * f2) + f) * ((m10871C(0.008f, 0.048f, na4Var11.m7453a()) * 0.84f) + 0.16f) * m10871C(0.002f, 0.02f, f30) * ((float) Math.sqrt(f30)) * ((float) Math.pow(((f4 - m10899j(na4Var6, na4Var11)) * 0.5f * 0.75f) + 0.25f, 2.0d));
                if (Float.compare(fM10871C5, fM10871C6) < 0) {
                    next6 = next7;
                    fM10871C5 = fM10871C6;
                }
                if (!it5.hasNext()) {
                    break;
                }
                f29 = 0.53f;
            }
        } else {
            f6 = 0.5f;
            f5 = 0.25f;
        }
        gp8 gp8Var10 = (gp8) next6;
        int size3 = arrayList.size();
        float f31 = 0.0f;
        float f32 = 0.0f;
        int i3 = 0;
        float f33 = 0.0f;
        while (i3 < size3) {
            Object obj4 = arrayList.get(i3);
            i3++;
            gp8 gp8Var11 = (gp8) obj4;
            na4 na4Var12 = gp8Var11.f11608a;
            float fM10871C7 = (f4 - m10871C(0.18f, 0.48f, Math.abs(gp8Var10.f11608a.f23479a - na4Var12.f23479a))) * gp8Var11.f11609b * ((float) Math.pow(Math.max(0.0f, m10899j(gp8Var10.f11608a, na4Var12)), 3.0d));
            f33 += fM10871C7;
            f31 += na4Var12.f23480b * fM10871C7;
            f32 += fM10871C7 * na4Var12.f23481c;
        }
        if (f33 > 0.0f) {
            na4 na4Var13 = gp8Var10.f11608a;
            na4Var = new na4(na4Var13.f23479a, ((f31 / f33) + na4Var13.f23480b) * f6, ((f32 / f33) + na4Var13.f23481c) * f6);
        } else {
            na4Var = gp8Var10.f11608a;
        }
        Iterator it6 = list.iterator();
        double d = 0.0d;
        while (it6.hasNext()) {
            z47 z47Var = (z47) it6.next();
            z47Var.getClass();
            d += (double) z47Var.f42862d;
        }
        float size4 = ((float) d) / list.size();
        Iterator it7 = list.iterator();
        double d2 = 0.0d;
        while (it7.hasNext()) {
            z47 z47Var2 = (z47) it7.next();
            z47Var2.getClass();
            d2 += (double) z47Var2.f42860b;
        }
        float fM10871C8 = m10871C(0.105f, 0.52f, (0.36f * size4) + ((((float) d2) / list.size()) * 0.64f));
        Iterator it8 = list.iterator();
        double d3 = 0.0d;
        while (it8.hasNext()) {
            z47 z47Var3 = (z47) it8.next();
            z47Var3.getClass();
            d3 += (double) z47Var3.f42863e;
        }
        float size5 = ((float) d3) / list.size();
        float f34 = 0.6f;
        float f35 = (f4 - (size5 * 0.6f)) * fM10871C8;
        Iterator it9 = list.iterator();
        double d4 = 0.0d;
        while (it9.hasNext()) {
            z47 z47Var4 = (z47) it9.next();
            z47Var4.getClass();
            d4 += (double) z47Var4.f42861c;
        }
        float fM10871C9 = m10871C(0.08f, 0.56f, size4 - (((float) d4) / list.size()));
        Iterator it10 = list.iterator();
        double d5 = 0.0d;
        while (it10.hasNext()) {
            z47 z47Var5 = (z47) it10.next();
            z47Var5.getClass();
            d5 += (double) z47Var5.f42865g;
        }
        float size6 = ((float) d5) / list.size();
        float fM10871C10 = ((m10871C(0.0f, 0.58f, f35) * 0.94f) + 0.06f) * ((m10871C(0.006f, 0.039f, size6) * 1.25f) + 0.42f);
        float fM10871C11 = (m10871C(0.008f, 0.085f, Math.max(gp8Var10.f11609b, f33)) * 0.1f) + 0.9f;
        Iterator it11 = list.iterator();
        double d6 = 0.0d;
        while (it11.hasNext()) {
            z47 z47Var6 = (z47) it11.next();
            z47Var6.getClass();
            d6 += (double) z47Var6.f42864f;
        }
        float size7 = f4 - ((((float) d6) / list.size()) * 0.27f);
        float f36 = 0.14f;
        float fM10871C12 = (m10871C(0.008f, 0.045f, size6) * 0.14f) + 0.86f;
        if (list.size() > 1) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it12 = list.iterator();
            while (it12.hasNext()) {
                List list4 = ((z47) it12.next()).f42859a;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : list4) {
                    float f37 = f34;
                    gp8 gp8Var12 = (gp8) obj5;
                    float f38 = f36;
                    float f39 = gp8Var12.f11609b;
                    na4 na4Var14 = gp8Var12.f11608a;
                    if (f39 >= 0.025f && na4Var14.m7453a() >= 0.025f && na4Var14.f23479a > f38) {
                        arrayList4.add(obj5);
                    }
                    f34 = f37;
                    f36 = f38;
                }
                float f40 = f34;
                float f41 = f36;
                Iterator it13 = arrayList4.iterator();
                if (it13.hasNext()) {
                    next = it13.next();
                    if (it13.hasNext()) {
                        float fM10904o = m10904o((gp8) next);
                        do {
                            Object next8 = it13.next();
                            float fM10904o2 = m10904o((gp8) next8);
                            next = next;
                            if (Float.compare(fM10904o, fM10904o2) < 0) {
                                next = next8;
                                fM10904o = fM10904o2;
                            }
                        } while (it13.hasNext());
                    }
                } else {
                    next = list2;
                }
                gp8 gp8Var13 = (gp8) next;
                if (gp8Var13 != null) {
                    arrayList3.add(gp8Var13);
                }
                f34 = f40;
                f36 = f41;
            }
            float f42 = f34;
            if (arrayList3.size() >= 2) {
                Iterator it14 = arrayList3.iterator();
                if (!it14.hasNext()) {
                    bf2.m1136e();
                    return list2;
                }
                Object next9 = it14.next();
                if (it14.hasNext()) {
                    gp8 gp8Var14 = (gp8) next9;
                    float f43 = 0.4f;
                    float fMax = ((Math.max(0.0f, m10899j(na4Var6, gp8Var14.f11608a)) * 0.4f) + f42) * m10904o(gp8Var14);
                    while (true) {
                        Object next10 = it14.next();
                        float f44 = f43;
                        gp8 gp8Var15 = (gp8) next10;
                        float fMax2 = ((Math.max(0.0f, m10899j(na4Var6, gp8Var15.f11608a)) * f44) + f42) * m10904o(gp8Var15);
                        if (Float.compare(fMax, fMax2) < 0) {
                            next9 = next10;
                            fMax = fMax2;
                        }
                        if (!it14.hasNext()) {
                            break;
                        }
                        f43 = f44;
                    }
                }
                na4 na4Var15 = ((gp8) next9).f11608a;
                Iterator it15 = arrayList3.iterator();
                if (!it15.hasNext()) {
                    bf2.m1136e();
                    return list2;
                }
                Object next11 = it15.next();
                if (it15.hasNext()) {
                    gp8 gp8Var16 = (gp8) next11;
                    float fM10899j2 = (f4 - m10899j(na4Var15, gp8Var16.f11608a)) * m10904o(gp8Var16);
                    do {
                        Object next12 = it15.next();
                        gp8 gp8Var17 = (gp8) next12;
                        float fM10899j3 = (f4 - m10899j(na4Var15, gp8Var17.f11608a)) * m10904o(gp8Var17);
                        if (Float.compare(fM10899j2, fM10899j3) < 0) {
                            next11 = next12;
                            fM10899j2 = fM10899j3;
                        }
                    } while (it15.hasNext());
                }
                na4 na4Var16 = ((gp8) next11).f11608a;
                if (f4 - m10899j(na4Var15, na4Var16) < f3) {
                    na4Var2 = na4Var;
                    jp1Var = list2;
                } else {
                    Iterator it16 = arrayList3.iterator();
                    if (!it16.hasNext()) {
                        bf2.m1136e();
                        return list2;
                    }
                    Object next13 = it16.next();
                    if (it16.hasNext()) {
                        gp8 gp8Var18 = (gp8) next13;
                        float fM10904o3 = m10904o(gp8Var18);
                        na4 na4Var17 = gp8Var18.f11608a;
                        float fMin = Math.min(f4 - m10899j(na4Var15, na4Var17), f4 - m10899j(na4Var16, na4Var17)) * fM10904o3;
                        while (true) {
                            Object next14 = it16.next();
                            gp8 gp8Var19 = (gp8) next14;
                            float fM10904o4 = m10904o(gp8Var19);
                            na4 na4Var18 = gp8Var19.f11608a;
                            na4Var2 = na4Var;
                            float fMin2 = Math.min(f4 - m10899j(na4Var15, na4Var18), f4 - m10899j(na4Var16, na4Var18)) * fM10904o4;
                            if (Float.compare(fMin, fMin2) < 0) {
                                fMin = fMin2;
                                next13 = next14;
                            }
                            if (!it16.hasNext()) {
                                break;
                            }
                            na4Var = na4Var2;
                        }
                    } else {
                        na4Var2 = na4Var;
                    }
                    na4 na4Var19 = ((gp8) next13).f11608a;
                    float fMin3 = Math.min(f4 - m10899j(na4Var15, na4Var19), f4 - m10899j(na4Var16, na4Var19));
                    na4 na4Var20 = na4Var19;
                    if (fMin3 <= f5) {
                        na4Var20 = list2;
                    }
                    if (na4Var20 == 0) {
                        na4Var20 = na4Var6;
                    }
                    jp1Var = new jp1(na4Var20, na4Var15, na4Var16);
                }
            } else {
                na4Var2 = na4Var;
                jp1Var = list2;
            }
        } else {
            na4Var2 = na4Var;
            jp1Var = list2;
        }
        jp1 jp1Var2 = jp1Var;
        na4 na4VarM10883O = m10883O(na4Var6, (0.029f * f35) + 0.128f, 0.015f, 0.28f * fM10871C10);
        if (jp1Var2 != 0) {
            na4Var6 = jp1Var2.f16576a;
        }
        na4 na4VarM10883O2 = m10883O(na4Var6, (f35 * 0.157f * size7) + 0.157f, jp1Var2 == 0 ? 0.044f : 0.065f, 0.68f * fM10871C10);
        if (jp1Var2 != 0) {
            na4Var9 = jp1Var2.f16577b;
        }
        return zl5.m13005E(na4VarM10883O, na4VarM10883O2, m10883O(na4Var9, (((0.033f * fM10871C9) + 0.3f) * f35 * fM10871C12 * size7) + 0.17f, 0.073f, 1.15f * fM10871C10), m10883O(jp1Var2 != 0 ? jp1Var2.f16578c : na4Var2, (((fM10871C9 * 0.035f) + 0.302f) * f35 * fM10871C12 * fM10871C11 * size7) + 0.166f, 0.069f, fM10871C10));
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m10911v(te4 te4Var) {
        int iOrdinal = te4Var.f33829O.f40186d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            fr2.m3615n();
                            return false;
                        }
                        te4 te4VarM10252u = te4Var.m10252u();
                        if (te4VarM10252u != null) {
                            return m10911v(te4VarM10252u);
                        }
                        fr2.m3618q("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m10912w(yu8 yu8Var, boolean z) {
        be4 be4VarM9870c;
        sj4 sj4Var = yu8Var.f42384d;
        if (sj4Var == null || (be4VarM9870c = sj4Var.m9870c()) == null) {
            return false;
        }
        return qr4.m8904g(yu8Var.m12730j(z), qr4.m8895K(be4VarM9870c));
    }

    /* JADX INFO: renamed from: x */
    public static final float[] m10913x(List list) {
        list.getClass();
        float[] fArr = new float[12];
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            float[] fArrM10914y = m10914y((na4) obj);
            for (int i3 = 0; i3 < 3; i3++) {
                fArr[(i * 3) + i3] = nv4.m7751j(fArrM10914y[i3], 0.0f, 1.0f);
            }
            i = i2;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: y */
    public static final float[] m10914y(na4 na4Var) {
        float f = na4Var.f23479a;
        float f2 = na4Var.f23480b;
        float f3 = (0.39633778f * f2) + f;
        float f4 = na4Var.f23481c;
        float fPow = (float) Math.pow((0.21580376f * f4) + f3, 3.0d);
        float f5 = na4Var.f23479a;
        float fPow2 = (float) Math.pow((f5 - (0.10556135f * f2)) - (0.06385417f * f4), 3.0d);
        float fPow3 = (float) Math.pow((f5 - (f2 * 0.08948418f)) - (f4 * 1.2914855f), 3.0d);
        return new float[]{(0.23096994f * fPow3) + ((4.0767417f * fPow) - (3.3077116f * fPow2)), ((2.6097574f * fPow2) + ((-1.268438f) * fPow)) - (0.3413194f * fPow3), (fPow3 * 1.7076147f) + ((fPow * (-0.00419609f)) - (fPow2 * 0.7034186f))};
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0081 -> B:24:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: z */
    public static final java.lang.Object m10915z(p000.qq7 r7, int r8, p000.m83 r9, p000.pn1 r10) {
        /*
            boolean r0 = r10 instanceof p000.ns6
            if (r0 == 0) goto L13
            r0 = r10
            ns6 r0 = (p000.ns6) r0
            int r1 = r0.f24308r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24308r = r1
            goto L18
        L13:
            ns6 r0 = new ns6
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f24307q
            int r1 = r0.f24308r
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L36
            if (r1 != r3) goto L30
            int r7 = r0.f24306p
            int r8 = r0.f24305o
            int r9 = r0.f24304n
            java.util.ArrayList r1 = r0.f24303m
            m83 r4 = r0.f24302l
            p000.yy4.m12769w(r10)
            goto L84
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r2
        L36:
            p000.yy4.m12769w(r10)
            qq7 r7 = m10885Q(r7, r3)
            boolean r10 = r7 instanceof p000.nq7
            if (r10 == 0) goto L42
            return r7
        L42:
            r7.getClass()
            pq7 r7 = (p000.pq7) r7
            java.lang.Object r7 = r7.f27693a
            kx5 r7 = (p000.kx5) r7
            java.util.List r10 = r7.f18780a
            java.util.ArrayList r10 = p000.xb1.m12042V0(r10)
            int r1 = r7.f18784e
            int r1 = java.lang.Math.min(r8, r1)
            r4 = 2
            if (r4 > r1) goto Lab
            r7 = r1
            r1 = r10
            r10 = r9
            r9 = r8
            r8 = r4
        L5f:
            qo1 r4 = r0.f27540j
            r4.getClass()
            p000.b04.m782t(r4)
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r8)
            r0.f24302l = r10
            r0.f24303m = r1
            r0.f24304n = r9
            r0.f24305o = r8
            r0.f24306p = r7
            r0.f24308r = r3
            java.lang.Object r4 = r10.mo5o(r4, r0)
            ap1 r5 = p000.ap1.f1423i
            if (r4 != r5) goto L81
            return r5
        L81:
            r6 = r4
            r4 = r10
            r10 = r6
        L84:
            qq7 r10 = (p000.qq7) r10
            qq7 r10 = m10885Q(r10, r8)
            boolean r5 = r10 instanceof p000.nq7
            if (r5 == 0) goto L8f
            return r10
        L8f:
            boolean r5 = r10 instanceof p000.pq7
            if (r5 == 0) goto La7
            pq7 r10 = (p000.pq7) r10
            java.lang.Object r10 = r10.f27693a
            kx5 r10 = (p000.kx5) r10
            java.util.List r5 = r10.f18780a
            p000.xb1.m12045Y(r1, r5)
            if (r8 == r7) goto La4
            int r8 = r8 + 1
            r10 = r4
            goto L5f
        La4:
            r7 = r10
            r10 = r1
            goto Lab
        La7:
            p000.fr2.m3615n()
            return r2
        Lab:
            pq7 r8 = new pq7
            java.util.List r9 = p000.xb1.m12040T0(r10)
            kx5 r7 = p000.kx5.m6416a(r7, r9)
            r8.<init>(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.v15.m10915z(qq7, int, m83, pn1):java.lang.Object");
    }
}
