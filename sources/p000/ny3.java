package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ny3 implements kk9 {

    /* JADX INFO: renamed from: a */
    public final ik9[] f24557a;

    public ny3(ik9... ik9VarArr) {
        this.f24557a = ik9VarArr;
    }

    @Override // p000.kk9
    /* JADX INFO: renamed from: b */
    public final gk9 mo5725b(Class cls, yd5 yd5Var) {
        ik9 ik9Var;
        y73 y73Var;
        p91 p91VarM3566a = fk7.m3566a(cls);
        ik9[] ik9VarArr = this.f24557a;
        ik9[] ik9VarArr2 = (ik9[]) Arrays.copyOf(ik9VarArr, ik9VarArr.length);
        int length = ik9VarArr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                ik9Var = null;
                break;
            }
            ik9Var = ik9VarArr2[i];
            if (ik9Var.f14712a.equals(p91VarM3566a)) {
                break;
            }
            i++;
        }
        gk9 gk9Var = (ik9Var == null || (y73Var = ik9Var.f14713b) == null) ? null : (gk9) y73Var.mo37c(yd5Var);
        if (gk9Var != null) {
            return gk9Var;
        }
        px7.m8573j(p91VarM3566a.m8337c(), "No initializer set for given class ");
        return null;
    }
}
