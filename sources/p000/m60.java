package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m60 extends e64 {

    /* JADX INFO: renamed from: b */
    public static final m60 f20930b = new m60(fb4.Companion.serializer());

    @Override // p000.e64
    /* JADX INFO: renamed from: f */
    public final b54 mo2769f(b54 b54Var) {
        Map mapSingletonMap;
        b54Var.getClass();
        u54 u54Var = b54Var instanceof u54 ? (u54) b54Var : null;
        if (u54Var != null) {
            Object obj = u54Var.get("topTracks");
            g44 g44Var = obj instanceof g44 ? (g44) obj : null;
            if (g44Var != null) {
                List list = g44Var.f10486i;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    b54 b54Var2 = (b54) obj2;
                    if (!(b54Var2 instanceof y54) || !((y54) b54Var2).mo7800c()) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.size() != list.size()) {
                    g44 g44Var2 = new g44(arrayList);
                    if (u54Var.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap("topTracks", g44Var2);
                        mapSingletonMap.getClass();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(u54Var);
                        linkedHashMap.put("topTracks", g44Var2);
                        mapSingletonMap = linkedHashMap;
                    }
                    return new u54(mapSingletonMap);
                }
            }
        }
        return b54Var;
    }
}
