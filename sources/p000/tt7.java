package p000;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tt7 extends dz0 {

    /* JADX INFO: renamed from: r */
    public final d65 f34656r;

    /* JADX INFO: renamed from: s */
    public int f34657s = -1;

    /* JADX INFO: renamed from: t */
    public String f34658t = "";

    /* JADX INFO: renamed from: u */
    public final de7 f34659u = l14.f18903A;

    public tt7(Bundle bundle, LinkedHashMap linkedHashMap) {
        this.f34656r = new d65((Object) bundle, (Object) linkedHashMap, (byte) 24);
    }

    @Override // p000.dz0
    /* JADX INFO: renamed from: R */
    public final Object mo2659R() {
        return m10402i0();
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: b */
    public final de7 mo10068b() {
        return this.f34659u;
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: h */
    public final Object mo9454h(a74 a74Var) {
        a74Var.getClass();
        return m10402i0();
    }

    /* JADX INFO: renamed from: i0 */
    public final Object m10402i0() {
        String str = this.f34658t;
        str.getClass();
        d65 d65Var = this.f34656r;
        jj5 jj5Var = (jj5) ((LinkedHashMap) d65Var.f5581k).get(str);
        Object objMo4572a = jj5Var != null ? jj5Var.mo4572a(str, (Bundle) d65Var.f5580j) : null;
        if (objMo4572a != null) {
            return objMo4572a;
        }
        b85.m938g(this.f34658t, "Unexpected null value for non-nullable argument ");
        return null;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: j */
    public final int mo3317j(g48 g48Var) {
        String strMo3928g;
        g48Var.getClass();
        int i = this.f34657s;
        do {
            i++;
            if (i >= g48Var.mo3927f()) {
                return -1;
            }
            strMo3928g = g48Var.mo3928g(i);
            strMo3928g.getClass();
        } while (!((Bundle) this.f34656r.f5580j).containsKey(strMo3928g));
        this.f34657s = i;
        this.f34658t = strMo3928g;
        return i;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: q */
    public final rz1 mo2671q(g48 g48Var) {
        g48Var.getClass();
        if (ka5.m6150x(g48Var)) {
            this.f34658t = g48Var.mo3928g(0);
            this.f34657s = 0;
        }
        return this;
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: w */
    public final boolean mo2677w() {
        String str = this.f34658t;
        str.getClass();
        d65 d65Var = this.f34656r;
        jj5 jj5Var = (jj5) ((LinkedHashMap) d65Var.f5581k).get(str);
        return (jj5Var != null ? jj5Var.mo4572a(str, (Bundle) d65Var.f5580j) : null) != null;
    }
}
