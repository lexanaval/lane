package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fw1 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public Object f10134m;

    /* JADX INFO: renamed from: n */
    public Serializable f10135n;

    /* JADX INFO: renamed from: o */
    public Object f10136o;

    /* JADX INFO: renamed from: p */
    public Object f10137p;

    /* JADX INFO: renamed from: q */
    public Iterator f10138q;

    /* JADX INFO: renamed from: r */
    public int f10139r;

    /* JADX INFO: renamed from: s */
    public byte f10140s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ sw1 f10141t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ s58 f10142u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw1(sw1 sw1Var, s58 s58Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f10141t = sw1Var;
        this.f10142u = s58Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((fw1) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new fw1(this.f10141t, this.f10142u, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:20:0x009d->B:49:?, LOOP_END, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        vf5 xf5Var;
        xj7 xj7Var;
        ck7 ck7Var;
        ck7 ck7Var2;
        vf5 vf5Var;
        Iterator it;
        vf5 vf5Var2;
        xj7 xj7Var2;
        ck7 ck7Var3;
        ew1 ew1Var;
        ck7 ck7Var4;
        xj7 xj7Var3;
        m83 m83Var;
        Object obj2;
        int iHashCode;
        Integer numM11447a;
        Object obj3;
        byte b = this.f10140s;
        s58 s58Var = this.f10142u;
        sw1 sw1Var = this.f10141t;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            xf5Var = new xf5();
            xj7Var = new xj7();
            ck7Var = new ck7();
            this.f10134m = xf5Var;
            this.f10135n = xj7Var;
            this.f10136o = ck7Var;
            this.f10137p = ck7Var;
            this.f10140s = (byte) 1;
            obj = sw1Var.m9946h(true, this);
            if (obj != ap1Var) {
                ck7Var2 = ck7Var;
            }
            return ap1Var;
        }
        if (b == 1) {
            ck7Var = (ck7) this.f10137p;
            ck7Var2 = (ck7) this.f10136o;
            xj7Var = (xj7) this.f10135n;
            xf5Var = (vf5) this.f10134m;
            yy4.m12769w(obj);
        } else {
            if (b == 2) {
                it = this.f10138q;
                ew1Var = (ew1) this.f10137p;
                ck7Var3 = (ck7) this.f10136o;
                xj7Var2 = (xj7) this.f10135n;
                vf5Var2 = (vf5) this.f10134m;
                yy4.m12769w(obj);
                while (it.hasNext()) {
                    m83Var = (m83) it.next();
                    this.f10134m = vf5Var2;
                    this.f10135n = xj7Var2;
                    this.f10136o = ck7Var3;
                    this.f10137p = ew1Var;
                    this.f10138q = it;
                    this.f10140s = (byte) 2;
                    if (m83Var.mo5o(ew1Var, this) == ap1Var) {
                        return ap1Var;
                    }
                }
                ck7Var2 = ck7Var3;
                xj7Var = xj7Var2;
                vf5Var = vf5Var2;
                s58Var.f31637l = null;
                this.f10134m = xj7Var;
                this.f10135n = ck7Var2;
                this.f10136o = vf5Var;
                this.f10137p = null;
                this.f10138q = null;
                this.f10140s = (byte) 3;
                if (vf5Var.mo11012f(this) != ap1Var) {
                    ck7Var4 = ck7Var2;
                    xj7Var3 = xj7Var;
                    xj7Var3.f40405i = true;
                    vf5Var.mo11013g(null);
                    obj2 = ck7Var4.f4584i;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    wa8 wa8VarM9941c = sw1Var.m9941c();
                    this.f10134m = obj2;
                    this.f10135n = null;
                    this.f10136o = null;
                    this.f10139r = iHashCode;
                    this.f10140s = (byte) 4;
                    numM11447a = wa8VarM9941c.m11447a();
                    if (numM11447a != ap1Var) {
                        obj = numM11447a;
                        obj3 = obj2;
                    }
                }
                return ap1Var;
            }
            if (b == 3) {
                vf5Var = (vf5) this.f10136o;
                ck7Var4 = (ck7) this.f10135n;
                xj7Var3 = (xj7) this.f10134m;
                yy4.m12769w(obj);
                try {
                    xj7Var3.f40405i = true;
                    vf5Var.mo11013g(null);
                    obj2 = ck7Var4.f4584i;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    wa8 wa8VarM9941c2 = sw1Var.m9941c();
                    this.f10134m = obj2;
                    this.f10135n = null;
                    this.f10136o = null;
                    this.f10139r = iHashCode;
                    this.f10140s = (byte) 4;
                    numM11447a = wa8VarM9941c2.m11447a();
                    if (numM11447a != ap1Var) {
                        obj = numM11447a;
                        obj3 = obj2;
                    }
                    return ap1Var;
                } catch (Throwable th) {
                    vf5Var.mo11013g(null);
                    throw th;
                }
            }
            if (b != 4) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iHashCode = this.f10139r;
            obj3 = this.f10134m;
            yy4.m12769w(obj);
        }
        return new wu1(iHashCode, ((Number) obj).intValue(), obj3);
        ck7Var.f4584i = ((wu1) obj).f39301b;
        ew1 ew1Var2 = new ew1(xf5Var, xj7Var, ck7Var2, sw1Var);
        List list = (List) s58Var.f31637l;
        if (list != null) {
            it = list.iterator();
            vf5Var2 = xf5Var;
            xj7Var2 = xj7Var;
            ck7Var3 = ck7Var2;
            ew1Var = ew1Var2;
            while (it.hasNext()) {
                m83Var = (m83) it.next();
                this.f10134m = vf5Var2;
                this.f10135n = xj7Var2;
                this.f10136o = ck7Var3;
                this.f10137p = ew1Var;
                this.f10138q = it;
                this.f10140s = (byte) 2;
                if (m83Var.mo5o(ew1Var, this) == ap1Var) {
                    return ap1Var;
                }
            }
            ck7Var2 = ck7Var3;
            xj7Var = xj7Var2;
            vf5Var = vf5Var2;
        } else {
            vf5Var = xf5Var;
        }
        s58Var.f31637l = null;
        this.f10134m = xj7Var;
        this.f10135n = ck7Var2;
        this.f10136o = vf5Var;
        this.f10137p = null;
        this.f10138q = null;
        this.f10140s = (byte) 3;
        if (vf5Var.mo11012f(this) != ap1Var) {
            ck7Var4 = ck7Var2;
            xj7Var3 = xj7Var;
            xj7Var3.f40405i = true;
            vf5Var.mo11013g(null);
            obj2 = ck7Var4.f4584i;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            wa8 wa8VarM9941c3 = sw1Var.m9941c();
            this.f10134m = obj2;
            this.f10135n = null;
            this.f10136o = null;
            this.f10139r = iHashCode;
            this.f10140s = (byte) 4;
            numM11447a = wa8VarM9941c3.m11447a();
            if (numM11447a != ap1Var) {
                obj = numM11447a;
                obj3 = obj2;
                return new wu1(iHashCode, ((Number) obj).intValue(), obj3);
            }
        }
        return ap1Var;
    }
}
