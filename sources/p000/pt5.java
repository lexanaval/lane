package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pt5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final pt5 f27854c = new pt5(0, 2, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        int i = ((u04) ob1Var.m7934d(0)).f34938a;
        List list = (List) ob1Var.m7934d(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            interfaceC0445lz.mo6717j(i3, obj);
            interfaceC0445lz.mo6723p(i3, obj);
        }
    }
}
