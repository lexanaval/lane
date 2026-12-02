package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hz1 extends b36 {

    /* JADX INFO: renamed from: j */
    public final List f13534j;

    /* JADX INFO: renamed from: k */
    public final qo1 f13535k;

    /* JADX INFO: renamed from: l */
    public Object f13536l;

    /* JADX INFO: renamed from: m */
    public int f13537m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz1(Object obj, List list, Object obj2, qo1 qo1Var) {
        super(obj);
        list.getClass();
        obj2.getClass();
        this.f13534j = list;
        this.f13535k = qo1Var;
        this.f13536l = obj2;
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: a */
    public final Object mo844a(nn1 nn1Var, Object obj) {
        this.f13537m = 0;
        obj.getClass();
        this.f13536l = obj;
        return mo846c(nn1Var);
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: b */
    public final Object mo845b() {
        return this.f13536l;
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: c */
    public final Object mo846c(nn1 nn1Var) {
        int i = this.f13537m;
        if (i < 0) {
            return this.f13536l;
        }
        if (i < this.f13534j.size()) {
            return m4795e(nn1Var);
        }
        this.f13537m = -1;
        return this.f13536l;
    }

    @Override // p000.b36
    /* JADX INFO: renamed from: d */
    public final Object mo847d(nn1 nn1Var, Object obj) {
        obj.getClass();
        this.f13536l = obj;
        return mo846c(nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m4795e(nn1 nn1Var) {
        gz1 gz1Var;
        Object objMo25g;
        ap1 ap1Var;
        if (nn1Var instanceof gz1) {
            gz1Var = (gz1) nn1Var;
            int i = gz1Var.f11968n;
            if ((i & Integer.MIN_VALUE) != 0) {
                gz1Var.f11968n = i - Integer.MIN_VALUE;
            } else {
                gz1Var = new gz1(this, nn1Var);
            }
        } else {
            gz1Var = new gz1(this, nn1Var);
        }
        Object obj = gz1Var.f11966l;
        int i2 = gz1Var.f11968n;
        if (i2 != 0 && i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        do {
            int i3 = this.f13537m;
            if (i3 != -1) {
                List list = this.f13534j;
                if (i3 >= list.size()) {
                    this.f13537m = -1;
                } else {
                    n83 n83Var = (n83) list.get(i3);
                    this.f13537m = i3 + 1;
                    Object obj2 = this.f13536l;
                    gz1Var.f11968n = 1;
                    objMo25g = n83Var.mo25g(this, obj2, gz1Var);
                    ap1Var = ap1.f1423i;
                }
            }
            return this.f13536l;
        } while (objMo25g != ap1Var);
        return ap1Var;
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return this.f13535k;
    }
}
