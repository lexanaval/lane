package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class df3 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public Iterator f6036k;

    /* JADX INFO: renamed from: l */
    public int[] f6037l;

    /* JADX INFO: renamed from: m */
    public int f6038m;

    /* JADX INFO: renamed from: n */
    public int f6039n;

    /* JADX INFO: renamed from: o */
    public boolean f6040o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ nn1 f6041p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef3 f6042q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df3(ef3 ef3Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6042q = ef3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((df3) mo6u((nn1) obj2, (b48) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        df3 df3Var = new df3(this.f6042q, nn1Var);
        df3Var.f6041p = (nn1) obj;
        return df3Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0032 -> B:12:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r10) {
        /*
            r9 = this;
            nn1 r0 = r9.f6041p
            b48 r0 = (p000.b48) r0
            boolean r1 = r9.f6040o
            ef3 r2 = r9.f6042q
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 != r4) goto L1b
            int r1 = r9.f6039n
            int r5 = r9.f6038m
            int[] r6 = r9.f6037l
            java.util.Iterator r7 = r9.f6036k
            p000.yy4.m12769w(r10)
            r10 = r7
            goto L5c
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r9)
            r9 = 0
            return r9
        L22:
            p000.yy4.m12769w(r10)
            java.util.ArrayList r10 = r2.f7603a
            java.util.Iterator r10 = r10.iterator()
            r1 = r3
        L2c:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L63
            java.lang.Object r5 = r10.next()
            int[] r5 = (int[]) r5
            r6 = r5
            r5 = r1
            r1 = r3
        L3b:
            int r7 = r6.length
            if (r1 >= r7) goto L61
            int r7 = r2.m2889a(r5)
            r8 = -1
            if (r7 == r8) goto L5c
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r5)
            r9.f6041p = r0
            r9.f6036k = r10
            r9.f6037l = r6
            r9.f6038m = r5
            r9.f6039n = r1
            r9.f6040o = r4
            r0.m912d(r9, r2)
            ap1 r9 = p000.ap1.f1423i
            return r9
        L5c:
            int r1 = r1 + 6
            int r5 = r5 + 6
            goto L3b
        L61:
            r1 = r5
            goto L2c
        L63:
            dc9 r9 = p000.dc9.f5870a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.df3.mo7w(java.lang.Object):java.lang.Object");
    }
}
