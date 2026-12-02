package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u77 {

    /* JADX INFO: renamed from: a */
    public static final long f35255a = jo7.m5801h(4278913803L);

    /* JADX INFO: renamed from: b */
    public static final long f35256b = jo7.m5801h(4288387995L);

    /* JADX INFO: renamed from: c */
    public static final long f35257c = jo7.m5801h(4294941599L);

    /* JADX INFO: renamed from: a */
    public static final void m10650a(String str, b45 b45Var, boolean z, boolean z2, w73 w73Var, k93 k93Var, int i) {
        Object obj;
        mx0 mx0Var;
        nk3 nk3Var;
        C0769up c0769up;
        qh1 qh1Var;
        qh1 qh1Var2;
        lb5 lb5Var;
        dc4 dc4Var;
        qh1 qh1Var3;
        qh1 qh1Var4;
        boolean z3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1774437667);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(b45Var) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6072g(z2) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192);
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM8834C = qp4.m8834C(ob8.m7970n(lb5Var2, 88.0f), 0.0f, z2, null, new tr7(0), w73Var, 5);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                objM6051Q = new h67((byte) 15);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z4 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z4) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 84.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
            long jM5801h = jo7.m5801h(4280624421L);
            nk3 nk3Var2 = e65.f7205r;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var2);
            mx0 mx0Var2 = fv7.f10109n;
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var2, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var7, k93Var2);
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P2);
            if (b45Var == null && nl8.m7654p0(str)) {
                k93Var2.m6065c0(-1559763383);
                qh1Var4 = qh1Var6;
                lq3.m6935a(s85.m9670q(), null, ob8.m7970n(lb5Var2, 38.0f), f35256b, k93Var2, 3504, 0);
                k93Var2.m6090p(false);
                z3 = false;
                lb5Var = lb5Var2;
                dc4Var = dc4Var2;
                qh1Var3 = qh1Var5;
                mx0Var = mx0Var2;
                c0769up = c0769up2;
                nk3Var = nk3Var2;
                qh1Var = qh1Var7;
                qh1Var2 = qh1Var8;
            } else {
                k93Var2.m6065c0(-1559900620);
                if (b45Var == null || (obj = b45Var.f2059a) == null) {
                    obj = str;
                }
                mx0Var = mx0Var2;
                nk3Var = nk3Var2;
                c0769up = c0769up2;
                qh1Var = qh1Var7;
                qh1Var2 = qh1Var8;
                lb5Var = lb5Var2;
                dc4Var = dc4Var2;
                qh1Var3 = qh1Var5;
                qh1Var4 = qh1Var6;
                z3 = false;
                l14.m6457d(obj, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(uz0.f36301a.m10834b(lb5Var, fv7.f10113r), 28.0f), 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01e8: INVOKE (r2v4 'ob5VarM11969p2' ob5) = 
                  (wrap ob5:0x01db: INVOKE 
                  (wrap ob5:0x01d7: INVOKE 
                  (wrap ob5:0x01d1: INVOKE 
                  (wrap uz0:0x01cf: SGET  A[WRAPPED] (LINE:464) uz0.a uz0)
                  (r3v3 'lb5Var' lb5)
                  (wrap mx0:0x01cd: SGET  A[WRAPPED] (LINE:462) fv7.r mx0)
                 VIRTUAL call: uz0.b(ob5, mx0):ob5 A[MD:(ob5, mx0):ob5 (m), WRAPPED] (LINE:466))
                  (28.0f float)
                 STATIC call: ob8.n(ob5, float):ob5 A[MD:(ob5, float):ob5 (m), WRAPPED] (LINE:472))
                  (r16v2 ?? I:??[OBJECT, ARRAY])
                 STATIC call: e72.h(ob5, k78):ob5 A[MD:(ob5, k78):ob5 (m), WRAPPED] (LINE:476))
                  (wrap long:0x01e4: INVOKE (4281742902L long) STATIC call: jo7.h(long):long A[MD:(long):long (m), WRAPPED] (LINE:485))
                  (r2v3 'nk3Var' nk3)
                 STATIC call: x8.p(ob5, long, k78):ob5 A[DECLARE_VAR, MD:(ob5, long, k78):ob5 (m)] (LINE:489) in method: u77.a(java.lang.String, b45, boolean, boolean, w73, k93, int):void, file: classes.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v2 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 687
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.u77.m10650a(java.lang.String, b45, boolean, boolean, w73, k93, int):void");
        }

        /* JADX INFO: renamed from: b */
        public static final void m10651b(String str, b45 b45Var, k93 k93Var, int i) {
            String str2 = str;
            k93 k93Var2 = k93Var;
            k93Var2.m6067d0(14542558);
            int i2 = i | (k93Var2.m6070f(str2) ? 4 : 2) | (k93Var2.m6074h(b45Var) ? 32 : 16);
            if (!k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
                k93Var2.m6056W();
            } else if (b45Var != null) {
                k93Var2.m6065c0(-554251076);
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 650.0f);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7964h);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                byte[] bArr = b45Var.f2059a;
                ob5 ob5VarM2813g = e72.m2813g(jo7.m5819z(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 450.0f), 0.24f, 1.0f, true), 64.0f, 64.0f, null);
                C0769up c0769up = tm1.f34371a;
                l14.m6457d(bArr, null, ob5VarM2813g, null, null, null, c0769up, 0.65f, null, 0, false, null, k93Var2, 113246256, 0, 7800);
                k93Var2 = k93Var;
                l14.m6457d(b45Var.f2059a, null, jo7.m5819z(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 260.0f), 0.6f, 1.0f, true), null, null, null, c0769up, 0.0f, null, 0, false, null, k93Var2, 12582960, 0, 8056);
                k93Var2.m6090p(true);
                k93Var2.m6090p(false);
                str2 = str;
            } else if (nl8.m7654p0(str)) {
                str2 = str;
                k93Var2.m6065c0(-553540060);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-553717845);
                str2 = str;
                ka5.m6132b(str2, f35255a, 260.0f, 420.0f, 650.0f, null, 0.6f, 1.0f, null, null, null, null, false, k93Var2, (i2 & 14) | 14183856, 0, 7968);
                k93Var2.m6090p(false);
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new iw3(str2, b45Var, i, (byte) 22);
            }
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0367  */
        /* JADX WARN: Code duplicated, block: B:106:0x036f A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:107:0x0371  */
        /* JADX WARN: Code duplicated, block: B:110:0x0397 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:111:0x0399  */
        /* JADX WARN: Code duplicated, block: B:113:0x03c9  */
        /* JADX WARN: Code duplicated, block: B:115:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:118:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:121:0x043c  */
        /* JADX WARN: Code duplicated, block: B:123:0x0448  */
        /* JADX WARN: Code duplicated, block: B:124:0x0465  */
        /* JADX WARN: Code duplicated, block: B:127:0x04c7  */
        /* JADX WARN: Code duplicated, block: B:132:0x04d3  */
        /* JADX WARN: Code duplicated, block: B:135:0x04dc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:136:0x04de  */
        /* JADX WARN: Code duplicated, block: B:138:0x0511  */
        /* JADX WARN: Code duplicated, block: B:140:0x0534  */
        /* JADX WARN: Code duplicated, block: B:145:0x0541  */
        /* JADX WARN: Code duplicated, block: B:148:0x0549 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:150:0x0568  */
        /* JADX WARN: Code duplicated, block: B:153:0x05c8  */
        /* JADX WARN: Code duplicated, block: B:156:0x05cd  */
        /* JADX WARN: Code duplicated, block: B:160:0x0614  */
        /* JADX WARN: Code duplicated, block: B:162:0x0621  */
        /* JADX WARN: Code duplicated, block: B:164:0x0624  */
        /* JADX WARN: Code duplicated, block: B:166:0x0627  */
        /* JADX WARN: Code duplicated, block: B:167:0x0632  */
        /* JADX WARN: Code duplicated, block: B:168:0x064a  */
        /* JADX WARN: Code duplicated, block: B:169:0x0662  */
        /* JADX WARN: Code duplicated, block: B:172:0x067f  */
        /* JADX WARN: Code duplicated, block: B:175:0x069f  */
        /* JADX WARN: Code duplicated, block: B:180:0x06ab  */
        /* JADX WARN: Code duplicated, block: B:183:0x06b2 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:185:0x06bd  */
        /* JADX WARN: Code duplicated, block: B:188:0x06e6  */
        /* JADX WARN: Code duplicated, block: B:189:0x06f0  */
        /* JADX WARN: Code duplicated, block: B:192:0x06f6  */
        /* JADX WARN: Code duplicated, block: B:193:0x06f9  */
        /* JADX WARN: Code duplicated, block: B:196:0x070f A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:197:0x0711  */
        /* JADX WARN: Code duplicated, block: B:200:0x0769  */
        /* JADX WARN: Code duplicated, block: B:205:0x0775  */
        /* JADX WARN: Code duplicated, block: B:208:0x077c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:210:0x0786  */
        /* JADX WARN: Code duplicated, block: B:213:0x07b6  */
        /* JADX WARN: Code duplicated, block: B:214:0x07bf  */
        /* JADX WARN: Code duplicated, block: B:217:0x07e3  */
        /* JADX WARN: Code duplicated, block: B:220:0x07e8  */
        /* JADX WARN: Code duplicated, block: B:224:0x0822  */
        /* JADX WARN: Code duplicated, block: B:225:0x0833  */
        /* JADX WARN: Code duplicated, block: B:227:0x0856  */
        /* JADX WARN: Code duplicated, block: B:229:0x0864  */
        /* JADX WARN: Code duplicated, block: B:231:0x0883  */
        /* JADX WARN: Code duplicated, block: B:236:0x0891  */
        /* JADX WARN: Code duplicated, block: B:238:0x0894  */
        /* JADX WARN: Code duplicated, block: B:239:0x08a1  */
        /* JADX WARN: Code duplicated, block: B:243:0x08fb  */
        /* JADX WARN: Code duplicated, block: B:245:0x0903  */
        /* JADX WARN: Code duplicated, block: B:248:0x09d1  */
        /* JADX WARN: Code duplicated, block: B:249:0x09d5  */
        /* JADX WARN: Code duplicated, block: B:252:0x0a10  */
        /* JADX WARN: Code duplicated, block: B:258:0x0a1e  */
        /* JADX WARN: Code duplicated, block: B:261:0x0a2d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:262:0x0a2f  */
        /* JADX WARN: Code duplicated, block: B:265:0x0a6f  */
        /* JADX WARN: Code duplicated, block: B:267:0x0a73  */
        /* JADX WARN: Code duplicated, block: B:270:0x0a7c  */
        /* JADX WARN: Code duplicated, block: B:272:0x0a80  */
        /* JADX WARN: Code duplicated, block: B:276:0x0a8a A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:277:0x0a8c  */
        /* JADX WARN: Code duplicated, block: B:280:0x0ac1  */
        /* JADX WARN: Code duplicated, block: B:282:0x0ac9  */
        /* JADX WARN: Code duplicated, block: B:287:0x0ad5  */
        /* JADX WARN: Code duplicated, block: B:290:0x0adc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:292:0x0ae0  */
        /* JADX WARN: Code duplicated, block: B:294:0x0b3f  */
        /* JADX WARN: Code duplicated, block: B:88:0x0263 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:90:0x0268  */
        /* JADX WARN: Code duplicated, block: B:93:0x02b6  */
        /* JADX WARN: Code duplicated, block: B:95:0x02be  */
        /* JADX WARN: Code duplicated, block: B:98:0x035b  */
        /* JADX INFO: renamed from: c */
        public static final void m10652c(y77 y77Var, o77 o77Var, ob5 ob5Var, jy7 jy7Var, k93 k93Var, int i) {
            int i2;
            dc4 dc4Var;
            o77 o77Var2;
            boolean z;
            boolean z2;
            Object objM6051Q;
            C0769up c0769up;
            w73 w73Var;
            dc4 dc4Var2;
            qh1 qh1Var;
            long j;
            dc4 dc4Var3;
            boolean z3;
            boolean z4;
            Object objM6051Q2;
            long j2;
            boolean z5;
            Object objM6051Q3;
            C0769up c0769up2;
            boolean zM6074h;
            Object objM6051Q4;
            C0769up c0769up3;
            String strM12495e;
            boolean z6;
            Object objM6051Q5;
            C0769up c0769up4;
            int i3;
            long jM5801h;
            boolean z7;
            boolean zM6074h2;
            Object objM6051Q6;
            C0769up c0769up5;
            boolean z8;
            Object objM6051Q7;
            float f;
            lb5 lb5Var;
            C0769up c0769up6;
            kz2 kz2Var;
            String strM5641b;
            boolean zM6070f;
            Object objM6051Q8;
            int i4;
            k93 k93Var2;
            boolean z9;
            lb5 lb5Var2;
            String str;
            int i5;
            String str2;
            String str3;
            boolean z10;
            int iOrdinal;
            dc4 dc4Var4;
            dc4 dc4Var5;
            int i6;
            w73 w73Var2;
            boolean z11;
            boolean zM6070f2;
            Object objM6051Q9;
            long j3;
            o77 o77Var3;
            boolean z12;
            boolean z13;
            Object objM6051Q10;
            boolean z14;
            Object objM6051Q11;
            String str4;
            boolean z15;
            boolean z16;
            Object objM6051Q12;
            Object objM6051Q13;
            final o77 o77Var4 = o77Var;
            k93 k93Var3 = k93Var;
            k93Var3.m6067d0(-1443652389);
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? k93Var3.m6070f(y77Var) : k93Var3.m6074h(y77Var) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= (i & 64) == 0 ? k93Var3.m6070f(o77Var4) : k93Var3.m6074h(o77Var4) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= k93Var3.m6070f(ob5Var) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= k93Var3.m6070f(jy7Var) ? 2048 : 1024;
            }
            if (k93Var3.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                kz2 kz2Var2 = (kz2) k93Var3.m6078j(oj1.f25526i);
                qe8 qe8Var = (qe8) k93Var3.m6078j(oj1.f25534q);
                boolean zM6074h3 = k93Var3.m6074h(kz2Var2) | k93Var3.m6070f(qe8Var);
                Object objM6051Q14 = k93Var3.m6051Q();
                int i7 = i2;
                C0769up c0769up7 = ti1.f33974a;
                if (zM6074h3 || objM6051Q14 == c0769up7) {
                    objM6051Q14 = new yl2(kz2Var2, qe8Var, (byte) 1);
                    k93Var3.m6083l0(objM6051Q14);
                }
                w73 w73Var3 = (w73) objM6051Q14;
                C0561p3 c0561p3 = y77Var.f41459a;
                String str5 = y77Var.f41472n;
                String str6 = y77Var.f41471m;
                String str7 = y77Var.f41474p;
                boolean z17 = y77Var.f41467i;
                a87 a87Var = y77Var.f41473o;
                boolean z18 = (c0561p3 == null || z17 || y77Var.f41468j) ? false : true;
                ob5 ob5VarM7960d = ob8.m7960d(ob5Var, 1.0f);
                nk3 nk3Var = e65.f7205r;
                long j4 = f35255a;
                ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, j4, nk3Var);
                boolean zM6070f3 = k93Var3.m6070f(w73Var3);
                Object objM6051Q15 = k93Var3.m6051Q();
                if (zM6070f3 || objM6051Q15 == c0769up7) {
                    objM6051Q15 = new nf6(w73Var3, (byte) 1);
                    k93Var3.m6083l0(objM6051Q15);
                }
                ob5 ob5VarM1244b = bp8.m1244b(ob5VarM11969p, kz2Var2, qe8Var, (PointerInputEventHandler) objM6051Q15);
                mx0 mx0Var = fv7.f10105j;
                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                long j5 = j4;
                int iHashCode = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l = k93Var3.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM1244b);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                boolean z19 = k93Var3.f17469S;
                qe8 qe8Var2 = qe8Var;
                dc4 dc4Var6 = te4.f33812a0;
                if (z19) {
                    k93Var3.m6080k(dc4Var6);
                } else {
                    k93Var3.m6089o0();
                }
                qh1 qh1Var2 = fv7.f10075F;
                tt4.m10372G(qh1Var2, k93Var3, s15VarM9036c);
                qh1 qh1Var3 = fv7.f10074E;
                tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var4 = fv7.f10076G;
                tt4.m10372G(qh1Var4, k93Var3, numValueOf);
                tt4.m10369D(k93Var3);
                qh1 qh1Var5 = fv7.f10073D;
                tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P);
                m10651b(y77Var.f41464f, y77Var.f41466h, k93Var3, 64);
                lb5 lb5Var3 = lb5.f19503i;
                ob5 ob5VarM5463s = j15.m5463s(ob8.m7960d(lb5Var3, 1.0f));
                boolean z20 = z18;
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l2 = k93Var3.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM5463s);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var6);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var2, k93Var3, s15VarM9036c2);
                tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var3, qh1Var4, k93Var3);
                tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P2);
                ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(ob8.m7960d(lb5Var3, 1.0f), jy7Var, false, 14), 24.0f, 0.0f, 2);
                C0890xz c0890xz = r00.f29642c;
                kx0 kx0Var = fv7.f10117v;
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var3, 0);
                C0890xz c0890xz2 = c0890xz;
                int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l3 = k93Var3.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM7531R);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var6);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var2, k93Var3, xc1VarM11457a);
                tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var3, qh1Var4, k93Var3);
                tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P3);
                WeakHashMap weakHashMap = nn9.f24117w;
                xo4.m12268c(k93Var3, ob8.m7964h(lb5Var3, z14.m12814m(s05.m9513l(k93Var3).f24123f, k93Var3).m11163d() + 100.0f));
                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 88.0f);
                lx0 lx0Var = fv7.f10115t;
                C0853wz c0853wz = r00.f29640a;
                cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var3, 48);
                int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l4 = k93Var3.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM7964h);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    dc4Var = dc4Var6;
                    k93Var3.m6080k(dc4Var);
                } else {
                    dc4Var = dc4Var6;
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var2, k93Var3, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var3, qh1Var4, k93Var3);
                tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P4);
                dc4 dc4Var7 = dc4Var;
                String str8 = y77Var.f41463e;
                b45 b45Var = y77Var.f41465g;
                boolean z21 = y77Var.f41469k;
                boolean zM6070f4 = k93Var3.m6070f(w73Var3);
                int i8 = i7 & 112;
                if (i8 != 32) {
                    if ((i7 & 64) != 0) {
                        o77Var2 = o77Var;
                        if (k93Var3.m6074h(o77Var2)) {
                        }
                        z2 = zM6070f4 | z;
                        objM6051Q = k93Var3.m6051Q();
                        c0769up = c0769up7;
                        if (z2 || objM6051Q == c0769up) {
                            objM6051Q = new p77(w73Var3, o77Var2, (byte) 3);
                            k93Var3.m6083l0(objM6051Q);
                        }
                        w73Var = w73Var3;
                        m10650a(str8, b45Var, z21, z20, (w73) objM6051Q, k93Var3, 64);
                        xo4.m12268c(k93Var3, new if4(1.0f, true));
                        cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var3, 48);
                        int iHashCode5 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l5 = k93Var3.m6082l();
                        ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, lb5Var3);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            dc4Var2 = dc4Var7;
                            k93Var3.m6080k(dc4Var2);
                        } else {
                            dc4Var2 = dc4Var7;
                            k93Var3.m6089o0();
                        }
                        qh1Var = qh1Var2;
                        tt4.m10372G(qh1Var, k93Var3, cu7VarM628a2);
                        tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l5);
                        ml1.m7232t(iHashCode5, k93Var3, qh1Var4, k93Var3);
                        tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P5);
                        String strM2880a = ec4.m2880a((dl8) oj8.f25648e.getValue(), new Object[0], k93Var3);
                        j = bc1.f2451e;
                        dc4Var3 = dc4Var2;
                        pw8.m8565b(strM2880a, ni0.m7530Q(C0863x8.m11969p(lb5Var3, bc1.m1005c(0.1f, j), ot7.m8135a(50)), 10.0f, 5.0f), j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                        xo4.m12268c(k93Var, ob8.m7974r(lb5Var3, 14.0f));
                        String strM2880a2 = ec4.m2880a((dl8) oj8.f25595A.getValue(), new Object[0], k93Var);
                        boolean z22 = y77Var.f41470l;
                        boolean zM6070f5 = k93Var.m6070f(w73Var);
                        if (i8 != 32 || ((i7 & 64) != 0 && k93Var.m6074h(o77Var2))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zM6070f5 | z3;
                        objM6051Q2 = k93Var.m6051Q();
                        if (z4 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new p77(w73Var, o77Var2, (byte) 4);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        m10654e(strM2880a2, z22, z20, (w73) objM6051Q2, k93Var, 0);
                        xo4.m12268c(k93Var, ov6.m8179g(k93Var, true, true, lb5Var3, 32.0f));
                        if (y77Var.f41459a == null) {
                            if (z17) {
                                k93Var.m6065c0(-1648229331);
                                ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 130.0f);
                                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
                                int iHashCode6 = Long.hashCode(k93Var.f17470T);
                                n16 n16VarM6082l6 = k93Var.m6082l();
                                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM7964h2);
                                k93Var.m6071f0();
                                if (k93Var.f17469S) {
                                    k93Var.m6080k(dc4Var3);
                                } else {
                                    k93Var.m6089o0();
                                }
                                tt4.m10372G(qh1Var, k93Var, s15VarM9036c3);
                                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l6);
                                ml1.m7232t(iHashCode6, k93Var, qh1Var4, k93Var);
                                tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P6);
                                ob5 ob5VarM7970n = ob8.m7970n(lb5Var3, 24.0f);
                                objM6051Q13 = k93Var.m6051Q();
                                if (objM6051Q13 == c0769up) {
                                    objM6051Q13 = new h67((byte) 21);
                                    k93Var.m6083l0(objM6051Q13);
                                }
                                la7.m6675a(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q13), j, 2.0f, 0L, 0, 0.0f, k93Var, 432, 56);
                                k93Var2 = k93Var;
                                k93Var2.m6090p(true);
                                k93Var2.m6090p(false);
                                i4 = i8;
                                j2 = j;
                            } else {
                                k93Var.m6065c0(-1647803174);
                                if (str7 == null) {
                                    k93Var.m6065c0(1193772304);
                                    String strM2880a3 = ec4.m2880a((dl8) tj8.f34143k.getValue(), new Object[0], k93Var);
                                    k93Var.m6090p(false);
                                    str4 = strM2880a3;
                                } else {
                                    k93Var.m6065c0(1193771622);
                                    k93Var.m6090p(false);
                                    str4 = str7;
                                }
                                j2 = j;
                                pw8.m8565b(str4, null, f35257c, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                                boolean zM6070f6 = k93Var.m6070f(w73Var);
                                if (i8 != 32 || ((i7 & 64) != 0 && k93Var.m6074h(o77Var2))) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                z16 = zM6070f6 | z15;
                                objM6051Q12 = k93Var.m6051Q();
                                if (z16 || objM6051Q12 == c0769up) {
                                    objM6051Q12 = new p77(w73Var, o77Var2, (byte) 0);
                                    k93Var.m6083l0(objM6051Q12);
                                }
                                o99.m7873s((w73) objM6051Q12, null, false, null, null, null, jo7.f16530d, k93Var, 805306368, 510);
                                k93Var2 = k93Var;
                                k93Var2.m6090p(false);
                                i4 = i8;
                            }
                            lb5Var2 = lb5Var3;
                            j5 = j5;
                            qe8Var2 = qe8Var2;
                            kz2Var = kz2Var2;
                            c0890xz2 = c0890xz2;
                        } else {
                            j2 = j;
                            k93Var.m6065c0(-1647197155);
                            String strM2880a4 = ec4.m2880a((dl8) tj8.f34124a0.getValue(), new Object[0], k93Var);
                            String str9 = y77Var.f41460b;
                            if (i8 != 32 || ((i7 & 64) != 0 && k93Var.m6074h(o77Var2))) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objM6051Q3 = k93Var.m6051Q();
                            if (!z5 || objM6051Q3 == c0769up) {
                                qh1Var5 = qh1Var5;
                                qh1Var4 = qh1Var4;
                                c0769up2 = c0769up;
                                qh1Var = qh1Var;
                                dc4Var3 = dc4Var3;
                                o77Var2 = o77Var;
                                objM6051Q3 = new tz6(1, o77Var2, o77.class, "setName", "setName(Ljava/lang/String;)V", 0, (byte) 5);
                                k93Var.m6083l0(objM6051Q3);
                            } else {
                                qh1Var5 = qh1Var5;
                                qh1Var4 = qh1Var4;
                                dc4Var3 = dc4Var3;
                                qh1Var = qh1Var;
                                c0769up2 = c0769up;
                                o77Var2 = o77Var2;
                            }
                            y73 y73Var = (y73) ((x83) objM6051Q3);
                            String strM12494d = y77Var.m12494d();
                            String strM2880a5 = ec4.m2880a((dl8) gj8.f11224D0.getValue(), new Object[
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x05b1: INVOKE (r16v3 'strM2880a5' java.lang.String) = 
                                  (wrap dl8:0x05ad: CHECK_CAST (dl8) (wrap java.lang.Object:0x05a9: INVOKE (wrap rp8:0x05a7: SGET  A[WRAPPED] (LINE:200) gj8.D0 rp8) VIRTUAL call: rp8.getValue():java.lang.Object A[MD:():java.lang.Object (m), WRAPPED] (LINE:200)))
                                  (wrap java.lang.Object[]:0x05af: NEW_ARRAY (r57v0 boolean) A[WRAPPED] (LINE:201) type: java.lang.Object[])
                                  (r81v0 'k93Var' k93)
                                 STATIC call: ec4.a(dl8, java.lang.Object[], k93):java.lang.String A[DECLARE_VAR, MD:(dl8, java.lang.Object[], k93):java.lang.String (m)] (LINE:201) in method: u77.c(y77, o77, ob5, jy7, k93, int):void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r57v0 boolean
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 2916
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: p000.u77.m10652c(y77, o77, ob5, jy7, k93, int):void");
                        }

                        /* JADX WARN: Code duplicated, block: B:101:0x0139  */
                        /* JADX WARN: Code duplicated, block: B:102:0x013c  */
                        /* JADX WARN: Code duplicated, block: B:105:0x0146  */
                        /* JADX WARN: Code duplicated, block: B:108:0x0156  */
                        /* JADX WARN: Code duplicated, block: B:111:0x0165  */
                        /* JADX WARN: Code duplicated, block: B:114:0x01a0  */
                        /* JADX WARN: Code duplicated, block: B:115:0x01a6  */
                        /* JADX WARN: Code duplicated, block: B:118:0x027e  */
                        /* JADX WARN: Code duplicated, block: B:119:0x0288  */
                        /* JADX WARN: Code duplicated, block: B:121:0x0296  */
                        /* JADX WARN: Code duplicated, block: B:122:0x029a  */
                        /* JADX WARN: Code duplicated, block: B:126:0x02ba  */
                        /* JADX WARN: Code duplicated, block: B:128:0x02be  */
                        /* JADX WARN: Code duplicated, block: B:129:0x02c1  */
                        /* JADX WARN: Code duplicated, block: B:133:0x02d8  */
                        /* JADX WARN: Code duplicated, block: B:134:0x02da  */
                        /* JADX WARN: Code duplicated, block: B:137:0x02e1 A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:138:0x02e3  */
                        /* JADX WARN: Code duplicated, block: B:141:0x02f4  */
                        /* JADX WARN: Code duplicated, block: B:144:0x0301  */
                        /* JADX WARN: Code duplicated, block: B:145:0x0304  */
                        /* JADX WARN: Code duplicated, block: B:148:0x038b  */
                        /* JADX WARN: Code duplicated, block: B:149:0x038e  */
                        /* JADX WARN: Code duplicated, block: B:151:0x0392  */
                        /* JADX WARN: Code duplicated, block: B:153:0x039f  */
                        /* JADX WARN: Code duplicated, block: B:155:0x03a8  */
                        /* JADX WARN: Code duplicated, block: B:156:0x03ab  */
                        /* JADX WARN: Code duplicated, block: B:159:0x03db  */
                        /* JADX WARN: Code duplicated, block: B:162:0x0420  */
                        /* JADX WARN: Code duplicated, block: B:165:0x042f  */
                        /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:42:0x0088  */
                        /* JADX WARN: Code duplicated, block: B:43:0x008d  */
                        /* JADX WARN: Code duplicated, block: B:45:0x0093  */
                        /* JADX WARN: Code duplicated, block: B:47:0x0099  */
                        /* JADX WARN: Code duplicated, block: B:48:0x009c  */
                        /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
                        /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
                        /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
                        /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
                        /* JADX WARN: Code duplicated, block: B:60:0x00be  */
                        /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
                        /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
                        /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
                        /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
                        /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
                        /* JADX WARN: Code duplicated, block: B:72:0x00e4  */
                        /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
                        /* JADX WARN: Code duplicated, block: B:77:0x00f4  */
                        /* JADX WARN: Code duplicated, block: B:78:0x00f7  */
                        /* JADX WARN: Code duplicated, block: B:84:0x0110  */
                        /* JADX WARN: Code duplicated, block: B:87:0x0119 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:88:0x011b  */
                        /* JADX WARN: Code duplicated, block: B:89:0x011e  */
                        /* JADX WARN: Code duplicated, block: B:91:0x0122  */
                        /* JADX WARN: Code duplicated, block: B:92:0x0125  */
                        /* JADX WARN: Code duplicated, block: B:94:0x0129  */
                        /* JADX WARN: Code duplicated, block: B:95:0x012c  */
                        /* JADX WARN: Code duplicated, block: B:98:0x0132  */
                        /* JADX WARN: Code duplicated, block: B:99:0x0135  */
                        /* JADX INFO: renamed from: d */
                        public static final void m10653d(final String str, final String str2, final y73 y73Var, final boolean z, final String str3, final String str4, boolean z2, String str5, String str6, long j, boolean z3, final u74 u74Var, final s74 s74Var, k93 k93Var, final int i, final int i2) {
                            boolean z4;
                            int i3;
                            String str7;
                            int i4;
                            int i5;
                            final String str8;
                            int i6;
                            int i7;
                            int i8;
                            int i9;
                            int i10;
                            int i11;
                            int i12;
                            int i13;
                            int i14;
                            int i15;
                            boolean z5;
                            final long j2;
                            final boolean z6;
                            final String str9;
                            final boolean z7;
                            hj7 hj7VarM6095u;
                            boolean z8;
                            String str10;
                            String str11;
                            long j3;
                            long j4;
                            boolean z9;
                            Object objM6051Q;
                            C0769up c0769up;
                            Object objM6051Q2;
                            Object objM6051Q3;
                            ef5 ef5Var;
                            lb5 lb5Var;
                            long j5;
                            int i16;
                            long j6;
                            float f;
                            long jM1005c;
                            boolean zM6074h;
                            Object objM6051Q4;
                            byte b;
                            C0769up c0769up2;
                            ef5 ef5Var2;
                            boolean z10;
                            Object objM6051Q5;
                            long j7;
                            long j8;
                            C0769up c0769up3;
                            String str12;
                            long j9;
                            Object objM6051Q6;
                            k93 k93Var2 = k93Var;
                            k93Var2.m6067d0(597636856);
                            int i17 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(str2) ? 32 : 16) | (k93Var2.m6074h(y73Var) ? 256 : 128) | (k93Var2.m6072g(z) ? 2048 : 1024) | (k93Var2.m6070f(str3) ? 16384 : 8192);
                            if ((i & 196608) == 0) {
                                i17 |= k93Var2.m6070f(str4) ? 131072 : 65536;
                            }
                            int i18 = i2 & 64;
                            if (i18 == 0) {
                                if ((i & 1572864) == 0) {
                                    z4 = z2;
                                    i17 |= k93Var2.m6072g(z4) ? 1048576 : 524288;
                                }
                                i3 = i2 & 128;
                                if (i3 != 0) {
                                    i17 |= 12582912;
                                    str7 = str5;
                                } else {
                                    str7 = str5;
                                    if ((i & 12582912) == 0) {
                                        if (k93Var2.m6070f(str7)) {
                                            i4 = 8388608;
                                        } else {
                                            i4 = 4194304;
                                        }
                                        i17 |= i4;
                                    }
                                }
                                i5 = i2 & 256;
                                if (i5 != 0) {
                                    i7 = i17 | 100663296;
                                    str8 = str6;
                                } else {
                                    str8 = str6;
                                    if (k93Var2.m6070f(str8)) {
                                        i6 = 67108864;
                                    } else {
                                        i6 = 33554432;
                                    }
                                    i7 = i17 | i6;
                                }
                                i8 = i2 & 512;
                                if (i8 != 0) {
                                    i9 = 805306368;
                                } else if (k93Var2.m6068e(j)) {
                                    i9 = 536870912;
                                } else {
                                    i9 = 268435456;
                                }
                                i10 = i7 | i9;
                                i11 = i2 & 1024;
                                if (i11 != 0) {
                                    i13 = 54;
                                } else {
                                    if (k93Var2.m6072g(z3)) {
                                        i12 = 4;
                                    } else {
                                        i12 = 2;
                                    }
                                    i13 = 48 | i12;
                                }
                                if (k93Var2.m6070f(s74Var)) {
                                    i14 = 256;
                                } else {
                                    i14 = 128;
                                }
                                i15 = i13 | i14;
                                if ((i10 & 306783379) == 306783378 || (i15 & 147) != 146) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (k93Var2.m6053T(i10 & 1, z5)) {
                                    if (i18 != 0) {
                                        z8 = true;
                                    } else {
                                        z8 = z4;
                                    }
                                    if (i3 != 0) {
                                        str10 = null;
                                    } else {
                                        str10 = str7;
                                    }
                                    if (i5 != 0) {
                                        str11 = null;
                                    } else {
                                        str11 = str8;
                                    }
                                    j3 = f35257c;
                                    if (i8 != 0) {
                                        j4 = j3;
                                    } else {
                                        j4 = j;
                                    }
                                    if (i11 != 0) {
                                        z9 = false;
                                    } else {
                                        z9 = z3;
                                    }
                                    objM6051Q = k93Var2.m6051Q();
                                    c0769up = ti1.f33974a;
                                    if (objM6051Q == c0769up) {
                                        objM6051Q = new d01();
                                        k93Var2.m6083l0(objM6051Q);
                                    }
                                    d01 d01Var = (d01) objM6051Q;
                                    objM6051Q2 = k93Var2.m6051Q();
                                    if (objM6051Q2 == c0769up) {
                                        objM6051Q2 = ni0.m7578z(k93Var2);
                                        k93Var2.m6083l0(objM6051Q2);
                                    }
                                    zo1 zo1Var = (zo1) objM6051Q2;
                                    objM6051Q3 = k93Var2.m6051Q();
                                    if (objM6051Q3 == c0769up) {
                                        objM6051Q3 = i15.m4847q(Boolean.FALSE);
                                        k93Var2.m6083l0(objM6051Q3);
                                    }
                                    ef5Var = (ef5) objM6051Q3;
                                    lb5Var = lb5.f19503i;
                                    ob5 ob5VarM53g = a25.m53g(ob8.m7962f(lb5Var, 1.0f), d01Var);
                                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                                    n16 n16VarM6082l = k93Var2.m6082l();
                                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM53g);
                                    ni1.f23866d.getClass();
                                    k93Var2.m6071f0();
                                    if (k93Var2.f17469S) {
                                        k93Var2.m6080k(te4.f33812a0);
                                    } else {
                                        k93Var2.m6089o0();
                                    }
                                    tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                                    tt4.m10369D(k93Var2);
                                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                                    j5 = bc1.f2451e;
                                    i16 = i10 & 14;
                                    pw8.m8565b(str, null, j5, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, i16 | 24960, 48, 259946);
                                    k93Var2 = k93Var;
                                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
                                    mt7 mt7VarM8136b = ot7.m8136b(24.0f);
                                    ob5 ob5VarM11968o = C0863x8.m11968o(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 62.0f, 0.0f, 2), mt7VarM8136b), new oo4(zl5.m13005E(new bc1(bc1.m1005c(0.12f, j5)), new bc1(bc1.m1005c(0.08f, j5))), null, 0L, 2139095040L, 0), null, 6);
                                    if (str3 != null) {
                                        j6 = j3;
                                        jM1005c = bc1.m1005c(0.6f, j6);
                                    } else {
                                        j6 = j3;
                                        if (((Boolean) ef5Var.getValue()).booleanValue()) {
                                            f = 0.18f;
                                        } else {
                                            f = 0.015f;
                                        }
                                        jM1005c = bc1.m1005c(f, j5);
                                    }
                                    ob5 ob5VarM6292o = kg3.m6292o(ob5VarM11968o, 1.0f, jM1005c, mt7VarM8136b);
                                    zM6074h = k93Var2.m6074h(zo1Var) | k93Var2.m6074h(d01Var);
                                    objM6051Q4 = k93Var2.m6051Q();
                                    b = 28;
                                    if (zM6074h) {
                                        c0769up2 = c0769up;
                                    } else {
                                        c0769up2 = c0769up;
                                        if (objM6051Q4 != c0769up2) {
                                            ef5Var2 = ef5Var;
                                        }
                                        ob5 ob5VarM2827u = e72.m2827u(ob5VarM6292o, (y73) objM6051Q4);
                                        if (i16 == 4) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        objM6051Q5 = k93Var2.m6051Q();
                                        if (z10 || objM6051Q5 == c0769up2) {
                                            objM6051Q5 = new li4(str, b);
                                            k93Var2.m6083l0(objM6051Q5);
                                        }
                                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM2827u, false, (y73) objM6051Q5);
                                        int i19 = z8 ? 1 : 4;
                                        if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                            j7 = j5;
                                        } else {
                                            j7 = f35256b;
                                        }
                                        j8 = j6;
                                        c0769up3 = c0769up2;
                                        int i20 = i19;
                                        boolean z11 = z8;
                                        gw0.m4313b(str2, y73Var, ob5VarM2744b, z, new lx8(j7, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0, 0, qu4.m8959o(22), null, 16646108), u74Var, s74Var, z11, i20, 1, null, null, null, new te8(j5), e72.m2831y(-1557065429, new v20((byte) 4, str10, str2, str4, z9), k93Var2), k93Var2, ((i10 >> 3) & 126) | (i10 & 7168) | 1572864 | ((i15 << 15) & 29360128) | ((i10 << 6) & 234881024), 221190, 14352);
                                        if (str3 == null) {
                                            str12 = str11;
                                        } else {
                                            str12 = str3;
                                        }
                                        if (str12 == null) {
                                            k93Var2.m6065c0(1432147515);
                                            k93Var2.m6090p(false);
                                        } else {
                                            k93Var2.m6065c0(1432147516);
                                            if (str3 != null) {
                                                j9 = j8;
                                            } else {
                                                j9 = j4;
                                            }
                                            q03 q03VarM1997D = cp4.m1997D(k93Var2);
                                            long jM8959o = qu4.m8959o(11);
                                            long jM8959o2 = qu4.m8959o(16);
                                            ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 12.0f, 7.0f, 0.0f, 0.0f, 12);
                                            objM6051Q6 = k93Var2.m6051Q();
                                            if (objM6051Q6 == c0769up3) {
                                                objM6051Q6 = new h67((byte) 19);
                                                k93Var2.m6083l0(objM6051Q6);
                                            }
                                            pw8.m8565b(str12, e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q6), j9, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24576, 48, 259944);
                                            k93Var2 = k93Var;
                                            k93Var2.m6090p(false);
                                        }
                                        k93Var2.m6090p(true);
                                        z7 = z11;
                                        str9 = str10;
                                        str8 = str11;
                                        j2 = j4;
                                        z6 = z9;
                                    }
                                    ef5Var2 = ef5Var;
                                    objM6051Q4 = new kf3(zo1Var, ef5Var2, d01Var, b);
                                    k93Var2.m6083l0(objM6051Q4);
                                    ob5 ob5VarM2827u2 = e72.m2827u(ob5VarM6292o, (y73) objM6051Q4);
                                    if (i16 == 4) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    objM6051Q5 = k93Var2.m6051Q();
                                    if (z10) {
                                        objM6051Q5 = new li4(str, b);
                                        k93Var2.m6083l0(objM6051Q5);
                                    } else {
                                        objM6051Q5 = new li4(str, b);
                                        k93Var2.m6083l0(objM6051Q5);
                                    }
                                    ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM2827u2, false, (y73) objM6051Q5);
                                    if (z8) {
                                    }
                                    if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                        j7 = j5;
                                    } else {
                                        j7 = f35256b;
                                    }
                                    j8 = j6;
                                    c0769up3 = c0769up2;
                                    int i21 = i19;
                                    boolean z12 = z8;
                                    gw0.m4313b(str2, y73Var, ob5VarM2744b2, z, new lx8(j7, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0, 0, qu4.m8959o(22), null, 16646108), u74Var, s74Var, z12, i21, 1, null, null, null, new te8(j5), e72.m2831y(-1557065429, new v20((byte) 4, str10, str2, str4, z9), k93Var2), k93Var2, ((i10 >> 3) & 126) | (i10 & 7168) | 1572864 | ((i15 << 15) & 29360128) | ((i10 << 6) & 234881024), 221190, 14352);
                                    if (str3 == null) {
                                        str12 = str11;
                                    } else {
                                        str12 = str3;
                                    }
                                    if (str12 == null) {
                                        k93Var2.m6065c0(1432147515);
                                        k93Var2.m6090p(false);
                                    } else {
                                        k93Var2.m6065c0(1432147516);
                                        if (str3 != null) {
                                            j9 = j8;
                                        } else {
                                            j9 = j4;
                                        }
                                        q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                                        long jM8959o3 = qu4.m8959o(11);
                                        long jM8959o4 = qu4.m8959o(16);
                                        ob5 ob5VarM7533T2 = ni0.m7533T(lb5Var, 12.0f, 7.0f, 0.0f, 0.0f, 12);
                                        objM6051Q6 = k93Var2.m6051Q();
                                        if (objM6051Q6 == c0769up3) {
                                            objM6051Q6 = new h67((byte) 19);
                                            k93Var2.m6083l0(objM6051Q6);
                                        }
                                        pw8.m8565b(str12, e38.m2744b(ob5VarM7533T2, false, (y73) objM6051Q6), j9, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var, 24576, 48, 259944);
                                        k93Var2 = k93Var;
                                        k93Var2.m6090p(false);
                                    }
                                    k93Var2.m6090p(true);
                                    z7 = z12;
                                    str9 = str10;
                                    str8 = str11;
                                    j2 = j4;
                                    z6 = z9;
                                } else {
                                    k93Var2.m6056W();
                                    j2 = j;
                                    z6 = z3;
                                    str9 = str7;
                                    z7 = z4;
                                }
                                hj7VarM6095u = k93Var2.m6095u();
                                if (hj7VarM6095u != null) {
                                    hj7VarM6095u.f12920d = new m83() { // from class: s77
                                        @Override // p000.m83
                                        /* JADX INFO: renamed from: o */
                                        public final Object mo5o(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            int iM4828F = i15.m4828F(i | 1);
                                            u77.m10653d(str, str2, y73Var, z, str3, str4, z7, str9, str8, j2, z6, u74Var, s74Var, (k93) obj, iM4828F, i2);
                                            return dc9.f5870a;
                                        }
                                    };
                                }
                            }
                            i17 |= 1572864;
                            z4 = z2;
                            i3 = i2 & 128;
                            if (i3 != 0) {
                                i17 |= 12582912;
                                str7 = str5;
                            } else {
                                str7 = str5;
                                if ((i & 12582912) == 0) {
                                    if (k93Var2.m6070f(str7)) {
                                        i4 = 8388608;
                                    } else {
                                        i4 = 4194304;
                                    }
                                    i17 |= i4;
                                }
                            }
                            i5 = i2 & 256;
                            if (i5 != 0) {
                                i7 = i17 | 100663296;
                                str8 = str6;
                            } else {
                                str8 = str6;
                                if (k93Var2.m6070f(str8)) {
                                    i6 = 67108864;
                                } else {
                                    i6 = 33554432;
                                }
                                i7 = i17 | i6;
                            }
                            i8 = i2 & 512;
                            if (i8 != 0) {
                                i9 = 805306368;
                            } else if (k93Var2.m6068e(j)) {
                                i9 = 536870912;
                            } else {
                                i9 = 268435456;
                            }
                            i10 = i7 | i9;
                            i11 = i2 & 1024;
                            if (i11 != 0) {
                                i13 = 54;
                            } else {
                                if (k93Var2.m6072g(z3)) {
                                    i12 = 4;
                                } else {
                                    i12 = 2;
                                }
                                i13 = 48 | i12;
                            }
                            if (k93Var2.m6070f(s74Var)) {
                                i14 = 256;
                            } else {
                                i14 = 128;
                            }
                            i15 = i13 | i14;
                            if ((i10 & 306783379) == 306783378) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (k93Var2.m6053T(i10 & 1, z5)) {
                                if (i18 != 0) {
                                    z8 = true;
                                } else {
                                    z8 = z4;
                                }
                                if (i3 != 0) {
                                    str10 = null;
                                } else {
                                    str10 = str7;
                                }
                                if (i5 != 0) {
                                    str11 = null;
                                } else {
                                    str11 = str8;
                                }
                                j3 = f35257c;
                                if (i8 != 0) {
                                    j4 = j3;
                                } else {
                                    j4 = j;
                                }
                                if (i11 != 0) {
                                    z9 = false;
                                } else {
                                    z9 = z3;
                                }
                                objM6051Q = k93Var2.m6051Q();
                                c0769up = ti1.f33974a;
                                if (objM6051Q == c0769up) {
                                    objM6051Q = new d01();
                                    k93Var2.m6083l0(objM6051Q);
                                }
                                d01 d01Var2 = (d01) objM6051Q;
                                objM6051Q2 = k93Var2.m6051Q();
                                if (objM6051Q2 == c0769up) {
                                    objM6051Q2 = ni0.m7578z(k93Var2);
                                    k93Var2.m6083l0(objM6051Q2);
                                }
                                zo1 zo1Var2 = (zo1) objM6051Q2;
                                objM6051Q3 = k93Var2.m6051Q();
                                if (objM6051Q3 == c0769up) {
                                    objM6051Q3 = i15.m4847q(Boolean.FALSE);
                                    k93Var2.m6083l0(objM6051Q3);
                                }
                                ef5Var = (ef5) objM6051Q3;
                                lb5Var = lb5.f19503i;
                                ob5 ob5VarM53g2 = a25.m53g(ob8.m7962f(lb5Var, 1.0f), d01Var2);
                                xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                                n16 n16VarM6082l2 = k93Var2.m6082l();
                                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM53g2);
                                ni1.f23866d.getClass();
                                k93Var2.m6071f0();
                                if (k93Var2.f17469S) {
                                    k93Var2.m6080k(te4.f33812a0);
                                } else {
                                    k93Var2.m6089o0();
                                }
                                tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a2);
                                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                                tt4.m10369D(k93Var2);
                                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                                j5 = bc1.f2451e;
                                i16 = i10 & 14;
                                pw8.m8565b(str, null, j5, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, i16 | 24960, 48, 259946);
                                k93Var2 = k93Var;
                                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
                                mt7 mt7VarM8136b2 = ot7.m8136b(24.0f);
                                ob5 ob5VarM11968o2 = C0863x8.m11968o(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 62.0f, 0.0f, 2), mt7VarM8136b2), new oo4(zl5.m13005E(new bc1(bc1.m1005c(0.12f, j5)), new bc1(bc1.m1005c(0.08f, j5))), null, 0L, 2139095040L, 0), null, 6);
                                if (str3 != null) {
                                    j6 = j3;
                                    jM1005c = bc1.m1005c(0.6f, j6);
                                } else {
                                    j6 = j3;
                                    if (((Boolean) ef5Var.getValue()).booleanValue()) {
                                        f = 0.18f;
                                    } else {
                                        f = 0.015f;
                                    }
                                    jM1005c = bc1.m1005c(f, j5);
                                }
                                ob5 ob5VarM6292o2 = kg3.m6292o(ob5VarM11968o2, 1.0f, jM1005c, mt7VarM8136b2);
                                zM6074h = k93Var2.m6074h(zo1Var2) | k93Var2.m6074h(d01Var2);
                                objM6051Q4 = k93Var2.m6051Q();
                                b = 28;
                                if (zM6074h) {
                                    c0769up2 = c0769up;
                                    if (objM6051Q4 != c0769up2) {
                                        ef5Var2 = ef5Var;
                                    }
                                    ob5 ob5VarM2827u3 = e72.m2827u(ob5VarM6292o2, (y73) objM6051Q4);
                                    if (i16 == 4) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    objM6051Q5 = k93Var2.m6051Q();
                                    if (z10) {
                                        objM6051Q5 = new li4(str, b);
                                        k93Var2.m6083l0(objM6051Q5);
                                    } else {
                                        objM6051Q5 = new li4(str, b);
                                        k93Var2.m6083l0(objM6051Q5);
                                    }
                                    ob5 ob5VarM2744b3 = e38.m2744b(ob5VarM2827u3, false, (y73) objM6051Q5);
                                    if (z8) {
                                    }
                                    if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                        j7 = j5;
                                    } else {
                                        j7 = f35256b;
                                    }
                                    j8 = j6;
                                    c0769up3 = c0769up2;
                                    int i22 = i19;
                                    boolean z13 = z8;
                                    gw0.m4313b(str2, y73Var, ob5VarM2744b3, z, new lx8(j7, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0, 0, qu4.m8959o(22), null, 16646108), u74Var, s74Var, z13, i22, 1, null, null, null, new te8(j5), e72.m2831y(-1557065429, new v20((byte) 4, str10, str2, str4, z9), k93Var2), k93Var2, ((i10 >> 3) & 126) | (i10 & 7168) | 1572864 | ((i15 << 15) & 29360128) | ((i10 << 6) & 234881024), 221190, 14352);
                                    if (str3 == null) {
                                        str12 = str11;
                                    } else {
                                        str12 = str3;
                                    }
                                    if (str12 == null) {
                                        k93Var2.m6065c0(1432147515);
                                        k93Var2.m6090p(false);
                                    } else {
                                        k93Var2.m6065c0(1432147516);
                                        if (str3 != null) {
                                            j9 = j8;
                                        } else {
                                            j9 = j4;
                                        }
                                        q03 q03VarM1997D3 = cp4.m1997D(k93Var2);
                                        long jM8959o5 = qu4.m8959o(11);
                                        long jM8959o6 = qu4.m8959o(16);
                                        ob5 ob5VarM7533T3 = ni0.m7533T(lb5Var, 12.0f, 7.0f, 0.0f, 0.0f, 12);
                                        objM6051Q6 = k93Var2.m6051Q();
                                        if (objM6051Q6 == c0769up3) {
                                            objM6051Q6 = new h67((byte) 19);
                                            k93Var2.m6083l0(objM6051Q6);
                                        }
                                        pw8.m8565b(str12, e38.m2744b(ob5VarM7533T3, false, (y73) objM6051Q6), j9, jM8959o5, null, null, q03VarM1997D3, 0L, null, null, jM8959o6, 0, false, 0, 0, null, null, k93Var, 24576, 48, 259944);
                                        k93Var2 = k93Var;
                                        k93Var2.m6090p(false);
                                    }
                                    k93Var2.m6090p(true);
                                    z7 = z13;
                                    str9 = str10;
                                    str8 = str11;
                                    j2 = j4;
                                    z6 = z9;
                                } else {
                                    c0769up2 = c0769up;
                                }
                                ef5Var2 = ef5Var;
                                objM6051Q4 = new kf3(zo1Var2, ef5Var2, d01Var2, b);
                                k93Var2.m6083l0(objM6051Q4);
                                ob5 ob5VarM2827u4 = e72.m2827u(ob5VarM6292o2, (y73) objM6051Q4);
                                if (i16 == 4) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                objM6051Q5 = k93Var2.m6051Q();
                                if (z10) {
                                    objM6051Q5 = new li4(str, b);
                                    k93Var2.m6083l0(objM6051Q5);
                                } else {
                                    objM6051Q5 = new li4(str, b);
                                    k93Var2.m6083l0(objM6051Q5);
                                }
                                ob5 ob5VarM2744b4 = e38.m2744b(ob5VarM2827u4, false, (y73) objM6051Q5);
                                if (z8) {
                                }
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    j7 = j5;
                                } else {
                                    j7 = f35256b;
                                }
                                j8 = j6;
                                c0769up3 = c0769up2;
                                int i23 = i19;
                                boolean z14 = z8;
                                gw0.m4313b(str2, y73Var, ob5VarM2744b4, z, new lx8(j7, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0, 0, qu4.m8959o(22), null, 16646108), u74Var, s74Var, z14, i23, 1, null, null, null, new te8(j5), e72.m2831y(-1557065429, new v20((byte) 4, str10, str2, str4, z9), k93Var2), k93Var2, ((i10 >> 3) & 126) | (i10 & 7168) | 1572864 | ((i15 << 15) & 29360128) | ((i10 << 6) & 234881024), 221190, 14352);
                                if (str3 == null) {
                                    str12 = str11;
                                } else {
                                    str12 = str3;
                                }
                                if (str12 == null) {
                                    k93Var2.m6065c0(1432147515);
                                    k93Var2.m6090p(false);
                                } else {
                                    k93Var2.m6065c0(1432147516);
                                    if (str3 != null) {
                                        j9 = j8;
                                    } else {
                                        j9 = j4;
                                    }
                                    q03 q03VarM1997D4 = cp4.m1997D(k93Var2);
                                    long jM8959o7 = qu4.m8959o(11);
                                    long jM8959o8 = qu4.m8959o(16);
                                    ob5 ob5VarM7533T4 = ni0.m7533T(lb5Var, 12.0f, 7.0f, 0.0f, 0.0f, 12);
                                    objM6051Q6 = k93Var2.m6051Q();
                                    if (objM6051Q6 == c0769up3) {
                                        objM6051Q6 = new h67((byte) 19);
                                        k93Var2.m6083l0(objM6051Q6);
                                    }
                                    pw8.m8565b(str12, e38.m2744b(ob5VarM7533T4, false, (y73) objM6051Q6), j9, jM8959o7, null, null, q03VarM1997D4, 0L, null, null, jM8959o8, 0, false, 0, 0, null, null, k93Var, 24576, 48, 259944);
                                    k93Var2 = k93Var;
                                    k93Var2.m6090p(false);
                                }
                                k93Var2.m6090p(true);
                                z7 = z14;
                                str9 = str10;
                                str8 = str11;
                                j2 = j4;
                                z6 = z9;
                            } else {
                                k93Var2.m6056W();
                                j2 = j;
                                z6 = z3;
                                str9 = str7;
                                z7 = z4;
                            }
                            hj7VarM6095u = k93Var2.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83() { // from class: s77
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iM4828F = i15.m4828F(i | 1);
                                        u77.m10653d(str, str2, y73Var, z, str3, str4, z7, str9, str8, j2, z6, u74Var, s74Var, (k93) obj, iM4828F, i2);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }

                        /* JADX INFO: renamed from: e */
                        public static final void m10654e(String str, boolean z, boolean z2, w73 w73Var, k93 k93Var, int i) {
                            k93Var.m6067d0(46290025);
                            int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6072g(z2) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024);
                            if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                                e72.m2809c(null, ot7.f26218a, ob8.m7970n(lb5.f19503i, 48.0f), null, 0L, e72.m2831y(1311760175, new t24(str, w73Var, z2, z), k93Var), k93Var, 196998, 24);
                            } else {
                                k93Var.m6056W();
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new r77(str, z, z2, w73Var, i, (byte) 0);
                            }
                        }

                        /* JADX INFO: renamed from: f */
                        public static final void m10655f(String str, ob5 ob5Var, k93 k93Var, int i) {
                            k93Var.m6067d0(433541906);
                            int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
                            if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                                q03 q03VarM1997D = cp4.m1997D(k93Var);
                                long jM8959o = qu4.m8959o(12);
                                long jM8959o2 = qu4.m8959o(18);
                                Object objM6051Q = k93Var.m6051Q();
                                if (objM6051Q == ti1.f33974a) {
                                    objM6051Q = new h67((byte) 17);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                pw8.m8565b(str, e38.m2744b(ob5Var, false, (y73) objM6051Q), f35257c, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 48, 259944);
                            } else {
                                k93Var.m6056W();
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new vs5(str, ob5Var, i, (byte) 3);
                            }
                        }

                        /* JADX INFO: renamed from: g */
                        public static final void m10656g(y77 y77Var, o77 o77Var, ob5 ob5Var, jy7 jy7Var, k93 k93Var, int i) {
                            int i2;
                            ob5 ob5Var2;
                            jy7 jy7Var2;
                            y77Var.getClass();
                            o77Var.getClass();
                            k93Var.m6067d0(981914168);
                            if ((i & 6) == 0) {
                                i2 = ((i & 8) == 0 ? k93Var.m6070f(y77Var) : k93Var.m6074h(y77Var) ? 4 : 2) | i;
                            } else {
                                i2 = i;
                            }
                            if ((i & 48) == 0) {
                                i2 |= (i & 64) == 0 ? k93Var.m6070f(o77Var) : k93Var.m6074h(o77Var) ? 32 : 16;
                            }
                            int i3 = i2 | 384;
                            if ((i & 3072) == 0) {
                                i3 = i2 | 1408;
                            }
                            if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                                k93Var.m6058Y();
                                if ((i & 1) == 0 || k93Var.m6036B()) {
                                    jy7 jy7VarM6740H = ld0.m6740H(k93Var);
                                    ob5Var2 = lb5.f19503i;
                                    jy7Var2 = jy7VarM6740H;
                                } else {
                                    k93Var.m6056W();
                                    ob5Var2 = ob5Var;
                                    jy7Var2 = jy7Var;
                                }
                                k93Var.m6091q();
                                yb4.m12572b(qr7.f29265a.mo1659a(null), e72.m2831y(-1732983048, new f47(y77Var, o77Var, ob5Var2, jy7Var2, (byte) 4), k93Var), k93Var, 56);
                            } else {
                                k93Var.m6056W();
                                ob5Var2 = ob5Var;
                                jy7Var2 = jy7Var;
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new q77(y77Var, o77Var, ob5Var2, jy7Var2, i, (byte) 0);
                            }
                        }
                    }
