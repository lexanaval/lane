package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p48 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26810i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ArrayList f26811j;

    public /* synthetic */ p48(ArrayList arrayList, byte b) {
        this.f26810i = b;
        this.f26811j = arrayList;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f26810i;
        int i = 0;
        ArrayList arrayList = this.f26811j;
        switch (b) {
            case 0:
                return ((b74) arrayList.get(0)).mo928c();
            default:
                if (arrayList.isEmpty()) {
                    return wn2.f38991i;
                }
                if (((CharSequence) xb1.m12058i0(arrayList)).length() == 0 && arrayList.size() > 1) {
                    i = 1;
                }
                return arrayList.subList(i, ((CharSequence) xb1.m12067r0(arrayList)).length() == 0 ? arrayList.size() - 1 : arrayList.size());
        }
    }
}
