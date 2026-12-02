package p000;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: tq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0733tq implements oo1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34517i;

    /* JADX INFO: renamed from: j */
    public final Object f34518j;

    /* JADX INFO: renamed from: k */
    public final Object f34519k;

    public C0733tq(ij7 ij7Var) {
        this.f34517i = (byte) 1;
        this.f34518j = ij7Var;
        this.f34519k = new dc1((byte) 2);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        switch (this.f34517i) {
            case 0:
                break;
            case 1:
                break;
        }
        return x11.m11769D(this, po1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final qo1 mo88J(qo1 qo1Var) {
        switch (this.f34517i) {
            case 0:
                break;
            case 1:
                break;
        }
        return x11.m11770E(this, qo1Var);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        switch (this.f34517i) {
            case 0:
                break;
            case 1:
                break;
        }
        return x11.m11801y(this, po1Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: a */
    public final Object m10356a(nn1 nn1Var, y73 y73Var) {
        d06 d06Var;
        boolean z;
        Object objM10086t;
        switch (this.f34517i) {
            case 0:
                C0659rq c0659rq = (C0659rq) this.f34519k;
                t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
                t61Var.m10088v();
                ChoreographerFrameCallbackC0696sq choreographerFrameCallbackC0696sq = new ChoreographerFrameCallbackC0696sq(t61Var, this, y73Var);
                if (z14.m12812k(c0659rq.f30990k, (Choreographer) this.f34518j)) {
                    synchronized (c0659rq.f30992m) {
                        c0659rq.f30994o.add(choreographerFrameCallbackC0696sq);
                        if (!c0659rq.f30997r) {
                            c0659rq.f30997r = true;
                            c0659rq.f30990k.postFrameCallback(c0659rq.f30998s);
                        }
                        break;
                    }
                    t61Var.m10090x(new C0236ga(c0659rq, choreographerFrameCallbackC0696sq, (byte) 5));
                } else {
                    ((Choreographer) this.f34518j).postFrameCallback(choreographerFrameCallbackC0696sq);
                    t61Var.m10090x(new C0236ga(this, choreographerFrameCallbackC0696sq, (byte) 6));
                }
                return t61Var.m10086t();
            case 1:
                t61 t61Var2 = new t61(1, iz1.m5335C(nn1Var));
                t61Var2.m10088v();
                dc1 dc1Var = (dc1) this.f34519k;
                n01 n01Var = new n01();
                n01Var.f23071a = t61Var2;
                n01Var.f23072b = y73Var;
                t61Var2.m10090x(new C0804vn(dc1Var.m2312i(n01Var, (ij7) this.f34518j), (byte) 1));
                return t61Var2.m10086t();
            default:
                if (nn1Var instanceof d06) {
                    d06Var = (d06) nn1Var;
                    int i = d06Var.f5326o;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        d06Var.f5326o = i - Integer.MIN_VALUE;
                    } else {
                        d06Var = new d06(this, nn1Var);
                    }
                } else {
                    d06Var = new d06(this, nn1Var);
                }
                Object obj = d06Var.f5324m;
                ap1 ap1Var = ap1.f1423i;
                int i2 = d06Var.f5326o;
                if (i2 == 0) {
                    yy4.m12769w(obj);
                    d92 d92Var = (d92) this.f34519k;
                    d06Var.f5323l = y73Var;
                    d06Var.f5326o = 1;
                    synchronized (d92Var.f5694b) {
                        z = d92Var.f5693a;
                    }
                    if (z) {
                        objM10086t = dc9.f5870a;
                    } else {
                        t61 t61Var3 = new t61(1, iz1.m5335C(d06Var));
                        t61Var3.m10088v();
                        synchronized (d92Var.f5694b) {
                            ((ArrayList) d92Var.f5695c).add(t61Var3);
                        }
                        t61Var3.m10090x(new ov3(d92Var, t61Var3, (byte) 3));
                        objM10086t = t61Var3.m10086t();
                        if (objM10086t != ap1Var) {
                            objM10086t = dc9.f5870a;
                        }
                    }
                    if (objM10086t != ap1Var) {
                    }
                    return ap1Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                y73Var = d06Var.f5323l;
                yy4.m12769w(obj);
                C0733tq c0733tq = (C0733tq) this.f34518j;
                d06Var.f5323l = null;
                d06Var.f5326o = 2;
                Object objM10356a = c0733tq.m10356a(d06Var, y73Var);
                if (objM10356a != ap1Var) {
                    return objM10356a;
                }
                return ap1Var;
        }
    }

    @Override // p000.oo1
    public final po1 getKey() {
        return hf3.f12670A;
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        switch (this.f34517i) {
            case 0:
                break;
            case 1:
                break;
        }
        return m83Var.mo5o(obj, this);
    }

    public C0733tq(C0733tq c0733tq) {
        this.f34517i = (byte) 2;
        this.f34518j = c0733tq;
        this.f34519k = new d92();
    }

    public C0733tq(Choreographer choreographer, C0659rq c0659rq) {
        this.f34517i = (byte) 0;
        this.f34518j = choreographer;
        this.f34519k = c0659rq;
    }
}
