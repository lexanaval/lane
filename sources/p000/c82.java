package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c82 {

    /* JADX INFO: renamed from: A */
    public Long f3835A;

    /* JADX INFO: renamed from: B */
    public l62 f3836B;

    /* JADX INFO: renamed from: C */
    public final LinkedHashMap f3837C;

    /* JADX INFO: renamed from: D */
    public final LinkedHashSet f3838D;

    /* JADX INFO: renamed from: E */
    public long f3839E;

    /* JADX INFO: renamed from: F */
    public int f3840F;

    /* JADX INFO: renamed from: G */
    public long f3841G;

    /* JADX INFO: renamed from: H */
    public int f3842H;

    /* JADX INFO: renamed from: I */
    public final mg8 f3843I;

    /* JADX INFO: renamed from: J */
    public final mg8 f3844J;

    /* JADX INFO: renamed from: a */
    public final z44 f3845a;

    /* JADX INFO: renamed from: b */
    public final in3 f3846b;

    /* JADX INFO: renamed from: c */
    public final e60 f3847c;

    /* JADX INFO: renamed from: d */
    public final C0649rg f3848d;

    /* JADX INFO: renamed from: e */
    public final C0083c6 f3849e;

    /* JADX INFO: renamed from: f */
    public final w73 f3850f;

    /* JADX INFO: renamed from: g */
    public final w73 f3851g;

    /* JADX INFO: renamed from: h */
    public final f22 f3852h;

    /* JADX INFO: renamed from: i */
    public final f11 f3853i;

    /* JADX INFO: renamed from: j */
    public final xf5 f3854j;

    /* JADX INFO: renamed from: k */
    public final xf5 f3855k;

    /* JADX INFO: renamed from: l */
    public final xf5 f3856l;

    /* JADX INFO: renamed from: m */
    public final mg8 f3857m;

    /* JADX INFO: renamed from: n */
    public final mg8 f3858n;

    /* JADX INFO: renamed from: o */
    public long f3859o;

    /* JADX INFO: renamed from: p */
    public final l54 f3860p;

    /* JADX INFO: renamed from: q */
    public final mg8 f3861q;

    /* JADX INFO: renamed from: r */
    public final mg8 f3862r;

    /* JADX INFO: renamed from: s */
    public final mg8 f3863s;

    /* JADX INFO: renamed from: t */
    public xf8 f3864t;

    /* JADX INFO: renamed from: u */
    public final mg8 f3865u;

    /* JADX INFO: renamed from: v */
    public u62 f3866v;

    /* JADX INFO: renamed from: w */
    public boolean f3867w;

    /* JADX INFO: renamed from: x */
    public List f3868x;

    /* JADX INFO: renamed from: y */
    public long f3869y;

    /* JADX INFO: renamed from: z */
    public long f3870z;

    public c82(z44 z44Var, in3 in3Var, e60 e60Var, C0649rg c0649rg, C0083c6 c0083c6, f22 f22Var) {
        u42 u42Var = new u42((byte) 4);
        u42 u42Var2 = new u42((byte) 5);
        this.f3845a = z44Var;
        this.f3846b = in3Var;
        this.f3847c = e60Var;
        this.f3848d = c0649rg;
        this.f3849e = c0083c6;
        this.f3850f = u42Var;
        this.f3851g = u42Var2;
        this.f3852h = f22Var;
        this.f3853i = fy5.m3814c(512, 6, null);
        this.f3854j = new xf5();
        this.f3855k = new xf5();
        this.f3856l = new xf5();
        mg8 mg8VarM51e = a25.m51e(new h62((u62) null, 3));
        this.f3857m = mg8VarM51e;
        this.f3858n = mg8VarM51e;
        this.f3860p = yb4.m12578h(new xp1((byte) 22));
        this.f3861q = a25.m51e(0L);
        this.f3862r = a25.m51e(0L);
        this.f3863s = a25.m51e(null);
        this.f3865u = a25.m51e(Boolean.FALSE);
        this.f3868x = wn2.f38991i;
        this.f3836B = new l62();
        this.f3837C = new LinkedHashMap();
        this.f3838D = new LinkedHashSet();
        mg8 mg8VarM51e2 = a25.m51e(new d82());
        this.f3843I = mg8VarM51e2;
        this.f3844J = mg8VarM51e2;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ boolean m1600i(c82 c82Var) {
        return c82Var.m1609h((u62) c82Var.f3847c.mo240b());
    }

    /* JADX INFO: renamed from: z */
    public static boolean m1601z(String str) {
        int length;
        if (str != null && 1 <= (length = str.length()) && length < 41 && !nl8.m7641c0(str, "bearer", true)) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || nl8.m7642d0(" ._()+,-", cCharAt)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ec A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0216  */
    /* JADX WARN: Code duplicated, block: B:115:0x0235 A[Catch: all -> 0x02fe, LOOP:8: B:113:0x022d->B:115:0x0235, LOOP_END, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x025d A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x026d A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0288 A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02bf A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02c8 A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02cf A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x00fa A[EDGE_INSN: B:164:0x00fa->B:50:0x00fa BREAK  A[LOOP:0: B:43:0x00d6->B:166:0x00d6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x022b A[EDGE_INSN: B:196:0x022b->B:112:0x022b BREAK  A[LOOP:7: B:94:0x01d2->B:111:0x0217], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x02de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[LOOP:11: B:133:0x02cd->B:210:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00de A[Catch: all -> 0x019d, TRY_ENTER, TryCatch #3 {all -> 0x019d, blocks: (B:21:0x004b, B:46:0x00de, B:48:0x00f6, B:55:0x010c, B:57:0x0119, B:62:0x0129, B:64:0x0135, B:69:0x014a, B:71:0x0157, B:76:0x0167, B:78:0x0177, B:83:0x018f), top: B:160:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x02fe, TRY_LEAVE, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010c A[Catch: all -> 0x019d, TRY_ENTER, TryCatch #3 {all -> 0x019d, blocks: (B:21:0x004b, B:46:0x00de, B:48:0x00f6, B:55:0x010c, B:57:0x0119, B:62:0x0129, B:64:0x0135, B:69:0x014a, B:71:0x0157, B:76:0x0167, B:78:0x0177, B:83:0x018f), top: B:160:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0129 A[Catch: all -> 0x019d, TRY_ENTER, TryCatch #3 {all -> 0x019d, blocks: (B:21:0x004b, B:46:0x00de, B:48:0x00f6, B:55:0x010c, B:57:0x0119, B:62:0x0129, B:64:0x0135, B:69:0x014a, B:71:0x0157, B:76:0x0167, B:78:0x0177, B:83:0x018f), top: B:160:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x014a A[Catch: all -> 0x019d, TRY_ENTER, TryCatch #3 {all -> 0x019d, blocks: (B:21:0x004b, B:46:0x00de, B:48:0x00f6, B:55:0x010c, B:57:0x0119, B:62:0x0129, B:64:0x0135, B:69:0x014a, B:71:0x0157, B:76:0x0167, B:78:0x0177, B:83:0x018f), top: B:160:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0167 A[Catch: all -> 0x019d, TRY_ENTER, TryCatch #3 {all -> 0x019d, blocks: (B:21:0x004b, B:46:0x00de, B:48:0x00f6, B:55:0x010c, B:57:0x0119, B:62:0x0129, B:64:0x0135, B:69:0x014a, B:71:0x0157, B:76:0x0167, B:78:0x0177, B:83:0x018f), top: B:160:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f A[Catch: all -> 0x019d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x019d, blocks: (B:21:0x004b, B:46:0x00de, B:48:0x00f6, B:55:0x010c, B:57:0x0119, B:62:0x0129, B:64:0x0135, B:69:0x014a, B:71:0x0157, B:76:0x0167, B:78:0x0177, B:83:0x018f), top: B:160:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ad A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6 A[Catch: all -> 0x02fe, TRY_ENTER, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01e2 A[Catch: all -> 0x02fe, TryCatch #4 {all -> 0x02fe, blocks: (B:34:0x00a7, B:36:0x00b1, B:38:0x00bf, B:40:0x00c7, B:42:0x00cd, B:43:0x00d6, B:50:0x00fa, B:52:0x0100, B:59:0x011d, B:66:0x0139, B:67:0x0144, B:73:0x015b, B:80:0x017b, B:81:0x0189, B:87:0x01a1, B:89:0x01ad, B:91:0x01be, B:92:0x01c2, B:96:0x01d6, B:98:0x01e2, B:99:0x01e4, B:101:0x01ec, B:102:0x01f5, B:104:0x0206, B:106:0x020c, B:111:0x0217, B:113:0x022d, B:115:0x0235, B:116:0x0246, B:117:0x0257, B:119:0x025d, B:121:0x026d, B:122:0x0274, B:123:0x0278, B:125:0x0288, B:127:0x02a8, B:128:0x02ac, B:130:0x02bf, B:132:0x02c8, B:134:0x02cf, B:136:0x02de, B:29:0x0087, B:31:0x0095), top: B:162:0x0087 }] */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02f6, code lost:
    
        if (m1611k(r2) == r10) goto L138;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1602a(p000.u62 r25, java.util.List r26, long r27, p000.pn1 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c82.m1602a(u62, java.util.List, long, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final String m1603b(String str, u62 u62Var) {
        str.getClass();
        String string = f95.m3330B().toString();
        m1614n(new s62(((Number) this.f3850f.mo240b()).longValue(), 1, 1, 1, string, (String) null, str, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (b72) null, 2096961), u62Var);
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a A[Catch: all -> 0x0093, TryCatch #1 {all -> 0x0093, blocks: (B:21:0x003d, B:29:0x0064, B:31:0x006a, B:33:0x007e), top: B:48:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007e A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:21:0x003d, B:29:0x0064, B:31:0x006a, B:33:0x007e), top: B:48:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m1604c(pn1 pn1Var) throws Throwable {
        m72 m72Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        xf5 xf5Var3;
        u62 u62Var;
        Long l;
        u62 u62Var2;
        if (pn1Var instanceof m72) {
            m72Var = (m72) pn1Var;
            int i = m72Var.f20959p;
            if ((i & Integer.MIN_VALUE) != 0) {
                m72Var.f20959p = i - Integer.MIN_VALUE;
            } else {
                m72Var = new m72(this, pn1Var);
            }
        } else {
            m72Var = new m72(this, pn1Var);
        }
        Object obj = m72Var.f20957n;
        int i2 = m72Var.f20959p;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = this.f3854j;
                m72Var.f20955l = xf5Var;
                m72Var.f20959p = 1;
                if (xf5Var.mo11012f(m72Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    xf5Var3 = m72Var.f20955l;
                    try {
                        yy4.m12769w(obj);
                        u62Var = (u62) obj;
                        l = this.f3835A;
                        if (l != null) {
                            if (((Number) this.f3850f.mo240b()).longValue() >= l.longValue()) {
                                m72Var.f20955l = xf5Var3;
                                m72Var.f20956m = u62Var;
                                m72Var.f20959p = 3;
                                if (m1611k(m72Var) != obj2) {
                                    u62Var2 = u62Var;
                                    xf5Var2 = xf5Var3;
                                }
                                return obj2;
                            }
                        }
                        xf5Var3.mo11013g(null);
                        return u62Var;
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2 = xf5Var3;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                }
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u62Var2 = m72Var.f20956m;
                xf5Var2 = m72Var.f20955l;
                try {
                    yy4.m12769w(obj);
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
                u62Var = u62Var2;
                xf5Var3 = xf5Var2;
                xf5Var3.mo11013g(null);
                return u62Var;
            }
            xf5 xf5Var4 = m72Var.f20955l;
            yy4.m12769w(obj);
            xf5Var = xf5Var4;
            m72Var.f20955l = xf5Var;
            m72Var.f20959p = 2;
            Object objM1621u = m1621u(m72Var);
            if (objM1621u != obj2) {
                xf5Var3 = xf5Var;
                obj = objM1621u;
                u62Var = (u62) obj;
                l = this.f3835A;
                if (l != null) {
                    if (((Number) this.f3850f.mo240b()).longValue() >= l.longValue()) {
                        m72Var.f20955l = xf5Var3;
                        m72Var.f20956m = u62Var;
                        m72Var.f20959p = 3;
                        if (m1611k(m72Var) != obj2) {
                            u62Var2 = u62Var;
                            xf5Var2 = xf5Var3;
                            u62Var = u62Var2;
                            xf5Var3 = xf5Var2;
                        }
                    }
                }
                xf5Var3.mo11013g(null);
                return u62Var;
            }
            return obj2;
        } catch (Throwable th3) {
            th = th3;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m1605d(nn1 nn1Var) {
        n72 n72Var;
        if (nn1Var instanceof n72) {
            n72Var = (n72) nn1Var;
            int i = n72Var.f23382n;
            if ((i & Integer.MIN_VALUE) != 0) {
                n72Var.f23382n = i - Integer.MIN_VALUE;
            } else {
                n72Var = new n72(this, nn1Var);
            }
        } else {
            n72Var = new n72(this, nn1Var);
        }
        Object obj = n72Var.f23380l;
        int i2 = n72Var.f23382n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            u62 u62Var = this.f3866v;
            if (u62Var != null) {
                this.f3838D.add(u62Var.f35179a);
            }
            n72Var.f23382n = 1;
            Object objM1618r = m1618r(n72Var);
            Object obj2 = ap1.f1423i;
            if (objM1618r == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        this.f3868x = wn2.f38991i;
        this.f3869y = 0L;
        this.f3870z = 0L;
        this.f3835A = null;
        this.f3867w = false;
        this.f3859o = ((Number) this.f3861q.getValue()).longValue();
        this.f3837C.clear();
        this.f3841G = 0L;
        this.f3842H = 0;
        this.f3843I.m7181m(null, new d82());
        return dc9.f5870a;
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
    /* JADX INFO: renamed from: e */
    public final h62 m1606e() {
        mg8 mg8Var;
        h62 h62Var;
        h62 h62Var2;
        mg8 mg8Var2;
        Object value;
        do {
            mg8Var = this.f3857m;
            h62Var = (h62) mg8Var.getValue();
            u62 u62Var = (u62) this.f3847c.mo240b();
            if (!z14.m12812k(h62Var.f12235a, u62Var) || h62Var.f12236b <= ((Number) this.f3850f.mo240b()).longValue()) {
                h62Var2 = new h62(u62Var, 2);
                if (h62Var.equals(h62Var2)) {
                }
            }
            return h62Var;
        } while (!mg8Var.m7179k(h62Var, h62Var2));
        do {
            mg8Var2 = this.f3861q;
            value = mg8Var2.getValue();
        } while (!mg8Var2.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        this.f3843I.m7181m(null, new d82());
        return h62Var2;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1607f() {
        return m1600i(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: g */
    public final Object m1608g(pn1 pn1Var) {
        p72 p72Var;
        p34 p34Var;
        ff1 ff1Var;
        if (pn1Var instanceof p72) {
            p72Var = (p72) pn1Var;
            int i = p72Var.f26901p;
            if ((i & Integer.MIN_VALUE) != 0) {
                p72Var.f26901p = i - Integer.MIN_VALUE;
            } else {
                p72Var = new p72(this, pn1Var);
            }
        } else {
            p72Var = new p72(this, pn1Var);
        }
        qo1 qo1Var = p72Var.f27540j;
        Object obj = p72Var.f26899n;
        int i2 = p72Var.f26901p;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf8 xf8Var = this.f3864t;
            if (xf8Var != null) {
                p34Var = xf8Var.mo892g() ? xf8Var : null;
                if (p34Var != null) {
                    ff1 ff1VarM11369d = C0823w5.m11369d();
                    qo1Var.getClass();
                    f28 f28Var = new f28(qo1Var);
                    o99.m7877w(3, b11.f1946p);
                    o99.m7877w(3, c11.f3525p);
                    f28Var.m3293i(new d28(f28Var, (f11) new jl9(this.f3853i).f16407j, b11.f1946p, c11.f3525p, new f72(ff1VarM11369d), new C0006a5(2, null, (byte) 16), null), false);
                    f28Var.m3291g(p34Var.mo872K(), new jc0(1, null, (byte) 2));
                    p72Var.f26897l = p34Var;
                    p72Var.f26898m = ff1VarM11369d;
                    p72Var.f26901p = 1;
                    Object objM3285d = f28.m3285d(f28Var, p72Var);
                    if (objM3285d != ap1Var) {
                        obj = objM3285d;
                        ff1Var = ff1VarM11369d;
                    }
                    return ap1Var;
                }
            }
            return dc9Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ff1Var = p72Var.f26898m;
        p34Var = p72Var.f26897l;
        yy4.m12769w(obj);
        if (((Boolean) obj).booleanValue()) {
            qo1Var.getClass();
            f28 f28Var2 = new f28(qo1Var);
            f28Var2.m3292h(ff1Var.m879T(), new C0006a5(2, null, (byte) 15));
            f28Var2.m3291g(p34Var.mo872K(), new jc0(1, null, (byte) 1));
            p72Var.f26897l = null;
            p72Var.f26898m = null;
            p72Var.f26901p = 2;
            if (f28.m3285d(f28Var2, p72Var) == ap1Var) {
                return ap1Var;
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1609h(u62 u62Var) {
        h62 h62VarM1606e = m1606e();
        return h62VarM1606e.m4387a() && z14.m12812k(h62VarM1606e.f12235a, u62Var) && u62Var != null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1610j(u62 u62Var, Long l, boolean z) {
        if (!z14.m12812k(u62Var, this.f3847c.mo240b())) {
            return false;
        }
        if (z && !m1609h(u62Var)) {
            return false;
        }
        if (l != null) {
            return l.longValue() == ((Number) this.f3861q.getValue()).longValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x011c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (m1605d(r2) != r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
    
        if (m1605d(r2) != r10) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f6, code lost:
    
        if (m1605d(r2) == r10) goto L60;
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1611k(p000.pn1 r17) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c82.m1611k(pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: l */
    public final void m1612l() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f3843I;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, d82.m2275a((d82) value, this.f3868x.size(), false, null, null, null, 30)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Serializable m1613m(pn1 pn1Var) {
        u72 u72Var;
        Object value;
        Object value2;
        if (pn1Var instanceof u72) {
            u72Var = (u72) pn1Var;
            int i = u72Var.f35229n;
            if ((i & Integer.MIN_VALUE) != 0) {
                u72Var.f35229n = i - Integer.MIN_VALUE;
            } else {
                u72Var = new u72(this, pn1Var);
            }
        } else {
            u72Var = new u72(this, pn1Var);
        }
        Object objMo37c = u72Var.f35227l;
        int i2 = u72Var.f35229n;
        mg8 mg8Var = this.f3843I;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                C0649rg c0649rg = this.f3848d;
                u72Var.f35229n = 1;
                objMo37c = c0649rg.mo37c(u72Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objMo37c);
            }
            p62 p62VarM12485a = y62.m12485a((p62) objMo37c);
            if (p62VarM12485a != null) {
                this.f3863s.m7179k(null, p62VarM12485a.f26868b);
            } else if (m1600i(this)) {
                do {
                    value2 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value2, d82.m2275a((d82) value2, 0, false, null, null, "INVALID_DATA", 15)));
            }
            return new ox5(p62VarM12485a, p62VarM12485a == null ? "INVALID_DATA" : null);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            if (m1600i(this)) {
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, d82.m2275a((d82) value, 0, false, null, null, "STORAGE_FAILED", 15)));
            }
            return new ox5(null, "STORAGE_FAILED");
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1614n(s62 s62Var, u62 u62Var) {
        if (u62Var != null && u62Var.equals(this.f3847c.mo240b()) && m1609h(u62Var)) {
            this.f3853i.mo3253d(new g72(u62Var, s62Var, ((Number) this.f3861q.getValue()).longValue()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0236 A[Catch: all -> 0x02e4, TryCatch #2 {all -> 0x02e4, blocks: (B:101:0x022c, B:103:0x0236, B:105:0x0244, B:107:0x024c, B:111:0x0265, B:113:0x0275, B:115:0x028a, B:118:0x02c0, B:98:0x0213), top: B:156:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0260  */
    /* JADX WARN: Code duplicated, block: B:110:0x0263  */
    /* JADX WARN: Code duplicated, block: B:113:0x0275 A[Catch: all -> 0x02e4, TryCatch #2 {all -> 0x02e4, blocks: (B:101:0x022c, B:103:0x0236, B:105:0x0244, B:107:0x024c, B:111:0x0265, B:113:0x0275, B:115:0x028a, B:118:0x02c0, B:98:0x0213), top: B:156:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x028a A[Catch: all -> 0x02e4, TryCatch #2 {all -> 0x02e4, blocks: (B:101:0x022c, B:103:0x0236, B:105:0x0244, B:107:0x024c, B:111:0x0265, B:113:0x0275, B:115:0x028a, B:118:0x02c0, B:98:0x0213), top: B:156:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c0 A[Catch: all -> 0x02e4, TRY_LEAVE, TryCatch #2 {all -> 0x02e4, blocks: (B:101:0x022c, B:103:0x0236, B:105:0x0244, B:107:0x024c, B:111:0x0265, B:113:0x0275, B:115:0x028a, B:118:0x02c0, B:98:0x0213), top: B:156:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02f0 A[Catch: all -> 0x02f8, TRY_ENTER, TryCatch #9 {all -> 0x02f8, blocks: (B:29:0x008a, B:49:0x0120, B:61:0x013d, B:63:0x0147, B:65:0x0155, B:67:0x0159, B:71:0x0164, B:75:0x016d, B:78:0x0178, B:80:0x0188, B:82:0x0198, B:83:0x01a1, B:85:0x01a5, B:88:0x01c4, B:90:0x01d6, B:94:0x01f0, B:95:0x01f3, B:132:0x02f0, B:133:0x02f5), top: B:165:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7 A[Catch: all -> 0x030b, TRY_LEAVE, TryCatch #5 {all -> 0x030b, blocks: (B:59:0x0135, B:37:0x00bc, B:39:0x00ca, B:41:0x00d4, B:43:0x00e7, B:44:0x00ff, B:46:0x0114), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147 A[Catch: all -> 0x02f8, TryCatch #9 {all -> 0x02f8, blocks: (B:29:0x008a, B:49:0x0120, B:61:0x013d, B:63:0x0147, B:65:0x0155, B:67:0x0159, B:71:0x0164, B:75:0x016d, B:78:0x0178, B:80:0x0188, B:82:0x0198, B:83:0x01a1, B:85:0x01a5, B:88:0x01c4, B:90:0x01d6, B:94:0x01f0, B:95:0x01f3, B:132:0x02f0, B:133:0x02f5), top: B:165:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0159 A[Catch: all -> 0x02f8, TryCatch #9 {all -> 0x02f8, blocks: (B:29:0x008a, B:49:0x0120, B:61:0x013d, B:63:0x0147, B:65:0x0155, B:67:0x0159, B:71:0x0164, B:75:0x016d, B:78:0x0178, B:80:0x0188, B:82:0x0198, B:83:0x01a1, B:85:0x01a5, B:88:0x01c4, B:90:0x01d6, B:94:0x01f0, B:95:0x01f3, B:132:0x02f0, B:133:0x02f5), top: B:165:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0160  */
    /* JADX WARN: Code duplicated, block: B:70:0x0163  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x016c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0177  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188 A[Catch: all -> 0x02f8, TryCatch #9 {all -> 0x02f8, blocks: (B:29:0x008a, B:49:0x0120, B:61:0x013d, B:63:0x0147, B:65:0x0155, B:67:0x0159, B:71:0x0164, B:75:0x016d, B:78:0x0178, B:80:0x0188, B:82:0x0198, B:83:0x01a1, B:85:0x01a5, B:88:0x01c4, B:90:0x01d6, B:94:0x01f0, B:95:0x01f3, B:132:0x02f0, B:133:0x02f5), top: B:165:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0196  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1 A[Catch: all -> 0x02f8, TryCatch #9 {all -> 0x02f8, blocks: (B:29:0x008a, B:49:0x0120, B:61:0x013d, B:63:0x0147, B:65:0x0155, B:67:0x0159, B:71:0x0164, B:75:0x016d, B:78:0x0178, B:80:0x0188, B:82:0x0198, B:83:0x01a1, B:85:0x01a5, B:88:0x01c4, B:90:0x01d6, B:94:0x01f0, B:95:0x01f3, B:132:0x02f0, B:133:0x02f5), top: B:165:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5 A[Catch: all -> 0x02f8, TryCatch #9 {all -> 0x02f8, blocks: (B:29:0x008a, B:49:0x0120, B:61:0x013d, B:63:0x0147, B:65:0x0155, B:67:0x0159, B:71:0x0164, B:75:0x016d, B:78:0x0178, B:80:0x0188, B:82:0x0198, B:83:0x01a1, B:85:0x01a5, B:88:0x01c4, B:90:0x01d6, B:94:0x01f0, B:95:0x01f3, B:132:0x02f0, B:133:0x02f5), top: B:165:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f0 A[Catch: all -> 0x02f8, TryCatch #9 {all -> 0x02f8, blocks: (B:29:0x008a, B:49:0x0120, B:61:0x013d, B:63:0x0147, B:65:0x0155, B:67:0x0159, B:71:0x0164, B:75:0x016d, B:78:0x0178, B:80:0x0188, B:82:0x0198, B:83:0x01a1, B:85:0x01a5, B:88:0x01c4, B:90:0x01d6, B:94:0x01f0, B:95:0x01f3, B:132:0x02f0, B:133:0x02f5), top: B:165:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:97:0x020c  */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02d9, code lost:
    
        if (m1605d(r7) == r11) goto L155;
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1615o(p000.u62 r27, p000.pn1 r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 804
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c82.m1615o(u62, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: p */
    public final void m1616p(u62 u62Var) {
        mg8 mg8Var;
        Object value;
        this.f3857m.m7181m(null, new h62(u62Var, 2));
        do {
            mg8Var = this.f3861q;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        this.f3843I.m7181m(null, new d82());
    }

    /* JADX INFO: renamed from: q */
    public final c72 m1617q(u62 u62Var) {
        return new c72(!z14.m12812k(u62Var, this.f3847c.mo240b()) ? d72.f5623p : d72.f5620m, 0, null, null, 14);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005e -> B:20:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: r */
    public final java.lang.Object m1618r(p000.nn1 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.w72
            if (r0 == 0) goto L13
            r0 = r8
            w72 r0 = (p000.w72) r0
            int r1 = r0.f38327p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38327p = r1
            goto L18
        L13:
            w72 r0 = new w72
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f38325n
            int r1 = r0.f38327p
            r2 = 0
            java.util.LinkedHashSet r3 = r7.f3838D
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 != r4) goto L2c
            java.lang.String r1 = r0.f38324m
            java.util.Iterator r5 = r0.f38323l
            p000.yy4.m12769w(r8)
            goto L61
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r2
        L32:
            p000.yy4.m12769w(r8)
            java.util.List r8 = p000.xb1.m12040T0(r3)
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
        L3e:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L6d
            java.lang.Object r8 = r5.next()
            r1 = r8
            java.lang.String r1 = (java.lang.String) r1
            a6 r8 = new a6
            r6 = 13
            r8.<init>(r7, r1, r2, r6)
            r0.f38323l = r5
            r0.f38324m = r1
            r0.f38327p = r4
            java.lang.Object r8 = r7.m1620t(r0, r8)
            ap1 r6 = p000.ap1.f1423i
            if (r8 != r6) goto L61
            return r6
        L61:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L3e
            r3.remove(r1)
            goto L3e
        L6d:
            dc9 r7 = p000.dc9.f5870a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c82.m1618r(nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m1619s(u62 u62Var, long j, pn1 pn1Var) {
        x72 x72Var;
        String str;
        ArrayList arrayList;
        if (pn1Var instanceof x72) {
            x72Var = (x72) pn1Var;
            int i = x72Var.f39871p;
            if ((i & Integer.MIN_VALUE) != 0) {
                x72Var.f39871p = i - Integer.MIN_VALUE;
            } else {
                x72Var = new x72(this, pn1Var);
            }
        } else {
            x72Var = new x72(this, pn1Var);
        }
        Object objM1613m = x72Var.f39869n;
        int i2 = x72Var.f39871p;
        if (i2 == 0) {
            yy4.m12769w(objM1613m);
            List list = this.f3868x;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((ei8) it.next()).f7788d != null);
                str = (String) this.f3863s.getValue();
                if (str == null) {
                    x72Var.f39867l = u62Var;
                    x72Var.f39868m = j;
                    x72Var.f39871p = 1;
                    objM1613m = m1613m(x72Var);
                    Object obj = ap1.f1423i;
                    if (objM1613m == obj) {
                        return obj;
                    }
                }
                if (!m1610j(u62Var, new Long(j), true)) {
                    return Boolean.FALSE;
                }
                List<ei8> list2 = this.f3868x;
                arrayList = new ArrayList(yb1.m12566V(list2, 10));
                for (ei8 ei8VarM2940a : list2) {
                    if (ei8VarM2940a.f7788d == null) {
                        ei8VarM2940a = ei8.m2940a(ei8VarM2940a, null, null, str, 7);
                    }
                    arrayList.add(ei8VarM2940a);
                }
                m1623w(arrayList);
                return Boolean.TRUE;
            }
            return Boolean.TRUE;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = x72Var.f39868m;
        u62Var = x72Var.f39867l;
        yy4.m12769w(objM1613m);
        p62 p62Var = (p62) ((ox5) objM1613m).f26456i;
        str = p62Var != null ? p62Var.f26868b : null;
        if (str == null) {
            return Boolean.FALSE;
        }
        if (!m1610j(u62Var, new Long(j), true)) {
            return Boolean.FALSE;
        }
        List<ei8> list3 = this.f3868x;
        arrayList = new ArrayList(yb1.m12566V(list3, 10));
        while (r5.hasNext()) {
            if (ei8VarM2940a.f7788d == null) {
                ei8VarM2940a = ei8.m2940a(ei8VarM2940a, null, null, str, 7);
            }
            arrayList.add(ei8VarM2940a);
        }
        m1623w(arrayList);
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX INFO: renamed from: t */
    public final Object m1620t(nn1 nn1Var, y73 y73Var) {
        y72 y72Var;
        mg8 mg8Var;
        Object value;
        if (nn1Var instanceof y72) {
            y72Var = (y72) nn1Var;
            int i = y72Var.f41447n;
            if ((i & Integer.MIN_VALUE) != 0) {
                y72Var.f41447n = i - Integer.MIN_VALUE;
            } else {
                y72Var = new y72(this, nn1Var);
            }
        } else {
            y72Var = new y72(this, nn1Var);
        }
        Object obj = y72Var.f41445l;
        int i2 = y72Var.f41447n;
        boolean z = true;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                y72Var.f41447n = 1;
                Object objMo37c = y73Var.mo37c(y72Var);
                ap1 ap1Var = ap1.f1423i;
                this = objMo37c;
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this = this;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            if (m1600i(this)) {
                do {
                    mg8Var = this.f3843I;
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, d82.m2275a((d82) value, 0, false, null, null, "STORAGE_FAILED", 15)));
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027b A[Catch: Exception -> 0x01dc, CancellationException -> 0x036a, LOOP:5: B:99:0x0275->B:101:0x027b, LOOP_END, TryCatch #0 {Exception -> 0x01dc, blocks: (B:78:0x01d0, B:76:0x01ca, B:82:0x01e0, B:83:0x01fa, B:85:0x0200, B:87:0x020b, B:88:0x020f, B:90:0x021b, B:92:0x022c, B:94:0x023b, B:95:0x0245, B:96:0x0254, B:98:0x025a, B:99:0x0275, B:101:0x027b, B:102:0x0287, B:104:0x0296, B:105:0x02a2, B:106:0x02af, B:108:0x02b5, B:110:0x02c0, B:112:0x02c6, B:113:0x02ca), top: B:144:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[Catch: Exception -> 0x01dc, CancellationException -> 0x036a, TryCatch #0 {Exception -> 0x01dc, blocks: (B:78:0x01d0, B:76:0x01ca, B:82:0x01e0, B:83:0x01fa, B:85:0x0200, B:87:0x020b, B:88:0x020f, B:90:0x021b, B:92:0x022c, B:94:0x023b, B:95:0x0245, B:96:0x0254, B:98:0x025a, B:99:0x0275, B:101:0x027b, B:102:0x0287, B:104:0x0296, B:105:0x02a2, B:106:0x02af, B:108:0x02b5, B:110:0x02c0, B:112:0x02c6, B:113:0x02ca), top: B:144:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02c0 A[Catch: Exception -> 0x01dc, CancellationException -> 0x036a, TryCatch #0 {Exception -> 0x01dc, blocks: (B:78:0x01d0, B:76:0x01ca, B:82:0x01e0, B:83:0x01fa, B:85:0x0200, B:87:0x020b, B:88:0x020f, B:90:0x021b, B:92:0x022c, B:94:0x023b, B:95:0x0245, B:96:0x0254, B:98:0x025a, B:99:0x0275, B:101:0x027b, B:102:0x0287, B:104:0x0296, B:105:0x02a2, B:106:0x02af, B:108:0x02b5, B:110:0x02c0, B:112:0x02c6, B:113:0x02ca), top: B:144:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0312  */
    /* JADX WARN: Code duplicated, block: B:126:0x0322 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x0323  */
    /* JADX WARN: Code duplicated, block: B:129:0x032f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0340 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:133:0x0341  */
    /* JADX WARN: Code duplicated, block: B:135:0x0347  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02c6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00da  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ec A[PHI: r3 r16
  0x00ec: PHI (r3v3 u62) = (r3v2 u62), (r3v2 u62), (r3v2 u62), (r3v9 u62) binds: [B:24:0x007d, B:29:0x00d8, B:31:0x00ea, B:19:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r16v3 long) = (r16v1 long), (r16v1 long), (r16v1 long), (r16v4 long) binds: [B:24:0x007d, B:29:0x00d8, B:31:0x00ea, B:19:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:40:0x010e  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:46:0x0126  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:59:0x017c A[Catch: Exception -> 0x02d8, CancellationException -> 0x036a, TryCatch #2 {Exception -> 0x02d8, blocks: (B:15:0x0045, B:56:0x016b, B:57:0x0176, B:59:0x017c, B:63:0x0192), top: B:148:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x018a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0192 A[Catch: Exception -> 0x02d8, CancellationException -> 0x036a, TRY_LEAVE, TryCatch #2 {Exception -> 0x02d8, blocks: (B:15:0x0045, B:56:0x016b, B:57:0x0176, B:59:0x017c, B:63:0x0192), top: B:148:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa A[Catch: Exception -> 0x01da, CancellationException -> 0x036a, TryCatch #1 {Exception -> 0x01da, blocks: (B:65:0x01a0, B:67:0x01aa, B:69:0x01ae, B:73:0x01b9), top: B:146:0x01a0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ae A[Catch: Exception -> 0x01da, CancellationException -> 0x036a, TryCatch #1 {Exception -> 0x01da, blocks: (B:65:0x01a0, B:67:0x01aa, B:69:0x01ae, B:73:0x01b9), top: B:146:0x01a0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9 A[Catch: Exception -> 0x01da, CancellationException -> 0x036a, TRY_LEAVE, TryCatch #1 {Exception -> 0x01da, blocks: (B:65:0x01a0, B:67:0x01aa, B:69:0x01ae, B:73:0x01b9), top: B:146:0x01a0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x0200 A[Catch: Exception -> 0x01dc, CancellationException -> 0x036a, TryCatch #0 {Exception -> 0x01dc, blocks: (B:78:0x01d0, B:76:0x01ca, B:82:0x01e0, B:83:0x01fa, B:85:0x0200, B:87:0x020b, B:88:0x020f, B:90:0x021b, B:92:0x022c, B:94:0x023b, B:95:0x0245, B:96:0x0254, B:98:0x025a, B:99:0x0275, B:101:0x027b, B:102:0x0287, B:104:0x0296, B:105:0x02a2, B:106:0x02af, B:108:0x02b5, B:110:0x02c0, B:112:0x02c6, B:113:0x02ca), top: B:144:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x021b A[Catch: Exception -> 0x01dc, CancellationException -> 0x036a, TryCatch #0 {Exception -> 0x01dc, blocks: (B:78:0x01d0, B:76:0x01ca, B:82:0x01e0, B:83:0x01fa, B:85:0x0200, B:87:0x020b, B:88:0x020f, B:90:0x021b, B:92:0x022c, B:94:0x023b, B:95:0x0245, B:96:0x0254, B:98:0x025a, B:99:0x0275, B:101:0x027b, B:102:0x0287, B:104:0x0296, B:105:0x02a2, B:106:0x02af, B:108:0x02b5, B:110:0x02c0, B:112:0x02c6, B:113:0x02ca), top: B:144:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x022c A[Catch: Exception -> 0x01dc, CancellationException -> 0x036a, TryCatch #0 {Exception -> 0x01dc, blocks: (B:78:0x01d0, B:76:0x01ca, B:82:0x01e0, B:83:0x01fa, B:85:0x0200, B:87:0x020b, B:88:0x020f, B:90:0x021b, B:92:0x022c, B:94:0x023b, B:95:0x0245, B:96:0x0254, B:98:0x025a, B:99:0x0275, B:101:0x027b, B:102:0x0287, B:104:0x0296, B:105:0x02a2, B:106:0x02af, B:108:0x02b5, B:110:0x02c0, B:112:0x02c6, B:113:0x02ca), top: B:144:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0239  */
    /* JADX WARN: Code duplicated, block: B:98:0x025a A[Catch: Exception -> 0x01dc, CancellationException -> 0x036a, TryCatch #0 {Exception -> 0x01dc, blocks: (B:78:0x01d0, B:76:0x01ca, B:82:0x01e0, B:83:0x01fa, B:85:0x0200, B:87:0x020b, B:88:0x020f, B:90:0x021b, B:92:0x022c, B:94:0x023b, B:95:0x0245, B:96:0x0254, B:98:0x025a, B:99:0x0275, B:101:0x027b, B:102:0x0287, B:104:0x0296, B:105:0x02a2, B:106:0x02af, B:108:0x02b5, B:110:0x02c0, B:112:0x02c6, B:113:0x02ca), top: B:144:0x01d0 }] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011a, code lost:
    
        if (m1605d(r2) == r15) goto L131;
     */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1621u(p000.nn1 r31) {
        /*
            Method dump skipped, instruction units count: 898
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c82.m1621u(nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (m1624x(false, r0) == r4) goto L20;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1622v(p000.u62 r6, p000.pn1 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p000.a82
            if (r0 == 0) goto L13
            r0 = r7
            a82 r0 = (p000.a82) r0
            int r1 = r0.f350n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f350n = r1
            goto L18
        L13:
            a82 r0 = new a82
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f348l
            int r1 = r0.f350n
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            p000.yy4.m12769w(r7)
            goto L4a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r5)
            r5 = 0
            return r5
        L31:
            p000.yy4.m12769w(r7)
            goto L40
        L35:
            p000.yy4.m12769w(r7)
            r0.f350n = r3
            java.lang.Object r6 = r5.m1615o(r6, r0)
            if (r6 == r4) goto L49
        L40:
            r0.f350n = r2
            r6 = 0
            java.lang.Object r5 = r5.m1624x(r6, r0)
            if (r5 != r4) goto L4a
        L49:
            return r4
        L4a:
            dc9 r5 = p000.dc9.f5870a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c82.m1622v(u62, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: w */
    public final void m1623w(List list) {
        if (list.equals(this.f3868x)) {
            return;
        }
        this.f3868x = list;
        this.f3869y++;
        if (this.f3835A == null) {
            this.f3835A = Long.valueOf(((Number) this.f3850f.mo240b()).longValue() + 5000);
        }
    }

    /* JADX WARN: Path cross not found for [B:361:0x08dd, B:390:0x0943], limit reached: 635 */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34481. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    /* JADX INFO: renamed from: x */
    public final java.lang.Object m1624x(boolean r41, p000.pn1 r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c82.m1624x(boolean, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: y */
    public final Object m1625y(C0594q c0594q) {
        qo1 qo1Var = this.f3852h;
        if (qo1Var == null) {
            qo1Var = tn2.f34412i;
        }
        return e65.m2782O(qo1Var, new uc0(this, null, (byte) 4), c0594q);
    }
}
