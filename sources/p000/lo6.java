package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lo6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ ul6 f20137A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ List f20138B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ String f20139C;

    /* JADX INFO: renamed from: m */
    public vf5 f20140m;

    /* JADX INFO: renamed from: n */
    public wo6 f20141n;

    /* JADX INFO: renamed from: o */
    public Object f20142o;

    /* JADX INFO: renamed from: p */
    public Object f20143p;

    /* JADX INFO: renamed from: q */
    public Object f20144q;

    /* JADX INFO: renamed from: r */
    public String f20145r;

    /* JADX INFO: renamed from: s */
    public en6 f20146s;

    /* JADX INFO: renamed from: t */
    public long f20147t;

    /* JADX INFO: renamed from: u */
    public boolean f20148u;

    /* JADX INFO: renamed from: v */
    public int f20149v;

    /* JADX INFO: renamed from: w */
    public byte f20150w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ wo6 f20151x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ String f20152y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ long f20153z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo6(wo6 wo6Var, String str, long j, ul6 ul6Var, List list, String str2, nn1 nn1Var) {
        super(1, nn1Var);
        this.f20151x = wo6Var;
        this.f20152y = str;
        this.f20153z = j;
        this.f20137A = ul6Var;
        this.f20138B = list;
        this.f20139C = str2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((lo6) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new lo6(this.f20151x, this.f20152y, this.f20153z, this.f20137A, this.f20138B, this.f20139C, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0234  */
    /* JADX WARN: Code duplicated, block: B:104:0x0237 A[Catch: all -> 0x0288, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0252  */
    /* JADX WARN: Code duplicated, block: B:109:0x025d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0260 A[Catch: all -> 0x0288, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0264 A[Catch: all -> 0x0288, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0282 A[Catch: all -> 0x0288, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:117:0x028b A[Catch: all -> 0x0432, TRY_ENTER, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ba A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02da  */
    /* JADX WARN: Code duplicated, block: B:125:0x02dc A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02e2 A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ec A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0302  */
    /* JADX WARN: Code duplicated, block: B:135:0x0303 A[LOOP:1: B:128:0x02e6->B:135:0x0303, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x0308 A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:139:0x030e A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0318 A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0334 A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:150:0x033e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0341 A[PHI: r0 r2 r3 r4 r5 r10 r11 r13 r14 r15
  0x0341: PHI (r0v51 long) = (r0v45 long), (r0v55 long) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r2v49 ul6) = (r2v45 ul6), (r2v61 ul6) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r3v21 boolean) = (r3v17 boolean), (r3v23 boolean) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r4v33 java.lang.String) = (r4v29 java.lang.String), (r4v35 java.lang.String) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r5v24 java.lang.String) = (r5v19 java.lang.String), (r5v25 java.lang.String) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r10v15 wo6) = (r10v11 wo6), (r10v16 wo6) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r11v4 int) = (r11v3 int), (r11v5 int) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r13v14 java.util.List) = (r13v11 java.util.List), (r13v15 java.util.List) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r14v14 vf5) = (r14v12 vf5), (r14v15 vf5) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]
  0x0341: PHI (r15v13 ul6) = (r15v11 ul6), (r15v14 ul6) binds: [B:151:0x033f, B:158:0x036e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x0366  */
    /* JADX WARN: Code duplicated, block: B:158:0x036e A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:168:0x03b6 A[Catch: all -> 0x0432, TRY_ENTER, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03ba A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03cc A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03ed A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03f2 A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0404 A[Catch: all -> 0x0432, TryCatch #0 {all -> 0x0432, blocks: (B:156:0x0368, B:158:0x036e, B:159:0x0377, B:168:0x03b6, B:170:0x03ba, B:171:0x03cc, B:172:0x03d1, B:120:0x02b4, B:122:0x02ba, B:125:0x02dc, B:137:0x0308, B:146:0x032a, B:148:0x0334, B:153:0x0348, B:139:0x030e, B:140:0x0312, B:142:0x0318, B:144:0x0326, B:127:0x02e2, B:128:0x02e6, B:130:0x02ec, B:132:0x02fe, B:173:0x03d2, B:175:0x03ed, B:177:0x03f2, B:178:0x0404, B:179:0x0409, B:90:0x0202, B:117:0x028b, B:33:0x010e, B:37:0x0118, B:39:0x011e, B:44:0x012a, B:46:0x0130, B:48:0x0138, B:68:0x0187, B:72:0x0199, B:53:0x0146, B:54:0x014a, B:180:0x040a, B:181:0x0421), top: B:188:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:200:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:? A[LOOP:0: B:140:0x0312->B:202:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d9 A[Catch: all -> 0x0288, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01dd A[Catch: all -> 0x0288, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f6 A[Catch: all -> 0x0288, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:92:0x020c A[Catch: all -> 0x0288, TRY_ENTER, TryCatch #5 {all -> 0x0288, blocks: (B:17:0x0072, B:107:0x0257, B:110:0x0260, B:112:0x0264, B:113:0x0282, B:114:0x0287, B:77:0x01d3, B:79:0x01d9, B:81:0x01dd, B:83:0x01e5, B:92:0x020c, B:94:0x0212, B:95:0x0216, B:97:0x021c, B:99:0x022a, B:104:0x0237, B:87:0x01f6, B:88:0x01fb, B:41:0x0122, B:51:0x0140, B:70:0x018b, B:74:0x01a5, B:56:0x0150, B:59:0x0164, B:61:0x016b, B:63:0x0179), top: B:197:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0184: MOVE (r1 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:389), block:B:67:0x0183 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object obj2;
        vf5 vf5Var;
        vf5 vf5Var2;
        String str;
        List list;
        String str2;
        wo6 wo6Var;
        vf5 vf5Var3;
        ul6 ul6Var;
        long j;
        boolean zM11647b;
        sk5 sk5Var;
        qq7 nq7Var;
        Object obj3;
        Long l;
        wo6 wo6Var2;
        String str3;
        String str4;
        long j2;
        String str5;
        en6 en6Var;
        Object objM11632F;
        wo6 wo6Var3;
        String str6;
        long j3;
        List list2;
        ul6 ul6Var2;
        List list3;
        boolean z;
        long j4;
        Object objM11622e;
        String str7;
        String str8;
        boolean z2;
        wo6 wo6Var4;
        long j5;
        Object objM11654j;
        wo6 wo6Var5;
        String str9;
        qq7 qq7Var;
        qq7 qq7Var2;
        qq7 qq7Var3;
        List list4;
        gk4 gk4Var;
        boolean zContains;
        int i;
        Iterator it;
        Iterator it2;
        Iterator it3;
        ul6 ul6Var3;
        Object objM11654j2;
        List list5;
        ul6 ul6Var4;
        Object objM11632F2;
        qq7 qq7Var4;
        byte b = this.f20150w;
        ap1 ap1Var = ap1.f1423i;
        try {
            switch (b) {
                case 0:
                    yy4.m12769w(obj);
                    wo6 wo6Var6 = this.f20151x;
                    xf5 xf5Var = wo6Var6.f39062j;
                    this.f20140m = xf5Var;
                    this.f20141n = wo6Var6;
                    str = this.f20152y;
                    this.f20142o = str;
                    ul6 ul6Var5 = this.f20137A;
                    this.f20143p = ul6Var5;
                    List list6 = this.f20138B;
                    this.f20144q = list6;
                    String str10 = this.f20139C;
                    this.f20145r = str10;
                    long j6 = this.f20153z;
                    this.f20147t = j6;
                    this.f20150w = (byte) 1;
                    if (xf5Var.mo11012f(this) != ap1Var) {
                        list = list6;
                        str2 = str10;
                        wo6Var = wo6Var6;
                        vf5Var3 = xf5Var;
                        ul6Var = ul6Var5;
                        j = j6;
                        try {
                            zM11647b = wo6Var.m11647b();
                            sk5Var = sk5.f32500i;
                            if (zM11647b || str == null || !wo6Var.m11638Q(j, str) || !((l = ul6Var.f35866d) == null || l.longValue() == j)) {
                                obj3 = null;
                                nq7Var = new nq7(new kr6(sk5Var, null, list, false));
                            } else {
                                if (!nl8.m7654p0(str2) && z14.m12812k(ul6Var.f35863a, str2) && wo6.m11618W(ul6Var)) {
                                    if (list == null || !list.isEmpty()) {
                                        Iterator it4 = list.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                qr6 qr6Var = (qr6) it4.next();
                                                String str11 = qr6Var.f29263b;
                                                String str12 = qr6Var.f29262a;
                                                String str13 = qr6Var.f29264c;
                                                if (!wo6.m11619X(str11) || ((str13 != null && (!wo6.m11619X(str13))) || !r00.m9108q0(new String[]{"move", "remove"}).contains(str12) || (z14.m12812k(str12, "remove") && str13 != null))) {
                                                }
                                            }
                                        }
                                    }
                                    String str14 = wo6Var.f39072t;
                                    if (str14 == null) {
                                        nq7Var = new nq7(new kr6(sk5Var, null, list, false));
                                    } else {
                                        long j7 = wo6Var.f39073u;
                                        en6 en6Var2 = (en6) wo6Var.f39065m.get(str2);
                                        if (en6Var2 != null) {
                                            this.f20140m = vf5Var3;
                                            this.f20141n = wo6Var;
                                            this.f20142o = ul6Var;
                                            this.f20143p = list;
                                            this.f20144q = str2;
                                            this.f20145r = str14;
                                            this.f20146s = en6Var2;
                                            this.f20147t = j7;
                                            this.f20150w = (byte) 2;
                                            wo6 wo6Var7 = wo6Var;
                                            str5 = str14;
                                            String str15 = str2;
                                            en6Var = en6Var2;
                                            objM11632F = wo6Var7.m11632F(str15, en6Var, str5, j7, this);
                                            if (objM11632F != ap1Var) {
                                                ul6 ul6Var6 = ul6Var;
                                                wo6Var3 = wo6Var7;
                                                str6 = str15;
                                                j3 = j7;
                                                list2 = list;
                                                ul6Var2 = ul6Var6;
                                                qq7Var = (qq7) objM11632F;
                                                if (!(qq7Var instanceof nq7)) {
                                                    if (qq7Var instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    if (z14.m12812k(en6Var.f8030a, ul6Var2) || !en6Var.f8031b.equals(list2)) {
                                                        str4 = str5;
                                                        j2 = j3;
                                                        str3 = str6;
                                                        wo6Var2 = wo6Var3;
                                                        ul6Var = ul6Var2;
                                                        list = list2;
                                                        list3 = (List) wo6Var2.f39066n.get(str3);
                                                        if (list3 != null || list3.isEmpty()) {
                                                            z = false;
                                                        } else {
                                                            Iterator it5 = list3.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    bn6 bn6Var = (bn6) it5.next();
                                                                    if (z14.m12812k(bn6Var.f2970a, ul6Var) && bn6Var.f2971b.equals(list)) {
                                                                        z = true;
                                                                    }
                                                                } else {
                                                                    z = false;
                                                                }
                                                            }
                                                        }
                                                        if (z) {
                                                            this.f20140m = vf5Var3;
                                                            this.f20141n = wo6Var2;
                                                            this.f20142o = str3;
                                                            this.f20143p = null;
                                                            this.f20144q = null;
                                                            this.f20145r = null;
                                                            this.f20146s = null;
                                                            this.f20148u = z;
                                                            this.f20147t = j2;
                                                            this.f20150w = (byte) 3;
                                                            objM11654j = wo6Var2.m11654j(str3, this);
                                                            if (objM11654j != ap1Var) {
                                                                String str16 = str3;
                                                                wo6Var5 = wo6Var2;
                                                                str9 = str16;
                                                                qq7Var2 = (qq7) objM11654j;
                                                                if (qq7Var2 instanceof pq7) {
                                                                    nq7Var = qq7Var2;
                                                                } else {
                                                                    if (qq7Var2 instanceof nq7) {
                                                                        throw new sf1();
                                                                    }
                                                                    nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var2).f24238a, (ul6) wo6Var5.f39064l.get(str9), wn2.f38991i, false));
                                                                }
                                                            }
                                                        } else {
                                                            this.f20140m = vf5Var3;
                                                            this.f20141n = wo6Var2;
                                                            this.f20142o = ul6Var;
                                                            this.f20143p = list;
                                                            this.f20144q = str3;
                                                            this.f20145r = str4;
                                                            this.f20146s = null;
                                                            this.f20148u = z;
                                                            this.f20147t = j2;
                                                            this.f20150w = (byte) 4;
                                                            j4 = j2;
                                                            objM11622e = wo6.m11622e(wo6Var2, str3, false, null, this, 12);
                                                            if (objM11622e != ap1Var) {
                                                                str7 = str3;
                                                                str8 = str4;
                                                                z2 = z;
                                                                wo6Var4 = wo6Var2;
                                                                j5 = j4;
                                                                qq7Var3 = (qq7) objM11622e;
                                                                if (qq7Var3 instanceof pq7) {
                                                                    jk4 jk4Var = ((an6) ((pq7) qq7Var3).f27693a).f1108a;
                                                                    Set setM9108q0 = r00.m9108q0(new lk4[]{lk4.f19989j, lk4.f19990k});
                                                                    lk4 lk4Var = jk4Var.f16365o;
                                                                    gk4Var = jk4Var.f16366p;
                                                                    zContains = setM9108q0.contains(lk4Var);
                                                                    i = !zContains ? 1 : 0;
                                                                    if (zContains) {
                                                                        if (list != null || !list.isEmpty()) {
                                                                            it = list.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    it2 = it;
                                                                                    if (!z14.m12812k(((qr6) it.next()).f29262a, "move")) {
                                                                                        it = it2;
                                                                                    } else if (gk4Var.f11325c) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (list != null || !list.isEmpty()) {
                                                                            it3 = list.iterator();
                                                                            while (true) {
                                                                                if (it3.hasNext()) {
                                                                                    if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                                        if (gk4Var.f11324b) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        ul6Var3 = (ul6) wo6Var4.f39064l.get(str7);
                                                                        if (ul6Var3 != null) {
                                                                            if (ul6Var3.f35864b < ul6Var.f35864b) {
                                                                                ul6Var3 = null;
                                                                            }
                                                                            if (ul6Var3 != null) {
                                                                                long j8 = j5;
                                                                                String str17 = str8;
                                                                                String str18 = str7;
                                                                                en6 en6Var3 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                                                wo6Var4.f39065m.put(str18, en6Var3);
                                                                                this.f20140m = vf5Var3;
                                                                                this.f20141n = null;
                                                                                this.f20142o = null;
                                                                                this.f20143p = null;
                                                                                this.f20144q = null;
                                                                                this.f20145r = null;
                                                                                this.f20146s = null;
                                                                                this.f20148u = z2;
                                                                                this.f20149v = i;
                                                                                this.f20147t = j8;
                                                                                this.f20150w = (byte) 6;
                                                                                objM11632F2 = wo6Var4.m11632F(str18, en6Var3, str17, j8, this);
                                                                                if (objM11632F2 != ap1Var) {
                                                                                    vf5Var2 = vf5Var3;
                                                                                    try {
                                                                                        nq7Var = (qq7) objM11632F2;
                                                                                        vf5Var3 = vf5Var2;
                                                                                    } catch (Throwable th) {
                                                                                        th = th;
                                                                                        obj2 = null;
                                                                                        vf5Var2.mo11013g(obj2);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        this.f20140m = vf5Var3;
                                                                        this.f20141n = wo6Var4;
                                                                        this.f20142o = ul6Var;
                                                                        this.f20143p = list;
                                                                        this.f20144q = str7;
                                                                        this.f20145r = str8;
                                                                        this.f20146s = null;
                                                                        this.f20148u = z2;
                                                                        this.f20149v = i;
                                                                        this.f20147t = j5;
                                                                        this.f20150w = (byte) 5;
                                                                        objM11654j2 = wo6Var4.m11654j(str7, this);
                                                                        if (objM11654j2 != ap1Var) {
                                                                            list5 = list;
                                                                            ul6Var4 = ul6Var;
                                                                            qq7Var4 = (qq7) objM11654j2;
                                                                            if (qq7Var4 instanceof pq7) {
                                                                                ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                                                                                list = list5;
                                                                                ul6Var = ul6Var4;
                                                                                long j9 = j5;
                                                                                String str19 = str8;
                                                                                String str110 = str7;
                                                                                en6 en6Var4 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                                                wo6Var4.f39065m.put(str110, en6Var4);
                                                                                this.f20140m = vf5Var3;
                                                                                this.f20141n = null;
                                                                                this.f20142o = null;
                                                                                this.f20143p = null;
                                                                                this.f20144q = null;
                                                                                this.f20145r = null;
                                                                                this.f20146s = null;
                                                                                this.f20148u = z2;
                                                                                this.f20149v = i;
                                                                                this.f20147t = j9;
                                                                                this.f20150w = (byte) 6;
                                                                                objM11632F2 = wo6Var4.m11632F(str110, en6Var4, str19, j9, this);
                                                                                if (objM11632F2 != ap1Var) {
                                                                                    vf5Var2 = vf5Var3;
                                                                                    nq7Var = (qq7) objM11632F2;
                                                                                    vf5Var3 = vf5Var2;
                                                                                }
                                                                            } else {
                                                                                if (qq7Var4 instanceof nq7) {
                                                                                    throw new sf1();
                                                                                }
                                                                                nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                                                                            }
                                                                        }
                                                                    }
                                                                    nq7Var = new nq7(new mr6(403, "COLLECTION_ORDER_MANAGED", "Playlist order cannot be edited", null, ul6Var, list));
                                                                } else {
                                                                    list4 = list;
                                                                    if (qq7Var3 instanceof nq7) {
                                                                        throw new sf1();
                                                                    }
                                                                    nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var3).f24238a, ul6Var, list4, false));
                                                                }
                                                                obj3 = null;
                                                            }
                                                        }
                                                    }
                                                }
                                                nq7Var = qq7Var;
                                            }
                                        } else {
                                            wo6Var2 = wo6Var;
                                            str3 = str2;
                                            str4 = str14;
                                            j2 = j7;
                                            list3 = (List) wo6Var2.f39066n.get(str3);
                                            if (list3 != null) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                this.f20140m = vf5Var3;
                                                this.f20141n = wo6Var2;
                                                this.f20142o = str3;
                                                this.f20143p = null;
                                                this.f20144q = null;
                                                this.f20145r = null;
                                                this.f20146s = null;
                                                this.f20148u = z;
                                                this.f20147t = j2;
                                                this.f20150w = (byte) 3;
                                                objM11654j = wo6Var2.m11654j(str3, this);
                                                if (objM11654j != ap1Var) {
                                                    String str111 = str3;
                                                    wo6Var5 = wo6Var2;
                                                    str9 = str111;
                                                    qq7Var2 = (qq7) objM11654j;
                                                    if (qq7Var2 instanceof pq7) {
                                                        nq7Var = qq7Var2;
                                                    } else {
                                                        if (qq7Var2 instanceof nq7) {
                                                            throw new sf1();
                                                        }
                                                        nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var2).f24238a, (ul6) wo6Var5.f39064l.get(str9), wn2.f38991i, false));
                                                    }
                                                }
                                            } else {
                                                this.f20140m = vf5Var3;
                                                this.f20141n = wo6Var2;
                                                this.f20142o = ul6Var;
                                                this.f20143p = list;
                                                this.f20144q = str3;
                                                this.f20145r = str4;
                                                this.f20146s = null;
                                                this.f20148u = z;
                                                this.f20147t = j2;
                                                this.f20150w = (byte) 4;
                                                j4 = j2;
                                                objM11622e = wo6.m11622e(wo6Var2, str3, false, null, this, 12);
                                                if (objM11622e != ap1Var) {
                                                    str7 = str3;
                                                    str8 = str4;
                                                    z2 = z;
                                                    wo6Var4 = wo6Var2;
                                                    j5 = j4;
                                                    qq7Var3 = (qq7) objM11622e;
                                                    if (qq7Var3 instanceof pq7) {
                                                        jk4 jk4Var2 = ((an6) ((pq7) qq7Var3).f27693a).f1108a;
                                                        Set setM9108q1 = r00.m9108q0(new lk4[]{lk4.f19989j, lk4.f19990k});
                                                        lk4 lk4Var2 = jk4Var2.f16365o;
                                                        gk4Var = jk4Var2.f16366p;
                                                        zContains = setM9108q1.contains(lk4Var2);
                                                        i = !zContains ? 1 : 0;
                                                        if (zContains) {
                                                            if (list != null) {
                                                                it = list.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        it2 = it;
                                                                        if (!z14.m12812k(((qr6) it.next()).f29262a, "move")) {
                                                                            it = it2;
                                                                        } else if (gk4Var.f11325c) {
                                                                        }
                                                                    }
                                                                    if (list != null) {
                                                                        it3 = list.iterator();
                                                                        while (true) {
                                                                            if (it3.hasNext()) {
                                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                                    if (gk4Var.f11324b) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it3 = list.iterator();
                                                                        while (true) {
                                                                            if (it3.hasNext()) {
                                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                                    if (gk4Var.f11324b) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    ul6Var3 = (ul6) wo6Var4.f39064l.get(str7);
                                                                    if (ul6Var3 != null) {
                                                                        if (ul6Var3.f35864b < ul6Var.f35864b) {
                                                                            ul6Var3 = null;
                                                                        }
                                                                        if (ul6Var3 != null) {
                                                                            long j10 = j5;
                                                                            String str112 = str8;
                                                                            String str113 = str7;
                                                                            en6 en6Var5 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                                            wo6Var4.f39065m.put(str113, en6Var5);
                                                                            this.f20140m = vf5Var3;
                                                                            this.f20141n = null;
                                                                            this.f20142o = null;
                                                                            this.f20143p = null;
                                                                            this.f20144q = null;
                                                                            this.f20145r = null;
                                                                            this.f20146s = null;
                                                                            this.f20148u = z2;
                                                                            this.f20149v = i;
                                                                            this.f20147t = j10;
                                                                            this.f20150w = (byte) 6;
                                                                            objM11632F2 = wo6Var4.m11632F(str113, en6Var5, str112, j10, this);
                                                                            if (objM11632F2 != ap1Var) {
                                                                                vf5Var2 = vf5Var3;
                                                                                nq7Var = (qq7) objM11632F2;
                                                                                vf5Var3 = vf5Var2;
                                                                            }
                                                                        }
                                                                    }
                                                                    this.f20140m = vf5Var3;
                                                                    this.f20141n = wo6Var4;
                                                                    this.f20142o = ul6Var;
                                                                    this.f20143p = list;
                                                                    this.f20144q = str7;
                                                                    this.f20145r = str8;
                                                                    this.f20146s = null;
                                                                    this.f20148u = z2;
                                                                    this.f20149v = i;
                                                                    this.f20147t = j5;
                                                                    this.f20150w = (byte) 5;
                                                                    objM11654j2 = wo6Var4.m11654j(str7, this);
                                                                    if (objM11654j2 != ap1Var) {
                                                                        list5 = list;
                                                                        ul6Var4 = ul6Var;
                                                                        qq7Var4 = (qq7) objM11654j2;
                                                                        if (qq7Var4 instanceof pq7) {
                                                                            ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                                                                            list = list5;
                                                                            ul6Var = ul6Var4;
                                                                            long j11 = j5;
                                                                            String str114 = str8;
                                                                            String str115 = str7;
                                                                            en6 en6Var6 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                                            wo6Var4.f39065m.put(str115, en6Var6);
                                                                            this.f20140m = vf5Var3;
                                                                            this.f20141n = null;
                                                                            this.f20142o = null;
                                                                            this.f20143p = null;
                                                                            this.f20144q = null;
                                                                            this.f20145r = null;
                                                                            this.f20146s = null;
                                                                            this.f20148u = z2;
                                                                            this.f20149v = i;
                                                                            this.f20147t = j11;
                                                                            this.f20150w = (byte) 6;
                                                                            objM11632F2 = wo6Var4.m11632F(str115, en6Var6, str114, j11, this);
                                                                            if (objM11632F2 != ap1Var) {
                                                                                vf5Var2 = vf5Var3;
                                                                                nq7Var = (qq7) objM11632F2;
                                                                                vf5Var3 = vf5Var2;
                                                                            }
                                                                        } else {
                                                                            if (qq7Var4 instanceof nq7) {
                                                                                throw new sf1();
                                                                            }
                                                                            nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                it = list.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        it2 = it;
                                                                        if (!z14.m12812k(((qr6) it.next()).f29262a, "move")) {
                                                                            it = it2;
                                                                        } else if (gk4Var.f11325c) {
                                                                        }
                                                                    }
                                                                    if (list != null) {
                                                                        it3 = list.iterator();
                                                                        while (true) {
                                                                            if (it3.hasNext()) {
                                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                                    if (gk4Var.f11324b) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it3 = list.iterator();
                                                                        while (true) {
                                                                            if (it3.hasNext()) {
                                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                                    if (gk4Var.f11324b) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    ul6Var3 = (ul6) wo6Var4.f39064l.get(str7);
                                                                    if (ul6Var3 != null) {
                                                                        if (ul6Var3.f35864b < ul6Var.f35864b) {
                                                                            ul6Var3 = null;
                                                                        }
                                                                        if (ul6Var3 != null) {
                                                                            long j12 = j5;
                                                                            String str116 = str8;
                                                                            String str117 = str7;
                                                                            en6 en6Var7 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                                            wo6Var4.f39065m.put(str117, en6Var7);
                                                                            this.f20140m = vf5Var3;
                                                                            this.f20141n = null;
                                                                            this.f20142o = null;
                                                                            this.f20143p = null;
                                                                            this.f20144q = null;
                                                                            this.f20145r = null;
                                                                            this.f20146s = null;
                                                                            this.f20148u = z2;
                                                                            this.f20149v = i;
                                                                            this.f20147t = j12;
                                                                            this.f20150w = (byte) 6;
                                                                            objM11632F2 = wo6Var4.m11632F(str117, en6Var7, str116, j12, this);
                                                                            if (objM11632F2 != ap1Var) {
                                                                                vf5Var2 = vf5Var3;
                                                                                nq7Var = (qq7) objM11632F2;
                                                                                vf5Var3 = vf5Var2;
                                                                            }
                                                                        }
                                                                    }
                                                                    this.f20140m = vf5Var3;
                                                                    this.f20141n = wo6Var4;
                                                                    this.f20142o = ul6Var;
                                                                    this.f20143p = list;
                                                                    this.f20144q = str7;
                                                                    this.f20145r = str8;
                                                                    this.f20146s = null;
                                                                    this.f20148u = z2;
                                                                    this.f20149v = i;
                                                                    this.f20147t = j5;
                                                                    this.f20150w = (byte) 5;
                                                                    objM11654j2 = wo6Var4.m11654j(str7, this);
                                                                    if (objM11654j2 != ap1Var) {
                                                                        list5 = list;
                                                                        ul6Var4 = ul6Var;
                                                                        qq7Var4 = (qq7) objM11654j2;
                                                                        if (qq7Var4 instanceof pq7) {
                                                                            ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                                                                            list = list5;
                                                                            ul6Var = ul6Var4;
                                                                            long j13 = j5;
                                                                            String str118 = str8;
                                                                            String str119 = str7;
                                                                            en6 en6Var8 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                                            wo6Var4.f39065m.put(str119, en6Var8);
                                                                            this.f20140m = vf5Var3;
                                                                            this.f20141n = null;
                                                                            this.f20142o = null;
                                                                            this.f20143p = null;
                                                                            this.f20144q = null;
                                                                            this.f20145r = null;
                                                                            this.f20146s = null;
                                                                            this.f20148u = z2;
                                                                            this.f20149v = i;
                                                                            this.f20147t = j13;
                                                                            this.f20150w = (byte) 6;
                                                                            objM11632F2 = wo6Var4.m11632F(str119, en6Var8, str118, j13, this);
                                                                            if (objM11632F2 != ap1Var) {
                                                                                vf5Var2 = vf5Var3;
                                                                                nq7Var = (qq7) objM11632F2;
                                                                                vf5Var3 = vf5Var2;
                                                                            }
                                                                        } else {
                                                                            if (qq7Var4 instanceof nq7) {
                                                                                throw new sf1();
                                                                            }
                                                                            nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        nq7Var = new nq7(new mr6(403, "COLLECTION_ORDER_MANAGED", "Playlist order cannot be edited", null, ul6Var, list));
                                                    } else {
                                                        list4 = list;
                                                        if (qq7Var3 instanceof nq7) {
                                                            throw new sf1();
                                                        }
                                                        nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var3).f24238a, ul6Var, list4, false));
                                                    }
                                                    obj3 = null;
                                                }
                                            }
                                        }
                                    }
                                    obj3 = null;
                                }
                                nq7Var = new nq7(new mr6(400, "INVALID_PLAYLIST_EDIT_REQUEST", "Invalid playlist track edits", null, ul6Var, list));
                                obj3 = null;
                            }
                            vf5Var3.mo11013g(obj3);
                            return nq7Var;
                        } catch (Throwable th2) {
                            th = th2;
                            vf5Var2 = vf5Var3;
                            obj2 = null;
                            vf5Var2.mo11013g(obj2);
                            throw th;
                        }
                    }
                    return ap1Var;
                case 1:
                    j = this.f20147t;
                    str2 = this.f20145r;
                    List list7 = (List) this.f20144q;
                    ul6 ul6Var7 = (ul6) this.f20143p;
                    str = (String) this.f20142o;
                    wo6 wo6Var8 = this.f20141n;
                    vf5Var3 = this.f20140m;
                    yy4.m12769w(obj);
                    list = list7;
                    wo6Var = wo6Var8;
                    ul6Var = ul6Var7;
                    zM11647b = wo6Var.m11647b();
                    sk5Var = sk5.f32500i;
                    if (zM11647b) {
                    }
                    obj3 = null;
                    nq7Var = new nq7(new kr6(sk5Var, null, list, false));
                    vf5Var3.mo11013g(obj3);
                    return nq7Var;
                case 2:
                    j3 = this.f20147t;
                    en6Var = this.f20146s;
                    str5 = this.f20145r;
                    str6 = (String) this.f20144q;
                    list2 = (List) this.f20143p;
                    ul6Var2 = (ul6) this.f20142o;
                    wo6 wo6Var9 = this.f20141n;
                    vf5 vf5Var4 = this.f20140m;
                    try {
                        yy4.m12769w(obj);
                        wo6Var3 = wo6Var9;
                        vf5Var3 = vf5Var4;
                        objM11632F = obj;
                        qq7Var = (qq7) objM11632F;
                        if (!(qq7Var instanceof nq7)) {
                            if (qq7Var instanceof pq7) {
                                throw new sf1();
                            }
                            if (z14.m12812k(en6Var.f8030a, ul6Var2)) {
                                break;
                            }
                            str4 = str5;
                            j2 = j3;
                            str3 = str6;
                            wo6Var2 = wo6Var3;
                            ul6Var = ul6Var2;
                            list = list2;
                            list3 = (List) wo6Var2.f39066n.get(str3);
                            if (list3 != null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                this.f20140m = vf5Var3;
                                this.f20141n = wo6Var2;
                                this.f20142o = str3;
                                this.f20143p = null;
                                this.f20144q = null;
                                this.f20145r = null;
                                this.f20146s = null;
                                this.f20148u = z;
                                this.f20147t = j2;
                                this.f20150w = (byte) 3;
                                objM11654j = wo6Var2.m11654j(str3, this);
                                if (objM11654j != ap1Var) {
                                    String str1110 = str3;
                                    wo6Var5 = wo6Var2;
                                    str9 = str1110;
                                    qq7Var2 = (qq7) objM11654j;
                                    if (qq7Var2 instanceof pq7) {
                                        nq7Var = qq7Var2;
                                    } else {
                                        if (qq7Var2 instanceof nq7) {
                                            throw new sf1();
                                        }
                                        nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var2).f24238a, (ul6) wo6Var5.f39064l.get(str9), wn2.f38991i, false));
                                    }
                                    obj3 = null;
                                    vf5Var3.mo11013g(obj3);
                                    return nq7Var;
                                }
                            } else {
                                this.f20140m = vf5Var3;
                                this.f20141n = wo6Var2;
                                this.f20142o = ul6Var;
                                this.f20143p = list;
                                this.f20144q = str3;
                                this.f20145r = str4;
                                this.f20146s = null;
                                this.f20148u = z;
                                this.f20147t = j2;
                                this.f20150w = (byte) 4;
                                j4 = j2;
                                objM11622e = wo6.m11622e(wo6Var2, str3, false, null, this, 12);
                                if (objM11622e != ap1Var) {
                                    str7 = str3;
                                    str8 = str4;
                                    z2 = z;
                                    wo6Var4 = wo6Var2;
                                    j5 = j4;
                                    qq7Var3 = (qq7) objM11622e;
                                    if (qq7Var3 instanceof pq7) {
                                        jk4 jk4Var3 = ((an6) ((pq7) qq7Var3).f27693a).f1108a;
                                        Set setM9108q2 = r00.m9108q0(new lk4[]{lk4.f19989j, lk4.f19990k});
                                        lk4 lk4Var3 = jk4Var3.f16365o;
                                        gk4Var = jk4Var3.f16366p;
                                        zContains = setM9108q2.contains(lk4Var3);
                                        i = !zContains ? 1 : 0;
                                        if (zContains) {
                                            if (list != null) {
                                                it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        it2 = it;
                                                        if (!z14.m12812k(((qr6) it.next()).f29262a, "move")) {
                                                            it = it2;
                                                        } else if (gk4Var.f11325c) {
                                                        }
                                                    }
                                                    if (list != null) {
                                                        it3 = list.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                    if (gk4Var.f11324b) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        it3 = list.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                    if (gk4Var.f11324b) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    ul6Var3 = (ul6) wo6Var4.f39064l.get(str7);
                                                    if (ul6Var3 != null) {
                                                        if (ul6Var3.f35864b < ul6Var.f35864b) {
                                                            ul6Var3 = null;
                                                        }
                                                        if (ul6Var3 != null) {
                                                            long j14 = j5;
                                                            String str1111 = str8;
                                                            String str1112 = str7;
                                                            en6 en6Var9 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                            wo6Var4.f39065m.put(str1112, en6Var9);
                                                            this.f20140m = vf5Var3;
                                                            this.f20141n = null;
                                                            this.f20142o = null;
                                                            this.f20143p = null;
                                                            this.f20144q = null;
                                                            this.f20145r = null;
                                                            this.f20146s = null;
                                                            this.f20148u = z2;
                                                            this.f20149v = i;
                                                            this.f20147t = j14;
                                                            this.f20150w = (byte) 6;
                                                            objM11632F2 = wo6Var4.m11632F(str1112, en6Var9, str1111, j14, this);
                                                            if (objM11632F2 != ap1Var) {
                                                                vf5Var2 = vf5Var3;
                                                                nq7Var = (qq7) objM11632F2;
                                                                vf5Var3 = vf5Var2;
                                                            }
                                                        }
                                                    }
                                                    this.f20140m = vf5Var3;
                                                    this.f20141n = wo6Var4;
                                                    this.f20142o = ul6Var;
                                                    this.f20143p = list;
                                                    this.f20144q = str7;
                                                    this.f20145r = str8;
                                                    this.f20146s = null;
                                                    this.f20148u = z2;
                                                    this.f20149v = i;
                                                    this.f20147t = j5;
                                                    this.f20150w = (byte) 5;
                                                    objM11654j2 = wo6Var4.m11654j(str7, this);
                                                    if (objM11654j2 != ap1Var) {
                                                        list5 = list;
                                                        ul6Var4 = ul6Var;
                                                        qq7Var4 = (qq7) objM11654j2;
                                                        if (qq7Var4 instanceof pq7) {
                                                            ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                                                            list = list5;
                                                            ul6Var = ul6Var4;
                                                            long j15 = j5;
                                                            String str1113 = str8;
                                                            String str1114 = str7;
                                                            en6 en6Var10 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                            wo6Var4.f39065m.put(str1114, en6Var10);
                                                            this.f20140m = vf5Var3;
                                                            this.f20141n = null;
                                                            this.f20142o = null;
                                                            this.f20143p = null;
                                                            this.f20144q = null;
                                                            this.f20145r = null;
                                                            this.f20146s = null;
                                                            this.f20148u = z2;
                                                            this.f20149v = i;
                                                            this.f20147t = j15;
                                                            this.f20150w = (byte) 6;
                                                            objM11632F2 = wo6Var4.m11632F(str1114, en6Var10, str1113, j15, this);
                                                            if (objM11632F2 != ap1Var) {
                                                                vf5Var2 = vf5Var3;
                                                                nq7Var = (qq7) objM11632F2;
                                                                vf5Var3 = vf5Var2;
                                                            }
                                                        } else {
                                                            if (qq7Var4 instanceof nq7) {
                                                                throw new sf1();
                                                            }
                                                            nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        it2 = it;
                                                        if (!z14.m12812k(((qr6) it.next()).f29262a, "move")) {
                                                            it = it2;
                                                        } else if (gk4Var.f11325c) {
                                                        }
                                                    }
                                                    if (list != null) {
                                                        it3 = list.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                    if (gk4Var.f11324b) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        it3 = list.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                                    if (gk4Var.f11324b) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    ul6Var3 = (ul6) wo6Var4.f39064l.get(str7);
                                                    if (ul6Var3 != null) {
                                                        if (ul6Var3.f35864b < ul6Var.f35864b) {
                                                            ul6Var3 = null;
                                                        }
                                                        if (ul6Var3 != null) {
                                                            long j16 = j5;
                                                            String str1115 = str8;
                                                            String str1116 = str7;
                                                            en6 en6Var11 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                            wo6Var4.f39065m.put(str1116, en6Var11);
                                                            this.f20140m = vf5Var3;
                                                            this.f20141n = null;
                                                            this.f20142o = null;
                                                            this.f20143p = null;
                                                            this.f20144q = null;
                                                            this.f20145r = null;
                                                            this.f20146s = null;
                                                            this.f20148u = z2;
                                                            this.f20149v = i;
                                                            this.f20147t = j16;
                                                            this.f20150w = (byte) 6;
                                                            objM11632F2 = wo6Var4.m11632F(str1116, en6Var11, str1115, j16, this);
                                                            if (objM11632F2 != ap1Var) {
                                                                vf5Var2 = vf5Var3;
                                                                nq7Var = (qq7) objM11632F2;
                                                                vf5Var3 = vf5Var2;
                                                            }
                                                        }
                                                    }
                                                    this.f20140m = vf5Var3;
                                                    this.f20141n = wo6Var4;
                                                    this.f20142o = ul6Var;
                                                    this.f20143p = list;
                                                    this.f20144q = str7;
                                                    this.f20145r = str8;
                                                    this.f20146s = null;
                                                    this.f20148u = z2;
                                                    this.f20149v = i;
                                                    this.f20147t = j5;
                                                    this.f20150w = (byte) 5;
                                                    objM11654j2 = wo6Var4.m11654j(str7, this);
                                                    if (objM11654j2 != ap1Var) {
                                                        list5 = list;
                                                        ul6Var4 = ul6Var;
                                                        qq7Var4 = (qq7) objM11654j2;
                                                        if (qq7Var4 instanceof pq7) {
                                                            ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                                                            list = list5;
                                                            ul6Var = ul6Var4;
                                                            long j17 = j5;
                                                            String str1117 = str8;
                                                            String str1118 = str7;
                                                            en6 en6Var12 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                                            wo6Var4.f39065m.put(str1118, en6Var12);
                                                            this.f20140m = vf5Var3;
                                                            this.f20141n = null;
                                                            this.f20142o = null;
                                                            this.f20143p = null;
                                                            this.f20144q = null;
                                                            this.f20145r = null;
                                                            this.f20146s = null;
                                                            this.f20148u = z2;
                                                            this.f20149v = i;
                                                            this.f20147t = j17;
                                                            this.f20150w = (byte) 6;
                                                            objM11632F2 = wo6Var4.m11632F(str1118, en6Var12, str1117, j17, this);
                                                            if (objM11632F2 != ap1Var) {
                                                                vf5Var2 = vf5Var3;
                                                                nq7Var = (qq7) objM11632F2;
                                                                vf5Var3 = vf5Var2;
                                                            }
                                                        } else {
                                                            if (qq7Var4 instanceof nq7) {
                                                                throw new sf1();
                                                            }
                                                            nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        nq7Var = new nq7(new mr6(403, "COLLECTION_ORDER_MANAGED", "Playlist order cannot be edited", null, ul6Var, list));
                                    } else {
                                        list4 = list;
                                        if (qq7Var3 instanceof nq7) {
                                            throw new sf1();
                                        }
                                        nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var3).f24238a, ul6Var, list4, false));
                                    }
                                    obj3 = null;
                                    vf5Var3.mo11013g(obj3);
                                    return nq7Var;
                                }
                            }
                            return ap1Var;
                        }
                        nq7Var = qq7Var;
                        obj3 = null;
                        vf5Var3.mo11013g(obj3);
                        return nq7Var;
                    } catch (Throwable th3) {
                        th = th3;
                        obj2 = null;
                        vf5Var2 = vf5Var4;
                        vf5Var2.mo11013g(obj2);
                        throw th;
                    }
                case 3:
                    str9 = (String) this.f20142o;
                    wo6Var5 = this.f20141n;
                    vf5 vf5Var5 = this.f20140m;
                    try {
                        yy4.m12769w(obj);
                        vf5Var3 = vf5Var5;
                        objM11654j = obj;
                        qq7Var2 = (qq7) objM11654j;
                        if (qq7Var2 instanceof pq7) {
                            nq7Var = qq7Var2;
                        } else {
                            if (qq7Var2 instanceof nq7) {
                                throw new sf1();
                            }
                            nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var2).f24238a, (ul6) wo6Var5.f39064l.get(str9), wn2.f38991i, false));
                        }
                        obj3 = null;
                        vf5Var3.mo11013g(obj3);
                        return nq7Var;
                    } catch (Throwable th4) {
                        th = th4;
                        vf5Var2 = vf5Var5;
                        obj2 = null;
                        vf5Var2.mo11013g(obj2);
                        throw th;
                    }
                case 4:
                    j5 = this.f20147t;
                    boolean z3 = this.f20148u;
                    String str20 = this.f20145r;
                    String str21 = (String) this.f20144q;
                    List list8 = (List) this.f20143p;
                    ul6 ul6Var8 = (ul6) this.f20142o;
                    wo6 wo6Var10 = this.f20141n;
                    vf5Var3 = this.f20140m;
                    yy4.m12769w(obj);
                    ul6Var = ul6Var8;
                    wo6Var4 = wo6Var10;
                    list = list8;
                    str7 = str21;
                    str8 = str20;
                    z2 = z3;
                    objM11622e = obj;
                    qq7Var3 = (qq7) objM11622e;
                    if (qq7Var3 instanceof pq7) {
                        jk4 jk4Var4 = ((an6) ((pq7) qq7Var3).f27693a).f1108a;
                        Set setM9108q3 = r00.m9108q0(new lk4[]{lk4.f19989j, lk4.f19990k});
                        lk4 lk4Var4 = jk4Var4.f16365o;
                        gk4Var = jk4Var4.f16366p;
                        zContains = setM9108q3.contains(lk4Var4);
                        i = !zContains ? 1 : 0;
                        if (zContains) {
                            if (list != null) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        it2 = it;
                                        if (!z14.m12812k(((qr6) it.next()).f29262a, "move")) {
                                            it = it2;
                                        } else if (gk4Var.f11325c) {
                                        }
                                    }
                                    if (list != null) {
                                        it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                    if (gk4Var.f11324b) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                    if (gk4Var.f11324b) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    ul6Var3 = (ul6) wo6Var4.f39064l.get(str7);
                                    if (ul6Var3 != null) {
                                        if (ul6Var3.f35864b < ul6Var.f35864b) {
                                            ul6Var3 = null;
                                        }
                                        if (ul6Var3 != null) {
                                            long j18 = j5;
                                            String str1119 = str8;
                                            String str11110 = str7;
                                            en6 en6Var13 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                            wo6Var4.f39065m.put(str11110, en6Var13);
                                            this.f20140m = vf5Var3;
                                            this.f20141n = null;
                                            this.f20142o = null;
                                            this.f20143p = null;
                                            this.f20144q = null;
                                            this.f20145r = null;
                                            this.f20146s = null;
                                            this.f20148u = z2;
                                            this.f20149v = i;
                                            this.f20147t = j18;
                                            this.f20150w = (byte) 6;
                                            objM11632F2 = wo6Var4.m11632F(str11110, en6Var13, str1119, j18, this);
                                            if (objM11632F2 != ap1Var) {
                                                vf5Var2 = vf5Var3;
                                                nq7Var = (qq7) objM11632F2;
                                                vf5Var3 = vf5Var2;
                                            }
                                        }
                                        return ap1Var;
                                    }
                                    this.f20140m = vf5Var3;
                                    this.f20141n = wo6Var4;
                                    this.f20142o = ul6Var;
                                    this.f20143p = list;
                                    this.f20144q = str7;
                                    this.f20145r = str8;
                                    this.f20146s = null;
                                    this.f20148u = z2;
                                    this.f20149v = i;
                                    this.f20147t = j5;
                                    this.f20150w = (byte) 5;
                                    objM11654j2 = wo6Var4.m11654j(str7, this);
                                    if (objM11654j2 != ap1Var) {
                                        list5 = list;
                                        ul6Var4 = ul6Var;
                                        qq7Var4 = (qq7) objM11654j2;
                                        if (qq7Var4 instanceof pq7) {
                                            ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                                            list = list5;
                                            ul6Var = ul6Var4;
                                            long j19 = j5;
                                            String str11111 = str8;
                                            String str11112 = str7;
                                            en6 en6Var14 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                            wo6Var4.f39065m.put(str11112, en6Var14);
                                            this.f20140m = vf5Var3;
                                            this.f20141n = null;
                                            this.f20142o = null;
                                            this.f20143p = null;
                                            this.f20144q = null;
                                            this.f20145r = null;
                                            this.f20146s = null;
                                            this.f20148u = z2;
                                            this.f20149v = i;
                                            this.f20147t = j19;
                                            this.f20150w = (byte) 6;
                                            objM11632F2 = wo6Var4.m11632F(str11112, en6Var14, str11111, j19, this);
                                            if (objM11632F2 != ap1Var) {
                                                vf5Var2 = vf5Var3;
                                                nq7Var = (qq7) objM11632F2;
                                                vf5Var3 = vf5Var2;
                                            }
                                        } else {
                                            if (qq7Var4 instanceof nq7) {
                                                throw new sf1();
                                            }
                                            nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                                        }
                                    }
                                    return ap1Var;
                                }
                            }
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    it2 = it;
                                    if (!z14.m12812k(((qr6) it.next()).f29262a, "move")) {
                                        it = it2;
                                    } else if (gk4Var.f11325c) {
                                    }
                                }
                                if (list != null) {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                if (gk4Var.f11324b) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it3 = list.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (z14.m12812k(((qr6) it3.next()).f29262a, "remove")) {
                                                if (gk4Var.f11324b) {
                                                }
                                            }
                                        }
                                    }
                                }
                                ul6Var3 = (ul6) wo6Var4.f39064l.get(str7);
                                if (ul6Var3 != null) {
                                    if (ul6Var3.f35864b < ul6Var.f35864b) {
                                        ul6Var3 = null;
                                    }
                                    if (ul6Var3 != null) {
                                        long j110 = j5;
                                        String str11113 = str8;
                                        String str11114 = str7;
                                        en6 en6Var15 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                        wo6Var4.f39065m.put(str11114, en6Var15);
                                        this.f20140m = vf5Var3;
                                        this.f20141n = null;
                                        this.f20142o = null;
                                        this.f20143p = null;
                                        this.f20144q = null;
                                        this.f20145r = null;
                                        this.f20146s = null;
                                        this.f20148u = z2;
                                        this.f20149v = i;
                                        this.f20147t = j110;
                                        this.f20150w = (byte) 6;
                                        objM11632F2 = wo6Var4.m11632F(str11114, en6Var15, str11113, j110, this);
                                        if (objM11632F2 != ap1Var) {
                                            vf5Var2 = vf5Var3;
                                            nq7Var = (qq7) objM11632F2;
                                            vf5Var3 = vf5Var2;
                                        }
                                    }
                                    return ap1Var;
                                }
                                this.f20140m = vf5Var3;
                                this.f20141n = wo6Var4;
                                this.f20142o = ul6Var;
                                this.f20143p = list;
                                this.f20144q = str7;
                                this.f20145r = str8;
                                this.f20146s = null;
                                this.f20148u = z2;
                                this.f20149v = i;
                                this.f20147t = j5;
                                this.f20150w = (byte) 5;
                                objM11654j2 = wo6Var4.m11654j(str7, this);
                                if (objM11654j2 != ap1Var) {
                                    list5 = list;
                                    ul6Var4 = ul6Var;
                                    qq7Var4 = (qq7) objM11654j2;
                                    if (qq7Var4 instanceof pq7) {
                                        ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                                        list = list5;
                                        ul6Var = ul6Var4;
                                        long j111 = j5;
                                        String str11115 = str8;
                                        String str11116 = str7;
                                        en6 en6Var16 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                                        wo6Var4.f39065m.put(str11116, en6Var16);
                                        this.f20140m = vf5Var3;
                                        this.f20141n = null;
                                        this.f20142o = null;
                                        this.f20143p = null;
                                        this.f20144q = null;
                                        this.f20145r = null;
                                        this.f20146s = null;
                                        this.f20148u = z2;
                                        this.f20149v = i;
                                        this.f20147t = j111;
                                        this.f20150w = (byte) 6;
                                        objM11632F2 = wo6Var4.m11632F(str11116, en6Var16, str11115, j111, this);
                                        if (objM11632F2 != ap1Var) {
                                            vf5Var2 = vf5Var3;
                                            nq7Var = (qq7) objM11632F2;
                                            vf5Var3 = vf5Var2;
                                        }
                                    } else {
                                        if (qq7Var4 instanceof nq7) {
                                            throw new sf1();
                                        }
                                        nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                                    }
                                }
                                return ap1Var;
                            }
                        }
                        nq7Var = new nq7(new mr6(403, "COLLECTION_ORDER_MANAGED", "Playlist order cannot be edited", null, ul6Var, list));
                    } else {
                        list4 = list;
                        if (qq7Var3 instanceof nq7) {
                            throw new sf1();
                        }
                        nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var3).f24238a, ul6Var, list4, false));
                    }
                    obj3 = null;
                    vf5Var3.mo11013g(obj3);
                    return nq7Var;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    j5 = this.f20147t;
                    int i2 = this.f20149v;
                    z2 = this.f20148u;
                    str8 = this.f20145r;
                    str7 = (String) this.f20144q;
                    list5 = (List) this.f20143p;
                    ul6Var4 = (ul6) this.f20142o;
                    wo6Var4 = this.f20141n;
                    vf5 vf5Var6 = this.f20140m;
                    try {
                        yy4.m12769w(obj);
                        i = i2;
                        vf5Var3 = vf5Var6;
                        objM11654j2 = obj;
                        qq7Var4 = (qq7) objM11654j2;
                        if (qq7Var4 instanceof pq7) {
                            ul6Var3 = (ul6) ((pq7) qq7Var4).f27693a;
                            list = list5;
                            ul6Var = ul6Var4;
                            long j112 = j5;
                            String str11117 = str8;
                            String str11118 = str7;
                            en6 en6Var17 = new en6(ul6Var, xb1.m12040T0(list), ul6Var3, xb1.m12040T0(list));
                            wo6Var4.f39065m.put(str11118, en6Var17);
                            this.f20140m = vf5Var3;
                            this.f20141n = null;
                            this.f20142o = null;
                            this.f20143p = null;
                            this.f20144q = null;
                            this.f20145r = null;
                            this.f20146s = null;
                            this.f20148u = z2;
                            this.f20149v = i;
                            this.f20147t = j112;
                            this.f20150w = (byte) 6;
                            objM11632F2 = wo6Var4.m11632F(str11118, en6Var17, str11117, j112, this);
                            if (objM11632F2 != ap1Var) {
                                vf5Var2 = vf5Var3;
                                nq7Var = (qq7) objM11632F2;
                                vf5Var3 = vf5Var2;
                            }
                            return ap1Var;
                        }
                        if (qq7Var4 instanceof nq7) {
                            throw new sf1();
                        }
                        nq7Var = new nq7(new kr6((uk5) ((nq7) qq7Var4).f24238a, ul6Var4, list5, false));
                        obj3 = null;
                        vf5Var3.mo11013g(obj3);
                        return nq7Var;
                    } catch (Throwable th5) {
                        th = th5;
                        obj2 = null;
                        vf5Var2 = vf5Var6;
                        vf5Var2.mo11013g(obj2);
                        throw th;
                    }
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    vf5Var2 = this.f20140m;
                    try {
                        yy4.m12769w(obj);
                        objM11632F2 = obj;
                        nq7Var = (qq7) objM11632F2;
                        vf5Var3 = vf5Var2;
                        obj3 = null;
                        vf5Var3.mo11013g(obj3);
                        return nq7Var;
                    } catch (Throwable th6) {
                        th = th6;
                        obj2 = null;
                        vf5Var2.mo11013g(obj2);
                        throw th;
                    }
                default:
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th7) {
            th = th7;
            obj2 = null;
            vf5Var2 = vf5Var;
        }
    }
}
