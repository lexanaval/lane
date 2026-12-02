package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k12 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17129i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f17130j;

    public /* synthetic */ k12(List list, byte b) {
        this.f17129i = b;
        this.f17130j = list;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f17129i;
        List list = this.f17130j;
        switch (b) {
            case 0:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            case 1:
                return list;
            case 2:
                return ((b74) list.get(0)).mo928c();
            default:
                return ((b74) list.get(0)).mo928c();
        }
    }
}
