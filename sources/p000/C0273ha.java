package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: ha */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0273ha implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12436i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ArrayList f12437j;

    public /* synthetic */ C0273ha(ArrayList arrayList, byte b) {
        this.f12436i = b;
        this.f12437j = arrayList;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12436i;
        ArrayList arrayList = this.f12437j;
        switch (b) {
            case 0:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 1:
                k36 k36Var = (k36) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        k36.m5998j(k36Var, (l36) arrayList.get(i), 0, 0);
                        if (i != size) {
                            i++;
                        }
                    }
                }
                return dc9.f5870a;
            case 2:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 3:
                arrayList.get(((Number) obj).intValue());
                return null;
            default:
                arrayList.get(((Number) obj).intValue());
                return null;
        }
    }
}
