package p000;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qb3 {

    /* JADX INFO: renamed from: b */
    public static volatile qb3 f28575b;

    /* JADX INFO: renamed from: a */
    public final HashSet f28576a;

    public qb3(byte b) {
        switch (b) {
            case 1:
                this.f28576a = new HashSet();
                break;
            default:
                this.f28576a = new HashSet();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8690a(fl7 fl7Var) {
        for (int i = 0; i < fl7Var.f9572l; i++) {
            this.f28576a.add(new w58(((Integer) fl7Var.get(i)).intValue()));
        }
    }
}
