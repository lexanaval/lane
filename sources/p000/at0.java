package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class at0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ q12 f1618A;

    /* JADX INFO: renamed from: m */
    public vf5 f1619m;

    /* JADX INFO: renamed from: n */
    public zt0 f1620n;

    /* JADX INFO: renamed from: o */
    public String f1621o;

    /* JADX INFO: renamed from: p */
    public Object f1622p;

    /* JADX INFO: renamed from: q */
    public Object f1623q;

    /* JADX INFO: renamed from: r */
    public Map f1624r;

    /* JADX INFO: renamed from: s */
    public g05 f1625s;

    /* JADX INFO: renamed from: t */
    public Object f1626t;

    /* JADX INFO: renamed from: u */
    public Iterator f1627u;

    /* JADX INFO: renamed from: v */
    public ij0 f1628v;

    /* JADX INFO: renamed from: w */
    public byte f1629w;

    /* JADX INFO: renamed from: x */
    public /* synthetic */ Object f1630x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ zt0 f1631y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ String f1632z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at0(zt0 zt0Var, String str, q12 q12Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f1631y = zt0Var;
        this.f1632z = str;
        this.f1618A = q12Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((at0) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        at0 at0Var = new at0(this.f1631y, this.f1632z, this.f1618A, nn1Var);
        at0Var.f1630x = obj;
        return at0Var;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0252 A[Catch: all -> 0x0366, TryCatch #3 {all -> 0x0366, blocks: (B:72:0x024c, B:74:0x0252, B:76:0x026c, B:78:0x0270, B:92:0x02de, B:94:0x02ed, B:88:0x02d3, B:52:0x018c, B:54:0x0192, B:55:0x01ba, B:57:0x01c0, B:58:0x01ed, B:61:0x01f6, B:118:0x0355, B:123:0x0360, B:124:0x0365), top: B:142:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:76:0x026c A[Catch: all -> 0x0366, TryCatch #3 {all -> 0x0366, blocks: (B:72:0x024c, B:74:0x0252, B:76:0x026c, B:78:0x0270, B:92:0x02de, B:94:0x02ed, B:88:0x02d3, B:52:0x018c, B:54:0x0192, B:55:0x01ba, B:57:0x01c0, B:58:0x01ed, B:61:0x01f6, B:118:0x0355, B:123:0x0360, B:124:0x0365), top: B:142:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02d1 A[DONT_INVERT, PHI: r2 r3 r4 r5 r7 r8 r9 r10 r11 r12 r13
  0x02d1: PHI (r2v37 java.util.Map) = (r2v33 java.util.Map), (r2v39 java.util.Map), (r2v40 java.util.Map) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r3v8 java.util.Iterator) = (r3v6 java.util.Iterator), (r3v9 java.util.Iterator), (r3v9 java.util.Iterator) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r4v19 uo0) = (r4v17 uo0), (r4v21 uo0), (r4v22 uo0) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r5v19 g05) = (r5v14 g05), (r5v21 g05), (r5v22 g05) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r7v21 java.lang.String) = (r7v18 java.lang.String), (r7v23 java.lang.String), (r7v24 java.lang.String) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r8v27 java.util.Map) = (r8v42 java.util.Map), (r8v29 java.util.Map), (r8v30 java.util.Map) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r9v20 vf5) = (r9v18 vf5), (r9v22 vf5), (r9v23 vf5) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r10v22 zt0) = (r10v20 zt0), (r10v24 zt0), (r10v25 zt0) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r11v19 java.util.Map) = (r11v17 java.util.Map), (r11v21 java.util.Map), (r11v22 java.util.Map) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r12v22 java.lang.String) = (r12v21 java.lang.String), (r12v28 java.lang.String), (r12v33 java.lang.String) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r13v8 ij0) = (r13v6 ij0), (r13v10 ij0), (r13v11 ij0) binds: [B:77:0x026e, B:86:0x02c5, B:83:0x02a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x02d3 A[Catch: all -> 0x0366, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0366, blocks: (B:72:0x024c, B:74:0x0252, B:76:0x026c, B:78:0x0270, B:92:0x02de, B:94:0x02ed, B:88:0x02d3, B:52:0x018c, B:54:0x0192, B:55:0x01ba, B:57:0x01c0, B:58:0x01ed, B:61:0x01f6, B:118:0x0355, B:123:0x0360, B:124:0x0365), top: B:142:0x018c }] */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x009b: MOVE (r8 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:156), block:B:22:0x009b */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x026e -> B:87:0x02d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0292 -> B:81:0x02a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 906
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.at0.mo7w(java.lang.Object):java.lang.Object");
    }
}
