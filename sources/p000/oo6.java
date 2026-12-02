package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oo6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ String f25998A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ String f25999B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ boolean f26000C;

    /* JADX INFO: renamed from: m */
    public vf5 f26001m;

    /* JADX INFO: renamed from: n */
    public wo6 f26002n;

    /* JADX INFO: renamed from: o */
    public String f26003o;

    /* JADX INFO: renamed from: p */
    public String f26004p;

    /* JADX INFO: renamed from: q */
    public String f26005q;

    /* JADX INFO: renamed from: r */
    public List f26006r;

    /* JADX INFO: renamed from: s */
    public jk4 f26007s;

    /* JADX INFO: renamed from: t */
    public long f26008t;

    /* JADX INFO: renamed from: u */
    public boolean f26009u;

    /* JADX INFO: renamed from: v */
    public boolean f26010v;

    /* JADX INFO: renamed from: w */
    public byte f26011w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ wo6 f26012x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ String f26013y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ long f26014z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo6(wo6 wo6Var, String str, long j, String str2, String str3, boolean z, nn1 nn1Var) {
        super(1, nn1Var);
        this.f26012x = wo6Var;
        this.f26013y = str;
        this.f26014z = j;
        this.f25998A = str2;
        this.f25999B = str3;
        this.f26000C = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((oo6) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new oo6(this.f26012x, this.f26013y, this.f26014z, this.f25998A, this.f25999B, this.f26000C, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0231 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x023a A[Catch: all -> 0x0311, TRY_LEAVE, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0272  */
    /* JADX WARN: Code duplicated, block: B:110:0x0283 A[Catch: all -> 0x0314, TryCatch #1 {all -> 0x0314, blocks: (B:120:0x02cb, B:122:0x02d9, B:123:0x02df, B:108:0x027d, B:110:0x0283, B:112:0x0287, B:116:0x029b, B:126:0x02e9, B:127:0x0305, B:128:0x030a, B:72:0x0198), top: B:151:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0287 A[Catch: all -> 0x0314, TryCatch #1 {all -> 0x0314, blocks: (B:120:0x02cb, B:122:0x02d9, B:123:0x02df, B:108:0x027d, B:110:0x0283, B:112:0x0287, B:116:0x029b, B:126:0x02e9, B:127:0x0305, B:128:0x030a, B:72:0x0198), top: B:151:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0297  */
    /* JADX WARN: Code duplicated, block: B:127:0x0305 A[Catch: all -> 0x0314, TryCatch #1 {all -> 0x0314, blocks: (B:120:0x02cb, B:122:0x02d9, B:123:0x02df, B:108:0x027d, B:110:0x0283, B:112:0x0287, B:116:0x029b, B:126:0x02e9, B:127:0x0305, B:128:0x030a, B:72:0x0198), top: B:151:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x030b A[Catch: all -> 0x0311, TRY_ENTER, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x032d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0155 A[Catch: all -> 0x0189, TryCatch #4 {all -> 0x0189, blocks: (B:10:0x0034, B:51:0x014f, B:53:0x0155, B:55:0x0159, B:57:0x0163, B:60:0x0169, B:63:0x017b, B:62:0x016d, B:64:0x0180, B:65:0x0185), top: B:156:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0159 A[Catch: all -> 0x0189, TryCatch #4 {all -> 0x0189, blocks: (B:10:0x0034, B:51:0x014f, B:53:0x0155, B:55:0x0159, B:57:0x0163, B:60:0x0169, B:63:0x017b, B:62:0x016d, B:64:0x0180, B:65:0x0185), top: B:156:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0163 A[Catch: all -> 0x0189, TryCatch #4 {all -> 0x0189, blocks: (B:10:0x0034, B:51:0x014f, B:53:0x0155, B:55:0x0159, B:57:0x0163, B:60:0x0169, B:63:0x017b, B:62:0x016d, B:64:0x0180, B:65:0x0185), top: B:156:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d A[Catch: all -> 0x0189, TryCatch #4 {all -> 0x0189, blocks: (B:10:0x0034, B:51:0x014f, B:53:0x0155, B:55:0x0159, B:57:0x0163, B:60:0x0169, B:63:0x017b, B:62:0x016d, B:64:0x0180, B:65:0x0185), top: B:156:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0180 A[Catch: all -> 0x0189, TryCatch #4 {all -> 0x0189, blocks: (B:10:0x0034, B:51:0x014f, B:53:0x0155, B:55:0x0159, B:57:0x0163, B:60:0x0169, B:63:0x017b, B:62:0x016d, B:64:0x0180, B:65:0x0185), top: B:156:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0186  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c4 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c8 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d8 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee A[Catch: all -> 0x0311, TRY_LEAVE, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0201  */
    /* JADX WARN: Code duplicated, block: B:93:0x0205 A[Catch: all -> 0x0311, TRY_ENTER, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0208 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x020c A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x021f A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0225 A[Catch: all -> 0x0311, TryCatch #0 {all -> 0x0311, blocks: (B:75:0x01b9, B:78:0x01c4, B:80:0x01c8, B:81:0x01d2, B:83:0x01d8, B:87:0x01e9, B:89:0x01ee, B:93:0x0205, B:96:0x020c, B:97:0x021f, B:99:0x0225, B:100:0x022b, B:102:0x0231, B:105:0x023a, B:94:0x0208, B:129:0x030b, B:130:0x0310), top: B:150:0x01b9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        ?? r4;
        Object obj2;
        ?? r5;
        wo6 wo6Var;
        String str;
        String str2;
        long j;
        vf5 vf5Var;
        String str3;
        boolean z;
        qq7 nq7Var;
        vf5 vf5Var2;
        String str4;
        wo6 wo6Var2;
        String str5;
        long j2;
        Object objM11632F;
        wo6 wo6Var3;
        long j3;
        vf5 vf5Var3;
        Object objM11653i;
        wo6 wo6Var4;
        String str6;
        vf5 vf5Var4;
        String str7;
        vf5 vf5Var5;
        Object obj3;
        qq7 qq7Var;
        InterfaceC0518ny interfaceC0518ny;
        kr6 kr6Var;
        uk5 pk5Var;
        qq7 qq7Var2;
        List list;
        Iterator it;
        Object next;
        jk4 jk4Var;
        gk4 gk4Var;
        boolean z2;
        boolean z3;
        wo6 wo6Var5;
        String str8;
        String str9;
        Object objM11648b0;
        String str10;
        vf5 vf5Var6;
        List list2;
        jk4 jk4Var2;
        String str11;
        vf5 vf5Var7;
        vf5 vf5Var8;
        int i;
        wo6 wo6Var6;
        long j4;
        String str12;
        vf5 vf5Var9;
        vf5 vf5Var10;
        byte b = this.f26011w;
        dc9 dc9Var = dc9.f5870a;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    if (b == 0) {
                        yy4.m12769w(obj);
                        wo6Var = this.f26012x;
                        xf5 xf5Var = wo6Var.f39062j;
                        this.f26001m = xf5Var;
                        this.f26002n = wo6Var;
                        String str13 = this.f26013y;
                        this.f26003o = str13;
                        str = this.f25998A;
                        this.f26004p = str;
                        String str14 = this.f25999B;
                        this.f26005q = str14;
                        long j5 = this.f26014z;
                        this.f26008t = j5;
                        boolean z4 = this.f26000C;
                        this.f26009u = z4;
                        this.f26011w = (byte) 1;
                        if (xf5Var.mo11012f(this) != ap1Var) {
                            str2 = str14;
                            j = j5;
                            vf5Var = xf5Var;
                            str3 = str13;
                            z = z4;
                        }
                        return ap1Var;
                    }
                    if (b != 1) {
                        if (b == 2) {
                            j3 = this.f26008t;
                            boolean z5 = this.f26009u;
                            str4 = this.f26005q;
                            String str15 = this.f26004p;
                            str5 = this.f26003o;
                            wo6 wo6Var7 = this.f26002n;
                            vf5 vf5Var11 = this.f26001m;
                            try {
                                yy4.m12769w(obj);
                                str2 = str15;
                                wo6Var3 = wo6Var7;
                                vf5Var3 = vf5Var11;
                                z = z5;
                                objM11632F = obj;
                                qq7Var = (qq7) objM11632F;
                                if (qq7Var instanceof pq7) {
                                    if (qq7Var instanceof nq7) {
                                        throw new sf1();
                                    }
                                    interfaceC0518ny = ((nq7) qq7Var).f24238a;
                                    if (interfaceC0518ny instanceof kr6) {
                                        kr6Var = (kr6) interfaceC0518ny;
                                    } else {
                                        kr6Var = null;
                                    }
                                    if (kr6Var != null || (pk5Var = kr6Var.f18509i) == null) {
                                        pk5Var = new pk5(409, "Resolve the pending playlist edit first", null, null, 12);
                                    }
                                    nq7Var = new nq7(pk5Var);
                                    vf5Var5 = vf5Var3;
                                    obj3 = null;
                                    vf5Var8 = vf5Var5;
                                    vf5Var8.mo11013g(obj3);
                                    return nq7Var;
                                }
                                j2 = j3;
                                wo6Var2 = wo6Var3;
                                vf5Var2 = vf5Var3;
                                try {
                                    this.f26001m = vf5Var2;
                                    this.f26002n = wo6Var2;
                                    this.f26003o = str5;
                                    this.f26004p = str2;
                                    this.f26005q = str4;
                                    this.f26006r = null;
                                    this.f26009u = z;
                                    this.f26008t = j2;
                                    this.f26011w = (byte) 3;
                                    objM11653i = wo6Var2.m11653i(false, this);
                                    if (objM11653i != ap1Var) {
                                        String str16 = str2;
                                        wo6Var4 = wo6Var2;
                                        str6 = str5;
                                        vf5Var4 = vf5Var2;
                                        str7 = str16;
                                        qq7Var2 = (qq7) objM11653i;
                                        if (qq7Var2 instanceof nq7) {
                                            nq7Var = qq7Var2;
                                            obj3 = null;
                                            vf5Var8 = vf5Var4;
                                        } else {
                                            if (qq7Var2 instanceof pq7) {
                                                throw new sf1();
                                            }
                                            list = (List) ((pq7) qq7Var2).f27693a;
                                            it = list.iterator();
                                            do {
                                                if (it.hasNext()) {
                                                    next = null;
                                                    break;
                                                }
                                                next = it.next();
                                            } while (!z14.m12812k(((jk4) next).f16351a, str6));
                                            jk4Var = (jk4) next;
                                            if (jk4Var == null) {
                                                nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                            } else {
                                                gk4Var = jk4Var.f16366p;
                                                if (z) {
                                                    z2 = gk4Var.f11323a;
                                                } else {
                                                    z2 = gk4Var.f11324b;
                                                }
                                                if (!z2) {
                                                    nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                                } else if (vz4.m11199m(jk4Var, str7) == z) {
                                                    nq7Var = new pq7(dc9Var);
                                                } else if (!wo6Var4.m11638Q(j2, str4)) {
                                                    String str17 = str4;
                                                    boolean z6 = z;
                                                    wo6 wo6Var8 = wo6Var4;
                                                    st0 st0Var = new st0(z6, wo6Var8, str6, str7, str17, (nn1) null);
                                                    z3 = z6;
                                                    wo6Var5 = wo6Var8;
                                                    str8 = str17;
                                                    this.f26001m = vf5Var4;
                                                    this.f26002n = wo6Var5;
                                                    this.f26003o = str6;
                                                    this.f26004p = str7;
                                                    this.f26005q = str8;
                                                    this.f26006r = list;
                                                    this.f26007s = jk4Var;
                                                    this.f26009u = z3;
                                                    this.f26008t = j2;
                                                    this.f26010v = z2;
                                                    str9 = str6;
                                                    this.f26011w = (byte) 4;
                                                    objM11648b0 = wo6Var5.m11648b0(this, st0Var);
                                                    if (objM11648b0 != ap1Var) {
                                                        str10 = str7;
                                                        vf5Var6 = vf5Var4;
                                                        list2 = list;
                                                        jk4Var2 = jk4Var;
                                                        str11 = str9;
                                                        long j6 = j2;
                                                        boolean z7 = z3;
                                                        String str18 = str8;
                                                        wo6 wo6Var9 = wo6Var5;
                                                        nq7Var = (qq7) objM11648b0;
                                                        vf5Var9 = vf5Var6;
                                                        if (!(nq7Var instanceof nq7)) {
                                                            if (!(nq7Var instanceof pq7)) {
                                                                throw new sf1();
                                                            }
                                                            v02 v02Var = (v02) ((pq7) nq7Var).f27693a;
                                                            i = v02Var.m10861e().f9762i;
                                                            if (200 > i) {
                                                            }
                                                            nq7Var = new nq7(new pk5(v02Var.m10861e().f9762i, v02Var.m10861e().f9763j, null, null, 12));
                                                            vf5Var9 = vf5Var6;
                                                        }
                                                        vf5Var7 = vf5Var9;
                                                        obj3 = null;
                                                        vf5Var8 = vf5Var7;
                                                    }
                                                } else {
                                                    nq7Var = new nq7(sk5Var);
                                                }
                                            }
                                            vf5Var7 = vf5Var4;
                                            obj3 = null;
                                            vf5Var8 = vf5Var7;
                                        }
                                        vf5Var8.mo11013g(obj3);
                                        return nq7Var;
                                    }
                                    return ap1Var;
                                } catch (Throwable th) {
                                    th = th;
                                    obj2 = null;
                                    r5 = vf5Var2;
                                    r5.mo11013g(obj2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = null;
                                r5 = vf5Var11;
                                r5.mo11013g(obj2);
                                throw th;
                            }
                        }
                        if (b == 3) {
                            long j7 = this.f26008t;
                            boolean z8 = this.f26009u;
                            str4 = this.f26005q;
                            str7 = this.f26004p;
                            String str19 = this.f26003o;
                            wo6 wo6Var10 = this.f26002n;
                            vf5 vf5Var12 = this.f26001m;
                            yy4.m12769w(obj);
                            wo6Var4 = wo6Var10;
                            z = z8;
                            j2 = j7;
                            str6 = str19;
                            vf5Var4 = vf5Var12;
                            objM11653i = obj;
                            try {
                                qq7Var2 = (qq7) objM11653i;
                                if (qq7Var2 instanceof nq7) {
                                    nq7Var = qq7Var2;
                                    obj3 = null;
                                    vf5Var8 = vf5Var4;
                                } else {
                                    if (qq7Var2 instanceof pq7) {
                                        throw new sf1();
                                    }
                                    list = (List) ((pq7) qq7Var2).f27693a;
                                    it = list.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!z14.m12812k(((jk4) next).f16351a, str6));
                                    jk4Var = (jk4) next;
                                    if (jk4Var == null) {
                                        nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                    } else {
                                        gk4Var = jk4Var.f16366p;
                                        if (z) {
                                            z2 = gk4Var.f11323a;
                                        } else {
                                            z2 = gk4Var.f11324b;
                                        }
                                        if (!z2) {
                                            nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                        } else if (vz4.m11199m(jk4Var, str7) == z) {
                                            nq7Var = new pq7(dc9Var);
                                        } else {
                                            if (!wo6Var4.m11638Q(j2, str4)) {
                                                String str110 = str4;
                                                boolean z9 = z;
                                                wo6 wo6Var11 = wo6Var4;
                                                st0 st0Var2 = new st0(z9, wo6Var11, str6, str7, str110, (nn1) null);
                                                z3 = z9;
                                                wo6Var5 = wo6Var11;
                                                str8 = str110;
                                                this.f26001m = vf5Var4;
                                                this.f26002n = wo6Var5;
                                                this.f26003o = str6;
                                                this.f26004p = str7;
                                                this.f26005q = str8;
                                                this.f26006r = list;
                                                this.f26007s = jk4Var;
                                                this.f26009u = z3;
                                                this.f26008t = j2;
                                                this.f26010v = z2;
                                                str9 = str6;
                                                this.f26011w = (byte) 4;
                                                objM11648b0 = wo6Var5.m11648b0(this, st0Var2);
                                                if (objM11648b0 != ap1Var) {
                                                    str10 = str7;
                                                    vf5Var6 = vf5Var4;
                                                    list2 = list;
                                                    jk4Var2 = jk4Var;
                                                    str11 = str9;
                                                    long j8 = j2;
                                                    boolean z10 = z3;
                                                    String str111 = str8;
                                                    wo6 wo6Var12 = wo6Var5;
                                                    nq7Var = (qq7) objM11648b0;
                                                    vf5Var9 = vf5Var6;
                                                    if (!(nq7Var instanceof nq7)) {
                                                        if (!(nq7Var instanceof pq7)) {
                                                            throw new sf1();
                                                        }
                                                        v02 v02Var2 = (v02) ((pq7) nq7Var).f27693a;
                                                        i = v02Var2.m10861e().f9762i;
                                                        if (200 > i) {
                                                        }
                                                        nq7Var = new nq7(new pk5(v02Var2.m10861e().f9762i, v02Var2.m10861e().f9763j, null, null, 12));
                                                        vf5Var9 = vf5Var6;
                                                    }
                                                    vf5Var7 = vf5Var9;
                                                    obj3 = null;
                                                    vf5Var8 = vf5Var7;
                                                }
                                                return ap1Var;
                                            }
                                            nq7Var = new nq7(sk5Var);
                                        }
                                    }
                                    vf5Var7 = vf5Var4;
                                    obj3 = null;
                                    vf5Var8 = vf5Var7;
                                }
                                vf5Var8.mo11013g(obj3);
                                return nq7Var;
                            } catch (Throwable th3) {
                                th = th3;
                                vf5Var2 = vf5Var4;
                                obj2 = null;
                                r5 = vf5Var2;
                                r5.mo11013g(obj2);
                                throw th;
                            }
                        }
                        if (b == 4) {
                            boolean z11 = this.f26010v;
                            j2 = this.f26008t;
                            z3 = this.f26009u;
                            jk4 jk4Var3 = this.f26007s;
                            List list3 = this.f26006r;
                            str8 = this.f26005q;
                            String str20 = this.f26004p;
                            String str21 = this.f26003o;
                            wo6Var5 = this.f26002n;
                            vf5 vf5Var13 = this.f26001m;
                            try {
                                yy4.m12769w(obj);
                                jk4Var2 = jk4Var3;
                                list2 = list3;
                                vf5Var6 = vf5Var13;
                                str10 = str20;
                                str11 = str21;
                                z2 = z11;
                                objM11648b0 = obj;
                                long j9 = j2;
                                boolean z12 = z3;
                                String str112 = str8;
                                wo6 wo6Var13 = wo6Var5;
                                nq7Var = (qq7) objM11648b0;
                                vf5Var9 = vf5Var6;
                                if (!(nq7Var instanceof nq7)) {
                                    if (!(nq7Var instanceof pq7)) {
                                        throw new sf1();
                                    }
                                    v02 v02Var3 = (v02) ((pq7) nq7Var).f27693a;
                                    i = v02Var3.m10861e().f9762i;
                                    if (200 > i && i < 300) {
                                        om5 om5Var = om5.f25906j;
                                        di6 di6Var = new di6(jk4Var2, str10, z12, wo6Var13, list2, str11, str112, j9, null);
                                        wo6Var6 = wo6Var13;
                                        this.f26001m = vf5Var6;
                                        this.f26002n = wo6Var6;
                                        this.f26003o = str112;
                                        this.f26004p = null;
                                        this.f26005q = null;
                                        this.f26006r = null;
                                        this.f26007s = null;
                                        this.f26008t = j9;
                                        this.f26009u = z2;
                                        this.f26011w = (byte) 5;
                                        if (e65.m2782O(om5Var, di6Var, this) != ap1Var) {
                                            j4 = j9;
                                            str12 = str112;
                                            vf5Var10 = vf5Var6;
                                        }
                                        return ap1Var;
                                    }
                                    nq7Var = new nq7(new pk5(v02Var3.m10861e().f9762i, v02Var3.m10861e().f9763j, null, null, 12));
                                    vf5Var9 = vf5Var6;
                                }
                                vf5Var7 = vf5Var9;
                                obj3 = null;
                                vf5Var8 = vf5Var7;
                                vf5Var8.mo11013g(obj3);
                                return nq7Var;
                            } catch (Throwable th4) {
                                th = th4;
                                r4 = vf5Var13;
                                obj2 = null;
                                r5 = r4;
                                r5.mo11013g(obj2);
                                throw th;
                            }
                        }
                        if (b != 5) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4 = this.f26008t;
                        str12 = this.f26003o;
                        wo6Var6 = this.f26002n;
                        vf5 vf5Var14 = this.f26001m;
                        yy4.m12769w(obj);
                        vf5Var10 = vf5Var14;
                        qo1 qo1Var = this.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (wo6Var6.m11638Q(j4, str12)) {
                            nq7Var = new pq7(dc9Var);
                            vf5Var9 = vf5Var10;
                        } else {
                            nq7Var = new nq7(sk5Var);
                            vf5Var9 = vf5Var10;
                        }
                        vf5Var7 = vf5Var9;
                        obj3 = null;
                        vf5Var8 = vf5Var7;
                        vf5Var8.mo11013g(obj3);
                        return nq7Var;
                    }
                    boolean z13 = this.f26009u;
                    j = this.f26008t;
                    String str22 = this.f26005q;
                    str = this.f26004p;
                    String str23 = this.f26003o;
                    wo6Var = this.f26002n;
                    vf5 vf5Var15 = this.f26001m;
                    yy4.m12769w(obj);
                    z = z13;
                    str3 = str23;
                    str2 = str22;
                    vf5Var = vf5Var15;
                    if (!wo6Var.m11647b() || str3 == null) {
                        try {
                            nq7Var = new nq7(sk5Var);
                            vf5Var7 = vf5Var;
                        } catch (Throwable th5) {
                            th = th5;
                            obj2 = null;
                            r5 = vf5Var;
                            r5.mo11013g(obj2);
                            throw th;
                        }
                    } else {
                        try {
                            if (!wo6Var.m11638Q(j, str3)) {
                                nq7Var = new nq7(sk5Var);
                                vf5Var7 = vf5Var;
                            } else {
                                if (!nl8.m7654p0(str) && !nl8.m7654p0(str2)) {
                                    str4 = wo6Var.f39072t;
                                    if (str4 != null) {
                                        long j10 = wo6Var.f39073u;
                                        en6 en6Var = (en6) wo6Var.f39065m.get(str);
                                        if (en6Var != null) {
                                            this.f26001m = vf5Var;
                                            this.f26002n = wo6Var;
                                            this.f26003o = str;
                                            this.f26004p = str2;
                                            this.f26005q = str4;
                                            this.f26006r = null;
                                            this.f26009u = z;
                                            this.f26008t = j10;
                                            this.f26011w = (byte) 2;
                                            wo6 wo6Var14 = wo6Var;
                                            String str24 = str;
                                            objM11632F = wo6Var14.m11632F(str24, en6Var, str4, j10, this);
                                            if (objM11632F != ap1Var) {
                                                vf5 vf5Var16 = vf5Var;
                                                wo6Var3 = wo6Var14;
                                                str5 = str24;
                                                j3 = j10;
                                                vf5Var3 = vf5Var16;
                                                qq7Var = (qq7) objM11632F;
                                                if (qq7Var instanceof pq7) {
                                                    j2 = j3;
                                                    wo6Var2 = wo6Var3;
                                                    vf5Var2 = vf5Var3;
                                                    this.f26001m = vf5Var2;
                                                    this.f26002n = wo6Var2;
                                                    this.f26003o = str5;
                                                    this.f26004p = str2;
                                                    this.f26005q = str4;
                                                    this.f26006r = null;
                                                    this.f26009u = z;
                                                    this.f26008t = j2;
                                                    this.f26011w = (byte) 3;
                                                    objM11653i = wo6Var2.m11653i(false, this);
                                                    if (objM11653i != ap1Var) {
                                                        String str113 = str2;
                                                        wo6Var4 = wo6Var2;
                                                        str6 = str5;
                                                        vf5Var4 = vf5Var2;
                                                        str7 = str113;
                                                        qq7Var2 = (qq7) objM11653i;
                                                        if (qq7Var2 instanceof nq7) {
                                                            nq7Var = qq7Var2;
                                                            obj3 = null;
                                                            vf5Var8 = vf5Var4;
                                                        } else {
                                                            if (qq7Var2 instanceof pq7) {
                                                                throw new sf1();
                                                            }
                                                            list = (List) ((pq7) qq7Var2).f27693a;
                                                            it = list.iterator();
                                                            do {
                                                                if (it.hasNext()) {
                                                                    next = null;
                                                                    break;
                                                                }
                                                                next = it.next();
                                                            } while (!z14.m12812k(((jk4) next).f16351a, str6));
                                                            jk4Var = (jk4) next;
                                                            if (jk4Var == null) {
                                                                nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                                            } else {
                                                                gk4Var = jk4Var.f16366p;
                                                                if (z) {
                                                                    z2 = gk4Var.f11323a;
                                                                } else {
                                                                    z2 = gk4Var.f11324b;
                                                                }
                                                                if (!z2) {
                                                                    nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                                                } else if (vz4.m11199m(jk4Var, str7) == z) {
                                                                    nq7Var = new pq7(dc9Var);
                                                                } else if (!wo6Var4.m11638Q(j2, str4)) {
                                                                    nq7Var = new nq7(sk5Var);
                                                                } else {
                                                                    String str114 = str4;
                                                                    boolean z14 = z;
                                                                    wo6 wo6Var15 = wo6Var4;
                                                                    st0 st0Var3 = new st0(z14, wo6Var15, str6, str7, str114, (nn1) null);
                                                                    z3 = z14;
                                                                    wo6Var5 = wo6Var15;
                                                                    str8 = str114;
                                                                    this.f26001m = vf5Var4;
                                                                    this.f26002n = wo6Var5;
                                                                    this.f26003o = str6;
                                                                    this.f26004p = str7;
                                                                    this.f26005q = str8;
                                                                    this.f26006r = list;
                                                                    this.f26007s = jk4Var;
                                                                    this.f26009u = z3;
                                                                    this.f26008t = j2;
                                                                    this.f26010v = z2;
                                                                    str9 = str6;
                                                                    this.f26011w = (byte) 4;
                                                                    objM11648b0 = wo6Var5.m11648b0(this, st0Var3);
                                                                    if (objM11648b0 != ap1Var) {
                                                                        str10 = str7;
                                                                        vf5Var6 = vf5Var4;
                                                                        list2 = list;
                                                                        jk4Var2 = jk4Var;
                                                                        str11 = str9;
                                                                        long j11 = j2;
                                                                        boolean z15 = z3;
                                                                        String str115 = str8;
                                                                        wo6 wo6Var16 = wo6Var5;
                                                                        nq7Var = (qq7) objM11648b0;
                                                                        vf5Var9 = vf5Var6;
                                                                        if (!(nq7Var instanceof nq7)) {
                                                                            if (!(nq7Var instanceof pq7)) {
                                                                                throw new sf1();
                                                                            }
                                                                            v02 v02Var4 = (v02) ((pq7) nq7Var).f27693a;
                                                                            i = v02Var4.m10861e().f9762i;
                                                                            if (200 > i) {
                                                                            }
                                                                            nq7Var = new nq7(new pk5(v02Var4.m10861e().f9762i, v02Var4.m10861e().f9763j, null, null, 12));
                                                                            vf5Var9 = vf5Var6;
                                                                        }
                                                                        vf5Var7 = vf5Var9;
                                                                    }
                                                                }
                                                            }
                                                            vf5Var7 = vf5Var4;
                                                        }
                                                        vf5Var8.mo11013g(obj3);
                                                        return nq7Var;
                                                    }
                                                } else {
                                                    if (qq7Var instanceof nq7) {
                                                        throw new sf1();
                                                    }
                                                    interfaceC0518ny = ((nq7) qq7Var).f24238a;
                                                    if (interfaceC0518ny instanceof kr6) {
                                                        kr6Var = (kr6) interfaceC0518ny;
                                                    } else {
                                                        kr6Var = null;
                                                    }
                                                    if (kr6Var != null) {
                                                        pk5Var = new pk5(409, "Resolve the pending playlist edit first", null, null, 12);
                                                    } else {
                                                        pk5Var = new pk5(409, "Resolve the pending playlist edit first", null, null, 12);
                                                    }
                                                    nq7Var = new nq7(pk5Var);
                                                    vf5Var5 = vf5Var3;
                                                }
                                            }
                                        } else {
                                            wo6Var2 = wo6Var;
                                            str5 = str;
                                            j2 = j10;
                                            vf5Var2 = vf5Var;
                                            this.f26001m = vf5Var2;
                                            this.f26002n = wo6Var2;
                                            this.f26003o = str5;
                                            this.f26004p = str2;
                                            this.f26005q = str4;
                                            this.f26006r = null;
                                            this.f26009u = z;
                                            this.f26008t = j2;
                                            this.f26011w = (byte) 3;
                                            objM11653i = wo6Var2.m11653i(false, this);
                                            if (objM11653i != ap1Var) {
                                                String str116 = str2;
                                                wo6Var4 = wo6Var2;
                                                str6 = str5;
                                                vf5Var4 = vf5Var2;
                                                str7 = str116;
                                                qq7Var2 = (qq7) objM11653i;
                                                if (qq7Var2 instanceof nq7) {
                                                    nq7Var = qq7Var2;
                                                    obj3 = null;
                                                    vf5Var8 = vf5Var4;
                                                } else {
                                                    if (qq7Var2 instanceof pq7) {
                                                        throw new sf1();
                                                    }
                                                    list = (List) ((pq7) qq7Var2).f27693a;
                                                    it = list.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it.next();
                                                    } while (!z14.m12812k(((jk4) next).f16351a, str6));
                                                    jk4Var = (jk4) next;
                                                    if (jk4Var == null) {
                                                        nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                                    } else {
                                                        gk4Var = jk4Var.f16366p;
                                                        if (z) {
                                                            z2 = gk4Var.f11323a;
                                                        } else {
                                                            z2 = gk4Var.f11324b;
                                                        }
                                                        if (!z2) {
                                                            nq7Var = new nq7(new pk5(403, "Playlist cannot be edited", null, null, 12));
                                                        } else if (vz4.m11199m(jk4Var, str7) == z) {
                                                            nq7Var = new pq7(dc9Var);
                                                        } else if (!wo6Var4.m11638Q(j2, str4)) {
                                                            nq7Var = new nq7(sk5Var);
                                                        } else {
                                                            String str117 = str4;
                                                            boolean z16 = z;
                                                            wo6 wo6Var17 = wo6Var4;
                                                            st0 st0Var4 = new st0(z16, wo6Var17, str6, str7, str117, (nn1) null);
                                                            z3 = z16;
                                                            wo6Var5 = wo6Var17;
                                                            str8 = str117;
                                                            this.f26001m = vf5Var4;
                                                            this.f26002n = wo6Var5;
                                                            this.f26003o = str6;
                                                            this.f26004p = str7;
                                                            this.f26005q = str8;
                                                            this.f26006r = list;
                                                            this.f26007s = jk4Var;
                                                            this.f26009u = z3;
                                                            this.f26008t = j2;
                                                            this.f26010v = z2;
                                                            str9 = str6;
                                                            this.f26011w = (byte) 4;
                                                            objM11648b0 = wo6Var5.m11648b0(this, st0Var4);
                                                            if (objM11648b0 != ap1Var) {
                                                                str10 = str7;
                                                                vf5Var6 = vf5Var4;
                                                                list2 = list;
                                                                jk4Var2 = jk4Var;
                                                                str11 = str9;
                                                                long j12 = j2;
                                                                boolean z17 = z3;
                                                                String str118 = str8;
                                                                wo6 wo6Var18 = wo6Var5;
                                                                nq7Var = (qq7) objM11648b0;
                                                                vf5Var9 = vf5Var6;
                                                                if (!(nq7Var instanceof nq7)) {
                                                                    if (!(nq7Var instanceof pq7)) {
                                                                        throw new sf1();
                                                                    }
                                                                    v02 v02Var5 = (v02) ((pq7) nq7Var).f27693a;
                                                                    i = v02Var5.m10861e().f9762i;
                                                                    if (200 > i) {
                                                                    }
                                                                    nq7Var = new nq7(new pk5(v02Var5.m10861e().f9762i, v02Var5.m10861e().f9763j, null, null, 12));
                                                                    vf5Var9 = vf5Var6;
                                                                }
                                                                vf5Var7 = vf5Var9;
                                                            }
                                                        }
                                                    }
                                                    vf5Var7 = vf5Var4;
                                                }
                                                vf5Var8.mo11013g(obj3);
                                                return nq7Var;
                                            }
                                        }
                                        return ap1Var;
                                    }
                                    nq7Var = new nq7(sk5Var);
                                    vf5Var5 = vf5Var;
                                    obj3 = null;
                                    vf5Var8 = vf5Var5;
                                    vf5Var8.mo11013g(obj3);
                                    return nq7Var;
                                }
                                nq7Var = new nq7(new pk5(400, "Invalid playlist or track ID", null, null, 12));
                                vf5Var7 = vf5Var;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            vf5Var2 = vf5Var;
                            obj2 = null;
                            r5 = vf5Var2;
                            r5.mo11013g(obj2);
                            throw th;
                        }
                    }
                    obj3 = null;
                    vf5Var8 = vf5Var7;
                    vf5Var8.mo11013g(obj3);
                    return nq7Var;
                } catch (Throwable th7) {
                    th = th7;
                    obj2 = null;
                }
            } catch (Throwable th8) {
                th = th8;
                r4 = 3;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }
}
