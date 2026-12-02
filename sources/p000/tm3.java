package p000;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tm3 implements zo1, Closeable {

    /* JADX INFO: renamed from: i */
    public final rp8 f34381i;

    /* JADX INFO: renamed from: j */
    public final rp8 f34382j;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ long f34380l = t00.f33165a.objectFieldOffset(tm3.class.getDeclaredField("closed"));

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f34379k = AtomicIntegerFieldUpdater.newUpdater(tm3.class, "clientRefCount$internal");
    private volatile /* synthetic */ int closed = 0;
    public volatile /* synthetic */ int clientRefCount$internal = 0;

    public tm3() {
        final byte b = 0;
        this.f34381i = new rp8(new w73(this) { // from class: sm3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ tm3 f32549j;

            {
                this.f32549j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                tm3 tm3Var = this.f32549j;
                switch (b2) {
                    case 0:
                        tm3Var.mo5248j().getClass();
                        f22 f22Var = p92.f26968a;
                        return b12.f1947k;
                    default:
                        return x11.m11770E(new co8(null), new ep1(ko3.f18360p, (byte) 0)).mo88J((so1) tm3Var.f34381i.getValue()).mo88J(new vo1("ktor-okhttp-context"));
                }
            }
        });
        final byte b2 = 1;
        this.f34382j = new rp8(new w73(this) { // from class: sm3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ tm3 f32549j;

            {
                this.f32549j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                tm3 tm3Var = this.f32549j;
                switch (b3) {
                    case 0:
                        tm3Var.mo5248j().getClass();
                        f22 f22Var = p92.f26968a;
                        return b12.f1947k;
                    default:
                        return x11.m11770E(new co8(null), new ep1(ko3.f18360p, (byte) 0)).mo88J((so1) tm3Var.f34381i.getValue()).mo88J(new vo1("ktor-okhttp-context"));
                }
            }
        });
    }

    public void close() {
        if (t00.f33165a.compareAndSwapInt(this, f34380l, 0, 1)) {
            oo1 oo1VarMo89O = mo672f().mo89O(ko3.f18367w);
            r34 r34Var = oo1VarMo89O instanceof r34 ? (r34) oo1VarMo89O : null;
            if (r34Var == null) {
                return;
            }
            r34Var.m9145q0();
        }
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public qo1 mo672f() {
        return (qo1) this.f34382j.getValue();
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo5247g(xg1 xg1Var, pn1 pn1Var);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m10338i(xg1 xg1Var, pn1 pn1Var) throws Throwable {
        qm3 qm3Var;
        if (pn1Var instanceof qm3) {
            qm3Var = (qm3) pn1Var;
            int i = qm3Var.f28990o;
            if ((i & Integer.MIN_VALUE) != 0) {
                qm3Var.f28990o = i - Integer.MIN_VALUE;
            } else {
                qm3Var = new qm3(this, pn1Var);
            }
        } else {
            qm3Var = new qm3(this, pn1Var);
        }
        Object objMo88J = qm3Var.f28988m;
        int i2 = qm3Var.f28990o;
        nn1 nn1Var = null;
        Object obj = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objMo88J);
            co8 co8Var = (co8) xg1Var.f40267n;
            qm3Var.f28987l = xg1Var;
            qm3Var.f28990o = 1;
            vo1 vo1Var = xm3.f40595a;
            r34 r34Var = new r34(co8Var);
            objMo88J = mo672f().mo88J(r34Var).mo88J(xm3.f40595a);
            qo1 qo1Var = qm3Var.f27540j;
            qo1Var.getClass();
            p34 p34Var = (p34) qo1Var.mo89O(ko3.f18367w);
            if (p34Var != null) {
                r34Var.mo878S(new C0804vn(p34Var.mo900l(true, true, new C0804vn(r34Var, (byte) 9)), (byte) 8));
            }
            if (objMo88J != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(objMo88J);
                return objMo88J;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        xg1Var = qm3Var.f28987l;
        yy4.m12769w(objMo88J);
        qo1 qo1Var2 = (qo1) objMo88J;
        z22 z22VarM2788l = e65.m2788l(this, qo1Var2.mo88J(new da4(qo1Var2)), null, new eo1(this, xg1Var, nn1Var, (byte) 25), 2);
        qm3Var.f28987l = null;
        qm3Var.f28990o = 2;
        Object objM866C = z22VarM2788l.m866C(qm3Var);
        return objM866C == obj ? obj : objM866C;
    }

    /* JADX INFO: renamed from: j */
    public abstract fr5 mo5248j();
}
