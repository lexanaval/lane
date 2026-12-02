package p000;

import java.util.List;

/* JADX INFO: renamed from: bd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0054bd implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2477i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f2478j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f2479k;

    public /* synthetic */ C0054bd(List list, y73 y73Var, byte b) {
        this.f2477i = b;
        this.f2478j = list;
        this.f2479k = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f2477i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = 5;
        y73 y73Var = this.f2479k;
        List list = this.f2478j;
        mi4 mi4Var = (mi4) obj;
        switch (b) {
            case 0:
                mi4Var.getClass();
                mi4Var.m7191T(list.size(), new C0236ga(new C0938z9(b2), list, (byte) 2), new C0791va(list, (byte) 1), new bh1(2039820996, true, new C0757ud(list, y73Var, (byte) 0)));
                break;
            default:
                mi4Var.getClass();
                mi4Var.m7191T(list.size(), new C0236ga(new C0938z9((byte) 20), list, (byte) 9), new C0791va(list, (byte) 5), new bh1(2039820996, true, new C0757ud(list, y73Var, (byte) 1)));
                break;
        }
        return dc9Var;
    }
}
