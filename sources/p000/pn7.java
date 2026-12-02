package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pn7 {

    /* JADX INFO: renamed from: a */
    public final y36 f27555a;

    /* JADX INFO: renamed from: b */
    public final h86 f27556b;

    /* JADX INFO: renamed from: c */
    public final ce7 f27557c;

    public pn7(wo6 wo6Var, C0866xb c0866xb) {
        nn1 nn1Var = null;
        y36 y36Var = new y36(wo6Var, nn1Var, (byte) 3);
        h86 h86Var = new h86((Object) c0866xb, nn1Var, (byte) 26);
        be7 be7Var = ce7.f4135i;
        this.f27555a = y36Var;
        this.f27556b = h86Var;
        this.f27557c = be7Var;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m8455d(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            j39 j39Var = (j39) obj;
            if (!nl8.m7654p0(j39Var.f15651a) && !nl8.m7654p0(j39Var.f15652b)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m8456a(b96 b96Var, pn1 pn1Var) {
        nn7 nn7Var;
        if (pn1Var instanceof nn7) {
            nn7Var = (nn7) pn1Var;
            int i = nn7Var.f24108o;
            if ((i & Integer.MIN_VALUE) != 0) {
                nn7Var.f24108o = i - Integer.MIN_VALUE;
            } else {
                nn7Var = new nn7(this, pn1Var);
            }
        } else {
            nn7Var = new nn7(this, pn1Var);
        }
        Object objMo5o = nn7Var.f24106m;
        int i2 = nn7Var.f24108o;
        b96 b96VarM994a = null;
        if (i2 == 0) {
            yy4.m12769w(objMo5o);
            nn7Var.f24105l = b96Var;
            nn7Var.f24108o = 1;
            objMo5o = this.f27556b.mo5o(b96Var, nn7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b96Var = nn7Var.f24105l;
            yy4.m12769w(objMo5o);
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = nn7Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        C0906ye c0906ye = (C0906ye) ((pq7) qq7Var).f27693a;
        int i3 = c0906ye.f41728c;
        List list = c0906ye.f41726a;
        int i4 = c0906ye.f41730e;
        int i5 = b96Var.f2340c;
        int i6 = b96Var.f2339b;
        int i7 = b96Var.f2341d;
        if (i3 != i5 || c0906ye.f41729d != i7 || i4 < 0 || c0906ye.f41727b < 0 || list.size() > i7) {
            return new nq7(new rk5("Unexpected artist continuation page"));
        }
        int i8 = b96Var.f2340c;
        if (i8 < i4) {
            b96VarM994a = b96.m994a(b96Var, 0, i8 + 1, 11);
        } else if (i6 < zl5.m13046y(b96Var.f2338a)) {
            b96VarM994a = b96.m994a(b96Var, i6 + 1, 1, 9);
        }
        return new pq7(new h96(m8455d(list), b96VarM994a));
    }

    /* JADX INFO: renamed from: b */
    public final Object m8457b(g96 g96Var, d86 d86Var) {
        qo1 qo1Var = d86Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!g96Var.isValid()) {
            return new nq7(new rk5("Invalid queue continuation"));
        }
        if (g96Var instanceof f96) {
            return m8458c((f96) g96Var, d86Var);
        }
        if (g96Var instanceof b96) {
            return m8456a((b96) g96Var, d86Var);
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m8458c(f96 f96Var, pn1 pn1Var) {
        on7 on7Var;
        if (pn1Var instanceof on7) {
            on7Var = (on7) pn1Var;
            int i = on7Var.f25958o;
            if ((i & Integer.MIN_VALUE) != 0) {
                on7Var.f25958o = i - Integer.MIN_VALUE;
            } else {
                on7Var = new on7(this, pn1Var);
            }
        } else {
            on7Var = new on7(this, pn1Var);
        }
        Object objMo5o = on7Var.f25956m;
        int i2 = on7Var.f25958o;
        if (i2 == 0) {
            yy4.m12769w(objMo5o);
            on7Var.f25955l = f96Var;
            on7Var.f25958o = 1;
            objMo5o = this.f27555a.mo5o(f96Var, on7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f96Var = on7Var.f25955l;
            yy4.m12769w(objMo5o);
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = on7Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        kx5 kx5Var = (kx5) ((pq7) qq7Var).f27693a;
        int i3 = kx5Var.f18782c;
        int i4 = kx5Var.f18784e;
        List list = kx5Var.f18780a;
        int i5 = f96Var.f9015b;
        int i6 = f96Var.f9020g;
        if (i3 != i5 || kx5Var.f18783d != i6 || i4 < 0 || kx5Var.f18781b < 0 || list.size() > i6) {
            return new nq7(new rk5("Unexpected playlist continuation page"));
        }
        List listM8455d = m8455d(list);
        if (f96Var.f9017d) {
            listM8455d = xb1.m12043W0(listM8455d);
            ArrayList arrayList = (ArrayList) listM8455d;
            for (int size = arrayList.size() - 1; size > 0; size--) {
                int iMo1129d = this.f27557c.mo1129d(size + 1);
                arrayList.set(iMo1129d, arrayList.set(size, arrayList.get(iMo1129d)));
            }
        }
        int i7 = f96Var.f9015b;
        return new pq7(new h96(listM8455d, i7 < i4 ? f96.m3359a(f96Var, i7 + 1, i4) : null));
    }
}
