package p000;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xh5 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final aq4 f40304j;

    /* JADX INFO: renamed from: k */
    public final Looper f40305k;

    /* JADX INFO: renamed from: l */
    public final vp8 f40306l;

    /* JADX INFO: renamed from: m */
    public final Set f40307m;

    /* JADX INFO: renamed from: n */
    public final hz8 f40308n;

    /* JADX INFO: renamed from: o */
    public pa8 f40309o;

    /* JADX INFO: renamed from: p */
    public boolean f40310p;

    /* JADX INFO: renamed from: q */
    public final wh5 f40311q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh5(wh5 wh5Var) {
        super((byte) 0);
        wh5Var.getClass();
        Looper mainLooper = Looper.getMainLooper();
        this.f40305k = mainLooper;
        this.f40306l = new vp8(new Handler(mainLooper, null));
        this.f40307m = Collections.newSetFromMap(new IdentityHashMap());
        this.f40308n = new hz8();
        this.f40304j = new aq4(mainLooper, new px7(this));
        this.f40311q = wh5Var;
    }

    /* JADX INFO: renamed from: G1 */
    public static int m12145G1(pa8 pa8Var, jz8 jz8Var, hz8 hz8Var) {
        int i = pa8Var.f27049z;
        if (i == -1) {
            i = 0;
        }
        int i2 = i;
        return pa8Var.f27045v.m6432l() ? i2 : m12147I1(pa8Var.f27045v, i2, m12149K1(pa8Var.f27017C.get(), pa8Var, jz8Var), jz8Var, hz8Var);
    }

    /* JADX INFO: renamed from: H1 */
    public static long m12146H1(pa8 pa8Var, Object obj, hz8 hz8Var, jz8 jz8Var) {
        return pa8Var.f27015A != -1 ? pa8Var.f27018D.get() : m12149K1(pa8Var.f27017C.get(), pa8Var, jz8Var) - fh9.m3535j(pa8Var.f27045v.mo6431f(obj, hz8Var).f13556e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f A[PHI: r8
  0x001f: PHI (r8v2 long) = (r8v1 long), (r8v6 long) binds: [B:3:0x0015, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:9:0x0027
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: I1 */
    public static int m12147I1(p000.kz8 r6, int r7, long r8, p000.jz8 r10, p000.hz8 r11) {
        /*
            long r8 = p000.fh9.m3528c(r8)
            int r0 = r6.mo4336k()
            p000.du4.m2556p(r7, r0)
            r6.mo5389j(r7, r10)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L1f
            long r8 = r10.f17086j
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L1f
            r7 = 0
            goto L64
        L1f:
            int r7 = r10.f17088l
            r2 = 0
            r6.mo5387e(r7, r11, r2)
        L25:
            int r3 = r10.f17089m
            if (r7 >= r3) goto L3d
            long r3 = r11.f13556e
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 == 0) goto L3d
            int r3 = r7 + 1
            hz8 r4 = r6.mo5387e(r3, r11, r2)
            long r4 = r4.f13556e
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 > 0) goto L3d
            r7 = r3
            goto L25
        L3d:
            r10 = 1
            r6.mo5387e(r7, r11, r10)
            long r2 = r11.f13556e
            long r8 = r8 - r2
            long r2 = r11.f13555d
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L51
            r0 = 1
            long r2 = r2 - r0
            long r8 = java.lang.Math.min(r8, r2)
        L51:
            r0 = 0
            long r7 = java.lang.Math.max(r0, r8)
            java.lang.Object r9 = r11.f13553b
            r9.getClass()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            android.util.Pair r7 = android.util.Pair.create(r9, r7)
        L64:
            r7.getClass()
            java.lang.Object r7 = r7.first
            int r6 = r6.mo4333b(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.xh5.m12147I1(kz8, int, long, jz8, hz8):int");
    }

    /* JADX INFO: renamed from: J1 */
    public static ac6 m12148J1(pa8 pa8Var, jz8 jz8Var, hz8 hz8Var) {
        s45 s45Var;
        Object obj;
        Object obj2;
        int i = pa8Var.f27049z;
        if (i == -1) {
            i = 0;
        }
        int i2 = i;
        na8 na8Var = pa8Var.f27017C;
        int i3 = pa8Var.f27015A;
        int iM12145G1 = m12145G1(pa8Var, jz8Var, hz8Var);
        kz8 kz8Var = pa8Var.f27045v;
        if (kz8Var.m6432l()) {
            s45Var = null;
            obj = null;
            obj2 = null;
        } else {
            Object obj3 = kz8Var.mo5387e(iM12145G1, hz8Var, true).f13553b;
            obj = kz8Var.mo5389j(i2, jz8Var).f17077a;
            obj2 = obj3;
            s45Var = jz8Var.f17078b;
        }
        long jM12149K1 = m12149K1(na8Var.get(), pa8Var, jz8Var);
        return new ac6(obj, i2, s45Var, obj2, iM12145G1, i3 != -1 ? pa8Var.f27018D.get() : jM12149K1, jM12149K1, pa8Var.f27015A, pa8Var.f27016B);
    }

    /* JADX INFO: renamed from: K1 */
    public static long m12149K1(long j, pa8 pa8Var, jz8 jz8Var) {
        if (j != -9223372036854775807L) {
            return j;
        }
        if (pa8Var.f27045v.m6432l()) {
            return 0L;
        }
        kz8 kz8Var = pa8Var.f27045v;
        int i = pa8Var.f27049z;
        if (i == -1) {
            i = 0;
        }
        return fh9.m3535j(kz8Var.mo5389j(i, jz8Var).f17086j);
    }

    /* JADX INFO: renamed from: M1 */
    public static boolean m12150M1(pa8 pa8Var) {
        return pa8Var.f27025b && pa8Var.f27027d == 3 && !pa8Var.f27028e;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: A */
    public final void mo1012A() {
        m12156R1();
        if (m12153O1(26)) {
            fr2.m3619r("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: A0 */
    public final x86 mo1013A0() {
        m12156R1();
        return this.f40309o.f27034k;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: B */
    public final void mo1014B(int i, int i2) {
        m12156R1();
        if (m12153O1(33)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_DEVICE_VOLUME or COMMAND_SET_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: B0 */
    public final Looper mo1015B0() {
        return this.f40305k;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: C */
    public final void mo1016C(int i) {
        m12156R1();
        if (m12153O1(34)) {
            fr2.m3619r("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: C0 */
    public final void mo1017C0() {
        m12156R1();
        if (!m12153O1(24) || this.f40309o.f27037n == 0.0f) {
            return;
        }
        fr2.m3619r("Missing implementation to handle COMMAND_SET_VOLUME");
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: D */
    public final int mo1018D() {
        m12156R1();
        return this.f40309o.f27016B;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: E0 */
    public final void mo1021E0() {
        m12156R1();
        if (m12153O1(26)) {
            fr2.m3619r("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: F */
    public final void mo1022F(int i, int i2, List list) {
        m12156R1();
        du4.m2555o(i >= 0 && i <= i2);
        int iMo4336k = this.f40309o.f27045v.mo4336k();
        if (!m12153O1(20) || i > iMo4336k) {
            return;
        }
        fr2.m3619r("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: F0 */
    public final boolean mo1023F0() {
        m12156R1();
        this.f40309o.getClass();
        return false;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: G */
    public final void mo1024G(i69 i69Var) {
        m12156R1();
        if (m12153O1(29)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_TRACK_SELECTION_PARAMETERS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: G0 */
    public final i69 mo1025G0() {
        m12156R1();
        return this.f40309o.f27035l;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: H0 */
    public final long mo1027H0() {
        m12156R1();
        pa8 pa8Var = this.f40309o;
        jz8 jz8Var = (jz8) this.f15247i;
        long jM12149K1 = m12149K1(pa8Var.f27019E.f42986i, pa8Var, jz8Var);
        pa8 pa8Var2 = this.f40309o;
        return Math.max(jM12149K1, m12149K1(pa8Var2.f27017C.get(), pa8Var2, jz8Var));
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: I0 */
    public final void mo1029I0(int i, long j, List list) {
        m12156R1();
        if (i == -1) {
            pa8 pa8Var = this.f40309o;
            int i2 = pa8Var.f27049z;
            pa8Var.f27017C.get();
            i = i2;
        }
        m12152N1(i, list);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: J */
    public final void mo1030J(x86 x86Var) {
        m12156R1();
        if (m12153O1(13)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_SPEED_AND_PITCH");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: J0 */
    public final void mo1031J0(int i) {
        m12156R1();
        if (m12153O1(25)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_DEVICE_VOLUME or COMMAND_SET_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: L */
    public final void mo1034L(int i, int i2) {
        m12156R1();
        du4.m2555o(i >= 0 && i2 >= i);
        int iMo4336k = this.f40309o.f27045v.mo4336k();
        if (!m12153O1(20) || iMo4336k == 0 || i >= iMo4336k || i == Math.min(i2, iMo4336k)) {
            return;
        }
        fr2.m3619r("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x028d  */
    /* JADX WARN: Code duplicated, block: B:108:0x029a  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0154  */
    /* JADX WARN: Code duplicated, block: B:47:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0177  */
    /* JADX WARN: Code duplicated, block: B:55:0x0180  */
    /* JADX WARN: Code duplicated, block: B:57:0x0183  */
    /* JADX WARN: Code duplicated, block: B:58:0x0185  */
    /* JADX WARN: Code duplicated, block: B:60:0x0188  */
    /* JADX WARN: Code duplicated, block: B:61:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:67:0x019a  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x020c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0215  */
    /* JADX WARN: Code duplicated, block: B:80:0x021a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0226  */
    /* JADX WARN: Code duplicated, block: B:89:0x022e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0230  */
    /* JADX WARN: Code duplicated, block: B:95:0x0248 A[LOOP:0: B:93:0x0242->B:95:0x0248, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0272  */
    /* JADX WARN: Code duplicated, block: B:99:0x0274  */
    /* JADX INFO: renamed from: L1 */
    public final pa8 m12151L1() {
        long jLongValue;
        long j;
        byte b;
        xa1 xa1Var;
        v45 v45Var;
        String str;
        Object obj;
        String str2;
        Uri uri;
        j45 j45Var;
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        List listM13004D;
        HashSet hashSet;
        int i;
        t86 t86Var;
        int i2;
        boolean z4;
        String strM5641b;
        wh5 wh5Var = this.f40311q;
        q86 q86Var = (q86) wh5Var.f38750i.getValue();
        w86 w86Var = (w86) wh5Var.f38751j.getValue();
        long j3 = q86Var.f28515d;
        vo2 vo2Var = q86Var.f28512a;
        Long lValueOf = Long.valueOf(j3);
        if (j3 <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            Long lValueOf2 = w86Var != null ? Long.valueOf(w86Var.f38362e) : null;
            jLongValue = lValueOf2 != null ? lValueOf2.longValue() : 0L;
        }
        long j4 = q86Var.f28514c;
        if (j4 < 0) {
            j4 = 0;
        }
        if (jLongValue > 0 && j4 > jLongValue) {
            j4 = jLongValue;
        }
        if (w86Var != null) {
            int iOrdinal = vo2Var.ordinal();
            j = 0;
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    b = 3;
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            b = 4;
                        } else if (iOrdinal != 4) {
                            fr2.m3615n();
                            return null;
                        }
                    }
                } else {
                    b = 2;
                }
            }
            wb6 wb6Var = new wb6();
            xa1Var = wb6Var.f38472a;
            xa1Var.m11995c(1, 3, 2, 32, 16, 17, 18, 21);
            if (w86Var != null) {
                xa1Var.m11995c(5, 4, 11, 12);
                if (wh5Var.f38737F) {
                    xa1Var.m11995c(7, 6);
                }
                if (wh5Var.f38738G) {
                    xa1Var.m11995c(9, 8);
                }
            }
            oa8 oa8Var = new oa8();
            oa8Var.f25098a = xb6.f40067b;
            oa8Var.f25099b = false;
            oa8Var.f25100c = true;
            oa8Var.f25101d = (byte) 1;
            oa8Var.f25102e = false;
            oa8Var.f25103f = null;
            oa8Var.f25104g = false;
            oa8Var.f25105h = (short) 5000;
            oa8Var.f25106i = (short) 15000;
            oa8Var.f25107j = (short) 3000;
            oa8Var.f25108k = x86.f39956c;
            oa8Var.f25109l = i69.f13852J;
            oa8Var.f25110m = k90.f17433i;
            oa8Var.f25111n = 1.0f;
            oa8Var.f25112o = 1.0f;
            oa8Var.f25113p = nj9.f23951d;
            oa8Var.f25114q = rt1.f31113d;
            oa8Var.f25115r = f52.f8833e;
            oa8Var.f25116s = 0;
            oa8Var.f25117t = gb8.f10830c;
            oa8Var.f25118u = new ga5(new ea5[0]);
            js3 js3Var = ms3.f22705j;
            oa8Var.f25119v = fl7.f9570m;
            oa8Var.f25120w = kz8.f18868a;
            oa8Var.f25121x = null;
            oa8Var.f25122y = null;
            oa8Var.f25123z = w45.f38114M;
            oa8Var.f25088A = -1;
            oa8Var.f25089B = -1;
            oa8Var.f25090C = -1;
            oa8Var.f25091D = null;
            byte b2 = b;
            oa8Var.f25092E = new z75(-9223372036854775807L);
            z75 z75Var = na8.f23488f;
            oa8Var.f25093F = z75Var;
            oa8Var.f25094G = new z75(-9223372036854775807L);
            oa8Var.f25095H = z75Var;
            oa8Var.f25096I = z75Var;
            oa8Var.f25097J = (byte) 5;
            oa8Var.f25098a = wb6Var.m11452b();
            oa8Var.f25110m = new k90(2, 0, 1, 1, 0, false, true);
            if (w86Var == null) {
                listM13004D = wn2.f38991i;
            } else {
                v45Var = new v45();
                String str3 = w86Var.f38359b;
                String str4 = w86Var.f38358a;
                v45Var.f36539a = str3;
                v45Var.f36540b = w86Var.f38360c;
                str = w86Var.f38361d;
                obj = w86Var.f38363f;
                if (str != null || nl8.m7654p0(str)) {
                    str = null;
                }
                if (obj != null || nl8.m7654p0(obj)) {
                    obj = null;
                }
                if (obj == null) {
                    str2 = str;
                } else {
                    str2 = obj;
                }
                if (str2 != null) {
                    uri = Uri.parse(str2);
                } else {
                    uri = null;
                }
                v45Var.f36552n = uri;
                if (obj != null) {
                    if (str != null || str.equals(obj)) {
                        str = null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("com.skiy.lane.STANDARD_ARTWORK_URL", str);
                    v45Var.f36537J = bundle;
                }
                v45Var.f36557s = Boolean.TRUE;
                v45Var.f36556r = Boolean.FALSE;
                w45 w45Var = new w45(v45Var);
                ha8 ha8Var = new ha8(str4);
                g45 g45Var = new g45();
                j45Var = new j45();
                List list = Collections.EMPTY_LIST;
                js3 js3Var2 = ms3.f22705j;
                fl7 fl7Var = fl7.f9570m;
                l45 l45Var = new l45();
                o45 o45Var = o45.f24819d;
                str4.getClass();
                UUID uuid = (UUID) j45Var.f15693d;
                if (((Uri) j45Var.f15694e) == null && uuid == null) {
                    z = false;
                } else {
                    z = true;
                }
                du4.m2560t(z);
                ha8Var.f12462c = new s45(str4, new i45(g45Var), null, new m45(l45Var), w45Var, o45Var);
                ha8Var.f12463d = w45Var;
                if (jLongValue > 0) {
                    if (jLongValue > 9223372036854775L) {
                        jLongValue = 9223372036854775L;
                    }
                    j2 = jLongValue * 1000;
                } else {
                    j2 = -9223372036854775807L;
                }
                if (j2 != -9223372036854775807L || j2 >= j) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                du4.m2555o(z2);
                ha8Var.f12471l = j2;
                if (jLongValue > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ha8Var.f12468i = z3;
                listM13004D = zl5.m13004D(new ia8(ha8Var));
            }
            hashSet = new HashSet();
            for (i = 0; i < listM13004D.size(); i++) {
                du4.m2554n("Duplicate MediaItemData UID in playlist", hashSet.add(((ia8) listM13004D.get(i)).f14145a));
            }
            oa8Var.f25119v = ms3.m7321k(listM13004D);
            oa8Var.f25120w = new la8(oa8Var.f25119v);
            t86Var = null;
            oa8Var.f25121x = null;
            oa8Var.f25122y = null;
            if (w86Var == 0) {
                i2 = -1;
            } else {
                i2 = 0;
            }
            oa8Var.f25088A = i2;
            oa8Var.f25101d = b2;
            if (w86Var == null && ((Boolean) wh5Var.f38756o.getValue()).booleanValue()) {
                z4 = true;
            } else {
                z4 = false;
            }
            oa8Var.f25099b = z4;
            oa8Var.f25100c = true;
            oa8Var.f25102e = q86Var.f28518g;
            oa8Var.f25104g = b2 == 2;
            oa8Var.f25091D = Long.valueOf(j4);
            oa8Var.f25094G = new z75(j4);
            oa8Var.f25096I = z75Var;
            if (vo2Var == vo2.f37353m) {
                strM5641b = q86Var.f28516e;
                if (strM5641b == null) {
                    strM5641b = jd4.m5641b(mc4.f21258D9, new Object[0]);
                }
                t86Var = new t86(strM5641b, null, 1000, Bundle.EMPTY, SystemClock.elapsedRealtime());
            }
            oa8Var.f25103f = t86Var;
            return new pa8(oa8Var);
        }
        j = 0;
        b = 1;
        wb6 wb6Var2 = new wb6();
        xa1Var = wb6Var2.f38472a;
        xa1Var.m11995c(1, 3, 2, 32, 16, 17, 18, 21);
        if (w86Var != null) {
            xa1Var.m11995c(5, 4, 11, 12);
            if (wh5Var.f38737F) {
                xa1Var.m11995c(7, 6);
            }
            if (wh5Var.f38738G) {
                xa1Var.m11995c(9, 8);
            }
        }
        oa8 oa8Var2 = new oa8();
        oa8Var2.f25098a = xb6.f40067b;
        oa8Var2.f25099b = false;
        oa8Var2.f25100c = true;
        oa8Var2.f25101d = (byte) 1;
        oa8Var2.f25102e = false;
        oa8Var2.f25103f = null;
        oa8Var2.f25104g = false;
        oa8Var2.f25105h = (short) 5000;
        oa8Var2.f25106i = (short) 15000;
        oa8Var2.f25107j = (short) 3000;
        oa8Var2.f25108k = x86.f39956c;
        oa8Var2.f25109l = i69.f13852J;
        oa8Var2.f25110m = k90.f17433i;
        oa8Var2.f25111n = 1.0f;
        oa8Var2.f25112o = 1.0f;
        oa8Var2.f25113p = nj9.f23951d;
        oa8Var2.f25114q = rt1.f31113d;
        oa8Var2.f25115r = f52.f8833e;
        oa8Var2.f25116s = 0;
        oa8Var2.f25117t = gb8.f10830c;
        oa8Var2.f25118u = new ga5(new ea5[0]);
        js3 js3Var3 = ms3.f22705j;
        oa8Var2.f25119v = fl7.f9570m;
        oa8Var2.f25120w = kz8.f18868a;
        oa8Var2.f25121x = null;
        oa8Var2.f25122y = null;
        oa8Var2.f25123z = w45.f38114M;
        oa8Var2.f25088A = -1;
        oa8Var2.f25089B = -1;
        oa8Var2.f25090C = -1;
        oa8Var2.f25091D = null;
        byte b3 = b;
        oa8Var2.f25092E = new z75(-9223372036854775807L);
        z75 z75Var2 = na8.f23488f;
        oa8Var2.f25093F = z75Var2;
        oa8Var2.f25094G = new z75(-9223372036854775807L);
        oa8Var2.f25095H = z75Var2;
        oa8Var2.f25096I = z75Var2;
        oa8Var2.f25097J = (byte) 5;
        oa8Var2.f25098a = wb6Var2.m11452b();
        oa8Var2.f25110m = new k90(2, 0, 1, 1, 0, false, true);
        if (w86Var == null) {
            listM13004D = wn2.f38991i;
        } else {
            v45Var = new v45();
            String str5 = w86Var.f38359b;
            String str6 = w86Var.f38358a;
            v45Var.f36539a = str5;
            v45Var.f36540b = w86Var.f38360c;
            str = w86Var.f38361d;
            obj = w86Var.f38363f;
            if (str != null) {
                str = null;
            } else {
                str = null;
            }
            if (obj != null) {
                obj = null;
            } else {
                obj = null;
            }
            if (obj == null) {
                str2 = str;
            } else {
                str2 = obj;
            }
            if (str2 != null) {
                uri = Uri.parse(str2);
            } else {
                uri = null;
            }
            v45Var.f36552n = uri;
            if (obj != null) {
                if (str != null) {
                    str = null;
                } else {
                    str = null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("com.skiy.lane.STANDARD_ARTWORK_URL", str);
                v45Var.f36537J = bundle2;
            }
            v45Var.f36557s = Boolean.TRUE;
            v45Var.f36556r = Boolean.FALSE;
            w45 w45Var2 = new w45(v45Var);
            ha8 ha8Var2 = new ha8(str6);
            g45 g45Var2 = new g45();
            j45Var = new j45();
            List list2 = Collections.EMPTY_LIST;
            js3 js3Var4 = ms3.f22705j;
            fl7 fl7Var2 = fl7.f9570m;
            l45 l45Var2 = new l45();
            o45 o45Var2 = o45.f24819d;
            str6.getClass();
            UUID uuid2 = (UUID) j45Var.f15693d;
            if (((Uri) j45Var.f15694e) == null) {
                z = true;
            } else {
                z = true;
            }
            du4.m2560t(z);
            ha8Var2.f12462c = new s45(str6, new i45(g45Var2), null, new m45(l45Var2), w45Var2, o45Var2);
            ha8Var2.f12463d = w45Var2;
            if (jLongValue > 0) {
                if (jLongValue > 9223372036854775L) {
                    jLongValue = 9223372036854775L;
                }
                j2 = jLongValue * 1000;
            } else {
                j2 = -9223372036854775807L;
            }
            if (j2 != -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = true;
            }
            du4.m2555o(z2);
            ha8Var2.f12471l = j2;
            if (jLongValue > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ha8Var2.f12468i = z3;
            listM13004D = zl5.m13004D(new ia8(ha8Var2));
        }
        hashSet = new HashSet();
        while (i < listM13004D.size()) {
            du4.m2554n("Duplicate MediaItemData UID in playlist", hashSet.add(((ia8) listM13004D.get(i)).f14145a));
        }
        oa8Var2.f25119v = ms3.m7321k(listM13004D);
        oa8Var2.f25120w = new la8(oa8Var2.f25119v);
        t86Var = null;
        oa8Var2.f25121x = null;
        oa8Var2.f25122y = null;
        if (w86Var == 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        oa8Var2.f25088A = i2;
        oa8Var2.f25101d = b3;
        if (w86Var == null) {
            z4 = false;
        } else {
            z4 = false;
        }
        oa8Var2.f25099b = z4;
        oa8Var2.f25100c = true;
        oa8Var2.f25102e = q86Var.f28518g;
        oa8Var2.f25104g = b3 == 2;
        oa8Var2.f25091D = Long.valueOf(j4);
        oa8Var2.f25094G = new z75(j4);
        oa8Var2.f25096I = z75Var2;
        if (vo2Var == vo2.f37353m) {
            strM5641b = q86Var.f28516e;
            if (strM5641b == null) {
                strM5641b = jd4.m5641b(mc4.f21258D9, new Object[0]);
            }
            t86Var = new t86(strM5641b, null, 1000, Bundle.EMPTY, SystemClock.elapsedRealtime());
        }
        oa8Var2.f25103f = t86Var;
        return new pa8(oa8Var2);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: M */
    public final void mo1036M(float f) {
        m12156R1();
        if (m12153O1(24)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_VOLUME");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: N0 */
    public final w45 mo1039N0() {
        m12156R1();
        return this.f40309o.f27047x;
    }

    /* JADX INFO: renamed from: N1 */
    public final void m12152N1(int i, List list) {
        du4.m2555o(i == -1 || i >= 0);
        if (m12153O1(20) || (list.size() == 1 && m12153O1(31))) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_MEDIA_ITEM(S)");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: O0 */
    public final void mo1041O0(List list) {
        m12156R1();
        m12152N1(-1, list);
    }

    /* JADX INFO: renamed from: O1 */
    public final boolean m12153O1(int i) {
        return !this.f40310p && this.f40309o.f27024a.m12077a(i);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: P */
    public final t86 mo1042P() {
        m12156R1();
        return this.f40309o.f27029f;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: P0 */
    public final long mo1043P0() {
        m12156R1();
        return mo1059c() ? this.f40309o.f27018D.get() : mo1050U();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0138  */
    /* JADX WARN: Code duplicated, block: B:96:0x014f  */
    /* JADX INFO: renamed from: P1 */
    public final void m12154P1(pa8 pa8Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        int i;
        long j2;
        boolean z4;
        int i2;
        s45 s45Var;
        int i3;
        jz8 jz8Var = (jz8) this.f15247i;
        pa8 pa8Var2 = this.f40309o;
        this.f40309o = pa8Var;
        pa8Var.getClass();
        ga5 ga5Var = pa8Var.f27044u;
        t86 t86Var = pa8Var.f27029f;
        int i4 = pa8Var.f27049z;
        kz8 kz8Var = pa8Var.f27045v;
        boolean z5 = pa8Var2.f27025b;
        int i5 = pa8Var2.f27016B;
        int i6 = pa8Var2.f27015A;
        kz8 kz8Var2 = pa8Var2.f27045v;
        boolean z6 = z5 != pa8Var.f27025b;
        boolean z7 = pa8Var2.f27027d != pa8Var.f27027d;
        hz8 hz8Var = this.f40308n;
        if (z) {
            z3 = z6;
            i = 1;
        } else {
            if (kz8Var2.m6432l()) {
                z3 = z6;
            } else {
                if (kz8Var.m6432l()) {
                    z3 = z6;
                } else {
                    Object objMo4335i = kz8Var2.mo4335i(m12145G1(pa8Var2, jz8Var, hz8Var));
                    Object objMo4335i2 = kz8Var.mo4335i(m12145G1(pa8Var, jz8Var, hz8Var));
                    z3 = z6;
                    if (!(objMo4335i instanceof ka8) || (objMo4335i2 instanceof ka8)) {
                        if (objMo4335i2.equals(objMo4335i) && i6 == pa8Var.f27015A && i5 == pa8Var.f27016B) {
                            long jM12146H1 = m12146H1(pa8Var2, objMo4335i, hz8Var, jz8Var);
                            if (Math.abs(jM12146H1 - m12146H1(pa8Var, objMo4335i2, hz8Var, jz8Var)) >= 1000) {
                                kz8Var2.mo6431f(objMo4335i, hz8Var);
                                if (i6 == -1) {
                                    j2 = hz8Var.f13555d;
                                } else {
                                    C0530o9 c0530o9 = hz8Var.f13558g;
                                    int i7 = c0530o9.f25011d;
                                    C0456m9 c0456m9 = i6 < i7 ? C0530o9.f25003g : c0530o9.f25012e[i6 - i7];
                                    j2 = c0456m9.f21030b != -1 ? c0456m9.f21035g[i5] : -9223372036854775807L;
                                }
                                long jM3535j = fh9.m3535j(j2);
                                if (jM3535j == -9223372036854775807L || jM12146H1 < jM3535j) {
                                    i = 5;
                                } else {
                                    i = 0;
                                }
                            }
                        } else if (kz8Var.mo4333b(objMo4335i) != -1) {
                            long jM12146H2 = m12146H1(pa8Var2, objMo4335i, hz8Var, jz8Var);
                            kz8Var2.mo6431f(objMo4335i, hz8Var);
                            if (i6 == -1) {
                                j = hz8Var.f13555d;
                            } else {
                                C0530o9 c0530o10 = hz8Var.f13558g;
                                int i8 = c0530o10.f25011d;
                                C0456m9 c0456m10 = i6 < i8 ? C0530o9.f25003g : c0530o10.f25012e[i6 - i8];
                                j = c0456m10.f21030b != -1 ? c0456m10.f21035g[i5] : -9223372036854775807L;
                            }
                            long jM3535j2 = fh9.m3535j(j);
                            if (jM3535j2 == -9223372036854775807L || jM12146H2 < jM3535j2) {
                                i = 3;
                            } else {
                                i = 0;
                            }
                        }
                    }
                }
                i = 4;
            }
            i = -1;
        }
        boolean zEquals = kz8Var2.equals(kz8Var);
        if (kz8Var.m6432l() && kz8Var2.m6432l()) {
            z4 = zEquals;
            i2 = -1;
        } else if (kz8Var.m6432l() != kz8Var2.m6432l()) {
            z4 = zEquals;
            i2 = 3;
        } else {
            int i9 = pa8Var2.f27049z;
            if (i9 == -1) {
                i9 = 0;
            }
            Object obj = kz8Var2.mo5389j(i9, jz8Var).f17077a;
            Object obj2 = kz8Var.mo5389j(i4 != -1 ? i4 : 0, jz8Var).f17077a;
            if ((obj instanceof ka8) && !(obj2 instanceof ka8)) {
                z4 = zEquals;
            } else if (obj.equals(obj2)) {
                if (i == 0) {
                    z4 = zEquals;
                    if (m12149K1(pa8Var2.f27017C.get(), pa8Var2, jz8Var) > m12149K1(pa8Var.f27017C.get(), pa8Var, jz8Var)) {
                        i2 = 0;
                    }
                } else {
                    z4 = zEquals;
                }
                if (i == 1 && z2) {
                    i2 = 2;
                }
            } else if (i == 0) {
                z4 = zEquals;
                i2 = 1;
            } else if (i == 1) {
                z4 = zEquals;
                i2 = 2;
            } else {
                z4 = zEquals;
                i2 = 3;
            }
            i2 = -1;
        }
        aq4 aq4Var = this.f40304j;
        if (!z4) {
            if (kz8Var2.mo4336k() != kz8Var.mo4336k()) {
                i3 = 0;
                break;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= kz8Var2.mo4336k()) {
                    i3 = 1;
                    break;
                }
                Object obj3 = kz8Var2.mo5389j(i10, jz8Var).f17077a;
                Object obj4 = kz8Var.mo5389j(i10, jz8Var).f17077a;
                int i11 = i10;
                boolean z8 = (obj3 instanceof ka8) && !(obj4 instanceof ka8);
                if (!obj3.equals(obj4) && !z8) {
                    i3 = 0;
                    break;
                }
                i10 = i11 + 1;
            }
            aq4Var.m541c(0, new w75(pa8Var, i3));
        }
        if (i != -1) {
            aq4Var.m541c(11, new t25(i, m12148J1(pa8Var2, jz8Var, hz8Var), m12148J1(pa8Var, jz8Var, hz8Var)));
        }
        if (i2 != -1) {
            if (kz8Var.m6432l()) {
                s45Var = null;
            } else {
                if (i4 == -1) {
                    i4 = 0;
                }
                s45Var = kz8Var.mo5389j(i4, jz8Var).f17078b;
            }
            aq4Var.m541c(1, new y35(i2, s45Var));
        }
        if (pa8Var2.f27029f != t86Var) {
            aq4Var.m541c(10, new ga8(pa8Var, (byte) 10));
            if (t86Var != null) {
                aq4Var.m541c(10, new ga8(pa8Var, (byte) 11));
            }
        }
        if (!pa8Var2.f27035l.equals(pa8Var.f27035l)) {
            aq4Var.m541c(19, new ga8(pa8Var, (byte) 12));
        }
        if (!pa8Var2.f27046w.equals(pa8Var.f27046w)) {
            aq4Var.m541c(2, new ga8(pa8Var, (byte) 13));
        }
        if (!pa8Var2.f27047x.equals(pa8Var.f27047x)) {
            aq4Var.m541c(14, new ga8(pa8Var, (byte) 14));
        }
        if (pa8Var2.f27030g != pa8Var.f27030g) {
            aq4Var.m541c(3, new ga8(pa8Var, (byte) 15));
        }
        if (z3 || z7) {
            aq4Var.m541c(-1, new ga8(pa8Var, (byte) 16));
        }
        if (z7) {
            aq4Var.m541c(4, new ga8(pa8Var, (byte) 9));
        }
        if (z3 || pa8Var2.f27026c != pa8Var.f27026c) {
            aq4Var.m541c(5, new ga8(pa8Var, (byte) 17));
        }
        if (pa8Var2.f27028e != pa8Var.f27028e) {
            aq4Var.m541c(6, new ga8(pa8Var, (byte) 19));
        }
        if (m12150M1(pa8Var2) != m12150M1(pa8Var)) {
            aq4Var.m541c(7, new ga8(pa8Var, (byte) 20));
        }
        if (!pa8Var2.f27034k.equals(pa8Var.f27034k)) {
            aq4Var.m541c(12, new ga8(pa8Var, (byte) 21));
        }
        if (pa8Var2.f27031h != pa8Var.f27031h) {
            aq4Var.m541c(16, new ga8(pa8Var, (byte) 22));
        }
        if (pa8Var2.f27032i != pa8Var.f27032i) {
            aq4Var.m541c(17, new ga8(pa8Var, (byte) 23));
        }
        if (pa8Var2.f27033j != pa8Var.f27033j) {
            aq4Var.m541c(18, new ga8(pa8Var, (byte) 24));
        }
        if (!pa8Var2.f27036m.equals(pa8Var.f27036m)) {
            aq4Var.m541c(20, new ga8(pa8Var, (byte) 0));
        }
        if (!pa8Var2.f27039p.equals(pa8Var.f27039p)) {
            aq4Var.m541c(25, new ga8(pa8Var, (byte) 1));
        }
        if (!pa8Var2.f27041r.equals(pa8Var.f27041r)) {
            aq4Var.m541c(29, new ga8(pa8Var, (byte) 2));
        }
        if (!pa8Var2.f27048y.equals(pa8Var.f27048y)) {
            aq4Var.m541c(15, new ga8(pa8Var, (byte) 3));
        }
        if (!pa8Var2.f27043t.equals(pa8Var.f27043t)) {
            aq4Var.m541c(24, new ga8(pa8Var, (byte) 4));
        }
        if (pa8Var2.f27037n != pa8Var.f27037n) {
            aq4Var.m541c(22, new ga8(pa8Var, (byte) 5));
        }
        if (pa8Var2.f27042s != pa8Var.f27042s) {
            aq4Var.m541c(30, new ga8(pa8Var, (byte) 6));
        }
        if (!pa8Var2.f27040q.equals(pa8Var.f27040q)) {
            aq4Var.m541c(27, new ga8(pa8Var, (byte) 7));
        }
        if (!pa8Var2.f27044u.equals(ga5Var)) {
            ga5Var.getClass();
        }
        if (!pa8Var2.f27024a.equals(pa8Var.f27024a)) {
            aq4Var.m541c(13, new ga8(pa8Var, (byte) 8));
        }
        aq4Var.m540b();
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: Q */
    public final void mo1044Q(boolean z) {
        m12156R1();
        pa8 pa8Var = this.f40309o;
        if (m12153O1(1)) {
            wh5 wh5Var = this.f40311q;
            if (z) {
                wh5Var.f38767z.mo240b();
            } else {
                wh5Var.f38732A.mo240b();
            }
            cs3 cs3Var = cs3.f5035j;
            Set set = this.f40307m;
            if (set.isEmpty()) {
                m12154P1(m12151L1(), false, false);
                return;
            }
            set.add(cs3Var);
            oa8 oa8VarM8345a = pa8Var.m8345a();
            oa8VarM8345a.f25099b = z;
            oa8VarM8345a.f25100c = true;
            m12154P1(new pa8(oa8VarM8345a), false, false);
            cs3Var.mo2098a(new RunnableC0001a0(this), new ExecutorC0060bj(this, (byte) 7));
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: Q0 */
    public final long mo1045Q0() {
        m12156R1();
        return this.f40309o.f27031h;
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m12155Q1(do8 do8Var, boolean z, boolean z2) {
        cs3 cs3Var = cs3.f5035j;
        Set set = this.f40307m;
        if (set.isEmpty()) {
            m12154P1(m12151L1(), z, z2);
            return;
        }
        set.add(cs3Var);
        m12154P1((pa8) do8Var.get(), z, z2);
        cs3Var.mo2098a(new RunnableC0001a0(this), new ExecutorC0060bj(this, (byte) 7));
    }

    /* JADX INFO: renamed from: R1 */
    public final void m12156R1() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f40305k;
        if (threadCurrentThread == looper.getThread()) {
            if (this.f40309o == null) {
                this.f40309o = m12151L1();
            }
        } else {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = fh9.f9454a;
            Locale locale = Locale.US;
            fr2.m3619r(tc5.m10170m("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\n"));
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: S */
    public final long mo1048S() {
        m12156R1();
        return this.f40309o.f27032i;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: T */
    public final boolean mo1049T() {
        m12156R1();
        return this.f40309o.f27030g;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: U */
    public final long mo1050U() {
        m12156R1();
        pa8 pa8Var = this.f40309o;
        return m12149K1(pa8Var.f27017C.get(), pa8Var, (jz8) this.f15247i);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: V */
    public final void mo1051V(int i, List list) {
        m12156R1();
        du4.m2555o(i >= 0);
        this.f40309o.f27045v.mo4336k();
        if (!m12153O1(20) || list.isEmpty()) {
            return;
        }
        fr2.m3619r("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: W */
    public final void mo1052W() {
        m12156R1();
        pa8 pa8Var = this.f40309o;
        if (m12153O1(24) && this.f40309o.f27037n == 0.0f) {
            float f = pa8Var.f27038o;
            fr2.m3619r("Missing implementation to handle COMMAND_SET_VOLUME");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: X */
    public final long mo1053X() {
        m12156R1();
        return mo1059c() ? Math.max(this.f40309o.f27020F.get(), this.f40309o.f27018D.get()) : mo1027H0();
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: a0 */
    public final int mo1056a0() {
        m12156R1();
        return this.f40309o.f27027d;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: b */
    public final int mo1057b() {
        m12156R1();
        return this.f40309o.f27042s;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: b0 */
    public final void mo1058b0(int i) {
        m12156R1();
        if (m12153O1(34)) {
            fr2.m3619r("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: c */
    public final boolean mo1059c() {
        m12156R1();
        return this.f40309o.f27015A != -1;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: c0 */
    public final b79 mo1060c0() {
        m12156R1();
        return this.f40309o.f27046w;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: d0 */
    public final w45 mo1062d0() {
        m12156R1();
        return this.f40309o.f27048y;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: e */
    public final long mo1063e() {
        m12156R1();
        return this.f40309o.f27021G.f42986i;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: f0 */
    public final rt1 mo1066f0() {
        m12156R1();
        return this.f40309o.f27040q;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: g */
    public final xb6 mo1067g() {
        m12156R1();
        return this.f40309o.f27024a;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: g0 */
    public final void mo1068g0(k90 k90Var, boolean z) {
        m12156R1();
        if (m12153O1(35)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_AUDIO_ATTRIBUTES");
        }
    }

    @Override // p000.bc6
    public final long getDuration() {
        m12156R1();
        if (!mo1059c()) {
            return mo1086q();
        }
        kz8 kz8Var = this.f40309o.f27045v;
        int iMo1088r = mo1088r();
        hz8 hz8Var = this.f40308n;
        kz8Var.mo5387e(iMo1088r, hz8Var, false);
        pa8 pa8Var = this.f40309o;
        int i = pa8Var.f27015A;
        int i2 = pa8Var.f27016B;
        C0530o9 c0530o9 = hz8Var.f13558g;
        int i3 = c0530o9.f25011d;
        C0456m9 c0456m9 = i < i3 ? C0530o9.f25003g : c0530o9.f25012e[i - i3];
        return fh9.m3535j(c0456m9.f21030b != -1 ? c0456m9.f21035g[i2] : -9223372036854775807L);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: h0 */
    public final void mo1070h0(w45 w45Var) {
        m12156R1();
        if (m12153O1(19)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_PLAYLIST_METADATA");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: i */
    public final boolean mo1071i() {
        m12156R1();
        return this.f40309o.f27025b;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: k0 */
    public final int mo1075k0() {
        m12156R1();
        return this.f40309o.f27015A;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: l */
    public final void mo1076l(boolean z) {
        m12156R1();
        if (m12153O1(14)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_SHUFFLE_MODE");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: l0 */
    public final int mo1077l0() {
        m12156R1();
        int i = this.f40309o.f27049z;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: m */
    public final void mo1078m(o85 o85Var) {
        m12156R1();
        if (m12153O1(27)) {
            if (o85Var != null) {
                fr2.m3619r("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
                return;
            }
            m12156R1();
            if (m12153O1(27)) {
                fr2.m3619r("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
            }
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: n0 */
    public final void mo1081n0(int i) {
        m12156R1();
        if (m12153O1(15)) {
            fr2.m3619r("Missing implementation to handle COMMAND_SET_REPEAT_MODE");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: o */
    public final long mo1082o() {
        m12156R1();
        return this.f40309o.f27033j;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: o0 */
    public final void mo1083o0(boolean z) {
        m12156R1();
        if (m12153O1(26)) {
            fr2.m3619r("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: p */
    public final void mo1084p(zb6 zb6Var) {
        this.f40304j.m539a(zb6Var);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: p0 */
    public final void mo1085p0(zb6 zb6Var) {
        m12156R1();
        this.f40304j.m543e(zb6Var);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: r */
    public final int mo1088r() {
        m12156R1();
        return m12145G1(this.f40309o, (jz8) this.f15247i, this.f40308n);
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: s */
    public final nj9 mo1090s() {
        m12156R1();
        return this.f40309o.f27039p;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: s0 */
    public final void mo1091s0(int i, int i2, int i3) {
        m12156R1();
        du4.m2555o(i >= 0 && i2 >= i && i3 >= 0);
        int iMo4336k = this.f40309o.f27045v.mo4336k();
        if (!m12153O1(20) || iMo4336k == 0 || i >= iMo4336k) {
            return;
        }
        int iMin = Math.min(i2, iMo4336k);
        int iMin2 = Math.min(i3, iMo4336k - (iMin - i));
        if (i == iMin || iMin2 == i) {
            return;
        }
        fr2.m3619r("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @Override // p000.bc6
    public final void stop() {
        m12156R1();
        pa8 pa8Var = this.f40309o;
        if (m12153O1(3)) {
            this.f40311q.f38734C.mo240b();
            cs3 cs3Var = cs3.f5035j;
            m12155Q1(new rg1(this, pa8Var, (byte) 20), false, false);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: t */
    public final void mo1092t() {
        m12156R1();
        pa8 pa8Var = this.f40309o;
        if (m12153O1(2)) {
            cs3 cs3Var = cs3.f5035j;
            m12155Q1(new ga8(pa8Var, (byte) 18), false, false);
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: u0 */
    public final int mo1095u0() {
        m12156R1();
        return this.f40309o.f27028e ? 1 : 0;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: v */
    public final float mo1096v() {
        m12156R1();
        return this.f40309o.f27037n;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:74:0x011f  */
    @Override // p000.iv0
    /* JADX INFO: renamed from: v1 */
    public final void mo5310v1(int i, int i2, long j, boolean z) {
        long jM3535j;
        boolean z2;
        b79 b79Var;
        w45 w45Var;
        long jLongValue;
        int i3 = i;
        m12156R1();
        du4.m2555o(i3 == -1 || i3 >= 0);
        pa8 pa8Var = this.f40309o;
        if (m12153O1(i2)) {
            boolean z3 = i3 == -1 || mo1059c() || (!pa8Var.f27045v.m6432l() && i3 >= pa8Var.f27045v.mo4336k());
            wh5 wh5Var = this.f40311q;
            switch (i2) {
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (wh5Var.f38737F) {
                        wh5Var.f38735D.mo240b();
                    }
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                case 9:
                    if (wh5Var.f38738G) {
                        wh5Var.f38736E.mo240b();
                    }
                    break;
                default:
                    Long lValueOf = Long.valueOf(j);
                    if (j == -9223372036854775807L) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                        if (jLongValue < 0) {
                            jLongValue = 0;
                        }
                    } else {
                        jLongValue = 0;
                    }
                    wh5Var.f38733B.mo37c(Long.valueOf(jLongValue));
                    break;
            }
            cs3 cs3Var = cs3.f5035j;
            boolean z4 = !z3;
            cs3 cs3Var2 = cs3.f5035j;
            Set set = this.f40307m;
            if (set.isEmpty()) {
                m12154P1(m12151L1(), z4, z);
                return;
            }
            set.add(cs3Var2);
            if (!z3) {
                jz8 jz8Var = (jz8) this.f15247i;
                oa8 oa8VarM8345a = pa8Var.m8345a();
                kz8 kz8Var = pa8Var.f27045v;
                if (pa8Var.f27027d != 1) {
                    if (kz8Var.m6432l() || (i3 != -1 && i3 >= kz8Var.mo4336k())) {
                        oa8VarM8345a.f25101d = (byte) 4;
                        oa8VarM8345a.f25104g = false;
                    } else {
                        oa8VarM8345a.f25101d = (byte) 2;
                    }
                }
                long jM12149K1 = m12149K1(pa8Var.f27017C.get(), pa8Var, jz8Var);
                if (kz8Var.m6432l() || (i3 != -1 && i3 < kz8Var.mo4336k())) {
                    jM3535j = j;
                } else {
                    jM3535j = -9223372036854775807L;
                    i3 = 0;
                }
                if (!kz8Var.m6432l() && jM3535j == -9223372036854775807L) {
                    jM3535j = fh9.m3535j(kz8Var.mo5389j(i3, jz8Var).f17086j);
                }
                long j2 = jM3535j;
                z75 z75Var = pa8Var.f27019E;
                boolean z5 = kz8Var.m6432l() || kz8Var.m6432l();
                if (z5) {
                    z2 = false;
                } else {
                    int i4 = pa8Var.f27049z;
                    if (i4 == -1) {
                        i4 = 0;
                    }
                    if (kz8Var.mo5389j(i4, jz8Var).f17077a.equals(kz8Var.mo5389j(i3, jz8Var).f17077a)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                if (kz8Var.m6432l()) {
                    b79 b79Var2 = b79.f2227b;
                    oa8VarM8345a.f25119v = null;
                    oa8VarM8345a.f25120w = kz8Var;
                    oa8VarM8345a.f25121x = b79Var2;
                    oa8VarM8345a.f25122y = null;
                } else if (kz8Var instanceof la8) {
                    ia8 ia8Var = (ia8) ((la8) kz8Var).f19470e.get(i3);
                    b79 b79Var3 = ia8Var.f14146b;
                    w45 w45Var2 = ia8Var.f14148d;
                    oa8VarM8345a.f25119v = null;
                    oa8VarM8345a.f25120w = kz8Var;
                    oa8VarM8345a.f25121x = b79Var3;
                    oa8VarM8345a.f25122y = w45Var2;
                } else {
                    if (z5 || z2) {
                        b79Var = b79.f2227b;
                        w45Var = null;
                    } else {
                        b79Var = pa8Var.f27046w;
                        w45Var = pa8Var.f27047x;
                    }
                    oa8VarM8345a.f25119v = null;
                    oa8VarM8345a.f25120w = kz8Var;
                    oa8VarM8345a.f25121x = b79Var;
                    oa8VarM8345a.f25122y = w45Var;
                }
                if (z5 || z2 || j2 < jM12149K1) {
                    oa8VarM8345a.f25088A = i3;
                    oa8VarM8345a.m7929a();
                    oa8VarM8345a.f25091D = Long.valueOf(j2);
                    oa8VarM8345a.f25094G = new z75(j2);
                    oa8VarM8345a.f25096I = na8.f23488f;
                } else if (j2 == jM12149K1) {
                    oa8VarM8345a.f25088A = i3;
                    oa8VarM8345a.m7929a();
                    oa8VarM8345a.f25096I = new z75(m12149K1(z75Var.f42986i, pa8Var, jz8Var) - jM12149K1);
                } else {
                    long jMax = Math.max(m12149K1(z75Var.f42986i, pa8Var, jz8Var), j2);
                    long jMax2 = Math.max(0L, pa8Var.f27021G.f42986i - (j2 - jM12149K1));
                    oa8VarM8345a.f25088A = i3;
                    oa8VarM8345a.m7929a();
                    oa8VarM8345a.f25091D = Long.valueOf(j2);
                    oa8VarM8345a.f25094G = new z75(jMax);
                    oa8VarM8345a.f25096I = new z75(jMax2);
                }
                pa8Var = new pa8(oa8VarM8345a);
            }
            m12154P1(pa8Var, z4, z);
            cs3Var2.mo2098a(new RunnableC0001a0(this), new ExecutorC0060bj(this, (byte) 7));
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: w0 */
    public final int mo1099w0() {
        m12156R1();
        this.f40309o.getClass();
        return 0;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: x */
    public final k90 mo1100x() {
        m12156R1();
        return this.f40309o.f27036m;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: x0 */
    public final kz8 mo1101x0() {
        m12156R1();
        return this.f40309o.f27045v;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: y */
    public final void mo1102y(int i, boolean z) {
        m12156R1();
        if (m12153O1(34)) {
            fr2.m3619r("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
        }
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: y0 */
    public final boolean mo1103y0() {
        m12156R1();
        this.f40309o.getClass();
        return false;
    }

    @Override // p000.bc6
    /* JADX INFO: renamed from: z */
    public final f52 mo1104z() {
        m12156R1();
        return this.f40309o.f27041r;
    }
}
