package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g92 extends ku2 {

    /* JADX INFO: renamed from: k */
    public final o64 f10724k;

    public g92(o64 o64Var) {
        o64Var.getClass();
        this.f10724k = o64Var;
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: B */
    public final au2 mo3974B(hz5 hz5Var) {
        hz5Var.getClass();
        au2 au2VarMo3974B = this.f10724k.mo3974B(hz5Var);
        if (au2VarMo3974B == null) {
            return null;
        }
        hz5 hz5Var2 = (hz5) au2VarMo3974B.f1681d;
        if (hz5Var2 == null) {
            return au2VarMo3974B;
        }
        boolean z = au2VarMo3974B.f1679b;
        boolean z2 = au2VarMo3974B.f1680c;
        Long l = (Long) au2VarMo3974B.f1682e;
        Long l2 = (Long) au2VarMo3974B.f1683f;
        Long l3 = (Long) au2VarMo3974B.f1684g;
        Long l4 = (Long) au2VarMo3974B.f1685h;
        Map map = (Map) au2VarMo3974B.f1686i;
        map.getClass();
        return new au2(z, z2, hz5Var2, l, l2, l3, l4, map);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: H */
    public final n64 mo3975H(hz5 hz5Var) {
        return this.f10724k.mo3975H(hz5Var);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: J */
    public final fb8 mo3976J(hz5 hz5Var, boolean z) throws IOException {
        hz5 hz5VarM4802c = hz5Var.m4802c();
        if (hz5VarM4802c != null) {
            m6394i(hz5VarM4802c);
        }
        return this.f10724k.mo3976J(hz5Var, z);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: K */
    public final ze8 mo3977K(hz5 hz5Var) {
        hz5Var.getClass();
        return this.f10724k.mo3977K(hz5Var);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: f */
    public final void mo3978f(hz5 hz5Var, hz5 hz5Var2) throws IOException {
        hz5Var.getClass();
        hz5Var2.getClass();
        this.f10724k.mo3978f(hz5Var, hz5Var2);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: j */
    public final void mo3979j(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        this.f10724k.mo3979j(hz5Var, z);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: p */
    public final void mo3980p(hz5 hz5Var, boolean z) {
        hz5Var.getClass();
        this.f10724k.mo3980p(hz5Var, z);
    }

    public final String toString() {
        return fk7.m3566a(g92.class).m8338d() + '(' + this.f10724k + ')';
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: w */
    public final List mo3981w(hz5 hz5Var) {
        hz5Var.getClass();
        List listMo3981w = this.f10724k.mo3981w(hz5Var);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listMo3981w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            hz5 hz5Var2 = (hz5) obj;
            hz5Var2.getClass();
            arrayList.add(hz5Var2);
        }
        ac1.m223W(arrayList);
        return arrayList;
    }

    @Override // p000.ku2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
