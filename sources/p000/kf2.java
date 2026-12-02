package p000;

import android.R;
import android.content.ClipData;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kf2 {

    /* JADX INFO: renamed from: a */
    public static final float[] f17749a = new float[91];

    /* JADX INFO: renamed from: b */
    public static final bh1 f17750b = new bh1(-647883565, false, new C0044b3((byte) 21));

    /* JADX INFO: renamed from: c */
    public static final bh1 f17751c = new bh1(-433292378, false, new hm0((byte) 19));

    /* JADX INFO: renamed from: d */
    public static final bh1 f17752d = new bh1(-1280149071, false, new C0044b3((byte) 22));

    /* JADX INFO: renamed from: e */
    public static final bh1 f17753e = new bh1(-570680639, false, new C0044b3((byte) 23));

    /* JADX INFO: renamed from: f */
    public static final bh1 f17754f = new bh1(-1103577604, false, new lh1((byte) 0));

    /* JADX INFO: renamed from: g */
    public static final bh1 f17755g = new bh1(1236839461, false, new lh1((byte) 1));

    /* JADX INFO: renamed from: h */
    public static final bh1 f17756h = new bh1(1709224128, false, new mh1((byte) 19));

    /* JADX INFO: renamed from: i */
    public static final bh1 f17757i = new bh1(-1833574131, false, new mh1((byte) 20));

    /* JADX INFO: renamed from: j */
    public static final bh1 f17758j = new bh1(1541615212, false, new mh1((byte) 21));

    /* JADX INFO: renamed from: k */
    public static final bh1 f17759k = new bh1(621837259, false, new mh1((byte) 22));

    /* JADX INFO: renamed from: l */
    public static final bh1 f17760l = new bh1(1082168740, false, new mh1((byte) 23));

    /* JADX INFO: renamed from: m */
    public static final bh1 f17761m = new bh1(-1518537907, false, new mh1((byte) 24));

    /* JADX INFO: renamed from: n */
    public static final bh1 f17762n = new bh1(-494985323, false, new mh1((byte) 25));

    /* JADX INFO: renamed from: o */
    public static final bh1 f17763o = new bh1(-1691079842, false, new ph1((byte) 23));

    /* JADX INFO: renamed from: p */
    public static final bh1 f17764p = new bh1(781817379, false, new ph1((byte) 24));

    /* JADX INFO: renamed from: q */
    public static final bh1 f17765q = new bh1(-1831004064, false, new ph1((byte) 25));

    /* JADX INFO: renamed from: r */
    public static final C0470mn f17766r = new C0470mn(1000);

    /* JADX INFO: renamed from: s */
    public static final C0470mn f17767s;

    /* JADX INFO: renamed from: t */
    public static final C0470mn f17768t;

    /* JADX INFO: renamed from: u */
    public static final xs2 f17769u;

    /* JADX INFO: renamed from: v */
    public static pr3 f17770v;

    /* JADX INFO: renamed from: w */
    public static pr3 f17771w;

    static {
        new C0470mn(1007);
        f17767s = new C0470mn(1008);
        f17768t = new C0470mn(1002);
        f17769u = new xs2(0, 0, (byte) 3);
    }

    /* JADX INFO: renamed from: A */
    public static final ob5 m6216A(ob5 ob5Var, f98 f98Var, k93 k93Var, int i, int i2) {
        ob5Var.getClass();
        if ((i2 & 1) != 0) {
            f98Var = lq4.m6961v(null, k93Var, 2);
        }
        float fMo859r0 = ((e42) k93Var.m6078j(oj1.f25525h)).mo859r0(f98Var.f9050a.f25033d);
        boolean zM6064c = k93Var.m6064c(fMo859r0) | k93Var.m6064c(15.0f);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6064c || objM6051Q == obj) {
            objM6051Q = new g98(fMo859r0);
            k93Var.m6083l0(objM6051Q);
        }
        g98 g98Var = (g98) objM6051Q;
        boolean zM6074h = k93Var.m6074h(f98Var) | k93Var.m6074h(g98Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == obj) {
            objM6051Q2 = new m98(f98Var, g98Var, null, (byte) 0);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7558l(g98Var, f98Var, (m83) objM6051Q2, k93Var);
        k98 k98Var = f98Var.f9051b;
        g98Var.getClass();
        k98Var.getClass();
        l98 l98Var = new l98();
        l98Var.f19428i = g98Var;
        l98Var.f19429j = k98Var;
        return ob5Var.mo6714D(l98Var);
    }

    /* JADX INFO: renamed from: B */
    public static String m6217B(Throwable th) {
        th.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX INFO: renamed from: C */
    public static final ta1 m6218C(C0699st c0699st) {
        List list = c0699st.f32826k;
        wn2 wn2Var = wn2.f38991i;
        List list2 = list == null ? wn2Var : list;
        CharSequence charSequence = c0699st.f32825j;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            b0a b0aVar = new b0a();
            b0aVar.f1944i = Parcel.obtain();
            if (list == null) {
                list = wn2Var;
            }
            int size = list.size();
            int i = 0;
            while (i < size) {
                C0662rt c0662rt = (C0662rt) list.get(i);
                ff8 ff8Var = (ff8) c0662rt.f31100a;
                int i2 = c0662rt.f31101b;
                int i3 = c0662rt.f31102c;
                ((Parcel) b0aVar.f1944i).recycle();
                b0aVar.f1944i = Parcel.obtain();
                dw8 dw8Var = ff8Var.f9316a;
                long j = ff8Var.f9327l;
                long j2 = ff8Var.f9323h;
                int i4 = i;
                long j3 = ff8Var.f9317b;
                List list3 = list;
                int i5 = size;
                long jMo2154b = dw8Var.mo2154b();
                long j4 = bc1.f2455i;
                if (!ua9.m10669a(jMo2154b, j4)) {
                    b0aVar.m805l((byte) 1);
                    ((Parcel) b0aVar.f1944i).writeLong(ff8Var.f9316a.mo2154b());
                }
                long j5 = rx8.f31290c;
                byte b = 2;
                if (!rx8.m9444a(j3, j5)) {
                    b0aVar.m805l((byte) 2);
                    b0aVar.m807n(j3);
                }
                p13 p13Var = ff8Var.f9318c;
                if (p13Var != null) {
                    b0aVar.m805l((byte) 3);
                    ((Parcel) b0aVar.f1944i).writeInt(p13Var.f26607i);
                }
                j13 j13Var = ff8Var.f9319d;
                if (j13Var != null) {
                    int i6 = j13Var.f15492a;
                    b0aVar.m805l((byte) 4);
                    b0aVar.m805l((i6 == 0 || i6 != 1) ? (byte) 0 : (byte) 1);
                }
                k13 k13Var = ff8Var.f9320e;
                if (k13Var != null) {
                    int i7 = k13Var.f17131a;
                    b0aVar.m805l((byte) 5);
                    if (i7 == 0) {
                        b = 0;
                    } else if (i7 == 65535) {
                        b = 1;
                    } else if (i7 != 1) {
                        if (i7 == 2) {
                            b = 3;
                        } else {
                            b = 0;
                        }
                    }
                    b0aVar.m805l(b);
                }
                String str = ff8Var.f9322g;
                if (str != null) {
                    b0aVar.m805l((byte) 6);
                    ((Parcel) b0aVar.f1944i).writeString(str);
                }
                if (!rx8.m9444a(j2, j5)) {
                    b0aVar.m805l((byte) 7);
                    b0aVar.m807n(j2);
                }
                kv0 kv0Var = ff8Var.f9324i;
                if (kv0Var != null) {
                    float f = kv0Var.f18612a;
                    b0aVar.m805l((byte) 8);
                    b0aVar.m806m(f);
                }
                ew8 ew8Var = ff8Var.f9325j;
                if (ew8Var != null) {
                    b0aVar.m805l((byte) 9);
                    b0aVar.m806m(ew8Var.f8506a);
                    b0aVar.m806m(ew8Var.f8507b);
                }
                if (!ua9.m10669a(j, j4)) {
                    b0aVar.m805l((byte) 10);
                    ((Parcel) b0aVar.f1944i).writeLong(j);
                }
                ms8 ms8Var = ff8Var.f9328m;
                if (ms8Var != null) {
                    b0aVar.m805l((byte) 11);
                    ((Parcel) b0aVar.f1944i).writeInt(ms8Var.f22730a);
                }
                g78 g78Var = ff8Var.f9329n;
                if (g78Var != null) {
                    b0aVar.m805l((byte) 12);
                    ((Parcel) b0aVar.f1944i).writeLong(g78Var.f10682a);
                    long j6 = g78Var.f10683b;
                    b0aVar.m806m(Float.intBitsToFloat((int) (j6 >> 32)));
                    b0aVar.m806m(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    b0aVar.m806m(g78Var.f10684c);
                }
                SpannableString spannableString2 = spannableString;
                spannableString2.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) b0aVar.f1944i).marshall(), 0)), i2, i3, 33);
                i = i4 + 1;
                spannableString = spannableString2;
                list = list3;
                size = i5;
            }
            charSequence = spannableString;
        }
        return new ta1(ClipData.newPlainText("plain text", charSequence));
    }

    /* JADX INFO: renamed from: D */
    public static final void m6219D(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM10178u = tc5.m10178u("OffsetMapping.originalToTransformed returned invalid mapping: ", i3, " -> ", i, " is not in range of transformed text [0, ");
        sbM10178u.append(i2);
        sbM10178u.append("]");
        vy3.m11159c(sbM10178u.toString());
    }

    /* JADX INFO: renamed from: E */
    public static final void m6220E(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM10178u = tc5.m10178u("OffsetMapping.transformedToOriginal returned invalid mapping: ", i3, " -> ", i, " is not in range of original text [0, ");
        sbM10178u.append(i2);
        sbM10178u.append("]");
        vy3.m11159c(sbM10178u.toString());
    }

    /* JADX INFO: renamed from: a */
    public static final void m6221a(C0616ql c0616ql, k93 k93Var, int i) {
        k93Var.m6067d0(-1188623111);
        int i2 = (k93Var.m6074h(c0616ql) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = C0555oy.f26476p;
                k93Var.m6083l0(objM6051Q);
            }
            jt4.m5871s((y73) ((x83) objM6051Q), k93Var, 6);
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = ov6.m8183k(C0039az.class, qx7VarM1626a, null, null, k93Var);
            }
            C0039az c0039az = (C0039az) objM6051Q2;
            ef5 ef5VarM3832u = fy5.m3832u(c0039az.f1863f, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(c0039az.f1864g, k93Var, 0);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = i15.m4847q(EnumC0629qy.f29549j);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5 ef5Var = (ef5) objM6051Q3;
            EnumC0629qy enumC0629qy = (EnumC0629qy) ef5VarM3832u2.getValue();
            boolean zM6070f2 = k93Var.m6070f(ef5VarM3832u2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == obj) {
                objM6051Q4 = new C0592py(ef5VarM3832u2, ef5Var, null, (byte) 0);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7556k((m83) objM6051Q4, k93Var, enumC0629qy);
            cb7 cb7Var = oj1.f25536s;
            sd9 sd9Var = (sd9) k93Var.m6078j(cb7Var);
            boolean zM6070f3 = k93Var.m6070f(sd9Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q5 == obj) {
                objM6051Q5 = new qd4(kc4.f17596c, sd9Var);
                k93Var.m6083l0(objM6051Q5);
            }
            yb4.m12573c(new fb7[]{cb7Var.mo1659a((qd4) objM6051Q5), jc3.f16006a.mo1659a(c0616ql), qc4.f28609c.mo1659a((EnumC0218ft) ef5VarM3832u.getValue()), ec4.f7506a.mo1659a((EnumC0629qy) ef5Var.getValue())}, x11.f39557f, k93Var, 48);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0928z(c0616ql, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final BlurMaskFilter m6222b(float f) {
        return new BlurMaskFilter(f, BlurMaskFilter.Blur.NORMAL);
    }

    /* JADX INFO: renamed from: c */
    public static h42 m6223c() {
        return new h42(1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: d */
    public static final void m6224d(final String str, final y73 y73Var, final long j, final w73 w73Var, final String str2, final boolean z, k93 k93Var, final int i) {
        k93Var.m6067d0(-2122045776);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6068e(j) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6070f(str2) ? 16384 : 8192) | (k93Var.m6072g(z) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            mt7 mt7VarM8136b = ot7.m8136b(24.0f);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7966j(ob8.m7962f(lb5.f19503i, 1.0f), 64.0f, 0.0f, 2), mt7VarM8136b);
            long j2 = bc1.f2451e;
            ob5 ob5VarM6292o = kg3.m6292o(ob5VarM2814h, 1.0f, bc1.m1005c(0.2f, j2), mt7VarM8136b);
            boolean z2 = (57344 & i2) == 16384;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new C0712t5(str2, (byte) 29);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM6292o, false, (y73) objM6051Q);
            lx8 lx8Var = new lx8(j2, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j);
            u74 u74Var = new u74(0, 5, 7, 112);
            boolean z3 = (i2 & 7168) == 2048;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z3 || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0790v9(w73Var, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            gw0.m4313b(str, y73Var, ob5VarM2744b, z, lx8Var, u74Var, new s74((y73) objM6051Q2, null, null, 62), true, 0, 0, null, null, null, te8Var, e72.m2831y(-1258980973, new wj0(str, str2, (byte) 1), k93Var), k93Var, (i2 & 14) | 102236160 | (i2 & 112) | ((i2 >> 6) & 7168), 196608, 15888);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, y73Var, j, w73Var, str2, z, i) { // from class: ou3

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f26278i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ y73 f26279j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ long f26280k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ w73 f26281l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ String f26282m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ boolean f26283n;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    kf2.m6224d(this.f26278i, this.f26279j, this.f26280k, this.f26281l, this.f26282m, this.f26283n, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x0106  */
    /* JADX WARN: Code duplicated, block: B:56:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0152  */
    /* JADX WARN: Code duplicated, block: B:66:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static final void m6225e(final jv3 jv3Var, final w73 w73Var, ob5 ob5Var, final y73 y73Var, boolean z, k93 k93Var, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        final ob5 ob5Var2;
        final boolean z4;
        hj7 hj7VarM6095u;
        boolean z5;
        Object objM6051Q;
        Object obj;
        String string;
        boolean z6;
        kz2 kz2Var;
        qe8 qe8Var;
        boolean z7;
        boolean z8;
        Object objM6051Q2;
        boolean z9;
        boolean zM6070f;
        Object objM6051Q3;
        qe8 qe8Var2;
        jv3Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-1359585186);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6066d(jv3Var.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | (k93Var.m6074h(w73Var) ? 32 : 16) | 384 | (k93Var.m6074h(y73Var) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i5 |= k93Var.m6072g(z2) ? 16384 : 8192;
            }
            i4 = i5 | 1769472;
            if ((599187 & i4) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i4 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                Object[] objArr = {jv3Var.name(), Boolean.valueOf(z5)};
                objM6051Q = k93Var.m6051Q();
                obj = ti1.f33974a;
                if (objM6051Q == obj) {
                    objM6051Q = new zh3((byte) 15);
                    k93Var.m6083l0(objM6051Q);
                }
                ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
                string = nl8.m7639L0((String) ef5Var.getValue()).toString();
                if (string.length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
                qe8Var = (qe8) k93Var.m6078j(oj1.f25534q);
                boolean zM6074h = k93Var.m6074h(kz2Var) | k93Var.m6070f(qe8Var);
                if ((i4 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zM6074h | z7;
                objM6051Q2 = k93Var.m6051Q();
                if (z8 || objM6051Q2 == obj) {
                    objM6051Q2 = new C0053bc(w73Var, kz2Var, qe8Var, (byte) 25);
                    k93Var.m6083l0(objM6051Q2);
                }
                w73 w73Var2 = (w73) objM6051Q2;
                boolean zM6072g = k93Var.m6072g(z6) | k93Var.m6074h(kz2Var) | k93Var.m6070f(qe8Var);
                if ((i4 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zM6070f = zM6072g | z9 | k93Var.m6070f(string);
                objM6051Q3 = k93Var.m6051Q();
                if (!zM6070f || objM6051Q3 == obj) {
                    qe8Var2 = qe8Var;
                    Object mu3Var = new mu3(z6, y73Var, string, kz2Var, qe8Var2);
                    k93Var.m6083l0(mu3Var);
                    objM6051Q3 = mu3Var;
                } else {
                    qe8Var2 = qe8Var;
                }
                lb5 lb5Var = lb5.f19503i;
                nv3.m7736c(jv3Var, 2, w73Var2, z6, (w73) objM6051Q3, lb5Var, e72.m2831y(1490325088, new dk2((byte) 2, jv3Var, ef5Var, kz2Var, qe8Var2, z5), k93Var), k93Var, (i4 & 14) | 1769520);
                ob5Var2 = lb5Var;
                z4 = z5;
            } else {
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                z4 = z2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nu3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        kf2.m6225e(jv3Var, w73Var, ob5Var2, y73Var, z4, (k93) obj2, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i5 |= 24576;
        z2 = z;
        i4 = i5 | 1769472;
        if ((599187 & i4) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i4 & 1, z3)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            Object[] objArr2 = {jv3Var.name(), Boolean.valueOf(z5)};
            objM6051Q = k93Var.m6051Q();
            obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new zh3((byte) 15);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var2 = (ef5) cp4.m2007N(objArr2, (w73) objM6051Q, k93Var, 48);
            string = nl8.m7639L0((String) ef5Var2.getValue()).toString();
            if (string.length() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            qe8Var = (qe8) k93Var.m6078j(oj1.f25534q);
            boolean zM6074h2 = k93Var.m6074h(kz2Var) | k93Var.m6070f(qe8Var);
            if ((i4 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zM6074h2 | z7;
            objM6051Q2 = k93Var.m6051Q();
            if (z8) {
                objM6051Q2 = new C0053bc(w73Var, kz2Var, qe8Var, (byte) 25);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new C0053bc(w73Var, kz2Var, qe8Var, (byte) 25);
                k93Var.m6083l0(objM6051Q2);
            }
            w73 w73Var3 = (w73) objM6051Q2;
            boolean zM6072g2 = k93Var.m6072g(z6) | k93Var.m6074h(kz2Var) | k93Var.m6070f(qe8Var);
            if ((i4 & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            zM6070f = zM6072g2 | z9 | k93Var.m6070f(string);
            objM6051Q3 = k93Var.m6051Q();
            if (zM6070f) {
                qe8Var2 = qe8Var;
                Object mu3Var2 = new mu3(z6, y73Var, string, kz2Var, qe8Var2);
                k93Var.m6083l0(mu3Var2);
                objM6051Q3 = mu3Var2;
            } else {
                qe8Var2 = qe8Var;
                Object mu3Var3 = new mu3(z6, y73Var, string, kz2Var, qe8Var2);
                k93Var.m6083l0(mu3Var3);
                objM6051Q3 = mu3Var3;
            }
            lb5 lb5Var2 = lb5.f19503i;
            nv3.m7736c(jv3Var, 2, w73Var3, z6, (w73) objM6051Q3, lb5Var2, e72.m2831y(1490325088, new dk2((byte) 2, jv3Var, ef5Var2, kz2Var, qe8Var2, z5), k93Var), k93Var, (i4 & 14) | 1769520);
            ob5Var2 = lb5Var2;
            z4 = z5;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            z4 = z2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: nu3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    kf2.m6225e(jv3Var, w73Var, ob5Var2, y73Var, z4, (k93) obj2, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6226f(bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-709502251);
        if (k93Var.m6053T(i & 1, (i & 3) != 2)) {
            we2 we2Var = nv7.f24455a;
            lv7 lv7Var = (lv7) k93Var.m6078j(we2Var);
            jv7 jv7VarM2537H = du4.m2537H(k93Var);
            Object[] objArr = {lv7Var};
            d65 d65Var = new d65(new m84((byte) 24), new sa3(lv7Var, jv7VarM2537H, (byte) 24), (byte) 25);
            boolean zM6074h = k93Var.m6074h(lv7Var) | k93Var.m6074h(jv7VarM2537H);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new nt3(lv7Var, jv7VarM2537H, (byte) 10);
                k93Var.m6083l0(objM6051Q);
            }
            cj4 cj4Var = (cj4) cp4.m2008O(objArr, d65Var, (w73) objM6051Q, k93Var, 0);
            yb4.m12572b(we2Var.mo1659a(cj4Var), e72.m2831y(-412824043, new iw3(bh1Var, cj4Var, (byte) 5), k93Var), k93Var, 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0388kf(bh1Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m6227g(C0931z2 c0931z2, h38 h38Var) {
        c38 c38Var = h38Var.f12124d;
        xe5 xe5Var = c38Var.f3627i;
        Object objM12116g = c38Var.f3627i.m12116g(l38.f19096z);
        if (objM12116g == null) {
            objM12116g = null;
        }
        tr7 tr7Var = (tr7) objM12116g;
        if (kg3.m6297t(h38Var)) {
            if (tr7Var == null || tr7Var.f34579a != 8) {
                Object objM12116g2 = xe5Var.m12116g(b38.f2039y);
                if (objM12116g2 == null) {
                    objM12116g2 = null;
                }
                C0191f2 c0191f2 = (C0191f2) objM12116g2;
                if (c0191f2 != null) {
                    c0931z2.m12857a(new C0746u2(null, R.id.accessibilityActionPageUp, c0191f2.f8731a, null));
                }
                Object objM12116g3 = xe5Var.m12116g(b38.f2012A);
                if (objM12116g3 == null) {
                    objM12116g3 = null;
                }
                C0191f2 c0191f3 = (C0191f2) objM12116g3;
                if (c0191f3 != null) {
                    c0931z2.m12857a(new C0746u2(null, R.id.accessibilityActionPageDown, c0191f3.f8731a, null));
                }
                Object objM12116g4 = xe5Var.m12116g(b38.f2040z);
                if (objM12116g4 == null) {
                    objM12116g4 = null;
                }
                C0191f2 c0191f4 = (C0191f2) objM12116g4;
                if (c0191f4 != null) {
                    c0931z2.m12857a(new C0746u2(null, R.id.accessibilityActionPageLeft, c0191f4.f8731a, null));
                }
                Object objM12116g5 = xe5Var.m12116g(b38.f2013B);
                if (objM12116g5 == null) {
                    objM12116g5 = null;
                }
                C0191f2 c0191f5 = (C0191f2) objM12116g5;
                if (c0191f5 != null) {
                    c0931z2.m12857a(new C0746u2(null, R.id.accessibilityActionPageRight, c0191f5.f8731a, null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m6228h(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = h34.f12113a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = u36.f35052a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public static final Object m6229i(v02 v02Var, pn1 pn1Var) {
        qo3 qo3Var;
        r99 r99VarM3568c;
        if (pn1Var instanceof qo3) {
            qo3Var = (qo3) pn1Var;
            int i = qo3Var.f29115m;
            if ((i & Integer.MIN_VALUE) != 0) {
                qo3Var.f29115m = i - Integer.MIN_VALUE;
            } else {
                qo3Var = new qo3(pn1Var);
            }
        } else {
            qo3Var = new qo3(pn1Var);
        }
        Object objM7666b = qo3Var.f29114l;
        int i2 = qo3Var.f29115m;
        if (i2 == 0) {
            yy4.m12769w(objM7666b);
            nm3 nm3VarM10857H = v02Var.m10857H();
            p91 p91VarM3566a = fk7.m3566a(n31.class);
            try {
                r99VarM3568c = fk7.m3568c(n31.class);
            } catch (Throwable unused) {
                r99VarM3568c = null;
            }
            n99 n99Var = new n99(p91VarM3566a, r99VarM3568c);
            qo3Var.f29115m = 1;
            objM7666b = nm3VarM10857H.m7666b(n99Var, qo3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM7666b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM7666b);
        }
        if (objM7666b != null) {
            return (n31) objM7666b;
        }
        fr2.m3614m("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public static final Object m6230j(v02 v02Var, Charset charset, nn1 nn1Var) {
        ro3 ro3Var;
        r99 r99VarM3568c;
        CharsetDecoder charsetDecoder;
        if (nn1Var instanceof ro3) {
            ro3Var = (ro3) nn1Var;
            int i = ro3Var.f30877n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ro3Var.f30877n = i - Integer.MIN_VALUE;
            } else {
                ro3Var = new ro3(nn1Var);
            }
        } else {
            ro3Var = new ro3(nn1Var);
        }
        Object objM7666b = ro3Var.f30876m;
        int i2 = ro3Var.f30877n;
        if (i2 == 0) {
            yy4.m12769w(objM7666b);
            v02Var.getClass();
            an1 an1VarM6462j = l14.m6462j(v02Var);
            Charset charsetM2428a = an1VarM6462j != null ? dn1.m2428a(an1VarM6462j) : null;
            if (charsetM2428a != null) {
                charset = charsetM2428a;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            nm3 nm3VarM10857H = v02Var.m10857H();
            p91 p91VarM3566a = fk7.m3566a(af8.class);
            try {
                r99VarM3568c = fk7.m3568c(af8.class);
            } catch (Throwable unused) {
                r99VarM3568c = null;
            }
            n99 n99Var = new n99(p91VarM3566a, r99VarM3568c);
            ro3Var.f30875l = charsetDecoderNewDecoder;
            ro3Var.f30877n = 1;
            objM7666b = nm3VarM10857H.m7666b(n99Var, ro3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM7666b == ap1Var) {
                return ap1Var;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charsetDecoder = ro3Var.f30875l;
            yy4.m12769w(objM7666b);
        }
        if (objM7666b != null) {
            charsetDecoder.getClass();
            return dz0.m2637Q(charsetDecoder, (af8) objM7666b);
        }
        fr2.m3614m("null cannot be cast to non-null type kotlinx.io.Source");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final void m6232l(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    wv8.m11693l(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    m6228h(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    px7.m8572i();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static lc3 m6233m(Bundle bundle) throws mc3 {
        bundle.getClass();
        try {
            String string = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
            String string2 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
            String string3 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
            String string4 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
            String string5 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
            Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
            String string6 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
            string.getClass();
            string2.getClass();
            return new lc3(string, string2, string3, string4, string5, uri, string6);
        } catch (Exception e) {
            throw new mc3(e);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final kr1 m6234n(pk9 pk9Var) {
        pk9Var.getClass();
        return pk9Var instanceof qe3 ? ((qe3) pk9Var).mo1182c() : ir1.f15048b;
    }

    /* JADX INFO: renamed from: o */
    public static final m79 m6235o(px7 px7Var, C0699st c0699st) {
        px7Var.getClass();
        int length = c0699st.f32825j.length();
        int length2 = c0699st.f32825j.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            m6219D(i, length2, i);
        }
        m6219D(length, length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            m6220E(i2, length, i2);
        }
        m6220E(length2, length, length2);
        return new m79(c0699st, new xs2(c0699st.f32825j.length(), c0699st.f32825j.length(), (byte) 3));
    }

    /* JADX INFO: renamed from: p */
    public static final ob5 m6236p(ob5 ob5Var, qz2 qz2Var) {
        return ob5Var.mo6714D(new rz2(qz2Var));
    }

    /* JADX INFO: renamed from: q */
    public static final pr3 m6237q() {
        pr3 pr3Var = f17770v;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.AccountCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        long j = bc1.f2448b;
        te8 te8Var = new te8(j);
        vk1 vk1VarM7216d = ml1.m7216d(12.0f, 2.0f);
        vk1VarM7216d.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        vk1VarM7216d.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
        vk1VarM7216d.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
        vk1VarM7216d.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(7.35f, 18.5f);
        vk1VarM7216d.m11065x(8.66f, 17.56f, 10.26f, 17.0f, 12.0f, 17.0f);
        vk1VarM7216d.m11056J(3.34f, 0.56f, 4.65f, 1.5f);
        vk1VarM7216d.m11065x(15.34f, 19.44f, 13.74f, 20.0f, 12.0f, 20.0f);
        vk1VarM7216d.m11055I(8.66f, 19.44f, 7.35f, 18.5f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(18.14f, 17.12f);
        vk1VarM7216d.m11049C(18.14f, 17.12f);
        vk1VarM7216d.m11065x(16.45f, 15.8f, 14.32f, 15.0f, 12.0f, 15.0f);
        vk1VarM7216d.m11056J(-4.45f, 0.8f, -6.14f, 2.12f);
        vk1VarM7216d.m11050D(0.0f, 0.0f);
        vk1VarM7216d.m11065x(4.7f, 15.73f, 4.0f, 13.95f, 4.0f, 12.0f);
        vk1VarM7216d.m11066y(0.0f, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
        vk1VarM7216d.m11056J(8.0f, 3.58f, 8.0f, 8.0f);
        vk1VarM7216d.m11065x(20.0f, 13.95f, 19.3f, 15.73f, 18.14f, 17.12f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        te8 te8Var2 = new te8(j);
        vk1 vk1VarM7216d2 = ml1.m7216d(12.0f, 6.0f);
        vk1VarM7216d2.m11066y(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        vk1VarM7216d2.m11055I(10.07f, 13.0f, 12.0f, 13.0f);
        vk1VarM7216d2.m11056J(3.5f, -1.57f, 3.5f, -3.5f);
        vk1VarM7216d2.m11055I(13.93f, 6.0f, 12.0f, 6.0f);
        vk1VarM7216d2.m11064w();
        vk1VarM7216d2.m11052F(12.0f, 11.0f);
        vk1VarM7216d2.m11066y(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        vk1VarM7216d2.m11055I(11.17f, 8.0f, 12.0f, 8.0f);
        vk1VarM7216d2.m11056J(1.5f, 0.67f, 1.5f, 1.5f);
        vk1VarM7216d2.m11055I(12.83f, 11.0f, 12.0f, 11.0f);
        vk1VarM7216d2.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d2.f37208i, te8Var2);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f17770v = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: r */
    public static final long m6238r(k93 k93Var) {
        return k93Var.f17470T;
    }

    /* JADX INFO: renamed from: s */
    public static final pr3 m6239s() {
        pr3 pr3Var = f17771w;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Language", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(11.99f, 2.0f);
        vk1VarM7216d.m11065x(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        vk1VarM7216d.m11056J(4.47f, 10.0f, 9.99f, 10.0f);
        vk1VarM7216d.m11065x(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        vk1VarM7216d.m11055I(17.52f, 2.0f, 11.99f, 2.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(18.92f, 8.0f);
        vk1VarM7216d.m11048B(-2.95f);
        vk1VarM7216d.m11066y(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
        vk1VarM7216d.m11066y(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 4.04f);
        vk1VarM7216d.m11066y(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
        vk1VarM7216d.m11048B(-3.82f);
        vk1VarM7216d.m11066y(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(4.26f, 14.0f);
        vk1VarM7216d.m11065x(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        vk1VarM7216d.m11056J(0.1f, -1.36f, 0.26f, -2.0f);
        vk1VarM7216d.m11048B(3.38f);
        vk1VarM7216d.m11066y(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
        vk1VarM7216d.m11056J(0.06f, 1.34f, 0.14f, 2.0f);
        vk1VarM7216d.m11049C(4.26f, 14.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(5.08f, 16.0f);
        vk1VarM7216d.m11048B(2.95f);
        vk1VarM7216d.m11066y(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
        vk1VarM7216d.m11066y(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(8.03f, 8.0f);
        vk1VarM7216d.m11049C(5.08f, 8.0f);
        vk1VarM7216d.m11066y(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
        vk1VarM7216d.m11065x(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 19.96f);
        vk1VarM7216d.m11066y(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
        vk1VarM7216d.m11048B(3.82f);
        vk1VarM7216d.m11066y(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(14.34f, 14.0f);
        vk1VarM7216d.m11049C(9.66f, 14.0f);
        vk1VarM7216d.m11066y(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
        vk1VarM7216d.m11056J(0.07f, -1.35f, 0.16f, -2.0f);
        vk1VarM7216d.m11048B(4.68f);
        vk1VarM7216d.m11066y(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
        vk1VarM7216d.m11056J(-0.07f, 1.34f, -0.16f, 2.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(14.59f, 19.56f);
        vk1VarM7216d.m11066y(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
        vk1VarM7216d.m11048B(2.95f);
        vk1VarM7216d.m11066y(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(16.36f, 14.0f);
        vk1VarM7216d.m11066y(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
        vk1VarM7216d.m11056J(-0.06f, -1.34f, -0.14f, -2.0f);
        vk1VarM7216d.m11048B(3.38f);
        vk1VarM7216d.m11066y(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
        vk1VarM7216d.m11056J(-0.1f, 1.36f, -0.26f, 2.0f);
        vk1VarM7216d.m11048B(-3.38f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f17771w = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m6240t(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 != 0.0f) {
            float f30 = 1.0f / f29;
            fArr2[0] = ov6.m8198z(f8, f26, (f6 * f28) - (f7 * f27), f30);
            fArr2[1] = tc5.m10159b(f4, f26, (f3 * f27) + ((-f2) * f28), f30);
            fArr2[2] = ov6.m8198z(f16, f20, (f14 * f22) - (f15 * f21), f30);
            fArr2[3] = tc5.m10159b(f12, f20, (f11 * f21) + ((-f10) * f22), f30);
            float f31 = -f5;
            fArr2[4] = tc5.m10159b(f8, f24, (f7 * f25) + (f31 * f28), f30);
            fArr2[5] = ov6.m8198z(f4, f24, (f28 * f) - (f3 * f25), f30);
            float f32 = -f13;
            fArr2[6] = tc5.m10159b(f16, f18, (f15 * f19) + (f32 * f22), f30);
            fArr2[7] = ov6.m8198z(f12, f18, (f9 * f22) - (f11 * f19), f30);
            fArr2[8] = ov6.m8198z(f8, f23, (f5 * f27) - (f6 * f25), f30);
            fArr2[9] = tc5.m10159b(f4, f23, (f25 * f2) + ((-f) * f27), f30);
            fArr2[10] = ov6.m8198z(f16, f17, (f13 * f21) - (f14 * f19), f30);
            fArr2[11] = tc5.m10159b(f12, f17, (f19 * f10) + ((-f9) * f21), f30);
            fArr2[12] = tc5.m10159b(f7, f23, (f6 * f24) + (f31 * f26), f30);
            fArr2[13] = ov6.m8198z(f3, f23, (f * f26) - (f2 * f24), f30);
            fArr2[14] = tc5.m10159b(f15, f17, (f14 * f18) + (f32 * f20), f30);
            fArr2[15] = ov6.m8198z(f11, f17, (f9 * f20) - (f10 * f18), f30);
        }
        return !(f29 == 0.0f);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m6241u(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public static final ob5 m6242v(ob5 ob5Var, gh4 gh4Var) {
        return ob5Var.mo6714D(new t92(gh4Var));
    }

    /* JADX INFO: renamed from: w */
    public static ArrayList m6243w(List list, p13 p13Var, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (z14.m12812k(((C0206fh) obj).f9411b, p13Var) && i == 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Object obj2 = list.get(i4);
            ((C0206fh) obj2).getClass();
            if (i == 0) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty()) {
            list = arrayList2;
        }
        int iCompareTo = p13Var.compareTo(p13.f26598j);
        int i5 = p13Var.f26607i;
        p13 p13Var2 = null;
        if (iCompareTo < 0) {
            int size3 = list.size();
            p13 p13Var3 = null;
            for (int i6 = 0; i6 < size3; i6++) {
                p13 p13Var4 = ((C0206fh) list.get(i6)).f9411b;
                int i7 = p13Var4.f26607i;
                if (z14.m12820t(i7, i5) >= 0) {
                    if (z14.m12820t(i7, i5) <= 0) {
                        p13Var3 = p13Var4;
                        p13Var2 = p13Var3;
                        break;
                    }
                    if (p13Var3 == null || z14.m12820t(i7, p13Var3.f26607i) < 0) {
                        p13Var3 = p13Var4;
                    }
                } else if (p13Var2 == null || z14.m12820t(i7, p13Var2.f26607i) > 0) {
                    p13Var2 = p13Var4;
                }
            }
            if (p13Var2 != null) {
                p13Var3 = p13Var2;
            }
            ArrayList arrayList3 = new ArrayList(list.size());
            int size4 = list.size();
            while (i2 < size4) {
                Object obj3 = list.get(i2);
                if (z14.m12812k(((C0206fh) obj3).f9411b, p13Var3)) {
                    arrayList3.add(obj3);
                }
                i2++;
            }
            return arrayList3;
        }
        p13 p13Var5 = p13.f26599k;
        if (p13Var.compareTo(p13Var5) > 0) {
            int size5 = list.size();
            p13 p13Var6 = null;
            for (int i8 = 0; i8 < size5; i8++) {
                p13 p13Var7 = ((C0206fh) list.get(i8)).f9411b;
                int i9 = p13Var7.f26607i;
                if (z14.m12820t(i9, i5) >= 0) {
                    if (z14.m12820t(i9, i5) <= 0) {
                        p13Var6 = p13Var7;
                        p13Var2 = p13Var6;
                        break;
                    }
                    if (p13Var6 == null || z14.m12820t(i9, p13Var6.f26607i) < 0) {
                        p13Var6 = p13Var7;
                    }
                } else if (p13Var2 == null || z14.m12820t(i9, p13Var2.f26607i) > 0) {
                    p13Var2 = p13Var7;
                }
            }
            if (p13Var6 == null) {
                p13Var6 = p13Var2;
            }
            ArrayList arrayList4 = new ArrayList(list.size());
            int size6 = list.size();
            while (i2 < size6) {
                Object obj4 = list.get(i2);
                if (z14.m12812k(((C0206fh) obj4).f9411b, p13Var6)) {
                    arrayList4.add(obj4);
                }
                i2++;
            }
            return arrayList4;
        }
        int size7 = list.size();
        p13 p13Var8 = null;
        p13 p13Var9 = null;
        for (int i10 = 0; i10 < size7; i10++) {
            p13 p13Var10 = ((C0206fh) list.get(i10)).f9411b;
            if (z14.m12820t(p13Var10.f26607i, p13Var5.f26607i) <= 0) {
                int i11 = p13Var10.f26607i;
                if (z14.m12820t(i11, i5) >= 0) {
                    if (z14.m12820t(i11, i5) <= 0) {
                        p13Var8 = p13Var10;
                        p13Var9 = p13Var8;
                        break;
                    }
                    if (p13Var9 == null || z14.m12820t(i11, p13Var9.f26607i) < 0) {
                        p13Var9 = p13Var10;
                    }
                } else if (p13Var8 == null || z14.m12820t(i11, p13Var8.f26607i) > 0) {
                    p13Var8 = p13Var10;
                }
            }
        }
        if (p13Var9 != null) {
            p13Var8 = p13Var9;
        }
        ArrayList arrayList5 = new ArrayList(list.size());
        int size8 = list.size();
        for (int i12 = 0; i12 < size8; i12++) {
            Object obj5 = list.get(i12);
            if (z14.m12812k(((C0206fh) obj5).f9411b, p13Var8)) {
                arrayList5.add(obj5);
            }
        }
        if (arrayList5.isEmpty()) {
            p13 p13Var11 = p13.f26599k;
            int size9 = list.size();
            p13 p13Var12 = null;
            for (int i13 = 0; i13 < size9; i13++) {
                p13 p13Var13 = ((C0206fh) list.get(i13)).f9411b;
                if (p13Var11 == null || z14.m12820t(p13Var13.f26607i, p13Var11.f26607i) >= 0) {
                    int i14 = p13Var13.f26607i;
                    if (z14.m12820t(i14, i5) >= 0) {
                        if (z14.m12820t(i14, i5) <= 0) {
                            p13Var2 = p13Var13;
                            p13Var12 = p13Var2;
                            break;
                        }
                        if (p13Var12 == null || z14.m12820t(i14, p13Var12.f26607i) < 0) {
                            p13Var12 = p13Var13;
                        }
                    } else if (p13Var2 == null || z14.m12820t(i14, p13Var2.f26607i) > 0) {
                        p13Var2 = p13Var13;
                    }
                }
            }
            if (p13Var12 != null) {
                p13Var2 = p13Var12;
            }
            arrayList5 = new ArrayList(list.size());
            int size10 = list.size();
            while (i2 < size10) {
                Object obj6 = list.get(i2);
                if (z14.m12812k(((C0206fh) obj6).f9411b, p13Var2)) {
                    arrayList5.add(obj6);
                }
                i2++;
            }
        }
        return arrayList5;
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m6244x(Long l) {
        return l == null || l.longValue() >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:139:0x0207 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[LOOP:6: B:95:0x01ca->B:144:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0207 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0207 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0174  */
    /* JADX WARN: Code duplicated, block: B:75:0x017e  */
    /* JADX WARN: Code duplicated, block: B:77:0x018c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x019d  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d0  */
    /* JADX INFO: renamed from: y */
    public static final qg2 m6245y(fh2 fh2Var, int i) {
        int i2;
        List<if2> list;
        Iterator it;
        sh2 sh2Var = fh2Var.f9421a;
        ak2 ak2Var = fh2Var.f9422b;
        if (sh2Var.f32274d == i && sh2Var.f32271a == 1 && z14.m12812k(sh2Var.f32275e, "Verified")) {
            String str = sh2Var.f32272b;
            List list2 = sh2Var.f32285o;
            List list3 = sh2Var.f32283m;
            List<ff2> list4 = sh2Var.f32281k;
            List list5 = sh2Var.f32282l;
            if (!nl8.m7654p0(str) && !nl8.m7654p0(sh2Var.f32273c)) {
                tf2 tf2Var = sh2Var.f32276f;
                int i3 = tf2Var.f33882a;
                if (1 <= i3 && i3 < 13 && i3 <= (i2 = tf2Var.f33883b) && i2 < 13) {
                    long j = ak2Var.f966h;
                    List<xg2> list6 = ak2Var.f962d;
                    if (j > ak2Var.f965g && z14.m12812k(ak2Var.f967i, "UTC")) {
                        ArrayList arrayList = new ArrayList(yb1.m12566V(list6, 10));
                        Iterator it2 = list6.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((xg2) it2.next()).f40270a));
                        }
                        if (!arrayList.equals(xb1.m12040T0(new s04(1, 12, 1)))) {
                            return qg2.REPORT_INVALID_MONTHS;
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list5) {
                            if (hashSet.add(((vk2) obj).f37210a)) {
                                arrayList2.add(obj);
                            }
                        }
                        if (arrayList2.size() == list5.size()) {
                            HashSet hashSet2 = new HashSet();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : list4) {
                                if (hashSet2.add(((ff2) obj2).f9300a)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            if (arrayList3.size() == list4.size() && xb1.m12046Y0(list3).size() == list3.size()) {
                                HashSet hashSet3 = new HashSet();
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj3 : list2) {
                                    if (hashSet3.add(((xf2) obj3).f40225a)) {
                                        arrayList4.add(obj3);
                                    }
                                }
                                if (arrayList4.size() == list2.size()) {
                                    Long l = sh2Var.f32277g;
                                    Long l2 = sh2Var.f32278h;
                                    Long l3 = sh2Var.f32279i;
                                    ug2 ug2Var = sh2Var.f32287q;
                                    ArrayList arrayListM9055G = r00.m9055G(new Long[]{l, l2, l3, ug2Var != null ? Long.valueOf(ug2Var.f35637b) : null, ak2Var.f959a});
                                    if (arrayListM9055G.isEmpty()) {
                                        list = sh2Var.f32280j;
                                        if (list == null) {
                                            for (if2 if2Var : list) {
                                                if (m6244x(if2Var.f14474d)) {
                                                }
                                            }
                                            if (list4 == null) {
                                                for (ff2 ff2Var : list4) {
                                                    if (m6244x(ff2Var.f9304e)) {
                                                    }
                                                }
                                                if (list5 == null) {
                                                    it = list5.iterator();
                                                    while (it.hasNext()) {
                                                        if (!m6244x(((vk2) it.next()).f37215f)) {
                                                        }
                                                    }
                                                    if (list6 != null) {
                                                    }
                                                    for (xg2 xg2Var : list6) {
                                                        if (m6244x(xg2Var.f40271b)) {
                                                        }
                                                    }
                                                    return null;
                                                }
                                                it = list5.iterator();
                                                while (it.hasNext()) {
                                                    if (!m6244x(((vk2) it.next()).f37215f)) {
                                                    }
                                                }
                                                if (list6 != null) {
                                                }
                                                while (r12.hasNext()) {
                                                    if (m6244x(xg2Var.f40271b)) {
                                                    }
                                                }
                                                return null;
                                            }
                                            while (r12.hasNext()) {
                                                if (m6244x(ff2Var.f9304e)) {
                                                }
                                            }
                                            if (list5 == null) {
                                                it = list5.iterator();
                                                while (it.hasNext()) {
                                                    if (!m6244x(((vk2) it.next()).f37215f)) {
                                                    }
                                                }
                                                if (list6 != null) {
                                                }
                                                while (r12.hasNext()) {
                                                    if (m6244x(xg2Var.f40271b)) {
                                                    }
                                                }
                                                return null;
                                            }
                                            it = list5.iterator();
                                            while (it.hasNext()) {
                                                if (!m6244x(((vk2) it.next()).f37215f)) {
                                                }
                                            }
                                            if (list6 != null) {
                                            }
                                            while (r12.hasNext()) {
                                                if (m6244x(xg2Var.f40271b)) {
                                                }
                                            }
                                            return null;
                                        }
                                        while (r12.hasNext()) {
                                            if (m6244x(if2Var.f14474d)) {
                                            }
                                        }
                                        if (list4 == null) {
                                            while (r12.hasNext()) {
                                                if (m6244x(ff2Var.f9304e)) {
                                                }
                                            }
                                            if (list5 == null) {
                                                it = list5.iterator();
                                                while (it.hasNext()) {
                                                    if (!m6244x(((vk2) it.next()).f37215f)) {
                                                    }
                                                }
                                                if (list6 != null) {
                                                }
                                                while (r12.hasNext()) {
                                                    if (m6244x(xg2Var.f40271b)) {
                                                    }
                                                }
                                                return null;
                                            }
                                            it = list5.iterator();
                                            while (it.hasNext()) {
                                                if (!m6244x(((vk2) it.next()).f37215f)) {
                                                }
                                            }
                                            if (list6 != null) {
                                            }
                                            while (r12.hasNext()) {
                                                if (m6244x(xg2Var.f40271b)) {
                                                }
                                            }
                                            return null;
                                        }
                                        while (r12.hasNext()) {
                                            if (m6244x(ff2Var.f9304e)) {
                                            }
                                        }
                                        if (list5 == null) {
                                            it = list5.iterator();
                                            while (it.hasNext()) {
                                                if (!m6244x(((vk2) it.next()).f37215f)) {
                                                }
                                            }
                                            if (list6 != null) {
                                            }
                                            while (r12.hasNext()) {
                                                if (m6244x(xg2Var.f40271b)) {
                                                }
                                            }
                                            return null;
                                        }
                                        it = list5.iterator();
                                        while (it.hasNext()) {
                                            if (!m6244x(((vk2) it.next()).f37215f)) {
                                            }
                                        }
                                        if (list6 != null) {
                                        }
                                        while (r12.hasNext()) {
                                            if (m6244x(xg2Var.f40271b)) {
                                            }
                                        }
                                        return null;
                                    }
                                    int size = arrayListM9055G.size();
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj4 = arrayListM9055G.get(i4);
                                        i4++;
                                        if (((Number) obj4).longValue() >= 0) {
                                        }
                                    }
                                    list = sh2Var.f32280j;
                                    if (list == null && list.isEmpty()) {
                                        if (list4 == null) {
                                            while (r12.hasNext()) {
                                                if (m6244x(ff2Var.f9304e)) {
                                                }
                                            }
                                            if (list5 == null) {
                                                it = list5.iterator();
                                                while (it.hasNext()) {
                                                    if (!m6244x(((vk2) it.next()).f37215f)) {
                                                    }
                                                }
                                                if (list6 != null) {
                                                }
                                                while (r12.hasNext()) {
                                                    if (m6244x(xg2Var.f40271b)) {
                                                    }
                                                }
                                                return null;
                                            }
                                            it = list5.iterator();
                                            while (it.hasNext()) {
                                                if (!m6244x(((vk2) it.next()).f37215f)) {
                                                }
                                            }
                                            if (list6 != null) {
                                            }
                                            while (r12.hasNext()) {
                                                if (m6244x(xg2Var.f40271b)) {
                                                }
                                            }
                                            return null;
                                        }
                                        while (r12.hasNext()) {
                                            if (m6244x(ff2Var.f9304e)) {
                                            }
                                        }
                                        if (list5 == null) {
                                            it = list5.iterator();
                                            while (it.hasNext()) {
                                                if (!m6244x(((vk2) it.next()).f37215f)) {
                                                }
                                            }
                                            if (list6 != null) {
                                            }
                                            while (r12.hasNext()) {
                                                if (m6244x(xg2Var.f40271b)) {
                                                }
                                            }
                                            return null;
                                        }
                                        it = list5.iterator();
                                        while (it.hasNext()) {
                                            if (!m6244x(((vk2) it.next()).f37215f)) {
                                            }
                                        }
                                        if (list6 != null) {
                                        }
                                        while (r12.hasNext()) {
                                            if (m6244x(xg2Var.f40271b)) {
                                            }
                                        }
                                        return null;
                                    }
                                    while (r12.hasNext()) {
                                        if (m6244x(if2Var.f14474d) || !m6244x(if2Var.f14475e)) {
                                        }
                                    }
                                    if (list4 == null && list4.isEmpty()) {
                                        if (list5 == null) {
                                            it = list5.iterator();
                                            while (it.hasNext()) {
                                                if (!m6244x(((vk2) it.next()).f37215f)) {
                                                }
                                            }
                                            if (list6 != null) {
                                            }
                                            while (r12.hasNext()) {
                                                if (m6244x(xg2Var.f40271b)) {
                                                }
                                            }
                                            return null;
                                        }
                                        it = list5.iterator();
                                        while (it.hasNext()) {
                                            if (!m6244x(((vk2) it.next()).f37215f)) {
                                            }
                                        }
                                        if (list6 != null) {
                                        }
                                        while (r12.hasNext()) {
                                            if (m6244x(xg2Var.f40271b)) {
                                            }
                                        }
                                        return null;
                                    }
                                    while (r12.hasNext()) {
                                        if (m6244x(ff2Var.f9304e) || !m6244x(ff2Var.f9305f)) {
                                        }
                                    }
                                    if (list5 == null && list5.isEmpty()) {
                                        if (list6 != null) {
                                        }
                                        while (r12.hasNext()) {
                                            if (m6244x(xg2Var.f40271b)) {
                                            }
                                        }
                                        return null;
                                    }
                                    it = list5.iterator();
                                    while (it.hasNext()) {
                                        if (!m6244x(((vk2) it.next()).f37215f)) {
                                        }
                                    }
                                    if (list6 != null || !list6.isEmpty()) {
                                        while (r12.hasNext()) {
                                            if (m6244x(xg2Var.f40271b) || !m6244x(xg2Var.f40272c)) {
                                            }
                                        }
                                    }
                                    return null;
                                    return qg2.REPORT_INVALID_COUNTS;
                                }
                            }
                        }
                        return qg2.REPORT_INVALID_RANKS;
                    }
                }
                return qg2.REPORT_INVALID_PERIOD;
            }
        }
        return qg2.REPORT_INVALID_SNAPSHOT;
    }

    /* JADX INFO: renamed from: z */
    public static final i93 m6246z(k93 k93Var) {
        k93 k93Var2;
        k93Var.m6059Z(206, xi1.f40346e);
        if (k93Var.f17469S) {
            jc8.m5562y(k93Var.f17459I);
        }
        Object objM6043I = k93Var.m6043I();
        o93 zq7Var = objM6043I instanceof o93 ? (o93) objM6043I : null;
        if (zq7Var == null) {
            k93Var2 = k93Var;
            zq7Var = new zq7(new h93(new i93(k93Var2, k93Var.f17470T, k93Var.f17488q, k93Var.f17453C, k93Var.f17479h.f12869B)), -1);
            k93Var2.m6085m0(zq7Var);
        } else {
            k93Var2 = k93Var;
        }
        i93 i93Var = ((h93) zq7Var.f25019a).f12399i;
        i93Var.f14096f.setValue(k93Var2.m6082l());
        k93Var2.m6090p(false);
        return i93Var;
    }
}
