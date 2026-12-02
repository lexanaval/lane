package p000;

import android.content.Context;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hg3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public t38 f12750m;

    /* JADX INFO: renamed from: n */
    public Object f12751n;

    /* JADX INFO: renamed from: o */
    public Object f12752o;

    /* JADX INFO: renamed from: p */
    public e42 f12753p;

    /* JADX INFO: renamed from: q */
    public ff7 f12754q;

    /* JADX INFO: renamed from: r */
    public LinkedHashSet f12755r;

    /* JADX INFO: renamed from: s */
    public byte f12756s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ t38 f12757t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Context f12758u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ dg3 f12759v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ e42 f12760w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ff7 f12761x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ LinkedHashSet f12762y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg3(t38 t38Var, Context context, dg3 dg3Var, e42 e42Var, ff7 ff7Var, LinkedHashSet linkedHashSet, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12757t = t38Var;
        this.f12758u = context;
        this.f12759v = dg3Var;
        this.f12760w = e42Var;
        this.f12761x = ff7Var;
        this.f12762y = linkedHashSet;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((hg3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new hg3(this.f12757t, this.f12758u, this.f12759v, this.f12760w, this.f12761x, this.f12762y, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ad A[Catch: all -> 0x00ce, TryCatch #1 {all -> 0x00ce, blocks: (B:7:0x001b, B:19:0x00a9, B:21:0x00ad, B:22:0x00b8, B:24:0x00c0), top: B:37:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c0 A[Catch: all -> 0x00ce, LOOP:0: B:22:0x00b8->B:24:0x00c0, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x00ce, blocks: (B:7:0x001b, B:19:0x00a9, B:21:0x00ad, B:22:0x00b8, B:24:0x00c0), top: B:37:0x001b }] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        t38 t38Var;
        Context context;
        e42 e42Var;
        ff7 ff7Var;
        dg3 dg3Var;
        LinkedHashSet linkedHashSet;
        t38 t38Var2;
        dg3 dg3Var2;
        byte b = this.f12756s;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                t38Var = this.f12757t;
                this.f12750m = t38Var;
                context = this.f12758u;
                this.f12751n = context;
                dg3 dg3Var3 = this.f12759v;
                this.f12752o = dg3Var3;
                e42Var = this.f12760w;
                this.f12753p = e42Var;
                ff7 ff7Var2 = this.f12761x;
                this.f12754q = ff7Var2;
                LinkedHashSet linkedHashSet2 = this.f12762y;
                this.f12755r = linkedHashSet2;
                this.f12756s = (byte) 1;
                if (t38Var.m9574a(this) != ap1Var) {
                    ff7Var = ff7Var2;
                    dg3Var = dg3Var3;
                    linkedHashSet = linkedHashSet2;
                }
                return ap1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                linkedHashSet = (LinkedHashSet) this.f12752o;
                dg3Var2 = (dg3) this.f12751n;
                t38Var2 = this.f12750m;
                try {
                    yy4.m12769w(obj);
                    if (obj instanceof wn8) {
                        qo1 qo1Var = this.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        linkedHashSet.add(dg3Var2);
                        while (linkedHashSet.size() > 256) {
                            linkedHashSet.remove(xb1.m12057h0(linkedHashSet));
                        }
                    }
                    t38Var2.m9576c();
                    return dc9.f5870a;
                } catch (Throwable th) {
                    th = th;
                    t38Var2.m9576c();
                    throw th;
                }
            }
            linkedHashSet = this.f12755r;
            ff7Var = this.f12754q;
            e42Var = this.f12753p;
            dg3Var = (dg3) this.f12752o;
            context = (Context) this.f12751n;
            t38 t38Var3 = this.f12750m;
            yy4.m12769w(obj);
            t38Var = t38Var3;
            yq3 yq3Var = new yq3(context);
            yq3Var.f42225c = dg3Var.f6104a;
            yq3Var.f42237o = new mf7(du4.m2546f(e42Var.mo849H0(dg3Var.f6105b), e42Var.mo849H0(dg3Var.f6106c)));
            yq3Var.f42238p = dx7.f6865i;
            C0826w8 c0826w8 = dr3.f6558a;
            er3.m3149a(yq3Var, 0);
            br3 br3VarM12708a = yq3Var.m12708a();
            this.f12750m = t38Var;
            this.f12751n = dg3Var;
            this.f12752o = linkedHashSet;
            this.f12753p = null;
            this.f12754q = null;
            this.f12755r = null;
            this.f12756s = (byte) 2;
            Object objM3494b = ff7Var.m3494b(br3VarM12708a, this);
            if (objM3494b != ap1Var) {
                t38Var2 = t38Var;
                obj = objM3494b;
                dg3Var2 = dg3Var;
                if (obj instanceof wn8) {
                    qo1 qo1Var2 = this.f27540j;
                    qo1Var2.getClass();
                    b04.m782t(qo1Var2);
                    linkedHashSet.add(dg3Var2);
                    while (linkedHashSet.size() > 256) {
                        linkedHashSet.remove(xb1.m12057h0(linkedHashSet));
                    }
                }
                t38Var2.m9576c();
                return dc9.f5870a;
            }
            return ap1Var;
        } catch (Throwable th2) {
            th = th2;
            t38Var2 = t38Var;
            t38Var2.m9576c();
            throw th;
        }
    }
}
