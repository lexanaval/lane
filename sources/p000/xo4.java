package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.IDN;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xo4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f40706a;

    /* JADX INFO: renamed from: b */
    public static pr3 f40707b;

    /* JADX INFO: renamed from: A */
    public static final xi5 m12261A(tj5[] tj5VarArr, k93 k93Var) {
        Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
        Object[] objArrCopyOf = Arrays.copyOf(tj5VarArr, tj5VarArr.length);
        d65 d65Var = new d65(new yi5((byte) 0), new d84(context, (byte) 1), (byte) 25);
        boolean zM6074h = k93Var.m6074h(context);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6074h || objM6051Q == ti1.f33974a) {
            objM6051Q = new C0731to(context, (byte) 3);
            k93Var.m6083l0(objM6051Q);
        }
        xi5 xi5Var = (xi5) cp4.m2009P(objArrCopyOf, d65Var, (w73) objM6051Q, k93Var, 0, 4);
        for (tj5 tj5Var : tj5VarArr) {
            xi5Var.f40371b.f14655t.m10723a(tj5Var);
        }
        return xi5Var;
    }

    /* JADX INFO: renamed from: B */
    public static final ji9 m12262B(pr3 pr3Var, k93 k93Var) {
        e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        boolean zM6068e = k93Var.m6068e((((long) Float.floatToRawIntBits(pr3Var.f27732j)) << 32) | (((long) Float.floatToRawIntBits(e42Var.mo184b())) & 4294967295L));
        Object objM6051Q = k93Var.m6051Q();
        if (zM6068e || objM6051Q == ti1.f33974a) {
            rd3 rd3Var = new rd3();
            m12271f(rd3Var, pr3Var.f27728f);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(e42Var.mo859r0(pr3Var.f27724b))) << 32) | (((long) Float.floatToRawIntBits(e42Var.mo859r0(pr3Var.f27725c))) & 4294967295L);
            float fIntBitsToFloat = pr3Var.f27726d;
            float fIntBitsToFloat2 = pr3Var.f27727e;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            }
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
            ji9 ji9Var = new ji9(rd3Var);
            String str = pr3Var.f27723a;
            long j = pr3Var.f27729g;
            yx0 yx0Var = j != 16 ? new yx0(j, pr3Var.f27730h) : null;
            boolean z = pr3Var.f27731i;
            ji9Var.f16283n.setValue(new ib8(jFloatToRawIntBits));
            ji9Var.f16284o.setValue(Boolean.valueOf(z));
            di9 di9Var = ji9Var.f16285p;
            di9Var.f6228g.setValue(yx0Var);
            di9Var.f6230i.setValue(new ib8(jFloatToRawIntBits2));
            di9Var.f6224c = str;
            k93Var.m6083l0(ji9Var);
            objM6051Q = ji9Var;
        }
        return (ji9) objM6051Q;
    }

    /* JADX INFO: renamed from: C */
    public static qt7 m12263C(int i, mo1 mo1Var) {
        mo1Var.getClass();
        float[] fArr = new float[i << 2];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f = hh9.f12826b / i;
            long jM4538c = hh9.m4538c(1.0f, 2.0f * f * i3);
            fArr[i2] = m12284s(jM4538c) + 0.0f;
            fArr[i2 + 1] = m12285t(jM4538c) + 0.0f;
            long jM4538c2 = hh9.m4538c(0.8f, f * ((i3 << 1) + 1));
            int i4 = i2 + 3;
            fArr[i2 + 2] = m12284s(jM4538c2) + 0.0f;
            i2 += 4;
            fArr[i4] = m12285t(jM4538c2) + 0.0f;
        }
        return y95.m12529g(fArr, mo1Var, null, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: D */
    public static final long m12264D(float f, long j) {
        return xw2.m12326a(m12284s(j) * f, m12285t(j) * f);
    }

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
    /* JADX INFO: renamed from: E */
    public static final Object m12265E(pn1 pn1Var) {
        Object obj;
        qo1 qo1VarMo914q = pn1Var.mo914q();
        b04.m782t(qo1VarMo914q);
        nn1 nn1VarM5335C = iz1.m5335C(pn1Var);
        j92 j92Var = nn1VarM5335C instanceof j92 ? (j92) nn1VarM5335C : null;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        if (j92Var != null) {
            so1 so1Var = j92Var.f15914l;
            if (jo7.m5790M(so1Var, qo1VarMo914q)) {
                j92Var.f15916n = dc9Var;
                j92Var.f19413k = 1;
                so1Var.mo817Z(qo1VarMo914q, j92Var);
            } else {
                dr9 dr9Var = new dr9(dr9.f6603k);
                qo1 qo1VarMo88J = qo1VarMo914q.mo88J(dr9Var);
                j92Var.f15916n = dc9Var;
                j92Var.f19413k = 1;
                so1Var.mo817Z(qo1VarMo88J, j92Var);
                if (dr9Var.f6604j) {
                    gr2 gr2VarM13153a = zx8.m13153a();
                    g00 g00Var = gr2VarM13153a.f11676m;
                    if (!(g00Var != null ? g00Var.isEmpty() : true)) {
                        if (gr2VarM13153a.f11674k >= 4294967296L) {
                            j92Var.f15916n = dc9Var;
                            j92Var.f19413k = 1;
                            gr2VarM13153a.m4260d0(j92Var);
                        } else {
                            gr2VarM13153a.m4261e0(true);
                            try {
                                j92Var.run();
                                do {
                                } while (gr2VarM13153a.m4263g0());
                            } catch (Throwable th) {
                                try {
                                    j92Var.m6673h(th);
                                } catch (Throwable th2) {
                                    gr2VarM13153a.m4259c0(true);
                                    throw th2;
                                }
                            }
                            gr2VarM13153a.m4259c0(true);
                        }
                    }
                    obj = dc9Var;
                }
            }
            obj = ap1Var;
        } else {
            obj = dc9Var;
        }
        return obj == ap1Var ? obj : dc9Var;
    }

    /* JADX INFO: renamed from: a */
    public static final void m12266a(w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, boolean z, zz6 zz6Var, m83 m83Var, k93 k93Var, int i) {
        int i2;
        w73 w73Var5;
        boolean z2;
        zz6 zz6Var2;
        m83 m83Var2;
        int i3;
        m83 m83VarM12516M;
        zz6 zz6Var3;
        boolean z3;
        C0769up c0769up;
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(1392951824);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            w73Var5 = w73Var3;
            i2 |= k93Var.m6074h(w73Var5) ? 256 : 128;
        } else {
            w73Var5 = w73Var3;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var4) ? 2048 : 1024;
        }
        int i4 = i2 | 24576;
        if ((196608 & i) == 0) {
            i4 = 90112 | i2;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if (k93Var.m6053T(i4 & 1, (599187 & i4) != 599186)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                zz6 zz6Var4 = (zz6) x11.m11772I(fk7.m3566a(zz6.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                i3 = i4 & (-4128769);
                m83VarM12516M = y95.m12516M(k93Var);
                zz6Var3 = zz6Var4;
                z3 = true;
            } else {
                k93Var.m6056W();
                z3 = z;
                m83VarM12516M = m83Var;
                i3 = i4 & (-4128769);
                zz6Var3 = zz6Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(zz6Var3.f44145h, k93Var, 0);
            int i5 = i3 << 3;
            w73 w73Var6 = w73Var5;
            boolean z4 = z3;
            zz6 zz6Var5 = zz6Var3;
            m12267b(zz6Var5, z4, w73Var2, w73Var6, w73Var4, m83VarM12516M, k93Var, (i5 & 57344) | 8 | ((i3 >> 9) & 112) | (i5 & 896) | (i5 & 7168), 0);
            m83 m83Var3 = m83VarM12516M;
            wz6 wz6Var = (wz6) ef5VarM3832u.getValue();
            boolean zM6074h = k93Var.m6074h(zz6Var5);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up2) {
                c0769up = c0769up2;
                tz6 tz6Var = new tz6(1, zz6Var5, zz6.class, "selectPlan", "selectPlan(Lcom/skiy/lane/ui/screens/premium/PremiumPlan;)V", 0, (byte) 0);
                k93Var.m6083l0(tz6Var);
                objM6051Q = tz6Var;
            } else {
                c0769up = c0769up2;
            }
            y73 y73Var = (y73) ((x83) objM6051Q);
            boolean zM6074h2 = k93Var.m6074h(zz6Var5);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                uh6 uh6Var = new uh6(0, zz6Var5, zz6.class, "submit", "submit()V", 0, (byte) 20);
                k93Var.m6083l0(uh6Var);
                objM6051Q2 = uh6Var;
            }
            w73 w73Var7 = (w73) ((x83) objM6051Q2);
            boolean zM6074h3 = k93Var.m6074h(zz6Var5);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q3 == c0769up) {
                uh6 uh6Var2 = new uh6(0, zz6Var5, zz6.class, "retryPricing", "retryPricing()V", 0, (byte) 21);
                k93Var.m6083l0(uh6Var2);
                objM6051Q3 = uh6Var2;
            }
            w73 w73Var8 = (w73) ((x83) objM6051Q3);
            boolean zM6074h4 = k93Var.m6074h(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0188: ARITH (r3v14 'zM6074h4' boolean) = (wrap boolean:0x017b: INVOKE (r29v0 'k93Var' k93), (r5v10 java.lang.Object) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:380)) | (wrap boolean:?: TERNARY null = ((wrap int:0x017f: ARITH (r14v2 'i3' int) & (14 int) A[WRAPPED] (LINE:384)) == (4 int)) ? true : false) A[DECLARE_VAR] (LINE:393) in method: xo4.a(w73, w73, w73, w73, boolean, zz6, m83, k93, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v10 java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 467
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.xo4.m12266a(w73, w73, w73, w73, boolean, zz6, m83, k93, int):void");
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0161  */
        /* JADX WARN: Code duplicated, block: B:104:0x016d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:106:0x0172  */
        /* JADX WARN: Code duplicated, block: B:109:0x0189  */
        /* JADX WARN: Code duplicated, block: B:116:0x01b6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:118:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:120:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:123:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x006b  */
        /* JADX WARN: Code duplicated, block: B:42:0x0070  */
        /* JADX WARN: Code duplicated, block: B:44:0x0074  */
        /* JADX WARN: Code duplicated, block: B:46:0x007c  */
        /* JADX WARN: Code duplicated, block: B:47:0x007f  */
        /* JADX WARN: Code duplicated, block: B:51:0x0087  */
        /* JADX WARN: Code duplicated, block: B:53:0x008b  */
        /* JADX WARN: Code duplicated, block: B:55:0x0093  */
        /* JADX WARN: Code duplicated, block: B:56:0x0096  */
        /* JADX WARN: Code duplicated, block: B:59:0x009c  */
        /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:75:0x00d5 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:88:0x0104  */
        /* JADX WARN: Code duplicated, block: B:89:0x010e  */
        /* JADX WARN: Code duplicated, block: B:92:0x014a  */
        /* JADX WARN: Code duplicated, block: B:93:0x014d  */
        /* JADX WARN: Code duplicated, block: B:96:0x0155  */
        /* JADX INFO: renamed from: b */
        public static final void m12267b(zz6 zz6Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, m83 m83Var, k93 k93Var, int i, int i2) {
            int i3;
            w73 w73Var4;
            int i4;
            w73 w73Var5;
            int i5;
            m83 m83Var2;
            boolean z2;
            boolean z3;
            w73 w73Var6;
            w73 w73Var7;
            m83 m83Var3;
            hj7 hj7VarM6095u;
            int i6;
            Object obj;
            w73 w73Var8;
            int i7;
            w73 w73Var9;
            m83 m83VarM12516M;
            w73 w73Var10;
            Object objM6051Q;
            Object objM6051Q2;
            Object objM4851u;
            int i8;
            ef5 ef5VarM4851u;
            ef5 ef5VarM4851u2;
            ef5 ef5VarM4851u3;
            ef5 ef5VarM4851u4;
            Object objMo1185g;
            boolean z4;
            int i9;
            boolean z5;
            boolean z6;
            Object objM6051Q3;
            boolean zM6070f;
            Object c0183ev;
            Object obj2;
            zz6 zz6Var2 = zz6Var;
            w73Var.getClass();
            k93Var.m6067d0(700706577);
            if ((i & 6) == 0) {
                i3 = ((i & 8) == 0 ? k93Var.m6070f(zz6Var2) : k93Var.m6074h(zz6Var2) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            if ((i & 48) == 0) {
                i3 |= k93Var.m6072g(z) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= k93Var.m6074h(w73Var) ? 256 : 128;
            }
            int i10 = i2 & 8;
            if (i10 == 0) {
                if ((i & 3072) == 0) {
                    w73Var4 = w73Var2;
                    i3 |= k93Var.m6074h(w73Var4) ? 2048 : 1024;
                }
                i4 = i2 & 16;
                if (i4 != 0) {
                    if ((i & 24576) == 0) {
                        w73Var5 = w73Var3;
                        if (k93Var.m6074h(w73Var5)) {
                            i5 = 16384;
                        } else {
                            i5 = 8192;
                        }
                        i3 |= i5;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            m83Var2 = m83Var;
                            int i11 = k93Var.m6074h(m83Var2) ? 131072 : 65536;
                            i3 |= i11;
                        } else {
                            m83Var2 = m83Var;
                        }
                        i3 |= i11;
                    } else {
                        m83Var2 = m83Var;
                    }
                    z2 = true;
                    if ((74899 & i3) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i3 & 1, z3)) {
                        k93Var.m6058Y();
                        i6 = i & 1;
                        obj = ti1.f33974a;
                        if (i6 != 0 || k93Var.m6036B()) {
                            if (i10 != 0) {
                                objM6051Q2 = k93Var.m6051Q();
                                if (objM6051Q2 == obj) {
                                    objM6051Q2 = new ct6((byte) 9);
                                    k93Var.m6083l0(objM6051Q2);
                                }
                                w73Var8 = (w73) objM6051Q2;
                            } else {
                                w73Var8 = w73Var4;
                            }
                            if (i4 != 0) {
                                objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == obj) {
                                    objM6051Q = new ct6((byte) 10);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                w73Var5 = (w73) objM6051Q;
                            }
                            if ((i2 & 32) != 0) {
                                m83VarM12516M = y95.m12516M(k93Var);
                                i7 = i3 & (-458753);
                                w73Var9 = w73Var8;
                                w73Var10 = w73Var5;
                            } else {
                                i7 = i3;
                                w73Var9 = w73Var8;
                            }
                            k93Var.m6091q();
                            objM4851u = i15.m4851u(Boolean.valueOf(z), k93Var);
                            i8 = i7;
                            ef5VarM4851u = i15.m4851u(w73Var, k93Var);
                            ef5VarM4851u2 = i15.m4851u(w73Var9, k93Var);
                            ef5VarM4851u3 = i15.m4851u(w73Var10, k93Var);
                            m83 m83Var4 = m83VarM12516M;
                            ef5VarM4851u4 = i15.m4851u(m83Var4, k93Var);
                            objMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                            w73 w73Var11 = w73Var9;
                            Boolean boolValueOf = Boolean.valueOf(z);
                            w73 w73Var12 = w73Var10;
                            if ((i8 & 112) == 32) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            i9 = i8 & 14;
                            boolean z7 = z4;
                            if (i9 != 4 || ((i8 & 8) != 0 && k93Var.m6074h(zz6Var2))) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            z6 = z7 | z5;
                            objM6051Q3 = k93Var.m6051Q();
                            if (z6 || objM6051Q3 == obj) {
                                objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                                k93Var.m6083l0(objM6051Q3);
                            }
                            ni0.m7547f(zz6Var2, boolValueOf, (y73) objM6051Q3, k93Var);
                            boolean zM6074h = k93Var.m6074h(objMo1185g);
                            if (i9 != 4 && ((i8 & 8) == 0 || !k93Var.m6074h(zz6Var2))) {
                                z2 = false;
                            }
                            zM6070f = zM6074h | z2 | k93Var.m6070f(objM4851u) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u4) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5VarM4851u3);
                            Object objM6051Q4 = k93Var.m6051Q();
                            if (!zM6070f || objM6051Q4 == obj) {
                                c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                                obj2 = objMo1185g;
                                zz6Var2 = zz6Var;
                                k93Var.m6083l0(c0183ev);
                            } else {
                                c0183ev = objM6051Q4;
                                obj2 = objMo1185g;
                            }
                            ni0.m7558l(zz6Var2, obj2, (m83) c0183ev, k93Var);
                            w73Var6 = w73Var11;
                            w73Var7 = w73Var12;
                            m83Var3 = m83Var4;
                        } else {
                            k93Var.m6056W();
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            i7 = i3;
                            w73Var9 = w73Var4;
                        }
                        w73Var10 = w73Var5;
                        m83VarM12516M = m83Var2;
                        k93Var.m6091q();
                        objM4851u = i15.m4851u(Boolean.valueOf(z), k93Var);
                        i8 = i7;
                        ef5VarM4851u = i15.m4851u(w73Var, k93Var);
                        ef5VarM4851u2 = i15.m4851u(w73Var9, k93Var);
                        ef5VarM4851u3 = i15.m4851u(w73Var10, k93Var);
                        m83 m83Var5 = m83VarM12516M;
                        ef5VarM4851u4 = i15.m4851u(m83Var5, k93Var);
                        objMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                        w73 w73Var13 = w73Var9;
                        Boolean boolValueOf2 = Boolean.valueOf(z);
                        w73 w73Var14 = w73Var10;
                        if ((i8 & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i9 = i8 & 14;
                        boolean z8 = z4;
                        if (i9 != 4) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        z6 = z8 | z5;
                        objM6051Q3 = k93Var.m6051Q();
                        if (z6) {
                            objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                            k93Var.m6083l0(objM6051Q3);
                        } else {
                            objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                            k93Var.m6083l0(objM6051Q3);
                        }
                        ni0.m7547f(zz6Var2, boolValueOf2, (y73) objM6051Q3, k93Var);
                        boolean zM6074h2 = k93Var.m6074h(objMo1185g);
                        if (i9 != 4) {
                            z2 = false;
                        }
                        zM6070f = zM6074h2 | z2 | k93Var.m6070f(objM4851u) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u4) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5VarM4851u3);
                        Object objM6051Q5 = k93Var.m6051Q();
                        if (zM6070f) {
                            c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                            obj2 = objMo1185g;
                            zz6Var2 = zz6Var;
                            k93Var.m6083l0(c0183ev);
                        } else {
                            c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                            obj2 = objMo1185g;
                            zz6Var2 = zz6Var;
                            k93Var.m6083l0(c0183ev);
                        }
                        ni0.m7558l(zz6Var2, obj2, (m83) c0183ev, k93Var);
                        w73Var6 = w73Var13;
                        w73Var7 = w73Var14;
                        m83Var3 = m83Var5;
                    } else {
                        k93Var.m6056W();
                        w73Var6 = w73Var4;
                        w73Var7 = w73Var5;
                        m83Var3 = m83Var2;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new z50(zz6Var2, z, w73Var, w73Var6, w73Var7, m83Var3, i, i2);
                    }
                }
                i3 |= 24576;
                w73Var5 = w73Var3;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        m83Var2 = m83Var;
                        if (k93Var.m6074h(m83Var2)) {
                        }
                        i3 |= i11;
                    } else {
                        m83Var2 = m83Var;
                    }
                    i3 |= i11;
                } else {
                    m83Var2 = m83Var;
                }
                z2 = true;
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i3 & 1, z3)) {
                    k93Var.m6058Y();
                    i6 = i & 1;
                    obj = ti1.f33974a;
                    if (i6 != 0) {
                        if (i10 != 0) {
                            objM6051Q2 = k93Var.m6051Q();
                            if (objM6051Q2 == obj) {
                                objM6051Q2 = new ct6((byte) 9);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            w73Var8 = (w73) objM6051Q2;
                        } else {
                            w73Var8 = w73Var4;
                        }
                        if (i4 != 0) {
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == obj) {
                                objM6051Q = new ct6((byte) 10);
                                k93Var.m6083l0(objM6051Q);
                            }
                            w73Var5 = (w73) objM6051Q;
                        }
                        if ((i2 & 32) != 0) {
                            m83VarM12516M = y95.m12516M(k93Var);
                            i7 = i3 & (-458753);
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                        } else {
                            i7 = i3;
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                            m83VarM12516M = m83Var2;
                        }
                    } else {
                        if (i10 != 0) {
                            objM6051Q2 = k93Var.m6051Q();
                            if (objM6051Q2 == obj) {
                                objM6051Q2 = new ct6((byte) 9);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            w73Var8 = (w73) objM6051Q2;
                        } else {
                            w73Var8 = w73Var4;
                        }
                        if (i4 != 0) {
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == obj) {
                                objM6051Q = new ct6((byte) 10);
                                k93Var.m6083l0(objM6051Q);
                            }
                            w73Var5 = (w73) objM6051Q;
                        }
                        if ((i2 & 32) != 0) {
                            m83VarM12516M = y95.m12516M(k93Var);
                            i7 = i3 & (-458753);
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                        } else {
                            i7 = i3;
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                            m83VarM12516M = m83Var2;
                        }
                    }
                    k93Var.m6091q();
                    objM4851u = i15.m4851u(Boolean.valueOf(z), k93Var);
                    i8 = i7;
                    ef5VarM4851u = i15.m4851u(w73Var, k93Var);
                    ef5VarM4851u2 = i15.m4851u(w73Var9, k93Var);
                    ef5VarM4851u3 = i15.m4851u(w73Var10, k93Var);
                    m83 m83Var6 = m83VarM12516M;
                    ef5VarM4851u4 = i15.m4851u(m83Var6, k93Var);
                    objMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                    w73 w73Var15 = w73Var9;
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    w73 w73Var16 = w73Var10;
                    if ((i8 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i9 = i8 & 14;
                    boolean z9 = z4;
                    if (i9 != 4) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    z6 = z9 | z5;
                    objM6051Q3 = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                        k93Var.m6083l0(objM6051Q3);
                    } else {
                        objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    ni0.m7547f(zz6Var2, boolValueOf3, (y73) objM6051Q3, k93Var);
                    boolean zM6074h3 = k93Var.m6074h(objMo1185g);
                    if (i9 != 4) {
                        z2 = false;
                    }
                    zM6070f = zM6074h3 | z2 | k93Var.m6070f(objM4851u) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u4) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5VarM4851u3);
                    Object objM6051Q6 = k93Var.m6051Q();
                    if (zM6070f) {
                        c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                        obj2 = objMo1185g;
                        zz6Var2 = zz6Var;
                        k93Var.m6083l0(c0183ev);
                    } else {
                        c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                        obj2 = objMo1185g;
                        zz6Var2 = zz6Var;
                        k93Var.m6083l0(c0183ev);
                    }
                    ni0.m7558l(zz6Var2, obj2, (m83) c0183ev, k93Var);
                    w73Var6 = w73Var15;
                    w73Var7 = w73Var16;
                    m83Var3 = m83Var6;
                } else {
                    k93Var.m6056W();
                    w73Var6 = w73Var4;
                    w73Var7 = w73Var5;
                    m83Var3 = m83Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(zz6Var2, z, w73Var, w73Var6, w73Var7, m83Var3, i, i2);
                }
            }
            i3 |= 3072;
            w73Var4 = w73Var2;
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    w73Var5 = w73Var3;
                    if (k93Var.m6074h(w73Var5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        m83Var2 = m83Var;
                        if (k93Var.m6074h(m83Var2)) {
                        }
                        i3 |= i11;
                    } else {
                        m83Var2 = m83Var;
                    }
                    i3 |= i11;
                } else {
                    m83Var2 = m83Var;
                }
                z2 = true;
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i3 & 1, z3)) {
                    k93Var.m6058Y();
                    i6 = i & 1;
                    obj = ti1.f33974a;
                    if (i6 != 0) {
                        if (i10 != 0) {
                            objM6051Q2 = k93Var.m6051Q();
                            if (objM6051Q2 == obj) {
                                objM6051Q2 = new ct6((byte) 9);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            w73Var8 = (w73) objM6051Q2;
                        } else {
                            w73Var8 = w73Var4;
                        }
                        if (i4 != 0) {
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == obj) {
                                objM6051Q = new ct6((byte) 10);
                                k93Var.m6083l0(objM6051Q);
                            }
                            w73Var5 = (w73) objM6051Q;
                        }
                        if ((i2 & 32) != 0) {
                            m83VarM12516M = y95.m12516M(k93Var);
                            i7 = i3 & (-458753);
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                        } else {
                            i7 = i3;
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                            m83VarM12516M = m83Var2;
                        }
                    } else {
                        if (i10 != 0) {
                            objM6051Q2 = k93Var.m6051Q();
                            if (objM6051Q2 == obj) {
                                objM6051Q2 = new ct6((byte) 9);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            w73Var8 = (w73) objM6051Q2;
                        } else {
                            w73Var8 = w73Var4;
                        }
                        if (i4 != 0) {
                            objM6051Q = k93Var.m6051Q();
                            if (objM6051Q == obj) {
                                objM6051Q = new ct6((byte) 10);
                                k93Var.m6083l0(objM6051Q);
                            }
                            w73Var5 = (w73) objM6051Q;
                        }
                        if ((i2 & 32) != 0) {
                            m83VarM12516M = y95.m12516M(k93Var);
                            i7 = i3 & (-458753);
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                        } else {
                            i7 = i3;
                            w73Var9 = w73Var8;
                            w73Var10 = w73Var5;
                            m83VarM12516M = m83Var2;
                        }
                    }
                    k93Var.m6091q();
                    objM4851u = i15.m4851u(Boolean.valueOf(z), k93Var);
                    i8 = i7;
                    ef5VarM4851u = i15.m4851u(w73Var, k93Var);
                    ef5VarM4851u2 = i15.m4851u(w73Var9, k93Var);
                    ef5VarM4851u3 = i15.m4851u(w73Var10, k93Var);
                    m83 m83Var7 = m83VarM12516M;
                    ef5VarM4851u4 = i15.m4851u(m83Var7, k93Var);
                    objMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                    w73 w73Var17 = w73Var9;
                    Boolean boolValueOf4 = Boolean.valueOf(z);
                    w73 w73Var18 = w73Var10;
                    if ((i8 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i9 = i8 & 14;
                    boolean z10 = z4;
                    if (i9 != 4) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    z6 = z10 | z5;
                    objM6051Q3 = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                        k93Var.m6083l0(objM6051Q3);
                    } else {
                        objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    ni0.m7547f(zz6Var2, boolValueOf4, (y73) objM6051Q3, k93Var);
                    boolean zM6074h4 = k93Var.m6074h(objMo1185g);
                    if (i9 != 4) {
                        z2 = false;
                    }
                    zM6070f = zM6074h4 | z2 | k93Var.m6070f(objM4851u) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u4) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5VarM4851u3);
                    Object objM6051Q7 = k93Var.m6051Q();
                    if (zM6070f) {
                        c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                        obj2 = objMo1185g;
                        zz6Var2 = zz6Var;
                        k93Var.m6083l0(c0183ev);
                    } else {
                        c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                        obj2 = objMo1185g;
                        zz6Var2 = zz6Var;
                        k93Var.m6083l0(c0183ev);
                    }
                    ni0.m7558l(zz6Var2, obj2, (m83) c0183ev, k93Var);
                    w73Var6 = w73Var17;
                    w73Var7 = w73Var18;
                    m83Var3 = m83Var7;
                } else {
                    k93Var.m6056W();
                    w73Var6 = w73Var4;
                    w73Var7 = w73Var5;
                    m83Var3 = m83Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(zz6Var2, z, w73Var, w73Var6, w73Var7, m83Var3, i, i2);
                }
            }
            i3 |= 24576;
            w73Var5 = w73Var3;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    m83Var2 = m83Var;
                    if (k93Var.m6074h(m83Var2)) {
                    }
                    i3 |= i11;
                } else {
                    m83Var2 = m83Var;
                }
                i3 |= i11;
            } else {
                m83Var2 = m83Var;
            }
            z2 = true;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                k93Var.m6058Y();
                i6 = i & 1;
                obj = ti1.f33974a;
                if (i6 != 0) {
                    if (i10 != 0) {
                        objM6051Q2 = k93Var.m6051Q();
                        if (objM6051Q2 == obj) {
                            objM6051Q2 = new ct6((byte) 9);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        w73Var8 = (w73) objM6051Q2;
                    } else {
                        w73Var8 = w73Var4;
                    }
                    if (i4 != 0) {
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == obj) {
                            objM6051Q = new ct6((byte) 10);
                            k93Var.m6083l0(objM6051Q);
                        }
                        w73Var5 = (w73) objM6051Q;
                    }
                    if ((i2 & 32) != 0) {
                        m83VarM12516M = y95.m12516M(k93Var);
                        i7 = i3 & (-458753);
                        w73Var9 = w73Var8;
                        w73Var10 = w73Var5;
                    } else {
                        i7 = i3;
                        w73Var9 = w73Var8;
                        w73Var10 = w73Var5;
                        m83VarM12516M = m83Var2;
                    }
                } else {
                    if (i10 != 0) {
                        objM6051Q2 = k93Var.m6051Q();
                        if (objM6051Q2 == obj) {
                            objM6051Q2 = new ct6((byte) 9);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        w73Var8 = (w73) objM6051Q2;
                    } else {
                        w73Var8 = w73Var4;
                    }
                    if (i4 != 0) {
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == obj) {
                            objM6051Q = new ct6((byte) 10);
                            k93Var.m6083l0(objM6051Q);
                        }
                        w73Var5 = (w73) objM6051Q;
                    }
                    if ((i2 & 32) != 0) {
                        m83VarM12516M = y95.m12516M(k93Var);
                        i7 = i3 & (-458753);
                        w73Var9 = w73Var8;
                        w73Var10 = w73Var5;
                    } else {
                        i7 = i3;
                        w73Var9 = w73Var8;
                        w73Var10 = w73Var5;
                        m83VarM12516M = m83Var2;
                    }
                }
                k93Var.m6091q();
                objM4851u = i15.m4851u(Boolean.valueOf(z), k93Var);
                i8 = i7;
                ef5VarM4851u = i15.m4851u(w73Var, k93Var);
                ef5VarM4851u2 = i15.m4851u(w73Var9, k93Var);
                ef5VarM4851u3 = i15.m4851u(w73Var10, k93Var);
                m83 m83Var8 = m83VarM12516M;
                ef5VarM4851u4 = i15.m4851u(m83Var8, k93Var);
                objMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                w73 w73Var19 = w73Var9;
                Boolean boolValueOf5 = Boolean.valueOf(z);
                w73 w73Var110 = w73Var10;
                if ((i8 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                i9 = i8 & 14;
                boolean z11 = z4;
                if (i9 != 4) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                z6 = z11 | z5;
                objM6051Q3 = k93Var.m6051Q();
                if (z6) {
                    objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new zh0(z, zz6Var2, (byte) 6);
                    k93Var.m6083l0(objM6051Q3);
                }
                ni0.m7547f(zz6Var2, boolValueOf5, (y73) objM6051Q3, k93Var);
                boolean zM6074h5 = k93Var.m6074h(objMo1185g);
                if (i9 != 4) {
                    z2 = false;
                }
                zM6070f = zM6074h5 | z2 | k93Var.m6070f(objM4851u) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u4) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5VarM4851u3);
                Object objM6051Q8 = k93Var.m6051Q();
                if (zM6070f) {
                    c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                    obj2 = objMo1185g;
                    zz6Var2 = zz6Var;
                    k93Var.m6083l0(c0183ev);
                } else {
                    c0183ev = new C0183ev(objMo1185g, zz6Var, objM4851u, ef5VarM4851u2, ef5VarM4851u4, ef5VarM4851u, ef5VarM4851u3, null, (byte) 8);
                    obj2 = objMo1185g;
                    zz6Var2 = zz6Var;
                    k93Var.m6083l0(c0183ev);
                }
                ni0.m7558l(zz6Var2, obj2, (m83) c0183ev, k93Var);
                w73Var6 = w73Var19;
                w73Var7 = w73Var110;
                m83Var3 = m83Var8;
            } else {
                k93Var.m6056W();
                w73Var6 = w73Var4;
                w73Var7 = w73Var5;
                m83Var3 = m83Var2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(zz6Var2, z, w73Var, w73Var6, w73Var7, m83Var3, i, i2);
            }
        }

        /* JADX INFO: renamed from: c */
        public static final void m12268c(k93 k93Var, ob5 ob5Var) {
            C0801vk c0801vk = C0801vk.f37202j;
            int iHashCode = Long.hashCode(k93Var.f17470T);
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            n16 n16VarM6082l = k93Var.m6082l();
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, c0801vk);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            k93Var.m6090p(true);
        }

        /* JADX INFO: renamed from: d */
        public static qt7 m12269d(int i) {
            int i2 = (i & 1) != 0 ? 8 : 10;
            float f = i2;
            float fCos = 1.0f / ((float) Math.cos(hh9.f12826b / f));
            mo1 mo1Var = new mo1(2, 1.0f);
            float[] fArr = new float[i2 << 1];
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                long jM12291z = m12291z(hh9.m4538c(fCos, (hh9.f12826b / f) * 2.0f * i4), xw2.m12326a(0.0f, 0.0f));
                int i5 = i3 + 1;
                fArr[i3] = m12284s(jM12291z);
                i3 += 2;
                fArr[i5] = m12285t(jM12291z);
            }
            return y95.m12529g(fArr, mo1Var, null, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: e */
        public static boolean m12270e(File file, InputStream inputStream) throws Throwable {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i != -1) {
                                fileOutputStream2.write(bArr, 0, i);
                            } else {
                                try {
                                    break;
                                } catch (IOException unused) {
                                }
                            }
                        }
                        fileOutputStream2.close();
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        return true;
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
        }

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
        /* JADX INFO: renamed from: f */
        public static final void m12271f(rd3 rd3Var, gi9 gi9Var) {
            ArrayList arrayList = gi9Var.f11197r;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ii9 ii9Var = (ii9) arrayList.get(i);
                if (ii9Var instanceof ki9) {
                    iz5 iz5Var = new iz5();
                    ki9 ki9Var = (ki9) ii9Var;
                    iz5Var.f15416d = ki9Var.f17939j;
                    iz5Var.f15426n = true;
                    iz5Var.m12175c();
                    iz5Var.f15431s.m13060l(ki9Var.f17940k ? 1 : 0);
                    iz5Var.m12175c();
                    iz5Var.m12175c();
                    iz5Var.f15414b = ki9Var.f17941l;
                    iz5Var.m12175c();
                    iz5Var.f15415c = ki9Var.f17942m;
                    iz5Var.m12175c();
                    iz5Var.f15419g = ki9Var.f17943n;
                    iz5Var.m12175c();
                    iz5Var.f15417e = ki9Var.f17944o;
                    iz5Var.m12175c();
                    iz5Var.f15418f = ki9Var.f17945p;
                    iz5Var.f15427o = true;
                    iz5Var.m12175c();
                    iz5Var.f15420h = ki9Var.f17946q;
                    iz5Var.f15427o = true;
                    iz5Var.m12175c();
                    iz5Var.f15421i = ki9Var.f17947r;
                    iz5Var.f15427o = true;
                    iz5Var.m12175c();
                    iz5Var.f15422j = ki9Var.f17948s;
                    iz5Var.f15427o = true;
                    iz5Var.m12175c();
                    iz5Var.f15423k = ki9Var.f17949t;
                    iz5Var.f15428p = true;
                    iz5Var.m12175c();
                    iz5Var.f15424l = ki9Var.f17950u;
                    iz5Var.f15428p = true;
                    iz5Var.m12175c();
                    iz5Var.f15425m = ki9Var.f17951v;
                    iz5Var.f15428p = true;
                    iz5Var.m12175c();
                    rd3Var.m9247e(i, iz5Var);
                } else if (ii9Var instanceof gi9) {
                    rd3 rd3Var2 = new rd3();
                    gi9 gi9Var2 = (gi9) ii9Var;
                    rd3Var2.f30319k = gi9Var2.f11188i;
                    rd3Var2.m12175c();
                    rd3Var2.f30320l = gi9Var2.f11189j;
                    rd3Var2.f30327s = true;
                    rd3Var2.m12175c();
                    rd3Var2.f30323o = gi9Var2.f11192m;
                    rd3Var2.f30327s = true;
                    rd3Var2.m12175c();
                    rd3Var2.f30324p = gi9Var2.f11193n;
                    rd3Var2.f30327s = true;
                    rd3Var2.m12175c();
                    rd3Var2.f30325q = gi9Var2.f11194o;
                    rd3Var2.f30327s = true;
                    rd3Var2.m12175c();
                    rd3Var2.f30326r = gi9Var2.f11195p;
                    rd3Var2.f30327s = true;
                    rd3Var2.m12175c();
                    rd3Var2.f30321m = gi9Var2.f11190k;
                    rd3Var2.f30327s = true;
                    rd3Var2.m12175c();
                    rd3Var2.f30322n = gi9Var2.f11191l;
                    rd3Var2.f30327s = true;
                    rd3Var2.m12175c();
                    rd3Var2.f30314f = gi9Var2.f11196q;
                    rd3Var2.f30315g = true;
                    rd3Var2.m12175c();
                    m12271f(rd3Var2, gi9Var2);
                    rd3Var.m9247e(i, rd3Var2);
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public static final xi5 m12272g(Context context) {
            context.getClass();
            xi5 xi5Var = new xi5(context);
            ii5 ii5Var = xi5Var.f40371b;
            uj5 uj5Var = ii5Var.f14655t;
            uj5Var.m10723a(new xh1(uj5Var));
            uj5 uj5Var2 = ii5Var.f14655t;
            uj5Var2.m10723a(new zh1());
            uj5Var2.m10723a(new n82());
            return xi5Var;
        }

        /* JADX INFO: renamed from: h */
        public static final long m12273h(float f, long j) {
            return xw2.m12326a(m12284s(j) / f, m12285t(j) / f);
        }

        /* JADX INFO: renamed from: i */
        public static final float m12274i(long j, long j2) {
            return (m12285t(j2) * m12285t(j)) + (m12284s(j2) * m12284s(j));
        }

        /* JADX WARN: Code duplicated, block: B:118:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:70:0x0141 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:71:0x0143  */
        /* JADX WARN: Code duplicated, block: B:73:0x0146  */
        /* JADX WARN: Code duplicated, block: B:75:0x014b  */
        /* JADX WARN: Code duplicated, block: B:79:0x0153 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:80:0x0155  */
        /* JADX WARN: Code duplicated, block: B:82:0x0158  */
        /* JADX WARN: Code duplicated, block: B:87:0x0162 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:88:0x0164  */
        /* JADX WARN: Code duplicated, block: B:90:0x0167  */
        /* JADX WARN: Code duplicated, block: B:92:0x016c A[PHI: r6
  0x016c: PHI (r6v6 android.graphics.Bitmap) = 
  (r6v4 android.graphics.Bitmap)
  (r6v5 android.graphics.Bitmap)
  (r6v11 android.graphics.Bitmap)
  (r6v11 android.graphics.Bitmap)
 binds: [B:83:0x015b, B:91:0x016a, B:57:0x0123, B:58:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: j */
        public static final byte[] m12275j(byte[] bArr) throws Throwable {
            Throwable th;
            Bitmap bitmap;
            Bitmap bitmapDecodeByteArray;
            Bitmap bitmapCreateBitmap;
            Bitmap bitmap2;
            bArr.getClass();
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                if (options.outWidth <= 0 || options.outHeight <= 0) {
                    return null;
                }
                int i2 = 1;
                while (true) {
                    int i3 = options.outWidth;
                    if (((long) i3) / ((long) i2) <= 3840) {
                        int i4 = options.outHeight;
                        if (((long) i4) / ((long) i2) <= 3840 && (((long) i3) / ((long) i2)) * (((long) i4) / ((long) i2)) <= 4000000) {
                            break;
                        }
                    }
                    i2 <<= 1;
                }
                int length = bArr.length;
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i2;
                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
                if (bitmapDecodeByteArray == null) {
                    return null;
                }
                try {
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                        try {
                            int attributeInt = new ExifInterface(byteArrayInputStream).getAttributeInt("Orientation", 1);
                            byteArrayInputStream.close();
                            i = attributeInt;
                            try {
                                Matrix matrix = new Matrix();
                                switch (i) {
                                    case 2:
                                        matrix.setScale(-1.0f, 1.0f);
                                        break;
                                    case 3:
                                        matrix.setRotate(180.0f);
                                        break;
                                    case 4:
                                        matrix.setScale(1.0f, -1.0f);
                                        break;
                                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                                        matrix.setRotate(90.0f);
                                        matrix.postScale(-1.0f, 1.0f);
                                        break;
                                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                        matrix.setRotate(90.0f);
                                        break;
                                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                        matrix.setRotate(-90.0f);
                                        matrix.postScale(-1.0f, 1.0f);
                                        break;
                                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                                        matrix.setRotate(-90.0f);
                                        break;
                                }
                                float fMax = 1920.0f / Math.max(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                                float f = fMax <= 1.0f ? fMax : 1.0f;
                                matrix.postScale(f, f);
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                                bitmapCreateBitmap.getClass();
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    Iterator it = zl5.m13005E(88, 75, 60).iterator();
                                    while (it.hasNext()) {
                                        int iIntValue = ((Number) it.next()).intValue();
                                        byteArrayOutputStream.reset();
                                        if (bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, iIntValue, byteArrayOutputStream) && byteArrayOutputStream.size() <= 5242880) {
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            bitmap2 = bitmapCreateBitmap != bitmapDecodeByteArray ? bitmapCreateBitmap : null;
                                            if (bitmap2 != null) {
                                                bitmap2.recycle();
                                            }
                                            bitmapDecodeByteArray.recycle();
                                            return byteArray;
                                        }
                                    }
                                    if (bitmapCreateBitmap == bitmapDecodeByteArray) {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        bitmapCreateBitmap.recycle();
                                    }
                                } catch (Exception unused) {
                                    if (bitmapCreateBitmap != null) {
                                        if (bitmapCreateBitmap == bitmapDecodeByteArray) {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            bitmapCreateBitmap.recycle();
                                        }
                                    }
                                    if (bitmapDecodeByteArray != null) {
                                    }
                                    return null;
                                } catch (OutOfMemoryError unused2) {
                                    if (bitmapCreateBitmap != 0) {
                                        if (bitmapCreateBitmap == bitmapDecodeByteArray) {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            bitmapCreateBitmap.recycle();
                                        }
                                    }
                                    if (bitmapDecodeByteArray != null) {
                                    }
                                    return null;
                                } catch (Throwable th2) {
                                    bitmap = bitmapCreateBitmap;
                                    th = th2;
                                    if (bitmap != null) {
                                        bitmap2 = bitmap != bitmapDecodeByteArray ? bitmap : null;
                                        if (bitmap2 != null) {
                                            bitmap2.recycle();
                                        }
                                    }
                                    if (bitmapDecodeByteArray != null) {
                                        throw th;
                                    }
                                    bitmapDecodeByteArray.recycle();
                                    throw th;
                                }
                            } catch (Exception unused3) {
                                bitmapCreateBitmap = null;
                            }
                            bitmapDecodeByteArray.recycle();
                            return null;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                b04.m775m(byteArrayInputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (OutOfMemoryError unused4) {
                        bitmapCreateBitmap = null;
                        if (bitmapCreateBitmap != 0) {
                            if (bitmapCreateBitmap == bitmapDecodeByteArray) {
                                bitmapCreateBitmap = null;
                            }
                            if (bitmapCreateBitmap != null) {
                                bitmapCreateBitmap.recycle();
                            }
                        }
                        if (bitmapDecodeByteArray != null) {
                            bitmapDecodeByteArray.recycle();
                        }
                        return null;
                    } catch (Throwable th5) {
                        th = th5;
                        bitmap = null;
                        if (bitmap != null) {
                            if (bitmap != bitmapDecodeByteArray) {
                            }
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        if (bitmapDecodeByteArray != null) {
                            throw th;
                        }
                        bitmapDecodeByteArray.recycle();
                        throw th;
                    }
                } catch (Exception unused5) {
                }
            } catch (Exception unused6) {
                bitmapCreateBitmap = null;
                bitmapDecodeByteArray = null;
            } catch (OutOfMemoryError unused7) {
                bitmapCreateBitmap = null;
                bitmapDecodeByteArray = null;
            } catch (Throwable th6) {
                th = th6;
                bitmap = null;
                bitmapDecodeByteArray = null;
            }
            if (bitmapCreateBitmap != null) {
                if (bitmapCreateBitmap == bitmapDecodeByteArray) {
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap.recycle();
                }
            }
            if (bitmapDecodeByteArray != null) {
                bitmapDecodeByteArray.recycle();
            }
            return null;
        }

        /* JADX INFO: renamed from: k */
        public static final b15 m12276k(Matcher matcher, int i, CharSequence charSequence) {
            if (matcher.find(i)) {
                return new b15(matcher, charSequence);
            }
            return null;
        }

        /* JADX INFO: renamed from: l */
        public static final float m12277l(long j) {
            return (float) Math.sqrt((m12285t(j) * m12285t(j)) + (m12284s(j) * m12284s(j)));
        }

        /* JADX INFO: renamed from: m */
        public static final float m12278m(sw8 sw8Var, int i) {
            if (i < 0) {
                return 0.0f;
            }
            rw8 rw8Var = sw8Var.f32982a;
            fd5 fd5Var = sw8Var.f32983b;
            if (rw8Var.f31251a.f32825j.length() == 0) {
                return 0.0f;
            }
            int iMin = Math.min(fd5Var.m3456d(i), Math.min(fd5Var.f9232b - 1, fd5Var.f9236f - 1));
            if (i > fd5Var.m3455c(iMin, false)) {
                return 0.0f;
            }
            fd5Var.m3464l(iMin);
            ArrayList arrayList = fd5Var.f9238h;
            tx5 tx5Var = (tx5) arrayList.get(fy4.m3738Z(iMin, arrayList));
            return tx5Var.f34823a.f32532d.m9003h(iMin - tx5Var.f34826d);
        }

        /* JADX INFO: renamed from: n */
        public static final pr3 m12279n() {
            pr3 pr3Var = f40707b;
            if (pr3Var != null) {
                return pr3Var;
            }
            or3 or3Var = new or3("AutoMirrored.Outlined.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
            int i = hi9.f12865a;
            te8 te8Var = new te8(bc1.f2448b);
            vk1 vk1Var = new vk1((byte) 14);
            vk1Var.m11052F(14.0f, 10.0f);
            vk1Var.m11047A(3.0f);
            vk1Var.m11061O(2.0f);
            vk1Var.m11048B(11.0f);
            vk1Var.m11060N(10.0f);
            vk1Var.m11064w();
            vk1Var.m11052F(14.0f, 6.0f);
            vk1Var.m11047A(3.0f);
            vk1Var.m11061O(2.0f);
            vk1Var.m11048B(11.0f);
            vk1Var.m11060N(6.0f);
            vk1Var.m11064w();
            vk1Var.m11052F(18.0f, 14.0f);
            vk1Var.m11061O(-4.0f);
            vk1Var.m11048B(-2.0f);
            vk1Var.m11061O(4.0f);
            vk1Var.m11048B(-4.0f);
            vk1Var.m11061O(2.0f);
            vk1Var.m11048B(4.0f);
            vk1Var.m11061O(4.0f);
            vk1Var.m11048B(2.0f);
            vk1Var.m11061O(-4.0f);
            vk1Var.m11048B(4.0f);
            vk1Var.m11061O(-2.0f);
            vk1Var.m11047A(18.0f);
            vk1Var.m11064w();
            vk1Var.m11052F(3.0f, 16.0f);
            vk1Var.m11048B(7.0f);
            vk1Var.m11061O(-2.0f);
            vk1Var.m11047A(3.0f);
            vk1Var.m11060N(16.0f);
            vk1Var.m11064w();
            or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
            pr3 pr3VarM8125e = or3Var.m8125e();
            f40707b = pr3VarM8125e;
            return pr3VarM8125e;
        }

        /* JADX INFO: renamed from: o */
        public static final int m12280o(int i, int i2, int i3) {
            if (i3 > 0) {
                if (i < i2) {
                    int i4 = i2 % i3;
                    if (i4 < 0) {
                        i4 += i3;
                    }
                    int i5 = i % i3;
                    if (i5 < 0) {
                        i5 += i3;
                    }
                    int i6 = (i4 - i5) % i3;
                    if (i6 < 0) {
                        i6 += i3;
                    }
                    return i2 - i6;
                }
            } else {
                if (i3 >= 0) {
                    fr2.m3618q("Step is zero.");
                    return 0;
                }
                if (i > i2) {
                    int i7 = -i3;
                    int i8 = i % i7;
                    if (i8 < 0) {
                        i8 += i7;
                    }
                    int i9 = i2 % i7;
                    if (i9 < 0) {
                        i9 += i7;
                    }
                    int i10 = (i8 - i9) % i7;
                    if (i10 < 0) {
                        i10 += i7;
                    }
                    return i10 + i2;
                }
            }
            return i2;
        }

        /* JADX INFO: renamed from: p */
        public static final zt7 m12281p(o15 o15Var) {
            Object objMo31y = o15Var.mo31y();
            if (objMo31y instanceof zt7) {
                return (zt7) objMo31y;
            }
            return null;
        }

        /* JADX INFO: renamed from: q */
        public static File m12282q(Context context) {
            File cacheDir = context.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
            for (int i = 0; i < 100; i++) {
                File file = new File(cacheDir, ov6.m8185m(i, str));
                try {
                    if (file.createNewFile()) {
                        return file;
                    }
                } catch (IOException unused) {
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: r */
        public static final float m12283r(zt7 zt7Var) {
            if (zt7Var != null) {
                return zt7Var.f43926a;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: s */
        public static final float m12284s(long j) {
            return Float.intBitsToFloat((int) (j >> 32));
        }

        /* JADX INFO: renamed from: t */
        public static final float m12285t(long j) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }

        /* JADX INFO: renamed from: u */
        public static final int m12286u(w18 w18Var, byte b, int i, int i2) {
            if (i < 0 || i >= w18Var.m11235b()) {
                fr2.m3611j(String.valueOf(i));
                return 0;
            }
            if (i > i2 || i2 > w18Var.m11235b()) {
                fr2.m3611j(String.valueOf(i2));
                return 0;
            }
            int i3 = w18Var.f37965b;
            byte[] bArr = w18Var.f37964a;
            while (i < i2) {
                if (bArr[i3 + i] == b) {
                    return i;
                }
                i++;
            }
            return -1;
        }

        /* JADX INFO: renamed from: v */
        public static do8 m12287v(do8 do8Var) {
            if ((do8Var instanceof fo8) || (do8Var instanceof eo8)) {
                return do8Var;
            }
            return do8Var instanceof Serializable ? new eo8(do8Var) : new fo8(do8Var);
        }

        /* JADX INFO: renamed from: w */
        public static final long m12288w(long j, long j2) {
            return xw2.m12326a(m12284s(j) - m12284s(j2), m12285t(j) - m12285t(j2));
        }

        /* JADX INFO: renamed from: x */
        public static MappedByteBuffer m12289x(Context context, Uri uri) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                    return null;
                }
                try {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        FileChannel channel = fileInputStream.getChannel();
                        MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return map;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (IOException unused) {
            }
        }

        /* JADX INFO: renamed from: y */
        public static final wo4 m12290y(String str) {
            String rawAuthority;
            boolean z;
            str.getClass();
            Integer num = null;
            try {
                URI uri = new URI(str);
                String scheme = uri.getScheme();
                if (scheme != null && (rawAuthority = uri.getRawAuthority()) != null) {
                    String host = uri.getHost();
                    if (host != null) {
                        String strM7633F0 = nl8.m7633F0('@', rawAuthority, rawAuthority);
                        String rawPath = uri.getRawPath();
                        rawPath.getClass();
                        boolean z2 = uri.getRawUserInfo() != null;
                        z = strM7633F0.length() > host.length();
                        int port = uri.getPort();
                        return new wo4(scheme, host, rawPath, z2, z, (port < 0 || port >= 65536) ? null : Integer.valueOf(port));
                    }
                    if (scheme.equalsIgnoreCase("https") || scheme.equalsIgnoreCase("http")) {
                        URL url = uri.toURL();
                        String host2 = url.getHost();
                        host2.getClass();
                        for (int i = 0; i < host2.length(); i++) {
                            if (host2.charAt(i) > 127) {
                                String ascii = IDN.toASCII(url.getHost(), 2);
                                ascii.getClass();
                                String rawPath2 = uri.getRawPath();
                                rawPath2.getClass();
                                boolean z3 = url.getUserInfo() != null;
                                z = nl8.m7633F0('@', rawAuthority, rawAuthority).length() > url.getHost().length();
                                int port2 = url.getPort();
                                Integer numValueOf = Integer.valueOf(port2);
                                if (port2 >= 0 && port2 < 65536) {
                                    num = numValueOf;
                                }
                                return new wo4(scheme, ascii, rawPath2, z3, z, num);
                            }
                        }
                    }
                }
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            }
            return null;
        }

        /* JADX INFO: renamed from: z */
        public static final long m12291z(long j, long j2) {
            return xw2.m12326a(m12284s(j2) + m12284s(j), m12285t(j2) + m12285t(j));
        }
    }
