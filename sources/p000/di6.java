package p000;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class di6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f6212m = 1;

    /* JADX INFO: renamed from: n */
    public byte f6213n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ jk4 f6214o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f6215p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f6216q;

    /* JADX INFO: renamed from: r */
    public Serializable f6217r;

    /* JADX INFO: renamed from: s */
    public Object f6218s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f6219t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f6220u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Serializable f6221v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di6(jk4 jk4Var, String str, boolean z, wo6 wo6Var, List list, String str2, String str3, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6214o = jk4Var;
        this.f6217r = str;
        this.f6215p = z;
        this.f6218s = wo6Var;
        this.f6219t = list;
        this.f6220u = str2;
        this.f6221v = str3;
        this.f6216q = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f6212m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((di6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f6212m;
        Serializable serializable = this.f6221v;
        Object obj2 = this.f6220u;
        Object obj3 = this.f6219t;
        switch (b) {
            case 0:
                return new di6(this.f6214o, this.f6215p, (ei6) obj2, (ci6) obj3, this.f6216q, (ox5) serializable, nn1Var);
            default:
                long j = this.f6216q;
                return new di6(this.f6214o, (String) this.f6217r, this.f6215p, (wo6) this.f6218s, (List) obj3, (String) obj2, (String) serializable, j, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df A[PHI: r0 r6 r13
  0x00df: PHI (r0v66 java.lang.Object) = (r0v65 java.lang.Object), (r0v73 java.lang.Object) binds: [B:34:0x00dd, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r6v8 di6) = (r6v7 di6), (r6v0 di6) binds: [B:34:0x00dd, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r13v10 byte) = (r13v9 byte), (r13v12 byte) binds: [B:34:0x00dd, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x0103  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0225, code lost:
    
        if (r1 == r9) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015c, code lost:
    
        if (r10 != r9) goto L60;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 804
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.di6.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di6(jk4 jk4Var, boolean z, ei6 ei6Var, ci6 ci6Var, long j, ox5 ox5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6214o = jk4Var;
        this.f6215p = z;
        this.f6220u = ei6Var;
        this.f6219t = ci6Var;
        this.f6216q = j;
        this.f6221v = ox5Var;
    }
}
