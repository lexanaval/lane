package p000;

import java.util.List;

/* JADX INFO: renamed from: gc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0238gc implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10834i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f10835j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f10836k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f10837l;

    public /* synthetic */ C0238gc(List list, y73 y73Var, ef5 ef5Var) {
        this.f10835j = list;
        this.f10837l = y73Var;
        this.f10836k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f10834i;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f10837l;
        ef5 ef5Var = this.f10836k;
        List list = this.f10835j;
        switch (b) {
            case 0:
                if (list.size() <= 1) {
                    y73Var.mo37c(((C0568pa) xb1.m12058i0(list)).f26978a);
                } else {
                    ef5Var.setValue(Boolean.TRUE);
                }
                break;
            default:
                if (list.size() <= 1) {
                    C0568pa c0568pa = (C0568pa) xb1.m12060k0(list);
                    if (c0568pa != null) {
                        y73Var.mo37c(c0568pa.f26978a);
                    }
                } else {
                    ef5Var.setValue(Boolean.TRUE);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0238gc(List list, ef5 ef5Var, y73 y73Var) {
        this.f10835j = list;
        this.f10836k = ef5Var;
        this.f10837l = y73Var;
    }
}
