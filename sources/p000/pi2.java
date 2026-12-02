package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pi2 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public Object f27316m;

    /* JADX INFO: renamed from: n */
    public byte f27317n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ zi2 f27318o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ fh2 f27319p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ t07 f27320q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f27321r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi2(zi2 zi2Var, fh2 fh2Var, t07 t07Var, long j, nn1 nn1Var) {
        super(1, nn1Var);
        this.f27318o = zi2Var;
        this.f27319p = fh2Var;
        this.f27320q = t07Var;
        this.f27321r = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((pi2) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new pi2(this.f27318o, this.f27319p, this.f27320q, this.f27321r, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:1: B:22:0x0071->B:45:?, LOOP_END, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws ji2 {
        zi2 zi2Var;
        cj2 cj2Var;
        List list;
        Iterator it;
        HashSet hashSet;
        ArrayList arrayList;
        byte b = this.f27317n;
        long j = this.f27321r;
        t07 t07Var = this.f27320q;
        zi2 zi2Var2 = this.f27318o;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            r60 r60Var = zi2Var2.f43408c;
            Integer num = new Integer(this.f27319p.f9421a.f32274d);
            Long l = new Long(j);
            this.f27316m = zi2Var2;
            this.f27317n = (byte) 1;
            obj = r60Var.mo272m(num, t07Var, l, this);
            if (obj != ap1Var) {
                zi2Var = zi2Var2;
            }
            return ap1Var;
        }
        if (b == 1) {
            zi2Var = (zi2) this.f27316m;
            yy4.m12769w(obj);
        } else {
            if (b != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cj2Var = (cj2) this.f27316m;
            yy4.m12769w(obj);
        }
        list = cj2Var.f4386a;
        if (list == null && list.isEmpty()) {
            hashSet = new HashSet();
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (hashSet.add(((vh2) obj2).f37079a)) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.size() == list.size()) {
                return cj2Var;
            }
        } else {
            it = list.iterator();
            while (it.hasNext()) {
                if (!nl8.m7654p0(((vh2) it.next()).f37080b)) {
                }
            }
            hashSet = new HashSet();
            arrayList = new ArrayList();
            while (r3.hasNext()) {
                if (hashSet.add(((vh2) obj2).f37079a)) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.size() == list.size()) {
                return cj2Var;
            }
        }
        Set set = zi2.f43405q;
        zi2Var2.getClass();
        throw new ji2(new rk5("Invalid Echo soundtrack"), null);
        Set set2 = zi2.f43405q;
        zi2Var.getClass();
        cj2 cj2Var2 = (cj2) zi2.m12970f(null, (qq7) obj);
        this.f27316m = cj2Var2;
        this.f27317n = (byte) 2;
        zi2Var2.m12971a(t07Var, j, this);
        if (dc9.f5870a != ap1Var) {
            cj2Var = cj2Var2;
            list = cj2Var.f4386a;
            if (list == null) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!nl8.m7654p0(((vh2) it.next()).f37080b)) {
                    }
                }
                hashSet = new HashSet();
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                    if (hashSet.add(((vh2) obj2).f37079a)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.size() == list.size()) {
                    return cj2Var;
                }
            } else {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!nl8.m7654p0(((vh2) it.next()).f37080b)) {
                    }
                }
                hashSet = new HashSet();
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                    if (hashSet.add(((vh2) obj2).f37079a)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.size() == list.size()) {
                    return cj2Var;
                }
            }
            Set set3 = zi2.f43405q;
            zi2Var2.getClass();
            throw new ji2(new rk5("Invalid Echo soundtrack"), null);
        }
        return ap1Var;
    }
}
