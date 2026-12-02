package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ip9 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15012i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f15013j;

    public /* synthetic */ ip9(yi4 yi4Var, byte b) {
        this.f15012i = b;
        this.f15013j = yi4Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f15012i;
        yi4 yi4Var = this.f15013j;
        switch (b) {
            case 0:
                return Integer.valueOf(yi4Var.m12645i() + yi4Var.m12644h());
            default:
                List list = yi4Var.m12646j().f30566l;
                boolean z = false;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((si4) it.next()).f32354k.equals("next-page")) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
