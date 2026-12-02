package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ga3 {

    /* JADX INFO: renamed from: a */
    public final List f10757a;

    public ga3(List list) {
        this.f10757a = list;
        if (list.isEmpty()) {
            fr2.m3618q("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                }
            }
            for (na3 na3Var : this.f10757a) {
            }
        }
    }
}
