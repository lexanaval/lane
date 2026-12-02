package p000;

import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: i1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0301i1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13594i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Collection f13595j;

    public /* synthetic */ C0301i1(Collection collection, byte b) {
        this.f13594i = b;
        this.f13595j = collection;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        boolean zContains;
        byte b = this.f13594i;
        Collection<?> collection = this.f13595j;
        switch (b) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            default:
                zContains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
